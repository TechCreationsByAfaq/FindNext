package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class v extends AbstractC1960a {
    public static final Parcelable.Creator<v> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5832a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5833b;

    static {
        CREATOR = new P2.i(17);
    }

    public v(int r12, ArrayList r22) {
        this.f5832a = r22;
        this.f5833b = r12;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof v) == true) goto L8;
        return false;
    L8:
        v r53 = (v) r52;
        ArrayList r12 = r53.f5832a;
        if (com.google.android.gms.common.internal.I.j(this.f5832a, r12) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.f5833b != r53.f5833b) goto L13;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5832a, Integer.valueOf(this.f5833b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        com.google.android.gms.common.internal.I.g(r42);
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, this.f5832a, false);
        AbstractC1812s.r(r42, 2, 4);
        r42.writeInt(this.f5833b);
        AbstractC1812s.t(r53, r42);
    }
}
