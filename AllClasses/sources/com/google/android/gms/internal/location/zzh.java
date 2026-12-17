package com.google.android.gms.internal.location;

import Q2.C0455j;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import java.util.Collections;
import java.util.List;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class zzh extends AbstractC1960a {
    public static final Parcelable.Creator<zzh> CREATOR = null;
    static final List zza = null;
    static final C0455j zzb = null;
    final C0455j zzc;
    final List zzd;
    final String zze;

    static {
        zza = Collections.emptyList();
        if (20000 >= 0) goto L5;
    L7:
        boolean r02 = false;
    L8:
        StringBuilder r52 = new StringBuilder(String.valueOf(20000).length() + 102);
        r52.append("Invalid interval: ");
        r52.append(20000);
        r52.append(" should be greater than or equal to 0. Note: Long.MAX_VALUE is not a valid interval.");
        zzer.zzb(r02, r52.toString());
        zzb = new C0455j(20000, false);
        CREATOR = new zzi();
        return;
    L5:
        if (20000 >= Long.MAX_VALUE) goto L7;
        r02 = true;
        goto L8
    }

    public zzh(C0455j r12, List r22, String r32) {
        this.zzc = r12;
        this.zzd = r22;
        this.zze = r32;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof zzh) == true) goto L5;
        return false;
    L5:
        zzh r43 = (zzh) r42;
        if (I.j(this.zzc, r43.zzc) == true) goto L8;
    L13:
        return false;
    L8:
        if (I.j(this.zzd, r43.zzd) == false) goto L13;
        if (I.j(this.zze, r43.zze) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return this.zzc.hashCode();
    }

    public final String toString() {
        String r02 = String.valueOf(this.zzc);
        String r12 = String.valueOf(this.zzd);
        int r22 = r02.length();
        int r32 = r12.length();
        String r42 = this.zze;
        int r23 = ((r22 + 68) + r32) + 7;
        StringBuilder r33 = new StringBuilder((r23 + String.valueOf(r42).length()) + 2);
        r33.append("DeviceOrientationRequestInternal[deviceOrientationRequest=");
        r33.append(r02);
        r33.append(", clients=");
        r33.append(r12);
        r33.append(", tag='");
        r33.append(r42);
        r33.append("']");
        return r33.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.zzc, r6, false);
        AbstractC1812s.q(r52, 2, this.zzd, false);
        AbstractC1812s.m(r52, 3, this.zze, false);
        AbstractC1812s.t(r02, r52);
    }
}
