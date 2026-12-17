package a2;

import L5.C0309n;
import android.content.Context;
import android.location.LocationManager;
import android.os.CancellationSignal;
import g1.AbstractC1126h;
import m1.AbstractC1363k;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0612o1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8481a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8482b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LocationManager f8483c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8484d;

    public C0612o1(Context r12, LocationManager r22, String r32, InterfaceC1690d r42) {
        this.f8482b = r12;
        this.f8483c = r22;
        this.f8484d = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        LocationManager r02 = this.f8483c;
        String r12 = this.f8484d;
        return new C0612o1(this.f8482b, r02, r12, r52);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0612o1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f8481a;
        if (r22 == 0) goto L8;
        if (r22 != 1) goto L7;
        K2.h.R(r9);
    L16:
        return r9;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r9);
        Context r92 = this.f8482b;
        LocationManager r23 = this.f8483c;
        String r32 = this.f8484d;
        this.f8481a = 1;
        C0309n r42 = new C0309n(1, AbstractC1693g.H(this));
        r42.s();
        CancellationSignal r52 = new CancellationSignal();
        r42.u(new N5.q(r52, 1));
        AbstractC1363k.a(r23, r32, r52, AbstractC1126h.getMainExecutor(r92), new C0620q1(r42, 0));     // Catch: IllegalArgumentException -> L11 SecurityException -> L12
    L13:
        r9 = r42.r();
        EnumC1740a r02 = EnumC1740a.f15587a;
        if (r9 != r12) goto L16;
        return r12;
    L11:
        r42.resumeWith(null);
    L12:
        r42.resumeWith(null);
        goto L13
    }
}
