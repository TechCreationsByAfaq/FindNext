package androidx.compose.ui.focus;

import A.e0;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.F;
import D0.InterfaceC0131m;
import D0.Y;
import D0.r0;
import E0.C0206p;
import E0.C0211s;
import E0.C0213t;
import E0.C0221x;
import E0.r;
import I0.f;
import K.K;
import P.C0441x0;
import U.d;
import Y0.k;
import android.view.KeyEvent;
import e0.AbstractC1005p;
import e0.InterfaceC1006q;
import j0.AbstractC1215d;
import j0.C1213b;
import j0.C1216e;
import j0.C1217f;
import j0.C1221j;
import j0.C1222k;
import j0.InterfaceC1218g;
import j0.n;
import java.util.ArrayList;
import k0.C1244d;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import r.AbstractC1588F;
import r.C1612u;
import u.AbstractC1756i;
import v0.c;

/* loaded from: classes.dex */
public final class b implements InterfaceC1218g {

    /* renamed from: a, reason: collision with root package name */
    public final C0211s f9062a;

    /* renamed from: b, reason: collision with root package name */
    public final r f9063b;

    /* renamed from: c, reason: collision with root package name */
    public final C0206p f9064c;

    /* renamed from: d, reason: collision with root package name */
    public final C0206p f9065d;

    /* renamed from: e, reason: collision with root package name */
    public final C0213t f9066e;

    /* renamed from: f, reason: collision with root package name */
    public final j0.r f9067f;
    public final C1216e g;

    /* renamed from: h, reason: collision with root package name */
    public final K f9068h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC1006q f9069i;
    public C1612u j;

    public b(r r9, C0211s r10, r r11, C0206p r12, C0206p r13, C0213t r14) {
        this.f9062a = r10;
        this.f9063b = r11;
        this.f9064c = r12;
        this.f9065d = r13;
        this.f9066e = r14;
        this.f9067f = new j0.r();
        int r15 = 0;
        this.g = new C1216e(r9, new C0206p(r15, this, b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 7));
        this.f9068h = new K(4);
        this.f9069i = S0.r.d(new FocusPropertiesElement(new C1222k()), new FocusOwnerImpl$modifier$2(this));
    }

