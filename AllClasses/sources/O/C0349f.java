package O;

import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.X;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import l0.C1292u;
import v.V;
import v.W;

/* renamed from: O.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0349f implements V {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4389a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4390b;

    /* renamed from: c, reason: collision with root package name */
    public final X f4391c;

    public C0349f(boolean r12, float r22, X r32) {
        this.f4389a = r12;
        this.f4390b = r22;
        this.f4391c = r32;
    }

    @Override // v.V
    public final W b(z.j r12, C0488p r13) {
        r13.T(988743187);
        x r02 = (x) r13.k(z.f4453a);
        X r14 = this.f4391c;
        if (((C1292u) r14.getValue()).f13072a == 16) goto L5;
        r13.T(-303571590);
        r13.p(false);
        long r15 = ((C1292u) r14.getValue()).f13072a;
    L6:
        X r8 = C0464d.P(new C1292u(r15), r13);
        X r9 = C0464d.P(r02.b(r13), r13);
        r13.T(331259447);
        ViewGroup r10 = A.b((View) r13.k(AndroidCompositionLocals_androidKt.f9095f));
        boolean r03 = (r13.f(r12) | r13.f(this)) | r13.f(r10);
        Object r16 = r13.I();
        Object r22 = C0480l.f6456a;
        if (r03 == true) goto L9;
        if (r16 == r22) goto L9;
    L10:
        C0344a r17 = (C0344a) r16;
        r13.p(false);
        boolean r04 = r13.f(r12) | r13.h(r17);
        Object r42 = r13.I();
        if (r04 == true) goto L13;
        if (r42 == r22) goto L13;
    L14:
        C0464d.g(r17, r12, (B5.e) r42, r13);
        r13.p(false);
        return r17;
    L13:
        r42 = new g(r12, r17, null);
        r13.c0(r42);
    L9:
        r16 = new C0344a(this.f4389a, this.f4390b, r8, r9, r10);
        r13.c0(r16);
        goto L10
    L5:
        r13.T(-303521246);
        r15 = r02.a(r13);
        r13.p(false);
        goto L6
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0349f) == true) goto L8;
        return false;
    L8:
        C0349f r53 = (C0349f) r52;
        boolean r12 = r53.f4389a;
        if (this.f4389a == r12) goto L12;
        return false;
    L12:
        if (Y0.e.a(this.f4390b, r53.f4390b) == true) goto L15;
        return false;
    L15:
        if (this.f4391c.equals(r53.f4391c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        if (this.f4389a == false) goto L5;
        int r02 = 1231;
    L6:
        float r22 = this.f4390b;
        int r03 = f5.f.o(r22, r02 * 31, 31);
        return this.f4391c.hashCode() + r03;
    L5:
        r02 = 1237;
        goto L6
    }
}
