package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class t extends AbstractC1960a implements com.google.android.gms.common.api.v {
    public static final Parcelable.Creator<t> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final Status f5824a;

    /* renamed from: b, reason: collision with root package name */
    public final u f5825b;

    static {
        CREATOR = new P2.i(14);
    }

    public t(Status r12, u r22) {
        this.f5824a = r12;
        this.f5825b = r22;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        return this.f5824a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f5824a, r6, false);
        AbstractC1812s.l(r52, 2, this.f5825b, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
