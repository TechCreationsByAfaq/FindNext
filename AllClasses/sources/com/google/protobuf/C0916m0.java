package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import u.AbstractC1756i;

/* renamed from: com.google.protobuf.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0916m0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C0916m0 f10840c = null;

    /* renamed from: a, reason: collision with root package name */
    public final X f10841a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f10842b;

    static {
        f10840c = new C0916m0();
    }

    public C0916m0() {
        this.f10842b = new ConcurrentHashMap();
        this.f10841a = new X(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.protobuf.g0] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.protobuf.g0] */
    public final InterfaceC0927s0 a(Class r10) {
        K.a(r10, "messageType");
        ConcurrentHashMap r02 = this.f10842b;
        InterfaceC0927s0 r12 = (InterfaceC0927s0) r02.get(r10);
        if (r12 != null) goto L42;
        X r13 = this.f10841a;
        r13.getClass();
        Class r22 = AbstractC0929t0.f10879a;
        if (D.class.isAssignableFrom(r10) == true) goto L13;
        Class r32 = AbstractC0929t0.f10879a;
        if (r32 == null) goto L13;
        if (r32.isAssignableFrom(r10) == true) goto L13;
        throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
    L13:
        C0920o0 r33 = ((W) r13.f10781a).a(r10);
        if ((r33.f10858d & 2) != 2) goto L25;
        boolean r14 = D.class.isAssignableFrom(r10);
        AbstractC0891a r23 = r33.f10855a;
        if (r14 == false) goto L19;
        C0902f0 r42 = new C0904g0(AbstractC0929t0.f10881c, AbstractC0933w.f10891a, r23);
    L18:
        C0902f0 r15 = r42;
    L38:
        InterfaceC0927s0 r102 = (InterfaceC0927s0) r02.putIfAbsent(r10, r15);
        if (r102 != null) goto L41;
        return r15;
    L41:
        return r102;
    L19:
        D0 r16 = AbstractC0929t0.f10880b;
        C0932v r34 = AbstractC0933w.f10892b;
        if (r34 == null) goto L23;
        r42 = new C0904g0(r16, r34, r23);
        goto L18
    L23:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    L25:
        if (D.class.isAssignableFrom(r10) == false) goto L31;
        if (AbstractC1756i.e(r33.d()) == 1) goto L29;
        r15 = C0902f0.B(r33, AbstractC0908i0.f10818b, U.f10767b, AbstractC0929t0.f10881c, AbstractC0933w.f10891a, AbstractC0896c0.f10793b);
        goto L38
    L29:
        r15 = C0902f0.B(r33, AbstractC0908i0.f10818b, U.f10767b, AbstractC0929t0.f10881c, null, AbstractC0896c0.f10793b);
        goto L38
    L31:
        if (AbstractC1756i.e(r33.d()) == 1) goto L37;
        C0906h0 r43 = AbstractC0908i0.f10817a;
        S r17 = U.f10766a;
        D0 r6 = AbstractC0929t0.f10880b;
        C0932v r7 = AbstractC0933w.f10892b;
        if (r7 == null) goto L36;
        r15 = C0902f0.B(r33, r43, r17, r6, r7, AbstractC0896c0.f10792a);
        goto L38
    L36:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    L37:
        r15 = C0902f0.B(r33, AbstractC0908i0.f10817a, U.f10766a, AbstractC0929t0.f10880b, null, AbstractC0896c0.f10792a);
        goto L38
    L42:
        return r12;
    }
}
