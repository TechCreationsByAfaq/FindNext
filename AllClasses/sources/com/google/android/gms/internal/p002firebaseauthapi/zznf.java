package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.IOException;

/* loaded from: classes.dex */
public final class zznf implements zzby {
    private final SharedPreferences.Editor zza;
    private final String zzb;

    public zznf(Context r12, String r22, String r32) {
        if (r22 == null) goto L11;
        this.zzb = r22;
        Context r13 = r12.getApplicationContext();
        if (r32 != null) goto L8;
        this.zza = PreferenceManager.getDefaultSharedPreferences(r13).edit();
        return;
    L8:
        this.zza = r13.getSharedPreferences(r32, 0).edit();
        return;
    L11:
        throw new IllegalArgumentException("keysetName cannot be null");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzby
    public final void zza(zzvv r32) {
        if (this.zza.putString(this.zzb, zzzx.zza(r32.zzk())).commit() == false) goto L6;
        return;
    L6:
        throw new IOException("Failed to write to SharedPreferences");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzby
    public final void zza(zzxh r32) {
        if (this.zza.putString(this.zzb, zzzx.zza(r32.zzk())).commit() == false) goto L6;
        return;
    L6:
        throw new IOException("Failed to write to SharedPreferences");
    }
}
