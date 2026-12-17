package com.google.android.gms.internal.auth;

import A.AbstractC0028w;
import S0.r;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class zzee implements Iterable, Serializable {
    private static final Comparator zza = null;
    public static final zzee zzb = null;
    private static final zzed zzd = null;
    private int zzc;

    static {
        zzb = new zzeb(zzez.zzd);
        int r02 = zzdr.zza;
        zzd = new zzed(null);
        zza = new zzdw();
    }

    public zzee() {
        this.zzc = 0;
    }

    public static int zzi(int r32, int r42, int r52) {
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

    public static zzee zzk(byte[] r32, int r42, int r52) {
        zzi(r42, r42 + r52, r32.length);
        byte[] r12 = new byte[r52];
        System.arraycopy(r32, r42, r12, 0, r52);
        return new zzeb(r12);
    }

    public static zzee zzl(String r22) {
        return new zzeb(r22.getBytes(zzez.zzb));
    }

    public abstract boolean equals(Object r12);

    public final int hashCode() {
        int r02 = this.zzc;
        if (r02 != 0) goto L8;
        int r03 = zzd();
        r02 = zze(r03, 0, r03);
        if (r02 != 0) goto L7;
        r02 = 1;
    L7:
        this.zzc = r02;
    L8:
        return r02;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzdv(this);
    }

    public final String toString() {
        Locale r02 = Locale.ROOT;
        String r03 = Integer.toHexString(System.identityHashCode(this));
        int r12 = zzd();
        if (zzd() > 50) goto L5;
        String r22 = zzgw.zza(this);
    L6:
        StringBuilder r32 = new StringBuilder("<ByteString@");
        r32.append(r03);
        r32.append(" size=");
        r32.append(r12);
        r32.append(" contents=\"");
        return r.u(r32, r22, "\">");
    L5:
        r22 = zzgw.zza(zzf(0, 47)).concat("...");
        goto L6
    }

    public abstract byte zza(int r12);

    public abstract byte zzb(int r12);

    public abstract int zzd();

    public abstract int zze(int r12, int r22, int r32);

    public abstract zzee zzf(int r12, int r22);

    public abstract String zzg(Charset r12);

    public abstract boolean zzh();

    public final int zzj() {
        return this.zzc;
    }

    public final String zzm(Charset r22) {
        if (zzd() != 0) goto L6;
        return "";
    L6:
        return zzg(r22);
    }
}
