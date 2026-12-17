package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class X extends AbstractC1960a {
    public static final Parcelable.Creator<X> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4513a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f4514b;

    static {
        CREATOR = new U(15);
    }

    public X(byte[] r12, byte[] r22) {
        this.f4513a = r12;
        this.f4514b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof X) == true) goto L5;
        return false;
    L5:
        X r43 = (X) r42;
        byte[] r02 = r43.f4513a;
        if (Arrays.equals(this.f4513a, r02) == true) goto L8;
    L11:
        return false;
    L8:
        if (Arrays.equals(this.f4514b, r43.f4514b) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4513a, this.f4514b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.f(r42, 1, this.f4513a, false);
        AbstractC1812s.f(r42, 2, this.f4514b, false);
        AbstractC1812s.t(r53, r42);
    }
}
