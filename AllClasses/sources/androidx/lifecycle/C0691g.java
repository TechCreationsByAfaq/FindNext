package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0691g implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9397a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f9398b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9399c;

    public C0691g(InterfaceC0689e r22, r r32) {
        this.f9397a = 0;
        kotlin.jvm.internal.l.g(r22, "defaultLifecycleObserver");
        this.f9398b = r22;
        this.f9399c = r32;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r42, EnumC0698n r52) {
        switch(this.f9397a) {
            case 0: goto L10;
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        HashMap r02 = ((C0686b) this.f9399c).f9384a;
        List r12 = (List) r02.get(r52);
        InterfaceC0702s r22 = (InterfaceC0702s) this.f9398b;
        C0686b.a(r12, r42, r52, r22);
        C0686b.a((List) r02.get(EnumC0698n.ON_ANY), r42, r52, r22);
        return;
    L10:
        int r03 = AbstractC0690f.f9396a[r52.ordinal()];
        InterfaceC0689e r13 = (InterfaceC0689e) this.f9398b;
        switch(r03) {
            case 1: goto L20;
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            default: goto L21;
        };
    L15:
        r13.c(r42);
        goto L21
    L16:
        r13.k(r42);
        goto L21
    L17:
        r13.f(r42);
        goto L21
    L18:
        r13.b(r42);
        goto L21
    L19:
        r13.h(r42);
        goto L21
    L20:
        r13.d(r42);
    L21:
        r r04 = (r) this.f9399c;
        if (r04 == null) goto L26;
        r04.e(r42, r52);
        return;
    L26:
        return;
    L14:
        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
    L7:
        if (r52 != EnumC0698n.ON_START) goto L25;
        ((C0705v) this.f9398b).f(this);
        ((V1.d) this.f9399c).g();
        return;
    }

    public C0691g(InterfaceC0702s r32) {
        this.f9397a = 2;
        this.f9398b = r32;
        C0688d r02 = C0688d.f9393c;
        Class<?> r33 = r32.getClass();
        C0686b r12 = (C0686b) r02.f9394a.get(r33);
        if (r12 != null) goto L6;
        r12 = r02.a(r33, null);
    L6:
        this.f9399c = r12;
    }

    public C0691g(V1.d r22, C0705v r32) {
        this.f9397a = 1;
        this.f9398b = r32;
        this.f9399c = r22;
    }
}
