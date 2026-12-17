package a2;

import S.C0464d;
import S.C0488p;
import o5.C1514n;

/* renamed from: a2.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0653z implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f8702b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.a f8703c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.a f8704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8705e;

    public /* synthetic */ C0653z(B5.a r12, B5.a r22, B5.a r32, B5.a r42, int r52) {
        this.f8701a = 0;
        this.f8702b = r12;
        this.f8703c = r22;
        this.f8704d = r32;
        this.f8705e = r42;
    }

    @Override // B5.e
    public final Object invoke(Object r8, Object r9) {
        switch(this.f8701a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C0488p r52 = (C0488p) r8;
        ((Integer) r9).getClass();
        int r6 = C0464d.W(1);
        B5.a r32 = this.f8703c;
        B5.a r42 = this.f8704d;
        I2.b.n((C0622r0) this.f8705e, this.f8702b, r32, r42, r52, r6);
        return C1514n.f14137a;
    L6:
        C0488p r43 = (C0488p) r8;
        ((Integer) r9).getClass();
        int r53 = C0464d.W(1);
        B5.a r22 = this.f8704d;
        B5.a r33 = (B5.a) this.f8705e;
        I2.b.f(this.f8702b, this.f8703c, r22, r33, r43, r53);
        return C1514n.f14137a;
    }

    public /* synthetic */ C0653z(C0622r0 r12, B5.a r22, B5.a r32, B5.a r42, int r52) {
        this.f8701a = 1;
        this.f8705e = r12;
        this.f8702b = r22;
        this.f8703c = r32;
        this.f8704d = r42;
    }
}
