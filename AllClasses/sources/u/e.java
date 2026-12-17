package U;

import J5.j;
import K2.h;
import o5.C1514n;
import r.C1585C;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;

/* loaded from: classes.dex */
public final class e extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public Object[] f6957b;

    /* renamed from: c, reason: collision with root package name */
    public long[] f6958c;

    /* renamed from: d, reason: collision with root package name */
    public int f6959d;

    /* renamed from: e, reason: collision with root package name */
    public int f6960e;

    /* renamed from: f, reason: collision with root package name */
    public int f6961f;

    /* renamed from: l, reason: collision with root package name */
    public int f6962l;

    /* renamed from: m, reason: collision with root package name */
    public long f6963m;

    /* renamed from: n, reason: collision with root package name */
    public int f6964n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6965o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ f f6966p;

    public e(f r12, InterfaceC1690d r22) {
        this.f6966p = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        e r02 = new e(this.f6966p, r42);
        r02.f6965o = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((e) create((j) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:19:0x008a). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r21) {
        EnumC1740a r22 = EnumC1740a.f15587a;
        int r32 = this.f6964n;
        if (r32 == 0) goto L8;
        if (r32 != 1) goto L7;
        int r33 = this.f6962l;
        int r6 = this.f6961f;
        long r7 = this.f6963m;
        int r9 = this.f6960e;
        int r10 = this.f6959d;
        long[] r11 = this.f6958c;
        Object[] r12 = this.f6957b;
        j r13 = (j) this.f6965o;
        h.R(r21);
    L19:
        r7 = r7 >> 8;
        r33 = r33 + 1;
    L14:
        if (r33 < r6) goto L16;
        if (r6 != 8) goto L25;
        int r8 = r10;
        long[] r62 = r11;
        Object[] r72 = r12;
        j r34 = r13;
    L22:
        if (r9 == r8) goto L25;
        r9 = r9 + 1;
    L11:
        long r102 = r62[r9];
        if (((((~r102) << 7) & r102) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        r13 = r34;
        r33 = 0;
        r11 = r62;
        r10 = r8;
        r6 = 8 - ((~(r9 - r8)) >>> 31);
        r12 = r72;
        r7 = r102;
    L25:
        return C1514n.f14137a;
    L16:
        if ((255 & r7) >= 128) goto L19;
        Object r42 = r12[(r9 << 3) + r33];
        this.f6965o = r13;
        this.f6957b = r12;
        this.f6958c = r11;
        this.f6959d = r10;
        this.f6960e = r9;
        this.f6963m = r7;
        this.f6961f = r6;
        this.f6962l = r33;
        this.f6964n = 1;
        r13.c(r42, this);
        EnumC1740a r14 = EnumC1740a.f15587a;
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        h.R(r21);
        r34 = (j) this.f6965o;
        C1585C r63 = this.f6966p.f6967a;
        r72 = r63.f14997b;
        r62 = r63.f14996a;
        r8 = r62.length - 2;
        if (r8 < 0) goto L25;
        r9 = 0;
        goto L11
    }
}
