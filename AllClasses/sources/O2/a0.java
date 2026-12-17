package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class a0 extends AbstractC1960a {
    public static final Parcelable.Creator<a0> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4521a;

    static {
        CREATOR = new U(25);
    }

    public a0(ArrayList r12) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4521a = r12;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof a0) == true) goto L5;
        return false;
    L5:
        a0 r43 = (a0) r42;
        ArrayList r02 = r43.f4521a;
        ArrayList r22 = this.f4521a;
        if (r22.containsAll(r02) == true) goto L8;
    L11:
        return false;
    L8:
        if (r43.f4521a.containsAll(r22) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f4521a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, this.f4521a, false);
        AbstractC1812s.t(r53, r42);
    }
}
