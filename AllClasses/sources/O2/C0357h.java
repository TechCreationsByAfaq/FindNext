package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: O2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0357h extends AbstractC1960a {
    public static final Parcelable.Creator<C0357h> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4542a;

    static {
        CREATOR = new U(14);
    }

    public C0357h(boolean r12) {
        this.f4542a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C0357h) == true) goto L6;
        return false;
    L6:
        if (this.f4542a != ((C0357h) r32).f4542a) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f4542a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        int r43 = AbstractC1812s.s(20293, r32);
        AbstractC1812s.r(r32, 1, 4);
        r32.writeInt(this.f4542a ? 1 : 0);
        AbstractC1812s.t(r43, r32);
    }
}
