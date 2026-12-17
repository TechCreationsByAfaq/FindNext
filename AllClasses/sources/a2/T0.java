package a2;

import a.AbstractC0552a;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import i3.C1208i;
import java.util.List;
import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class T0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8045a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f8046b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8047c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8048d;

    public T0(FirebaseAuth r12, S.X r22, S.X r32, InterfaceC1690d r42) {
        this.f8046b = r12;
        this.f8047c = r22;
        this.f8048d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        S.X r02 = this.f8047c;
        S.X r12 = this.f8048d;
        return new T0(this.f8046b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((T0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8045a;
        C1514n r22 = C1514n.f14137a;
        S.X r32 = this.f8048d;
        String r52 = null;
        if (r12 == 0) goto L13;
        if (r12 != 1) goto L12;
        K2.h.R(r7);     // Catch: Exception -> L7 CancellationException -> L9
    L36:
    L33:
        return r22;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        K2.h.R(r7);
        S.X r72 = this.f8047c;
        List r13 = X0.f8104f;
        if (((Boolean) r72.getValue()).booleanValue() == false) goto L35;
        FirebaseAuth r73 = this.f8046b;
        if (r73.f10657f != null) goto L35;
        r32.setValue(null);
        Task r74 = r73.e();     // Catch: Exception -> L7 CancellationException -> L9
        kotlin.jvm.internal.l.f(r74, "signInAnonymously(...)");     // Catch: Exception -> L7 CancellationException -> L9
        this.f8045a = 1;     // Catch: Exception -> L7 CancellationException -> L9
        if (AbstractC0552a.w(r74, this) != r02) goto L36;
        return r02;
    L35:
        return r22;
    L9:
        e = move-exception;
        throw e;
    L7:
        e = move-exception;
        if ((e instanceof C1208i) == false) goto L25;
        C1208i r75 = (C1208i) e;
    L26:
        if (r75 == null) goto L29;
        r52 = r75.f12590a;
    L29:
        if (kotlin.jvm.internal.l.c(r52, "ERROR_OPERATION_NOT_ALLOWED") == false) goto L31;
        String r76 = "Family circles are currently unavailable.";
    L32:
        List r03 = X0.f8104f;
        r32.setValue(r76);
        goto L33
    L31:
        r76 = "Could not connect to Family. Check your connection and try again.";
        goto L32
    L25:
        r75 = null;
        goto L26
    }
}
