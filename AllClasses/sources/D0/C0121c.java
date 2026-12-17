package D0;

import B.C0035d;
import B0.InterfaceC0066p;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import e0.AbstractC1005p;
import e0.InterfaceC1004o;
import i0.InterfaceC1178a;
import i0.InterfaceC1183f;
import j0.InterfaceC1214c;
import j0.InterfaceC1220i;
import j0.InterfaceC1223l;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import o5.C1514n;
import o5.InterfaceC1503c;
import s5.C1698l;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1927p;
import x0.EnumC1919h;

/* renamed from: D0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0121c extends AbstractC1005p implements InterfaceC0142y, InterfaceC0133o, q0, o0, C0.d, C0.f, m0, InterfaceC0141x, InterfaceC0134p, InterfaceC1214c, InterfaceC1223l, j0.o, k0, InterfaceC1178a {

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC1004o f1218s;

    /* renamed from: t, reason: collision with root package name */
    public C0.a f1219t;

    /* renamed from: u, reason: collision with root package name */
    public HashSet f1220u;

    @Override // j0.InterfaceC1214c
    public final void E(j0.q r12) {
        D5.b.P("onFocusEvent called on wrong node");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [U.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // C0.f
    public final Object I(C0.g r10) {
        this.f1220u.add(r10);
        AbstractC1005p r02 = this.f11168a;
        if (r02.f11180r == false) goto L50;
        AbstractC1005p r03 = r02.f11172e;
        F r12 = AbstractC0124f.v(this);
    L5:
        if (r12 == null) goto L48;
        if ((((AbstractC1005p) r12.f1052B.f1205f).f11171d & 32) == 0) goto L41;
    L8:
        if (r03 == null) goto L41;
        if ((r03.f11170c & 32) == 0) goto L40;
        AbstractC0132n r22 = r03;
        ?? r42 = 0;
    L12:
        if (r22 == 0) goto L40;
        if ((r22 instanceof C0.d) == true) goto L15;
        if ((r22.f11170c & 32) == 0) goto L39;
        if ((r22 instanceof AbstractC0132n) == false) goto L39;
        AbstractC1005p r52 = r22.f1296t;
        int r6 = 0;
        r22 = r22;
        r42 = r42;
    L25:
        if (r52 == null) goto L37;
        if ((r52.f11170c & 32) == 0) goto L36;
        r6 = r6 + 1;
        r42 = r42;
        if (r6 != 1) goto L31;
        r22 = r52;
        goto L36
    L31:
        if (r42 != 0) goto L33;
        r42 = new U.d(new AbstractC1005p[16]);
    L33:
        if (r22 == 0) goto L35;
        r42.b(r22);
        r22 = 0;
    L35:
        r42.b(r52);
    L36:
        r52 = r52.f11173f;
        r22 = r22;
        r42 = r42;
        goto L25
    L37:
        if (r6 == 1) goto L12;
    L39:
        r22 = AbstractC0124f.f(r42);
        goto L12
    L15:
        C0.d r23 = (C0.d) r22;
        if (r23.j().A(r10) == false) goto L39;
        return r23.j().L(r10);
    L40:
        r03 = r03.f11172e;
    L41:
        r12 = r12.s();
        if (r12 == null) goto L46;
        Y r04 = r12.f1052B;
        if (r04 == null) goto L46;
        r03 = (r0) r04.f1204e;
    L46:
        r03 = null;
        goto L5
    L48:
        return r10.f888a.invoke();
    L50:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    }

    @Override // D0.o0
    public final boolean N() {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((x0.t) r02).f16776d.getClass();
        return true;
    }

    @Override // D0.o0
    public final void P() {
        S();
    }

    @Override // j0.InterfaceC1223l
    public final void R(InterfaceC1220i r12) {
        D5.b.P("applyFocusProperties called on wrong node");
        throw null;
    }

    @Override // D0.o0
    public final void S() {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        B.K r03 = ((x0.t) r02).f16776d;
        if (r03.f294b != 2) goto L6;
        long r52 = SystemClock.uptimeMillis();
        x0.t r22 = (x0.t) r03.f296d;
        x0.s r12 = new x0.s(r22, 1);
        MotionEvent r32 = MotionEvent.obtain(r52, r52, 3, 0.0f, 0.0f, 0);
        r32.setSource(0);
        r12.invoke(r32);
        r32.recycle();
        r03.f294b = 1;
        r22.f16775c = false;
        return;
    }

    @Override // D0.q0
    public final /* synthetic */ boolean T() {
        return false;
    }

    @Override // D0.q0
    public final /* synthetic */ boolean V() {
        return false;
    }

    @Override // D0.q0
    public final void X(K0.j r8) {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        AppendedSemanticsElement r03 = (AppendedSemanticsElement) r02;
        K0.j r12 = new K0.j();
        r12.f3367b = r03.f9097a;
        r03.f9098b.invoke(r12);
        kotlin.jvm.internal.l.e(r8, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        if (r12.f3367b == false) goto L6;
        r8.f3367b = true;
    L6:
        if (r12.f3368c == false) goto L8;
        r8.f3368c = true;
    L8:
        Iterator r04 = r12.f3366a.entrySet().iterator();
    L10:
        if (r04.hasNext() == false) goto L23;
        Map.Entry r13 = (Map.Entry) r04.next();
        K0.u r22 = (K0.u) r13.getKey();
        Object r14 = r13.getValue();
        LinkedHashMap r32 = r8.f3366a;
        if (r32.containsKey(r22) == false) goto L13;
        if ((r14 instanceof K0.a) == false) goto L10;
        Object r42 = r32.get(r22);
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        K0.a r43 = (K0.a) r42;
        String r6 = r43.f3330a;
        if (r6 != null) goto L19;
        r6 = ((K0.a) r14).f3330a;
    L19:
        InterfaceC1503c r44 = r43.f3331b;
        if (r44 != null) goto L22;
        r44 = ((K0.a) r14).f3331b;
    L22:
        r32.put(r22, new K0.a(r6, r44));
        goto L10
    L13:
        r32.put(r22, r14);
        goto L10
    }

    @Override // D0.m0
    public final Object Z(Object r22) {
        kotlin.jvm.internal.l.e(this.f1218s, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        throw new ClassCastException();
    }

    @Override // D0.InterfaceC0142y
    public final int a(Q r32, B0.E r42, int r52) {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((B0.r) r02).a(r32, r42, r52);
    }

    @Override // D0.InterfaceC0133o
    public final void a0() {
        AbstractC0124f.n(this);
    }

    @Override // i0.InterfaceC1178a
    public final Y0.b b() {
        return AbstractC0124f.v(this).f1079w;
    }

    @Override // D0.o0
    public final void b0() {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        x0.t r03 = (x0.t) r02;
    }

    @Override // D0.InterfaceC0133o
    public final void c(H r32) {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((InterfaceC1183f) r02).c(r32);
    }

    @Override // D0.InterfaceC0142y
    public final int d(Q r32, B0.E r42, int r52) {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((B0.r) r02).d(r32, r42, r52);
    }

    @Override // i0.InterfaceC1178a
    public final long e() {
        return I2.b.V(AbstractC0124f.t(this, 128).f425c);
    }

    @Override // D0.InterfaceC0142y
    public final int f(Q r32, B0.E r42, int r52) {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((B0.r) r02).f(r32, r42, r52);
    }

    @Override // D0.InterfaceC0142y
    public final B0.G g(B0.H r32, B0.E r42, long r52) {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((B0.r) r02).g(r32, r42, r52);
    }

    @Override // D0.InterfaceC0134p
    public final void g0(d0 r32) {
        InterfaceC1004o r33 = this.f1218s;
        kotlin.jvm.internal.l.e(r33, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        C0035d r34 = (C0035d) r33;
        if (r34.f337a == true) goto L9;
        r34.f337a = true;
        C1698l r02 = r34.f338b;
        if (r02 == null) goto L7;
        r02.resumeWith(C1514n.f14137a);
    L7:
        r34.f338b = null;
        return;
    }

    @Override // i0.InterfaceC1178a
    public final Y0.k getLayoutDirection() {
        return AbstractC0124f.v(this).f1080x;
    }

    @Override // D0.InterfaceC0142y
    public final int h(Q r32, B0.E r42, int r52) {
        InterfaceC1004o r02 = this.f1218s;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((B0.r) r02).h(r32, r42, r52);
    }

    @Override // C0.d
    public final v0.c j() {
        C0.a r02 = this.f1219t;
        if (r02 == null) goto L6;
        return r02;
    L6:
        return C0.b.f881e;
    }

    @Override // D0.o0
    public final void k() {
        S();
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
    @Override // D0.o0
    public final void m(C1918g r8, EnumC1919h r9, long r10) {
        InterfaceC1004o r102 = this.f1218s;
        kotlin.jvm.internal.l.e(r102, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        B.K r103 = ((x0.t) r102).f16776d;
        ?? r11 = r8.f16734a;
        x0.t r02 = (x0.t) r103.f296d;
        if (r02.f16775c == true) goto L13;
        int r12 = r11.size();
        int r42 = 0;
    L5:
        if (r42 >= r12) goto L12;
        C1927p r52 = (C1927p) r11.get(r42);
        if (AbstractC1925n.a(r52) == true) goto L13;
        if (AbstractC1925n.c(r52) == true) goto L13;
        r42 = r42 + 1;
        goto L5
    L12:
        boolean r13 = false;
    L14:
        int r43 = r103.f294b;
        EnumC1919h r53 = EnumC1919h.f16740c;
        if (r43 != 3) goto L17;
    L23:
        if (r9 != r53) goto L37;
        int r82 = r11.size();
        int r92 = 0;
    L25:
        if (r92 >= r82) goto L30;
        if (AbstractC1925n.c((C1927p) r11.get(r92)) == false) goto L38;
        r92 = r92 + 1;
        goto L25
    L38:
        return;
    L30:
        r103.f294b = 1;
        r02.f16775c = false;
        return;
    L37:
        return;
    L17:
        if (r9 != EnumC1919h.f16738a) goto L20;
        if (r13 == false) goto L20;
        r103.d(r8);
    L20:
        if (r9 != r53) goto L23;
        if (r13 == true) goto L23;
        r103.d(r8);
    L13:
        r13 = true;
        goto L14
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        u0(true);
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        v0();
    }

    public final String toString() {
        return this.f1218s.toString();
    }

    @Override // D0.k0
    public final boolean u() {
        return this.f11180r;
    }

    public final void u0(boolean r52) {
        if (this.f11180r == false) goto L53;
        InterfaceC1004o r02 = this.f1218s;
        if ((this.f11170c & 32) == 0) goto L22;
        if ((r02 instanceof A.Y) == false) goto L12;
        C0120b r12 = new C0120b(this, 0);
        U.d r22 = ((E0.B) AbstractC0124f.w(this)).f1782v0;
        if (r22.i(r12) == true) goto L12;
        r22.b(r12);
    L12:
        if ((r02 instanceof C0.e) == false) goto L22;
        C0.e r13 = (C0.e) r02;
        C0.a r23 = this.f1219t;
        if (r23 != null) goto L16;
    L18:
        C0.a r24 = new C0.a();
        r24.f880e = r13;
        this.f1219t = r24;
        if (AbstractC0124f.d(this) == false) goto L22;
        C0.c r25 = ((E0.B) AbstractC0124f.w(this)).getModifierLocalManager();
        C0.g r14 = r13.getKey();
        r25.f883b.b(this);
        r25.f884c.b(r14);
        r25.a();
        goto L22
    L16:
        if (r23.A(r13.getKey()) == false) goto L18;
        r23.f880e = r13;
        C0.c r26 = ((E0.B) AbstractC0124f.w(this)).getModifierLocalManager();
        C0.g r15 = r13.getKey();
        r26.f883b.b(this);
        r26.f884c.b(r15);
        r26.a();
    L22:
        if ((this.f11170c & 4) == 0) goto L26;
        if (r52 == true) goto L26;
        AbstractC0124f.t(this, 2).J0();
    L26:
        if ((this.f11170c & 2) == 0) goto L35;
        if (AbstractC0124f.d(this) == false) goto L32;
        d0 r16 = this.f11175m;
        kotlin.jvm.internal.l.d(r16);
        ((A) r16).a1(this);
        i0 r17 = r16.f1241I;
        if (r17 == null) goto L32;
        r17.invalidate();
    L32:
        if (r52 == true) goto L35;
        AbstractC0124f.t(this, 2).J0();
        AbstractC0124f.v(this).B();
    L35:
        if ((r02 instanceof C.J) == false) goto L38;
        F r18 = AbstractC0124f.v(this);
        ((C.J) r02).f733a.f773x.setValue(r18);
    L38:
        if ((this.f11170c & 256) != 0) goto L40;
    L44:
        int r53 = this.f11170c;
        if ((r53 & 16) == 0) goto L50;
        if ((r02 instanceof x0.t) == false) goto L50;
        B.K r03 = ((x0.t) r02).f16776d;
        r03.f295c = this.f11175m;
    L50:
        if ((r53 & 8) == 0) goto L55;
        ((E0.B) AbstractC0124f.w(this)).E();
        return;
    L55:
        return;
    L40:
        if ((r02 instanceof C0035d) == false) goto L44;
        if (AbstractC0124f.d(this) == false) goto L44;
        AbstractC0124f.v(this).B();
        goto L44
    L53:
        D5.b.P("initializeModifier called on unattached node");
        throw null;
    }

    public final void v0() {
        if (this.f11180r == false) goto L16;
        InterfaceC1004o r02 = this.f1218s;
        if ((this.f11170c & 32) == 0) goto L13;
        if ((r02 instanceof C0.e) == false) goto L10;
        C0.c r12 = ((E0.B) AbstractC0124f.w(this)).getModifierLocalManager();
        C0.g r22 = ((C0.e) r02).getKey();
        r12.f885d.b(AbstractC0124f.v(this));
        r12.f886e.b(r22);
        r12.a();
    L10:
        if ((r02 instanceof A.Y) == false) goto L13;
        ((A.Y) r02).j(AbstractC0124f.f1267a);
    L13:
        if ((this.f11170c & 8) == 0) goto L18;
        ((E0.B) AbstractC0124f.w(this)).E();
        return;
    L18:
        return;
    L16:
        D5.b.P("unInitializeModifier called on unattached node");
        throw null;
    }

    public final void w0() {
        if (this.f11180r == false) goto L6;
        this.f1220u.clear();
        ((E0.B) AbstractC0124f.w(this)).getSnapshotObserver().a(this, C0123e.f1252b, new C0120b(this, 1));
        return;
    }

    @Override // D0.InterfaceC0141x
    public final void d0(InterfaceC0066p r12) {
    }

    @Override // D0.InterfaceC0141x
    public final void p(long r12) {
    }
}
