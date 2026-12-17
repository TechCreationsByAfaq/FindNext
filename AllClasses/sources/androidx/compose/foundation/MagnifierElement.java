package androidx.compose.foundation;

import B.C0045n;
import D0.AbstractC0124f;
import D0.V;
import K.U;
import K0.u;
import android.view.View;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import v.d0;
import v.e0;
import v.o0;

/* loaded from: classes.dex */
public final class MagnifierElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final C0045n f8939a;

    /* renamed from: b, reason: collision with root package name */
    public final U f8940b;

    /* renamed from: c, reason: collision with root package name */
    public final o0 f8941c;

    public MagnifierElement(C0045n r12, U r22, o0 r32) {
        this.f8939a = r12;
        this.f8940b = r22;
        this.f8941c = r32;
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L6;
        return true;
    L6:
        if ((r32 instanceof MagnifierElement) == true) goto L8;
        return false;
    L8:
        C0045n r33 = ((MagnifierElement) r32).f8939a;
        return false;
    }

    public final int hashCode() {
        int r02 = this.f8939a.hashCode() * 961;
        int r32 = (int) 9205357638345293824L;
        int r22 = f5.f.o(Float.NaN, (r32 + ((((Float.floatToIntBits(Float.NaN) + r02) * 31) + 1231) * 31)) * 31, 31);
        int r12 = (((Float.floatToIntBits(Float.NaN) + r22) * 31) + 1231) * 31;
        int r23 = (this.f8940b.hashCode() + r12) * 31;
        return this.f8941c.hashCode() + r23;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        o0 r12 = this.f8941c;
        return new d0(this.f8939a, this.f8940b, r12);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r9) {
        d0 r92 = (d0) r9;
        r92.getClass();
        o0 r02 = r92.f15987u;
        View r12 = r92.f15988v;
        Y0.b r22 = r92.f15989w;
        r92.f15985s = this.f8939a;
        r92.f15986t = this.f8940b;
        o0 r32 = this.f8941c;
        r92.f15987u = r32;
        View r42 = AbstractC0124f.x(r92);
        Y0.b r52 = AbstractC0124f.v(r92).f1079w;
        if (r92.f15990x == null) goto L22;
        u r6 = e0.f15996a;
        if (Float.isNaN(Float.NaN) == false) goto L10;
        if (Float.isNaN(Float.NaN) == false) goto L10;
    L12:
        if (Y0.e.a(Float.NaN, Float.NaN) == true) goto L14;
    L21:
        r92.v0();
        goto L22
    L14:
        if (Y0.e.a(Float.NaN, Float.NaN) == false) goto L21;
        if (r32.equals(r02) == false) goto L21;
        if (r42.equals(r12) == false) goto L21;
        if (l.c(r52, r22) == true) goto L22;
    L10:
        if (r32.a() == false) goto L21;
    L22:
        r92.w0();
    }
}
