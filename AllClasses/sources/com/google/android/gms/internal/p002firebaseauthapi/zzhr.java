package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class zzhr extends zzhu {
    public zzhr(byte[] r12, int r22) {
        super(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzhu
    public final int zza() {
        return 12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzhu
    public final /* bridge */ /* synthetic */ void zza(ByteBuffer r12, byte[] r22, byte[] r32) {
        super.zza(r12, r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzhu
    public final /* bridge */ /* synthetic */ byte[] zza(byte[] r12, ByteBuffer r22) {
        return super.zza(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzhu
    public final int[] zza(int[] r42, int r52) {
        if (r42.length != 3) goto L7;
        int[] r12 = new int[16];
        zzhp.zza(r12, this.zza);
        r12[12] = r52;
        System.arraycopy(r42, 0, r12, 13, r42.length);
        return r12;
    L7:
        throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(r42.length << 5)}));
    }
}
