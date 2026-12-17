package a2;

import a.AbstractC0552a;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.p1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0616p1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M3.b f8500b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8501c;

    public C0616p1(M3.b r12, S.X r22, InterfaceC1690d r32) {
        this.f8500b = r12;
        this.f8501c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C0616p1(this.f8500b, this.f8501c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0616p1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r52) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8499a;
        M3.b r22 = this.f8500b;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L10;
        K2.h.R(r52);     // Catch: CancellationException -> L7 Exception -> L19
    L15:
        this.f8501c.setValue(AbstractC0623r1.k(r22));     // Catch: CancellationException -> L7 Exception -> L19
        goto L17
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r52);
        Task r53 = r22.a();     // Catch: CancellationException -> L7 Exception -> L19
        kotlin.jvm.internal.l.f(r53, "fetchAndActivate(...)");     // Catch: CancellationException -> L7 Exception -> L19
        this.f8499a = 1;     // Catch: CancellationException -> L7 Exception -> L19
        if (AbstractC0552a.w(r53, this) != r02) goto L15;
        return r02;
    L7:
        e = move-exception;
        throw e;
    L17:
        return C1514n.f14137a;
    }
}
