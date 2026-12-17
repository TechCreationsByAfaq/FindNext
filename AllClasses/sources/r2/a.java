package r2;

import android.os.Parcel;
import android.os.Parcelable;
import i3.E;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class a extends AbstractC1960a {
    public static final Parcelable.Creator<a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f15364a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15365b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15366c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15367d;

    static {
        CREATOR = new E(11);
    }

    public a(int r12, boolean r22, long r32, boolean r52) {
        this.f15364a = r12;
        this.f15365b = r22;
        this.f15366c = r32;
        this.f15367d = r52;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f15364a);
        AbstractC1812s.r(r52, 2, 4);
        r52.writeInt(this.f15365b ? 1 : 0);
        AbstractC1812s.r(r52, 3, 8);
        r52.writeLong(this.f15366c);
        AbstractC1812s.r(r52, 4, 4);
        r52.writeInt(this.f15367d ? 1 : 0);
        AbstractC1812s.t(r62, r52);
    }
}
