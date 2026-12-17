package I;

import A.e0;
import B.C0045n;
import D0.AbstractC0124f;
import E0.A0;
import E0.B0;
import E0.InterfaceC0183e1;
import G.C0248u;
import G.h0;
import L5.D0;
import M0.I;
import O5.G;
import O5.H;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import k0.C1244d;

/* renamed from: I.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0259f implements S0.w {

    /* renamed from: a, reason: collision with root package name */
    public x f2880a;

    /* renamed from: b, reason: collision with root package name */
    public D0 f2881b;

    /* renamed from: c, reason: collision with root package name */
    public B f2882c;

    /* renamed from: d, reason: collision with root package name */
    public G f2883d;

    @Override // S0.w
    public final void a(S0.B r8, S0.m r9, e0 r10, C0248u r11) {
        j(new h0(r8, this, r9, r10, r11));
    }

    @Override // S0.w
    public final void b() {
        j(null);
    }

    @Override // S0.w
    public final void c(S0.B r12, S0.B r13) {
        B r02 = this.f2882c;
        if (r02 == null) goto L65;
        int r22 = 0;
        if (I.a(r02.f2846h.f6626b, r13.f6626b) == true) goto L7;
    L10:
        boolean r14 = true;
    L11:
        r02.f2846h = r13;
        int r32 = r02.j.size();
        int r42 = 0;
    L12:
        if (r42 >= r32) goto L18;
        D r52 = (D) ((WeakReference) r02.j.get(r42)).get();
        if (r52 == null) goto L17;
        r52.g = r13;
    L17:
        r42 = r42 + 1;
        goto L12
    L18:
        y r33 = r02.f2850m;
        Object r43 = r33.f2913c;
        monitor-enter(r43);
        r33.j = null;     // Catch: Throwable -> L62
        r33.f2920l = null;     // Catch: Throwable -> L62
        r33.f2919k = null;     // Catch: Throwable -> L62
        r33.f2921m = null;     // Catch: Throwable -> L62
        r33.f2922n = null;     // Catch: Throwable -> L62
        monitor-exit(r43);
        int r44 = -1;
        if (kotlin.jvm.internal.l.c(r12, r13) == false) goto L34;
        if (r14 == false) goto L75;
        v r122 = r02.f2841b;
        int r7 = I.e(r13.f6626b);
        int r8 = I.d(r13.f6626b);
        I r132 = r02.f2846h.f6627c;
        if (r132 == null) goto L29;
        int r9 = I.e(r132.f3714a);
    L30:
        I r133 = r02.f2846h.f6627c;
        if (r133 == null) goto L33;
        r44 = I.d(r133.f3714a);
    L33:
        r122.K().updateSelection((View) r122.f2902b, r7, r8, r9, r44);
        return;
    L29:
        r9 = -1;
        goto L30
    L75:
        return;
    L34:
        if (r12 != null) goto L36;
    L42:
        int r123 = r02.j.size();
    L43:
        if (r22 >= r123) goto L78;
        D r134 = (D) ((WeakReference) r02.j.get(r22)).get();
        if (r134 == null) goto L61;
        S0.B r15 = r02.f2846h;
        v r34 = r02.f2841b;
        if (r134.f2860k == false) goto L61;
        r134.g = r15;
        if (r134.f2859i == false) goto L52;
        r34.K().updateExtractedText((View) r34.f2902b, r134.f2858h, D5.b.g(r15));
    L52:
        I r135 = r15.f6627c;
        if (r135 == null) goto L55;
        int r92 = I.e(r135.f3714a);
    L56:
        I r136 = r15.f6627c;
        if (r136 == null) goto L59;
        int r10 = I.d(r136.f3714a);
    L60:
        long r53 = r15.f6626b;
        r34.K().updateSelection((View) r34.f2902b, I.e(r53), I.d(r53), r92, r10);
        goto L61
    L59:
        r10 = -1;
        goto L60
    L55:
        r92 = -1;
    L61:
        r22 = r22 + 1;
        goto L43
    L78:
        return;
    L36:
        if (kotlin.jvm.internal.l.c(r12.f6625a.f3739a, r13.f6625a.f3739a) == true) goto L38;
    L41:
        v r124 = r02.f2841b;
        r124.K().restartInput((View) r124.f2902b);
        return;
    L38:
        if (I.a(r12.f6626b, r13.f6626b) == false) goto L42;
        if (kotlin.jvm.internal.l.c(r12.f6627c, r13.f6627c) == true) goto L42;
    L62:
        th = move-exception;
        throw th;
    L7:
        if (kotlin.jvm.internal.l.c(r02.f2846h.f6627c, r13.f6627c) == false) goto L10;
        r14 = false;
        goto L11
    }

    @Override // S0.w
    public final void d() {
        x r02 = this.f2880a;
        if (r02 == null) goto L8;
        InterfaceC0183e1 r03 = (InterfaceC0183e1) AbstractC0124f.i(r02, A0.f1712n);
        if (r03 == null) goto L9;
        ((B0) r03).b();
        return;
    L9:
        return;
    }

    @Override // S0.w
    public final void e(C1244d r6) {
        B r02 = this.f2882c;
        if (r02 == null) goto L10;
        r02.f2849l = new Rect(D5.b.M(r6.f12875a), D5.b.M(r6.f12876b), D5.b.M(r6.f12877c), D5.b.M(r6.f12878d));
        if (r02.j.isEmpty() == false) goto L11;
        Rect r62 = r02.f2849l;
        if (r62 == null) goto L12;
        Rect r12 = new Rect(r62);
        r02.f2840a.requestRectangleOnScreen(r12);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // S0.w
    public final void f(S0.B r22, S0.v r32, M0.G r42, C0045n r52, C1244d r6, C1244d r7) {
        B r53 = this.f2882c;
        if (r53 == null) goto L18;
        y r54 = r53.f2850m;
        Object r02 = r54.f2913c;
        monitor-enter(r02);
        r54.j = r22;     // Catch: Throwable -> L11
        r54.f2920l = r32;     // Catch: Throwable -> L11
        r54.f2919k = r42;     // Catch: Throwable -> L11
        r54.f2921m = r6;     // Catch: Throwable -> L11
        r54.f2922n = r7;     // Catch: Throwable -> L11
        if (r54.f2915e == false) goto L9;
    L13:
        r54.a();     // Catch: Throwable -> L11
    L14:
        monitor-exit(r02);
        return;
    L9:
        if (r54.f2914d == false) goto L14;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // S0.w
    public final void g() {
        x r02 = this.f2880a;
        if (r02 == null) goto L8;
        InterfaceC0183e1 r03 = (InterfaceC0183e1) AbstractC0124f.i(r02, A0.f1712n);
        if (r03 == null) goto L9;
        ((B0) r03).a();
        return;
    L9:
        return;
    }

    @Override // S0.w
    public final void h() {
        D0 r02 = this.f2881b;
        if (r02 == null) goto L5;
        r02.cancel(null);
    L5:
        this.f2881b = null;
        O5.z r03 = i();
        if (r03 == null) goto L9;
        ((G) r03).l();
        return;
    }

    public final O5.z i() {
        G r02 = this.f2883d;
        if (r02 == null) goto L6;
        return r02;
    L6:
        if (H.d.f2759a == true) goto L9;
        return null;
    L9:
        G r03 = H.a(1, 0, N5.a.f4297c);
        this.f2883d = r03;
        return r03;
    }

    public final void j(h0 r52) {
        x r02 = this.f2880a;
        if (r02 != null) goto L5;
        return;
    L5:
        D0 r22 = null;
        C0258e r12 = new C0258e(r52, this, r02, null);
        if (r02.f11180r == false) goto L9;
        L5.D r53 = r02.i0();
        L5.E r32 = L5.E.f3536a;
        r22 = L5.F.x(r53, null, new w(r02, r12, null), 1);
    L9:
        this.f2881b = r22;
    }

    public final void k(x r32) {
        if (this.f2880a != r32) goto L7;
        this.f2880a = null;
        return;
    L7:
        throw new IllegalStateException(("Expected textInputModifierNode to be " + r32 + " but was " + this.f2880a).toString());
    }
}
