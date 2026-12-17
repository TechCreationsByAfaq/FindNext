package e5;

import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.EnumC0823k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* renamed from: e5.o1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1067o1 extends c5.M {

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0816d f11748f;
    public AbstractC0834w g;

    /* renamed from: h, reason: collision with root package name */
    public EnumC0823k f11749h;

    public C1067o1(AbstractC0816d r22) {
        this.f11749h = EnumC0823k.f10001d;
        this.f11748f = r22;
    }

    @Override // c5.M
    public final c5.j0 a(c5.J r52) {
        List r02 = r52.f9893a;
        if (r02.isEmpty() == false) goto L6;
        c5.j0 r53 = c5.j0.f9992n.g("NameResolver returned no usable address. addrs=" + r02 + ", attrs=" + r52.f9894b);
        c(r53);
        return r53;
    L6:
        Object r54 = r52.f9895c;
        if ((r54 instanceof C1061m1) == false) goto L13;
        Boolean r55 = ((C1061m1) r54).f11735a;
        if (r55 == null) goto L13;
        if (r55.booleanValue() == false) goto L13;
        ArrayList r56 = new ArrayList(r02);
        Collections.shuffle(r56, new Random());
        r02 = r56;
    L13:
        AbstractC0834w r57 = this.g;
        if (r57 != null) goto L16;
        c5.H r58 = c5.H.d();
        r58.e(r02);
        c5.H r59 = r58.b();
        AbstractC0816d r03 = this.f11748f;
        AbstractC0834w r510 = r03.h(r59);
        r510.o(new C1058l1(this, r510));
        this.g = r510;
        EnumC0823k r12 = EnumC0823k.f9998a;
        C1064n1 r22 = new C1064n1(c5.I.b(r510, null));
        this.f11749h = r12;
        r03.t(r12, r22);
        r510.m();
    L18:
        return c5.j0.f9985e;
    L16:
        r57.p(r02);
        goto L18
    }

    @Override // c5.M
    public final void c(c5.j0 r32) {
        AbstractC0834w r02 = this.g;
        if (r02 == null) goto L5;
        r02.n();
        this.g = null;
    L5:
        EnumC0823k r03 = EnumC0823k.f10000c;
        C1064n1 r12 = new C1064n1(c5.I.a(r32));
        this.f11749h = r03;
        this.f11748f.t(r03, r12);
    }

    @Override // c5.M
    public final void e() {
        AbstractC0834w r02 = this.g;
        if (r02 == null) goto L6;
        r02.m();
        return;
    }

    @Override // c5.M
    public final void f() {
        AbstractC0834w r02 = this.g;
        if (r02 == null) goto L6;
        r02.n();
        return;
    }
}
