package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.common.internal.I;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import r3.d;
import r3.e;

/* loaded from: classes.dex */
public final class zzqc implements zzpq {
    private final zzlo zza;
    private zzol zzb;

    private zzqc(zzlo r12, int r22) {
        this.zzb = new zzol();
        this.zza = r12;
        zzqn.zza();
    }

    public static zzpq zzf(zzlo r22) {
        return new zzqc(r22, 0);
    }

    public static zzpq zzg() {
        return new zzqc(new zzlo(), 0);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpq
    public final zzpq zza(zzln r22) {
        this.zza.zzf(r22);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpq
    public final zzpq zzb(zzlu r22) {
        this.zza.zzi(r22);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpq
    public final zzpq zzc(zzol r12) {
        this.zzb = r12;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpq
    public final String zzd() {
        zzon r02 = this.zza.zzk().zzf();
        if (r02 != null) goto L5;
        return "NA";
    L5:
        if (zzag.zzc(r02.zzk()) == true) goto L10;
        String r03 = r02.zzk();
        I.g(r03);
        return r03;
    L10:
        return "NA";
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpq
    public final byte[] zze(int r9, boolean r10) {
        int r102 = r9 ^ 1;
        zzol r02 = this.zzb;
        if (1 == r102) goto L5;
        boolean r103 = false;
    L6:
        r02.zzf(Boolean.valueOf(r103));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzj(this.zzb.zzm());
        zzqn.zza();     // Catch: UnsupportedEncodingException -> L13
        if (r9 != 0) goto L15;
        zzlq r92 = this.zza.zzk();     // Catch: UnsupportedEncodingException -> L13
        d r104 = new d();     // Catch: UnsupportedEncodingException -> L13
        zzjn.zza.configure(r104);     // Catch: UnsupportedEncodingException -> L13
        r104.f15404d = true;     // Catch: UnsupportedEncodingException -> L13
        StringWriter r03 = new StringWriter();     // Catch: UnsupportedEncodingException -> L13
        e r12 = new e(r03, r104.f15401a, r104.f15402b, r104.f15403c, r104.f15404d);     // Catch: IOException -> L19
        r12.a(r92);     // Catch: IOException -> L19
        r12.c();     // Catch: IOException -> L19
        r12.f15406b.flush();     // Catch: IOException -> L19
    L12:
        return r03.toString().getBytes("utf-8");
    L15:
        zzlq r93 = this.zza.zzk();     // Catch: UnsupportedEncodingException -> L13
        zzbs r105 = new zzbs();     // Catch: UnsupportedEncodingException -> L13
        zzjn.zza.configure(r105);     // Catch: UnsupportedEncodingException -> L13
        return r105.zza().zza(r93);
    L13:
        e = move-exception;
        throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
    L5:
        r103 = true;
        goto L6
    }
}
