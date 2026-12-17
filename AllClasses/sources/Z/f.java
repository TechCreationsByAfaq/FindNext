package z;

import K.E;
import L5.D;
import O5.G;
import S.X;
import java.util.ArrayList;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class f extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f17124a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f17125b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X f17126c;

    public f(j r12, X r22, InterfaceC1690d r32) {
        this.f17125b = r12;
        this.f17126c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new f(this.f17125b, this.f17126c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((f) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f17124a;
        if (r12 == 0) goto L9;
        if (r12 != 1) goto L8;
        K2.h.R(r7);
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r7);
        ArrayList r72 = new ArrayList();
        G r13 = this.f17125b.f17128a;
        int r52 = 7;
        E r32 = new E(r52, r72, this.f17126c);
        this.f17124a = 1;
        r13.getClass();
        G.i(r13, r32, this);
        return r02;
    }
}
