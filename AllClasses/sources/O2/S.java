package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class S extends AbstractC1960a {
    public static final Parcelable.Creator<S> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4508a;

    static {
        CREATOR = new B2.d(24);
    }

    public S(String r12) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4508a = r12;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof S) == true) goto L7;
        return false;
    L7:
        return this.f4508a.equals(((S) r22).f4508a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4508a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f4508a, false);
        AbstractC1812s.t(r53, r42);
    }
}
