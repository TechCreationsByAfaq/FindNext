package a2;

import android.content.Context;
import java.util.List;
import o5.C1514n;
import p5.AbstractC1546l;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class V1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P1 f8076a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f8077b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f8078c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8080e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f8081f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Q5.c f8082l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.X f8083m;

    public V1(P1 r12, B5.a r22, Context r32, S.X r42, S.X r52, S.X r6, Q5.c r7, S.X r8, InterfaceC1690d r9) {
        this.f8076a = r12;
        this.f8077b = r22;
        this.f8078c = r32;
        this.f8079d = r42;
        this.f8080e = r52;
        this.f8081f = r6;
        this.f8082l = r7;
        this.f8083m = r8;
        super(2, r9);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r11, InterfaceC1690d r12) {
        Q5.c r7 = this.f8082l;
        S.X r6 = this.f8081f;
        return new V1(this.f8076a, this.f8077b, this.f8078c, this.f8079d, this.f8080e, r6, r7, this.f8083m, r12);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        V1 r13 = (V1) create((L5.D) r12, (InterfaceC1690d) r22);
        C1514n r23 = C1514n.f14137a;
        r13.invokeSuspend(r23);
        return r23;
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        K2.h.R(r9);
        List r92 = AbstractC1546l.e0(new P1[]{P1.f7941d, P1.f7942e, P1.f7939b});
        P1 r03 = this.f8076a;
        if (r92.contains(r03) == false) goto L6;
        this.f8077b.invoke();
    L6:
        if (r03 != P1.f7943f) goto L9;
        Q5.c r93 = this.f8082l;
        S.X r42 = this.f8081f;
        Context r12 = this.f8078c;
        S.X r7 = this.f8079d;
        T3.A.h(r93, this.f8083m, r7, "Scanner unavailable. Enter the code instead.", new C0640v2(r12, r7, this.f8080e, r42, null));
    L9:
        return C1514n.f14137a;
    }
}
