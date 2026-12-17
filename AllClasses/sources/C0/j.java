package c0;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;

/* loaded from: classes.dex */
public final class j extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int[] f9674b;

    /* renamed from: c, reason: collision with root package name */
    public int f9675c;

    /* renamed from: d, reason: collision with root package name */
    public int f9676d;

    /* renamed from: e, reason: collision with root package name */
    public int f9677e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9678f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ k f9679l;

    public j(k r12, InterfaceC1690d r22) {
        this.f9679l = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        j r02 = new j(this.f9679l, r42);
        r02.f9678f = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((j) create((J5.j) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0082 -> B:26:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c4 -> B:37:0x00c7). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r21) {
        EnumC1740a r22 = EnumC1740a.f15587a;
        int r32 = this.f9677e;
        k r42 = this.f9679l;
        long r13 = r42.f9681a;
        int r15 = r42.f9683c;
        long r52 = r42.f9682b;
        if (r32 == 0) goto L12;
        if (r32 == 1) goto L11;
        if (r32 == 2) goto L10;
        if (r32 != 3) goto L9;
        int r33 = this.f9675c;
        J5.j r43 = (J5.j) this.f9678f;
        K2.h.R(r21);
    L37:
        int r10 = r33 + 1;
    L31:
        if (r10 >= 64) goto L39;
        if (((1 << r10) & r13) == 0) goto L36;
        Integer r34 = new Integer((64 + r10) + r15);
        this.f9678f = r43;
        this.f9674b = null;
        this.f9675c = r10;
        this.f9677e = 3;
        r43.c(r34, this);
        EnumC1740a r12 = EnumC1740a.f15587a;
        return r22;
    L36:
        r33 = r10;
    L39:
        return C1514n.f14137a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        int r35 = this.f9675c;
        J5.j r44 = (J5.j) this.f9678f;
        K2.h.R(r21);
    L26:
        r35 = r35 + 1;
    L21:
        if (r35 < 64) goto L23;
        J5.j r8 = r44;
    L29:
        if (r13 == 0) goto L39;
        r43 = r8;
        r10 = 0;
        goto L31
    L23:
        if ((r52 & (1 << r35)) == 0) goto L26;
        Integer r14 = new Integer(r15 + r35);
        this.f9678f = r44;
        this.f9674b = null;
        this.f9675c = r35;
        this.f9677e = 2;
        r44.c(r14, this);
        EnumC1740a r16 = EnumC1740a.f15587a;
        return r22;
    L11:
        int r36 = this.f9676d;
        int r45 = this.f9675c;
        int[] r102 = this.f9674b;
        r8 = (J5.j) this.f9678f;
        K2.h.R(r21);
        int r46 = r45 + 1;
    L15:
        if (r46 >= r36) goto L19;
        Integer r53 = new Integer(r102[r46]);
        this.f9678f = r8;
        this.f9674b = r102;
        this.f9675c = r46;
        this.f9676d = r36;
        this.f9677e = 1;
        r8.c(r53, this);
        return r22;
    L19:
        if (r52 == 0) goto L29;
        r44 = r8;
        r35 = 0;
        goto L21
    L12:
        K2.h.R(r21);
        r8 = (J5.j) this.f9678f;
        r102 = r42.f9684d;
        if (r102 == null) goto L19;
        r36 = r102.length;
        r46 = 0;
        goto L15
    }
}
