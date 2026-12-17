package B2;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class a extends AbstractC1960a {
    public static final Parcelable.Creator<a> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f502a;

    /* renamed from: b, reason: collision with root package name */
    public final int f503b;

    static {
        CREATOR = new d(0);
    }

    public a(int r12, boolean r22) {
        this.f502a = r22;
        this.f503b = r12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f502a ? 1 : 0);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f503b);
        AbstractC1812s.t(r43, r32);
    }
}
