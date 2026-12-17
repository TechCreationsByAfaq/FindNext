package e5;

import d4.AbstractC0984a;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class V0 {
    public static final L3.c g = null;

    /* renamed from: a, reason: collision with root package name */
    public final Long f11530a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f11531b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f11532c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f11533d;

    /* renamed from: e, reason: collision with root package name */
    public final N1 f11534e;

    /* renamed from: f, reason: collision with root package name */
    public final C1039f0 f11535f;

    static {
        g = new L3.c("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo", 14);
    }

    public V0(Map r25, boolean r26, int r27, int r28) {
        this.f11530a = AbstractC1089w0.i(r25, "timeout");
        this.f11531b = AbstractC1089w0.b(r25, "waitForReady");
        Integer r22 = AbstractC1089w0.f(r25, "maxResponseMessageBytes");
        this.f11532c = r22;
        if (r22 != null) goto L5;
    L9:
        Integer r23 = AbstractC1089w0.f(r25, "maxRequestMessageBytes");
        this.f11533d = r23;
        if (r23 != null) goto L12;
    L16:
        if (r26 == false) goto L18;
        Map r52 = AbstractC1089w0.g(r25, "retryPolicy");
    L20:
        if (r52 != null) goto L22;
        N1 r7 = null;
    L57:
        this.f11534e = r7;
        if (r26 == false) goto L60;
        Map r12 = AbstractC1089w0.g(r25, "hedgingPolicy");
    L61:
        if (r12 != null) goto L63;
        C1039f0 r24 = null;
    L76:
        this.f11535f = r24;
        return;
    L63:
        Integer r29 = AbstractC1089w0.f(r12, "maxAttempts");
        v0.c.t(r29, "maxAttempts cannot be empty");
        int r210 = r29.intValue();
        if (r210 < 2) goto L66;
        boolean r10 = true;
    L67:
        v0.c.o("maxAttempts must be greater than 1: %s", r210, r10);
        int r211 = Math.min(r210, r28);
        Long r32 = AbstractC1089w0.i(r12, "hedgingDelay");
        v0.c.t(r32, "hedgingDelay cannot be empty");
        long r33 = r32.longValue();
        if (r33 < 0) goto L70;
        boolean r53 = true;
    L71:
        v0.c.r(r53, "hedgingDelay must not be negative: %s", r33);
        Set r13 = Y1.o(r12, "nonFatalStatusCodes");
        if (r13 != null) goto L74;
        r13 = Collections.unmodifiableSet(EnumSet.noneOf(c5.i0.class));
    L75:
        r24 = new C1039f0(r211, r33, r13);
        goto L76
    L74:
        I2.b.W("nonFatalStatusCodes", "%s must not contain OK", !r13.contains(c5.i0.f9962c));
        goto L75
    L70:
        r53 = false;
        goto L71
    L66:
        r10 = false;
        goto L67
    L60:
        r12 = null;
        goto L61
    L22:
        Integer r132 = AbstractC1089w0.f(r52, "maxAttempts");
        v0.c.t(r132, "maxAttempts cannot be empty");
        int r133 = r132.intValue();
        if (r133 < 2) goto L25;
        boolean r14 = true;
    L26:
        v0.c.o("maxAttempts must be greater than 1: %s", r133, r14);
        int r15 = Math.min(r133, r27);
        Long r134 = AbstractC1089w0.i(r52, "initialBackoff");
        v0.c.t(r134, "initialBackoff cannot be empty");
        long r135 = r134.longValue();
        if (r135 <= 0) goto L29;
        boolean r212 = true;
    L30:
        v0.c.r(r212, "initialBackoffNanos must be greater than 0: %s", r135);
        Long r213 = AbstractC1089w0.i(r52, "maxBackoff");
        v0.c.t(r213, "maxBackoff cannot be empty");
        long r214 = r213.longValue();
        if (r214 <= 0) goto L33;
        boolean r102 = true;
    L34:
        v0.c.r(r102, "maxBackoff must be greater than 0: %s", r214);
        Double r42 = AbstractC1089w0.e(r52, "backoffMultiplier");
        v0.c.t(r42, "backoffMultiplier cannot be empty");
        double r20 = r42.doubleValue();
        if (r20 <= 0.0d) goto L37;
        boolean r103 = true;
    L38:
        v0.c.n(r42, "backoffMultiplier must be greater than 0: %s", r103);
        Long r43 = AbstractC1089w0.i(r52, "perAttemptRecvTimeout");
        if (r43 != null) goto L41;
    L44:
        boolean r72 = true;
    L45:
        v0.c.n(r43, "perAttemptRecvTimeout cannot be negative: %s", r72);
        Set r54 = Y1.o(r52, "retryableStatusCodes");
        if (r54 == null) goto L48;
        boolean r8 = true;
    L49:
        I2.b.W("retryableStatusCodes", "%s is required in retry policy", r8);
        I2.b.W("retryableStatusCodes", "%s must not contain OK", !r54.contains(c5.i0.f9962c));
        if (r43 == null) goto L52;
    L55:
        boolean r104 = true;
    L56:
        v0.c.p("retryableStatusCodes cannot be empty without perAttemptRecvTimeout", r104);
        r7 = new N1(r15, r135, r214, r20, r43, r54);
        goto L57
    L52:
        if (r54.isEmpty() == false) goto L55;
        r104 = false;
        goto L56
    L48:
        r8 = false;
        goto L49
    L41:
        if (r43.longValue() >= 0) goto L44;
        r72 = false;
        goto L45
    L37:
        r103 = false;
        goto L38
    L33:
        r102 = false;
        goto L34
    L29:
        r212 = false;
        goto L30
    L25:
        r14 = false;
        goto L26
    L18:
        r52 = null;
        goto L20
    L12:
        if (r23.intValue() < 0) goto L14;
        boolean r55 = true;
    L15:
        v0.c.n(r23, "maxOutboundMessageSize %s exceeds bounds", r55);
        goto L16
    L14:
        r55 = false;
        goto L15
    L5:
        if (r22.intValue() < 0) goto L7;
        boolean r56 = true;
    L8:
        v0.c.n(r22, "maxInboundMessageSize %s exceeds bounds", r56);
        goto L9
    L7:
        r56 = false;
        goto L8
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof V0) == true) goto L5;
        return false;
    L5:
        V0 r43 = (V0) r42;
        Long r02 = r43.f11530a;
        if (AbstractC1693g.x(this.f11530a, r02) == true) goto L8;
        return false;
    L8:
        if (AbstractC1693g.x(this.f11531b, r43.f11531b) == true) goto L10;
        return false;
    L10:
        if (AbstractC1693g.x(this.f11532c, r43.f11532c) == true) goto L12;
        return false;
    L12:
        if (AbstractC1693g.x(this.f11533d, r43.f11533d) == true) goto L14;
        return false;
    L14:
        if (AbstractC1693g.x(this.f11534e, r43.f11534e) == true) goto L16;
        return false;
    L16:
        if (AbstractC1693g.x(this.f11535f, r43.f11535f) == false) goto L24;
        return true;
    L24:
        return false;
    }

    public final int hashCode() {
        N1 r02 = this.f11534e;
        C1039f0 r12 = this.f11535f;
        return Arrays.hashCode(new Object[]{this.f11530a, this.f11531b, this.f11532c, this.f11533d, r02, r12});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11530a, "timeoutNanos");
        r02.a(this.f11531b, "waitForReady");
        r02.a(this.f11532c, "maxInboundMessageSize");
        r02.a(this.f11533d, "maxOutboundMessageSize");
        r02.a(this.f11534e, "retryPolicy");
        r02.a(this.f11535f, "hedgingPolicy");
        return r02.toString();
    }
}
