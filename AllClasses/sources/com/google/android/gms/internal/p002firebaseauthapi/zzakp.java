package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzakp implements zzaol {
    private final zzakn zza;

    private zzakp(zzakn r22) {
        zzakn r23 = (zzakn) zzalh.zza(r22, "output");
        this.zza = r23;
        r23.zza = this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzb(int r42, List<Double> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzaks) == false) goto L19;
        zzaks r53 = (zzaks) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zza(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzb(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzb(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zza(r52.get(r44).doubleValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzb(r52.get(r22).doubleValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzb(r42, r52.get(r22).doubleValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzc(int r42, List<Integer> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzali) == false) goto L19;
        zzali r53 = (zzali) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zza(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzk(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzh(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zza(r52.get(r44).intValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzk(r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzh(r42, r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzd(int r42, List<Integer> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzali) == false) goto L19;
        zzali r53 = (zzali) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zzb(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzj(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzg(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zzb(r52.get(r44).intValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzj(r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzg(r42, r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zze(int r42, List<Long> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzalx) == false) goto L19;
        zzalx r53 = (zzalx) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zza(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzf(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzf(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zza(r52.get(r44).longValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzf(r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzf(r42, r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzf(int r42, List<Float> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzald) == false) goto L19;
        zzald r53 = (zzald) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zza(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzb(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzb(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zza(r52.get(r44).floatValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzb(r52.get(r22).floatValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzb(r42, r52.get(r22).floatValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzg(int r42, List<Integer> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzali) == false) goto L19;
        zzali r53 = (zzali) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zzc(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzk(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzh(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zzc(r52.get(r44).intValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzk(r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzh(r42, r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzh(int r42, List<Long> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzalx) == false) goto L19;
        zzalx r53 = (zzalx) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zzb(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzh(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzh(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zzb(r52.get(r44).longValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzh(r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzh(r42, r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzi(int r42, List<Integer> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzali) == false) goto L19;
        zzali r53 = (zzali) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zzf(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzj(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzg(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zzf(r52.get(r44).intValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzj(r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzg(r42, r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzj(int r42, List<Long> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzalx) == false) goto L19;
        zzalx r53 = (zzalx) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zzc(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzf(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzf(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zzc(r52.get(r44).longValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzf(r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzf(r42, r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzk(int r42, List<Integer> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzali) == false) goto L19;
        zzali r53 = (zzali) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zzg(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzl(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzi(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zzg(r52.get(r44).intValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzl(r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzi(r42, r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzl(int r42, List<Long> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzalx) == false) goto L19;
        zzalx r53 = (zzalx) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zzd(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzg(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzg(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zzd(r52.get(r44).longValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzg(r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzg(r42, r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzm(int r42, List<Integer> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzali) == false) goto L19;
        zzali r53 = (zzali) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zzi(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzm(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzk(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zzi(r52.get(r44).intValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzm(r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzk(r42, r52.get(r22).intValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzn(int r42, List<Long> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzalx) == false) goto L19;
        zzalx r53 = (zzalx) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zze(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzh(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzh(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zze(r52.get(r44).longValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzh(r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzh(r42, r52.get(r22).longValue());
        r22 = r22 + 1;
        goto L30
    }

    public static zzakp zza(zzakn r12) {
        zzakp r02 = r12.zza;
        if (r02 == null) goto L6;
        return r02;
    L6:
        return new zzakp(r12);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r22, boolean r32) {
        this.zza.zzb(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r42, List<Boolean> r52, boolean r6) {
        int r22 = 0;
        if ((r52 instanceof zzajt) == false) goto L19;
        zzajt r53 = (zzajt) r52;
        if (r6 == false) goto L16;
        this.zza.zzj(r42, 2);
        int r43 = 0;
        int r62 = 0;
    L8:
        if (r43 >= r53.size()) goto L10;
        r62 = r62 + zzakn.zza(r53.zzb(r43));
        r43 = r43 + 1;
        goto L8
    L10:
        this.zza.zzm(r62);
    L12:
        if (r22 >= r53.size()) goto L14;
        this.zza.zzb(r53.zzb(r22));
        r22 = r22 + 1;
        goto L12
    L14:
        return;
    L16:
        if (r22 >= r53.size()) goto L18;
        this.zza.zzb(r42, r53.zzb(r22));
        r22 = r22 + 1;
        goto L16
    L18:
        return;
    L19:
        if (r6 == false) goto L30;
        this.zza.zzj(r42, 2);
        int r44 = 0;
        int r63 = 0;
    L22:
        if (r44 >= r52.size()) goto L24;
        r63 = r63 + zzakn.zza(r52.get(r44).booleanValue());
        r44 = r44 + 1;
        goto L22
    L24:
        this.zza.zzm(r63);
    L26:
        if (r22 >= r52.size()) goto L28;
        this.zza.zzb(r52.get(r22).booleanValue());
        r22 = r22 + 1;
        goto L26
    L28:
        return;
    L30:
        if (r22 >= r52.size()) goto L32;
        this.zza.zzb(r42, r52.get(r22).booleanValue());
        r22 = r22 + 1;
        goto L30
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzb(int r22, int r32) {
        this.zza.zzg(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzd(int r22, int r32) {
        this.zza.zzg(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zze(int r22, int r32) {
        this.zza.zzi(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzf(int r22, int r32) {
        this.zza.zzk(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzb(int r22, long r32) {
        this.zza.zzh(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zze(int r22, long r32) {
        this.zza.zzh(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzd(int r22, long r32) {
        this.zza.zzg(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzb(int r32, Object r42, zzanb r52) {
        zzajm r43 = (zzajm) r42;
        this.zza.zzj(r32, 2);
        this.zza.zzm(r43.zza(r52));
        r52.zza(r43, this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r22, zzajv r32) {
        this.zza.zzc(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzc(int r22, int r32) {
        this.zza.zzh(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r42, List<zzajv> r52) {
        int r02 = 0;
    L4:
        if (r02 >= r52.size()) goto L6;
        this.zza.zzc(r42, r52.get(r02));
        r02 = r02 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzc(int r22, long r32) {
        this.zza.zzf(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r22, double r32) {
        this.zza.zzb(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzb(int r32, List<?> r42, zzanb r52) {
        int r02 = 0;
    L4:
        if (r02 >= r42.size()) goto L6;
        zzb(r32, r42.get(r02), r52);
        r02 = r02 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    @Deprecated
    public final void zza(int r32) {
        this.zza.zzj(r32, 4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r22, int r32) {
        this.zza.zzh(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    @Deprecated
    public final void zzb(int r32) {
        this.zza.zzj(r32, 3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zzb(int r52, List<String> r6) {
        int r12 = 0;
        if ((r6 instanceof zzalt) == false) goto L14;
        zzalt r02 = (zzalt) r6;
    L6:
        if (r12 >= r6.size()) goto L12;
        Object r22 = r02.zza(r12);
        if ((r22 instanceof String) == false) goto L10;
        this.zza.zzb(r52, (String) r22);
    L11:
        r12 = r12 + 1;
        goto L6
    L10:
        this.zza.zzc(r52, (zzajv) r22);
        goto L11
    L12:
        return;
    L14:
        if (r12 >= r6.size()) goto L16;
        this.zza.zzb(r52, r6.get(r12));
        r12 = r12 + 1;
        goto L14
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r22, long r32) {
        this.zza.zzf(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r22, float r32) {
        this.zza.zzb(r22, r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r32, Object r42, zzanb r52) {
        this.zza.zzj(r32, 3);
        r52.zza((zzajm) r42, this);
        this.zza.zzj(r32, 4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r32, List<?> r42, zzanb r52) {
        int r02 = 0;
    L4:
        if (r02 >= r42.size()) goto L6;
        zza(r32, r42.get(r02), r52);
        r02 = r02 + 1;
        goto L4
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final <K, V> void zza(int r52, zzamd<K, V> r6, Map<K, V> r7) {
        Iterator<Map.Entry<K, V>> r72 = r7.entrySet().iterator();
    L4:
        if (r72.hasNext() == false) goto L6;
        Map.Entry<K, V> r02 = r72.next();
        this.zza.zzj(r52, 2);
        this.zza.zzm(zzame.zza(r6, r02.getKey(), r02.getValue()));
        zzame.zza(this.zza, r6, r02.getKey(), r02.getValue());
        goto L4
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r22, Object r32) {
        if ((r32 instanceof zzajv) == false) goto L6;
        this.zza.zzd(r22, (zzajv) r32);
        return;
    L6:
        this.zza.zzb(r22, (zzamm) r32);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaol
    public final void zza(int r22, String r32) {
        this.zza.zzb(r22, r32);
    }
}
