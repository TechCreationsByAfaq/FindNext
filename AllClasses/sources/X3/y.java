package x3;

import B3.C0092q;
import B3.X;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteProgram;
import java.net.URLEncoder;
import l0.C1278f;
import y3.C1967f;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f16967i = 0;

    /* renamed from: a, reason: collision with root package name */
    public final w f16968a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.f f16969b;

    /* renamed from: c, reason: collision with root package name */
    public final F f16970c;

    /* renamed from: d, reason: collision with root package name */
    public final C0092q f16971d;

    /* renamed from: e, reason: collision with root package name */
    public final t f16972e;

    /* renamed from: f, reason: collision with root package name */
    public final v f16973f;
    public SQLiteDatabase g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16974h;

    public y(Context r6, String r7, C1967f r8, C2.f r9, W3.a r10) {
        w r02 = new w(r6, r9, "firestore." + URLEncoder.encode(r7, "utf-8") + "." + URLEncoder.encode(r8.f17067a, "utf-8") + "." + URLEncoder.encode(r8.f17068b, "utf-8"));
        this.f16973f = new v(this);
        this.f16968a = r02;
        this.f16969b = r9;
        this.f16970c = new F(this, r9);
        this.f16971d = new C0092q(this, r9);
        this.f16972e = new t(this, r10);
        return;
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }

    public static void a(SQLiteProgram r7, Object[] r8) {
        int r22 = 0;
    L4:
        if (r22 >= r8.length) goto L26;
        Object r32 = r8[r22];
        if (r32 != null) goto L9;
        r7.bindNull(r22 + 1);
    L23:
        r22 = r22 + 1;
        goto L4
    L9:
        if ((r32 instanceof String) == false) goto L12;
        r7.bindString(r22 + 1, (String) r32);
        goto L23
    L12:
        if ((r32 instanceof Integer) == false) goto L15;
        r7.bindLong(r22 + 1, ((Integer) r32).intValue());
        goto L23
    L15:
        if ((r32 instanceof Long) == false) goto L18;
        r7.bindLong(r22 + 1, ((Long) r32).longValue());
        goto L23
    L18:
        if ((r32 instanceof Double) == false) goto L21;
        r7.bindDouble(r22 + 1, ((Double) r32).doubleValue());
        goto L23
    L21:
        if ((r32 instanceof byte[]) == false) goto L24;
        r7.bindBlob(r22 + 1, (byte[]) r32);
        goto L23
    L24:
        D5.b.r("Unknown argument %s of type %s", new Object[]{r32, r32.getClass()});
        throw null;
    }

    public final void b(String r22, Object... r32) {
        this.g.execSQL(r22, r32);
    }

    public final C1278f c(u3.e r32) {
        return new C1278f(this, this.f16969b, r32);
    }

    public final r d(u3.e r32) {
        return new r(this, this.f16969b, r32);
    }

    public final v3.C e(u3.e r32, r r42) {
        C2.f r12 = this.f16969b;
        v3.C r02 = new v3.C();
        r02.f16155b = this;
        r02.f16156c = r12;
        String r33 = r32.f15874a;
        if (r33 != null) goto L6;
        r33 = "";
    L6:
        r02.f16158e = r33;
        r02.f16159f = X.f594u;
        r02.f16157d = r42;
        return r02;
    }

    public final t f() {
        return this.f16972e;
    }

    public final C1278f g(String r32) {
        return new C1278f(this.g, r32);
    }

    public final Object h(String r42, C3.r r52) {
        I2.b.z(1, "y", "Starting transaction: %s", new Object[]{r42});
        this.g.beginTransactionWithListener(this.f16973f);
        Object r43 = r52.get();     // Catch: Throwable -> L6
        this.g.setTransactionSuccessful();     // Catch: Throwable -> L6
        this.g.endTransaction();
        return r43;
    L6:
        th = move-exception;
        this.g.endTransaction();
        throw th;
    }

    public final void i(String r42, Runnable r52) {
        I2.b.z(1, "y", "Starting transaction: %s", new Object[]{r42});
        this.g.beginTransactionWithListener(this.f16973f);
        r52.run();     // Catch: Throwable -> L6
        this.g.setTransactionSuccessful();     // Catch: Throwable -> L6
        this.g.endTransaction();
        return;
    L6:
        th = move-exception;
        this.g.endTransaction();
        throw th;
    }
}
