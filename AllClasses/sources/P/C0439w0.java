package P;

import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: P.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0439w0 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5482a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1006q f5483b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f5484c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f5485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f5487f;

    public C0439w0(InterfaceC1006q r12, long r22, float r42, long r52, int r7, int r8) {
        this.f5482a = 0;
        this.f5483b = r12;
        this.f5484c = r22;
        this.f5487f = r42;
        this.f5485d = r52;
        this.f5486e = r7;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r11, Object r12) {
        switch(this.f5482a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((Number) r12).intValue();
        int r32 = C0464d.W(7);
        long r42 = this.f5484c;
        long r6 = this.f5485d;
        InterfaceC1006q r9 = this.f5483b;
        int r22 = this.f5486e;
        float r13 = this.f5487f;
        AbstractC0445z0.b(r13, r22, r32, r42, r6, (C0488p) r11, r9);
        return C1514n.f14137a;
    L6:
        ((Number) r12).intValue();
        int r23 = C0464d.W(391);
        long r33 = this.f5484c;
        float r02 = this.f5487f;
        InterfaceC1006q r8 = this.f5483b;
        long r52 = this.f5485d;
        int r14 = this.f5486e;
        AbstractC0445z0.a(r02, r14, r23, r33, r52, (C0488p) r11, r8);
        return C1514n.f14137a;
    }

    public C0439w0(InterfaceC1006q r12, long r22, long r42, int r6, float r7, int r8) {
        this.f5482a = 1;
        this.f5483b = r12;
        this.f5484c = r22;
        this.f5485d = r42;
        this.f5486e = r6;
        this.f5487f = r7;
        super(2);
    }
}
