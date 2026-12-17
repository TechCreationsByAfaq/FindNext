package n3;

import L5.D;
import O5.H;
import O5.InterfaceC0382h;
import java.util.Arrays;
import kotlin.jvm.internal.l;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: n3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1401e extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f13627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1404h f13628b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H1.e f13629c;

    public C1401e(C1404h r12, H1.e r22, InterfaceC1690d r32) {
        this.f13628b = r12;
        this.f13629c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        H1.e r02 = this.f13629c;
        return new C1401e(this.f13628b, r02, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1401e) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f13627a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L11:
        H1.b r43 = (H1.b) r42;
        if (r43 == null) goto L18;
        H1.e r13 = this.f13629c;
        l.g(r13, "key");
        Object r44 = r43.f2765a.get(r13);
        if ((r44 instanceof byte[]) == false) goto L16;
        byte[] r45 = (byte[]) r44;
        r44 = Arrays.copyOf(r45, r45.length);
        l.f(r44, "copyOf(this, size)");
    L16:
        if (r44 == null) goto L18;
        return r44;
    L18:
        return -1L;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        InterfaceC0382h r46 = this.f13628b.f13640c.b();
        this.f13627a = 1;
        r42 = H.k(r46, this);
        if (r42 != r02) goto L11;
        return r02;
    }
}
