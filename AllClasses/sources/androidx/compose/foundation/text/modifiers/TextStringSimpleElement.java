package androidx.compose.foundation.text.modifiers;

import D0.AbstractC0124f;
import D0.V;
import I2.b;
import J.g;
import M0.J;
import R0.d;
import T3.A;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class TextStringSimpleElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final String f9030a;

    /* renamed from: b, reason: collision with root package name */
    public final J f9031b;

    /* renamed from: c, reason: collision with root package name */
    public final d f9032c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9033d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9034e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9035f;
    public final int g;

    public TextStringSimpleElement(String r12, J r22, d r32, int r42, boolean r52, int r6, int r7) {
        this.f9030a = r12;
        this.f9031b = r22;
        this.f9032c = r32;
        this.f9033d = r42;
        this.f9034e = r52;
        this.f9035f = r6;
        this.g = r7;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof TextStringSimpleElement) == true) goto L8;
        return false;
    L8:
        TextStringSimpleElement r53 = (TextStringSimpleElement) r52;
        r53.getClass();
        if (l.c(null, null) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f9030a, r53.f9030a) == true) goto L15;
        return false;
    L15:
        if (l.c(this.f9031b, r53.f9031b) == true) goto L18;
        return false;
    L18:
        if (l.c(this.f9032c, r53.f9032c) == true) goto L21;
        return false;
    L21:
        if (A.u(this.f9033d, r53.f9033d) == true) goto L24;
        return false;
    L24:
        if (this.f9034e == r53.f9034e) goto L27;
        return false;
    L27:
        if (this.f9035f == r53.f9035f) goto L30;
        return false;
    L30:
        if (this.g == r53.g) goto L32;
        return false;
    L32:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f9030a.hashCode() * 31;
        int r12 = (this.f9031b.hashCode() + r02) * 31;
        int r03 = (((this.f9032c.hashCode() + r12) * 31) + this.f9033d) * 31;
        if (this.f9034e == false) goto L5;
        int r13 = 1231;
    L7:
        return (((((r03 + r13) * 31) + this.f9035f) * 31) + this.g) * 31;
    L5:
        r13 = 1237;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        g r02 = new g();
        r02.f3058s = this.f9030a;
        r02.f3059t = this.f9031b;
        r02.f3060u = this.f9032c;
        r02.f3061v = this.f9033d;
        r02.f3062w = this.f9034e;
        r02.f3063x = this.f9035f;
        r02.f3064y = this.g;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r14) {
        g r142 = (g) r14;
        r142.getClass();
        boolean r12 = l.c(null, null);
        boolean r32 = true;
        J r42 = this.f9031b;
        if (r12 == false) goto L11;
        J r13 = r142.f3059t;
        if (r42 != r13) goto L7;
        r42.getClass();
    L10:
        boolean r15 = false;
    L12:
        String r52 = r142.f3058s;
        String r6 = this.f9030a;
        if (l.c(r52, r6) == false) goto L15;
        boolean r53 = false;
    L16:
        boolean r62 = !r142.f3059t.c(r42);
        r142.f3059t = r42;
        int r43 = r142.f3064y;
        int r7 = this.g;
        if (r43 == r7) goto L19;
        r142.f3064y = r7;
        r62 = true;
    L19:
        int r44 = r142.f3063x;
        int r72 = this.f9035f;
        if (r44 == r72) goto L22;
        r142.f3063x = r72;
        r62 = true;
    L22:
        boolean r45 = r142.f3062w;
        boolean r73 = this.f9034e;
        if (r45 == r73) goto L25;
        r142.f3062w = r73;
        r62 = true;
    L25:
        d r46 = r142.f3060u;
        d r74 = this.f9032c;
        if (l.c(r46, r74) == true) goto L28;
        r142.f3060u = r74;
        r62 = true;
    L28:
        int r47 = r142.f3061v;
        int r75 = this.f9033d;
        if (A.u(r47, r75) == true) goto L31;
        r142.f3061v = r75;
    L32:
        if (r53 == true) goto L34;
        if (r32 == true) goto L34;
    L36:
        if (r142.f11180r == false) goto L50;
        if (r53 == true) goto L42;
        if (r15 == true) goto L41;
    L43:
        if (r53 == true) goto L45;
        if (r32 == true) goto L45;
    L46:
        if (r15 == false) goto L49;
        AbstractC0124f.n(r142);
        return;
    L49:
        return;
    L45:
        AbstractC0124f.o(r142);
        AbstractC0124f.n(r142);
        goto L46
    L41:
        if (r142.f3056B == null) goto L43;
    L42:
        AbstractC0124f.p(r142);
        goto L43
    L50:
        return;
    L34:
        J.d r48 = r142.u0();
        String r63 = r142.f3058s;
        J r76 = r142.f3059t;
        d r8 = r142.f3060u;
        int r9 = r142.f3061v;
        boolean r10 = r142.f3062w;
        int r11 = r142.f3063x;
        int r122 = r142.f3064y;
        r48.f3033a = r63;
        r48.f3034b = r76;
        r48.f3035c = r8;
        r48.f3036d = r9;
        r48.f3037e = r10;
        r48.f3038f = r11;
        r48.g = r122;
        r48.j = null;
        r48.f3044n = null;
        r48.f3045o = null;
        r48.f3047q = -1;
        r48.f3048r = -1;
        r48.f3046p = AbstractC0552a.E(0, 0, 0, 0);
        r48.f3042l = b.g(0, 0);
        r48.f3041k = false;
        goto L36
    L31:
        r32 = r62;
        goto L32
    L15:
        r142.f3058s = r6;
        r142.f3057C = null;
        r53 = true;
        goto L16
    L7:
        if (r42.f3716a.b(r13.f3716a) == true) goto L10;
    L11:
        r15 = true;
        goto L12
    }
}
