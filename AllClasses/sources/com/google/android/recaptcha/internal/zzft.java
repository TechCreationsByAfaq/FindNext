package com.google.android.recaptcha.internal;

import L5.D;
import L5.F;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class zzft implements zzfo {
    private final D zza;
    private final zzgf zzb;
    private final zzhx zzc;
    private final Map zzd;

    public zzft(D r12, zzgf r22, zzhx r32, Map r42) {
        this.zza = r12;
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
    }

    public static final /* synthetic */ zzhx zzb(zzft r02) {
        return r02.zzc;
    }

    public static final /* synthetic */ Object zzc(zzft r02, List r12, zzgd r22, InterfaceC1690d r32) {
        return r02.zzg(r12, r22, r32);
    }

    public static final /* synthetic */ Object zzd(zzft r02, Exception r12, zzgd r22, InterfaceC1690d r32) {
        return r02.zzh(r12, r22, r32);
    }

    public static final /* synthetic */ void zze(zzft r12, String r22, String... r32) {
        r12.zzb.zzd().zzb(r22, (String[]) Arrays.copyOf(r32, 2));
    }

    public static final /* synthetic */ void zzf(zzft r52, zzuf r6, zzgd r7) {
        zzjh r02 = zzjh.zzb();
        int r12 = r7.zza();
        zzgx r53 = (zzgx) r52.zzd.get(Integer.valueOf(r6.zzf()));
        if (r53 == null) goto L14;
        int r22 = r6.zzg();
        zzue[] r32 = (zzue[]) r6.zzj().toArray(new zzue[0]);
        r53.zza(r22, r7, (zzue[]) Arrays.copyOf(r32, r32.length));
        if (r12 != r7.zza()) goto L7;
        r7.zzg(r7.zza() + 1);
    L7:
        r02.zzf();
        long r03 = r02.zza(TimeUnit.MICROSECONDS);
        int r54 = zzbk.zza;
        int r55 = r6.zzk();
        if (r55 == 1) goto L12;
        zzbk.zza(r55 - 2, r03);
        return;
    L12:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    L14:
        throw new zzce(5, 2, null);
    }

    private final Object zzg(List r32, zzgd r42, InterfaceC1690d r52) {
        Object r33 = F.h(new zzfq(r42, r32, this, null), r52);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }

    private final Object zzh(Exception r32, zzgd r42, InterfaceC1690d r52) {
        Object r33 = F.h(new zzfr(r32, r42, this, null), r52);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }

    @Override // com.google.android.recaptcha.internal.zzfo
    public final void zza(String r42) {
        zzfs r12 = new zzfs(new zzgd(this.zzb), this, r42, null);
        F.x(this.zza, null, r12, 3);
    }
}
