package K0;

import B.C0045n;
import B0.W;
import D0.AbstractC0124f;
import D0.F;
import D0.InterfaceC0131m;
import D0.d0;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k0.C1244d;
import p5.AbstractC1545k;
import p5.C1553s;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1005p f3374a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3375b;

    /* renamed from: c, reason: collision with root package name */
    public final F f3376c;

    /* renamed from: d, reason: collision with root package name */
    public final j f3377d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3378e;

    /* renamed from: f, reason: collision with root package name */
    public o f3379f;
    public final int g;

    public o(AbstractC1005p r12, boolean r22, F r32, j r42) {
        this.f3374a = r12;
        this.f3375b = r22;
        this.f3376c = r32;
        this.f3377d = r42;
        this.g = r32.f1063b;
    }

    public static /* synthetic */ List h(o r32, int r42) {
        boolean r12 = false;
        if ((r42 & 1) == 0) goto L5;
        boolean r02 = !r32.f3375b;
    L7:
        if ((r42 & 2) != 0) goto L11;
        r12 = true;
    L11:
        return r32.g(r02, r12);
    L5:
        r02 = false;
        goto L7
    }

    public final o a(g r6, B5.c r7) {
        j r02 = new j();
        r02.f3367b = false;
        r02.f3368c = false;
        r7.invoke(r02);
        m r32 = new m(r7);
        int r42 = this.g;
        if (r6 == null) goto L6;
        int r62 = 1000000000;
    L7:
        o r22 = new o(r32, false, new F(r42 + r62, true), r02);
        r22.f3378e = true;
        r22.f3379f = this;
        return r22;
    L6:
        r62 = 2000000000;
        goto L7
    }

    public final void b(F r6, ArrayList r7) {
        U.d r62 = r6.v();
        int r02 = r62.f6956c;
        if (r02 <= 0) goto L15;
        Object[] r63 = r62.f6954a;
        int r12 = 0;
    L5:
        F r22 = (F) r63[r12];
        if (r22.E() == true) goto L8;
    L13:
        r12 = r12 + 1;
        if (r12 < r02) goto L5;
        return;
    L8:
        if (r22.L == true) goto L13;
        if (r22.f1052B.f(8) == false) goto L12;
        r7.add(AbstractC0552a.o(r22, this.f3375b));
        goto L13
    L12:
        b(r22, r7);
        goto L13
    }

    public final d0 c() {
        if (this.f3378e == false) goto L9;
        o r02 = j();
        if (r02 != null) goto L15;
        return null;
    L15:
        return r02.c();
    L9:
        InterfaceC0131m r03 = AbstractC0552a.L(this.f3376c);
        if (r03 != null) goto L14;
        r03 = this.f3374a;
    L14:
        return AbstractC0124f.t(r03, 8);
    }

    public final void d(ArrayList r6) {
        int r02 = 0;
        List r12 = o(false);
        int r22 = r12.size();
    L3:
        if (r02 >= r22) goto L11;
        o r32 = (o) r12.get(r02);
        if (r32.l() == false) goto L8;
        r6.add(r32);
    L10:
        r02 = r02 + 1;
        goto L3
    L8:
        if (r32.f3377d.f3368c == true) goto L10;
        r32.d(r6);
        goto L10
    }

    public final C1244d e() {
        d0 r02 = c();
        if (r02 == null) goto L11;
        if (r02.D0().f11180r == true) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L11;
        return W.g(r02).m(r02, true);
    L11:
        return C1244d.f12874e;
    }

    public final C1244d f() {
        d0 r02 = c();
        if (r02 == null) goto L11;
        if (r02.D0().f11180r == true) goto L8;
        r02 = null;
    L8:
        if (r02 == null) goto L11;
        return W.e(r02);
    L11:
        return C1244d.f12874e;
    }

    public final List g(boolean r12, boolean r22) {
        if (r12 == true) goto L8;
        if (this.f3377d.f3368c == false) goto L8;
        return C1553s.f14914a;
    L8:
        if (l() == false) goto L12;
        ArrayList r13 = new ArrayList();
        d(r13);
        return r13;
    L12:
        return o(r22);
    }

    public final j i() {
        boolean r02 = l();
        j r12 = this.f3377d;
        if (r02 == false) goto L6;
        j r03 = new j();
        r03.f3367b = r12.f3367b;
        r03.f3368c = r12.f3368c;
        r03.f3366a.putAll(r12.f3366a);
        n(r03);
        return r03;
    L6:
        return r12;
    }

    public final o j() {
        o r02 = this.f3379f;
        if (r02 == null) goto L5;
        return r02;
    L5:
        F r12 = this.f3376c;
        boolean r22 = this.f3375b;
        if (r22 == false) goto L13;
        n r32 = n.f3373a;
        F r42 = r12.s();
    L8:
        if (r42 == null) goto L13;
        if (((Boolean) r32.invoke(r42)).booleanValue() == true) goto L14;
        r42 = r42.s();
    L14:
        if (r42 != null) goto L22;
        F r13 = r12.s();
    L16:
        if (r13 == null) goto L21;
        if (r13.f1052B.f(8) == true) goto L19;
        r13 = r13.s();
        goto L16
    L19:
        r42 = r13;
        goto L22
    L21:
        r42 = null;
    L22:
        if (r42 != null) goto L25;
        return null;
    L25:
        return AbstractC0552a.o(r42, r22);
    L13:
        r42 = null;
        goto L14
    }

    public final j k() {
        return this.f3377d;
    }

    public final boolean l() {
        if (this.f3375b == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f3377d.f3367b == false) goto L7;
        return true;
    }

    public final boolean m() {
        if (this.f3378e == false) goto L5;
    L18:
        return false;
    L5:
        if (h(this, 4).isEmpty() == false) goto L18;
        F r02 = this.f3376c.s();
    L8:
        if (r02 == null) goto L15;
        j r22 = r02.o();
        if (r22 == null) goto L14;
        if (r22.f3367b != true) goto L14;
    L16:
        if (r02 != null) goto L18;
        return true;
    L14:
        r02 = r02.s();
        goto L8
    L15:
        r02 = null;
        goto L16
    }

    public final void n(j r11) {
        if (this.f3377d.f3368c == true) goto L16;
        int r02 = 0;
        List r12 = o(false);
        int r22 = r12.size();
    L5:
        if (r02 >= r22) goto L25;
        o r32 = (o) r12.get(r02);
        if (r32.l() == true) goto L15;
        Iterator r42 = r32.f3377d.f3366a.entrySet().iterator();
    L10:
        if (r42.hasNext() == false) goto L14;
        Map.Entry r52 = (Map.Entry) r42.next();
        u r6 = (u) r52.getKey();
        Object r53 = r52.getValue();
        LinkedHashMap r7 = r11.f3366a;
        Object r8 = r7.get(r6);
        kotlin.jvm.internal.l.e(r6, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
        Object r54 = r6.f3429b.invoke(r8, r53);
        if (r54 == null) goto L10;
        r7.put(r6, r54);
        goto L10
    L14:
        r32.n(r11);
    L15:
        r02 = r02 + 1;
        goto L5
    L25:
        return;
    }

    public final List o(boolean r7) {
        if (this.f3378e == true) goto L5;
        ArrayList r02 = new ArrayList();
        b(this.f3376c, r02);
        if (r7 == false) goto L33;
        u r72 = r.f3418s;
        j r12 = this.f3377d;
        LinkedHashMap r22 = r12.f3366a;
        Object r73 = r22.get(r72);
        if (r73 != null) goto L11;
        r73 = null;
    L11:
        g r74 = (g) r73;
        if (r74 != null) goto L14;
    L18:
        u r75 = r.f3402a;
        if (r22.containsKey(r75) == false) goto L33;
        if (r02.isEmpty() == true) goto L33;
        if (r12.f3367b == false) goto L33;
        Object r76 = r22.get(r75);
        if (r76 != null) goto L27;
        r76 = null;
    L27:
        List r77 = (List) r76;
        if (r77 == null) goto L30;
        String r78 = (String) AbstractC1545k.v0(r77);
    L31:
        if (r78 == null) goto L33;
        r02.add(0, a(null, new l(r78, 0)));
        goto L33
    L30:
        r78 = null;
        goto L31
    L14:
        if (r12.f3367b == false) goto L18;
        if (r02.isEmpty() == true) goto L18;
        r02.add(a(r74, new C0045n(r74, 18)));
    L33:
        return r02;
    L5:
        return C1553s.f14914a;
    }
}
