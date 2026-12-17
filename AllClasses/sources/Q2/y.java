package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class y extends AbstractC1960a {
    public static final Parcelable.Creator<y> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f5838a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5839b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5840c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5841d;

    static {
        CREATOR = new P2.i(16);
    }

    public y(int r12, int r22, long r32, long r52) {
        this.f5838a = r12;
        this.f5839b = r22;
        this.f5840c = r32;
        this.f5841d = r52;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof y) == false) goto L14;
        y r72 = (y) r7;
        int r02 = r72.f5838a;
        if (this.f5838a != r02) goto L14;
        if (this.f5839b != r72.f5839b) goto L14;
        if (this.f5840c != r72.f5840c) goto L14;
        if (this.f5841d != r72.f5841d) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5839b), Integer.valueOf(this.f5838a), Long.valueOf(this.f5841d), Long.valueOf(this.f5840c)});
    }

    public final String toString() {
        int r02 = this.f5838a;
        int r12 = String.valueOf(r02).length();
        int r22 = this.f5839b;
        int r32 = String.valueOf(r22).length();
        long r42 = this.f5841d;
        int r6 = String.valueOf(r42).length();
        long r7 = this.f5840c;
        int r13 = ((((r12 + 50) + r32) + 18) + r6) + 17;
        StringBuilder r33 = new StringBuilder(r13 + String.valueOf(r7).length());
        r33.append("NetworkLocationStatus: Wifi status: ");
        r33.append(r02);
        r33.append(" Cell status: ");
        r33.append(r22);
        r33.append(" elapsed time NS: ");
        r33.append(r42);
        r33.append(" system time ms: ");
        r33.append(r7);
        return r33.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r72 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f5838a);
        AbstractC1812s.r(r6, 2, 4);
        r6.writeInt(this.f5839b);
        AbstractC1812s.r(r6, 3, 8);
        r6.writeLong(this.f5840c);
        AbstractC1812s.r(r6, 4, 8);
        r6.writeLong(this.f5841d);
        AbstractC1812s.t(r72, r6);
    }
}
