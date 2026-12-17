package o2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.ArrayList;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: o2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1497c extends AbstractC1960a {
    public static final Parcelable.Creator<C1497c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f14113a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f14114b;

    static {
        CREATOR = new E(6);
    }

    public C1497c(int r12, ArrayList r22) {
        this.f14113a = r12;
        I.g(r22);
        this.f14114b = r22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f14113a);
        AbstractC1812s.q(r42, 2, this.f14114b, false);
        AbstractC1812s.t(r53, r42);
    }
}
