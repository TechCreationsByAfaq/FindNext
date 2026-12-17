package com.google.android.gms.internal.fido;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class zzdr implements Comparable {
    public zzdr() {
    }

    private final zzdr zzc(Class r52) {
        if (r52.isInstance(this) == false) goto L7;
        return (zzdr) r52.cast(this);
    L7:
        throw new zzdq("Expected a " + r52.getName() + " value, but got " + getClass().getName());
    }

    public static int zzd(byte r02) {
        return (r02 >> 5) & 7;
    }

    public static zzdm zzg(long r12) {
        return new zzdm(r12);
    }

    public static zzdp zzi(String r12) {
        return new zzdp(r12);
    }

    public static zzdr zzj(byte... r12) {
        r12.getClass();
        ByteArrayInputStream r02 = new ByteArrayInputStream(Arrays.copyOf(r12, r12.length));
        return zzds.zza(r02, new zzdu(r02));
    }

    public static zzdr zzk(InputStream r12) {
        return zzds.zza(r12, new zzdu(r12));
    }

    public abstract int zza();

    public int zzb() {
        return 0;
    }

    public final zzdk zze() {
        return (zzdk) zzc(zzdk.class);
    }

    public final zzdm zzf() {
        return (zzdm) zzc(zzdm.class);
    }

    public final zzdo zzh() {
        return (zzdo) zzc(zzdo.class);
    }
}
