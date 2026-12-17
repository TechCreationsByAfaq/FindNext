package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class S extends U {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f10759c = null;

    static {
        f10759c = Collections.unmodifiableList(Collections.emptyList()).getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List d(Object r32, int r42, long r52) {
        List r02 = (List) L0.f10729c.k(r52, r32);
        if (r02.isEmpty() == true) goto L5;
        Class<?> r12 = r02.getClass();
        if (f10759c.isAssignableFrom(r12) == false) goto L19;
        ArrayList r13 = new ArrayList(r02.size() + r42);
        r13.addAll(r02);
        L0.s(r32, r52, r13);
        P r14 = r13;
    L30:
        return r14;
    L19:
        if ((r02 instanceof G0) == false) goto L22;
        P r15 = new P(r02.size() + r42);
        r15.addAll((G0) r02);
        L0.s(r32, r52, r15);
        r14 = r15;
        goto L30
    L22:
        if ((r02 instanceof InterfaceC0914l0) == true) goto L24;
        return r02;
    L24:
        if ((r02 instanceof J) == false) goto L32;
        J r16 = (J) r02;
        if (((AbstractC0893b) r16).f10789a == true) goto L33;
        J r03 = r16.f(r02.size() + r42);
        L0.s(r32, r52, r03);
        return r03;
    L33:
        return r02;
    L32:
        return r02;
    L5:
        if ((r02 instanceof Q) == false) goto L8;
        List r04 = new P(r42);
    L13:
        L0.s(r32, r52, r04);
        return r04;
    L8:
        if ((r02 instanceof InterfaceC0914l0) == true) goto L10;
    L12:
        r04 = new ArrayList(r42);
        goto L13
    L10:
        if ((r02 instanceof J) == false) goto L12;
        r04 = ((J) r02).f(r42);
        goto L13
    }

    @Override // com.google.protobuf.U
    public final void a(long r42, Object r6) {
        List r02 = (List) L0.f10729c.k(r42, r6);
        if ((r02 instanceof Q) == false) goto L5;
        Object r03 = ((Q) r02).h();
    L18:
        L0.s(r6, r42, r03);
        return;
    L5:
        Class<?> r12 = r02.getClass();
        if (f10759c.isAssignableFrom(r12) == false) goto L9;
        return;
    L9:
        if ((r02 instanceof InterfaceC0914l0) == true) goto L11;
    L17:
        r03 = Collections.unmodifiableList(r02);
        goto L18
    L11:
        if ((r02 instanceof J) == false) goto L17;
        AbstractC0893b r04 = (AbstractC0893b) ((J) r02);
        boolean r43 = r04.f10789a;
        if (r43 == false) goto L20;
        if (r43 == false) goto L21;
        r04.f10789a = false;
        return;
    L21:
        return;
    }

    @Override // com.google.protobuf.U
    public final void b(Object r42, long r52, Object r7) {
        List r72 = (List) L0.f10729c.k(r52, r7);
        List r02 = d(r42, r72.size(), r52);
        int r12 = r02.size();
        int r22 = r72.size();
        if (r12 <= 0) goto L6;
        if (r22 <= 0) goto L6;
        r02.addAll(r72);
    L6:
        if (r12 <= 0) goto L8;
        r72 = r02;
    L8:
        L0.s(r42, r52, r72);
    }

    @Override // com.google.protobuf.U
    public final List c(long r22, Object r42) {
        return d(r42, 10, r22);
    }
}
