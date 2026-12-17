package S;

import A.C0016j;
import B3.C0091p;
import O5.InterfaceC0383i;
import c0.AbstractC0782g;
import java.util.List;
import java.util.Set;
import o5.C1514n;
import p5.AbstractC1545k;
import r.C1585C;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class N0 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public C1585C f6375a;

    /* renamed from: b, reason: collision with root package name */
    public B5.c f6376b;

    /* renamed from: c, reason: collision with root package name */
    public N5.g f6377c;

    /* renamed from: d, reason: collision with root package name */
    public C0091p f6378d;

    /* renamed from: e, reason: collision with root package name */
    public Object f6379e;

    /* renamed from: f, reason: collision with root package name */
    public int f6380f;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f6381l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f6382m;

    /* JADX WARN: Multi-variable type inference failed */
    public N0(B5.a r12, InterfaceC1690d r22) {
        this.f6382m = (kotlin.jvm.internal.m) r12;
        super(2, r22);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        N0 r02 = new N0(this.f6382m, r42);
        r02.f6381l = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        ((N0) create((InterfaceC0383i) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
        return EnumC1740a.f15587a;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r13v3, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01a1 -> B:86:0x01a2). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r24) {
        boolean r02 = false;
        boolean r32 = true;
        EnumC1740a r42 = EnumC1740a.f15587a;
        int r52 = this.f6380f;
        int r7 = 2;
        if (r52 == 0) goto L20;
        if (r52 == 1) goto L17;
        if (r52 == 2) goto L14;
        if (r52 != 3) goto L13;
        Object r53 = this.f6379e;
        C0091p r8 = this.f6378d;
        N5.g r9 = this.f6377c;
        B5.c r10 = this.f6376b;
        C1585C r11 = this.f6375a;
        InterfaceC0383i r12 = (InterfaceC0383i) this.f6381l;
        K2.h.R(r24);     // Catch: Throwable -> L10
        boolean r16 = true;
    L86:
        r32 = r16;
        r02 = false;
        r7 = 2;
    L33:
        this.f6381l = r12;     // Catch: Throwable -> L10
        this.f6375a = r11;     // Catch: Throwable -> L10
        this.f6376b = r10;     // Catch: Throwable -> L10
        this.f6377c = r9;     // Catch: Throwable -> L10
        this.f6378d = r8;     // Catch: Throwable -> L10
        this.f6379e = r53;     // Catch: Throwable -> L10
        this.f6380f = r7;     // Catch: Throwable -> L10
        Object r13 = r9.a(this);     // Catch: Throwable -> L10
        if (r13 != r42) goto L36;
        return r42;
    L36:
        Set r132 = (Set) r13;     // Catch: Throwable -> L10
        boolean r14 = r02;
    L38:
        if (r14 == false) goto L116;
        r16 = r32;
        EnumC1740a r17 = r42;
        C0091p r242 = r8;
    L65:
        r14 = r16;
    L66:
        Object r03 = r9.e();     // Catch: Throwable -> L87
        if ((r03 instanceof N5.i) == false) goto L70;
        r03 = null;
    L70:
        r132 = (Set) r03;     // Catch: Throwable -> L87
        if (r132 == null) goto L72;
        r8 = r242;
        r32 = r16;
        r42 = r17;
        r7 = 2;
        goto L38
    L72:
        if (r14 == false) goto L89;
        r11.b();     // Catch: Throwable -> L87
        AbstractC0782g r22 = c0.m.k().t(r10);     // Catch: Throwable -> L87
        ?? r04 = this.f6382m;     // Catch: Throwable -> L87
        AbstractC0782g r33 = r22.j();     // Catch: Throwable -> L96
        Object r05 = r04.invoke();     // Catch: Throwable -> L90
        AbstractC0782g.p(r33);     // Catch: Throwable -> L96
        r22.c();     // Catch: Throwable -> L87
        if (kotlin.jvm.internal.l.c(r05, r53) == true) goto L89;
        this.f6381l = r12;     // Catch: Throwable -> L87
        this.f6375a = r11;     // Catch: Throwable -> L87
        this.f6376b = r10;     // Catch: Throwable -> L87
        this.f6377c = r9;     // Catch: Throwable -> L87
        r8 = r242;
        this.f6378d = r8;     // Catch: Throwable -> L10
        this.f6379e = r05;     // Catch: Throwable -> L10
        this.f6380f = 3;     // Catch: Throwable -> L10
        r42 = r17;
        if (r12.b(r05, this) != r42) goto L85;
        return r42;
    L85:
        r53 = r05;
        goto L86
    L89:
        r8 = r242;
        r42 = r17;
    L90:
        th = move-exception;
        AbstractC0782g.p(r33);     // Catch: Throwable -> L94
        throw th;     // Catch: Throwable -> L94
    L94:
        th = th;
    L98:
        r22.c();     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L96:
        th = th;
        goto L98
    L129:
        r8 = r242;
        r42 = r17;
        goto L86
    L116:
        Object[] r142 = r11.f14997b;     // Catch: Throwable -> L61
        long[] r15 = r11.f14996a;     // Catch: Throwable -> L61
        int r06 = r15.length - r7;
        if (r06 < 0) goto L59;
        r242 = r8;
        int r6 = 0;
    L121:
        long r72 = r15[r6];     // Catch: Throwable -> L87
        r17 = r42;
        if (((((~r72) << 7) & r72) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L56;
        int r34 = 8 - ((~(r6 - r06)) >>> 31);     // Catch: Throwable -> L87
        int r43 = 0;
    L46:
        if (r43 >= r34) goto L53;
        if ((r72 & 255) >= 128) goto L52;
        if (r132.contains(r142[(r6 << 3) + r43]) == false) goto L52;
        r16 = true;
    L52:
        r72 = r72 >> 8;     // Catch: Throwable -> L87
        r43 = r43 + 1;     // Catch: Throwable -> L87
        goto L46
    L53:
        r16 = true;
        if (r34 != 8) goto L60;
    L57:
        if (r6 == r06) goto L60;
        r6 = r6 + 1;     // Catch: Throwable -> L87
        r42 = r17;
    L60:
        r14 = false;
        goto L66
    L56:
        r16 = true;
    L87:
        th = th;
    L63:
        r8 = r242;
    L108:
        r8.d();
        throw th;
    L59:
        r16 = r32;
        r17 = r42;
        r242 = r8;
    L61:
        th = th;
        r242 = r8;
        goto L63
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        r53 = this.f6379e;
        r8 = this.f6378d;
        r9 = this.f6377c;
        r10 = this.f6376b;
        r11 = this.f6375a;
        r12 = (InterfaceC0383i) this.f6381l;
        K2.h.R(r24);     // Catch: Throwable -> L10
        r13 = r24;
        goto L36
    L17:
        r53 = this.f6379e;
        r8 = this.f6378d;
        r9 = this.f6377c;
        r10 = this.f6376b;
        r11 = this.f6375a;
        r12 = (InterfaceC0383i) this.f6381l;
        K2.h.R(r24);     // Catch: Throwable -> L10
        goto L33
    L20:
        K2.h.R(r24);
        r12 = (InterfaceC0383i) this.f6381l;
        r11 = new C1585C();
        r10 = new M0(r11, 0);
        r9 = I2.b.b(com.google.android.gms.common.api.f.API_PRIORITY_OTHER, 6, null);
        C0016j r54 = new C0016j(r9, 12);
        B.O r82 = c0.m.f9688a;
        c0.m.f(c0.l.f9686c);
        Object r83 = c0.m.f9689b;
        monitor-enter(r83);
        c0.m.g = AbstractC1545k.D0((List) c0.m.g, r54);     // Catch: Throwable -> L110
        monitor-exit(r83);
        r8 = new C0091p(r54);
        AbstractC0782g r55 = c0.m.k().t(r10);     // Catch: Throwable -> L10
        ?? r133 = this.f6382m;     // Catch: Throwable -> L10
        AbstractC0782g r143 = r55.j();     // Catch: Throwable -> L105
        Object r134 = r133.invoke();     // Catch: Throwable -> L101
        AbstractC0782g.p(r143);     // Catch: Throwable -> L105
        r55.c();     // Catch: Throwable -> L10
        this.f6381l = r12;     // Catch: Throwable -> L10
        this.f6375a = r11;     // Catch: Throwable -> L10
        this.f6376b = r10;     // Catch: Throwable -> L10
        this.f6377c = r9;     // Catch: Throwable -> L10
        this.f6378d = r8;     // Catch: Throwable -> L10
        this.f6379e = r134;     // Catch: Throwable -> L10
        this.f6380f = 1;     // Catch: Throwable -> L10
        if (r12.b(r134, this) != r42) goto L32;
        return r42;
    L32:
        r53 = r134;
        goto L33
    L101:
        th = move-exception;
        AbstractC0782g.p(r143);     // Catch: Throwable -> L105
        throw th;     // Catch: Throwable -> L105
    L105:
        th = move-exception;
        r55.c();     // Catch: Throwable -> L10
        throw th;     // Catch: Throwable -> L10
    L110:
        th = move-exception;
        throw th;
    L10:
        th = th;
        goto L108
    }
}
