package D;

import C.C0109k;
import D0.d0;
import L5.D;
import L5.F;
import kotlin.jvm.internal.m;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class h extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1034a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f1035b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f1036c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f1037d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0109k f1038e;

    /* JADX WARN: Multi-variable type inference failed */
    public h(i r12, d0 r22, B5.a r32, C0109k r42, InterfaceC1690d r52) {
        this.f1035b = r12;
        this.f1036c = r22;
        this.f1037d = (m) r32;
        this.f1038e = r42;
        super(2, r52);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r8, InterfaceC1690d r9) {
        ?? r32 = this.f1037d;
        C0109k r42 = this.f1038e;
        d0 r22 = this.f1036c;
        h r6 = new h(this.f1035b, r22, r32, r42, r9);
        r6.f1034a = r8;
        return r6;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((h) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r6) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r6);
        D r62 = (D) this.f1034a;
        d0 r12 = this.f1036c;
        ?? r22 = this.f1037d;
        i r32 = this.f1035b;
        F.x(r62, null, new f(r32, r12, r22, null), 3);
        return F.x(r62, null, new g(r32, this.f1038e, null), 3);
    }
}
