package b1;

import B0.InterfaceC0066p;
import B0.N;
import D0.F;
import D0.j0;
import E0.B;
import E0.C0202n;
import java.util.HashMap;
import o5.C1514n;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9468a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f9469b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f9470c;

    public /* synthetic */ b(o r12, F r22, int r32) {
        this.f9468a = r32;
        this.f9469b = r12;
        this.f9470c = r22;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f9468a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        InterfaceC0066p r43 = (InterfaceC0066p) r42;
        o r44 = this.f9469b;
        j.d(r44, this.f9470c);
        ((B) r44.f9492c).f1789z = true;
        return C1514n.f14137a;
    L6:
        N r45 = (N) r42;
        j.d(this.f9469b, this.f9470c);
        return C1514n.f14137a;
    L8:
        j0 r46 = (j0) r42;
        if ((r46 instanceof B) == false) goto L11;
        B r47 = (B) r46;
    L12:
        o r02 = this.f9469b;
        if (r47 == null) goto L16;
        HashMap<i, F> r12 = r47.getAndroidViewsHandler$ui_release().getHolderToLayoutNode();
        F r22 = this.f9470c;
        r12.put(r02, r22);
        r47.getAndroidViewsHandler$ui_release().addView(r02);
        r47.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(r22, r02);
        r02.setImportantForAccessibility(1);
        r1.N.h(r02, new C0202n(r47, r22, r47));
    L16:
        if (r02.getView().getParent() == r02) goto L19;
        r02.addView(r02.getView());
    L19:
        return C1514n.f14137a;
    L11:
        r47 = null;
        goto L12
    }
}
