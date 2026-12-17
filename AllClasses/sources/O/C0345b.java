package O;

import B.J;
import D0.AbstractC0124f;
import D0.H;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;
import l0.AbstractC1276d;

/* renamed from: O.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0345b extends w implements s {

    /* renamed from: C, reason: collision with root package name */
    public r f4381C;

    /* renamed from: D, reason: collision with root package name */
    public t f4382D;

    @Override // O.s
    public final void U() {
        this.f4382D = null;
        AbstractC0124f.n(this);
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        r r02 = this.f4381C;
        if (r02 == null) goto L11;
        U();
        I.v r12 = r02.f4429d;
        t r22 = (t) ((LinkedHashMap) r12.f2902b).get(this);
        if (r22 == null) goto L12;
        r22.c();
        LinkedHashMap r32 = (LinkedHashMap) r12.f2902b;
        t r42 = (t) r32.get(this);
        if (r42 == null) goto L9;
        s r13 = (s) ((LinkedHashMap) r12.f2903c).remove(r42);
    L9:
        r32.remove(this);
        r02.f4428c.add(r22);
        return;
    L12:
        return;
    }

    @Override // O.w
    public final void u0(z.l r12, long r13, float r15) {
        r r02 = this.f4381C;
        if (r02 != null) goto L6;
        r02 = A.a(A.b((View) AbstractC0124f.i(this, AndroidCompositionLocals_androidKt.f9095f)));
        this.f4381C = r02;
        kotlin.jvm.internal.l.d(r02);
    L6:
        t r03 = r02.a(this);
        int r6 = D5.b.M(r15);
        long r7 = this.f4447v.a();
        this.f4448w.invoke();
        J r10 = new J(this, 25);
        r03.b(r12, this.f4445t, r13, r6, r7, 0.1f, r10);
        this.f4382D = r03;
        AbstractC0124f.n(this);
    }

    @Override // O.w
    public final void v0(H r8) {
        l0.r r82 = r8.f1091a.f13598b.o();
        t r6 = this.f4382D;
        if (r6 == null) goto L6;
        long r12 = this.f4451z;
        long r32 = this.f4447v.a();
        this.f4448w.invoke();
        r6.e(r12, r32, 0.1f);
        r6.draw(AbstractC1276d.a(r82));
        return;
    }

    @Override // O.w
    public final void x0(z.l r12) {
        t r13 = this.f4382D;
        if (r13 == null) goto L6;
        r13.d();
        return;
    }
}
