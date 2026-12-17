package B2;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class b extends AbstractC1960a {
    public static final Parcelable.Creator<b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f504a;

    static {
        CREATOR = new d(1);
    }

    public b(PendingIntent r12) {
        this.f504a = r12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f504a, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
