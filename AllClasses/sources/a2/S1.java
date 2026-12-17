package a2;

import a.AbstractC0552a;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import o5.C1507g;
import o5.C1514n;
import p5.AbstractC1557w;
import s5.InterfaceC1690d;
import t3.AbstractC1725m;
import t3.C1718f;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class S1 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f8025a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0602m f8026b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0598l f8027c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P1 f8029e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5.c f8030f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S.X f8031l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.X f8032m;

    public S1(C0602m r12, C0598l r22, S.X r32, P1 r42, B5.c r52, S.X r6, S.X r7, InterfaceC1690d r8) {
        this.f8026b = r12;
        this.f8027c = r22;
        this.f8028d = r32;
        this.f8029e = r42;
        this.f8030f = r52;
        this.f8031l = r6;
        this.f8032m = r7;
        super(1, r8);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r11) {
        S.X r6 = this.f8031l;
        S.X r7 = this.f8032m;
        return new S1(this.f8026b, this.f8027c, this.f8028d, this.f8029e, this.f8030f, r6, r7, r11);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((S1) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8025a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L14:
        this.f8028d.setValue("");
        c3 r72 = c3.f8216c;
        P1 r03 = this.f8029e;
        S.X r13 = this.f8032m;
        T3.A.f(r03, this.f8030f, this.f8031l, r13, r72);
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        FirebaseFirestore r73 = FirebaseFirestore.b();
        C0602m r14 = this.f8026b;
        String r42 = this.f8027c.f8398a;
        this.f8025a = 1;
        K5.e r32 = AbstractC0567d0.f8225a;
        C1718f r15 = r73.a("findnextCircles").c(r14.f8425c);
        r73.f10688i.m();
        K.K r33 = new K.K(r73);
        r33.h(r73.a("findnextMemberships").c(r42));
        r33.h(r15.c("members").c(r42));
        r33.h(r15.c("locations").c(r42));
        r33.h(r15.c("signals").c(r42));
        r33.n(r15.c("removed").c(r42), AbstractC1557w.Y(new C1507g("at", AbstractC1725m.f15555a)));
        Task r74 = r33.f();
        kotlin.jvm.internal.l.f(r74, "commit(...)");
        Object r75 = AbstractC0552a.w(r74, this);
        if (r75 == r02) goto L12;
        r75 = r22;
    L12:
        if (r75 != r02) goto L14;
        return r02;
    }
}
