package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: O2.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0372x extends AbstractC1960a {
    public static final Parcelable.Creator<C0372x> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f4572a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4573b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f4574c;

    /* renamed from: d, reason: collision with root package name */
    public final C0359j f4575d;

    /* renamed from: e, reason: collision with root package name */
    public final C0358i f4576e;

    /* renamed from: f, reason: collision with root package name */
    public final C0360k f4577f;

    /* renamed from: l, reason: collision with root package name */
    public final C0356g f4578l;

    /* renamed from: m, reason: collision with root package name */
    public final String f4579m;

    static {
        CREATOR = new B2.d(27);
    }

    public C0372x(String r32, String r42, byte[] r52, C0359j r6, C0358i r7, C0360k r8, C0356g r9, String r10) {
        boolean r02 = true;
        if (r6 == null) goto L6;
        if (r7 != null) goto L6;
        if (r8 != null) goto L6;
    L15:
        com.google.android.gms.common.internal.I.b(r02);
        this.f4572a = r32;
        this.f4573b = r42;
        this.f4574c = r52;
        this.f4575d = r6;
        this.f4576e = r7;
        this.f4577f = r8;
        this.f4578l = r9;
        this.f4579m = r10;
        return;
    L6:
        if (r6 != null) goto L10;
        if (r7 == null) goto L10;
        if (r8 == null) goto L15;
    L10:
        if (r6 != null) goto L14;
        if (r7 != null) goto L14;
        if (r8 != null) goto L15;
    L14:
        r02 = false;
        goto L15
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0372x) == true) goto L5;
        return false;
    L5:
        C0372x r43 = (C0372x) r42;
        String r02 = r43.f4572a;
        if (com.google.android.gms.common.internal.I.j(this.f4572a, r02) == true) goto L8;
    L23:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4573b, r43.f4573b) == false) goto L23;
        if (Arrays.equals(this.f4574c, r43.f4574c) == false) goto L23;
        if (com.google.android.gms.common.internal.I.j(this.f4575d, r43.f4575d) == false) goto L23;
        if (com.google.android.gms.common.internal.I.j(this.f4576e, r43.f4576e) == false) goto L23;
        if (com.google.android.gms.common.internal.I.j(this.f4577f, r43.f4577f) == false) goto L23;
        if (com.google.android.gms.common.internal.I.j(this.f4578l, r43.f4578l) == false) goto L23;
        if (com.google.android.gms.common.internal.I.j(this.f4579m, r43.f4579m) == false) goto L23;
        return true;
    }

    public final int hashCode() {
        C0356g r02 = this.f4578l;
        String r12 = this.f4579m;
        return Arrays.hashCode(new Object[]{this.f4572a, this.f4573b, this.f4574c, this.f4576e, this.f4575d, this.f4577f, r02, r12});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.m(r52, 1, this.f4572a, false);
        AbstractC1812s.m(r52, 2, this.f4573b, false);
        AbstractC1812s.f(r52, 3, this.f4574c, false);
        AbstractC1812s.l(r52, 4, this.f4575d, r6, false);
        AbstractC1812s.l(r52, 5, this.f4576e, r6, false);
        AbstractC1812s.l(r52, 6, this.f4577f, r6, false);
        AbstractC1812s.l(r52, 7, this.f4578l, r6, false);
        AbstractC1812s.m(r52, 8, this.f4579m, false);
        AbstractC1812s.t(r02, r52);
    }
}
