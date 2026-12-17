package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class zzhy extends zzhu {
    public zzhy(byte[] r12, int r22) {
        super(r12, r22);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzhu
    public final int zza() {
        return 24;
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
    public final int[] zza(int[] r52, int r6) {
        if (r52.length != 6) goto L7;
        int[] r12 = new int[16];
        zzhp.zza(r12, zzhp.zzb(this.zza, r52));
        r12[12] = r6;
        r12[13] = 0;
        r12[14] = r52[4];
        r12[15] = r52[5];
        return r12;
    L7:
        throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(r52.length << 5)}));
    }
}
