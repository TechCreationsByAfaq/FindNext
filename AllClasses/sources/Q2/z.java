package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class z extends AbstractC1960a {
    public static final Parcelable.Creator<z> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f5842a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5843b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5844c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5845d;

    static {
        CREATOR = new P2.i(18);
    }

    public z(int r7, int r8, int r9, int r10) {
        boolean r12 = true;
        if (r7 < 0) goto L6;
        if (r7 > 23) goto L6;
        boolean r32 = true;
    L7:
        com.google.android.gms.common.internal.I.i("Start hour must be in range [0, 23].", r32);
        if (r8 < 0) goto L11;
        if (r8 > 59) goto L11;
        boolean r42 = true;
    L12:
        com.google.android.gms.common.internal.I.i("Start minute must be in range [0, 59].", r42);
        if (r9 < 0) goto L16;
        if (r9 > 23) goto L16;
        boolean r02 = true;
    L17:
        com.google.android.gms.common.internal.I.i("End hour must be in range [0, 23].", r02);
        if (r10 < 0) goto L21;
        if (r10 > 59) goto L21;
        boolean r03 = true;
    L22:
        com.google.android.gms.common.internal.I.i("End minute must be in range [0, 59].", r03);
        if ((((r7 + r8) + r9) + r10) > 0) goto L26;
        r12 = false;
    L26:
        com.google.android.gms.common.internal.I.i("Parameters can't be all 0.", r12);
        this.f5842a = r7;
        this.f5843b = r8;
        this.f5844c = r9;
        this.f5845d = r10;
        return;
    L21:
        r03 = false;
    L16:
        r02 = false;
    L11:
        r42 = false;
    L6:
        r32 = false;
        goto L7
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof z) == true) goto L8;
        return false;
    L8:
        z r53 = (z) r52;
        int r12 = r53.f5842a;
        if (this.f5842a == r12) goto L11;
    L17:
        return false;
    L11:
        if (this.f5843b != r53.f5843b) goto L17;
        if (this.f5844c != r53.f5844c) goto L17;
        if (this.f5845d != r53.f5845d) goto L17;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5842a), Integer.valueOf(this.f5843b), Integer.valueOf(this.f5844c), Integer.valueOf(this.f5845d)});
    }

    public final String toString() {
        int r02 = this.f5842a;
        int r12 = String.valueOf(r02).length();
        int r22 = this.f5843b;
        int r32 = String.valueOf(r22).length();
        int r42 = this.f5844c;
        int r52 = String.valueOf(r42).length();
        int r6 = this.f5845d;
        int r13 = ((((r12 + 50) + r32) + 10) + r52) + 12;
        StringBuilder r33 = new StringBuilder((r13 + String.valueOf(r6).length()) + 1);
        r33.append("UserPreferredSleepWindow [startHour=");
        r33.append(r02);
        r33.append(", startMinute=");
        r33.append(r22);
        r33.append(", endHour=");
        r33.append(r42);
        r33.append(", endMinute=");
        r33.append(r6);
        r33.append("]");
        return r33.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        com.google.android.gms.common.internal.I.g(r32);
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f5842a);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f5843b);
        AbstractC1812s.r(r32, 3, 4);
        r32.writeInt(this.f5844c);
        AbstractC1812s.r(r32, 4, 4);
        r32.writeInt(this.f5845d);
        AbstractC1812s.t(r43, r32);
    }
}
