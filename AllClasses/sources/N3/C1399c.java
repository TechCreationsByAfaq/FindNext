package n3;

import D1.InterfaceC0152i;
import H1.i;
import L5.D;
import kotlin.jvm.internal.l;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: n3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1399c extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f13622a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1404h f13623b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.c f13624c;

    public C1399c(C1404h r12, B5.c r22, InterfaceC1690d r32) {
        this.f13623b = r12;
        this.f13624c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new C1399c(this.f13623b, this.f13624c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1399c) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f13622a;
        C1404h r32 = this.f13623b;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L10;
        K2.h.R(r7);     // Catch: Throwable -> L7
    L17:
        H1.b r72 = (H1.b) r7;     // Catch: Throwable -> L7
        r32.f13639b.set(Boolean.FALSE);
        return r72;
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r7);
        Object r73 = r32.f13639b.get();
        Boolean r13 = Boolean.TRUE;
        if (l.c(r73, r13) == true) goto L23;
        r32.f13639b.set(r13);
        InterfaceC0152i r74 = r32.f13640c;     // Catch: Throwable -> L7
        C1398b r14 = new C1398b(this.f13624c, null);     // Catch: Throwable -> L7
        this.f13622a = 1;     // Catch: Throwable -> L7
        r7 = r74.a(new i(r14, null), this);     // Catch: Throwable -> L7
        if (r7 != r02) goto L17;
        return r02;
    L23:
        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
    L7:
        th = move-exception;
        r32.f13639b.set(Boolean.FALSE);
        throw th;
    }
}
