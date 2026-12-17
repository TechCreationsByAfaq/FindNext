package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zziv;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.AEADBadTagException;

/* loaded from: classes.dex */
abstract class zzhw {
    private static final zziv.zza zza = null;
    private final zzhu zzb;
    private final zzhu zzc;

    static {
        zza = zziv.zza.zza;
    }

    public zzhw(byte[] r22) {
        if (zza.zza() == false) goto L7;
        this.zzb = zza(r22, 1);
        this.zzc = zza(r22, 0);
        return;
    L7:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public abstract zzhu zza(byte[] r12, int r22);

    public void zza(ByteBuffer r32, byte[] r42, byte[] r52, byte[] r6) {
        if (r32.remaining() < (r52.length + 16)) goto L10;
        int r02 = r32.position();
        this.zzb.zza(r32, r42, r52);
        r32.position(r02);
        r32.limit(r32.limit() - 16);
        if (r6 != null) goto L7;
        r6 = new byte[0];
    L7:
        byte[] r43 = zzic.zza(zza(r42), zza(r6, r32));
        r32.limit(r32.limit() + 16);
        r32.put(r43);
        return;
    L10:
        throw new IllegalArgumentException("Given ByteBuffer output is too small");
    }

    public byte[] zza(ByteBuffer r52, byte[] r6, byte[] r7) {
        if (r52.remaining() < 16) goto L17;
        int r02 = r52.position();
        byte[] r22 = new byte[16];
        r52.position(r52.limit() - 16);
        r52.get(r22);
        r52.position(r02);
        r52.limit(r52.limit() - 16);
        if (r7 != null) goto L18;
        r7 = new byte[0];
    L18:
    L13:
        e = move-exception;
        throw new AEADBadTagException(e.toString());
    L8:
        if (MessageDigest.isEqual(zzic.zza(zza(r6), zza(r7, r52)), r22) == false) goto L12;
        r52.position(r02);
        return this.zzb.zza(r6, r52);
    L12:
        throw new GeneralSecurityException("invalid MAC");     // Catch: GeneralSecurityException -> L13
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    }

    public byte[] zza(byte[] r12, byte[] r22, byte[] r32) {
        return zza(ByteBuffer.wrap(r22), r12, r32);
    }

    private final byte[] zza(byte[] r32) {
        ByteBuffer r33 = this.zzc.zza(r32, 0);
        byte[] r02 = new byte[32];
        r33.get(r02);
        return r02;
    }

    private static byte[] zza(byte[] r52, ByteBuffer r6) {
        if ((r52.length % 16) != 0) goto L5;
        int r02 = r52.length;
    L6:
        int r12 = r6.remaining();
        int r22 = r12 % 16;
        if (r22 != 0) goto L9;
        int r32 = r12;
    L10:
        int r33 = r32 + r02;
        ByteBuffer r23 = ByteBuffer.allocate(r33 + 16).order(ByteOrder.LITTLE_ENDIAN);
        r23.put(r52);
        r23.position(r02);
        r23.put(r6);
        r23.position(r33);
        r23.putLong(r52.length);
        r23.putLong(r12);
        return r23.array();
    L9:
        r32 = (r12 + 16) - r22;
        goto L10
    L5:
        r02 = (r52.length + 16) - (r52.length % 16);
        goto L6
    }
}
