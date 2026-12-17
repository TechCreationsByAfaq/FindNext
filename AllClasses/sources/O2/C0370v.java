package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: O2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0370v extends AbstractC1960a {
    public static final Parcelable.Creator<C0370v> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4570a;

    static {
        CREATOR = new U(28);
    }

    public C0370v(String r12) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4570a = r12;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof C0370v) == true) goto L7;
        return false;
    L7:
        return this.f4570a.equals(((C0370v) r22).f4570a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4570a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 2, this.f4570a, false);
        AbstractC1812s.t(r53, r42);
    }
}
