package E0;

import L5.C0309n;
import S.C0469f0;
import android.view.Choreographer;
import d4.AbstractC0984a;
import java.util.ArrayList;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.C1691e;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: E0.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0203n0 implements S.S {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2098a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2099b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2100c;

    public C0203n0(Choreographer r22, C0199l0 r32) {
        this.f2098a = 0;
        this.f2099b = r22;
        this.f2100c = r32;
    }

    private final Object a(B5.c r52, AbstractC1783c r6) {
        C0199l0 r02 = (C0199l0) this.f2100c;
        if (r02 != null) goto L8;
        InterfaceC1694h r03 = r6.getContext().get(C1691e.f15463a);
        if ((r03 instanceof C0199l0) == false) goto L7;
        r02 = (C0199l0) r03;
        goto L8
    L7:
        r02 = null;
    L8:
        C0309n r12 = new C0309n(1, AbstractC1693g.H(r6));
        r12.s();
        ChoreographerFrameCallbackC0201m0 r62 = new ChoreographerFrameCallbackC0201m0(r12, this, r52);
        if (r02 != null) goto L11;
    L24:
        ((Choreographer) this.f2099b).postFrameCallback(r62);
        r12.u(new A.x0(9, this, r62));
    L25:
        Object r53 = r12.r();
        EnumC1740a r63 = EnumC1740a.f15587a;
        return r53;
    L11:
        if (kotlin.jvm.internal.l.c(r02.f2060a, (Choreographer) this.f2099b) == false) goto L24;
        Object r54 = r02.f2062c;
        monitor-enter(r54);
        r02.f2064e.add(r62);     // Catch: Throwable -> L18
        if (r02.f2067m == true) goto L20;
        r02.f2067m = true;     // Catch: Throwable -> L18
        r02.f2060a.postFrameCallback(r02.f2068n);     // Catch: Throwable -> L18
    L20:
        monitor-exit(r54);
        r12.u(new A.x0(8, r02, r62));
    L18:
        th = move-exception;
        throw th;
    }

    @Override // S.S
    public final Object b(B5.c r7, AbstractC1783c r8) {
        switch(this.f2098a) {
            case 0: goto L41;
            default: goto L5;
        };
    L5:
        if ((r8 instanceof C0469f0) == false) goto L9;
        C0469f0 r02 = (C0469f0) r8;
        int r12 = r02.f6428e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L9;
        r02.f6428e = r12 - Integer.MIN_VALUE;
    L10:
        Object r82 = r02.f6426c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f6428e;
        if (r22 == 0) goto L18;
        if (r22 == 1) goto L17;
        if (r22 != 2) goto L16;
        K2.h.R(r82);
    L36:
        return r82;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        r7 = r02.f6425b;
        C0203n0 r23 = r02.f6424a;
        K2.h.R(r82);
    L32:
        S.S r83 = (S.S) r23.f2099b;
        r02.f6424a = null;
        r02.f6425b = null;
        r02.f6428e = 2;
        r82 = r83.b(r7, r02);
        if (r82 != r13) goto L36;
        return r13;
    L18:
        K2.h.R(r82);
        S.N r84 = (S.N) this.f2100c;
        r02.f6424a = this;
        r02.f6425b = r7;
        r02.f6428e = 1;
        if (r84.e() == false) goto L21;
        Object r85 = C1514n.f14137a;
    L29:
        if (r85 == r13) goto L44;
        r23 = this;
        goto L32
    L44:
        return r13;
    L21:
        C0309n r24 = new C0309n(1, AbstractC1693g.H(r02));
        r24.s();
        Object r42 = r84.f6372c;
        monitor-enter(r42);
        ((ArrayList) r84.f6373d).add(r24);     // Catch: Throwable -> L37
        monitor-exit(r42);
        r24.u(new A.x0(24, r84, r24));
        r85 = r24.r();
        if (r85 == r13) goto L29;
        r85 = C1514n.f14137a;
    L37:
        th = move-exception;
        throw th;
    L9:
        r02 = new C0469f0(this, r8);
        goto L10
    L41:
        return a(r7, r8);
    }

    @Override // s5.InterfaceC1696j
    public final Object fold(Object r22, B5.e r32) {
        switch(this.f2098a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return r32.invoke(r22, this);
    L7:
        return r32.invoke(r22, this);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1694h get(InterfaceC1695i r22) {
        switch(this.f2098a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return AbstractC0984a.D(this, r22);
    L7:
        return AbstractC0984a.D(this, r22);
    }

    @Override // s5.InterfaceC1694h
    public final InterfaceC1695i getKey() {
        switch(this.f2098a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return S.Q.f6392b;
    L7:
        return S.Q.f6392b;
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j minusKey(InterfaceC1695i r22) {
        switch(this.f2098a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return AbstractC0984a.K(this, r22);
    L7:
        return AbstractC0984a.K(this, r22);
    }

    @Override // s5.InterfaceC1696j
    public final InterfaceC1696j plus(InterfaceC1696j r22) {
        switch(this.f2098a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return AbstractC0984a.M(this, r22);
    L7:
        return AbstractC0984a.M(this, r22);
    }

    public C0203n0(S.S r22) {
        this.f2098a = 1;
        this.f2099b = r22;
        this.f2100c = new S.N();
    }
}
