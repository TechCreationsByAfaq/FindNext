package E2;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class g extends AbstractC1960a {
    public static final Parcelable.Creator<g> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f2188a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2189b;

    /* renamed from: c, reason: collision with root package name */
    public final a f2190c;

    static {
        CREATOR = new B2.d(8);
    }

    public g(a r22, String r32) {
        this.f2188a = 1;
        this.f2189b = r32;
        this.f2190c = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f2188a);
        AbstractC1812s.m(r52, 2, this.f2189b, false);
        AbstractC1812s.l(r52, 3, this.f2190c, r6, false);
        AbstractC1812s.t(r02, r52);
    }

    public g(a r12, String r22, int r32) {
        this.f2188a = r32;
        this.f2189b = r22;
        this.f2190c = r12;
    }
}
