package com.google.android.gms.internal.auth;

/* loaded from: classes.dex */
final class zzfo implements zzgi {
    private static final zzfu zza = null;
    private final zzfu zzb;

    static {
        zza = new zzfm();
    }

    public zzfo() {
        zzer r22 = zzer.zza();
        zzfu r32 = (zzfu) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L5
    L6:
        zzfn r12 = new zzfn(new zzfu[]{r22, r32});
        zzez.zzf(r12, "messageInfoFactory");
        this.zzb = r12;
        return;
    L5:
        r32 = zza;
        goto L6
    }

    private static boolean zzb(zzft r12) {
        if (r12.zzc() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.auth.zzgi
    public final zzgh zza(Class r9) {
        zzgj.zzg(r9);
        zzft r22 = this.zzb.zzb(r9);
        if (r22.zzb() == false) goto L11;
        if (zzeu.class.isAssignableFrom(r9) == false) goto L9;
        return zzga.zzb(zzgj.zzc(), zzen.zzb(), r22.zza());
    L9:
        return zzga.zzb(zzgj.zza(), zzen.zza(), r22.zza());
    L11:
        if (zzeu.class.isAssignableFrom(r9) == false) goto L17;
        if (zzb(r22) == false) goto L22;
        return zzfz.zzj(r9, r22, zzgc.zzb(), zzfk.zzd(), zzgj.zzc(), zzen.zzb(), zzfs.zzb());
    L22:
        return zzfz.zzj(r9, r22, zzgc.zzb(), zzfk.zzd(), zzgj.zzc(), null, zzfs.zzb());
    L17:
        if (zzb(r22) == false) goto L20;
        return zzfz.zzj(r9, r22, zzgc.zza(), zzfk.zzc(), zzgj.zza(), zzen.zza(), zzfs.zza());
    L20:
        return zzfz.zzj(r9, r22, zzgc.zza(), zzfk.zzc(), zzgj.zzb(), null, zzfs.zza());
    }
}
