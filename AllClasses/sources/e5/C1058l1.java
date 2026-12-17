package e5;

import c5.AbstractC0816d;
import c5.AbstractC0834w;
import c5.C0824l;
import c5.EnumC0823k;

/* renamed from: e5.l1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1058l1 implements c5.L {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0834w f11730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1067o1 f11731b;

    public C1058l1(C1067o1 r12, AbstractC0834w r22) {
        this.f11731b = r12;
        this.f11730a = r22;
    }

    @Override // c5.L
    public final void a(C0824l r7) {
        C1067o1 r02 = this.f11731b;
        r02.getClass();
        EnumC0823k r12 = r7.f10006a;
        if (r12 == EnumC0823k.f10002e) goto L33;
        EnumC0823k r22 = EnumC0823k.f10000c;
        EnumC0823k r32 = EnumC0823k.f10001d;
        AbstractC0816d r42 = r02.f11748f;
        if (r12 == r22) goto L8;
        if (r12 == r32) goto L8;
    L10:
        if (r02.f11749h == r22) goto L12;
    L16:
        int r23 = r12.ordinal();
        if (r23 == 0) goto L29;
        AbstractC0834w r52 = this.f11730a;
        if (r23 != 1) goto L21;
        c5.K r72 = new C1064n1(c5.I.b(r52, null));
    L30:
        r02.f11749h = r12;
        r42.t(r12, r72);
        return;
    L21:
        if (r23 != 2) goto L23;
        r72 = new C1064n1(c5.I.a(r7.f10007b));
        goto L30
    L23:
        if (r23 != 3) goto L26;
        r72 = new C1049i1(r02, r52);
        goto L30
    L26:
        throw new IllegalArgumentException("Unsupported state:" + r12);
    L29:
        r72 = new C1064n1(c5.I.f9888e);
        goto L30
    L12:
        if (r12 == EnumC0823k.f9998a) goto L34;
        if (r12 != r32) goto L16;
        r02.e();
        return;
    L34:
        return;
    L8:
        r42.q();
        goto L10
    }
}
