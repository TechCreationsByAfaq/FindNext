package D0;

import l0.AbstractC1288p;
import o5.C1514n;

/* loaded from: classes.dex */
public final class M extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1143a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1144b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1145c;

    public /* synthetic */ M(Object r12, int r22, long r32) {
        this.f1143a = r22;
        this.f1145c = r12;
        this.f1144b = r32;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1143a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        S r02 = ((N) this.f1145c).a().B0();
        kotlin.jvm.internal.l.d(r02);
        r02.a(this.f1144b);
        return C1514n.f14137a;
    L5:
        return ((l0.P) ((AbstractC1288p) this.f1145c)).b(this.f1144b);
    }
}
