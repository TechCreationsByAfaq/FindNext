package t2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.I;
import i3.E;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* loaded from: classes.dex */
public final class f extends AbstractC1960a {
    public static final Parcelable.Creator<f> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final e f15503a;

    /* renamed from: b, reason: collision with root package name */
    public final C1711b f15504b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15505c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15506d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15507e;

    /* renamed from: f, reason: collision with root package name */
    public final d f15508f;

    /* renamed from: l, reason: collision with root package name */
    public final c f15509l;

    static {
        CREATOR = new E(19);
    }

    public f(e r12, C1711b r22, String r32, boolean r42, int r52, d r6, c r7) {
        I.g(r12);
        this.f15503a = r12;
        I.g(r22);
        this.f15504b = r22;
        this.f15505c = r32;
        this.f15506d = r42;
        this.f15507e = r52;
        if (r6 != null) goto L5;
        r6 = new d(false, null, null);
    L5:
        this.f15508f = r6;
        if (r7 != null) goto L8;
        r7 = new c(null, false);
    L8:
        this.f15509l = r7;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof f) == true) goto L5;
        return false;
    L5:
        f r43 = (f) r42;
        e r02 = r43.f15503a;
        if (I.j(this.f15503a, r02) == true) goto L8;
    L21:
        return false;
    L8:
        if (I.j(this.f15504b, r43.f15504b) == false) goto L21;
        if (I.j(this.f15508f, r43.f15508f) == false) goto L21;
        if (I.j(this.f15509l, r43.f15509l) == false) goto L21;
        if (I.j(this.f15505c, r43.f15505c) == false) goto L21;
        if (this.f15506d != r43.f15506d) goto L21;
        if (this.f15507e != r43.f15507e) goto L21;
        return true;
    }

    public final int hashCode() {
        Boolean r02 = Boolean.valueOf(this.f15506d);
        return Arrays.hashCode(new Object[]{this.f15503a, this.f15504b, this.f15508f, this.f15509l, this.f15505c, r02});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 1, this.f15503a, r6, false);
        AbstractC1812s.l(r52, 2, this.f15504b, r6, false);
        AbstractC1812s.m(r52, 3, this.f15505c, false);
        AbstractC1812s.r(r52, 4, 4);
        r52.writeInt(this.f15506d ? 1 : 0);
        AbstractC1812s.r(r52, 5, 4);
        r52.writeInt(this.f15507e);
        AbstractC1812s.l(r52, 6, this.f15508f, r6, false);
        AbstractC1812s.l(r52, 7, this.f15509l, r6, false);
        AbstractC1812s.t(r02, r52);
    }
}
