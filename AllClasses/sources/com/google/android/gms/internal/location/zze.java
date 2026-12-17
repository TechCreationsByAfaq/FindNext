package com.google.android.gms.internal.location;

import K5.m;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zze extends AbstractC1960a {
    public static final Parcelable.Creator<zze> CREATOR = null;
    public static final zzd zza = null;
    private final int zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final List zzf;
    private final zze zzg;

    static {
        zza = new zzd(null);
        CREATOR = new zzf();
        Process.myUid();
        Process.myPid();
    }

    @InterfaceC1501a
    public zze(int r22, String r32, String r42, String r52, List r6, zze r7) {
        l.g(r32, "packageName");
        if (r7 != null) goto L5;
    L9:
        this.zzb = r22;
        this.zzc = r32;
        this.zzd = r42;
        List r23 = null;
        if (r52 != null) goto L14;
        if (r7 == null) goto L13;
        r52 = r7.zze;
        goto L14
    L13:
        r52 = null;
    L14:
        this.zze = r52;
        if (r6 != null) goto L21;
        if (r7 == null) goto L18;
        r23 = r7.zzf;
    L18:
        r6 = r23;
        if (r6 != null) goto L21;
        r6 = zzex.zzi();
        l.f(r6, "of(...)");
    L21:
        zzex r24 = zzex.zzj(r6);
        l.f(r24, "copyOf(...)");
        this.zzf = r24;
        this.zzg = r7;
        return;
    L5:
        if (r7.zza() == false) goto L9;
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zze) == false) goto L18;
        zze r43 = (zze) r42;
        if (this.zzb != r43.zzb) goto L18;
        if (l.c(this.zzc, r43.zzc) == false) goto L18;
        if (l.c(this.zzd, r43.zzd) == false) goto L18;
        if (l.c(this.zze, r43.zze) == false) goto L18;
        if (l.c(this.zzg, r43.zzg) == false) goto L18;
        if (l.c(this.zzf, r43.zzf) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zzb), this.zzc, this.zzd, this.zze, this.zzg});
    }

    public final String toString() {
        int r02 = this.zzc.length() + 18;
        String r12 = this.zzd;
        int r22 = 0;
        if (r12 == null) goto L5;
        int r13 = r12.length();
    L6:
        StringBuilder r14 = new StringBuilder(r02 + r13);
        r14.append(this.zzb);
        r14.append("/");
        r14.append(this.zzc);
        String r32 = this.zzd;
        if (r32 == null) goto L14;
        r14.append("[");
        if (m.i0(r32, this.zzc, false) == false) goto L11;
        String r42 = this.zzc;
        r14.append(r32, r42.length(), r32.length());
    L12:
        r14.append("]");
        goto L14
    L11:
        r14.append(r32);
    L14:
        if (this.zze == null) goto L19;
        r14.append("/");
        String r03 = this.zze;
        if (r03 == null) goto L18;
        r22 = r03.hashCode();
    L18:
        r14.append(Integer.toHexString(r22));
    L19:
        String r04 = r14.toString();
        l.f(r04, "toString(...)");
        return r04;
    L5:
        r13 = 0;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        l.g(r6, "dest");
        int r02 = this.zzb;
        int r12 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(r02);
        AbstractC1812s.m(r6, 3, this.zzc, false);
        AbstractC1812s.m(r6, 4, this.zzd, false);
        AbstractC1812s.m(r6, 6, this.zze, false);
        AbstractC1812s.l(r6, 7, this.zzg, r7, false);
        AbstractC1812s.q(r6, 8, this.zzf, false);
        AbstractC1812s.t(r12, r6);
    }

    public final boolean zza() {
        if (this.zzg == null) goto L6;
        return true;
    L6:
        return false;
    }
}
