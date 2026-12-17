package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1926o;
import x0.C1927p;
import x0.EnumC1919h;

/* renamed from: x.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1908x extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public C1918g f16673b;

    /* renamed from: c, reason: collision with root package name */
    public int f16674c;

    /* renamed from: d, reason: collision with root package name */
    public int f16675d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f16676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f16677f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f16678l;

    public C1908x(kotlin.jvm.internal.x r12, kotlin.jvm.internal.x r22, InterfaceC1690d r32) {
        this.f16677f = r12;
        this.f16678l = r22;
        super(r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C1908x r02 = new C1908x(this.f16677f, this.f16678l, r52);
        r02.f16676e = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1908x) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:35:0x00a7). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r17) {
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = this.f16675d;
        int r32 = 1;
        int r42 = 2;
        C1918g r52 = null;
        if (r22 == 0) goto L10;
        if (r22 == 1) goto L9;
        if (r22 != 2) goto L8;
        int r23 = this.f16674c;
        C1918g r7 = this.f16673b;
        x0.y r8 = (x0.y) this.f16676e;
        K2.h.R(r17);
        Object r53 = r17;
    L35:
        ?? r54 = ((C1918g) r53).f16734a;
        int r6 = r54.size();
        int r9 = 0;
    L36:
        if (r9 >= r6) goto L41;
        if (((C1927p) r54.get(r9)).b() == true) goto L39;
        r9 = r9 + 1;
        goto L36
    L39:
        r23 = r32;
    L41:
        kotlin.jvm.internal.x r55 = this.f16677f;
        boolean r62 = AbstractC1851B.d(r7, ((C1927p) r55.f12981a).f16748a);
        kotlin.jvm.internal.x r92 = this.f16678l;
        ?? r72 = r7.f16734a;
        if (r62 == false) goto L55;
        int r63 = r72.size();
        int r10 = 0;
    L44:
        if (r10 >= r63) goto L49;
        Object r11 = r72.get(r10);
        if (((C1927p) r11).f16751d == true) goto L50;
        r10 = r10 + 1;
    L50:
        C1927p r112 = (C1927p) r11;
        if (r112 == null) goto L53;
        r55.f12981a = r112;
        r92.f12981a = r112;
    L63:
        x0.y r73 = r8;
        r32 = 1;
        r42 = 2;
    L54:
        r52 = null;
    L11:
        if (r23 != 0) goto L65;
        EnumC1919h r82 = EnumC1919h.f16739b;
        this.f16676e = r73;
        this.f16673b = r52;
        this.f16674c = r23;
        this.f16675d = r32;
        Object r83 = r73.a(r82, this);
        if (r83 != r12) goto L15;
        return r12;
    L15:
        C1918g r84 = (C1918g) r83;
        ?? r93 = r84.f16734a;
        int r102 = r93.size();
        int r113 = 0;
    L16:
        if (r113 >= r102) goto L21;
        if (AbstractC1925n.c((C1927p) r93.get(r113)) == false) goto L22;
        r113 = r113 + 1;
    L22:
        ?? r94 = r84.f16734a;
        int r103 = r94.size();
        int r114 = 0;
    L23:
        if (r114 >= r103) goto L31;
        C1927p r122 = (C1927p) r94.get(r114);
        if (r122.b() == true) goto L30;
        if (AbstractC1925n.g(r122, r73.f16790e.f16705A, r73.c()) == true) goto L30;
        r114 = r114 + 1;
    L30:
        r23 = r32;
    L31:
        EnumC1919h r56 = EnumC1919h.f16740c;
        this.f16676e = r73;
        this.f16673b = r84;
        this.f16674c = r23;
        this.f16675d = r42;
        r53 = r73.a(r56, this);
        if (r53 != r12) goto L34;
        return r12;
    L34:
        r8 = r73;
        r7 = r84;
        goto L35
    L21:
        r23 = r32;
        goto L22
    L65:
        return C1514n.f14137a;
    L53:
        r23 = r32;
        r73 = r8;
        goto L54
    L49:
        r11 = null;
        goto L50
    L55:
        int r64 = r72.size();
        int r104 = 0;
    L56:
        if (r104 >= r64) goto L61;
        Object r115 = r72.get(r104);
        if (C1926o.a(((C1927p) r115).f16748a, ((C1927p) r55.f12981a).f16748a) == true) goto L62;
        r104 = r104 + 1;
    L62:
        r92.f12981a = r115;
        goto L63
    L61:
        r115 = null;
        goto L62
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r23 = this.f16674c;
        r73 = (x0.y) this.f16676e;
        K2.h.R(r17);
        r83 = r17;
        goto L15
    L10:
        K2.h.R(r17);
        r73 = (x0.y) this.f16676e;
        r23 = 0;
        goto L11
    }
}
