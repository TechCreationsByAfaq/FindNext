package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class Z extends AbstractC1960a {
    public static final Parcelable.Creator<Z> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f4517a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f4518b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f4519c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f4520d;

    static {
        CREATOR = new U(24);
    }

    public Z(long r12, byte[] r32, byte[] r42, byte[] r52) {
        this.f4517a = r12;
        com.google.android.gms.common.internal.I.g(r32);
        this.f4518b = r32;
        com.google.android.gms.common.internal.I.g(r42);
        this.f4519c = r42;
        com.google.android.gms.common.internal.I.g(r52);
        this.f4520d = r52;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof Z) == true) goto L5;
        return false;
    L5:
        Z r72 = (Z) r7;
        long r22 = r72.f4517a;
        if (this.f4517a == r22) goto L8;
    L15:
        return false;
    L8:
        if (Arrays.equals(this.f4518b, r72.f4518b) == false) goto L15;
        if (Arrays.equals(this.f4519c, r72.f4519c) == false) goto L15;
        if (Arrays.equals(this.f4520d, r72.f4520d) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        Long r02 = Long.valueOf(this.f4517a);
        byte[] r12 = this.f4519c;
        byte[] r22 = this.f4520d;
        return Arrays.hashCode(new Object[]{r02, this.f4518b, r12, r22});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 8);
        r42.writeLong(this.f4517a);
        AbstractC1812s.f(r42, 2, this.f4518b, false);
        AbstractC1812s.f(r42, 3, this.f4519c, false);
        AbstractC1812s.f(r42, 4, this.f4520d, false);
        AbstractC1812s.t(r53, r42);
    }
}
