package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class Y extends AbstractC1960a {
    public static final Parcelable.Creator<Y> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4515a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f4516b;

    static {
        CREATOR = new U(16);
    }

    public Y(boolean r12, byte[] r22) {
        this.f4515a = r12;
        this.f4516b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof Y) == true) goto L5;
        return false;
    L5:
        Y r43 = (Y) r42;
        boolean r02 = r43.f4515a;
        if (this.f4515a == r02) goto L8;
    L11:
        return false;
    L8:
        if (Arrays.equals(this.f4516b, r43.f4516b) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f4515a), this.f4516b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.r(r42, 1, 4);
        r42.writeInt(this.f4515a ? 1 : 0);
        AbstractC1812s.f(r42, 2, this.f4516b, false);
        AbstractC1812s.t(r53, r42);
    }
}
