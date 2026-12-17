package k2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* renamed from: k2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1265k extends SQLiteOpenHelper {

    /* renamed from: c, reason: collision with root package name */
    public static final List f12912c = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f12913a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12914b;

    static {
        f12912c = Arrays.asList(new InterfaceC1264j[]{C1263i.f12907b, C1263i.f12908c, C1263i.f12909d, C1263i.f12910e});
    }

    public C1265k(Context r22, int r32, String r42) {
        super(r22, r42, null, r32);
        this.f12914b = false;
        this.f12913a = r32;
    }

    public static void b(SQLiteDatabase r32, int r42, int r52) {
        List r02 = f12912c;
        if (r52 > r02.size()) goto L8;
    L4:
        if (r42 >= r52) goto L6;
        ((InterfaceC1264j) r02.get(r42)).a(r32);
        r42 = r42 + 1;
        goto L4
    L6:
        return;
    L8:
        throw new IllegalArgumentException("Migration from " + r42 + " to " + r52 + " was requested, but cannot be performed. Only " + r02.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase r42) {
        this.f12914b = true;
        r42.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        r42.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase r32) {
        if (this.f12914b == true) goto L5;
        onConfigure(r32);
    L5:
        b(r32, 0, this.f12913a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase r12, int r22, int r32) {
        r12.execSQL("DROP TABLE events");
        r12.execSQL("DROP TABLE event_metadata");
        r12.execSQL("DROP TABLE transport_contexts");
        r12.execSQL("DROP TABLE IF EXISTS event_payloads");
        if (this.f12914b == true) goto L5;
        onConfigure(r12);
    L5:
        b(r12, 0, r32);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase r22) {
        if (this.f12914b == true) goto L6;
        onConfigure(r22);
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase r22, int r32, int r42) {
        if (this.f12914b == true) goto L5;
        onConfigure(r22);
    L5:
        b(r22, r32, r42);
    }
}
