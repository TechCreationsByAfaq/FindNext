package e;

import B3.C;
import B3.RunnableC0078c;
import c5.C0815c;
import c5.EnumC0823k;
import c5.I;
import c5.K;
import e5.AbstractC1033d0;
import e5.C1021B;
import e5.C1073q1;
import e5.InterfaceC1088w;
import e5.R0;
import java.util.ArrayList;
import java.util.Iterator;
import v0.c;

/* renamed from: e.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0988a {

    /* renamed from: a, reason: collision with root package name */
    public Object f11133a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f11134b;

    public InterfaceC1088w a(C1073q1 r32) {
        K r02 = ((R0) this.f11133a).f11407B;
        if (((R0) this.f11133a).f11415J.get() == true) goto L5;
        if (r02 != null) goto L9;
        ((R0) this.f11133a).f11445p.execute(new RunnableC0078c(this, 12));
        return ((R0) this.f11133a).f11413H;
    L9:
        I r03 = r02.a(r32);
        C0815c r33 = r32.f11761a;
        InterfaceC1088w r34 = AbstractC1033d0.f(r03, Boolean.TRUE.equals(r33.f9940f));
        if (r34 == null) goto L13;
        return r34;
    L13:
        return ((R0) this.f11133a).f11413H;
    L5:
        return ((R0) this.f11133a).f11413H;
    }

    public void b(EnumC0823k r32) {
        c.t(r32, "newState");
        if (((EnumC0823k) this.f11134b) != r32) goto L5;
        return;
    L5:
        if (((EnumC0823k) this.f11134b) == EnumC0823k.f10002e) goto L15;
        this.f11134b = r32;
        if (((ArrayList) this.f11133a).isEmpty() == false) goto L9;
        return;
    L9:
        ArrayList r33 = (ArrayList) this.f11133a;
        this.f11133a = new ArrayList();
        Iterator r34 = r33.iterator();
    L11:
        if (r34.hasNext() == false) goto L16;
        C1021B r02 = (C1021B) r34.next();
        C r12 = r02.f11227a;
        r02.f11228b.execute(r12);
        goto L11
    L16:
        return;
    }
}
