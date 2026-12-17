package O5;

import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import u5.AbstractC1789i;

/* renamed from: O5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0377c extends P5.g {

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC1789i f4689d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC1789i f4690e;

    /* JADX WARN: Multi-variable type inference failed */
    public C0377c(B5.e r12, InterfaceC1696j r22, int r32, N5.a r42) {
        super(r22, r32, r42);
        AbstractC1789i r13 = (AbstractC1789i) r12;
        this.f4689d = r13;
        this.f4690e = r13;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [B5.e, u5.i] */
    @Override // P5.g
    public final Object a(N5.s r6, InterfaceC1690d r7) {
        if ((r7 instanceof C0376b) == false) goto L7;
        C0376b r02 = (C0376b) r7;
        int r12 = r02.f4688d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f4688d = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f4686b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f4688d;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r6 = r02.f4685a;
        K2.h.R(r72);
    L21:
        if (((N5.r) r6).f4348d.u() == false) goto L24;
        return r32;
    L24:
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r72);
        r02.f4685a = r6;
        r02.f4688d = 1;
        Object r73 = this.f4689d.invoke(r6, r02);
        if (r73 == r13) goto L18;
        r73 = r32;
    L18:
        if (r73 != r13) goto L21;
        return r13;
    L7:
        r02 = new C0376b(this, (AbstractC1783c) r7);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.e, u5.i] */
    @Override // P5.g
    public final P5.g b(InterfaceC1696j r32, int r42, N5.a r52) {
        return new C0377c(this.f4690e, r32, r42, r52);
    }

    @Override // P5.g
    public final String toString() {
        return "block[" + this.f4689d + "] -> " + super.toString();
    }
}
