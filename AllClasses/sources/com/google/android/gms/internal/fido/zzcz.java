package com.google.android.gms.internal.fido;

import A.AbstractC0028w;
import S0.r;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class zzcz implements Iterable, Serializable {
    private static final Comparator zza = null;
    public static final zzcz zzb = null;
    private static final zzcy zzd = null;
    private int zzc;

    static {
        zzb = new zzcw(zzde.zzd);
        int r02 = zzcp.zza;
        zzd = new zzcy(null);
        zza = new zzcr();
    }

    public zzcz() {
        this.zzc = 0;
    }

    public static int zzj(int r32, int r42, int r52) {
        int r12 = r42 - r32;
        if ((((r32 | r42) | r12) | (r52 - r42)) >= 0) goto L12;
        if (r32 < 0) goto L11;
        if (r42 >= r32) goto L9;
        throw new IndexOutOfBoundsException(AbstractC0028w.n("Beginning index larger than ending index: ", r32, r42, ", "));
    L9:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("End index: ", r42, r52, " >= "));
    L11:
        throw new IndexOutOfBoundsException(AbstractC0028w.o("Beginning index: ", r32, " < 0"));
    L12:
        return r12;
    }

    public static zzcz zzl(byte[] r22, int r32, int r42) {
        zzj(0, r42, r22.length);
        byte[] r12 = new byte[r42];
        System.arraycopy(r22, 0, r12, 0, r42);
        return new zzcw(r12);
    }

    public abstract boolean equals(Object r12);

    public final int hashCode() {
        int r02 = this.zzc;
        if (r02 != 0) goto L8;
        int r12 = zzd();
        r02 = zzf(r12, 0, r12);
        if (r02 != 0) goto L7;
        r02 = 1;
    L7:
        this.zzc = r02;
    L8:
        return r02;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzcq(this);
    }

    public final String toString() {
        Locale r02 = Locale.ROOT;
        String r03 = Integer.toHexString(System.identityHashCode(this));
        int r12 = zzd();
        if (zzd() > 50) goto L5;
        String r22 = zzdg.zza(this);
    L6:
        StringBuilder r32 = new StringBuilder("<ByteString@");
        r32.append(r03);
        r32.append(" size=");
        r32.append(r12);
        r32.append(" contents=\"");
        return r.u(r32, r22, "\">");
    L5:
        r22 = zzdg.zza(zzg(0, 47)).concat("...");
        goto L6
    }

    public abstract byte zza(int r12);

    public abstract byte zzb(int r12);

    public abstract int zzd();

    public abstract void zze(byte[] r12, int r22, int r32, int r42);

    public abstract int zzf(int r12, int r22, int r32);

    public abstract zzcz zzg(int r12, int r22);

    public abstract InputStream zzh();

    public abstract ByteBuffer zzi();

    public final int zzk() {
        return this.zzc;
    }

    public final byte[] zzm() {
        int r02 = zzd();
        if (r02 == 0) goto L5;
        byte[] r12 = new byte[r02];
        zze(r12, 0, 0, r02);
        return r12;
    L5:
        return zzde.zzd;
    }
}
