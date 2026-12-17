package com.google.android.gms.internal.fido;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zzbc extends zzav implements Set {
    private transient zzaz zza;

    public zzbc() {
    }

    private static zzbc zzf(int r13, Object... r14) {
        if (r13 == 0) goto L30;
        if (r13 == 1) goto L27;
        int r22 = zzh(r13);
        Object[] r6 = new Object[r22];
        int r7 = r22 - 1;
        int r32 = 0;
        int r52 = 0;
        int r8 = 0;
    L6:
        if (r32 >= r13) goto L15;
        Object r42 = r14[r32];
        zzbq.zza(r42, r32);
        int r9 = r42.hashCode();
        int r10 = zzau.zza(r9);
    L8:
        int r11 = r10 & r7;
        Object r12 = r6[r11];
        if (r12 == null) goto L10;
        if (r12.equals(r42) == true) goto L14;
        r10 = r10 + 1;
    L14:
        r32 = r32 + 1;
        goto L6
    L10:
        r14[r8] = r42;
        r6[r11] = r42;
        r52 = r52 + r9;
        r8 = r8 + 1;
        goto L14
    L15:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L20;
        Object r132 = r14[0];
        r132.getClass();
        return new zzby(r132);
    L20:
        if (zzh(r8) < (r22 / 2)) goto L26;
        if (r8 > 0) goto L24;
        r14 = Arrays.copyOf(r14, r8);
    L24:
        return new zzbt(r14, r52, r6, r7, r8);
    L26:
        return zzf(r8, r14);
    L27:
        Object r133 = r14[0];
        r133.getClass();
        return new zzby(r133);
    L30:
        return zzbt.zza;
    }

    public static int zzh(int r52) {
        int r53 = Math.max(r52, 2);
        if (r53 >= 751619276) goto L10;
        int r02 = Integer.highestOneBit(r53 - 1);
    L5:
        r02 = r02 + r02;
        if ((r02 * 0.7d) < r53) goto L5;
        return r02;
    L10:
        if (r53 >= 1073741824) goto L13;
        return 1073741824;
    L13:
        throw new IllegalArgumentException("collection too large");
    }

    public static zzbc zzk(Object r32, Object r42) {
        return zzf(2, new Object[]{r32, r42});
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof zzbc) == true) goto L8;
    L15:
        if (r52 != this) goto L18;
        return true;
    L18:
        if ((r52 instanceof Set) == false) goto L25;
        Set r53 = (Set) r52;
        if (size() != r53.size()) goto L25;
        if (containsAll(r53) == false) goto L25;
        return true;
    L25:
        return false;
    L8:
        if (zzg() == false) goto L15;
        if (((zzbc) r52).zzg() == false) goto L15;
        if (hashCode() == r52.hashCode()) goto L15;
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzbx.zza(this);
    }

    @Override // com.google.android.gms.internal.fido.zzav, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.fido.zzav
    public abstract zzcb zzd();

    public boolean zzg() {
        return false;
    }

    public zzaz zzi() {
        zzaz r02 = this.zza;
        if (r02 != null) goto L6;
        zzaz r03 = zzj();
        this.zza = r03;
        return r03;
    L6:
        return r02;
    }

    public zzaz zzj() {
        Object[] r02 = toArray();
        int r12 = zzaz.zzd;
        return zzaz.zzh(r02, r02.length);
    }
}
