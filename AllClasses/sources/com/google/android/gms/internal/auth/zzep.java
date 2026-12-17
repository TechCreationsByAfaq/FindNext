package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzep {
    private static final zzep zzb = null;
    final zzgu zza;
    private boolean zzc;
    private boolean zzd;

    static {
        zzb = new zzep(true);
    }

    private zzep() {
        this.zza = new zzgk(16);
    }

    public static zzep zza() {
        throw null;
    }

    private static final void zzd(zzeo r42, Object r52) {
        zzhn r02 = r42.zzb();
        zzez.zze(r52);
        zzhn r12 = zzhn.zza;
        zzho r13 = zzho.zza;
        switch(r02.zza().ordinal()) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L6;
            default: goto L29;
        };
    L20:
        boolean r03 = r52 instanceof String;
    L26:
        if (r03 == false) goto L29;
        return;
    L21:
        r03 = r52 instanceof Boolean;
        goto L26
    L22:
        r03 = r52 instanceof Double;
        goto L26
    L23:
        r03 = r52 instanceof Float;
        goto L26
    L24:
        r03 = r52 instanceof Long;
        goto L26
    L25:
        r03 = r52 instanceof Integer;
        goto L26
    L6:
        if ((r52 instanceof zzfw) == false) goto L8;
        return;
    L8:
        if ((r52 instanceof zzfb) == false) goto L29;
        return;
    L11:
        if ((r52 instanceof Integer) == false) goto L13;
        return;
    L13:
        if ((r52 instanceof zzew) == false) goto L29;
        return;
    L16:
        if ((r52 instanceof zzee) == false) goto L18;
        return;
    L18:
        if ((r52 instanceof byte[]) == false) goto L29;
        return;
    L29:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r42.zza()), r42.zzb().zza(), r52.getClass().getName()}));
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        zzep r02 = new zzep();
        int r12 = 0;
    L4:
        if (r12 >= this.zza.zzb()) goto L6;
        Map.Entry r22 = this.zza.zzg(r12);
        r02.zzc((zzeo) r22.getKey(), r22.getValue());
        r12 = r12 + 1;
        goto L4
    L6:
        Iterator r13 = this.zza.zzc().iterator();
    L8:
        if (r13.hasNext() == false) goto L10;
        Map.Entry r23 = (Map.Entry) r13.next();
        r02.zzc((zzeo) r23.getKey(), r23.getValue());
        goto L8
    L10:
        r02.zzd = this.zzd;
        return r02;
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof zzep) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzep) r22).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzc == false) goto L5;
        return;
    L5:
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzc(zzeo r42, Object r52) {
        if (r42.zzc() == true) goto L5;
        zzd(r42, r52);
    L14:
        if ((r52 instanceof zzfb) == false) goto L16;
        this.zzd = true;
    L16:
        this.zza.zze(r42, r52);
        return;
    L5:
        if ((r52 instanceof List) == false) goto L11;
        ArrayList r02 = new ArrayList();
        r02.addAll((List) r52);
        int r53 = r02.size();
        int r12 = 0;
    L7:
        if (r12 >= r53) goto L9;
        zzd(r42, r02.get(r12));
        r12 = r12 + 1;
        goto L7
    L9:
        r52 = r02;
        goto L14
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private zzep(boolean r22) {
        this.zza = new zzgk(0);
        zzb();
        zzb();
    }
}
