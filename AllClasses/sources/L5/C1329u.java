package l5;

import c5.AbstractC0816d;
import c5.M;
import c5.N;
import c5.O;
import c5.c0;
import c5.j0;
import e5.AbstractC1089w0;
import e5.X1;
import e5.Y1;
import java.util.List;
import java.util.Map;

/* renamed from: l5.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1329u extends N {
    public C1329u() {
    }

    public static c0 d(Map r20) {
        Long r12 = AbstractC1089w0.i(r20, "interval");
        Long r22 = AbstractC1089w0.i(r20, "baseEjectionTime");
        Long r32 = AbstractC1089w0.i(r20, "maxEjectionTime");
        Integer r42 = AbstractC1089w0.f(r20, "maxEjectionPercentage");
        if (r12 == null) goto L5;
        Long r10 = r12;
    L6:
        if (r22 == null) goto L8;
        Long r11 = r22;
    L9:
        if (r32 == null) goto L11;
        Long r122 = r32;
    L12:
        if (r42 == null) goto L14;
        Integer r13 = r42;
    L15:
        Map r14 = AbstractC1089w0.g(r20, "successRateEjection");
        if (r14 == null) goto L43;
        Integer r142 = 1900;
        Integer r15 = 100;
        Integer r7 = AbstractC1089w0.f(r14, "stdevFactor");
        Integer r18 = AbstractC1089w0.f(r14, "enforcementPercentage");
        Integer r19 = AbstractC1089w0.f(r14, "minimumHosts");
        Integer r16 = AbstractC1089w0.f(r14, "requestVolume");
        if (r7 == null) goto L20;
        r142 = r7;
    L20:
        if (r18 != null) goto L22;
        Integer r72 = r15;
    L29:
        if (r19 != null) goto L31;
        Integer r8 = 5;
    L36:
        if (r16 != null) goto L38;
    L42:
        C1322n r143 = new C1322n(r142, r72, r8, r15);
    L44:
        Map r17 = AbstractC1089w0.g(r20, "failurePercentageEjection");
        if (r17 == null) goto L76;
        Integer r73 = 85;
        Integer r82 = 100;
        Integer r52 = 5;
        Integer r152 = 50;
        Integer r9 = AbstractC1089w0.f(r17, "threshold");
        Integer r43 = AbstractC1089w0.f(r17, "enforcementPercentage");
        Integer r33 = AbstractC1089w0.f(r17, "minimumHosts");
        Integer r110 = AbstractC1089w0.f(r17, "requestVolume");
        if (r9 != null) goto L49;
    L55:
        if (r43 != null) goto L57;
    L63:
        if (r33 != null) goto L65;
    L69:
        if (r110 != null) goto L71;
    L75:
        C1322n r153 = new C1322n(r73, r82, r52, r152);
    L77:
        List r111 = AbstractC1089w0.c(r20, "childPolicy");
        if (r111 != null) goto L80;
        List r92 = null;
    L81:
        List r112 = Y1.u(r92);
        if (r112 == null) goto L99;
        if (r112.isEmpty() == true) goto L99;
        c0 r02 = Y1.t(r112, O.b());
        if (r02.f9942a == null) goto L89;
        return r02;
    L89:
        X1 r162 = (X1) r02.f9943b;
        if (r162 == null) goto L97;
        if (r162 == null) goto L95;
        return new c0(new C1323o(r10, r11, r122, r13, r143, r153, r162));
    L95:
        throw new IllegalStateException();
    L97:
        throw new IllegalStateException();
    L99:
        return new c0(j0.f9991m.g("No child policy in outlier_detection_experimental LB policy: " + r20));
    L80:
        AbstractC1089w0.a(r111);
        r92 = r111;
        goto L81
    L71:
        if (r110.intValue() < 0) goto L73;
        boolean r172 = true;
    L74:
        v0.c.q(r172);
        r152 = r110;
        goto L75
    L73:
        r172 = false;
        goto L74
    L65:
        if (r33.intValue() < 0) goto L67;
        boolean r23 = true;
    L68:
        v0.c.q(r23);
        r52 = r33;
        goto L69
    L67:
        r23 = false;
        goto L68
    L57:
        if (r43.intValue() >= 0) goto L59;
    L61:
        boolean r24 = false;
    L62:
        v0.c.q(r24);
        r82 = r43;
        goto L63
    L59:
        if (r43.intValue() > 100) goto L61;
        r24 = true;
        goto L62
    L49:
        if (r9.intValue() >= 0) goto L51;
    L53:
        boolean r25 = false;
    L54:
        v0.c.q(r25);
        r73 = r9;
        goto L55
    L51:
        if (r9.intValue() > 100) goto L53;
        r25 = true;
        goto L54
    L76:
        r153 = null;
        goto L77
    L38:
        if (r16.intValue() < 0) goto L40;
        boolean r154 = true;
    L41:
        v0.c.q(r154);
        r15 = r16;
        goto L42
    L40:
        r154 = false;
        goto L41
    L31:
        if (r19.intValue() < 0) goto L33;
        boolean r163 = true;
    L34:
        v0.c.q(r163);
        r8 = r19;
        goto L36
    L33:
        r163 = false;
        goto L34
    L22:
        if (r18.intValue() >= 0) goto L24;
    L26:
        boolean r74 = false;
    L27:
        v0.c.q(r74);
        r72 = r18;
        goto L29
    L24:
        if (r18.intValue() > 100) goto L26;
        r74 = true;
        goto L27
    L43:
        r143 = null;
        goto L44
    L14:
        r13 = 10;
        goto L15
    L11:
        r122 = 300000000000L;
        goto L12
    L8:
        r11 = 30000000000L;
        goto L9
    L5:
        r10 = 10000000000L;
        goto L6
    }

    @Override // c5.N
    public final String a() {
        return "outlier_detection_experimental";
    }

    @Override // c5.N
    public final M b(AbstractC0816d r22) {
        return new C1328t(r22);
    }

    @Override // c5.N
    public final c0 c(Map r22) {
        return d(r22);
    L4:
        e = move-exception;
        return new c0(j0.f9992n.f(e).g("Failed parsing configuration for outlier_detection_experimental"));
    }
}
