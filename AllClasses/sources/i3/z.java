package i3;

import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class z extends AbstractC1202c {
    public static final Parcelable.Creator<z> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12610a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12611b;

    static {
        CREATOR = new S4.c(27);
    }

    public z(String r12, String r22) {
        com.google.android.gms.common.internal.I.e(r12);
        this.f12610a = r12;
        com.google.android.gms.common.internal.I.e(r22);
        this.f12611b = r22;
    }

    @Override // i3.AbstractC1202c
    public final String b() {
        return "twitter.com";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f12610a, false);
        AbstractC1812s.m(r42, 2, this.f12611b, false);
        AbstractC1812s.t(r53, r42);
    }
}
