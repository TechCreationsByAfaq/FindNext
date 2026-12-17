package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.location.zze;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class w extends AbstractC1960a {
    public static final Parcelable.Creator<w> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5834a;

    /* renamed from: b, reason: collision with root package name */
    public final zze f5835b;

    static {
        CREATOR = new P2.i(10);
    }

    public w(boolean r12, zze r22) {
        this.f5834a = r12;
        this.f5835b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof w) == true) goto L5;
        return false;
    L5:
        w r43 = (w) r42;
        boolean r02 = r43.f5834a;
        if (this.f5834a == r02) goto L8;
    L11:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f5835b, r43.f5835b) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5834a)});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append("LocationAvailabilityRequest[");
        if (this.f5834a == false) goto L5;
        r02.append("bypass, ");
    L5:
        zze r12 = this.f5835b;
        if (r12 == null) goto L8;
        r02.append("impersonation=");
        r02.append(r12);
        r02.append(", ");
    L8:
        r02.setLength(r02.length() - 2);
        r02.append(']');
        return r02.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f5834a ? 1 : 0);
        AbstractC1812s.l(r52, 2, this.f5835b, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
