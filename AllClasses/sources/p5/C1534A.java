package p5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;

/* renamed from: p5.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1534A extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public Object f14895b;

    /* renamed from: c, reason: collision with root package name */
    public Iterator f14896c;

    /* renamed from: d, reason: collision with root package name */
    public int f14897d;

    /* renamed from: e, reason: collision with root package name */
    public int f14898e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f14899f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f14900l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f14901m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Iterator f14902n;

    public C1534A(int r12, int r22, Iterator r32, InterfaceC1690d r42) {
        this.f14900l = r12;
        this.f14901m = r22;
        this.f14902n = r32;
        super(r42);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r52, InterfaceC1690d r6) {
        Iterator r12 = this.f14902n;
        C1534A r02 = new C1534A(this.f14900l, this.f14901m, r12, r6);
        r02.f14899f = r52;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1534A) create((J5.j) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r17) {
        EnumC1740a r22 = EnumC1740a.f15587a;
        int r32 = this.f14898e;
        int r8 = this.f14901m;
        int r9 = this.f14900l;
        if (r32 == 0) goto L15;
        if (r32 == 1) goto L14;
        if (r32 == 2) goto L9;
        if (r32 == 3) goto L13;
        if (r32 == 4) goto L12;
        if (r32 == 5) goto L9;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        C1560z r12 = (C1560z) this.f14895b;
        J5.j r33 = (J5.j) this.f14899f;
        K2.h.R(r17);
        r12.e(r8);
    L59:
        if (r12.f14922d <= r8) goto L63;
        ArrayList r42 = new ArrayList(r12);
        this.f14899f = r33;
        this.f14895b = r12;
        this.f14896c = null;
        this.f14898e = 4;
        r33.c(r42, this);
        EnumC1740a r13 = EnumC1740a.f15587a;
        return r22;
    L63:
        if (r12.isEmpty() == true) goto L67;
        this.f14899f = null;
        this.f14895b = null;
        this.f14896c = null;
        this.f14898e = 5;
        r33.c(r12, this);
        EnumC1740a r14 = EnumC1740a.f15587a;
        return r22;
    L67:
        return C1514n.f14137a;
    L13:
        Iterator r34 = this.f14896c;
        C1560z r7 = (C1560z) this.f14895b;
        J5.j r11 = (J5.j) this.f14899f;
        K2.h.R(r17);
        r7.e(r8);
    L37:
        if (r34.hasNext() == false) goto L57;
        Object r122 = r34.next();
        int r132 = r7.c();
        int r142 = r7.f14920b;
        if (r132 == r142) goto L56;
        int r133 = r7.f14921c;
        int r15 = r7.f14922d;
        Object[] r43 = r7.f14919a;
        r43[(r133 + r15) % r142] = r122;
        r7.f14922d = r15 + 1;
        if (r7.c() != r142) goto L37;
        if (r7.f14922d >= r9) goto L53;
        int r143 = (r142 + (r142 >> 1)) + 1;
        if (r143 <= r9) goto L48;
        r143 = r9;
    L48:
        if (r7.f14921c != 0) goto L50;
        Object[] r44 = Arrays.copyOf(r43, r143);
        kotlin.jvm.internal.l.f(r44, "copyOf(...)");
    L51:
        r7 = new C1560z(r44, r7.f14922d);
        goto L37
    L50:
        r44 = r7.toArray(new Object[r143]);
        goto L51
    L53:
        ArrayList r16 = new ArrayList(r7);
        this.f14899f = r11;
        this.f14895b = r7;
        this.f14896c = r34;
        this.f14898e = 3;
        r11.c(r16, this);
        EnumC1740a r18 = EnumC1740a.f15587a;
        return r22;
    L56:
        throw new IllegalStateException("ring buffer is full");
    L57:
        r12 = r7;
        r33 = r11;
    L9:
        K2.h.R(r17);
        goto L67
    L14:
        int r35 = this.f14897d;
        Iterator r45 = this.f14896c;
        ArrayList r52 = (ArrayList) this.f14895b;
        J5.j r53 = (J5.j) this.f14899f;
        K2.h.R(r17);
        ArrayList r6 = new ArrayList(r9);
        int r123 = r35;
    L23:
        if (r45.hasNext() == false) goto L32;
        Object r82 = r45.next();
        if (r35 > 0) goto L26;
        r6.add(r82);
        if (r6.size() != r9) goto L23;
        this.f14899f = r53;
        this.f14895b = r6;
        this.f14896c = r45;
        this.f14897d = r123;
        this.f14898e = 1;
        r53.c(r6, this);
        EnumC1740a r19 = EnumC1740a.f15587a;
        return r22;
    L26:
        r35 = r35 - 1;
        goto L23
    L32:
        if (r6.isEmpty() == true) goto L67;
        this.f14899f = null;
        this.f14895b = null;
        this.f14896c = null;
        this.f14898e = 2;
        r53.c(r6, this);
        EnumC1740a r110 = EnumC1740a.f15587a;
        return r22;
    L15:
        K2.h.R(r17);
        J5.j r36 = (J5.j) this.f14899f;
        int r112 = 1024;
        if (r9 > 1024) goto L19;
        r112 = r9;
    L19:
        r123 = r8 - r9;
        Iterator r134 = this.f14902n;
        if (r123 < 0) goto L35;
        r6 = new ArrayList(r112);
        r53 = r36;
        r45 = r134;
        r35 = 0;
        goto L23
    L35:
        r7 = new C1560z(new Object[r112], 0);
        r11 = r36;
        r34 = r134;
        goto L37
    }
}
