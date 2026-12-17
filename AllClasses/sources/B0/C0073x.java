package B0;

import B.C0045n;
import java.util.Map;
import java.util.Set;
import p5.AbstractC1551q;

/* renamed from: B0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0073x implements G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f495b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B f496c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ G f498e;

    public /* synthetic */ C0073x(G r12, B r22, int r32, G r42, int r52) {
        this.f494a = r52;
        this.f496c = r22;
        this.f497d = r32;
        this.f498e = r42;
        this.f495b = r12;
    }

    @Override // B0.G
    public final int g() {
        switch(this.f494a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f495b.g();
    L7:
        return this.f495b.g();
    }

    @Override // B0.G
    public final int o() {
        switch(this.f494a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f495b.o();
    L7:
        return this.f495b.o();
    }

    @Override // B0.G
    public final Map p() {
        switch(this.f494a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f495b.p();
    L7:
        return this.f495b.p();
    }

    @Override // B0.G
    public final void q() {
        switch(this.f494a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        B r02 = this.f496c;
        r02.f399d = this.f497d;
        this.f498e.q();
        r02.a(r02.f399d);
        return;
    L6:
        B r03 = this.f496c;
        r03.f400e = this.f497d;
        this.f498e.q();
        Set r12 = r03.f407q.entrySet();
        C0045n r22 = new C0045n(r03, 2);
        kotlin.jvm.internal.l.g(r12, "<this>");
        AbstractC1551q.m0(r12, r22);
    }

    @Override // B0.G
    public final B5.c r() {
        switch(this.f494a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return this.f495b.r();
    L7:
        return this.f495b.r();
    }
}
