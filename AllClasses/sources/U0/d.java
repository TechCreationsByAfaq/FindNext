package U0;

import B.O;
import C3.t;
import I1.x;
import M0.AbstractC0328g;
import M0.B;
import M0.C0325d;
import M0.J;
import M0.r;
import M0.s;
import M0.u;
import M0.w;
import N0.n;
import R0.o;
import S.Q0;
import X0.k;
import X0.p;
import X0.q;
import Y0.m;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import k0.C1243c;
import kotlin.jvm.internal.l;
import l0.AbstractC1288p;
import l0.C1292u;
import l0.M;
import l0.P;
import l0.Q;
import l0.U;
import n0.AbstractC1390e;
import o5.C1507g;

/* loaded from: classes.dex */
public final class d implements r {

    /* renamed from: a, reason: collision with root package name */
    public final String f6970a;

    /* renamed from: b, reason: collision with root package name */
    public final J f6971b;

    /* renamed from: c, reason: collision with root package name */
    public final List f6972c;

    /* renamed from: d, reason: collision with root package name */
    public final List f6973d;

    /* renamed from: e, reason: collision with root package name */
    public final R0.d f6974e;

    /* renamed from: f, reason: collision with root package name */
    public final Y0.b f6975f;

    /* renamed from: l, reason: collision with root package name */
    public final e f6976l;

    /* renamed from: m, reason: collision with root package name */
    public final CharSequence f6977m;

    /* renamed from: n, reason: collision with root package name */
    public final n f6978n;

    /* renamed from: o, reason: collision with root package name */
    public O f6979o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f6980p;

