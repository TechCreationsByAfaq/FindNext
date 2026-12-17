package E0;

import C.C0110l;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import o5.C1514n;

/* loaded from: classes.dex */
public final class L extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1863a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f1864b;

    public /* synthetic */ L(O r12, int r22) {
        this.f1863a = r22;
        this.f1864b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        switch(this.f1863a) {
            case 0: goto L10;
            default: goto L4;
        };
    L4:
        C0174b1 r53 = (C0174b1) r52;
        O r02 = this.f1864b;
        r02.getClass();
        if (r53.f2015b.contains(r53) == false) goto L9;
        D0.l0 r12 = r02.f1896d.getSnapshotObserver();
        C0110l r22 = new C0110l(8, r53, r02);
        r12.a(r53, r02.M, r22);
    L9:
        return C1514n.f14137a;
    L10:
        O r03 = this.f1864b;
        ViewParent r13 = r03.f1896d.getParent();
        B r04 = r03.f1896d;
        return Boolean.valueOf(r13.requestSendAccessibilityEvent(r04, (AccessibilityEvent) r52));
    }
}
