package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: O2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0371w extends AbstractC1960a {
    public static final Parcelable.Creator<C0371w> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4571a;

    static {
        CREATOR = new B2.d(23);
    }

    public C0371w(boolean r12) {
        this.f4571a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C0371w) == true) goto L5;
        return false;
    L5:
        boolean r33 = ((C0371w) r32).f4571a;
        if (this.f4571a != r33) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f4571a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f4571a ? 1 : 0);
        AbstractC1812s.t(r43, r32);
    }
}
