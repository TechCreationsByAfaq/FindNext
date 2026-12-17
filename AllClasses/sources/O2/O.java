package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class O extends AbstractC1960a {
    public static final Parcelable.Creator<O> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f4503a;

    /* renamed from: b, reason: collision with root package name */
    public final short f4504b;

    /* renamed from: c, reason: collision with root package name */
    public final short f4505c;

    static {
        CREATOR = new U(11);
    }

    public O(int r12, short r22, short r32) {
        this.f4503a = r12;
        this.f4504b = r22;
        this.f4505c = r32;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof O) == true) goto L5;
        return false;
    L5:
        O r43 = (O) r42;
        int r02 = r43.f4503a;
        if (this.f4503a == r02) goto L8;
    L13:
        return false;
    L8:
        if (this.f4504b != r43.f4504b) goto L13;
        if (this.f4505c != r43.f4505c) goto L13;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4503a), Short.valueOf(this.f4504b), Short.valueOf(this.f4505c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f4503a);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f4504b);
        AbstractC1812s.r(r32, 3, 4);
        r32.writeInt(this.f4505c);
        AbstractC1812s.t(r43, r32);
    }
}
