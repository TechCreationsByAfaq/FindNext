package e5;

import d4.AbstractC0984a;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class X0 {

    /* renamed from: a, reason: collision with root package name */
    public final V0 f11551a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f11552b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f11553c;

    /* renamed from: d, reason: collision with root package name */
    public final M1 f11554d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f11555e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f11556f;

    public X0(V0 r12, HashMap r22, HashMap r32, M1 r42, Object r52, Map r6) {
        this.f11551a = r12;
        this.f11552b = S0.r.w(r22);
        this.f11553c = S0.r.w(r32);
        this.f11554d = r42;
        this.f11555e = r52;
        if (r6 == null) goto L5;
        Map r13 = Collections.unmodifiableMap(new HashMap(r6));
    L6:
        this.f11556f = r13;
        return;
    L5:
        r13 = null;
        goto L6
    }

    public static X0 a(Map r16, boolean r17, int r18, int r19, Object r20) {
        if (r17 == false) goto L19;
        if (r16 != null) goto L6;
    L5:
        M1 r7 = null;
    L18:
        M1 r12 = r7;
    L20:
        HashMap r10 = new HashMap();
        HashMap r11 = new HashMap();
        if (r16 != null) goto L23;
        Map r14 = null;
    L24:
        List r52 = AbstractC1089w0.c(r16, "methodConfig");
        if (r52 != null) goto L27;
        r52 = null;
    L28:
        if (r52 == null) goto L30;
        Iterator r53 = r52.iterator();
        V0 r9 = null;
    L33:
        if (r53.hasNext() == false) goto L57;
        Map r6 = (Map) r53.next();
        V0 r72 = new V0(r6, r17, r18, r19);
        List r62 = AbstractC1089w0.c(r6, "name");
        if (r62 != null) goto L37;
        r62 = null;
    L38:
        if (r62 == null) goto L33;
        if (r62.isEmpty() == true) goto L33;
        Iterator r63 = r62.iterator();
    L44:
        if (r63.hasNext() == false) goto L33;
        Map r15 = (Map) r63.next();
        String r22 = AbstractC1089w0.h(r15, "service");
        String r42 = AbstractC1089w0.h(r15, "method");
        if (D5.b.E(r22) == true) goto L47;
        if (D5.b.E(r42) == true) goto L54;
        String r23 = C.G.b(r22, r42);
        v0.c.n(r23, "Duplicate method name %s", !r10.containsKey(r23));
        r10.put(r23, r72);
        goto L44
    L54:
        v0.c.n(r22, "Duplicate service %s", !r11.containsKey(r22));
        r11.put(r22, r72);
        goto L44
    L47:
        v0.c.n(r42, "missing service name for method %s", D5.b.E(r42));
        if (r9 != null) goto L50;
        boolean r24 = true;
    L51:
        v0.c.n(r16, "Duplicate default method config in service config %s", r24);
        r9 = r72;
        goto L44
    L50:
        r24 = false;
        goto L51
    L37:
        AbstractC1089w0.a(r62);
        goto L38
    L57:
        return new X0(r9, r10, r11, r12, r20, r14);
    L30:
        return new X0(null, r10, r11, r12, r20, r14);
    L27:
        AbstractC1089w0.a(r52);
        goto L28
    L23:
        r14 = AbstractC1089w0.g(r16, "healthCheckConfig");
        goto L24
    L6:
        Map r54 = AbstractC1089w0.g(r16, "retryThrottling");
        if (r54 == null) goto L5;
        float r64 = AbstractC1089w0.e(r54, "maxTokens").floatValue();
        float r55 = AbstractC1089w0.e(r54, "tokenRatio").floatValue();
        if (r64 <= 0.0f) goto L12;
        boolean r8 = true;
    L13:
        v0.c.z("maxToken should be greater than zero", r8);
        if (r55 <= 0.0f) goto L16;
        boolean r73 = true;
    L17:
        v0.c.z("tokenRatio should be greater than zero", r73);
        r7 = new M1(r64, r55);
        goto L18
    L16:
        r73 = false;
        goto L17
    L12:
        r8 = false;
        goto L13
    L19:
        r12 = null;
        goto L20
    }

    public final W0 b() {
        if (this.f11553c.isEmpty() == false) goto L11;
        if (this.f11552b.isEmpty() == false) goto L11;
        if (this.f11551a != null) goto L11;
        return null;
    L11:
        return new W0(this);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L23:
        return false;
    L8:
        if (X0.class != r52.getClass()) goto L23;
        X0 r53 = (X0) r52;
        if (AbstractC1693g.x(this.f11551a, r53.f11551a) == false) goto L22;
        if (AbstractC1693g.x(this.f11552b, r53.f11552b) == false) goto L22;
        if (AbstractC1693g.x(this.f11553c, r53.f11553c) == false) goto L22;
        if (AbstractC1693g.x(this.f11554d, r53.f11554d) == false) goto L22;
        if (AbstractC1693g.x(this.f11555e, r53.f11555e) == false) goto L22;
        return true;
    L22:
        return false;
    }

    public final int hashCode() {
        M1 r02 = this.f11554d;
        Object r12 = this.f11555e;
        return Arrays.hashCode(new Object[]{this.f11551a, this.f11552b, this.f11553c, r02, r12});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11551a, "defaultMethodConfig");
        r02.a(this.f11552b, "serviceMethodMap");
        r02.a(this.f11553c, "serviceMap");
        r02.a(this.f11554d, "retryThrottling");
        r02.a(this.f11555e, "loadBalancingConfig");
        return r02.toString();
    }
}
