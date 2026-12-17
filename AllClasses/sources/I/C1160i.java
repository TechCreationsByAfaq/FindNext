package i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import c5.p0;
import java.util.WeakHashMap;
import r1.AbstractC1641B;
import r1.N;
import s5.AbstractC1693g;

/* renamed from: i.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1160i extends AbstractC1693g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12378f;
    public final /* synthetic */ Object g;

    public /* synthetic */ C1160i(Object r12, int r22) {
        this.f12378f = r22;
        this.g = r12;
    }

    @Override // r1.W
    public final void a() {
        Object r22 = this.g;
        switch(this.f12378f) {
            case 0: goto L14;
            case 1: goto L12;
            default: goto L4;
        };
    L4:
        p0 r23 = (p0) r22;
        ((LayoutInflaterFactory2C1170s) r23.f10033c).f12444s.setVisibility(8);
        LayoutInflaterFactory2C1170s r02 = (LayoutInflaterFactory2C1170s) r23.f10033c;
        PopupWindow r24 = r02.f12445t;
        if (r24 == null) goto L8;
        r24.dismiss();
    L10:
        r02.f12444s.e();
        r02.f12447v.d(null);
        r02.f12447v = null;
        ViewGroup r03 = r02.f12450y;
        WeakHashMap r12 = N.f15274a;
        AbstractC1641B.c(r03);
        return;
    L8:
        if ((r02.f12444s.getParent() instanceof View) == false) goto L10;
        View r25 = (View) r02.f12444s.getParent();
        WeakHashMap r32 = N.f15274a;
        AbstractC1641B.c(r25);
        goto L10
    L12:
        LayoutInflaterFactory2C1170s r26 = (LayoutInflaterFactory2C1170s) r22;
        r26.f12444s.setAlpha(1.0f);
        r26.f12447v.d(null);
        r26.f12447v = null;
        return;
    L14:
        LayoutInflaterFactory2C1170s r27 = ((RunnableC1159h) r22).f12377b;
        r27.f12444s.setAlpha(1.0f);
        r27.f12447v.d(null);
        r27.f12447v = null;
    }

    @Override // s5.AbstractC1693g, r1.W
    public void c() {
        Object r12 = this.g;
        switch(this.f12378f) {
            case 0: goto L9;
            case 1: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        LayoutInflaterFactory2C1170s r13 = (LayoutInflaterFactory2C1170s) r12;
        r13.f12444s.setVisibility(0);
        if ((r13.f12444s.getParent() instanceof View) == false) goto L11;
        View r02 = (View) r13.f12444s.getParent();
        WeakHashMap r14 = N.f15274a;
        AbstractC1641B.c(r02);
        return;
    L11:
        return;
    L9:
        ((RunnableC1159h) r12).f12377b.f12444s.setVisibility(0);
    }
}
