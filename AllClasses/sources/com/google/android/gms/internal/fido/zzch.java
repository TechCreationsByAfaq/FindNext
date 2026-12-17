package com.google.android.gms.internal.fido;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zzch {
    private static final zzch zza = null;
    private static final zzch zzb = null;
    private static final zzch zzc = null;
    private static final zzch zzd = null;
    private static final zzch zze = null;

    static {
        zza = new zzcf("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
        zzb = new zzcf("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
        zzc = new zzcg("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
        zzd = new zzcg("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
        zze = new zzce("base16()", "0123456789ABCDEF");
    }

    public zzch() {
    }

    public static zzch zzf() {
        return zze;
    }

    public abstract void zzb(Appendable r12, byte[] r22, int r32, int r42);

    public abstract int zzc(int r12);

    public abstract zzch zzd();

    public final String zzg(byte[] r32, int r42, int r52) {
        zzap.zze(0, r52, r32.length);
        StringBuilder r43 = new StringBuilder(zzc(r52));
        zzb(r43, r32, 0, r52);     // Catch: IOException -> L6
        return r43.toString();
    L6:
        e = move-exception;
        throw new AssertionError(e);
    }
}
