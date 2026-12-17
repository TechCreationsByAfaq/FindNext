package t2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class p extends AbstractC1960a {
    public static final Parcelable.Creator<p> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f15532a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15533b;

    static {
        CREATOR = new s(2);
    }

    public p(String r22, String r32) {
        I.h(r22, "Account identifier cannot be null");
        String r23 = r22.trim();
        I.f(r23, "Account identifier cannot be empty");
        this.f15532a = r23;
        I.e(r32);
        this.f15533b = r32;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof p) == true) goto L5;
        return false;
    L5:
        p r43 = (p) r42;
        String r02 = r43.f15532a;
        if (I.j(this.f15532a, r02) == true) goto L8;
    L11:
        return false;
    L8:
        if (I.j(this.f15533b, r43.f15533b) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15532a, this.f15533b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f15532a, false);
        AbstractC1812s.m(r42, 2, this.f15533b, false);
        AbstractC1812s.t(r53, r42);
    }
}
