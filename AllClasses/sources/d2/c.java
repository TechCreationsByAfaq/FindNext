package D2;

import B2.d;
import android.os.Parcel;
import android.os.Parcelable;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class c extends AbstractC1960a {
    public static final Parcelable.Creator<c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f1562a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1563b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1564c;

    static {
        CREATOR = new d(7);
    }

    public c(int r12, String r22, int r32) {
        this.f1562a = r12;
        this.f1563b = r22;
        this.f1564c = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r62 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.r(r52, 1, 4);
        r52.writeInt(this.f1562a);
        AbstractC1812s.m(r52, 2, this.f1563b, false);
        AbstractC1812s.r(r52, 3, 4);
        r52.writeInt(this.f1564c);
        AbstractC1812s.t(r62, r52);
    }

    public c(String r22, int r32) {
        this.f1562a = 1;
        this.f1563b = r22;
        this.f1564c = r32;
    }
}
