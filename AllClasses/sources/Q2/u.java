package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class u extends AbstractC1960a {
    public static final Parcelable.Creator<u> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5826a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5827b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5828c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5829d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5830e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5831f;

    static {
        CREATOR = new P2.i(15);
    }

    public u(boolean r12, boolean r22, boolean r32, boolean r42, boolean r52, boolean r6) {
        this.f5826a = r12;
        this.f5827b = r22;
        this.f5828c = r32;
        this.f5829d = r42;
        this.f5830e = r52;
        this.f5831f = r6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f5826a ? 1 : 0);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f5827b ? 1 : 0);
        AbstractC1812s.r(r32, 3, 4);
        r32.writeInt(this.f5828c ? 1 : 0);
        AbstractC1812s.r(r32, 4, 4);
        r32.writeInt(this.f5829d ? 1 : 0);
        AbstractC1812s.r(r32, 5, 4);
        r32.writeInt(this.f5830e ? 1 : 0);
        AbstractC1812s.r(r32, 6, 4);
        r32.writeInt(this.f5831f ? 1 : 0);
        AbstractC1812s.t(r43, r32);
    }
}
