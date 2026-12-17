package o;

import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class E0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0 f13669b;

    public /* synthetic */ E0(H0 r12, int r22) {
        this.f13668a = r22;
        this.f13669b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H0 r02 = this.f13669b;
        switch(this.f13668a) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        C1475v0 r12 = r02.f13683c;
        if (r12 == null) goto L18;
        WeakHashMap r22 = r1.N.f15274a;
        if (r12.isAttachedToWindow() == true) goto L9;
        return;
    L9:
        if (r02.f13683c.getCount() > r02.f13683c.getChildCount()) goto L11;
        return;
    L11:
        if (r02.f13683c.getChildCount() > r02.f13693r) goto L21;
        r02.f13680D.setInputMethodMode(2);
        r02.a();
        return;
    L21:
        return;
    L18:
        return;
    L14:
        C1475v0 r03 = r02.f13683c;
        if (r03 == null) goto L22;
        r03.setListSelectionHidden(true);
        r03.requestLayout();
        return;
    }
}
