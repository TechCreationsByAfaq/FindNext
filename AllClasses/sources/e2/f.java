package E2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class f extends AbstractC1960a {
    public static final Parcelable.Creator<f> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f2185a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2186b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f2187c;

    static {
        CREATOR = new B2.d(10);
    }

    public f(int r12, String r22, ArrayList r32) {
        this.f2185a = r12;
        this.f2186b = r22;
        this.f2187c = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f2185a);
        AbstractC1812s.m(r42, 2, this.f2186b, false);
        AbstractC1812s.q(r42, 3, this.f2187c, false);
        AbstractC1812s.t(r53, r42);
    }

    public f(Map r52, String r6) {
        this.f2185a = 1;
        this.f2186b = r6;
        if (r52 != null) goto L5;
        ArrayList r53 = null;
    L10:
        this.f2187c = r53;
        return;
    L5:
        ArrayList r62 = new ArrayList();
        Iterator r02 = r52.keySet().iterator();
    L7:
        if (r02.hasNext() == false) goto L9;
        String r12 = (String) r02.next();
        r62.add(new g((a) r52.get(r12), r12));
        goto L7
    L9:
        r53 = r62;
        goto L10
    }
}
