package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.common.internal.I;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import r3.d;
import r3.e;

/* loaded from: classes.dex */
public final class zzju {
    private final zzha zza;
    private zzil zzb;

    private zzju(zzha r12, int r22) {
        this.zzb = new zzil();
        this.zza = r12;
        zzkg.zza();
    }

    public static zzju zzc(zzha r22) {
        return new zzju(r22, 0);
    }

    public final String zza() {
        zzin r02 = this.zza.zzf().zzc();
        if (r02 != null) goto L5;
        return "NA";
    L5:
        if (zzg.zzb(r02.zzk()) == true) goto L10;
        String r03 = r02.zzk();
        I.g(r03);
        return r03;
    L10:
        return "NA";
    }

    public final byte[] zzb(int r9, boolean r10) {
        zzil r102 = this.zzb;
        if (1 == (r9 ^ 1)) goto L5;
        boolean r02 = false;
    L6:
        r102.zzf(Boolean.valueOf(r02));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zze(this.zzb.zzm());
        zzkg.zza();     // Catch: UnsupportedEncodingException -> L13
        if (r9 != 0) goto L15;
        zzhc r92 = this.zza.zzf();     // Catch: UnsupportedEncodingException -> L13
        d r103 = new d();     // Catch: UnsupportedEncodingException -> L13
        zzfo.zza.configure(r103);     // Catch: UnsupportedEncodingException -> L13
        r103.f15404d = true;     // Catch: UnsupportedEncodingException -> L13
        StringWriter r03 = new StringWriter();     // Catch: UnsupportedEncodingException -> L13
        e r12 = new e(r03, r103.f15401a, r103.f15402b, r103.f15403c, r103.f15404d);     // Catch: IOException -> L19
        r12.a(r92);     // Catch: IOException -> L19
        r12.c();     // Catch: IOException -> L19
        r12.f15406b.flush();     // Catch: IOException -> L19
    L12:
        return r03.toString().getBytes("utf-8");
    L15:
        zzhc r93 = this.zza.zzf();     // Catch: UnsupportedEncodingException -> L13
        zzal r104 = new zzal();     // Catch: UnsupportedEncodingException -> L13
        zzfo.zza.configure(r104);     // Catch: UnsupportedEncodingException -> L13
        return r104.zza().zza(r93);
    L13:
        e = move-exception;
        throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
    L5:
        r02 = true;
        goto L6
    }

    public final zzju zzd(zzgz r22) {
        this.zza.zzc(r22);
        return this;
    }

    public final zzju zze(zzil r12) {
        this.zzb = r12;
        return this;
    }
}
