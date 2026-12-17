package D2;

import B2.d;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class b extends AbstractC1960a {
    public static final Parcelable.Creator<b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f1560a;

    /* renamed from: b, reason: collision with root package name */
    public final a f1561b;

    static {
        CREATOR = new d(5);
    }

    public b(int r12, a r22) {
        this.f1560a = r12;
        this.f1561b = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f1560a);
        AbstractC1812s.l(r52, 2, this.f1561b, r6, false);
        AbstractC1812s.t(r02, r52);
    }

    public b(a r22) {
        this.f1560a = 1;
        this.f1561b = r22;
    }
}
