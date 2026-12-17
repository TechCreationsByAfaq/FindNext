package j3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class g extends AbstractC1960a {
    public static final Parcelable.Creator<g> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public String f12747a;

    /* renamed from: b, reason: collision with root package name */
    public String f12748b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f12749c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f12750d;

    /* renamed from: e, reason: collision with root package name */
    public e f12751e;

    static {
        CREATOR = new b(3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f12747a, false);
        AbstractC1812s.m(r52, 2, this.f12748b, false);
        AbstractC1812s.q(r52, 3, this.f12749c, false);
        AbstractC1812s.q(r52, 4, this.f12750d, false);
        AbstractC1812s.l(r52, 5, this.f12751e, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
