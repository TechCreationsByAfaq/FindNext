package x;

import B3.C0077b;
import E0.i1;
import java.util.List;
import k0.C1243c;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1926o;
import x0.C1927p;
import x0.EnumC1919h;

/* renamed from: x.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1910z extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public Object f16682b;

    /* renamed from: c, reason: collision with root package name */
    public Object f16683c;

    /* renamed from: d, reason: collision with root package name */
    public Object f16684d;

    /* renamed from: e, reason: collision with root package name */
    public kotlin.jvm.internal.w f16685e;

    /* renamed from: f, reason: collision with root package name */
    public C0077b f16686f;

    /* renamed from: l, reason: collision with root package name */
    public C1927p f16687l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f16688m;

    /* renamed from: n, reason: collision with root package name */
    public float f16689n;

    /* renamed from: o, reason: collision with root package name */
    public int f16690o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f16691p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16692q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.w f16693r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ EnumC1865P f16694s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16695t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16696u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16697v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f16698w;

    /* JADX WARN: Multi-variable type inference failed */
    public C1910z(B5.a r12, kotlin.jvm.internal.w r22, EnumC1865P r32, B5.f r42, B5.e r52, B5.a r6, B5.c r7, InterfaceC1690d r8) {
        this.f16692q = (kotlin.jvm.internal.m) r12;
        this.f16693r = r22;
        this.f16694s = r32;
        this.f16695t = (kotlin.jvm.internal.m) r42;
        this.f16696u = (kotlin.jvm.internal.m) r52;
        this.f16697v = (kotlin.jvm.internal.m) r6;
        this.f16698w = (kotlin.jvm.internal.m) r7;
        super(r8);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r4v0, types: [B5.f, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r5v0, types: [B5.e, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r6v0, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r7v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r11, InterfaceC1690d r12) {
        ?? r6 = this.f16697v;
        ?? r7 = this.f16698w;
        ?? r13 = this.f16692q;
        kotlin.jvm.internal.w r22 = this.f16693r;
        ?? r42 = this.f16695t;
        ?? r52 = this.f16696u;
        C1910z r9 = new C1910z(r13, r22, this.f16694s, r42, r52, r6, r7, r12);
        r9.f16691p = r11;
        return r9;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1910z) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [B5.f, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v4, types: [B5.e, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v58, types: [B5.c, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v59, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r2v4, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x02b8 -> B:105:0x02bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x032e -> B:124:0x0331). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x027e -> B:108:0x02c5). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r24) {
        C1910z r02 = this;
        EnumC1740a r12 = EnumC1740a.f15587a;
        int r22 = r02.f16690o;
        kotlin.jvm.internal.w r32 = r02.f16693r;
        int r42 = 2;
        EnumC1865P r6 = r02.f16694s;
        int r122 = 0;
        if (r22 == 0) goto L17;
        if (r22 == 1) goto L15;
        if (r22 == 2) goto L14;
        if (r22 == 3) goto L13;
        if (r22 == 4) goto L12;
        if (r22 != 5) goto L11;
        kotlin.jvm.internal.w r23 = r02.f16685e;
        x0.y r33 = (x0.y) r02.f16684d;
        EnumC1865P r43 = (EnumC1865P) r02.f16683c;
        B5.e r62 = (B5.e) r02.f16682b;
        x0.y r7 = (x0.y) r02.f16691p;
        K2.h.R(r24);
        C1910z r52 = r02;
        EnumC1740a r15 = r12;
        EnumC1865P r03 = r43;
        Object r44 = r24;
    L124:
        C1918g r45 = (C1918g) r44;
        ?? r8 = r45.f16734a;
        int r9 = r8.size();
        int r10 = 0;
    L125:
        if (r10 >= r9) goto L130;
        Object r11 = r8.get(r10);
        EnumC1740a r18 = r15;
        if (C1926o.a(((C1927p) r11).f16748a, r23.f12980a) == true) goto L128;
        r10 = r10 + 1;
        r15 = r18;
        goto L125
    L128:
        Object r14 = r11;
    L131:
        C1927p r142 = (C1927p) r14;
        if (r142 != null) goto L135;
        r142 = null;
    L157:
        if (r142 != null) goto L160;
    L118:
        C1927p r13 = null;
    L165:
        if (r13 != null) goto L167;
        r52.f16697v.invoke();
    L170:
        return C1514n.f14137a;
    L167:
        r52.f16698w.invoke(r13);
        goto L170
    L160:
        if (r142.b() == true) goto L118;
        if (AbstractC1925n.c(r142) == false) goto L168;
        r13 = r142;
        goto L165
    L168:
        r62.invoke(r142, new C1243c(AbstractC1925n.h(r142, false)));
        r142.a();
        long r25 = r142.f16748a;
        r15 = r18;
        x0.y r82 = r7;
        B5.e r21 = r62;
        EnumC1865P r63 = r03;
        B5.e r04 = r21;
    L120:
        kotlin.jvm.internal.w r16 = new kotlin.jvm.internal.w();
        r16.f12980a = r25;
        r23 = r16;
        r33 = r82;
        r7 = r33;
        EnumC1865P r212 = r63;
        r62 = r04;
        r03 = r212;
    L121:
        r52.f16691p = r7;
        r52.f16682b = r62;
        r52.f16683c = r03;
        r52.f16684d = r33;
        r52.f16685e = r23;
        r52.f16686f = null;
        r52.f16687l = null;
        r52.f16690o = 5;
        r44 = f5.f.d(r33, r52);
        if (r44 != r15) goto L124;
        return r15;
    L135:
        if (AbstractC1925n.c(r142) == false) goto L147;
        ?? r46 = r45.f16734a;
        int r83 = r46.size();
        int r92 = 0;
    L137:
        if (r92 >= r83) goto L142;
        Object r102 = r46.get(r92);
        if (((C1927p) r102).f16751d == true) goto L143;
        r92 = r92 + 1;
    L143:
        C1927p r103 = (C1927p) r102;
        if (r103 == null) goto L157;
        r23.f12980a = r103.f16748a;
    L156:
        r15 = r18;
        goto L121
    L142:
        r102 = null;
        goto L143
    L147:
        long r84 = AbstractC1925n.h(r142, true);
        if (r03 != null) goto L151;
        float r85 = C1243c.c(r84);
    L155:
        if (r85 != 0.0f) goto L157;
    L151:
        if (r03 != EnumC1865P.f16471a) goto L153;
        r85 = C1243c.e(r84);
        goto L155
    L153:
        r85 = C1243c.d(r84);
        goto L155
    L130:
        r18 = r15;
        r14 = null;
        goto L131
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        float r26 = r02.f16689n;
        C1927p r143 = r02.f16687l;
        C0077b r152 = r02.f16686f;
        kotlin.jvm.internal.w r93 = r02.f16685e;
        kotlin.jvm.internal.w r104 = (kotlin.jvm.internal.w) r02.f16684d;
        x0.y r112 = (x0.y) r02.f16683c;
        C1927p r132 = (C1927p) r02.f16682b;
        x0.y r72 = (x0.y) r02.f16691p;
        K2.h.R(r24);
        r52 = r02;
        EnumC1865P r123 = r6;
        r82 = r112;
        C0077b r113 = r152;
        r15 = r12;
        x0.y r94 = r72;
        kotlin.jvm.internal.w r73 = r93;
        kotlin.jvm.internal.w r133 = r104;
        C1927p r105 = r132;
    L106:
        if (r143.b() == false) goto L113;
        r82 = r94;
        C1927p r95 = r105;
    L32:
        C1927p r74 = null;
    L108:
        if (r74 != null) goto L110;
    L115:
        if (r74 == null) goto L170;
        r52.f16695t.invoke(r95, r74, new C1243c(r32.f12980a));
        C1243c r27 = new C1243c(r32.f12980a);
        ?? r05 = r52.f16696u;
        r05.invoke(r74, r27);
        C1918g r17 = r82.f16790e.f16710w;
        r25 = r74.f16748a;
        if (AbstractC1851B.d(r17, r25) == true) goto L118;
        r63 = r123;
        r04 = r05;
        goto L120
    L110:
        if (r74.b() == true) goto L115;
        r02 = r52;
        r6 = r123;
        r12 = r15;
        r42 = 2;
        r122 = 0;
    L28:
        long r106 = r95.f16748a;
        if (AbstractC1851B.d(r82.f16790e.f16710w, r106) == false) goto L33;
        r52 = r02;
        r15 = r12;
        r123 = r6;
        goto L32
    L33:
        i1 r28 = r82.d();
        if (AbstractC1925n.e(r95.f16755i, r42) == false) goto L36;
        r26 = r28.d() * AbstractC1851B.f16381a;
    L37:
        r73 = new kotlin.jvm.internal.w();
        r73.f12980a = r106;
        r133 = r32;
        r113 = new C0077b(r6);
        r105 = r95;
        r94 = r82;
    L38:
        r02.f16691p = r94;
        r02.f16682b = r105;
        r02.f16683c = r82;
        r02.f16684d = r133;
        r02.f16685e = r73;
        r02.f16686f = r113;
        r02.f16687l = null;
        r02.f16689n = r26;
        r02.f16690o = 3;
        Object r153 = f5.f.d(r82, r02);
        if (r153 != r12) goto L41;
        return r12;
    L41:
        C1918g r154 = (C1918g) r153;
        ?? r47 = r154.f16734a;
        int r144 = r47.size();
        List r48 = r47;
    L42:
        if (r122 >= r144) goto L47;
        Object r162 = r48.get(r122);
        List r172 = r48;
        EnumC1740a r182 = r12;
        if (C1926o.a(((C1927p) r162).f16748a, r73.f12980a) == true) goto L45;
        r122 = r122 + 1;
        r48 = r172;
        r12 = r182;
        goto L42
    L45:
        Object r145 = r162;
    L48:
        r143 = (C1927p) r145;
        if (r143 != null) goto L52;
    L50:
        r52 = this;
        r123 = r6;
        r82 = r94;
        r95 = r105;
        r15 = r182;
        goto L32
    L52:
        if (r143.b() == true) goto L50;
        if (AbstractC1925n.c(r143) == false) goto L67;
        ?? r06 = r154.f16734a;
        int r19 = r06.size();
        int r49 = 0;
    L57:
        if (r49 >= r19) goto L62;
        Object r146 = r06.get(r49);
        if (((C1927p) r146).f16751d == true) goto L63;
        r49 = r49 + 1;
    L63:
        C1927p r147 = (C1927p) r146;
        if (r147 == null) goto L50;
        r73.f12980a = r147.f16748a;
        r123 = r6;
        kotlin.jvm.internal.w r155 = r73;
    L100:
        r02 = this;
        r6 = r123;
        r73 = r155;
        r12 = r182;
        r122 = 0;
        goto L38
    L62:
        r146 = null;
        goto L63
    L67:
        r113.getClass();
        long r07 = C1243c.i(r113.f600a, C1243c.h(r143.f16750c, r143.g));
        r113.f600a = r07;
        EnumC1865P r410 = EnumC1865P.f16472b;
        EnumC1865P r53 = (EnumC1865P) r113.f601b;
        if (r53 != null) goto L70;
        float r08 = C1243c.c(r07);
    L75:
        if (r08 < r26) goto L94;
        if (r53 != null) goto L78;
        long r09 = r113.f600a;
        float r411 = C1243c.c(r09);
        r123 = r6;
        r155 = r73;
        float r64 = Float.intBitsToFloat((int) (r09 >> 32)) / r411;
        float r010 = Float.intBitsToFloat((int) (r09 & 4294967295L)) / r411;
        long r011 = Float.floatToRawIntBits(r010) & 4294967295L;
        long r012 = C1243c.h(r113.f600a, C1243c.j(r26, r011 | (Float.floatToRawIntBits(r64) << 32)));
    L93:
        C1243c r412 = new C1243c(r012);
    L95:
        if (r412 == null) goto L102;
        r143.a();
        r133.f12980a = r412.f12873a;
        if (r143.b() == false) goto L99;
        r52 = this;
        r82 = r94;
        r95 = r105;
        r74 = r143;
        r15 = r182;
        goto L108
    L99:
        r113.f600a = 0;
        goto L100
    L102:
        EnumC1919h r413 = EnumC1919h.f16740c;
        r52 = this;
        r52.f16691p = r94;
        r52.f16682b = r105;
        r52.f16683c = r82;
        r52.f16684d = r133;
        r73 = r155;
        r52.f16685e = r73;
        r52.f16686f = r113;
        r52.f16687l = r143;
        r52.f16689n = r26;
        r52.f16690o = 4;
        r15 = r182;
        if (r82.a(r413, r52) != r15) goto L106;
        return r15;
    L78:
        r123 = r6;
        r155 = r73;
        long r013 = r113.f600a;
        if (r53 != r410) goto L81;
        float r014 = C1243c.d(r013);
    L82:
        long r65 = r113.f600a;
        if (r53 != r410) goto L85;
        float r110 = C1243c.d(r65);
    L86:
        float r015 = r014 - (Math.signum(r110) * r26);
        long r66 = r113.f600a;
        if (r53 != r410) goto L89;
        float r111 = C1243c.e(r66);
    L90:
        if (r53 != r410) goto L92;
        r012 = I2.b.j(r015, r111);
        goto L93
    L92:
        r012 = I2.b.j(r111, r015);
        goto L93
    L89:
        r111 = C1243c.d(r66);
        goto L90
    L85:
        r110 = C1243c.e(r65);
        goto L86
    L81:
        r014 = C1243c.e(r013);
        goto L82
    L94:
        r123 = r6;
        r155 = r73;
        r412 = null;
        goto L95
    L70:
        if (r53 != r410) goto L72;
        float r016 = C1243c.d(r07);
    L73:
        r08 = Math.abs(r016);
        goto L75
    L72:
        r016 = C1243c.e(r07);
        goto L73
    L47:
        r182 = r12;
        r145 = null;
        goto L48
    L36:
        r26 = r28.d();
        goto L37
    L113:
        r02 = r52;
        r6 = r123;
        r12 = r15;
        r122 = 0;
        goto L38
    L13:
        r26 = r02.f16689n;
        C0077b r75 = r02.f16686f;
        kotlin.jvm.internal.w r86 = r02.f16685e;
        kotlin.jvm.internal.w r96 = (kotlin.jvm.internal.w) r02.f16684d;
        x0.y r107 = (x0.y) r02.f16683c;
        C1927p r114 = (C1927p) r02.f16682b;
        x0.y r134 = (x0.y) r02.f16691p;
        K2.h.R(r24);
        r153 = r24;
        r113 = r75;
        r73 = r86;
        r82 = r107;
        r105 = r114;
        r133 = r96;
        r94 = r134;
        goto L41
    L14:
        boolean r29 = r02.f16688m;
        r74 = (C1927p) r02.f16682b;
        r82 = (x0.y) r02.f16691p;
        K2.h.R(r24);
        Object r97 = r24;
    L26:
        r95 = (C1927p) r97;
        r32.f12980a = 0;
        if (r29 == true) goto L28;
        r52 = r02;
        r15 = r12;
        r123 = r6;
        goto L115
    L15:
        x0.y r210 = (x0.y) r02.f16691p;
        K2.h.R(r24);
        Object r76 = r24;
    L16:
        r82 = r210;
        r74 = (C1927p) r76;
        r29 = ((Boolean) r02.f16692q.invoke()).booleanValue();
        if (r29 == true) goto L23;
        r74.a();
    L23:
        r02.f16691p = r82;
        r02.f16682b = r74;
        r02.f16688m = r29;
        r02.f16690o = 2;
        r97 = Q0.c(r82, r02, 2);
        if (r97 != r12) goto L26;
        return r12;
    L17:
        K2.h.R(r24);
        r210 = (x0.y) r02.f16691p;
        EnumC1919h r77 = EnumC1919h.f16738a;
        r02.f16691p = r210;
        r02.f16690o = 1;
        r76 = Q0.b(r210, false, r77, r02);
        if (r76 != r12) goto L16;
        return r12;
    }
}
