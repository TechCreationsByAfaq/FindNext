package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class s extends AbstractC1960a {
    public static final Parcelable.Creator<s> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5821a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5822b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5823c;

    static {
        CREATOR = new P2.i(13);
    }

    public s(ArrayList r12, boolean r22, boolean r32) {
        this.f5821a = r12;
        this.f5822b = r22;
        this.f5823c = r32;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, Collections.unmodifiableList(this.f5821a), false);
        AbstractC1812s.r(r42, 2, 4);
        r42.writeInt(this.f5822b ? 1 : 0);
        AbstractC1812s.r(r42, 3, 4);
        r42.writeInt(this.f5823c ? 1 : 0);
        AbstractC1812s.t(r53, r42);
    }
}
