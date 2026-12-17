package com.google.android.gms.internal.p002firebaseauthapi;

import f5.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* loaded from: classes.dex */
abstract class zzhu {
    int[] zza;
    private final int zzb;

    public zzhu(byte[] r32, int r42) {
        if (r32.length != 32) goto L7;
        this.zza = zzhp.zza(r32);
        this.zzb = r42;
        return;
    L7:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    }

    public abstract int zza();

    public final ByteBuffer zza(byte[] r52, int r6) {
        int[] r53 = zza(zzhp.zza(r52), r6);
        int[] r62 = (int[]) r53.clone();
        zzhp.zza(r62);
        int r12 = 0;
    L4:
        if (r12 >= r53.length) goto L6;
        r53[r12] = r53[r12] + r62[r12];
        r12 = r12 + 1;
        goto L4
    L6:
        ByteBuffer r63 = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        r63.asIntBuffer().put(r53, 0, 16);
        return r63;
    }

    public abstract int[] zza(int[] r12, int r22);

    public void zza(ByteBuffer r32, byte[] r42, byte[] r52) {
        if (r32.remaining() < r52.length) goto L7;
        zza(r42, r32, ByteBuffer.wrap(r52));
        return;
    L7:
        throw new IllegalArgumentException("Given ByteBuffer output is too small");
    }

    private final void zza(byte[] r7, ByteBuffer r8, ByteBuffer r9) {
        if (r7.length != zza()) goto L13;
        int r02 = r9.remaining();
        int r12 = r02 / 64;
        int r22 = r12 + 1;
        int r32 = 0;
    L5:
        if (r32 >= r22) goto L11;
        ByteBuffer r42 = zza(r7, this.zzb + r32);
        if (r32 != r12) goto L9;
        zzyz.zza(r8, r9, r42, r02 % 64);
    L10:
        r32 = r32 + 1;
        goto L5
    L9:
        zzyz.zza(r8, r9, r42, 64);
        goto L10
    L11:
        return;
    L13:
        throw new GeneralSecurityException(f.q(zza(), "The nonce length (in bytes) must be "));
    }

    public byte[] zza(byte[] r22, ByteBuffer r32) {
        ByteBuffer r02 = ByteBuffer.allocate(r32.remaining());
        zza(r22, r02, r32);
        return r02.array();
    }
}
