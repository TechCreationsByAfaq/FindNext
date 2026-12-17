package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class b0 extends AbstractC1960a {
    public static final Parcelable.Creator<b0> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4522a;

    static {
        CREATOR = new U(26);
    }

    public b0(boolean r12) {
        this.f4522a = Boolean.valueOf(r12).booleanValue();
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof b0) == true) goto L6;
        return false;
    L6:
        if (this.f4522a != ((b0) r32).f4522a) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f4522a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f4522a ? 1 : 0);
        AbstractC1812s.t(r43, r32);
    }
}
