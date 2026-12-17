package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class zzfg extends zzfk {
    private static final Class zza = null;

    static {
        zza = Collections.unmodifiableList(Collections.emptyList()).getClass();
    }

    public /* synthetic */ zzfg(zzff r12) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.zzfk
    public final void zza(Object r42, long r52) {
        List r02 = (List) zzhi.zzf(r42, r52);
        if ((r02 instanceof zzfe) == false) goto L6;
        Object r03 = ((zzfe) r02).zze();
    L17:
        zzhi.zzp(r42, r52, r03);
        return;
    L6:
        if (zza.isAssignableFrom(r02.getClass()) == false) goto L9;
        return;
    L9:
        if ((r02 instanceof zzgd) == true) goto L11;
    L16:
        r03 = Collections.unmodifiableList(r02);
        goto L17
    L11:
        if ((r02 instanceof zzey) == false) goto L16;
        zzey r04 = (zzey) r02;
        if (r04.zzc() == false) goto L19;
        r04.zzb();
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzfk
    public final void zzb(Object r52, Object r6, long r7) {
        List r62 = (List) zzhi.zzf(r6, r7);
        int r02 = r62.size();
        List r12 = (List) zzhi.zzf(r52, r7);
        if (r12.isEmpty() == false) goto L15;
        if ((r12 instanceof zzfe) == false) goto L8;
        r12 = new zzfd(r02);
    L13:
        zzhi.zzp(r52, r7, r12);
    L28:
        int r03 = r12.size();
        int r22 = r62.size();
        if (r03 <= 0) goto L32;
        if (r22 <= 0) goto L32;
        r12.addAll(r62);
    L32:
        if (r03 <= 0) goto L35;
        r62 = r12;
    L35:
        zzhi.zzp(r52, r7, r62);
        return;
    L8:
        if ((r12 instanceof zzgd) == true) goto L10;
    L12:
        r12 = new ArrayList(r02);
        goto L13
    L10:
        if ((r12 instanceof zzey) == false) goto L12;
        r12 = ((zzey) r12).zzd(r02);
        goto L13
    L15:
        if (zza.isAssignableFrom(r12.getClass()) == false) goto L19;
        ArrayList r23 = new ArrayList(r12.size() + r02);
        r23.addAll(r12);
        zzhi.zzp(r52, r7, r23);
        zzfd r24 = r23;
    L17:
        r12 = r24;
        goto L28
    L19:
        if ((r12 instanceof zzhd) == false) goto L22;
        zzfd r25 = new zzfd(r12.size() + r02);
        int r04 = r25.size();
        r25.addAll(r04, (zzhd) r12);
        zzhi.zzp(r52, r7, r25);
        r24 = r25;
        goto L17
    L22:
        if ((r12 instanceof zzgd) == false) goto L28;
        if ((r12 instanceof zzey) == false) goto L28;
        zzey r26 = (zzey) r12;
        if (r26.zzc() == true) goto L28;
        r12 = r26.zzd(r12.size() + r02);
        zzhi.zzp(r52, r7, r12);
        goto L28
    }

    private zzfg() {
        super(null);
    }
}
