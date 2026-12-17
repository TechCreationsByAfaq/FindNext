package com.google.android.gms.internal.p002firebaseauthapi;

import A.AbstractC0028w;
import S0.r;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class zzajv implements Serializable, Iterable<Byte> {
    public static final zzajv zza = null;
    private static final zzakc zzb = null;
    private int zzc;

    static {
        zza = new zzakg(zzalh.zzb);
        zzb = new zzakf(null);
        new zzajx();
    }

    public zzajv() {
        this.zzc = 0;
    }

    public static /* synthetic */ int zza(byte r02) {
        return r02 & 255;
    }

    public static zzajv zzb(byte[] r12) {
        return new zzakg(r12);
    }

    public static zzake zzc(int r22) {
        return new zzake(r22, null);
    }

    public abstract boolean equals(Object r12);

    public final int hashCode() {
        int r02 = this.zzc;
        if (r02 != 0) goto L8;
        int r03 = zzb();
        r02 = zzb(r03, 0, r03);
        if (r02 != 0) goto L7;
        r02 = 1;
    L7:
        this.zzc = r02;
    L8:
        return r02;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzajy(this);
    }

    public final String toString() {
        Locale r02 = Locale.ROOT;
        String r03 = Integer.toHexString(System.identityHashCode(this));
        int r12 = zzb();
        if (zzb() > 50) goto L5;
        String r22 = zzann.zza(this);
    L6:
        StringBuilder r32 = new StringBuilder("<ByteString@");
        r32.append(r03);
        r32.append(" size=");
        r32.append(r12);
        r32.append(" contents=\"");
        return r.u(r32, r22, "\">");
    L5:
        r22 = r.q(zzann.zza(zza(0, 47)), "...");
        goto L6
    }

    public abstract byte zza(int r12);

    public abstract zzajv zza(int r12, int r22);

    public abstract void zza(zzajw r12);

    public abstract void zza(byte[] r12, int r22, int r32, int r42);

    public abstract byte zzb(int r12);

    public abstract int zzb();

    public abstract int zzb(int r12, int r22, int r32);

    public abstract zzakh zzc();

    public final byte[] zzd() {
        int r02 = zzb();
        if (r02 == 0) goto L5;
        byte[] r12 = new byte[r02];
        zza(r12, 0, 0, r02);
        return r12;
    L5:
        return zzalh.zzb;
    }

    public static int zza(int r32, int r42, int r52) {
        int r02 = r42 - r32;
        if ((((r32 | r42) | r02) | (r52 - r42)) >= 0) goto L12;
        if (r32 < 0) goto L11;
        if (r42 >= r32) goto L9;
        throw new IndexOutOfBoundsException(AbstractC0028w.n("Beginning index larger than ending index: ", r32, r42, ", "));
    L9:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("End index: ", r42, r52, " >= "));
    L11:
        throw new IndexOutOfBoundsException(AbstractC0028w.o("Beginning index: ", r32, " < 0"));
    L12:
        return r02;
    }

    public final int zza() {
        return this.zzc;
    }

    public static zzajv zza(byte[] r22) {
        return zza(r22, 0, r22.length);
    }

    public static zzajv zza(byte[] r22, int r32, int r42) {
        zza(r32, r32 + r42, r22.length);
        return new zzakg(zzb.zza(r22, r32, r42));
    }

    public static zzajv zza(String r22) {
        return new zzakg(r22.getBytes(zzalh.zza));
    }
}
