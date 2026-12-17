package c1;

import A.C0016j;
import E0.AbstractC0169a;
import S.C0464d;
import S.C0467e0;
import S.C0481l0;
import S.C0488p;
import S.Q;
import android.content.Context;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class o extends AbstractC0169a {

    /* renamed from: n, reason: collision with root package name */
    public final Window f9777n;

    /* renamed from: o, reason: collision with root package name */
    public final C0467e0 f9778o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9779p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f9780q;

    public o(Context r12, Window r22) {
        super(r12);
        this.f9777n = r22;
        this.f9778o = C0464d.M(m.f9775a, Q.f6396f);
    }

    @Override // E0.AbstractC0169a
    public final void a(int r32, C0488p r42) {
        r42.U(1735448596);
        if (r42.h(this) == false) goto L5;
        int r02 = 4;
    L7:
        if (((r02 | r32) & 3) == 2) goto L9;
    L12:
        ((B5.e) this.f9778o.getValue()).invoke(r42, 0);
    L13:
        C0481l0 r43 = r42.s();
        if (r43 == null) goto L17;
        r43.f6460d = new C0016j(this, r32, 15);
        return;
    L17:
        return;
    L9:
        if (r42.z() == false) goto L12;
        r42.N();
        goto L13
    L5:
        r02 = 2;
        goto L7
    }

    @Override // E0.AbstractC0169a
    public final void d(boolean r12, int r22, int r32, int r42, int r52) {
        super.d(r12, r22, r32, r42, r52);
        if (this.f9779p == true) goto L9;
        View r13 = getChildAt(0);
        if (r13 != null) goto L7;
        return;
    L7:
        int r23 = r13.getMeasuredWidth();
        int r14 = r13.getMeasuredHeight();
        this.f9777n.setLayout(r23, r14);
        return;
    }

    @Override // E0.AbstractC0169a
    public final void e(int r32, int r42) {
        if (this.f9779p == false) goto L5;
        super.e(r32, r42);
        return;
    L5:
        super.e(View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // E0.AbstractC0169a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f9780q;
    }
}
