package O2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import v.AbstractC1812s;

/* renamed from: O2.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0373y extends AbstractC0361l {
    public static final Parcelable.Creator<C0373y> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final C f4580a;

    /* renamed from: b, reason: collision with root package name */
    public final F f4581b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f4582c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f4583d;

    /* renamed from: e, reason: collision with root package name */
    public final Double f4584e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f4585f;

    /* renamed from: l, reason: collision with root package name */
    public final C0362m f4586l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f4587m;

    /* renamed from: n, reason: collision with root package name */
    public final L f4588n;

    /* renamed from: o, reason: collision with root package name */
    public final EnumC0354e f4589o;

    /* renamed from: p, reason: collision with root package name */
    public final C0355f f4590p;

    static {
        CREATOR = new B2.d(26);
    }

    public C0373y(C r12, F r22, byte[] r32, ArrayList r42, Double r52, ArrayList r6, C0362m r7, Integer r8, L r9, String r10, C0355f r11) {
        com.google.android.gms.common.internal.I.g(r12);
        this.f4580a = r12;
        com.google.android.gms.common.internal.I.g(r22);
        this.f4581b = r22;
        com.google.android.gms.common.internal.I.g(r32);
        this.f4582c = r32;
        com.google.android.gms.common.internal.I.g(r42);
        this.f4583d = r42;
        this.f4584e = r52;
        this.f4585f = r6;
        this.f4586l = r7;
        this.f4587m = r8;
        this.f4588n = r9;
        if (r10 != null) goto L12;
        this.f4589o = null;
    L10:
        this.f4590p = r11;
        return;
    L12:
        this.f4589o = EnumC0354e.a(r10);     // Catch: C0353d -> L6
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public final boolean equals(Object r52) {
        if ((r52 instanceof C0373y) == true) goto L5;
        return false;
    L5:
        C0373y r53 = (C0373y) r52;
        C r02 = r53.f4580a;
        if (com.google.android.gms.common.internal.I.j(this.f4580a, r02) == true) goto L8;
    L38:
        return false;
    L8:
        if (com.google.android.gms.common.internal.I.j(this.f4581b, r53.f4581b) == false) goto L38;
        if (Arrays.equals(this.f4582c, r53.f4582c) == false) goto L38;
        if (com.google.android.gms.common.internal.I.j(this.f4584e, r53.f4584e) == false) goto L38;
        ArrayList r03 = this.f4583d;
        ArrayList r22 = r53.f4583d;
        if (r03.containsAll(r22) == false) goto L38;
        if (r22.containsAll(r03) == false) goto L38;
        ArrayList r04 = this.f4585f;
        ArrayList r23 = r53.f4585f;
        if (r04 != null) goto L20;
        if (r23 != null) goto L20;
    L27:
        if (com.google.android.gms.common.internal.I.j(this.f4586l, r53.f4586l) == false) goto L38;
        if (com.google.android.gms.common.internal.I.j(this.f4587m, r53.f4587m) == false) goto L38;
        if (com.google.android.gms.common.internal.I.j(this.f4588n, r53.f4588n) == false) goto L38;
        if (com.google.android.gms.common.internal.I.j(this.f4589o, r53.f4589o) == false) goto L38;
        if (com.google.android.gms.common.internal.I.j(this.f4590p, r53.f4590p) == false) goto L38;
        return true;
    L20:
        if (r04 == null) goto L38;
        if (r23 == null) goto L38;
        if (r04.containsAll(r23) == false) goto L38;
        if (r23.containsAll(r04) == false) goto L38;
        goto L38
    }

    public final int hashCode() {
        Integer r02 = Integer.valueOf(Arrays.hashCode(this.f4582c));
        Integer r12 = this.f4587m;
        L r22 = this.f4588n;
        return Arrays.hashCode(new Object[]{this.f4580a, this.f4581b, r02, this.f4583d, this.f4584e, this.f4585f, this.f4586l, r12, r22, this.f4589o, this.f4590p});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r52, int r6) {
        int r02 = AbstractC1812s.s(20293, r52);
        AbstractC1812s.l(r52, 2, this.f4580a, r6, false);
        AbstractC1812s.l(r52, 3, this.f4581b, r6, false);
        AbstractC1812s.f(r52, 4, this.f4582c, false);
        AbstractC1812s.q(r52, 5, this.f4583d, false);
        AbstractC1812s.g(r52, 6, this.f4584e);
        AbstractC1812s.q(r52, 7, this.f4585f, false);
        AbstractC1812s.l(r52, 8, this.f4586l, r6, false);
        AbstractC1812s.j(r52, 9, this.f4587m);
        AbstractC1812s.l(r52, 10, this.f4588n, r6, false);
        EnumC0354e r12 = this.f4589o;
        if (r12 != null) goto L5;
        String r13 = null;
    L6:
        AbstractC1812s.m(r52, 11, r13, false);
        AbstractC1812s.l(r52, 12, this.f4590p, r6, false);
        AbstractC1812s.t(r02, r52);
        return;
    L5:
        r13 = r12.f4527a;
        goto L6
    }
}
