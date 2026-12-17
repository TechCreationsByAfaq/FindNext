package com.google.android.gms.internal.p002firebaseauthapi;

/* loaded from: classes.dex */
final class zzama implements zzane {
    private static final zzamj zza = null;
    private final zzamj zzb;

    static {
        zza = new zzalz();
    }

    public zzama() {
        this(new zzamb(new zzamj[]{zzalg.zza(), zza}));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzane
    public final <T> zzanb<T> zza(Class<T> r9) {
        zzand.zza(r9);
        zzamk r22 = this.zzb.zza(r9);
        if (r22.zzc() == true) goto L5;
        zzamu r32 = zzamw.zza();
        zzalw r42 = zzaly.zza();
        zzanu<?, ?> r52 = zzand.zza();
        if (zzamc.zza[r22.zzb().ordinal()] == 1) goto L10;
        zzakw<?> r02 = zzaky.zza();
    L9:
        zzakw<?> r6 = r02;
        return zzamq.zza(r9, r22, r32, r42, r52, r6, zzamh.zza());
    L10:
        r02 = null;
        goto L9
    L5:
        return zzams.zza(zzand.zza(), zzaky.zza(), r22.zza());
    }

    private zzama(zzamj r22) {
        this.zzb = (zzamj) zzalh.zza(r22, "messageInfoFactory");
    }
}
