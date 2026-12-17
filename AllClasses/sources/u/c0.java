package u;

import S.AbstractC0460b;
import S.C0459a0;
import S.C0463c0;
import S.C0464d;
import S.C0467e0;
import S.Q0;

/* loaded from: classes.dex */
public final class c0 implements Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final m0 f15704a;

    /* renamed from: b, reason: collision with root package name */
    public final C0467e0 f15705b;

    /* renamed from: c, reason: collision with root package name */
    public final C0467e0 f15706c;

    /* renamed from: d, reason: collision with root package name */
    public final C0467e0 f15707d;

    /* renamed from: e, reason: collision with root package name */
    public final C0467e0 f15708e;

    /* renamed from: f, reason: collision with root package name */
    public final C0459a0 f15709f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f15710l;

    /* renamed from: m, reason: collision with root package name */
    public final C0467e0 f15711m;

    /* renamed from: n, reason: collision with root package name */
    public r f15712n;

    /* renamed from: o, reason: collision with root package name */
    public final C0463c0 f15713o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f15714p;

    /* renamed from: q, reason: collision with root package name */
    public final U f15715q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ f0 f15716r;

    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.Map] */
    public c0(f0 r11, Object r12, r r13, m0 r14) {
        this.f15716r = r11;
        this.f15704a = r14;
        S.Q r112 = S.Q.f6396f;
        C0467e0 r02 = C0464d.M(r12, r112);
        this.f15705b = r02;
        Object r22 = null;
        C0467e0 r15 = C0464d.M(AbstractC1751d.n(7, null), r112);
        this.f15706c = r15;
        this.f15707d = C0464d.M(new a0((InterfaceC1743B) r15.getValue(), r14, r12, r02.getValue(), r13), r112);
        this.f15708e = C0464d.M(Boolean.TRUE, r112);
        this.f15709f = C0464d.K(-1.0f);
        this.f15711m = C0464d.M(r12, r112);
        this.f15712n = r13;
        long r03 = b().d();
        int r113 = AbstractC0460b.f6409b;
        this.f15713o = new C0463c0(r03);
        Float r114 = (Float) t0.f15848a.get(r14);
        if (r114 == null) goto L8;
        float r115 = r114.floatValue();
        r r122 = (r) r14.f15795a.invoke(r12);
        int r132 = r122.b();
        int r142 = 0;
    L5:
        if (r142 >= r132) goto L7;
        r122.e(r142, r115);
        r142 = r142 + 1;
        goto L5
    L7:
        r22 = this.f15704a.f15796b.invoke(r122);
    L8:
        this.f15715q = AbstractC1751d.n(3, r22);
    }

    public final a0 b() {
        return (a0) this.f15707d.getValue();
    }

    public final void c(Object r19, boolean r20) {
        C0467e0 r12 = this.f15705b;
        boolean r22 = kotlin.jvm.internal.l.c(null, r12.getValue());
        C0463c0 r32 = this.f15713o;
        C0467e0 r42 = this.f15707d;
        InterfaceC1743B r7 = this.f15715q;
        if (r22 == false) goto L6;
        r42.setValue(new a0(r7, this.f15704a, r19, r19, this.f15712n.c()));
        this.f15710l = true;
        r32.g(b().d());
        return;
    L6:
        C0467e0 r23 = this.f15706c;
        if (r20 == true) goto L9;
    L13:
        r7 = (InterfaceC1743B) r23.getValue();
    L14:
        f0 r24 = this.f15716r;
        C0463c0 r6 = r24.f15743d;
        if (r6.f() > 0) goto L17;
        InterfaceC1759l r13 = r7;
    L18:
        r42.setValue(new a0(r13, this.f15704a, r19, r12.getValue(), this.f15712n));
        r32.g(b().d());
        int r14 = 0;
        this.f15710l = false;
        Boolean r33 = Boolean.TRUE;
        C0467e0 r43 = r24.f15745f;
        r43.setValue(r33);
        if (((Boolean) r24.f15747i.getValue()).booleanValue() == false) goto L35;
        c0.q r25 = r24.g;
        int r34 = r25.size();
        long r62 = 0;
    L21:
        if (r14 >= r34) goto L29;
        c0 r8 = (c0) r25.get(r14);
        r62 = Math.max(r62, r8.f15713o.f());
        if (r8.f15709f.f() != (-1.0f)) goto L28;
        r8.f15714p = true;
        boolean r9 = kotlin.jvm.internal.l.c(r8.b().f15686c, r8.b().f15687d);
        C0467e0 r122 = r8.f15711m;
        if (r9 == false) goto L27;
        r122.setValue(r8.b().f15686c);
        goto L28
    L27:
        r122.setValue(r8.b().c(0));
        r8.f15712n = r8.b().g(0);
    L28:
        r14 = r14 + 1;
        goto L21
    L29:
        r43.setValue(Boolean.FALSE);
        return;
    L35:
        return;
    L17:
        r13 = new V(r7, r6.f());
        goto L18
    L9:
        if (this.f15714p == true) goto L13;
        if ((((InterfaceC1743B) r23.getValue()) instanceof U) == false) goto L14;
        r7 = (InterfaceC1743B) r23.getValue();
        goto L14
    }

    @Override // S.Q0
    public final Object getValue() {
        return this.f15711m.getValue();
    }

    public final String toString() {
        return "current value: " + this.f15711m.getValue() + ", target: " + this.f15705b.getValue() + ", spec: " + ((InterfaceC1743B) this.f15706c.getValue());
    }
}
