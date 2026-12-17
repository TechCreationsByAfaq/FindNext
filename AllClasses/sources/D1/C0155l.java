package D1;

import t5.EnumC1740a;
import u5.AbstractC1783c;

/* renamed from: D1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0155l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U5.a f1499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.t f1500b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f1501c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f1502d;

    public C0155l(U5.a r12, kotlin.jvm.internal.t r22, kotlin.jvm.internal.x r32, Q r42) {
        this.f1499a = r12;
        this.f1500b = r22;
        this.f1501c = r32;
        this.f1502d = r42;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [U5.a] */
    public final Object a(C0151h r11, AbstractC1783c r12) {
        if ((r12 instanceof C0154k) == false) goto L7;
        C0154k r02 = (C0154k) r12;
        int r13 = r02.f1497m;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1497m = r13 - Integer.MIN_VALUE;
    L8:
        Object r122 = r02.f1495f;
        EnumC1740a r14 = EnumC1740a.f15587a;
        int r22 = r02.f1497m;
        if (r22 == 0) goto L26;
        if (r22 == 1) goto L25;
        if (r22 == 2) goto L20;
        if (r22 != 3) goto L19;
        Object r112 = r02.f1492c;
        kotlin.jvm.internal.x r15 = (kotlin.jvm.internal.x) r02.f1491b;
        U5.a r03 = (U5.a) r02.f1490a;
        K2.h.R(r122);     // Catch: Throwable -> L16
    L42:
        r15.f12981a = r112;     // Catch: Throwable -> L16
        kotlin.jvm.internal.x r23 = r15;
    L44:
        Object r113 = r23.f12981a;     // Catch: Throwable -> L16
        ((U5.d) r03).e(null);
        return r113;
    L16:
        th = th;
    L51:
        ((U5.d) r03).e(null);
        throw th;
    L19:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L20:
        Q r114 = (Q) r02.f1492c;
        r23 = (kotlin.jvm.internal.x) r02.f1491b;
        U5.a r42 = (U5.a) r02.f1490a;
        K2.h.R(r122);     // Catch: Throwable -> L23
    L37:
        if (kotlin.jvm.internal.l.c(r122, r23.f12981a) == true) goto L43;
        r02.f1490a = r42;     // Catch: Throwable -> L23
        r02.f1491b = r23;     // Catch: Throwable -> L23
        r02.f1492c = r122;     // Catch: Throwable -> L23
        r02.f1497m = 3;     // Catch: Throwable -> L23
        if (r114.k(r122, false, r02) != r14) goto L41;
        return r14;
    L41:
        r112 = r122;
        r15 = r23;
        r03 = r42;
        goto L42
    L43:
        r03 = r42;
    L23:
        th = th;
        r03 = r42;
        goto L51
    L25:
        Q r115 = r02.f1494e;
        r23 = r02.f1493d;
        kotlin.jvm.internal.t r52 = (kotlin.jvm.internal.t) r02.f1492c;
        ?? r7 = (U5.a) r02.f1491b;
        B5.e r8 = (B5.e) r02.f1490a;
        K2.h.R(r122);
        U5.d r123 = r7;
        Q r82 = r115;
        B5.e r116 = r8;
    L55:
    L47:
        th = th;
        r03 = r123;
        goto L51
    L31:
        if (r52.f12977a == true) goto L50;
        Object r53 = r23.f12981a;     // Catch: Throwable -> L47
        r02.f1490a = r123;     // Catch: Throwable -> L47
        r02.f1491b = r23;     // Catch: Throwable -> L47
        r02.f1492c = r82;     // Catch: Throwable -> L47
        r02.f1493d = null;     // Catch: Throwable -> L47
        r02.f1494e = null;     // Catch: Throwable -> L47
        r02.f1497m = 2;     // Catch: Throwable -> L47
        Object r117 = r116.invoke(r53, r02);     // Catch: Throwable -> L47
        if (r117 != r14) goto L35;
        return r14;
    L35:
        r42 = r123;
        r122 = r117;
        r114 = r82;
        goto L37
    L50:
        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");     // Catch: Throwable -> L47
    L26:
        K2.h.R(r122);
        r02.f1490a = r11;
        U5.a r124 = this.f1499a;
        r02.f1491b = r124;
        kotlin.jvm.internal.t r24 = this.f1500b;
        r02.f1492c = r24;
        kotlin.jvm.internal.x r72 = this.f1501c;
        r02.f1493d = r72;
        r82 = this.f1502d;
        r02.f1494e = r82;
        r02.f1497m = 1;
        r123 = (U5.d) r124;
        if (r123.c(r02) != r14) goto L29;
        return r14;
    L29:
        r52 = r24;
        r23 = r72;
        r116 = r11;
    L7:
        r02 = new C0154k(this, r12);
        goto L8
    }
}
