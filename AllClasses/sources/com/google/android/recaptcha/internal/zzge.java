package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class zzge {
    private final Map zza;
    private final Set zzb;

    public zzge() {
        this.zza = new LinkedHashMap();
        this.zzb = new LinkedHashSet();
    }

    private final List zzh(List r32) {
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r32));
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L6;
        r02.add(zza((zzue) r33.next()));
        goto L4
    L6:
        return r02;
    }

    public final Object zza(zzue r7) {
        int r02 = r7.zzS();
        int r12 = r02 - 1;
        if (r02 != 0) goto L5;
        throw null;
    L5:
        switch(r12) {
            case 0: goto L41;
            case 1: goto L39;
            case 2: goto L32;
            case 3: goto L27;
            case 4: goto L20;
            case 5: goto L19;
            case 6: goto L17;
            case 7: goto L15;
            case 8: goto L17;
            case 9: goto L13;
            case 10: goto L11;
            case 11: goto L9;
            case 12: goto L43;
            default: goto L7;
        };
    L20:
        int r72 = r7.zzj();
        if (r72 < (-32768)) goto L26;
        if (r72 > 32767) goto L26;
        return Short.valueOf((short) r72);
    L26:
        throw new zzce(4, 6, null);
    L27:
        String r73 = r7.zzO();
        if (r73.length() != 1) goto L31;
        return Character.valueOf(r73.charAt(0));
    L31:
        throw new zzce(4, 6, null);
    L32:
        byte[] r74 = r7.zzM().zzl();
        if (r74.length != 1) goto L37;
        return Byte.valueOf(r74[0]);
    L37:
        throw new zzce(4, 6, null);
    L43:
        return null;
    L7:
        throw new zzce(4, 5, null);
    L9:
        return r7.zzP();
    L11:
        return Double.valueOf(r7.zzf());
    L13:
        return Float.valueOf(r7.zzg());
    L15:
        return Long.valueOf(r7.zzl());
    L17:
        throw new zzce(4, 6, null);
    L19:
        return Integer.valueOf(r7.zzk());
    L39:
        return Boolean.valueOf(r7.zzQ());
    L41:
        return this.zza.get(Integer.valueOf(r7.zzi()));
    }

    public final Object zzb(int r22) {
        return this.zza.remove(Integer.valueOf(r22));
    }

    public final void zzc() {
        this.zza.clear();
    }

    public final void zzd(int r12, Object r22) {
        zze(173, r22);
        this.zzb.add(173);
    }

    public final void zze(int r22, Object r32) {
        this.zza.put(Integer.valueOf(r22), r32);
    }

    public final Class[] zzf(List r32) {
        List r33 = zzh(r32);
        ArrayList r02 = new ArrayList(AbstractC1547m.i0(r33));
        Iterator r34 = r33.iterator();
    L4:
        if (r34.hasNext() == false) goto L7;
        r02.add(zzgc.zza(r34.next()));
        goto L4
    L7:
        return (Class[]) r02.toArray(new Class[0]);
    }

    public final Object[] zzg(List r22) {
        return zzh(r22).toArray(new Object[0]);
    }
}
