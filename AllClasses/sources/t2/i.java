package t2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class i extends AbstractC1960a {
    public static final Parcelable.Creator<i> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f15511a;

    static {
        CREATOR = new E(21);
    }

    public i(int r12) {
        this.f15511a = r12;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof i) == true) goto L7;
        return false;
    L7:
        return I.j(Integer.valueOf(this.f15511a), Integer.valueOf(((i) r22).f15511a));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15511a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f15511a);
        AbstractC1812s.t(r43, r32);
    }
}
