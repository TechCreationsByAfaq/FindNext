package P;

import S.C0464d;
import S.C0488p;
import e0.C1003n;
import o5.C1514n;
import v.AbstractC1817x;

/* loaded from: classes.dex */
public final class V extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0.a f4966b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.a f4967c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1003n f4968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4969e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4970f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f4971l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f4972m;

    public V(B5.a r22, C1003n r32, boolean r42, l0.S r52, U r6, a0.a r7, int r8) {
        this.f4965a = 0;
        this.f4967c = r22;
        this.f4968d = r32;
        this.f4969e = r42;
        this.f4971l = r52;
        this.f4972m = r6;
        this.f4966b = r7;
        this.f4970f = r8;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r10, Object r11) {
        switch(this.f4965a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        C0488p r7 = (C0488p) r10;
        ((Number) r11).intValue();
        int r8 = C0464d.W(this.f4970f | 1);
        a0.a r6 = this.f4966b;
        A.x0 r32 = (A.x0) this.f4972m;
        C1003n r42 = this.f4968d;
        AbstractC1817x.c((w.l) this.f4971l, this.f4967c, r32, r42, this.f4969e, r6, r7, r8);
        return C1514n.f14137a;
    L6:
        C0488p r62 = (C0488p) r10;
        ((Number) r11).intValue();
        int r72 = C0464d.W(this.f4970f | 1);
        a0.a r02 = this.f4966b;
        boolean r33 = this.f4969e;
        C0402d0 r43 = (C0402d0) this.f4971l;
        AbstractC0406f0.b(r02, this.f4967c, this.f4968d, r33, r43, (A.h0) this.f4972m, r62, r72);
        return C1514n.f14137a;
    L8:
        C0488p r63 = (C0488p) r10;
        ((Number) r11).intValue();
        int r73 = C0464d.W(this.f4970f | 1);
        a0.a r52 = this.f4966b;
        U r44 = (U) this.f4972m;
        E0.d(this.f4967c, this.f4968d, this.f4969e, (l0.S) this.f4971l, r44, r52, r63, r73);
        return C1514n.f14137a;
    }

    public V(a0.a r22, B5.a r32, C1003n r42, boolean r52, C0402d0 r6, A.h0 r7, int r8) {
        this.f4965a = 1;
        this.f4966b = r22;
        this.f4967c = r32;
        this.f4968d = r42;
        this.f4969e = r52;
        this.f4971l = r6;
        this.f4972m = r7;
        this.f4970f = r8;
        super(2);
    }

    public V(w.l r22, B5.a r32, A.x0 r42, C1003n r52, boolean r6, a0.a r7, int r8) {
        this.f4965a = 2;
        this.f4971l = r22;
        this.f4967c = r32;
        this.f4972m = r42;
        this.f4968d = r52;
        this.f4969e = r6;
        this.f4966b = r7;
        this.f4970f = r8;
        super(2);
    }
}
