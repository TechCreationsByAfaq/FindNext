package U2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class g extends AbstractC1960a {
    public static final Parcelable.Creator<g> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f7042a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.a f7043b;

    /* renamed from: c, reason: collision with root package name */
    public final F f7044c;

    static {
        CREATOR = new S4.c(4);
    }

    public g(int r12, com.google.android.gms.common.a r22, F r32) {
        this.f7042a = r12;
        this.f7043b = r22;
        this.f7044c = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f7042a);
        AbstractC1812s.l(r52, 2, this.f7043b, r6, false);
        AbstractC1812s.l(r52, 3, this.f7044c, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
