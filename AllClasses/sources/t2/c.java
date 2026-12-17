package t2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class c extends AbstractC1960a {
    public static final Parcelable.Creator<c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15497a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15498b;

    static {
        CREATOR = new E(24);
    }

    public c(String r12, boolean r22) {
        if (r22 == false) goto L5;
        I.g(r12);
    L5:
        this.f15497a = r22;
        this.f15498b = r12;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof c) == true) goto L8;
        return false;
    L8:
        c r53 = (c) r52;
        boolean r12 = r53.f15497a;
        if (this.f15497a == r12) goto L11;
    L13:
        return false;
    L11:
        if (I.j(this.f15498b, r53.f15498b) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f15497a), this.f15498b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f15497a ? 1 : 0);
        AbstractC1812s.m(r42, 2, this.f15498b, false);
        AbstractC1812s.t(r53, r42);
    }
}
