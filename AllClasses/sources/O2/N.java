package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class N extends AbstractC1960a {
    public static final Parcelable.Creator<N> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4502a;

    static {
        CREATOR = new U(9);
    }

    public N(ArrayList r12) {
        this.f4502a = r12;
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof N) == true) goto L5;
        return false;
    L5:
        N r53 = (N) r52;
        ArrayList r22 = this.f4502a;
        if (r22 == null) goto L8;
    L11:
        if (r22 == null) goto L20;
        ArrayList r32 = r53.f4502a;
        if (r32 != null) goto L15;
        return false;
    L15:
        if (r22.containsAll(r32) == true) goto L17;
        return false;
    L17:
        if (r53.f4502a.containsAll(r22) == true) goto L19;
        return false;
    L19:
        return true;
    L20:
        return false;
    L8:
        if (r53.f4502a == null) goto L19;
        goto L11
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f4502a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, this.f4502a, false);
        AbstractC1812s.t(r53, r42);
    }
}