    /* renamed from: q, reason: collision with root package name */
    public final int f6981q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v15, types: [android.text.Spannable] */
    public d(String r39, J r40, List r41, List r42, R0.d r43, Y0.b r44) {
        d r02 = this;
        r02.f6970a = r39;
        r02.f6971b = r40;
        r02.f6972c = r41;
        r02.f6973d = r42;
        r02.f6974e = r43;
        r02.f6975f = r44;
        float r11 = r44.b();
        e r10 = new e(1);
        ((TextPaint) r10).density = r11;
        r10.f6983b = X0.j.f7273b;
        r10.f6984c = 3;
        r10.f6985d = Q.f13018d;
        r02.f6976l = r10;
        w r112 = r40.f3718c;
        C2.f r113 = h.f6991a;
        C2.f r114 = h.f6991a;
        Q0 r12 = (Q0) r114.f898b;
        if (r12 == null) goto L6;
    L9:
        r02.f6980p = ((Boolean) r12.getValue()).booleanValue();
        s r115 = r40.f3717b;
        int r122 = r115.f3780b;
        B r13 = r40.f3716a;
        T0.b r132 = r13.f3681k;
        if (k.a(r122, 4) == false) goto L13;
    L11:
        int r123 = 2;
    L34:
        r02.f6981q = r123;
        c r124 = new c(r02);
        q r116 = r115.f3786i;
        if (r116 != null) goto L38;
        r116 = q.f7287c;
    L38:
        if (r116.f7290b == false) goto L40;
        int r133 = r10.getFlags() | 128;
    L41:
        r10.setFlags(r133);
        int r117 = r116.f7289a;
        if (r117 != 1) goto L44;
        boolean r134 = true;
    L45:
        if (r134 == false) goto L47;
        r10.setFlags(r10.getFlags() | 64);
        r10.setHinting(0);
    L58:
        boolean r118 = r41.isEmpty();
        long r135 = m.b(r13.f3674b);
        boolean r17 = Y0.n.a(r135, 4294967296L);
        long r8 = r13.f3674b;
        if (r17 == false) goto L62;
        r10.setTextSize(r44.Q(r8));
    L64:
        R0.k r82 = r13.f3675c;
        R0.i r9 = r13.f3676d;
        o r136 = r13.f3678f;
        if (r136 != null) goto L70;
        if (r9 != null) goto L70;
        if (r82 != null) goto L70;
        boolean r14 = false;
    L71:
        if (r14 == false) goto L86;
        if (r82 != null) goto L74;
        r82 = R0.k.f6245c;
    L74:
        if (r9 == null) goto L76;
        int r92 = r9.f6242a;
    L77:
        R0.j r142 = r13.f3677e;
        if (r142 == null) goto L80;
        int r143 = r142.f6243a;
    L81:
        R0.q r22 = ((R0.e) r43).b(r136, r82, r92, r143);
        if ((r22 instanceof R0.q) == true) goto L84;
        O r83 = new O(r22, r02.f6979o);
        r02.f6979o = r83;
        Object r23 = r83.f320d;
        l.e(r23, "null cannot be cast to non-null type android.graphics.Typeface");
        Typeface r24 = (Typeface) r23;
    L85:
        r10.setTypeface(r24);
        goto L86
    L84:
        Object r25 = r22.f6260a;
        l.e(r25, "null cannot be cast to non-null type android.graphics.Typeface");
        r24 = (Typeface) r25;
        goto L85
    L80:
        r143 = 1;
        goto L81
    L76:
        r92 = 0;
    L86:
        T0.b r26 = r13.f3681k;
        if (r26 == null) goto L98;
        T0.b r84 = T0.b.f6861c;
        T0.c r85 = T0.d.f6864a;
        if (r26.equals(r85.d()) == true) goto L98;
        if (Build.VERSION.SDK_INT < 24) goto L94;
        V0.a.f7081a.b(r10, r26);
        goto L98
    L94:
        if (r26.f6862a.isEmpty() == false) goto L96;
        T0.a r27 = r85.d().c();
    L97:
        r10.setTextLocale(r27.f6860a);
        goto L98
    L96:
        r27 = r26.c();
    L98:
        String r28 = r13.g;
        if (r28 != null) goto L101;
    L103:
        X0.o r29 = r13.j;
        if (r29 != null) goto L106;
    L108:
        X0.n r210 = r13.f3673a;
        r10.d(r210.b());
        r10.c(r210.d(), 9205357640488583168L, r210.a());
        r10.f(r13.f3684n);
        r10.g(r13.f3683m);
        r10.e(r13.f3686p);
        long r86 = r13.f3679h;
        if (Y0.n.a(m.b(r86), 4294967296L) == false) goto L118;
        if (m.c(r86) == 0.0f) goto L118;
        float r144 = r10.getTextScaleX() * r10.getTextSize();
        float r211 = r44.Q(r86);
        if (r144 == 0.0f) goto L120;
        r10.setLetterSpacing(r211 / r144);
    L120:
        if (r118 == false) goto L122;
    L127:
        boolean r212 = false;
    L128:
        long r102 = C1292u.g;
        long r6 = r13.f3682l;
        if (C1292u.c(r6, r102) == false) goto L131;
    L133:
        boolean r32 = false;
    L134:
        X0.a r15 = r13.f3680i;
        if (r15 != null) goto L137;
    L140:
        boolean r45 = false;
    L141:
        if (r212 == true) goto L145;
        if (r32 == true) goto L145;
        if (r45 == true) goto L145;
        B r16 = null;
    L155:
        if (r16 == null) goto L162;
        int r213 = r41.size() + 1;
        ?? r33 = new ArrayList(r213);
        int r46 = 0;
    L157:
        if (r46 >= r213) goto L163;
        if (r46 != 0) goto L160;
        C0325d r62 = new C0325d(r16, 0, r02.f6970a.length());
        int r7 = 1;
    L161:
        r33.add(r62);
        r46 = r46 + r7;
        goto L157
    L160:
        r7 = 1;
        r62 = (C0325d) r02.f6972c.get(r46 - 1);
    L163:
        String r18 = r02.f6970a;
        float r214 = r02.f6976l.getTextSize();
        J r47 = r02.f6971b;
        List r63 = r02.f6973d;
        Y0.b r72 = r02.f6975f;
        boolean r87 = r02.f6980p;
        a r93 = b.f6968a;
        if (r87 == true) goto L166;
    L171:
        CharSequence r88 = r18;
    L173:
        if (r33.isEmpty() == false) goto L182;
        if (r63.isEmpty() == false) goto L182;
        if (l.c(r47.f3717b.f3782d, p.f7284c) == false) goto L182;
        CharSequence r89 = r88;
        if (K2.h.G(r47.f3717b.f3781c) == false) goto L182;
    L423:
        r02.f6977m = r89;
        r02.f6978n = new n(r89, r02.f6976l, r02.f6981q);
        return;
    L182:
        if ((r88 instanceof Spannable) == false) goto L184;
        SpannableString r810 = (Spannable) r88;
    L186:
        if (l.c(r47.f3716a.f3683m, X0.j.f7274c) == false) goto L188;
        r810.setSpan(b.f6968a, 0, r18.length(), 33);
    L188:
        w r19 = r47.f3718c;
        if (r19 == null) goto L193;
        u r110 = r19.f3793b;
        if (r110 == null) goto L193;
        boolean r111 = r110.f3790a;
    L194:
        s r94 = r47.f3717b;
        if (r111 == true) goto L197;
    L201:
        X0.g r119 = r94.f3784f;
        if (r119 != null) goto L204;
        r119 = X0.g.f7266c;
    L204:
        float r192 = I2.b.O(r94.f3781c, r214, r72);
        if (Float.isNaN(r192) == false) goto L207;
    L227:
        p r120 = r94.f3782d;
        if (r120 == null) goto L253;
        long r103 = K2.h.B(0);
        long r52 = r120.f7285a;
        boolean r104 = m.a(r52, r103);
        List r412 = r63;
        long r137 = r120.f7286b;
        if (r104 == false) goto L234;
        if (m.a(r137, K2.h.B(0)) == false) goto L234;
    L254:
        ArrayList r03 = new ArrayList(r33.size());
        int r121 = r33.size();
        int r215 = 0;
    L255:
        if (r215 >= r121) goto L272;
        Object r53 = r33.get(r215);
        Object r64 = ((C0325d) r53).f3735a;
        B r95 = (B) r64;
        if (r95.f3678f == null) goto L259;
    L264:
        boolean r96 = true;
    L265:
        if (r96 == false) goto L267;
    L270:
        r03.add(r53);
    L271:
        r215 = r215 + 1;
        goto L255
    L267:
        if (((B) r64).f3677e == null) goto L271;
    L259:
        if (r95.f3676d != null) goto L264;
        if (r95.f3675c != null) goto L264;
        r96 = false;
        goto L265
    L272:
        B r125 = r47.f3716a;
        o r216 = r125.f3678f;
        if (r216 == null) goto L275;
    L280:
        boolean r48 = true;
    L281:
        if (r48 == false) goto L283;
    L286:
        B r49 = new B(0, 0, r125.f3675c, r125.f3676d, r125.f3677e, r216, null, 0, null, null, null, 0, null, null, 65475);
    L287:
        C.r r126 = new C.r(3, r810, r124);
        if (r03.size() <= 1) goto L290;
        int r217 = r03.size();
        int r65 = r217 * 2;
        Integer[] r54 = new Integer[r65];
        int r97 = 0;
    L297:
        if (r97 >= r65) goto L299;
        r54[r97] = 0;
        r97 = r97 + 1;
        goto L297
    L299:
        int r98 = r03.size();
        int r105 = 0;
    L300:
        if (r105 >= r98) goto L302;
        C0325d r1110 = (C0325d) r03.get(r105);
        r54[r105] = Integer.valueOf(r1110.f3736b);
        r54[r105 + r217] = Integer.valueOf(r1110.f3737c);
        r105 = r105 + 1;
        goto L300
    L302:
        Integer[] r218 = r54;
        if (r218.length <= 1) goto L305;
        Arrays.sort(r218);
    L305:
        if (r65 == 0) goto L426;
        int r219 = r54[0].intValue();
        int r99 = 0;
    L307:
        if (r99 >= r65) goto L327;
        Integer r106 = r54[r99];
        int r1111 = r106.intValue();
        if (r1111 != r219) goto L311;
        ArrayList r162 = r03;
        B r172 = r49;
        int r04 = 1;
    L326:
        r99 = r99 + r04;
        r03 = r162;
        r49 = r172;
        goto L307
    L311:
        int r127 = r03.size();
        B r145 = r49;
        int r138 = 0;
    L312:
        if (r138 >= r127) goto L322;
        C0325d r152 = (C0325d) r03.get(r138);
        ArrayList r163 = r03;
        int r05 = r152.f3736b;
        B r173 = r49;
        int r410 = r152.f3737c;
        if (r05 == r410) goto L321;
        if (AbstractC0328g.c(r219, r1111, r05, r410) == false) goto L321;
        B r06 = (B) r152.f3735a;
        if (r145 != null) goto L320;
    L319:
        r145 = r06;
        goto L321
    L320:
        r06 = r145.c(r06);
    L321:
        r138 = r138 + 1;
        r03 = r163;
        r49 = r173;
        goto L312
    L322:
        r162 = r03;
        r172 = r49;
        r04 = 1;
        if (r145 == null) goto L325;
        r126.invoke(r145, Integer.valueOf(r219), r106);
    L325:
        r219 = r1111;
    L327:
        int r07 = r33.size();
        int r128 = 0;
        boolean r220 = false;
    L328:
        if (r128 >= r07) goto L386;
        C0325d r411 = (C0325d) r33.get(r128);
        int r55 = r411.f3736b;
        if (r55 < 0) goto L385;
        if (r55 >= r810.length()) goto L385;
        int r66 = r411.f3737c;
        if (r66 <= r55) goto L385;
        if (r66 > r810.length()) goto L385;
        B r56 = (B) r411.f3735a;
        X0.a r67 = r56.f3680i;
        int r910 = r411.f3736b;
        int r413 = r411.f3737c;
        if (r67 == null) goto L341;
        r810.setSpan(new P0.a(0, r67.f7256a), r910, r413, 33);
    L341:
        X0.n r68 = r56.f3673a;
        I2.b.R(r810, r68.b(), r910, r413);
        AbstractC1288p r107 = r68.d();
        float r69 = r68.a();
        if (r107 != null) goto L344;
    L347:
        X0.j r610 = r56.f3683m;
        if (r610 == null) goto L360;
        int r611 = r610.f7276a;
        if ((r611 | 1) != r611) goto L353;
        boolean r1112 = true;
    L355:
        if ((r611 | 2) != r611) goto L357;
        boolean r612 = true;
    L358:
        r810.setSpan(new P0.k(r1112, r612), r910, r413, 33);
        goto L360
    L357:
        r612 = false;
        goto L358
    L353:
        r1112 = false;
    L360:
        I2.b.S(r810, r56.f3674b, r72, r910, r413);
        String r613 = r56.g;
        if (r613 == null) goto L363;
        P0.b r108 = new P0.b(r613, 0);
        int r614 = 33;
        r810.setSpan(r108, r910, r413, 33);
    L364:
        X0.o r109 = r56.j;
        if (r109 == null) goto L367;
        r810.setSpan(new ScaleXSpan(r109.f7282a), r910, r413, r614);
        r810.setSpan(new P0.a(1, r109.f7283b), r910, r413, r614);
    L367:
        I2.b.T(r810, r56.f3681k, r910, r413);
        long r139 = r56.f3682l;
        if (r139 == 16) goto L370;
        r810.setSpan(new BackgroundColorSpan(M.D(r139)), r910, r413, 33);
    L370:
        Q r615 = r56.f3684n;
        if (r615 == null) goto L376;
        int r1113 = M.D(r615.f13019a);
        long r1310 = r615.f13020b;
        float r129 = C1243c.d(r1310);
        float r1311 = C1243c.e(r1310);
        float r616 = r615.f13021c;
        if (r616 != 0.0f) goto L375;
        r616 = Float.MIN_VALUE;
    L375:
        P0.j r1010 = new P0.j(r1113, r129, r1311, r616);
        int r617 = 33;
        r810.setSpan(r1010, r910, r413, 33);
    L377:
        AbstractC1390e r1011 = r56.f3686p;
        if (r1011 == null) goto L380;
        r810.setSpan(new W0.a(r1011), r910, r413, r617);
    L380:
        long r414 = r56.f3679h;
        if (Y0.n.a(m.b(r414), 4294967296L) == false) goto L383;
    L384:
        r220 = true;
        goto L385
    L383:
        if (Y0.n.a(m.b(r414), 8589934592L) == false) goto L385;
    L376:
        r617 = 33;
        goto L377
    L363:
        r614 = 33;
        goto L364
    L344:
        if ((r107 instanceof U) == false) goto L346;
        I2.b.R(r810, ((U) r107).f13033a, r910, r413);
        goto L347
    L346:
        r810.setSpan(new W0.b((P) r107, r69), r910, r413, 33);
    L385:
        r128 = r128 + 1;
        goto L328
    L386:
        if (r220 == false) goto L412;
        int r08 = r33.size();
        int r130 = 0;
    L388:
        if (r130 >= r08) goto L412;
        C0325d r221 = (C0325d) r33.get(r130);
        int r415 = r221.f3736b;
        B r57 = (B) r221.f3735a;
        if (r415 < 0) goto L408;
        if (r415 >= r810.length()) goto L408;
        int r222 = r221.f3737c;
        if (r222 <= r415) goto L408;
        if (r222 <= r810.length()) goto L398;
        int r223 = 1;
    L410:
        r130 = r130 + r223;
        goto L388
    L398:
        long r58 = r57.f3679h;
        long r911 = m.b(r58);
        if (Y0.n.a(r911, 4294967296L) == false) goto L402;
        Object r912 = new P0.f(r72.Q(r58));
    L406:
        if (r912 == null) goto L408;
        r810.setSpan(r912, r415, r222, 33);
        goto L408
    L402:
        if (Y0.n.a(r911, 8589934592L) == false) goto L404;
        r912 = new P0.e(m.c(r58));
        goto L406
    L404:
        r912 = null;
    L408:
        r223 = 1;
    L412:
        if (r412.size() <= 0) goto L422;
        C0325d r09 = (C0325d) r412.get(0);
        if (r09.f3735a != null) goto L421;
        Object[] r010 = r810.getSpans(r09.f3736b, r09.f3737c, x.class);
        int r224 = r010.length;
        int r618 = 0;
    L416:
        if (r618 >= r224) goto L419;
        r810.removeSpan((x) r010[r618]);
        r618 = r618 + 1;
        goto L416
    L419:
        throw null;
    L421:
        throw new ClassCastException();
    L422:
        r02 = this;
        r89 = r810;
        goto L423
    L426:
        throw new NoSuchElementException("Array is empty.");
    L290:
        if (r03.isEmpty() == true) goto L327;
        B r59 = (B) ((C0325d) r03.get(0)).f3735a;
        if (r49 == null) goto L295;
        r59 = r49.c(r59);
    L295:
        r126.invoke(r59, Integer.valueOf(((C0325d) r03.get(0)).f3736b), Integer.valueOf(((C0325d) r03.get(0)).f3737c));
        goto L327
    L283:
        if (r125.f3677e != null) goto L286;
        r49 = null;
        goto L287
    L275:
        if (r125.f3676d != null) goto L280;
        if (r125.f3675c != null) goto L280;
        r48 = false;
    L234:
        if (K2.h.G(r52) == true) goto L254;
        if (K2.h.G(r137) == true) goto L254;
        long r913 = m.b(r52);
        if (Y0.n.a(r913, 4294967296L) == false) goto L242;
        float r510 = r72.Q(r52);
    L245:
        long r914 = m.b(r137);
        if (Y0.n.a(r914, 4294967296L) == false) goto L249;
        float r011 = r72.Q(r137);
    L252:
        r810.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(r510), (int) Math.ceil(r011)), 0, r810.length(), 33);
        goto L254
    L249:
        if (Y0.n.a(r914, 8589934592L) == false) goto L251;
        r011 = m.c(r137) * r214;
        goto L252
    L251:
        r011 = 0.0f;
        goto L252
    L242:
        if (Y0.n.a(r913, 8589934592L) == false) goto L244;
        r510 = m.c(r52) * r214;
        goto L245
    L244:
        r510 = 0.0f;
        goto L245
    L253:
        r412 = r63;
        goto L254
    L207:
        if (r810.length() != 0) goto L210;
    L213:
        int r1012 = r810.length() + 1;
    L214:
        int r20 = r1012;
        int r146 = r119.f7268b;
        if ((r146 & 1) <= 0) goto L219;
        boolean r21 = true;
    L221:
        if ((r146 & 16) <= 0) goto L223;
        boolean r225 = true;
    L224:
        r810.setSpan(new P0.h(r192, r20, r21, r225, r119.f7267a), 0, r810.length(), 33);
        goto L227
    L223:
        r225 = false;
        goto L224
    L219:
        r21 = false;
        goto L221
    L210:
        if (r810.length() == 0) goto L226;
        if (r810.charAt(K5.f.o0(r810)) == '\n') goto L213;
        r1012 = r810.length();
        goto L214
    L226:
        throw new NoSuchElementException("Char sequence is empty.");
    L197:
        if (r94.f3784f != null) goto L201;
        float r131 = I2.b.O(r94.f3781c, r214, r72);
        if (Float.isNaN(r131) == true) goto L227;
        r810.setSpan(new P0.g(r131), 0, r810.length(), 33);
    L193:
        r111 = false;
        goto L194
    L184:
        r810 = new SpannableString(r88);
        goto L186
    L166:
        if (I1.j.c() == false) goto L171;
        w r811 = r47.f3718c;
        if (r811 == null) goto L170;
        u r812 = r811.f3793b;
    L170:
        CharSequence r813 = I1.j.a().f(0, r18.length(), 0, r18);
        l.d(r813);
        r88 = r813;
        goto L173
    L162:
        r33 = r41;
    L145:
        if (r212 == false) goto L147;
    L146:
        long r282 = r86;
        if (r32 == false) goto L150;
        long r332 = r6;
    L151:
        if (r45 == false) goto L153;
        X0.a r30 = r15;
    L154:
        r16 = new B(0, 0, null, null, null, null, null, r282, r30, null, null, r332, null, null, 63103);
        goto L155
    L153:
        r30 = null;
        goto L154
    L150:
        r332 = r102;
        goto L151
    L147:
        r86 = m.f7365c;
        goto L146
    L137:
        if (Float.compare(r15.f7256a, 0.0f) == 0) goto L140;
        r45 = true;
        goto L141
    L131:
        if (C1292u.c(r6, C1292u.f13070f) == true) goto L133;
        r32 = true;
        goto L134
    L122:
        if (Y0.n.a(m.b(r86), 4294967296L) == false) goto L127;
        if (m.c(r86) == 0.0f) goto L127;
        r212 = true;
    L118:
        if (Y0.n.a(m.b(r86), 8589934592L) == false) goto L120;
        r10.setLetterSpacing(m.c(r86));
        goto L120
    L106:
        if (r29.equals(X0.o.f7281c) == true) goto L108;
        r10.setTextScaleX(r10.getTextScaleX() * r29.f7282a);
        r10.setTextSkewX(r10.getTextSkewX() + r29.f7283b);
        goto L108
    L101:
        if (r28.equals("") == true) goto L103;
        r10.setFontFeatureSettings(r28);
    L70:
        r14 = true;
        goto L71
    L62:
        if (Y0.n.a(r135, 8589934592L) == false) goto L64;
        r10.setTextSize(m.c(r8) * r10.getTextSize());
        goto L64
    L47:
        if (r117 != 2) goto L49;
        boolean r1312 = true;
    L50:
        if (r1312 == false) goto L52;
        r10.getFlags();
        r10.setHinting(1);
        goto L58
    L52:
        if (r117 != 3) goto L54;
        boolean r1114 = true;
    L55:
        if (r1114 == false) goto L57;
        r10.getFlags();
        r10.setHinting(0);
        goto L58
    L57:
        r10.getFlags();
        goto L58
    L54:
        r1114 = false;
        goto L55
    L49:
        r1312 = false;
        goto L50
    L44:
        r134 = false;
        goto L45
    L40:
        r133 = r10.getFlags() & (-129);
        goto L41
    L13:
        if (k.a(r122, 5) == false) goto L16;
    L14:
        r123 = 3;
        goto L34
    L16:
        if (k.a(r122, 1) == false) goto L19;
        r123 = 0;
        goto L34
    L19:
        if (k.a(r122, 2) == false) goto L22;
        r123 = 1;
        goto L34
    L22:
        if (k.a(r122, 3) == false) goto L24;
        boolean r1210 = true;
    L25:
        if (r1210 == false) goto L428;
        if (r132 == null) goto L29;
        Locale r1211 = r132.c().f6860a;
        if (r1211 == null) goto L29;
    L30:
        int r1212 = TextUtils.getLayoutDirectionFromLocale(r1211);
        if (r1212 == 0) goto L11;
        if (r1212 == 1) goto L14;
    L29:
        r1211 = Locale.getDefault();
        goto L30
    L428:
        throw new IllegalStateException("Invalid TextDirection.");
    L24:
        r1210 = k.a(r122, Integer.MIN_VALUE);
        goto L25
    L6:
        if (I1.j.c() == false) goto L8;
        r12 = r114.q();
        r114.f898b = r12;
        goto L9
    L8:
        r12 = i.f6992a;
        goto L9
    }

    @Override // M0.r
    public final float a() {
        n r02 = this.f6978n;
        if (Float.isNaN(r02.f4088e) == false) goto L29;
        TextPaint r12 = r02.f4085b;
        BreakIterator r22 = BreakIterator.getLineInstance(r12.getTextLocale());
        CharSequence r42 = r02.f4084a;
        r22.setText(new N0.k(r42, r42.length()));
        PriorityQueue r32 = new PriorityQueue(10, new t(3));
        int r52 = r22.next();
        int r7 = 0;
    L7:
        if (r52 == (-1)) goto L17;
        if (r32.size() >= 10) goto L11;
        r32.add(new C1507g(Integer.valueOf(r7), Integer.valueOf(r52)));
    L16:
        r7 = r52;
        r52 = r22.next();
        goto L7
    L11:
        C1507g r8 = (C1507g) r32.peek();
        if (r8 == null) goto L16;
        if ((((Number) r8.f14127b).intValue() - ((Number) r8.f14126a).intValue()) >= (r52 - r7)) goto L16;
        r32.poll();
        r32.add(new C1507g(Integer.valueOf(r7), Integer.valueOf(r52)));
        goto L16
    L17:
        Iterator r23 = r32.iterator();
        float r33 = 0.0f;
    L19:
        if (r23.hasNext() == false) goto L21;
        C1507g r53 = (C1507g) r23.next();
        r33 = Math.max(r33, Layout.getDesiredWidth(r42, ((Number) r53.f14126a).intValue(), ((Number) r53.f14127b).intValue(), r12));
        goto L19
    L21:
        r02.f4088e = r33;
        return r33;
    L29:
        return r02.f4088e;
    }

    @Override // M0.r
    public final boolean c() {
        O r02 = this.f6979o;
        if (r02 == null) goto L5;
        boolean r03 = r02.D();
    L6:
        if (r03 == false) goto L8;
    L18:
        return true;
    L8:
        if (this.f6980p == true) goto L20;
        w r04 = this.f6971b.f3718c;
        C2.f r05 = h.f6991a;
        C2.f r06 = h.f6991a;
        Q0 r22 = (Q0) r06.f898b;
        if (r22 != null) goto L17;
        if (I1.j.c() == false) goto L15;
        r22 = r06.q();
        r06.f898b = r22;
        goto L17
    L15:
        r22 = i.f6992a;
    L17:
        if (((Boolean) r22.getValue()).booleanValue() == true) goto L18;
        return false;
    L20:
        return false;
    L5:
        r03 = false;
        goto L6
    }

    @Override // M0.r
    public final float j() {
        return this.f6978n.b();
    }
}
