package a2;

import com.google.firebase.firestore.FirebaseFirestore;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class V0 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f8073a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0602m f8074b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FirebaseFirestore f8075c;

    public V0(C0602m r12, FirebaseFirestore r22, InterfaceC1690d r32) {
        this.f8074b = r12;
        this.f8075c = r22;
        super(1, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r42) {
        return new V0(this.f8074b, this.f8075c, r42);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((V0) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8073a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L14:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        String r43 = this.f8074b.f8425c;
        if (r43 == null) goto L14;
        this.f8073a = 1;
        if (AbstractC0619q0.c(this.f8075c, r43, this) != r02) goto L14;
        return r02;
    }
}
