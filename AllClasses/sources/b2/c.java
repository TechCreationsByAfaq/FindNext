package B2;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class c extends AbstractC1960a {
    public static final Parcelable.Creator<c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f505a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f506b;

    static {
        CREATOR = new d(2);
    }

    public c(int r12, boolean r22) {
        this.f505a = r12;
        this.f506b = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f505a);
        AbstractC1812s.r(r32, 2, 4);
        r32.writeInt(this.f506b ? 1 : 0);
        AbstractC1812s.t(r43, r32);
    }
}
