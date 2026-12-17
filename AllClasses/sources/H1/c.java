package H1;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class c extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2767a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2768b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1789i f2769c;

    /* JADX WARN: Multi-variable type inference failed */
    public c(B5.e r12, InterfaceC1690d r22) {
        this.f2769c = (AbstractC1789i) r12;
        super(2, r22);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        c r02 = new c(this.f2769c, r42);
        r02.f2768b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((c) create((b) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B5.e, u5.i] */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r42) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2767a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r42);
    L11:
        b r43 = (b) r42;
        l.e(r43, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) r43.f2766b.f16851b).set(true);
        return r43;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r42);
        b r44 = (b) this.f2768b;
        this.f2767a = 1;
        r42 = this.f2769c.invoke(r44, this);
        if (r42 != r02) goto L11;
        return r02;
    }
}
