package S;

import A.C0016j;
import B3.C0091p;
import L5.InterfaceC0302j0;
import java.util.List;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: S.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0489p0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public C0091p f6521a;

    /* renamed from: b, reason: collision with root package name */
    public int f6522b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f6523c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0494s0 f6524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0492r0 f6525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S f6526f;

    public C0489p0(C0494s0 r12, C0492r0 r22, S r32, InterfaceC1690d r42) {
        this.f6524d = r12;
        this.f6525e = r22;
        this.f6526f = r32;
        super(2, r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        C0492r0 r12 = this.f6525e;
        S r22 = this.f6526f;
        C0489p0 r02 = new C0489p0(this.f6524d, r12, r22, r6);
        r02.f6523c = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0489p0) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r14) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f6522b;
        if (r22 == 0) goto L12;
        if (r22 != 1) goto L11;
        C0091p r02 = this.f6521a;
        InterfaceC0302j0 r13 = (InterfaceC0302j0) this.f6523c;
        K2.h.R(r14);     // Catch: Throwable -> L8
    L40:
        r02.d();
        C0494s0 r142 = this.f6524d;
        Object r03 = r142.f6551b;
        monitor-enter(r03);
    L45:
        th = move-exception;
        throw th;
    L43:
        if (r142.f6552c != r13) goto L47;
        r142.f6552c = null;     // Catch: Throwable -> L45
    L47:
        r142.x();     // Catch: Throwable -> L45
        monitor-exit(r03);
        O5.S r143 = C0494s0.f6548v;
        Q.b(this.f6524d.f6568u);
        return C1514n.f14137a;
    L8:
        Throwable th = th;
    L56:
        r02.d();
        C0494s0 r04 = this.f6524d;
        Object r23 = r04.f6551b;
        monitor-enter(r23);
    L61:
        th = move-exception;
        throw th;
    L59:
        if (r04.f6552c != r13) goto L63;
        r04.f6552c = null;     // Catch: Throwable -> L61
    L63:
        r04.x();     // Catch: Throwable -> L61
        monitor-exit(r23);
        O5.S r05 = C0494s0.f6548v;
        Q.b(this.f6524d.f6568u);
        throw th;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        K2.h.R(r14);
        InterfaceC0302j0 r144 = L5.F.o(((L5.D) this.f6523c).d());
        C0494s0.u(this.f6524d, r144);
        C0091p r24 = c0.r.f(new C0016j(this.f6524d, 11));
        Q r42 = this.f6524d.f6568u;
    L13:
        O5.S r52 = C0494s0.f6548v;
        Object r6 = (V.e) r52.getValue();
        Y.b r7 = (Y.b) r6;
        X.c r8 = r7.f7343c;
        if (r8.containsKey(r42) == true) goto L20;
        boolean r9 = r7.isEmpty();
        Z.b r10 = Z.b.f7596a;
        if (r9 == false) goto L19;
        r7 = new Y.b(r42, r42, r8.c(r42, new Y.a(r10, r10)));
        goto L20
    L19:
        Object r92 = r7.f7342b;
        Object r11 = r8.get(r92);
        kotlin.jvm.internal.l.d(r11);
        X.c r82 = r8.c(r92, new Y.a(((Y.a) r11).f7338a, r42)).c(r42, new Y.a(r92, r10));
        r7 = new Y.b(r7.f7341a, r42, r82);
    L20:
        if (r6 == r7) goto L73;
        Object r83 = P5.c.f5608b;
        if (r6 != null) goto L25;
        r6 = r83;
    L25:
        if (r52.h(r6, r7) == false) goto L13;
    L73:
        C0494s0 r43 = this.f6524d;     // Catch: Throwable -> L34
        Object r53 = r43.f6551b;     // Catch: Throwable -> L34
        monitor-enter(r53);     // Catch: Throwable -> L34
        List r44 = r43.A();     // Catch: Throwable -> L53
        monitor-exit(r53);     // Catch: Throwable -> L34
        int r54 = r44.size();     // Catch: Throwable -> L34
        int r62 = 0;
    L31:
        if (r62 >= r54) goto L36;
        ((C0495t) r44.get(r62)).q();     // Catch: Throwable -> L34
        r62 = r62 + 1;     // Catch: Throwable -> L34
        goto L31
    L36:
        C0487o0 r45 = new C0487o0(this.f6525e, this.f6526f, null);     // Catch: Throwable -> L34
        this.f6523c = r144;     // Catch: Throwable -> L34
        this.f6521a = r24;     // Catch: Throwable -> L34
        this.f6522b = 1;     // Catch: Throwable -> L34
        if (L5.F.h(r45, this) != r12) goto L39;
        return r12;
    L39:
        r13 = r144;
        r02 = r24;
        goto L40
    L53:
        th = move-exception;
        throw th;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        r13 = r144;
        th = th;
        r02 = r24;
        goto L56
    }
}
