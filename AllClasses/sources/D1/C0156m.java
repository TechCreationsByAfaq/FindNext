package D1;

import B3.C0092q;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: D1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0156m extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f1504a;

    /* renamed from: b, reason: collision with root package name */
    public Serializable f1505b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1506c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1507d;

    /* renamed from: e, reason: collision with root package name */
    public Iterator f1508e;

    /* renamed from: f, reason: collision with root package name */
    public int f1509f;

    /* renamed from: l, reason: collision with root package name */
    public int f1510l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Q f1511m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0092q f1512n;

    public C0156m(Q r12, C0092q r22, InterfaceC1690d r32) {
        this.f1511m = r12;
        this.f1512n = r22;
        super(1, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r42) {
        return new C0156m(this.f1511m, this.f1512n, r42);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((C0156m) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r14) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1510l;
        C0092q r22 = this.f1512n;
        Q r6 = this.f1511m;
        if (r12 == 0) goto L14;
        if (r12 == 1) goto L13;
        if (r12 == 2) goto L12;
        if (r12 == 3) goto L11;
        if (r12 != 4) goto L10;
        int r03 = this.f1509f;
        Object r13 = this.f1504a;
        K2.h.R(r14);
    L41:
        return new C0147d(r13, r03, ((Number) r14).intValue());
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        Object r15 = (U5.a) this.f1506c;
        kotlin.jvm.internal.x r23 = (kotlin.jvm.internal.x) this.f1505b;
        kotlin.jvm.internal.t r42 = (kotlin.jvm.internal.t) this.f1504a;
        K2.h.R(r14);
        Object r16 = r15;
    L45:
        r42.f12977a = true;     // Catch: Throwable -> L42
        ((U5.d) r16).e(null);
        r13 = r23.f12981a;
        if (r13 == null) goto L35;
        int r142 = r13.hashCode();
    L36:
        j0 r24 = r6.h();
        this.f1504a = r13;
        this.f1505b = null;
        this.f1506c = null;
        this.f1509f = r142;
        this.f1510l = 4;
        Integer r25 = r24.a();
        if (r25 != r02) goto L39;
        return r02;
    L39:
        r03 = r142;
        r14 = r25;
        goto L41
    L35:
        r142 = 0;
    L42:
        th = move-exception;
        ((U5.d) r16).e(null);
        throw th;
    L12:
        Iterator r17 = this.f1508e;
        C0155l r9 = (C0155l) this.f1507d;
        kotlin.jvm.internal.x r10 = (kotlin.jvm.internal.x) this.f1506c;
        kotlin.jvm.internal.t r11 = (kotlin.jvm.internal.t) this.f1505b;
        U5.a r122 = (U5.a) this.f1504a;
        K2.h.R(r14);
    L22:
        if (r17.hasNext() == false) goto L26;
        B5.e r143 = (B5.e) r17.next();
        this.f1504a = r122;
        this.f1505b = r11;
        this.f1506c = r10;
        this.f1507d = r9;
        this.f1508e = r17;
        this.f1510l = 2;
        if (r143.invoke(r9, this) != r02) goto L22;
        return r02;
    L26:
        kotlin.jvm.internal.x r92 = r10;
        kotlin.jvm.internal.t r102 = r11;
        U5.a r112 = r122;
    L27:
        r22.f648b = null;
        this.f1504a = r102;
        this.f1505b = r92;
        this.f1506c = r112;
        this.f1507d = null;
        this.f1508e = null;
        this.f1510l = 3;
        U5.d r18 = (U5.d) r112;
        if (r18.c(this) != r02) goto L30;
        return r02;
    L30:
        r23 = r92;
        r42 = r102;
        r16 = r18;
        goto L45
    L13:
        kotlin.jvm.internal.x r19 = (kotlin.jvm.internal.x) this.f1507d;
        r92 = (kotlin.jvm.internal.x) this.f1506c;
        r102 = (kotlin.jvm.internal.t) this.f1505b;
        r112 = (U5.a) this.f1504a;
        K2.h.R(r14);
    L18:
        r19.f12981a = ((C0147d) r14).f1446b;
        C0155l r144 = new C0155l(r112, r102, r92, r6);
        List r110 = (List) r22.f648b;
        if (r110 == null) goto L27;
        r17 = r110.iterator();
        r122 = r112;
        r11 = r102;
        r10 = r92;
        r9 = r144;
        goto L22
    L14:
        K2.h.R(r14);
        r112 = new U5.d();
        r102 = new kotlin.jvm.internal.t();
        r19 = new kotlin.jvm.internal.x();
        this.f1504a = r112;
        this.f1505b = r102;
        this.f1506c = r19;
        this.f1507d = r19;
        this.f1510l = 1;
        r14 = Q.g(r6, true, this);
        if (r14 != r02) goto L17;
        return r02;
    L17:
        r92 = r19;
        goto L18
    }
}
