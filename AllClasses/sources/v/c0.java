package v;

import S.C0464d;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class c0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f15973a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f15974b;

    public c0(d0 r12, InterfaceC1690d r22) {
        this.f15974b = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
        return new c0(this.f15974b, r32);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((c0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0048 -> B:21:0x004b). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f15973a;
        d0 r42 = this.f15974b;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        K2.h.R(r8);
    L21:
        n0 r82 = r42.f15990x;
        if (r82 != null) goto L23;
    L11:
        N5.c r83 = r42.f15984C;
        if (r83 == null) goto L17;
        this.f15973a = 1;
        if (r83.a(this) != r02) goto L17;
        return r02;
    L17:
        if (r42.f15990x == null) goto L11;
        C1811q r84 = C1811q.f16063d;
        this.f15973a = 2;
        if (C0464d.H(getContext()).b(new S.T(r84, 0), this) != r02) goto L21;
        return r02;
    L23:
        ((p0) r82).d();
        goto L11
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r8);
        goto L17
    L10:
        K2.h.R(r8);
        goto L11
    }
}
