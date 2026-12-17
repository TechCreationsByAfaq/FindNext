package com.google.android.gms.location;

import P2.i;
import Q2.y;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class LocationAvailability extends AbstractC1960a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f10496a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10497b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10498c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10499d;

    /* renamed from: e, reason: collision with root package name */
    public final y[] f10500e;

    static {
        CREATOR = new i(9);
    }

    public LocationAvailability(int r22, int r32, int r42, long r52, y[] r7) {
        int r02 = 1000;
        if (r22 >= 1000) goto L5;
        r02 = 0;
    L5:
        this.f10499d = r02;
        this.f10496a = r32;
        this.f10497b = r42;
        this.f10498c = r52;
        this.f10500e = r7;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof LocationAvailability) == false) goto L16;
        LocationAvailability r72 = (LocationAvailability) r7;
        int r02 = r72.f10496a;
        if (this.f10496a != r02) goto L16;
        if (this.f10497b != r72.f10497b) goto L16;
        if (this.f10498c != r72.f10498c) goto L16;
        if (this.f10499d != r72.f10499d) goto L16;
        if (Arrays.equals(this.f10500e, r72.f10500e) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10499d)});
    }

    public final String toString() {
        if (this.f10499d >= 1000) goto L5;
        boolean r02 = true;
    L6:
        StringBuilder r22 = new StringBuilder(String.valueOf(r02).length() + 22);
        r22.append("LocationAvailability[");
        r22.append(r02);
        r22.append("]");
        return r22.toString();
    L5:
        r02 = false;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        int r02 = AbstractC1812s.s(20293, r7);
        int r12 = 1;
        AbstractC1812s.r(r7, 1, 4);
        r7.writeInt(this.f10496a);
        AbstractC1812s.r(r7, 2, 4);
        r7.writeInt(this.f10497b);
        AbstractC1812s.r(r7, 3, 8);
        r7.writeLong(this.f10498c);
        AbstractC1812s.r(r7, 4, 4);
        int r32 = this.f10499d;
        r7.writeInt(r32);
        AbstractC1812s.p(r7, 5, this.f10500e, r8);
        if (r32 < 1000) goto L6;
        r12 = 0;
    L6:
        AbstractC1812s.r(r7, 6, 4);
        r7.writeInt(r12);
        AbstractC1812s.t(r02, r7);
    }
}
