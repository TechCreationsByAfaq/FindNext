package v;

import D0.AbstractC0124f;
import D0.AbstractC0132n;
import android.view.ViewGroup;
import android.view.ViewParent;
import e0.AbstractC1005p;
import h0.C1137d;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import x.C1867a;

/* renamed from: v.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1797c extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public z.l f15968a;

    /* renamed from: b, reason: collision with root package name */
    public int f15969b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1790A f15970c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f15971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z.j f15972e;

    public C1797c(C1790A r12, long r22, z.j r42, InterfaceC1690d r52) {
        this.f15970c = r12;
        this.f15971d = r22;
        this.f15972e = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        long r22 = this.f15971d;
        z.j r42 = this.f15972e;
        return new C1797c(this.f15970c, r22, r42, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1797c) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r17) {
        EnumC1740a r22 = EnumC1740a.f15587a;
        int r32 = this.f15969b;
        C1790A r42 = this.f15970c;
        if (r32 == 0) goto L10;
        if (r32 == 1) goto L9;
        if (r32 != 2) goto L8;
        z.l r12 = this.f15968a;
        K2.h.R(r17);
    L84:
        r42.f15887E = r12;
        return C1514n.f14137a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        K2.h.R(r17);
    L81:
        r12 = new z.l(this.f15971d);
        this.f15968a = r12;
        this.f15969b = 2;
        if (this.f15972e.a(r12, this) != r22) goto L84;
        return r22;
    L10:
        K2.h.R(r17);
        r42.getClass();
        kotlin.jvm.internal.t r33 = new kotlin.jvm.internal.t();
        C1867a r6 = x.V.f16504t;
        C1137d r7 = new C1137d(r33, 1);
        AbstractC1005p r8 = r42.f11168a;
        if (r8.f11180r == false) goto L87;
        AbstractC1005p r82 = r8.f11172e;
        D0.F r9 = AbstractC0124f.v(r42);
    L13:
        if (r9 == null) goto L63;
        if ((((AbstractC1005p) r9.f1052B.f1205f).f11171d & 262144) == 0) goto L56;
    L16:
        if (r82 == null) goto L56;
        if ((r82.f11170c & 262144) == 0) goto L55;
        AbstractC0132n r11 = r82;
        ?? r14 = 0;
    L20:
        if (r11 == 0) goto L55;
        if ((r11 instanceof D0.t0) == true) goto L23;
        if ((r11.f11170c & 262144) == 0) goto L32;
        boolean r15 = true;
    L33:
        if (r15 == false) goto L54;
        if ((r11 instanceof AbstractC0132n) == false) goto L54;
        AbstractC1005p r152 = r11.f1296t;
        int r10 = 0;
        r11 = r11;
        r14 = r14;
    L37:
        if (r152 == null) goto L52;
        if ((r152.f11170c & 262144) == 0) goto L41;
        boolean r13 = true;
    L42:
        if (r13 == false) goto L51;
        r10 = r10 + 1;
        r14 = r14;
        if (r10 != 1) goto L46;
        r11 = r152;
        goto L51
    L46:
        if (r14 != 0) goto L48;
        r14 = new U.d(new AbstractC1005p[16]);
    L48:
        if (r11 == 0) goto L50;
        r14.b(r11);
        r11 = 0;
    L50:
        r14.b(r152);
    L51:
        r152 = r152.f11173f;
        r11 = r11;
        r14 = r14;
        goto L37
    L41:
        r13 = false;
        goto L42
    L52:
        if (r10 == 1) goto L20;
    L54:
        r11 = AbstractC0124f.f(r14);
        goto L20
    L32:
        r15 = false;
        goto L33
    L23:
        D0.t0 r112 = (D0.t0) r11;
        if (r6.equals(r112.o()) == false) goto L26;
        boolean r113 = ((Boolean) r7.invoke(r112)).booleanValue();
    L27:
        if (r113 == true) goto L54;
    L26:
        r113 = true;
    L55:
        r82 = r82.f11172e;
    L56:
        r9 = r9.s();
        if (r9 == null) goto L61;
        D0.Y r83 = r9.f1052B;
        if (r83 == null) goto L61;
        r82 = (D0.r0) r83.f1204e;
    L61:
        r82 = null;
    L63:
        if (r33.f12977a == true) goto L76;
        int r34 = AbstractC1791B.f15901b;
        ViewParent r35 = AbstractC0124f.x(r42).getParent();
    L65:
        if (r35 == null) goto L72;
        if ((r35 instanceof ViewGroup) == false) goto L72;
        ViewGroup r36 = (ViewGroup) r35;
        if (r36.shouldDelayChildPressedState() == true) goto L70;
        r35 = r36.getParent();
        goto L65
    L70:
        boolean r37 = true;
    L73:
        if (r37 == true) goto L76;
        boolean r102 = false;
    L77:
        if (r102 == false) goto L81;
        long r62 = AbstractC1791B.f15900a;
        this.f15969b = 1;
        if (L5.F.i(r62, this) != r22) goto L81;
        return r22;
    L72:
        r37 = false;
    L76:
        r102 = true;
        goto L77
    L87:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }
}
