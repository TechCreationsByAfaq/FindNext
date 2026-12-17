package A;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import r1.InterfaceC1658p;

/* loaded from: classes.dex */
public final class W implements Runnable, InterfaceC1658p, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public WindowInsets f78a;

    /* renamed from: b, reason: collision with root package name */
    public final int f79b;

    /* renamed from: c, reason: collision with root package name */
    public final y0 f80c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f81d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f82e;

    /* renamed from: f, reason: collision with root package name */
    public r1.u0 f83f;

    public W(y0 r22) {
        this.f79b = !r22.f239s ? 1 : 0;
        this.f80c = r22;
    }

    @Override // r1.InterfaceC1658p
    public final r1.u0 a(View r6, r1.u0 r7) {
        this.f83f = r7;
        y0 r02 = this.f80c;
        r02.getClass();
        r1.r0 r12 = r7.f15355a;
        C0004a0 r32 = AbstractC0005b.l(r12.f(8));
        r02.f237q.f(r32);
        if (this.f81d == false) goto L8;
        if (Build.VERSION.SDK_INT != 30) goto L11;
        r6.post(this);
    L11:
        if (r02.f239s == true) goto L13;
        return r7;
    L13:
        return r1.u0.f15354b;
    L8:
        if (this.f82e == true) goto L11;
        C0004a0 r62 = AbstractC0005b.l(r12.f(8));
        r02.f238r.f(r62);
        y0.a(r02, r7);
        goto L11
    }

    public final void b(r1.f0 r6) {
        this.f81d = false;
        this.f82e = false;
        r1.u0 r02 = this.f83f;
        if (r6.f15312a.a() == 0) goto L6;
        if (r02 == null) goto L6;
        y0 r62 = this.f80c;
        r62.getClass();
        r1.r0 r12 = r02.f15355a;
        C0004a0 r32 = AbstractC0005b.l(r12.f(8));
        r62.f238r.f(r32);
        C0004a0 r13 = AbstractC0005b.l(r12.f(8));
        r62.f237q.f(r13);
        y0.a(r62, r02);
    L6:
        this.f83f = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r12) {
        r12.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f81d == false) goto L8;
        this.f81d = false;
        this.f82e = false;
        r1.u0 r02 = this.f83f;
        if (r02 == null) goto L9;
        y0 r12 = this.f80c;
        r12.getClass();
        C0004a0 r22 = AbstractC0005b.l(r02.f15355a.f(8));
        r12.f238r.f(r22);
        y0.a(r12, r02);
        this.f83f = null;
        return;
    L9:
        return;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r12) {
    }
}
