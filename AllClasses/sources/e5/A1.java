package e5;

import c5.C0828p;
import c5.InterfaceC0821i;

/* loaded from: classes.dex */
public final class A1 implements F1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11225a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11226b;

    public /* synthetic */ A1(Object r12, int r22) {
        this.f11225a = r22;
        this.f11226b = r12;
    }

    @Override // e5.F1
    public final void a(L1 r22) {
        switch(this.f11225a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        r22.f11334a.f((c5.r) this.f11226b);
        return;
    L6:
        r22.f11334a.j((C0828p) this.f11226b);
        return;
    L8:
        r22.f11334a.a((InterfaceC0821i) this.f11226b);
    }
}
