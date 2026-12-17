package k2;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import b2.C0729b;
import e2.C1011b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import l2.C1297a;
import l2.InterfaceC1298b;
import m2.InterfaceC1365a;
import n2.AbstractC1396a;

/* renamed from: k2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1262h implements InterfaceC1257c, l2.c {

    /* renamed from: e, reason: collision with root package name */
    public static final C0729b f12902e = null;

    /* renamed from: a, reason: collision with root package name */
    public final C1265k f12903a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1365a f12904b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1365a f12905c;

    /* renamed from: d, reason: collision with root package name */
    public final C1255a f12906d;

    static {
        f12902e = new C0729b("proto");
    }

    public C1262h(InterfaceC1365a r12, InterfaceC1365a r22, C1255a r32, C1265k r42) {
        this.f12903a = r42;
        this.f12904b = r12;
        this.f12905c = r22;
        this.f12906d = r32;
    }

    public static Long c(SQLiteDatabase r11, C1011b r12) {
        StringBuilder r02 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList r13 = new ArrayList(Arrays.asList(new String[]{r12.f11199a, String.valueOf(AbstractC1396a.a(r12.f11201c))}));
        byte[] r122 = r12.f11200b;
        if (r122 == null) goto L5;
        r02.append(" and extras = ?");
        r13.add(Base64.encodeToString(r122, 0));
    L6:
        Cursor r112 = r11.query("transport_contexts", new String[]{"_id"}, r02.toString(), (String[]) r13.toArray(new String[0]), null, null, null);
    L13:
        th = move-exception;
        r112.close();
        throw th;
    L8:
        if (r112.moveToNext() == true) goto L10;
        Long r123 = null;
    L11:
        r112.close();
        return r123;
    L10:
        r123 = Long.valueOf(r112.getLong(0));     // Catch: Throwable -> L13
        goto L11
    L5:
        r02.append(" and extras is null");
        goto L6
    }

    public static String f(Iterable r32) {
        StringBuilder r02 = new StringBuilder("(");
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L8;
        r02.append(((C1256b) r33.next()).f12893a);
        if (r33.hasNext() == false) goto L4;
        r02.append(',');
        goto L4
    L8:
        r02.append(')');
        return r02.toString();
    }

    public static Object h(Cursor r02, InterfaceC1260f r12) {
        Object r13 = r12.apply(r02);     // Catch: Throwable -> L5
        r02.close();
        return r13;
    L5:
        th = move-exception;
        r02.close();
        throw th;
    }

    public final SQLiteDatabase b() {
        C1265k r02 = this.f12903a;
        r02.getClass();
        InterfaceC1365a r12 = this.f12905c;
        long r22 = r12.b();
    L11:
        return r02.getWritableDatabase();
    L5:
        e = move-exception;
        if (r12.b() >= (this.f12906d.f12890c + r22)) goto L10;
        SystemClock.sleep(50);
        goto L11
    L10:
        throw new C1297a("Timed out while trying to open db.", e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12903a.close();
    }

    public final Object d(InterfaceC1260f r22) {
        SQLiteDatabase r02 = b();
        r02.beginTransaction();
        Object r23 = r22.apply(r02);     // Catch: Throwable -> L6
        r02.setTransactionSuccessful();     // Catch: Throwable -> L6
        r02.endTransaction();
        return r23;
    L6:
        th = move-exception;
        r02.endTransaction();
        throw th;
    }

    public final Object e(InterfaceC1298b r10) {
        SQLiteDatabase r02 = b();
        InterfaceC1365a r12 = this.f12905c;
        long r22 = r12.b();
    L16:
        r02.beginTransaction();     // Catch: SQLiteDatabaseLockedException -> L10
        Object r102 = r10.h();     // Catch: Throwable -> L7
        r02.setTransactionSuccessful();     // Catch: Throwable -> L7
        r02.endTransaction();
        return r102;
    L7:
        th = move-exception;
        r02.endTransaction();
        throw th;
    L10:
        e = move-exception;
        if (r12.b() >= (this.f12906d.f12890c + r22)) goto L15;
        SystemClock.sleep(50);
        goto L16
    L15:
        throw new C1297a("Timed out while trying to acquire the lock.", e);
    }
}
