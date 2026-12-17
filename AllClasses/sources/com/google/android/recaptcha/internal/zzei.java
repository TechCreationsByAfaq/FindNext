package com.google.android.recaptcha.internal;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import p5.AbstractC1545k;
import p5.C1553s;
import v0.c;

/* loaded from: classes.dex */
public final class zzei extends SQLiteOpenHelper {
    public static final zzeg zza = null;
    private static final int zzb = 0;
    private static final String zzc = null;
    private static zzei zzd;

    static {
        zzeg r02 = new zzeg(null);
        zza = r02;
        zzb = zzeg.zza(r02, "18.6.1");
        zzc = zzeg.zzb(r02, "18.6.1");
    }

    public /* synthetic */ zzei(Context r32, f r42) {
        super(r32, zzc, null, zzb);
    }

    public static final /* synthetic */ zzei zzc() {
        return zzd;
    }

    public static final /* synthetic */ void zze(zzei r02) {
        zzd = r02;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase r22) {
        r22.execSQL("CREATE TABLE ce (id INTEGER PRIMARY KEY,ts BIGINT NOT NULL,ss TEXT NOT NULL)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase r12, int r22, int r32) {
        r12.execSQL("DROP TABLE IF EXISTS ce");
        r12.execSQL("CREATE TABLE ce (id INTEGER PRIMARY KEY,ts BIGINT NOT NULL,ss TEXT NOT NULL)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase r12, int r22, int r32) {
        r12.execSQL("DROP TABLE IF EXISTS ce");
        r12.execSQL("CREATE TABLE ce (id INTEGER PRIMARY KEY,ts BIGINT NOT NULL,ss TEXT NOT NULL)");
    }

    public final int zza(List r7) {
        if (r7.isEmpty() == false) goto L6;
        return 0;
    L6:
        String r72 = String.valueOf(AbstractC1545k.z0(r7, ", ", "(", ")", zzeh.zza, 24));
        return getWritableDatabase().delete("ce", "id IN ".concat(r72), null);
    }

    public final int zzb() {
        Cursor r02 = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM ce", null);
        int r12 = -1;
    L7:
        th = move-exception;
        r02.close();
        throw th;
    L4:
        if (r02.moveToNext() == false) goto L10;
        r12 = r02.getInt(0);     // Catch: Throwable -> L7 Exception -> L12
    L10:
        r02.close();
        return r12;
    }

    public final List zzd() {
        Cursor r02 = getReadableDatabase().query("ce", null, null, null, null, null, "ts ASC");
        List r12 = new ArrayList();
    L14:
        if (r02.moveToNext() == false) goto L10;
        int r22 = r02.getInt(r02.getColumnIndexOrThrow("id"));     // Catch: Throwable -> L7 Exception -> L9
        String r32 = r02.getString(r02.getColumnIndexOrThrow("ss"));     // Catch: Throwable -> L7 Exception -> L9
        long r42 = r02.getLong(r02.getColumnIndexOrThrow("ts"));     // Catch: Throwable -> L7 Exception -> L9
        l.d(r32);     // Catch: Throwable -> L7 Exception -> L9
        r12.add(new zzej(r32, r42, r22));     // Catch: Throwable -> L7 Exception -> L9
    L10:
        r02.close();
        return r12;
    L7:
        th = move-exception;
        r02.close();
        throw th;
    L9:
        r12 = C1553s.f14914a;     // Catch: Throwable -> L7
        goto L10
    }

    public final boolean zzf(zzej r22) {
        if (zza(c.W(r22)) != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
