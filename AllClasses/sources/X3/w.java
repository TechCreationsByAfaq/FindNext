package x3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* loaded from: classes.dex */
public final class w extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    public final C2.f f16964a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16965b;

    public w(Context r32, C2.f r42, String r52) {
        super(r32, r52, null, 18);
        this.f16964a = r42;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase r32) {
        this.f16965b = true;
        r32.rawQuery("PRAGMA locking_mode = EXCLUSIVE", new String[0]).close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase r32) {
        if (this.f16965b == true) goto L5;
        onConfigure(r32);
    L5:
        new E(r32, this.f16964a).c(0);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase r12, int r22, int r32) {
        if (this.f16965b == true) goto L6;
        onConfigure(r12);
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase r22) {
        if (this.f16965b == true) goto L6;
        onConfigure(r22);
        return;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase r22, int r32, int r42) {
        if (this.f16965b == true) goto L5;
        onConfigure(r22);
    L5:
        new E(r22, this.f16964a).c(r32);
    }
}
