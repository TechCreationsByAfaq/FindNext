package t2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class j extends AbstractC1960a {
    public static final Parcelable.Creator<j> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f15512a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15513b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15514c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15515d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15516e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15517f;

    static {
        CREATOR = new E(22);
    }

    public j(String r12, String r22, String r32, String r42, boolean r52, int r6) {
        I.g(r12);
        this.f15512a = r12;
        this.f15513b = r22;
        this.f15514c = r32;
        this.f15515d = r42;
        this.f15516e = r52;
        this.f15517f = r6;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof j) == true) goto L5;
        return false;
    L5:
        j r43 = (j) r42;
        String r02 = r43.f15512a;
        if (I.j(this.f15512a, r02) == true) goto L8;
    L17:
        return false;
    L8:
        if (I.j(this.f15515d, r43.f15515d) == false) goto L17;
        if (I.j(this.f15513b, r43.f15513b) == false) goto L17;
        if (I.j(Boolean.valueOf(this.f15516e), Boolean.valueOf(r43.f15516e)) == false) goto L17;
        if (this.f15517f != r43.f15517f) goto L17;
        return true;
    }

    public final int hashCode() {
        Boolean r02 = Boolean.valueOf(this.f15516e);
        Integer r12 = Integer.valueOf(this.f15517f);
        return Arrays.hashCode(new Object[]{this.f15512a, this.f15513b, this.f15515d, r02, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.m(r42, 1, this.f15512a, false);
        AbstractC1812s.m(r42, 2, this.f15513b, false);
        AbstractC1812s.m(r42, 3, this.f15514c, false);
        AbstractC1812s.m(r42, 4, this.f15515d, false);
        AbstractC1812s.r(r42, 5, 4);
        r42.writeInt(this.f15516e ? 1 : 0);
        AbstractC1812s.r(r42, 6, 4);
        r42.writeInt(this.f15517f);
        AbstractC1812s.t(r53, r42);
    }
}
