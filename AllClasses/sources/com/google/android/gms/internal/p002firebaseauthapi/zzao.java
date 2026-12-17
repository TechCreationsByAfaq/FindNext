package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class zzao<K, V> {
    zzan zza;
    private Object[] zzb;
    private int zzc;

    public zzao() {
        this(4);
    }

    public final zzao<K, V> zza(Iterable<? extends Map.Entry<? extends K, ? extends V>> r6) {
        if ((r6 instanceof Collection) == false) goto L5;
        int r02 = this.zzc;
        zza(((Collection) r6).size() + r02);
    L5:
        Iterator<? extends Map.Entry<? extends K, ? extends V>> r62 = r6.iterator();
    L7:
        if (r62.hasNext() == false) goto L9;
        Map.Entry<? extends K, ? extends V> r03 = r62.next();
        K r12 = r03.getKey();
        V r04 = r03.getValue();
        zza(this.zzc + 1);
        zzae.zza(r12, r04);
        Object[] r22 = this.zzb;
        int r32 = this.zzc;
        r22[r32 * 2] = r12;
        r22[(r32 * 2) + 1] = r04;
        this.zzc = r32 + 1;
        goto L7
    L9:
        return this;
    }

    public zzao(int r12) {
        this.zzb = new Object[r12 * 2];
        this.zzc = 0;
    }

    public final zzal<K, V> zza() {
        zzan r02 = this.zza;
        if (r02 != null) goto L10;
        zzas r03 = zzas.zza(this.zzc, this.zzb, this);
        zzan r12 = this.zza;
        if (r12 != null) goto L8;
        return r03;
    L8:
        throw r12.zza();
    L10:
        throw r02.zza();
    }

    private final void zza(int r32) {
        int r33 = r32 << 1;
        Object[] r02 = this.zzb;
        if (r33 <= r02.length) goto L6;
        this.zzb = Arrays.copyOf(r02, zzai.zza(r02.length, r33));
        return;
    }
}
