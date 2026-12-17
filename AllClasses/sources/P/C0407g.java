package P;

import S.C0464d;
import S.C0488p;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;
import o5.InterfaceC1503c;
import v.AbstractC1817x;
import w.C1833a;
import w.C1838f;

/* renamed from: P.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0407g extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5119a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1503c f5120b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5121c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5124f;

    public /* synthetic */ C0407g(Object r12, B5.a r22, Object r32, A.x0 r42, int r52, int r6) {
        this.f5119a = r6;
        this.f5123e = r12;
        this.f5122d = r22;
        this.f5124f = r32;
        this.f5120b = r42;
        this.f5121c = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r8, Object r9) {
        switch(this.f5119a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        C0488p r52 = (C0488p) r8;
        ((Number) r9).intValue();
        int r6 = C0464d.W(this.f5121c | 1);
        A.x0 r42 = (A.x0) this.f5120b;
        w.n.d((C1838f) this.f5123e, (B5.a) this.f5122d, (C1833a) this.f5124f, r42, r52, r6);
        return C1514n.f14137a;
    L6:
        C0488p r43 = (C0488p) r8;
        ((Number) r9).intValue();
        int r53 = C0464d.W(this.f5121c | 1);
        A.x0 r32 = (A.x0) this.f5120b;
        AbstractC1817x.b((w.l) this.f5123e, (B5.a) this.f5122d, (InterfaceC1006q) this.f5124f, r32, r43, r53);
        return C1514n.f14137a;
    L8:
        C0488p r44 = (C0488p) r8;
        ((Number) r9).intValue();
        int r54 = C0464d.W(this.f5121c | 1);
        a0.a r33 = (a0.a) this.f5120b;
        AbstractC0398b0.a((G) this.f5122d, (M0) this.f5123e, (w1) this.f5124f, r33, r44, r54);
        return C1514n.f14137a;
    L10:
        C0488p r45 = (C0488p) r8;
        ((Number) r9).intValue();
        int r55 = C0464d.W(this.f5121c | 1);
        a0.a r34 = (a0.a) this.f5120b;
        AbstractC0409h.d((B5.a) this.f5122d, (C1003n) this.f5123e, (c1.p) this.f5124f, r34, r45, r55);
        return C1514n.f14137a;
    }

    public /* synthetic */ C0407g(Object r12, Object r22, Object r32, a0.a r42, int r52, int r6) {
        this.f5119a = r6;
        this.f5122d = r12;
        this.f5123e = r22;
        this.f5124f = r32;
        this.f5120b = r42;
        this.f5121c = r52;
        super(2);
    }
}