    public final boolean a(int r52, boolean r6, boolean r7) {
        K r02 = this.f9068h;
        C1217f r12 = C1217f.f12634c;
    L6:
        th = move-exception;
        K.b(r02);
        throw th;
    L4:
        if (r02.f3186b == false) goto L8;
        K.a(r02);     // Catch: Throwable -> L6
    L8:
        r02.f3186b = true;     // Catch: Throwable -> L6
        ((d) r02.f3188d).b(r12);     // Catch: Throwable -> L6
        j0.r r13 = this.f9067f;
        if (r6 == true) goto L19;
        int r53 = AbstractC1756i.e(AbstractC1215d.u(r13, r52));     // Catch: Throwable -> L6
        if (r53 != 1) goto L14;
    L18:
        boolean r54 = false;
    L20:
        K.b(r02);
        if (r54 == false) goto L24;
        if (r7 == false) goto L24;
        this.f9064c.invoke();
    L24:
        return r54;
    L14:
        if (r53 == 2) goto L18;
        if (r53 == 3) goto L18;
    L19:
        r54 = AbstractC1215d.e(r13, r6);     // Catch: Throwable -> L6
        goto L20
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r0v20, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v92 */
    /* JADX WARN: Type inference failed for: r0v93 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v36, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v44, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52, types: [U.d] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55, types: [U.d] */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35, types: [e0.p] */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [U.d] */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38, types: [U.d] */
    /* JADX WARN: Type inference failed for: r9v84 */
    /* JADX WARN: Type inference failed for: r9v85 */
    /* JADX WARN: Type inference failed for: r9v86 */
    /* JADX WARN: Type inference failed for: r9v87 */
    /* JADX WARN: Type inference failed for: r9v88 */
    /* JADX WARN: Type inference failed for: r9v89 */
    public final boolean b(KeyEvent r42, B5.a r43) {
        if (this.g.a() == false) goto L6;
        System.out.println("FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
        return false;
    L6:
        long r44 = c.O(r42);
        int r22 = c.U(r42);
        int r8 = 3;
        if (u4.c.o(r22, 2) == false) goto L70;
        C1612u r23 = this.j;
        if (r23 != null) goto L11;
        r23 = new C1612u(3);
        this.j = r23;
    L11:
        C1612u r6 = r23;
        int r24 = ((int) (r44 ^ (r44 >>> 32))) * (-862048943);
        int r25 = r24 ^ (r24 << 16);
        int r10 = r25 >>> 7;
        int r11 = r25 & 127;
        int r26 = r6.f15068c;
        int r27 = r10 & r26;
        int r28 = 0;
    L12:
        long[] r7 = r6.f15066a;
        int r29 = r27 >> 3;
        int r32 = (r27 & 7) << 3;
        long r12 = (r7[r29] >>> r32) | ((r7[r29 + 1] << (64 - r32)) & ((-r32) >> 63));
        int r72 = r10;
        long r9 = r11;
        long r14 = r12 ^ (r9 * 72340172838076673L);
        long r142 = ((r14 - 72340172838076673L) & (~r14)) & (-9187201950435737472L);
    L14:
        if (r142 == 0) goto L20;
        int r292 = (r27 + (Long.numberOfTrailingZeros(r142) >> 3)) & r26;
        if (r6.f15067b[r292] == r44) goto L17;
        r142 = r142 & (r142 - 1);
        goto L14
    L17:
        long r37 = r44;
    L66:
        r6.f15067b[r292] = r37;
    L67:
        b r13 = this;
    L93:
        j0.r r02 = r13.f9067f;
        j0.r r210 = AbstractC1215d.g(r02);
        if (r210 == null) goto L113;
        AbstractC1005p r73 = r210.f11168a;
        if (r73.f11180r == true) goto L98;
        D5.b.P("visitLocalDescendants called on an unattached node");
        throw null;
    L98:
        if ((r73.f11171d & 9216) == 0) goto L108;
        AbstractC1005p r74 = r73.f11173f;
        AbstractC1005p r82 = null;
    L100:
        if (r74 == null) goto L109;
        int r92 = r74.f11170c;
        if ((r92 & 9216) == 0) goto L107;
        if ((r92 & 1024) != 0) goto L109;
        r82 = r74;
    L107:
        r74 = r74.f11173f;
    L109:
        if (r82 == null) goto L113;
    L211:
        if (r82 == null) goto L338;
        AbstractC1005p r03 = r82.f11168a;
        if (r03.f11180r == false) goto L340;
        AbstractC1005p r04 = r03.f11172e;
        F r211 = AbstractC0124f.v(r82);
        ArrayList r62 = null;
    L215:
        if (r211 == null) goto L257;
        if ((((AbstractC1005p) r211.f1052B.f1205f).f11171d & 8192) == 0) goto L251;
    L218:
        if (r04 == null) goto L251;
        if ((r04.f11170c & 8192) == 0) goto L250;
        AbstractC1005p r75 = r04;
        d r93 = null;
    L222:
        if (r75 == null) goto L250;
        if ((r75 instanceof v0.d) == true) goto L225;
        if ((r75.f11170c & 8192) == 0) goto L249;
        if ((r75 instanceof AbstractC0132n) == false) goto L249;
        AbstractC1005p r112 = ((AbstractC0132n) r75).f1296t;
        d r102 = r93;
        int r94 = 0;
    L233:
        if (r112 == null) goto L246;
        if ((r112.f11170c & 8192) == 0) goto L244;
        r94 = r94 + 1;
        if (r94 != 1) goto L239;
        r75 = r112;
        goto L244
    L239:
        if (r102 != null) goto L241;
        r102 = new d(new AbstractC1005p[16]);
    L241:
        if (r75 == null) goto L243;
        r102.b(r75);
        r75 = null;
    L243:
        r102.b(r112);
    L244:
        r112 = r112.f11173f;
        goto L233
    L246:
        if (r94 != 1) goto L248;
        r93 = r102;
        goto L222
    L248:
        r93 = r102;
    L249:
        r75 = AbstractC0124f.f(r93);
        goto L222
    L225:
        if (r62 != null) goto L227;
        r62 = new ArrayList();
    L227:
        r62.add(r75);
    L250:
        r04 = r04.f11172e;
    L251:
        r211 = r211.s();
        if (r211 == null) goto L256;
        Y r05 = r211.f1052B;
        if (r05 == null) goto L256;
        r04 = (r0) r05.f1204e;
    L256:
        r04 = null;
        goto L215
    L257:
        if (r62 == null) goto L267;
        int r06 = r62.size() - 1;
        if (r06 < 0) goto L267;
    L260:
        int r212 = r06 - 1;
        KeyEvent r76 = r42;
        if (((v0.d) r62.get(r06)).l(r76) == true) goto L262;
        if (r212 < 0) goto L268;
        r06 = r212;
    L268:
        AbstractC0132n r07 = r82.f11168a;
        ?? r213 = 0;
    L269:
        if (r07 == 0) goto L298;
        if ((r07 instanceof v0.d) == true) goto L273;
        if ((r07.f11170c & 8192) == 0) goto L296;
        if ((r07 instanceof AbstractC0132n) == false) goto L296;
        AbstractC1005p r103 = r07.f1296t;
        int r95 = 0;
        r07 = r07;
        r213 = r213;
    L281:
        if (r103 == null) goto L294;
        if ((r103.f11170c & 8192) == 0) goto L292;
        r95 = r95 + 1;
        r213 = r213;
        if (r95 != 1) goto L287;
        r07 = r103;
        goto L292
    L287:
        if (r213 != 0) goto L289;
        r213 = new d(new AbstractC1005p[16]);
    L289:
        if (r07 == 0) goto L291;
        r213.b(r07);
        r07 = 0;
    L291:
        r213.b(r103);
    L292:
        r103 = r103.f11173f;
        r07 = r07;
        r213 = r213;
        goto L281
    L294:
        if (r95 == 1) goto L269;
    L296:
        r07 = AbstractC0124f.f(r213);
        goto L269
    L273:
        if (((v0.d) r07).l(r76) == false) goto L296;
        return true;
    L298:
        if (((Boolean) r43.invoke()).booleanValue() == false) goto L301;
        return true;
    L301:
        boolean r08 = true;
        AbstractC0132n r214 = r82.f11168a;
        d r83 = null;
    L302:
        if (r214 == 0) goto L330;
        if ((r214 instanceof v0.d) == true) goto L306;
        if ((r214.f11170c & 8192) == 0) goto L329;
        if ((r214 instanceof AbstractC0132n) == false) goto L329;
        AbstractC1005p r09 = r214.f1296t;
        ?? r96 = r83;
        int r84 = 0;
        r214 = r214;
    L313:
        if (r09 == null) goto L325;
        if ((r09.f11170c & 8192) == 0) goto L324;
        r84 = r84 + 1;
        r96 = r96;
        if (r84 != 1) goto L319;
        r214 = r09;
        goto L324
    L319:
        if (r96 != 0) goto L321;
        r96 = new d(new AbstractC1005p[16]);
    L321:
        if (r214 == 0) goto L323;
        r96.b(r214);
        r214 = 0;
    L323:
        r96.b(r09);
    L324:
        r09 = r09.f11173f;
        r214 = r214;
        r96 = r96;
        goto L313
    L325:
        r08 = true;
        if (r84 != 1) goto L328;
        r83 = r96;
        goto L302
    L328:
        r83 = r96;
    L329:
        r214 = AbstractC0124f.f(r83);
        r08 = true;
        goto L302
    L306:
        if (((v0.d) r214).J(r76) == false) goto L329;
        return r08;
    L330:
        if (r62 == null) goto L464;
        int r010 = r62.size();
        int r85 = 0;
    L332:
        if (r85 >= r010) goto L465;
        if (((v0.d) r62.get(r85)).J(r76) == true) goto L335;
        r85 = r85 + 1;
        goto L332
    L335:
        return true;
    L465:
        return false;
    L464:
        return false;
    L262:
        return true;
    L267:
        r76 = r42;
        goto L268
    L340:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L338:
        return false;
    L108:
        r82 = null;
    L113:
        if (r210 == null) goto L163;
        AbstractC1005p r77 = r210.f11168a;
        if (r77.f11180r == false) goto L162;
        F r215 = AbstractC0124f.v(r210);
    L117:
        if (r215 == null) goto L157;
        if ((((AbstractC1005p) r215.f1052B.f1205f).f11171d & 8192) == 0) goto L151;
    L120:
        if (r77 == null) goto L151;
        if ((r77.f11170c & 8192) == 0) goto L150;
        d r97 = null;
        AbstractC0132n r86 = r77;
    L124:
        if (r86 == 0) goto L150;
        if ((r86 instanceof v0.d) == true) goto L158;
        if ((r86.f11170c & 8192) == 0) goto L149;
        if ((r86 instanceof AbstractC0132n) == false) goto L149;
        AbstractC1005p r113 = r86.f1296t;
        d r104 = r97;
        AbstractC1005p r98 = r86;
        int r87 = 0;
    L133:
        if (r113 == null) goto L146;
        if ((r113.f11170c & 8192) == 0) goto L144;
        r87 = r87 + 1;
        if (r87 != 1) goto L139;
        r98 = r113;
        goto L144
    L139:
        if (r104 != null) goto L141;
        r104 = new d(new AbstractC1005p[16]);
    L141:
        if (r98 == null) goto L143;
        r104.b(r98);
        r98 = null;
    L143:
        r104.b(r113);
    L144:
        r113 = r113.f11173f;
        goto L133
    L146:
        if (r87 == 1) goto L147;
        r97 = r104;
        goto L149
    L147:
        r86 = r98;
        r97 = r104;
    L149:
        r86 = AbstractC0124f.f(r97);
    L158:
        InterfaceC0131m r88 = (v0.d) r86;
        if (r88 == null) goto L163;
        r82 = ((AbstractC1005p) r88).f11168a;
    L150:
        r77 = r77.f11172e;
    L151:
        r215 = r215.s();
        if (r215 == null) goto L156;
        Y r78 = r215.f1052B;
        if (r78 == null) goto L156;
        r77 = (r0) r78.f1204e;
    L156:
        r77 = null;
        goto L117
    L157:
        r86 = 0;
        goto L158
    L162:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L163:
        AbstractC1005p r216 = r02.f11168a;
        if (r216.f11180r == false) goto L343;
        AbstractC1005p r217 = r216.f11172e;
        F r011 = AbstractC0124f.v(r02);
    L166:
        if (r011 == null) goto L206;
        if ((((AbstractC1005p) r011.f1052B.f1205f).f11171d & 8192) == 0) goto L200;
    L169:
        if (r217 == null) goto L200;
        if ((r217.f11170c & 8192) == 0) goto L199;
        AbstractC0132n r79 = r217;
        d r89 = null;
    L173:
        if (r79 == 0) goto L199;
        if ((r79 instanceof v0.d) == true) goto L207;
        if ((r79.f11170c & 8192) == 0) goto L198;
        if ((r79 instanceof AbstractC0132n) == false) goto L198;
        AbstractC1005p r105 = r79.f1296t;
        ?? r99 = r89;
        int r810 = 0;
        r79 = r79;
    L182:
        if (r105 == null) goto L195;
        if ((r105.f11170c & 8192) == 0) goto L193;
        r810 = r810 + 1;
        r99 = r99;
        if (r810 != 1) goto L188;
        r79 = r105;
        goto L193
    L188:
        if (r99 != 0) goto L190;
        r99 = new d(new AbstractC1005p[16]);
    L190:
        if (r79 == 0) goto L192;
        r99.b(r79);
        r79 = 0;
    L192:
        r99.b(r105);
    L193:
        r105 = r105.f11173f;
        r79 = r79;
        r99 = r99;
        goto L182
    L195:
        if (r810 == 1) goto L196;
        r89 = r99;
        goto L198
    L196:
        r89 = r99;
    L198:
        r79 = AbstractC0124f.f(r89);
    L207:
        InterfaceC0131m r710 = (v0.d) r79;
        if (r710 == null) goto L210;
        r82 = ((AbstractC1005p) r710).f11168a;
        goto L211
    L210:
        r82 = null;
    L199:
        r217 = r217.f11172e;
    L200:
        r011 = r011.s();
        if (r011 == null) goto L205;
        Y r218 = r011.f1052B;
        if (r218 == null) goto L205;
        r217 = (r0) r218.f1204e;
    L205:
        r217 = null;
        goto L166
    L206:
        r79 = 0;
        goto L207
    L343:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L20:
        if (((r12 & ((~r12) << 6)) & (-9187201950435737472L)) != 0) goto L21;
        r28 = r28 + 8;
        r27 = (r27 + r28) & r26;
        r10 = r72;
        r8 = 3;
        goto L12
    L21:
        int r219 = r6.b(r72);
        long r114 = 128;
        if (r6.f15070e == 0) goto L24;
    L25:
        r37 = r44;
        long r39 = r9;
        int r012 = r219;
    L61:
        r6.f15069d++;
        int r15 = r6.f15070e;
        long[] r220 = r6.f15066a;
        int r45 = r012 >> 3;
        long r711 = r220[r45];
        int r52 = (r012 & 7) << 3;
        if (((r711 >> r52) & 255) != 128) goto L64;
        int r910 = 1;
    L65:
        r6.f15070e = r15 - r910;
        int r16 = r6.f15068c;
        long r712 = (r711 & (~(255 << r52))) | (r39 << r52);
        r220[r45] = r712;
        r220[(((r012 - 7) & r16) + (r16 & 7)) >> 3] = r712;
        r292 = r012;
        goto L66
    L64:
        r910 = 0;
        goto L65
    L24:
        if (((r6.f15066a[r219 >> 3] >> ((r219 & 7) << r8)) & 255) == 254) goto L25;
        int r221 = r6.f15068c;
        if (r221 > 8) goto L29;
    L52:
        r37 = r44;
        r39 = r9;
        int r013 = AbstractC1588F.d(r6.f15068c);
        long[] r17 = r6.f15066a;
        long[] r222 = r6.f15067b;
        int r46 = r6.f15068c;
        r6.c(r013);
        long[] r014 = r6.f15066a;
        long[] r53 = r6.f15067b;
        int r811 = r6.f15068c;
        int r911 = 0;
    L53:
        if (r911 >= r46) goto L59;
        if (((r17[r911 >> 3] >> ((r911 & 7) << 3)) & 255) >= 128) goto L57;
        long r106 = r222[r911];
        int r122 = ((int) ((r106 >>> 32) ^ r106)) * (-862048943);
        int r123 = r122 ^ (r122 << 16);
        int r132 = r6.b(r123 >>> 7);
        long r143 = r123 & 127;
        int r124 = r132 >> 3;
        int r162 = (r132 & 7) << 3;
        int r21 = r46;
        long r33 = (r014[r124] & (~(255 << r162))) | (r143 << r162);
        r014[r124] = r33;
        r014[(((r132 - 7) & r811) + (r811 & 7)) >> 3] = r33;
        r53[r132] = r106;
    L58:
        r911 = r911 + 1;
        r46 = r21;
        goto L53
    L57:
        r21 = r46;
    L59:
        r012 = r6.b(r72);
        goto L61
    L29:
        if (Long.compare((r6.f15069d * 32) ^ Long.MIN_VALUE, (r221 * 25) ^ Long.MIN_VALUE) > 0) goto L52;
        long[] r223 = r6.f15066a;
        int r133 = r6.f15068c;
        long[] r144 = r6.f15067b;
        AbstractC1588F.a(r223, r133);
        int r34 = 0;
        int r36 = -1;
    L31:
        if (r34 == r133) goto L51;
        int r172 = r34 >> 3;
        int r224 = (r34 & 7) << 3;
        long r20 = (r223[r172] >> r224) & 255;
        if (r20 == r114) goto L34;
        if (r20 != 254) goto L37;
        long r202 = r144[r34];
        int r115 = ((int) (r202 ^ (r202 >>> 32))) * (-862048943);
        int r125 = (r115 ^ (r115 << 16)) >>> 7;
        int r203 = r6.b(r125);
        int r126 = r125 & r133;
        if ((((r203 - r126) & r133) / 8) != (((r34 - r126) & r133) / 8)) goto L42;
        r223[r172] = (r223[r172] & (~(255 << r224))) | ((r11 & 127) << r224);
        r223[r223.length - 1] = (r223[0] & 72057594037927935L) | Long.MIN_VALUE;
        r34 = r34 + 1;
    L41:
        r114 = 128;
        goto L31
    L42:
        int r18 = r34;
        int r015 = r203 >> 3;
        long r342 = r223[r015];
        int r812 = (r203 & 7) << 3;
        if (((r342 >> r812) & 255) != 128) goto L45;
        long r372 = r44;
        r223[r015] = (r342 & (~(255 << r812))) | ((r11 & 127) << r812);
        r223[r172] = (r223[r172] & (~(255 << r224))) | (128 << r224);
        r144[r203] = r144[r18];
        r144[r18] = 0;
        int r35 = r18;
        r36 = r35;
        long r392 = r9;
    L50:
        r223[r223.length - 1] = (r223[0] & 72057594037927935L) | Long.MIN_VALUE;
        r34 = r35 + 1;
        r44 = r372;
        r9 = r392;
        goto L41
    L45:
        r372 = r44;
        r392 = r9;
        r223[r015] = ((r11 & 127) << r812) | (r342 & (~(255 << r812)));
        int r38 = r36;
        if (r38 != (-1)) goto L48;
        r36 = AbstractC1588F.b(r223, r18 + 1, r133);
    L49:
        r144[r36] = r144[r203];
        r144[r203] = r144[r18];
        r144[r18] = r144[r36];
        r35 = r18 - 1;
        goto L50
    L48:
        r36 = r38;
        goto L49
    L37:
        r34 = r34 + 1;
        goto L31
    L34:
        r36 = r34;
        r34 = r34 + 1;
        goto L31
    L51:
        r37 = r44;
        r39 = r9;
        r6.f15070e = AbstractC1588F.c(r6.f15068c) - r6.f15069d;
        goto L59
    L70:
        if (u4.c.o(r22, 1) == false) goto L67;
        r13 = this;
        C1612u r225 = r13.j;
        if (r225 != null) goto L74;
        return false;
    L74:
        if (r225.a(r44) != true) goto L463;
        C1612u r016 = r13.j;
        if (r016 == null) goto L93;
        int r226 = ((int) ((r44 >>> 32) ^ r44)) * (-862048943);
        int r227 = r226 ^ (r226 << 16);
        int r63 = r227 & 127;
        int r713 = r016.f15068c;
        int r228 = (r227 >>> 7) & r713;
        int r813 = 0;
    L78:
        long[] r912 = r016.f15066a;
        int r107 = r228 >> 3;
        int r116 = (r228 & 7) << 3;
        long r913 = ((r912[r107 + 1] << (64 - r116)) & ((-r116) >> 63)) | (r912[r107] >>> r116);
        long r117 = (r63 * 72340172838076673L) ^ r913;
        long r118 = ((~r117) & (r117 - 72340172838076673L)) & (-9187201950435737472L);
    L80:
        if (r118 == 0) goto L86;
        int r134 = ((Long.numberOfTrailingZeros(r118) >> 3) + r228) & r713;
        if (r016.f15067b[r134] == r44) goto L88;
        r118 = r118 & (r118 - 1);
    L88:
        if (r134 < 0) goto L93;
        r016.f15069d--;
        long[] r229 = r016.f15066a;
        int r017 = r016.f15068c;
        int r47 = r134 >> 3;
        int r54 = (r134 & 7) << 3;
        long r55 = (r229[r47] & (~(255 << r54))) | (254 << r54);
        r229[r47] = r55;
        r229[(((r134 - 7) & r017) + (r017 & 7)) >> 3] = r55;
        goto L93
    L86:
        if (((r913 & ((~r913) << 6)) & (-9187201950435737472L)) != 0) goto L87;
        r813 = r813 + 8;
        r228 = (r228 + r813) & r713;
        goto L78
    L87:
        r134 = -1;
        goto L88
    L463:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [B5.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8, types: [B5.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [U.d] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [U.d] */
    public final Boolean c(int r19, C1244d r20, B5.c r21) {
        j0.r r42 = this.f9067f;
        j0.r r52 = AbstractC1215d.g(r42);
        C0213t r6 = this.f9066e;
        int r9 = 4;
        if (r52 == null) goto L61;
        k r16 = (k) r6.get();
        C1221j r15 = r52.u0();
        if (C1213b.a(r19, 1) == false) goto L8;
        n r152 = r15.f12643b;
    L52:
        if (l.c(r152, n.f12653c) == false) goto L55;
        return null;
    L55:
        j0.r r11 = null;
        if (l.c(r152, n.f12652b) == false) goto L58;
    L62:
        k r62 = (k) r6.get();
        e0 r12 = new e0(r52, this, r21);
        if (C1213b.a(r19, 1) == false) goto L65;
        boolean r32 = true;
    L66:
        if (r32 == false) goto L77;
        if (C1213b.a(r19, 1) == false) goto L71;
        boolean r13 = AbstractC1215d.k(r42, r12);
    L181:
        return Boolean.valueOf(r13);
    L71:
        if (C1213b.a(r19, 2) == false) goto L75;
        r13 = AbstractC1215d.a(r42, r12);
        goto L181
    L75:
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    L77:
        if (C1213b.a(r19, 3) == false) goto L79;
        boolean r33 = true;
    L80:
        if (r33 == false) goto L82;
        boolean r34 = true;
    L83:
        if (r34 == false) goto L85;
        boolean r35 = true;
    L86:
        if (r35 == false) goto L89;
        return AbstractC1215d.L(r19, r12, r42, r20);
    L89:
        if (C1213b.a(r19, 7) == false) goto L101;
        int r14 = r62.ordinal();
        if (r14 == 0) goto L96;
        if (r14 != 1) goto L95;
        r9 = 3;
        goto L96
    L95:
        throw new f();
    L96:
        j0.r r17 = AbstractC1215d.g(r42);
        if (r17 == null) goto L184;
        return AbstractC1215d.L(r9, r12, r17, r20);
    L184:
        return r11;
    L101:
        if (C1213b.a(r19, 8) == false) goto L158;
        j0.r r18 = AbstractC1215d.g(r42);
        boolean r22 = false;
        if (r18 == null) goto L149;
        AbstractC1005p r36 = r18.f11168a;
        if (r36.f11180r == false) goto L148;
        AbstractC1005p r37 = r36.f11172e;
        F r110 = AbstractC0124f.v(r18);
    L107:
        if (r110 == null) goto L149;
        if ((((AbstractC1005p) r110.f1052B.f1205f).f11171d & 1024) == 0) goto L141;
    L110:
        if (r37 == null) goto L141;
        if ((r37.f11170c & 1024) == 0) goto L140;
        AbstractC1005p r53 = r37;
        ?? r63 = r11;
    L114:
        if (r53 == null) goto L140;
        if ((r53 instanceof j0.r) == true) goto L117;
        if ((r53.f11170c & 1024) == 0) goto L139;
        if ((r53 instanceof AbstractC0132n) == false) goto L139;
        AbstractC1005p r7 = ((AbstractC0132n) r53).f1296t;
        int r8 = 0;
        r63 = r63;
    L125:
        if (r7 == null) goto L137;
        if ((r7.f11170c & 1024) == 0) goto L136;
        r8 = r8 + 1;
        r63 = r63;
        if (r8 != 1) goto L131;
        r53 = r7;
        goto L136
    L131:
        if (r63 != 0) goto L133;
        r63 = new d(new AbstractC1005p[16]);
    L133:
        if (r53 == null) goto L135;
        r63.b(r53);
        r53 = r11;
    L135:
        r63.b(r7);
    L136:
        r7 = r7.f11173f;
        r63 = r63;
        goto L125
    L137:
        if (r8 == 1) goto L114;
    L139:
        r53 = AbstractC0124f.f(r63);
        goto L114
    L117:
        j0.r r54 = (j0.r) r53;
        if (r54.u0().f12642a == false) goto L139;
        j0.r r153 = r54;
    L150:
        if (r153 == null) goto L156;
        if (r153.equals(r42) == true) goto L156;
        r22 = ((Boolean) r12.invoke(r153)).booleanValue();
    L156:
        return Boolean.valueOf(r22);
    L140:
        r37 = r37.f11172e;
    L141:
        r110 = r110.s();
        if (r110 == null) goto L146;
        Y r38 = r110.f1052B;
        if (r38 == null) goto L146;
        r37 = (r0) r38.f1204e;
    L146:
        r37 = r11;
        goto L107
    L148:
        throw new IllegalStateException("visitAncestors called on an unattached node");
    L149:
        r153 = r11;
        goto L150
    L158:
        throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + C1213b.b(r19)).toString());
    L85:
        r35 = C1213b.a(r19, 6);
        goto L86
    L82:
        r34 = C1213b.a(r19, 5);
        goto L83
    L79:
        r33 = C1213b.a(r19, 4);
        goto L80
    L65:
        r32 = C1213b.a(r19, 2);
        goto L66
    L58:
        return Boolean.valueOf(r152.a(r21));
    L8:
        if (C1213b.a(r19, 2) == false) goto L11;
        r152 = r15.f12644c;
        goto L52
    L11:
        if (C1213b.a(r19, 5) == false) goto L14;
        r152 = r15.f12645d;
        goto L52
    L14:
        if (C1213b.a(r19, 6) == false) goto L17;
        r152 = r15.f12646e;
        goto L52
    L17:
        if (C1213b.a(r19, 3) == false) goto L32;
        int r112 = r16.ordinal();
        if (r112 == 0) goto L24;
        if (r112 != 1) goto L23;
        n r113 = r15.f12649i;
    L26:
        if (r113 != n.f12652b) goto L28;
        r113 = null;
    L28:
        if (r113 != null) goto L30;
        r152 = r15.f12647f;
    L30:
        r152 = r113;
        goto L52
    L23:
        throw new f();
    L24:
        r113 = r15.f12648h;
        goto L26
    L32:
        if (C1213b.a(r19, 4) == false) goto L46;
        int r114 = r16.ordinal();
        if (r114 == 0) goto L39;
        if (r114 != 1) goto L38;
        r113 = r15.f12648h;
    L41:
        if (r113 != n.f12652b) goto L43;
        r113 = null;
    L43:
        if (r113 != null) goto L30;
        r152 = r15.g;
        goto L52
    L38:
        throw new f();
    L39:
        r113 = r15.f12649i;
        goto L41
    L46:
        if (C1213b.a(r19, 7) == false) goto L49;
        r152 = (n) r15.j.invoke(new C1213b(r19));
        goto L52
    L49:
        if (C1213b.a(r19, 8) == false) goto L60;
        r152 = (n) r15.f12650k.invoke(new C1213b(r19));
        goto L52
    L60:
        throw new IllegalStateException("invalid FocusDirection");
    L61:
        r11 = null;
        r52 = null;
        goto L62
    }

    public final boolean d(int r6) {
        x r02 = new x();
        r02.f12981a = Boolean.FALSE;
        Boolean r12 = c(r6, (C1244d) this.f9065d.invoke(), new C0441x0(r02, r6, 2));
        if (r12 != null) goto L5;
    L28:
        return false;
    L5:
        if (r02.f12981a == null) goto L28;
        Boolean r32 = Boolean.TRUE;
        if (r12.equals(r32) == false) goto L13;
        if (l.c(r02.f12981a, r32) == false) goto L13;
        return true;
    L13:
        if (C1213b.a(r6, 1) == false) goto L15;
        boolean r03 = true;
    L16:
        if (r03 == false) goto L27;
        if (a(r6, false, false) == false) goto L29;
        Boolean r62 = c(r6, null, new C0221x(r6, 1));
        if (r62 == null) goto L22;
        boolean r63 = r62.booleanValue();
    L23:
        if (r63 == true) goto L25;
        return false;
    L25:
        return true;
    L22:
        r63 = false;
        goto L23
    L29:
        return false;
    L27:
        return ((Boolean) this.f9063b.invoke(new C1213b(r6))).booleanValue();
    L15:
        r03 = C1213b.a(r6, 2);
        goto L16
    }
}
