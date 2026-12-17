package U5;

import C.y;
import L5.C0307m;
import L5.InterfaceC0305l;
import Q5.r;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1514n;

/* loaded from: classes.dex */
public class h {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7065b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f7066c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f7067d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f7068e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7069f = null;
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final C0307m f7070a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        f7065b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");
        f7066c = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");
        f7067d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");
        f7068e = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");
        f7069f = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    }

    public h() {
        j r02 = new j(0, null, 2);
        this.head$volatile = r02;
        this.tail$volatile = r02;
        this._availablePermits$volatile = 1;
        this.f7070a = new C0307m(this, 1);
    }

    public final void a(c r20) {
    L3:
        int r22 = f7069f.getAndDecrement(this);
        if (r22 > 1) goto L3;
        Object r32 = C1514n.f14137a;
        B5.f r42 = this.f7070a;
        if (r22 > 0) goto L7;
        AtomicReferenceFieldUpdater r23 = f7067d;
        j r52 = (j) r23.get(this);
        long r6 = f7068e.getAndIncrement(this);
        f r8 = f.f7063a;
        long r9 = r6 / i.f7076f;
    L9:
        Object r11 = Q5.a.b(r52, r9, r8);
        if (Q5.a.e(r11) == true) goto L29;
        r r12 = Q5.a.c(r11);
    L12:
        r r13 = (r) r23.get(this);
        f r16 = r8;
        long r17 = r9;
        if (r13.f5997c >= r12.f5997c) goto L29;
        if (r12.j() == false) goto L17;
    L19:
        if (r23.compareAndSet(this, r13, r12) == true) goto L21;
        if (r23.get(this) == r13) goto L19;
        if (r12.f() == false) goto L28;
        r12.e();
    L28:
        r8 = r16;
        r9 = r17;
        goto L12
    L21:
        if (r13.f() == false) goto L29;
        r13.e();
        goto L29
    L17:
        r8 = r16;
        r9 = r17;
    L29:
        j r24 = (j) Q5.a.c(r11);
        int r53 = (int) (r6 % i.f7076f);
        AtomicReferenceArray r62 = r24.f7077e;
    L31:
        if (r62.compareAndSet(r53, null, r20) == true) goto L32;
        if (r62.get(r53) == null) goto L31;
        y r7 = i.f7072b;
        y r82 = i.f7073c;
    L37:
        if (r62.compareAndSet(r53, r7, r82) == true) goto L38;
        if (r62.get(r53) == r7) goto L37;
    L38:
        r20.j(r32, r42);
        return;
    L32:
        r20.a(r24, r53);
        return;
    L7:
        r20.j(r32, r42);
    }

    public final void b() {
    L2:
        AtomicIntegerFieldUpdater r02 = f7069f;
        int r12 = r02.getAndIncrement(this);
        boolean r22 = true;
        if (r12 >= 1) goto L56;
        if (r12 >= 0) goto L5;
        AtomicReferenceFieldUpdater r03 = f7065b;
        j r13 = (j) r03.get(this);
        long r32 = f7066c.getAndIncrement(this);
        long r52 = r32 / i.f7076f;
        g r7 = g.f7064a;
    L7:
        Object r8 = Q5.a.b(r13, r52, r7);
        if (Q5.a.e(r8) == true) goto L26;
        r r9 = Q5.a.c(r8);
    L10:
        r r10 = (r) r03.get(this);
        if (r10.f5997c >= r9.f5997c) goto L26;
        if (r9.j() == false) goto L7;
    L17:
        if (r03.compareAndSet(this, r10, r9) == true) goto L19;
        if (r03.get(this) == r10) goto L17;
        if (r9.f() == false) goto L10;
        r9.e();
        goto L10
    L19:
        if (r10.f() == false) goto L26;
        r10.e();
    L26:
        j r04 = (j) Q5.a.c(r8);
        r04.b();
        boolean r53 = false;
        if (r04.f5997c <= r52) goto L29;
    L28:
        r22 = false;
    L52:
        if (r22 == false) goto L2;
        return;
    L29:
        int r14 = (int) (r32 % i.f7076f);
        y r33 = i.f7072b;
        AtomicReferenceArray r05 = r04.f7077e;
        Object r34 = r05.getAndSet(r14, r33);
        if (r34 != null) goto L45;
        int r35 = i.f7071a;
        int r42 = 0;
    L32:
        if (r42 >= r35) goto L37;
        if (r05.get(r14) == i.f7073c) goto L52;
        r42 = r42 + 1;
        goto L32
    L37:
        y r43 = i.f7072b;
        y r6 = i.f7074d;
    L39:
        if (r05.compareAndSet(r14, r43, r6) == true) goto L40;
        if (r05.get(r14) == r43) goto L39;
    L43:
        r22 = true ^ r53;
        goto L52
    L40:
        r53 = true;
        goto L43
    L45:
        if (r34 == i.f7075e) goto L28;
        if ((r34 instanceof InterfaceC0305l) == false) goto L55;
        InterfaceC0305l r36 = (InterfaceC0305l) r34;
        y r06 = r36.m(C1514n.f14137a, this.f7070a);
        if (r06 == null) goto L28;
        r36.o(r06);
        goto L52
    L55:
        throw new IllegalStateException(("unexpected: " + r34).toString());
    L5:
        return;
    L56:
        int r15 = r02.get(this);
        if (r15 <= 1) goto L62;
        if (r02.compareAndSet(this, r15, 1) == false) goto L56;
    L62:
        throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
    }
}
