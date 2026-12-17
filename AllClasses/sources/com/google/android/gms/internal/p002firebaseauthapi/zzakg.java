package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;

/* loaded from: classes.dex */
class zzakg extends zzakd {
    protected final byte[] zzb;

    public zzakg(byte[] r22) {
        super(null);
        r22.getClass();
        this.zzb = r22;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof zzajv) == true) goto L9;
        return false;
    L9:
        if (zzb() == ((zzajv) r52).zzb()) goto L12;
        return false;
    L12:
        if (zzb() != 0) goto L15;
        return true;
    L15:
        if ((r52 instanceof zzakg) == false) goto L24;
        zzakg r53 = (zzakg) r52;
        int r02 = zza();
        int r12 = r53.zza();
        if (r02 == 0) goto L22;
        if (r12 == 0) goto L22;
        if (r02 == r12) goto L22;
        return false;
    L22:
        return zza(r53, 0, zzb());
    L24:
        return r52.equals(this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public byte zza(int r22) {
        return this.zzb[r22];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public byte zzb(int r22) {
        return this.zzb[r22];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final zzakh zzc() {
        return zzakh.zza(this.zzb, zze(), zzb(), true);
    }

    public int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final zzajv zza(int r32, int r42) {
        int r33 = zzajv.zza(0, r42, zzb());
        if (r33 != 0) goto L7;
        return zzajv.zza;
    L7:
        return new zzajz(this.zzb, zze(), r33);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final int zzb(int r22, int r32, int r42) {
        return zzalh.zza(r22, this.zzb, zze(), r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public void zza(byte[] r12, int r22, int r32, int r42) {
        System.arraycopy(this.zzb, 0, r12, 0, r42);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajv
    public final void zza(zzajw r42) {
        r42.zza(this.zzb, zze(), zzb());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakd
    public final boolean zza(zzajv r6, int r7, int r8) {
        if (r8 > r6.zzb()) goto L21;
        if (r8 > r6.zzb()) goto L19;
        if ((r6 instanceof zzakg) == false) goto L17;
        zzakg r62 = (zzakg) r6;
        byte[] r72 = this.zzb;
        byte[] r12 = r62.zzb;
        int r22 = zze() + r8;
        int r82 = zze();
        int r63 = r62.zze();
    L9:
        if (r82 >= r22) goto L14;
        if (r72[r82] != r12[r63]) goto L12;
        r82 = r82 + 1;
        r63 = r63 + 1;
        goto L9
    L12:
        return false;
    L14:
        return true;
    L17:
        return r6.zza(0, r8).equals(zza(0, r8));
    L19:
        throw new IllegalArgumentException(AbstractC0028w.n("Ran off end of other: 0, ", r8, r6.zzb(), ", "));
    L21:
        throw new IllegalArgumentException("Length too large: " + r8 + zzb());
    }
}
