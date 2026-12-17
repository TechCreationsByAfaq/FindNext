package Q;

import S.C0463c0;
import S.X;
import a.AbstractC0552a;
import k0.C1246f;
import o5.C1514n;
import u.N;
import u.f0;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5685a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f5686b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5687c;

    public j(float r22, X r32) {
        this.f5685a = 0;
        this.f5686b = r22;
        this.f5687c = r32;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r8) {
        switch(this.f5685a) {
            case 0: goto L20;
            default: goto L4;
        };
    L4:
        long r02 = ((Number) r8).longValue();
        f0 r82 = (f0) this.f5687c;
        if (((Boolean) r82.f15747i.getValue()).booleanValue() == true) goto L19;
        C0463c0 r22 = r82.f15744e;
        if (r22.f() != Long.MIN_VALUE) goto L9;
        r22.g(r02);
        N r32 = r82.f15740a;
        r32.f15633a.setValue(Boolean.TRUE);
    L9:
        long r03 = r02 - r22.f();
        float r33 = this.f5686b;
        if (r33 == 0.0f) goto L13;
        r03 = D5.b.N(r03 / r33);
    L13:
        r82.f15743d.g(r03);
        if (r33 != 0.0f) goto L16;
        boolean r23 = true;
    L17:
        r82.e(r03, r23);
        goto L19
    L16:
        r23 = false;
    L19:
        return C1514n.f14137a;
    L20:
        long r04 = ((C1246f) r8).f12886a;
        float r83 = C1246f.d(r04);
        float r24 = this.f5686b;
        float r84 = r83 * r24;
        float r05 = C1246f.b(r04) * r24;
        X r12 = (X) this.f5687c;
        if (C1246f.d(((C1246f) r12.getValue()).f12886a) == r84) goto L23;
    L25:
        r12.setValue(new C1246f(AbstractC0552a.r(r84, r05)));
    L27:
        return C1514n.f14137a;
    L23:
        if (C1246f.b(((C1246f) r12.getValue()).f12886a) != r05) goto L25;
        goto L25
    }

    public j(f0 r22, float r32) {
        this.f5685a = 1;
        this.f5687c = r22;
        this.f5686b = r32;
        super(1);
    }
}
