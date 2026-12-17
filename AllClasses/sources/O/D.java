package O;

import D0.C0136s;
import D0.H;
import K.K;
import android.util.Log;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import c5.AbstractC0819g;
import c5.InterfaceC0821i;
import c5.Z;
import c5.p0;
import e5.AbstractC1029c;
import e5.InterfaceC1024a0;
import e5.c2;
import j5.C1233a;
import java.io.IOException;
import java.util.ArrayList;
import k0.C1243c;
import k0.C1246f;
import l0.C1278f;
import l0.C1292u;
import p5.AbstractC1545k;
import r.C1604m;
import r1.InterfaceC1656n;
import r1.InterfaceC1657o;
import r1.U;
import u.AbstractC1742A;
import u.AbstractC1751d;
import u.C1750c;
import u.l0;
import x0.AbstractC1925n;
import x0.C1917f;
import x0.C1927p;
import z.C1981a;
import z.C1982b;

/* loaded from: classes.dex */
public final class D implements InterfaceC1024a0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4358a;

    /* renamed from: b, reason: collision with root package name */
    public Object f4359b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4360c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4361d;

    /* renamed from: e, reason: collision with root package name */
    public Object f4362e;

    /* JADX WARN: Multi-variable type inference failed */
    public D(B5.a r12, boolean r22) {
        this.f4358a = r22;
        this.f4359b = (kotlin.jvm.internal.m) r12;
        this.f4360c = AbstractC1751d.a(0.0f);
        this.f4361d = new ArrayList();
    }

    @Override // e5.InterfaceC1024a0
    public boolean c() {
        return this.f4358a;
    }

    @Override // e5.InterfaceC1024a0
    public void close() {
        boolean r02 = true;
        this.f4358a = true;
        if (((byte[]) this.f4361d) != null) goto L6;
        r02 = false;
    L6:
        v0.c.z("Lack of request message. GET request is only supported for unary requests", r02);
        ((f5.k) ((AbstractC1029c) this.f4362e)).f12038o.x((Z) this.f4359b, (byte[]) this.f4361d);
        this.f4361d = null;
        this.f4359b = null;
    }

    @Override // e5.InterfaceC1024a0
    public void d(C1233a r15) {
        int r12 = 0;
        if (((byte[]) this.f4361d) != null) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("writePayload should not be called multiple times", r02);
        this.f4361d = Z2.g.b(r15);     // Catch: IOException -> L21
        c2 r152 = (c2) this.f4360c;
        AbstractC0819g[] r03 = r152.f11625a;
        int r22 = r03.length;
        int r32 = 0;
    L9:
        if (r32 >= r22) goto L11;
        r03[r32].i(0);
        r32 = r32 + 1;
        goto L9
    L11:
        byte[] r04 = (byte[]) this.f4361d;
        long r9 = r04.length;
        long r11 = r04.length;
        AbstractC0819g[] r05 = r152.f11625a;
        int r23 = r05.length;
        int r13 = 0;
    L12:
        if (r13 >= r23) goto L14;
        r05[r13].j(0, r9, r11);
        r13 = r13 + 1;
        goto L12
    L14:
        long r24 = ((byte[]) this.f4361d).length;
        AbstractC0819g[] r153 = r152.f11625a;
        int r06 = r153.length;
        int r42 = 0;
    L15:
        if (r42 >= r06) goto L17;
        r153[r42].k(r24);
        r42 = r42 + 1;
        goto L15
    L17:
        long r25 = ((byte[]) this.f4361d).length;
        int r07 = r153.length;
    L18:
        if (r12 >= r07) goto L20;
        r153[r12].l(r25);
        r12 = r12 + 1;
        goto L18
    L20:
        return;
    L21:
        e = move-exception;
        throw new RuntimeException(e);
    L5:
        r02 = false;
        goto L6
    }

    public boolean e(float r42, float r52) {
        if (this.f4358a == false) goto L14;
        ViewParent r02 = h(0);
        if (r02 != null) goto L12;
        return false;
    L12:
        return U.b(r02, (NestedScrollView) this.f4361d, r42, r52);
    L9:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r02 + " does not implement interface method onNestedPreFling", e);
        return false;
    L14:
        return false;
    }

    public boolean f(int r17, int r18, int r19, int r20, int[] r21, int r22, int[] r23) {
        if (this.f4358a == false) goto L40;
        ViewParent r32 = h(r22);
        if (r32 != null) goto L8;
        return false;
    L8:
        if (r17 != 0) goto L15;
        if (r18 != 0) goto L15;
        if (r19 != 0) goto L15;
        if (r20 != 0) goto L15;
        if (r21 == null) goto L40;
        r21[0] = 0;
        r21[1] = 0;
    L15:
        NestedScrollView r13 = (NestedScrollView) this.f4361d;
        if (r21 == null) goto L18;
        r13.getLocationInWindow(r21);
        int r14 = r21[0];
        int r15 = r21[1];
    L19:
        if (r23 == null) goto L21;
        int[] r10 = r23;
    L26:
        if ((r32 instanceof InterfaceC1657o) == false) goto L28;
        ((InterfaceC1657o) r32).c(r13, r17, r18, r19, r20, r22, r10);
    L37:
        if (r21 == null) goto L39;
        r13.getLocationInWindow(r21);
        r21[0] = r21[0] - r14;
        r21[1] = r21[1] - r15;
    L39:
        return true;
    L28:
        r10[0] = r10[0] + r19;
        r10[1] = r10[1] + r20;
        if ((r32 instanceof InterfaceC1656n) == false) goto L31;
        ((InterfaceC1656n) r32).f(r13, r17, r18, r19, r20, r22);
        goto L37
    L31:
        if (r22 != 0) goto L37;
        U.d(r32, r13, r17, r18, r19, r20);     // Catch: AbstractMethodError -> L35
    L35:
        e = move-exception;
        Log.e("ViewParentCompat", "ViewParent " + r32 + " does not implement interface method onNestedScroll", e);
        goto L37
    L21:
        if (((int[]) this.f4362e) != null) goto L23;
        this.f4362e = new int[2];
    L23:
        int[] r42 = (int[]) this.f4362e;
        r42[0] = 0;
        r42[1] = 0;
        r10 = r42;
        goto L26
    L18:
        r14 = 0;
        r15 = 0;
    L40:
        return false;
    }

    public void g(H r12, float r13, long r14) {
        float r02 = ((Number) ((C1750c) this.f4360c).c()).floatValue();
        if (r02 <= 0.0f) goto L16;
        long r32 = C1292u.b(r02, r14);
        if (this.f4358a == false) goto L12;
        float r8 = C1246f.d(r12.e());
        float r9 = C1246f.b(r12.e());
        C1278f r142 = r12.f1091a.f13598b;
        long r03 = r142.z();
        r142.o().p();
        ((C1278f) ((C.y) r142.f13045a).f877b).o().h(0.0f, 0.0f, r8, r9, 1);     // Catch: Throwable -> L9
        f5.f.f(r12, r32, r13, 0, null, 124);     // Catch: Throwable -> L9
        f5.f.z(r142, r03);
        return;
    L9:
        th = move-exception;
        f5.f.z(r142, r03);
        throw th;
    L12:
        f5.f.f(r12, r32, r13, 0, null, 124);
        return;
    }

    public ViewParent h(int r22) {
        if (r22 == 0) goto L10;
        if (r22 == 1) goto L8;
        return null;
    L8:
        return (ViewParent) this.f4360c;
    L10:
        return (ViewParent) this.f4359b;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [B5.a, kotlin.jvm.internal.m] */
    public void i(z.i r8, L5.D r9) {
        boolean r02 = r8 instanceof z.g;
        ArrayList r12 = (ArrayList) this.f4361d;
        if (r02 == false) goto L6;
        r12.add(r8);
    L23:
        z.i r13 = (z.i) AbstractC1545k.B0(r12);
        if (kotlin.jvm.internal.l.c((z.i) this.f4362e, r13) == false) goto L26;
        return;
    L26:
        if (r13 == null) goto L47;
        h r52 = (h) ((kotlin.jvm.internal.m) this.f4359b).invoke();
        if (r02 == false) goto L31;
        float r82 = r52.f4398c;
    L37:
        l0 r03 = u.f4438a;
        boolean r04 = r13 instanceof z.g;
        l0 r53 = u.f4438a;
        if (r04 == false) goto L41;
    L46:
        L5.F.x(r9, null, new B(this, r82, r53, null), 3);
    L57:
        this.f4362e = r13;
        return;
    L41:
        if ((r13 instanceof z.d) == false) goto L44;
        r53 = new l0(45, AbstractC1742A.f15599c, 2);
        goto L46
    L44:
        if ((r13 instanceof C1982b) == false) goto L46;
        r53 = new l0(45, AbstractC1742A.f15599c, 2);
        goto L46
    L31:
        if ((r8 instanceof z.d) == false) goto L34;
        r82 = r52.f4397b;
        goto L37
    L34:
        if ((r8 instanceof C1982b) == false) goto L36;
        r82 = r52.f4396a;
        goto L37
    L36:
        r82 = 0.0f;
        goto L37
    L47:
        z.i r83 = (z.i) this.f4362e;
        l0 r05 = u.f4438a;
        boolean r06 = r83 instanceof z.g;
        l0 r54 = u.f4438a;
        if (r06 == false) goto L51;
    L56:
        L5.F.x(r9, null, new C(this, r54, null), 3);
        goto L57
    L51:
        if ((r83 instanceof z.d) == true) goto L56;
        if ((r83 instanceof C1982b) == false) goto L56;
        r54 = new l0(150, AbstractC1742A.f15599c, 2);
        goto L56
    L6:
        if ((r8 instanceof z.h) == false) goto L9;
        r12.remove(((z.h) r8).f17127a);
        goto L23
    L9:
        if ((r8 instanceof z.d) == false) goto L12;
        r12.add(r8);
        goto L23
    L12:
        if ((r8 instanceof z.e) == false) goto L15;
        r12.remove(((z.e) r8).f17123a);
        goto L23
    L15:
        if ((r8 instanceof C1982b) == false) goto L18;
        r12.add(r8);
        goto L23
    L18:
        if ((r8 instanceof z.c) == false) goto L21;
        r12.remove(((z.c) r8).f17122a);
        goto L23
    L21:
        if ((r8 instanceof C1981a) == false) goto L59;
        r12.remove(((C1981a) r8).f17121a);
        goto L23
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int j(p0 r19, E0.B r20, boolean r21) {
        C0136s r02 = (C0136s) this.f4362e;
        if (this.f4358a == false) goto L48;
        return 0;
    L48:
        this.f4358a = true;     // Catch: Throwable -> L17
        K r42 = ((x2.i) this.f4361d).G(r19, r20);     // Catch: Throwable -> L17
        C1604m r52 = (C1604m) r42.f3187c;
        int r6 = r52.i();     // Catch: Throwable -> L17
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L19;
        C1927p r8 = (C1927p) r52.j(r7);     // Catch: Throwable -> L17
        if (r8.f16751d == true) goto L16;
        if (r8.f16754h == true) goto L16;
        r7 = r7 + 1;     // Catch: Throwable -> L17
    L16:
        Object[] r62 = false;
    L20:
        int r72 = r52.i();     // Catch: Throwable -> L17
        int r82 = 0;
    L22:
        C1278f r9 = (C1278f) this.f4360c;
        if (r82 >= r72) goto L32;
        C1927p r10 = (C1927p) r52.j(r82);     // Catch: Throwable -> L17
        if (r62 == false) goto L27;
    L28:
        ((D0.F) this.f4359b).x(r10.f16750c, (C0136s) this.f4362e, AbstractC1925n.e(r10.f16755i, 1), true);     // Catch: Throwable -> L17
        if (r02.isEmpty() == true) goto L31;
        r9.h(r10.f16748a, r02, AbstractC1925n.a(r10));     // Catch: Throwable -> L17
        r02.clear();     // Catch: Throwable -> L17
    L31:
        r82 = r82 + 1;     // Catch: Throwable -> L17
        goto L22
    L27:
        if (AbstractC1925n.a(r10) == false) goto L31;
    L32:
        ((C2.f) r9.f13046b).t();     // Catch: Throwable -> L17
        boolean r03 = r9.l(r42, r21);     // Catch: Throwable -> L17
        if (r42.f3186b == true) goto L43;
        int r43 = r52.i();     // Catch: Throwable -> L17
        int r63 = 0;
    L36:
        if (r63 >= r43) goto L43;
        C1927p r73 = (C1927p) r52.j(r63);     // Catch: Throwable -> L17
        if (C1243c.b(AbstractC1925n.h(r73, true), 0) == true) goto L42;
        if (r73.b() == false) goto L42;
        int r22 = 2;
    L44:
        int r04 = (r03 ? 1 : 0) | r22;
        this.f4358a = false;
        return r04;
    L42:
        r63 = r63 + 1;
    L43:
        r22 = 0;
        goto L44
    L19:
        r62 = true;
    L17:
        th = move-exception;
        this.f4358a = false;
        throw th;
    }

    public void k() {
        if (this.f4358a == true) goto L17;
        C1604m r02 = (C1604m) ((x2.i) this.f4361d).f16851b;
        int r12 = r02.f15037d;
        Object[] r22 = r02.f15036c;
        int r32 = 0;
        int r42 = 0;
    L5:
        if (r42 >= r12) goto L7;
        r22[r42] = null;
        r42 = r42 + 1;
        goto L5
    L7:
        r02.f15037d = 0;
        r02.f15034a = false;
        C1278f r03 = (C1278f) this.f4360c;
        U.d r13 = (U.d) ((C2.f) r03.f13046b).f898b;
        int r23 = r13.f6956c;
        if (r23 <= 0) goto L12;
        Object[] r14 = r13.f6954a;
    L10:
        ((C1917f) r14[r32]).y();
        r32 = r32 + 1;
        if (r32 < r23) goto L10;
    L12:
        ((U.d) ((C2.f) r03.f13046b).f898b).h();
        return;
    }

    @Override // e5.InterfaceC1024a0
    public void flush() {
    }

    @Override // e5.InterfaceC1024a0
    public InterfaceC1024a0 a(InterfaceC0821i r12) {
        return this;
    }

    @Override // e5.InterfaceC1024a0
    public void b(int r12) {
    }
}
