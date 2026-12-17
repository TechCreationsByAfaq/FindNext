package E0;

import S.C0485n0;
import S.C0494s0;
import android.view.View;
import com.neartrack.familygps.R;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class s1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f2117a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0494s0 f2118b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2119c;

    public s1(C0494s0 r12, View r22, InterfaceC1690d r32) {
        this.f2118b = r12;
        this.f2119c = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        return new s1(this.f2118b, this.f2119c, r42);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((s1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r9) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2117a;
        C1514n r22 = C1514n.f14137a;
        C0494s0 r32 = this.f2118b;
        View r42 = this.f2119c;
        if (r12 == 0) goto L11;
        if (r12 != 1) goto L10;
        K2.h.R(r9);     // Catch: Throwable -> L7
    L18:
        if (A1.b(r42) != r32) goto L21;
        r42.setTag(R.id.androidx_compose_ui_view_composition_context, null);
    L21:
        return r22;
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        K2.h.R(r9);
        this.f2117a = 1;     // Catch: Throwable -> L7
        Object r92 = O5.H.j(r32.f6565r, new C0485n0(2, null), this);     // Catch: Throwable -> L7
        if (r92 == r02) goto L16;
        r92 = r22;
    L16:
        if (r92 != r02) goto L18;
        return r02;
    L7:
        th = move-exception;
        if (A1.b(r42) != r32) goto L25;
        r42.setTag(R.id.androidx_compose_ui_view_composition_context, null);
    L25:
        throw th;
    }
}
