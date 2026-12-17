package n;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import o.AbstractC1413G;
import o.AbstractC1414H;
import o.C1420N;
import o.C1423Q;
import o.N0;
import r1.N;

/* renamed from: n.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1384d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13475a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13476b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1384d(Object r12, int r22) {
        this.f13475a = r22;
        this.f13476b = r12;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Object r02 = this.f13476b;
        switch(this.f13475a) {
            case 0: goto L30;
            case 1: goto L18;
            case 2: goto L11;
            default: goto L4;
        };
    L4:
        C1420N r03 = (C1420N) r02;
        C1423Q r12 = r03.L;
        r03.getClass();
        WeakHashMap r22 = N.f15274a;
        if (r12.isAttachedToWindow() == true) goto L7;
    L9:
        r03.dismiss();
        return;
    L7:
        if (r12.getGlobalVisibleRect(r03.f13718J) == false) goto L9;
        r03.s();
        r03.a();
        return;
    L11:
        C1423Q r04 = (C1423Q) r02;
        if (r04.getInternalPopup().c() == true) goto L14;
        int r13 = AbstractC1414H.b(r04);
        int r23 = AbstractC1414H.a(r04);
        r04.f13730f.l(r13, r23);
    L14:
        ViewTreeObserver r05 = r04.getViewTreeObserver();
        if (r05 == null) goto L49;
        AbstractC1413G.a(r05, this);
        return;
    L49:
        return;
    L18:
        D r06 = (D) r02;
        if (r06.c() == false) goto L50;
        N0 r14 = r06.f13444m;
        if (r14.f13679C == true) goto L51;
        View r24 = r06.f13449r;
        if (r24 != null) goto L25;
    L28:
        r06.dismiss();
        return;
    L25:
        if (r24.isShown() == false) goto L28;
        r14.a();
        return;
    L51:
        return;
    L50:
        return;
    L30:
        f r07 = (f) r02;
        if (r07.c() == false) goto L53;
        ArrayList r15 = r07.f13491m;
        if (r15.size() > 0) goto L35;
        return;
    L35:
        if (((C1385e) r15.get(0)).f13477a.f13679C == true) goto L55;
        View r25 = r07.f13498t;
        if (r25 != null) goto L39;
    L45:
        r07.dismiss();
        return;
    L39:
        if (r25.isShown() == false) goto L45;
        Iterator r08 = r15.iterator();
    L43:
        if (r08.hasNext() == false) goto L56;
        ((C1385e) r08.next()).f13477a.a();
        goto L43
    L56:
        return;
    L55:
        return;
    }
}
