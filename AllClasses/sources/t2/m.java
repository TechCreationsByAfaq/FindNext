package t2;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class m extends AbstractC1960a {
    public static final Parcelable.Creator<m> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f15522a;

    static {
        CREATOR = new s(0);
    }

    public m(PendingIntent r12) {
        I.g(r12);
        this.f15522a = r12;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof m) == true) goto L7;
        return false;
    L7:
        return I.j(this.f15522a, ((m) r22).f15522a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15522a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f15522a, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
