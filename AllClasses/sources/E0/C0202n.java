package E0;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import r1.C1644b;

/* renamed from: E0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0202n extends C1644b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f2095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D0.F f2096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B f2097f;

    public C0202n(B r12, D0.F r22, B r32) {
        this.f2095d = r12;
        this.f2096e = r22;
        this.f2097f = r32;
    }

    @Override // r1.C1644b
    public final void c(View r8, s1.i r9) {
        View.AccessibilityDelegate r02 = this.f15293a;
        AccessibilityNodeInfo r12 = r9.f15443a;
        r02.onInitializeAccessibilityNodeInfo(r8, r12);
        B r82 = this.f2095d;
        O r03 = r82.f1773r;
        if (r03.t() == false) goto L5;
        r12.setVisibleToUser(false);
    L5:
        D0.F r22 = this.f2096e;
        D0.F r32 = r22.s();
    L6:
        Integer r42 = null;
        if (r32 == null) goto L12;
        if (r32.f1052B.f(8) == true) goto L13;
        r32 = r32.s();
    L13:
        if (r32 == null) goto L16;
        r42 = Integer.valueOf(r32.f1063b);
    L16:
        if (r42 != null) goto L18;
    L19:
        r42 = -1;
    L20:
        int r43 = r42.intValue();
        B r52 = this.f2097f;
        r9.f15444b = r43;
        r12.setParent(r52, r43);
        int r92 = r22.f1063b;
        int r23 = r03.f1887C.e(r92);
        if (r23 == (-1)) goto L27;
        b1.i r44 = Y.y(r82.getAndroidViewsHandler$ui_release(), r23);
        if (r44 == null) goto L25;
        r12.setTraversalBefore(r44);
    L26:
        B.a(r82, r92, r12, r03.f1889E);
        goto L27
    L25:
        r12.setTraversalBefore(r52, r23);
    L27:
        int r24 = r03.f1888D.e(r92);
        if (r24 == (-1)) goto L37;
        b1.i r33 = Y.y(r82.getAndroidViewsHandler$ui_release(), r24);
        if (r33 == null) goto L32;
        r12.setTraversalAfter(r33);
    L33:
        B.a(r82, r92, r12, r03.f1890F);
        return;
    L32:
        r12.setTraversalAfter(r52, r24);
        goto L33
    L37:
        return;
    L18:
        if (r42.intValue() != r82.getSemanticsOwner().a().g) goto L20;
    L12:
        r32 = null;
        goto L13
    }
}
