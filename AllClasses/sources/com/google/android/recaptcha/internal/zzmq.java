package com.google.android.recaptcha.internal;

import java.util.Map;

/* loaded from: classes.dex */
final class zzmq extends zzmp {
    public zzmq() {
    }

    @Override // com.google.android.recaptcha.internal.zzmp
    public final void zza(Object r12) {
        ((zzna) r12).zzb.zzg();
    }

    @Override // com.google.android.recaptcha.internal.zzmp
    public final void zzb(zzpy r42, Map.Entry r52) {
        zznb r02 = (zznb) r52.getKey();
        zzpw r12 = zzpw.zza;
        switch(r02.zzb.ordinal()) {
            case 0: goto L39;
            case 1: goto L37;
            case 2: goto L35;
            case 3: goto L33;
            case 4: goto L31;
            case 5: goto L29;
            case 6: goto L27;
            case 7: goto L25;
            case 8: goto L23;
            case 9: goto L21;
            case 10: goto L19;
            case 11: goto L17;
            case 12: goto L15;
            case 13: goto L13;
            case 14: goto L11;
            case 15: goto L9;
            case 16: goto L7;
            case 17: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        r42.zzD(r02.zza, ((Long) r52.getValue()).longValue());
        return;
    L7:
        r42.zzB(r02.zza, ((Integer) r52.getValue()).intValue());
        return;
    L9:
        r42.zzz(r02.zza, ((Long) r52.getValue()).longValue());
        return;
    L11:
        r42.zzx(r02.zza, ((Integer) r52.getValue()).intValue());
        return;
    L13:
        r42.zzr(r02.zza, ((Integer) r52.getValue()).intValue());
        return;
    L15:
        r42.zzI(r02.zza, ((Integer) r52.getValue()).intValue());
        return;
    L17:
        r42.zzd(r02.zza, (zzle) r52.getValue());
        return;
    L19:
        r42.zzv(r02.zza, r52.getValue(), zzos.zza().zzb(r52.getValue().getClass()));
        return;
    L21:
        r42.zzq(r02.zza, r52.getValue(), zzos.zza().zzb(r52.getValue().getClass()));
        return;
    L23:
        r42.zzG(r02.zza, (String) r52.getValue());
        return;
    L25:
        r42.zzb(r02.zza, ((Boolean) r52.getValue()).booleanValue());
        return;
    L27:
        r42.zzk(r02.zza, ((Integer) r52.getValue()).intValue());
        return;
    L29:
        r42.zzm(r02.zza, ((Long) r52.getValue()).longValue());
        return;
    L31:
        r42.zzr(r02.zza, ((Integer) r52.getValue()).intValue());
        return;
    L33:
        r42.zzK(r02.zza, ((Long) r52.getValue()).longValue());
        return;
    L35:
        r42.zzt(r02.zza, ((Long) r52.getValue()).longValue());
        return;
    L37:
        r42.zzo(r02.zza, ((Float) r52.getValue()).floatValue());
        return;
    L39:
        r42.zzf(r02.zza, ((Double) r52.getValue()).doubleValue());
    }
}
