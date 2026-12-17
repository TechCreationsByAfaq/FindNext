package a2;

import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;
import r0.C1628f;

/* renamed from: a2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0558b implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8188b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8189c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8191e;

    public /* synthetic */ C0558b(Object r12, Object r22, Object r32, int r42, int r52) {
        this.f8187a = r52;
        this.f8189c = r12;
        this.f8190d = r22;
        this.f8191e = r32;
        this.f8188b = r42;
    }

    @Override // B5.e
    public final Object invoke(Object r7, Object r8) {
        switch(this.f8187a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        ((Integer) r8).intValue();
        int r82 = C0464d.W(this.f8188b | 1);
        String r02 = (String) this.f8189c;
        C0646x0 r12 = (C0646x0) this.f8190d;
        InterfaceC1006q r22 = (InterfaceC1006q) this.f8191e;
        AbstractC0623r1.a(r02, r12, r22, (C0488p) r7, r82);
        return C1514n.f14137a;
    L6:
        C0488p r42 = (C0488p) r7;
        ((Integer) r8).getClass();
        int r52 = C0464d.W(1);
        String r23 = (String) this.f8191e;
        int r32 = this.f8188b;
        AbstractC0623r1.f((String) this.f8189c, (C0571e0) this.f8190d, r23, r32, r42, r52);
        return C1514n.f14137a;
    L8:
        ((Integer) r8).intValue();
        int r83 = C0464d.W(this.f8188b | 1);
        C1628f r03 = (C1628f) this.f8189c;
        String r13 = (String) this.f8190d;
        B5.a r24 = (B5.a) this.f8191e;
        X0.g(r03, r13, r24, (C0488p) r7, r83);
        return C1514n.f14137a;
    L10:
        ((Integer) r8).getClass();
        int r84 = C0464d.W(this.f8188b | 1);
        a0.a r04 = (a0.a) this.f8191e;
        c3 r14 = (c3) this.f8189c;
        B5.c r25 = (B5.c) this.f8190d;
        AbstractC0590j.a(r14, r25, r04, (C0488p) r7, r84);
        return C1514n.f14137a;
    }

    public /* synthetic */ C0558b(String r12, C0571e0 r22, String r32, int r42, int r52) {
        this.f8187a = 2;
        this.f8189c = r12;
        this.f8190d = r22;
        this.f8191e = r32;
        this.f8188b = r42;
    }
}
