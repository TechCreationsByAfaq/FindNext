package t2;

import android.os.Parcel;
import android.os.Parcelable;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class e extends AbstractC1960a {
    public static final Parcelable.Creator<e> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15502a;

    static {
        CREATOR = new E(26);
    }

    public e(boolean r12) {
        this.f15502a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof e) == true) goto L6;
        return false;
    L6:
        if (this.f15502a != ((e) r32).f15502a) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f15502a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f15502a ? 1 : 0);
        AbstractC1812s.t(r43, r32);
    }
}
