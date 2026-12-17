package com.google.android.recaptcha.internal;

import I0.f;
import L5.D;
import L5.F;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class zzes implements zzeo {
    private static Timer zza;
    private final Context zzb;
    private final zzet zzc;
    private final D zzd;
    private final zzei zze;

    /* JADX WARN: Multi-variable type inference failed */
    public zzes(Context r12, zzet r22, D r32) {
        this.zzb = r12;
        this.zzc = r22;
        this.zzd = r32;
        zzei r23 = null;
        Object[] r24 = 0;
        zzei r33 = zzei.zzc();     // Catch: Exception -> L10
        if (r33 != null) goto L6;
        r33 = new zzei(r12, r24 == true ? 1 : 0);     // Catch: Exception -> L10
    L6:
        zzei.zze(r33);     // Catch: Exception -> L10
        r23 = r33;
    L8:
        this.zze = r23;
        zzh();
    }

    public static final /* synthetic */ zzei zzb(zzes r02) {
        return r02.zze;
    }

    public static final /* synthetic */ Timer zzc() {
        return zza;
    }

    public static final /* synthetic */ D zzd(zzes r02) {
        return r02.zzd;
    }

    public static final /* synthetic */ void zze(zzes r02) {
        r02.zzg();
    }

    public static final /* synthetic */ void zzf(Timer r02) {
        zza = null;
    }

    private final void zzg() {
        zzei r02 = this.zze;
        if (r02 == null) goto L37;
        Iterator r03 = AbstractC1545k.O0(r02.zzd(), 20, 20).iterator();
    L6:
        if (r03.hasNext() == false) goto L58;
        List r12 = (List) r03.next();
        zzrd r22 = zzrf.zzi();
        ArrayList r32 = new ArrayList();
        Iterator r13 = r12.iterator();
    L9:
        if (r13.hasNext() == false) goto L31;
        zzej r42 = (zzej) r13.next();
        zztx r52 = zztx.zzk(zzkh.zzg().zzj(r42.zzc()));     // Catch: Exception -> L27
        int r6 = r52.zzN();
        int r7 = r6 - 1;
        if (r6 == 0) goto L26;
        if (r7 != 0) goto L16;
        r22.zzq(r52.zzf());
    L24:
        r32.add(r42);
        goto L9
    L16:
        if (r7 != 1) goto L18;
        r22.zzr(r52.zzg());
        goto L24
    L18:
        if (r7 == 2) goto L24;
        throw new f();
    L26:
        throw null;
    L27:
        zzei r53 = this.zze;
        if (r53 == null) goto L9;
        r53.zzf(r42);
        goto L9
    L31:
        if ((r22.zzf() + r22.zze()) == 0) goto L6;
        if (this.zzc.zza(((zzrf) r22.zzi()).zzd()) == false) goto L6;
        zzei r14 = this.zze;
        if (r14 == null) goto L6;
        r14.zza(r32);
        goto L6
    L58:
        return;
    }

    private final void zzh() {
        if (zza != null) goto L6;
        Timer r12 = new Timer();
        zza = r12;
        r12.schedule(new zzep(this), 120000, 120000);
        return;
    }

    @Override // com.google.android.recaptcha.internal.zzeo
    public final void zza(zztx r42) {
        zzer r02 = new zzer(this, r42, null);
        F.x(this.zzd, null, r02, 3);
        zzh();
    }
}
