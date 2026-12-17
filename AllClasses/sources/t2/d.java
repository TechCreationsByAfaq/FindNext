package t2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class d extends AbstractC1960a {
    public static final Parcelable.Creator<d> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15499a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f15500b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15501c;

    static {
        CREATOR = new E(25);
    }

    public d(boolean r12, byte[] r22, String r32) {
        if (r12 == false) goto L5;
        I.g(r22);
        I.g(r32);
    L5:
        this.f15499a = r12;
        this.f15500b = r22;
        this.f15501c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof d) == true) goto L8;
        return false;
    L8:
        d r53 = (d) r52;
        boolean r12 = r53.f15499a;
        if (this.f15499a == r12) goto L11;
    L18:
        return false;
    L11:
        if (Arrays.equals(this.f15500b, r53.f15500b) == false) goto L18;
        String r13 = this.f15501c;
        String r54 = r53.f15501c;
        if (r13 == r54) goto L17;
        if (r13 == null) goto L18;
        if (r13.equals(r54) == false) goto L18;
    L17:
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f15500b) + (Arrays.hashCode(new Object[]{Boolean.valueOf(this.f15499a), this.f15501c}) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f15499a ? 1 : 0);
        AbstractC1812s.f(r42, 2, this.f15500b, false);
        AbstractC1812s.m(r42, 3, this.f15501c, false);
        AbstractC1812s.t(r53, r42);
    }
}
