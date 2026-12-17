package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: Q2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0455j extends AbstractC1960a {
    public static final Parcelable.Creator<C0455j> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f5796a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5797b;

    static {
        CREATOR = new P2.i(28);
    }

    public C0455j(long r12, boolean r32) {
        this.f5796a = r12;
        this.f5797b = r32;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0455j) == true) goto L8;
        return false;
    L8:
        C0455j r82 = (C0455j) r8;
        long r32 = r82.f5796a;
        if (this.f5796a == r32) goto L11;
    L13:
        return false;
    L11:
        if (this.f5797b != r82.f5797b) goto L13;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5796a), Boolean.valueOf(this.f5797b)});
    }

    public final String toString() {
        long r02 = this.f5796a;
        int r22 = String.valueOf(r02).length();
        if (true == this.f5797b) goto L5;
        String r32 = "";
    L6:
        int r52 = r32.length();
        StringBuilder r23 = new StringBuilder((r52 + (r22 + 46)) + 1);
        r23.append("DeviceOrientationRequest[samplingPeriodMicros=");
        r23.append(r02);
        r23.append(r32);
        r23.append("]");
        return r23.toString();
    L5:
        r32 = ", withVelocity";
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 2, 8);
        r32.writeLong(this.f5796a);
        AbstractC1812s.r(r32, 6, 4);
        r32.writeInt(this.f5797b ? 1 : 0);
        AbstractC1812s.t(r43, r32);
    }
}
