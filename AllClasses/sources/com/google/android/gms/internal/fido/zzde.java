package com.google.android.gms.internal.fido;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class zzde {
    static final Charset zza = null;
    static final Charset zzb = null;
    static final Charset zzc = null;
    public static final byte[] zzd = null;
    public static final ByteBuffer zze = null;
    public static final zzdd zzf = null;

    static {
        zza = Charset.forName("US-ASCII");
        zzb = Charset.forName("UTF-8");
        zzc = Charset.forName("ISO-8859-1");
        byte[] r22 = new byte[0];
        zzd = r22;
        zze = ByteBuffer.wrap(r22);
        zzdb r7 = new zzdb(r22, 0, 0, false, null);
        r7.zza(0);     // Catch: zzdf -> L6
        zzf = r7;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
