package a2;

import com.google.firebase.firestore.FirebaseFirestore;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.q2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0621q2 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f8515a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8516b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N1 f8517c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f8520f;

    public C0621q2(String r12, N1 r22, S.X r32, S.X r42, S.X r52, InterfaceC1690d r6) {
        this.f8516b = r12;
        this.f8517c = r22;
        this.f8518d = r32;
        this.f8519e = r42;
        this.f8520f = r52;
        super(1, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r9) {
        S.X r42 = this.f8519e;
        S.X r52 = this.f8520f;
        return new C0621q2(this.f8516b, this.f8517c, this.f8518d, r42, r52, r9);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((C0621q2) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8515a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r52);
    L13:
        P1 r53 = P1.f7945m;
        S.X r03 = this.f8520f;
        T3.A.e(this.f8519e, r03, r53);
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r52);
        FirebaseFirestore r54 = FirebaseFirestore.b();
        String r13 = this.f8516b;
        if (r13 == null) goto L16;
        String r32 = (String) this.f8518d.getValue();
        this.f8515a = 1;
        if (AbstractC0567d0.b(r54, r13, this.f8517c, r32, this) != r02) goto L13;
        return r02;
    L16:
        throw new IllegalArgumentException("Required value was null.");
    }
}
