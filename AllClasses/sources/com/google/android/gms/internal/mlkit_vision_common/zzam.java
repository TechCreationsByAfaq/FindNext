package com.google.android.gms.internal.mlkit_vision_common;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import p3.d;

/* loaded from: classes.dex */
public final class zzam {
    private final Map zza;
    private final Map zzb;
    private final d zzc;

    public zzam(Map r12, Map r22, d r32) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
    }

    public final byte[] zza(Object r6) {
        ByteArrayOutputStream r02 = new ByteArrayOutputStream();
        new zzaj(r02, this.zza, this.zzb, this.zzc).zzf(r6);     // Catch: IOException -> L6
    L5:
        return r02.toByteArray();
    }
}
