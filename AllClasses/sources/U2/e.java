package U2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.v;
import java.util.ArrayList;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class e extends AbstractC1960a implements v {
    public static final Parcelable.Creator<e> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7038a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7039b;

    static {
        CREATOR = new S4.c(2);
    }

    public e(String r12, ArrayList r22) {
        this.f7038a = r22;
        this.f7039b = r12;
    }

    @Override // com.google.android.gms.common.api.v
    public final Status getStatus() {
        if (this.f7039b == null) goto L7;
        return Status.f10158e;
    L7:
        return Status.f10162n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.o(r42, 1, this.f7038a);
        AbstractC1812s.m(r42, 2, this.f7039b, false);
        AbstractC1812s.t(r53, r42);
    }
}
