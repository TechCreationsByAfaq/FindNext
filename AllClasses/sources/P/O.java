package P;

import D0.AbstractC0124f;
import O.C0345b;
import O.C0347d;
import o5.C1514n;

/* loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4930a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f4931b;

    public /* synthetic */ O(P r12, int r22) {
        this.f4930a = r22;
        this.f4931b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        P r02 = this.f4931b;
        switch(this.f4930a) {
            case 0: goto L18;
            default: goto L5;
        };
    L18:
        D0 r03 = (D0) AbstractC0124f.i(r02, F0.f4823b);
        return E0.f4819a;
    L5:
        if (((D0) AbstractC0124f.i(r02, F0.f4823b)) != null) goto L10;
        O.w r12 = r02.f4938y;
        if (r12 == null) goto L17;
        r02.v0(r12);
    L17:
        return C1514n.f14137a;
    L10:
        if (r02.f4938y != null) goto L17;
        N r6 = new N(r02);
        O r7 = new O(r02, 0);
        u.l0 r13 = O.u.f4438a;
        boolean r14 = O.A.f4350a;
        z.j r32 = r02.f4934u;
        boolean r42 = r02.f4935v;
        float r52 = r02.f4936w;
        if (r14 == false) goto L14;
        O.w r15 = new C0347d(r32, r42, r52, r6, r7);
    L15:
        r02.u0(r15);
        r02.f4938y = r15;
        goto L17
    L14:
        r15 = new C0345b(r32, r42, r52, r6, r7);
        goto L15
    }
}
