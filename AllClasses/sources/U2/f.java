package U2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.E;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class f extends AbstractC1960a {
    public static final Parcelable.Creator<f> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f7040a;

    /* renamed from: b, reason: collision with root package name */
    public final E f7041b;

    static {
        CREATOR = new S4.c(3);
    }

    public f(int r12, E r22) {
        this.f7040a = r12;
        this.f7041b = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f7040a);
        AbstractC1812s.l(r52, 2, this.f7041b, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
