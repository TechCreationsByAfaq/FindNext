package w0;

import D0.AbstractC0124f;
import K2.h;
import L5.D;
import S0.E;
import Y0.o;
import kotlin.jvm.internal.m;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public g f16321a;

    /* renamed from: b, reason: collision with root package name */
    public m f16322b;

    /* renamed from: c, reason: collision with root package name */
    public D f16323c;

    public d() {
        this.f16322b = new E(this, 11);
    }

    public final Object a(long r8, long r10, AbstractC1783c r12) {
        if ((r12 instanceof C1844b) == false) goto L8;
        C1844b r02 = (C1844b) r12;
        int r13 = r02.f16317c;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L8;
        r02.f16317c = r13 - Integer.MIN_VALUE;
    L7:
        C1844b r6 = r02;
        Object r122 = r6.f16315a;
        EnumC1740a r03 = EnumC1740a.f15587a;
        int r14 = r6.f16317c;
        if (r14 == 0) goto L15;
        if (r14 != 1) goto L14;
        h.R(r122);
    L24:
        long r82 = ((o) r122).f7368a;
    L27:
        return new o(r82);
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        h.R(r122);
        g r123 = this.f16321a;
        g r15 = null;
        if (r123 != null) goto L18;
    L20:
        if (r15 == null) goto L25;
        r6.f16317c = 1;
        r122 = r15.e0(r8, r10, r6);
        if (r122 != r03) goto L24;
        return r03;
    L25:
        r82 = 0;
        goto L27
    L18:
        if (r123.f11180r == false) goto L20;
        r15 = (g) AbstractC0124f.k(r123);
    L8:
        r02 = new C1844b(this, r12);
        goto L7
    }

    public final Object b(long r6, AbstractC1783c r8) {
        if ((r8 instanceof c) == false) goto L7;
        c r02 = (c) r8;
        int r12 = r02.f16320c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16320c = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f16318a;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16320c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        h.R(r82);
    L23:
        long r62 = ((o) r82).f7368a;
    L26:
        return new o(r62);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r82);
        g r83 = this.f16321a;
        g r23 = null;
        if (r83 != null) goto L17;
    L19:
        if (r23 == null) goto L24;
        r02.f16320c = 1;
        r82 = r23.v(r6, r02);
        if (r82 != r13) goto L23;
        return r13;
    L24:
        r62 = 0;
        goto L26
    L17:
        if (r83.f11180r == false) goto L19;
        r23 = (g) AbstractC0124f.k(r83);
    L7:
        r02 = new c(this, r8);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.a, kotlin.jvm.internal.m] */
    public final D c() {
        D r02 = (D) this.f16322b.invoke();
        if (r02 == null) goto L6;
        return r02;
    L6:
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
