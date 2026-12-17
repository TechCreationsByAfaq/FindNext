package i3;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class B extends AbstractC1960a {
    public static final Parcelable.Creator<B> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public String f12536a;

    /* renamed from: b, reason: collision with root package name */
    public String f12537b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12538c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12539d;

    /* renamed from: e, reason: collision with root package name */
    public Uri f12540e;

    static {
        CREATOR = new S4.c(28);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 2, this.f12536a, false);
        AbstractC1812s.m(r42, 3, this.f12537b, false);
        AbstractC1812s.r(r42, 4, 4);
        r42.writeInt(this.f12538c ? 1 : 0);
        AbstractC1812s.r(r42, 5, 4);
        r42.writeInt(this.f12539d ? 1 : 0);
        AbstractC1812s.t(r53, r42);
    }
}
