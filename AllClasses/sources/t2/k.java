package t2;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class k extends AbstractC1960a {
    public static final Parcelable.Creator<k> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f15518a;

    static {
        CREATOR = new E(28);
    }

    public k(PendingIntent r12) {
        this.f15518a = r12;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof k) == true) goto L7;
        return false;
    L7:
        return I.j(this.f15518a, ((k) r22).f15518a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15518a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f15518a, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
