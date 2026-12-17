package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class P extends AbstractC1960a {
    public static final Parcelable.Creator<P> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final long f4506a;

    static {
        CREATOR = new B2.d(21);
    }

    public P(long r12) {
        this.f4506a = Long.valueOf(r12).longValue();
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof P) == true) goto L6;
        return false;
    L6:
        if (this.f4506a != ((P) r7).f4506a) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f4506a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 8);
        r32.writeLong(this.f4506a);
        AbstractC1812s.t(r43, r32);
    }
}
