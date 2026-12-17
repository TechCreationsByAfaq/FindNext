package j3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class m extends AbstractC1960a {
    public static final Parcelable.Creator<m> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final List f12760a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12761b;

    static {
        CREATOR = new b(4);
    }

    public m(ArrayList r12, ArrayList r22) {
        if (r12 != null) goto L5;
        r12 = new ArrayList();
    L5:
        this.f12760a = r12;
        if (r22 != null) goto L8;
        r22 = new ArrayList();
    L8:
        this.f12761b = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, this.f12760a, false);
        AbstractC1812s.q(r42, 2, this.f12761b, false);
        AbstractC1812s.t(r53, r42);
    }
}
