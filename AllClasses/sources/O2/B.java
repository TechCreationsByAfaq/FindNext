package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class B extends AbstractC0361l {
    public static final Parcelable.Creator<B> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4474a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f4475b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4476c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f4477d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f4478e;

    /* renamed from: f, reason: collision with root package name */
    public final L f4479f;

    /* renamed from: l, reason: collision with root package name */
    public final W f4480l;

    /* renamed from: m, reason: collision with root package name */
    public final C0355f f4481m;

    /* renamed from: n, reason: collision with root package name */
    public final Long f4482n;

    static {
        CREATOR = new U(0);
    }

    public B(byte[] r12, Double r22, String r32, ArrayList r42, Integer r52, L r6, String r7, C0355f r8, Long r9) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4474a = r12;
        this.f4475b = r22;
        com.google.android.gms.common.internal.I.g(r32);
        this.f4476c = r32;
        this.f4477d = r42;
        this.f4478e = r52;
        this.f4479f = r6;
        this.f4482n = r9;
        if (r7 != null) goto L12;
        this.f4480l = null;
    L10:
        this.f4481m = r8;
        return;
    L12:
        this.f4480l = W.a(r7);     // Catch: V -> L6
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof B) == true) goto L5;
        return false;
    L5:
        B r53 = (B) r52;
        byte[] r02 = r53.f4474a;
        if (Arrays.equals(this.f4474a, r02) == true) goto L8;
    L32:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4475b, r53.f4475b) == false) goto L32;
        if (com.google.android.gms.common.internal.I.j(this.f4476c, r53.f4476c) == false) goto L32;
        ArrayList r03 = this.f4477d;
        ArrayList r22 = r53.f4477d;
        if (r03 != null) goto L14;
        if (r22 != null) goto L14;
    L21:
        if (com.google.android.gms.common.internal.I.j(this.f4478e, r53.f4478e) == false) goto L32;
        if (com.google.android.gms.common.internal.I.j(this.f4479f, r53.f4479f) == false) goto L32;
        if (com.google.android.gms.common.internal.I.j(this.f4480l, r53.f4480l) == false) goto L32;
        if (com.google.android.gms.common.internal.I.j(this.f4481m, r53.f4481m) == false) goto L32;
        if (com.google.android.gms.common.internal.I.j(this.f4482n, r53.f4482n) == false) goto L32;
        return true;
    L14:
        if (r03 == null) goto L32;
        if (r22 == null) goto L32;
        if (r03.containsAll(r22) == false) goto L32;
        if (r22.containsAll(r03) == false) goto L32;
        goto L32
    }

    public final int hashCode() {
        Integer r02 = Integer.valueOf(Arrays.hashCode(this.f4474a));
        L r12 = this.f4479f;
        W r22 = this.f4480l;
        return Arrays.hashCode(new Object[]{r02, this.f4475b, this.f4476c, this.f4477d, this.f4478e, r12, r22, this.f4481m, this.f4482n});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.f(r52, 2, this.f4474a, false);
        AbstractC1812s.g(r52, 3, this.f4475b);
        AbstractC1812s.m(r52, 4, this.f4476c, false);
        AbstractC1812s.q(r52, 5, this.f4477d, false);
        AbstractC1812s.j(r52, 6, this.f4478e);
        AbstractC1812s.l(r52, 7, this.f4479f, r6, false);
        W r12 = this.f4480l;
        if (r12 != null) goto L5;
        String r13 = null;
    L6:
        AbstractC1812s.m(r52, 8, r13, false);
        AbstractC1812s.l(r52, 9, this.f4481m, r6, false);
        AbstractC1812s.k(r52, 10, this.f4482n);
        AbstractC1812s.t(r02, r52);
        return;
    L5:
        r13 = r12.f4512a;
        goto L6
    }
}
