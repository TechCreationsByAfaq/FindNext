package b1;

import A.AbstractC0028w;
import B0.F;
import B0.G;
import B0.H;
import B0.InterfaceC0063m;
import android.view.View;
import android.view.ViewGroup;
import c1.C0784b;
import c1.s;
import java.util.List;
import p5.C1554t;

/* loaded from: classes.dex */
public final class d implements F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9473a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f9474b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9475c;

    public /* synthetic */ d(ViewGroup r12, Object r22, int r32) {
        this.f9473a = r32;
        this.f9474b = r12;
        this.f9475c = r22;
    }

    @Override // B0.F
    public final int c(InterfaceC0063m r32, List r42, int r52) {
        switch(this.f9473a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        int r43 = View.MeasureSpec.makeMeasureSpec(0, 0);
        o r02 = (o) this.f9474b;
        ViewGroup.LayoutParams r12 = r02.getLayoutParams();
        kotlin.jvm.internal.l.d(r12);
        r02.measure(r43, i.k(r02, 0, r52, r12.height));
        return r02.getMeasuredWidth();
    L5:
        return AbstractC0028w.e(this, r32, r42, r52);
    }

    @Override // B0.F
    public final int d(InterfaceC0063m r22, List r32, int r42) {
        switch(this.f9473a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        o r23 = (o) this.f9474b;
        ViewGroup.LayoutParams r33 = r23.getLayoutParams();
        kotlin.jvm.internal.l.d(r33);
        r23.measure(i.k(r23, 0, r42, r33.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return r23.getMeasuredHeight();
    L5:
        return AbstractC0028w.h(this, r22, r32, r42);
    }

    @Override // B0.F
    public final int e(InterfaceC0063m r32, List r42, int r52) {
        switch(this.f9473a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        int r43 = View.MeasureSpec.makeMeasureSpec(0, 0);
        o r02 = (o) this.f9474b;
        ViewGroup.LayoutParams r12 = r02.getLayoutParams();
        kotlin.jvm.internal.l.d(r12);
        r02.measure(r43, i.k(r02, 0, r52, r12.height));
        return r02.getMeasuredWidth();
    L5:
        return AbstractC0028w.k(this, r32, r42, r52);
    }

    @Override // B0.F
    public final G i(H r52, List r6, long r7) {
        switch(this.f9473a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((s) this.f9474b).setParentLayoutDirection((Y0.k) this.f9475c);
        C0784b r62 = C0784b.f9743d;
        return r52.i(0, 0, C1554t.f14915a, r62);
    L6:
        o r63 = (o) this.f9474b;
        int r02 = r63.getChildCount();
        C1554t r12 = C1554t.f14915a;
        if (r02 != 0) goto L10;
        return r52.i(Y0.a.j(r7), Y0.a.i(r7), r12, C0727a.f9464c);
    L10:
        if (Y0.a.j(r7) == 0) goto L13;
        r63.getChildAt(0).setMinimumWidth(Y0.a.j(r7));
    L13:
        if (Y0.a.i(r7) == 0) goto L15;
        r63.getChildAt(0).setMinimumHeight(Y0.a.i(r7));
    L15:
        int r03 = Y0.a.j(r7);
        int r22 = Y0.a.h(r7);
        ViewGroup.LayoutParams r32 = r63.getLayoutParams();
        kotlin.jvm.internal.l.d(r32);
        int r04 = i.k(r63, r03, r22, r32.width);
        int r23 = Y0.a.i(r7);
        int r72 = Y0.a.g(r7);
        ViewGroup.LayoutParams r8 = r63.getLayoutParams();
        kotlin.jvm.internal.l.d(r8);
        r63.measure(r04, i.k(r63, r23, r72, r8.height));
        return r52.i(r63.getMeasuredWidth(), r63.getMeasuredHeight(), r12, new b(r63, (D0.F) this.f9475c, 1));
    }

    @Override // B0.F
    public final int j(InterfaceC0063m r22, List r32, int r42) {
        switch(this.f9473a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        o r23 = (o) this.f9474b;
        ViewGroup.LayoutParams r33 = r23.getLayoutParams();
        kotlin.jvm.internal.l.d(r33);
        r23.measure(i.k(r23, 0, r42, r33.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return r23.getMeasuredHeight();
    L5:
        return AbstractC0028w.b(this, r22, r32, r42);
    }
}
