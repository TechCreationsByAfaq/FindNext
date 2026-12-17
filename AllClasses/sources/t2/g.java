package t2;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class g extends AbstractC1960a {
    public static final Parcelable.Creator<g> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f15510a;

    static {
        CREATOR = new E(20);
    }

    public g(PendingIntent r12) {
        I.g(r12);
        this.f15510a = r12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f15510a, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
