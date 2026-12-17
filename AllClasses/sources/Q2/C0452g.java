package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: Q2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0452g extends AbstractC1960a {
    public static final Parcelable.Creator<C0452g> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f5787a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5788b;

    static {
        CREATOR = new P2.i(26);
    }

    public C0452g(int r12, int r22) {
        this.f5787a = r12;
        this.f5788b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0452g) == false) goto L10;
        C0452g r43 = (C0452g) r42;
        int r02 = r43.f5787a;
        if (this.f5787a != r02) goto L10;
        if (this.f5788b != r43.f5788b) goto L10;
        return true;
    L10:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5787a), Integer.valueOf(this.f5788b)});
    }

    public final String toString() {
        int r22 = this.f5787a;
        if (r22 > 22) goto L5;
        if (r22 < 0) goto L5;
    L7:
        if (r22 == 0) goto L34;
        if (r22 != 1) goto L10;
        String r02 = "ON_BICYCLE";
    L35:
        int r23 = String.valueOf(r02).length();
        int r32 = this.f5788b;
        StringBuilder r24 = new StringBuilder((String.valueOf(r32).length() + (r23 + 36)) + 1);
        r24.append("DetectedActivity [type=");
        r24.append(r02);
        r24.append(", confidence=");
        r24.append(r32);
        r24.append("]");
        return r24.toString();
    L10:
        if (r22 != 2) goto L12;
        r02 = "ON_FOOT";
        goto L35
    L12:
        if (r22 == 3) goto L31;
        if (r22 != 4) goto L15;
        r02 = "UNKNOWN";
        goto L35
    L15:
        if (r22 != 5) goto L17;
        r02 = "TILTING";
        goto L35
    L17:
        if (r22 != 7) goto L19;
        r02 = "WALKING";
        goto L35
    L19:
        if (r22 != 8) goto L21;
        r02 = "RUNNING";
        goto L35
    L21:
        if (r22 != 16) goto L23;
        r02 = "IN_ROAD_VEHICLE";
        goto L35
    L23:
        if (r22 == 17) goto L25;
        r02 = Integer.toString(r22);
        goto L35
    L25:
        r02 = "IN_RAIL_VEHICLE";
        goto L35
    L31:
        r02 = "STILL";
        goto L35
    L34:
        r02 = "IN_VEHICLE";
    L5:
        r22 = 4;
        goto L7
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        com.google.android.gms.common.internal.I.g(r32);
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f5787a);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f5788b);
        AbstractC1812s.t(r43, r32);
    }
}
