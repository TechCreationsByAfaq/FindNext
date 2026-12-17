package t2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class l extends AbstractC1960a {
    public static final Parcelable.Creator<l> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final p f15519a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15520b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15521c;

    static {
        CREATOR = new E(29);
    }

    public l(p r12, String r22, int r32) {
        I.g(r12);
        this.f15519a = r12;
        this.f15520b = r22;
        this.f15521c = r32;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof l) == true) goto L5;
        return false;
    L5:
        l r43 = (l) r42;
        p r02 = r43.f15519a;
        if (I.j(this.f15519a, r02) == true) goto L8;
    L13:
        return false;
    L8:
        if (I.j(this.f15520b, r43.f15520b) == false) goto L13;
        if (this.f15521c != r43.f15521c) goto L13;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f15519a, this.f15520b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f15519a, r6, false);
        AbstractC1812s.m(r52, 2, this.f15520b, false);
        AbstractC1812s.r(r52, 3, 4);
        r52.writeInt(this.f15521c);
        AbstractC1812s.t(r02, r52);
    }
}
