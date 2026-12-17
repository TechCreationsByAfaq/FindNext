package E0;

import D0.AbstractC0124f;
import D0.AbstractC0132n;
import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import c.C0741G;
import com.findnext.app.MainActivity;
import e0.AbstractC1005p;
import j0.AbstractC1215d;
import j0.C1216e;
import j0.InterfaceC1214c;
import j0.InterfaceC1223l;
import o5.C1514n;
import r.C1585C;

/* renamed from: E0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0206p extends kotlin.jvm.internal.j implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2109a;

    public /* synthetic */ C0206p(int r8, Object r9, Class r10, String r11, String r12, int r13, int r14) {
        this.f2109a = r14;
        super(r8, r13, r10, r9, r11, r12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B5.a
    public final Object invoke() {
        switch(this.f2109a) {
            case 0: goto L279;
            case 1: goto L272;
            case 2: goto L271;
            case 3: goto L268;
            case 4: goto L266;
            case 5: goto L264;
            case 6: goto L9;
            default: goto L4;
        };
    L4:
        androidx.compose.ui.focus.b r12 = (androidx.compose.ui.focus.b) this.receiver;
        if (r12.f9067f.v0() != j0.q.f12658c) goto L8;
        r12.f9064c.invoke();
    L8:
        return C1514n.f14137a;
    L9:
        C1216e r13 = (C1216e) this.receiver;
        C1585C r22 = r13.f12631e;
        Object[] r32 = r22.f14997b;
        long[] r42 = r22.f14996a;
        int r52 = r42.length - 2;
        char r132 = 7;
        long r15 = -9187201950435737472L;
        C1585C r6 = r13.f12629c;
        int r14 = 8;
        if (r52 < 0) goto L104;
        int r7 = 0;
    L12:
        long r9 = r42[r7];
        if (((((~r9) << r132) & r9) & r15) == r15) goto L101;
        int r11 = 8 - ((~(r7 - r52)) >>> 31);
        int r122 = 0;
    L15:
        if (r122 >= r11) goto L98;
        if ((r9 & 255) >= 128) goto L96;
        AbstractC1005p r152 = (AbstractC1005p) ((InterfaceC1223l) r32[(r7 << 3) + r122]);
        AbstractC1005p r133 = r152.f11168a;
        if (r133.f11180r == false) goto L94;
        U.d r142 = null;
    L21:
        if (r133 == null) goto L48;
        Object[] r26 = r32;
        if ((r133 instanceof j0.r) == false) goto L27;
        r6.a((j0.r) r133);
    L25:
        long[] r27 = r42;
    L47:
        r133 = AbstractC0124f.f(r142);
    L46:
        r32 = r26;
        r42 = r27;
        goto L21
    L27:
        if ((r133.f11170c & 1024) == 0) goto L25;
        if ((r133 instanceof AbstractC0132n) == false) goto L25;
        AbstractC1005p r33 = ((AbstractC0132n) r133).f1296t;
        r27 = r42;
        int r43 = 0;
    L31:
        if (r33 == null) goto L45;
        if ((r33.f11170c & 1024) == 0) goto L43;
        r43 = r43 + 1;
        if (r43 != 1) goto L37;
        r133 = r33;
        goto L43
    L37:
        if (r142 != null) goto L39;
        int r28 = r43;
        r142 = new U.d(new AbstractC1005p[16]);
    L40:
        if (r133 == null) goto L42;
        r142.b(r133);
        r133 = null;
    L42:
        r142.b(r33);
        r43 = r28;
        goto L43
    L39:
        r28 = r43;
    L43:
        r33 = r33.f11173f;
        goto L31
    L45:
        if (r43 != 1) goto L47;
    L48:
        Object[] r262 = r32;
        long[] r272 = r42;
        AbstractC1005p r02 = r152.f11168a;
        if (r02.f11180r == false) goto L93;
        U.d r34 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r44 = r02.f11173f;
        if (r44 != null) goto L53;
        AbstractC0124f.b(r34, r02);
    L55:
        if (r34.m() == false) goto L95;
        AbstractC1005p r03 = (AbstractC1005p) r34.o(r34.f6956c - 1);
        if ((r03.f11171d & 1024) == 0) goto L58;
    L59:
        if (r03 == null) goto L55;
        if ((r03.f11170c & 1024) != 0) goto L62;
        r03 = r03.f11173f;
        r34 = r34;
        goto L59
    L62:
        U.d r45 = null;
    L63:
        if (r03 == null) goto L55;
        if ((r03 instanceof j0.r) == false) goto L69;
        r6.a((j0.r) r03);
    L67:
        U.d r282 = r34;
    L90:
        r03 = AbstractC0124f.f(r45);
    L89:
        r34 = r282;
        goto L63
    L69:
        if ((r03.f11170c & 1024) == 0) goto L67;
        if ((r03 instanceof AbstractC0132n) == false) goto L67;
        AbstractC1005p r134 = ((AbstractC0132n) r03).f1296t;
        int r143 = 0;
    L73:
        if (r134 == null) goto L87;
        if ((r134.f11170c & 1024) == 0) goto L85;
        r143 = r143 + 1;
        if (r143 != 1) goto L79;
        U.d r283 = r34;
        r03 = r134;
    L86:
        r134 = r134.f11173f;
        r34 = r283;
        goto L73
    L79:
        if (r45 != null) goto L81;
        r283 = r34;
        r45 = new U.d(new AbstractC1005p[16]);
    L82:
        if (r03 == null) goto L84;
        r45.b(r03);
        r03 = null;
    L84:
        r45.b(r134);
        goto L86
    L81:
        r283 = r34;
        goto L82
    L85:
        r283 = r34;
        goto L86
    L87:
        r282 = r34;
        if (r143 != 1) goto L90;
    L58:
        AbstractC0124f.b(r34, r03);
    L95:
        int r04 = 8;
    L97:
        r9 = r9 >> r04;
        r122 = r122 + 1;
        r14 = r04;
        r32 = r262;
        r42 = r272;
        goto L15
    L53:
        r34.b(r44);
        goto L55
    L93:
        throw new IllegalStateException("visitChildren called on an unattached node");
    L94:
        r262 = r32;
        r272 = r42;
        goto L95
    L96:
        r262 = r32;
        r272 = r42;
        r04 = r14;
        goto L97
    L98:
        Object[] r263 = r32;
        long[] r273 = r42;
        if (r11 != r14) goto L104;
    L102:
        if (r7 == r52) goto L104;
        r7 = r7 + 1;
        r32 = r263;
        r42 = r273;
        r132 = 7;
        r14 = 8;
        r15 = -9187201950435737472L;
        goto L12
    L101:
        r263 = r32;
        r273 = r42;
    L104:
        r22.b();
        C1585C r05 = r13.f12630d;
        Object[] r35 = r05.f14997b;
        long[] r46 = r05.f14996a;
        int r53 = r46.length - 2;
        C1585C r72 = r13.f12632f;
        if (r53 < 0) goto L226;
        int r92 = 0;
    L107:
        long r10 = r46[r92];
        if (((((~r10) << 7) & r10) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L223;
        int r144 = 8 - ((~(r92 - r53)) >>> 31);
        int r123 = 0;
    L110:
        if (r123 >= r144) goto L220;
        if ((r10 & 255) >= 128) goto L217;
        InterfaceC1214c r135 = (InterfaceC1214c) r35[(r92 << 3) + r123];
        AbstractC1005p r153 = (AbstractC1005p) r135;
        Object[] r264 = r35;
        AbstractC1005p r36 = r153.f11168a;
        long[] r274 = r46;
        boolean r47 = r36.f11180r;
        j0.q r37 = j0.q.f12658c;
        if (r47 == true) goto L116;
        r135.E(r37);
        C1585C r362 = r05;
        C1216e r342 = r13;
        C1585C r332 = r22;
    L219:
        r10 = r10 >> 8;
        r123 = r123 + 1;
        r35 = r264;
        r46 = r274;
        r22 = r332;
        r13 = r342;
        r05 = r362;
        goto L110
    L116:
        boolean r31 = false;
        AbstractC1005p r48 = r36;
        boolean r284 = true;
        j0.r r29 = null;
        U.d r30 = null;
    L117:
        if (r48 == null) goto L151;
        j0.q r322 = r37;
        if ((r48 instanceof j0.r) == false) goto L128;
        j0.r r49 = (j0.r) r48;
        if (r29 == null) goto L124;
        r31 = true;
    L124:
        if (r6.c(r49) == false) goto L126;
        r72.a(r49);
        r284 = false;
    L126:
        C1585C r363 = r05;
        C1216e r343 = r13;
        C1585C r333 = r22;
        r29 = r49;
    L150:
        r48 = AbstractC0124f.f(r30);
    L148:
        r37 = r322;
        r22 = r333;
        r13 = r343;
        r05 = r363;
        goto L117
    L128:
        if ((r48.f11170c & 1024) != 0) goto L130;
    L149:
        r363 = r05;
        r343 = r13;
        r333 = r22;
        goto L150
    L130:
        if ((r48 instanceof AbstractC0132n) == false) goto L149;
        AbstractC1005p r38 = ((AbstractC0132n) r48).f1296t;
        r333 = r22;
        int r23 = 0;
    L132:
        if (r38 == null) goto L146;
        C1216e r344 = r13;
        if ((r38.f11170c & 1024) == 0) goto L144;
        r23 = r23 + 1;
        if (r23 != 1) goto L138;
        C1585C r364 = r05;
        r48 = r38;
    L145:
        r38 = r38.f11173f;
        r13 = r344;
        r05 = r364;
        goto L132
    L138:
        if (r30 != null) goto L140;
        r364 = r05;
        int r352 = r23;
        U.d r16 = new U.d(new AbstractC1005p[16]);
    L141:
        if (r48 == null) goto L143;
        r16.b(r48);
        r48 = null;
    L143:
        r16.b(r38);
        r30 = r16;
        r23 = r352;
        goto L145
    L140:
        r364 = r05;
        r352 = r23;
        r16 = r30;
        goto L141
    L144:
        r364 = r05;
        goto L145
    L146:
        r363 = r05;
        r343 = r13;
        if (r23 != 1) goto L150;
    L151:
        r362 = r05;
        r342 = r13;
        r332 = r22;
        j0.q r323 = r37;
        AbstractC1005p r06 = r153.f11168a;
        if (r06.f11180r == false) goto L216;
        U.d r17 = new U.d(new AbstractC1005p[16]);
        AbstractC1005p r24 = r06.f11173f;
        if (r24 != null) goto L156;
        AbstractC0124f.b(r17, r06);
    L158:
        if (r17.m() == false) goto L206;
        AbstractC1005p r07 = (AbstractC1005p) r17.o(r17.f6956c - 1);
        if ((r07.f11171d & 1024) == 0) goto L161;
    L163:
        if (r07 == null) goto L204;
        if ((r07.f11170c & 1024) != 0) goto L166;
        r07 = r07.f11173f;
        r17 = r17;
        goto L163
    L166:
        U.d r25 = null;
    L167:
        if (r07 == null) goto L158;
        if ((r07 instanceof j0.r) == false) goto L179;
        j0.r r08 = (j0.r) r07;
        if (r29 == null) goto L174;
        r31 = true;
    L174:
        if (r6.c(r08) == false) goto L176;
        r72.a(r08);
        r284 = false;
    L176:
        r29 = r08;
    L177:
        U.d r172 = r17;
    L201:
        r07 = AbstractC0124f.f(r25);
    L200:
        r17 = r172;
        goto L167
    L179:
        if ((r07.f11170c & 1024) == 0) goto L177;
        if ((r07 instanceof AbstractC0132n) == false) goto L177;
        AbstractC1005p r39 = ((AbstractC0132n) r07).f1296t;
        int r410 = 0;
    L183:
        if (r39 == null) goto L198;
        if ((r39.f11170c & 1024) == 0) goto L196;
        r410 = r410 + 1;
        if (r410 != 1) goto L190;
        U.d r173 = r17;
        r07 = r39;
    L197:
        r39 = r39.f11173f;
        r17 = r173;
        goto L183
    L190:
        if (r25 != null) goto L192;
        r173 = r17;
        r25 = new U.d(new AbstractC1005p[16]);
    L193:
        if (r07 == null) goto L195;
        r25.b(r07);
        r07 = null;
    L195:
        r25.b(r39);
        goto L197
    L192:
        r173 = r17;
        goto L193
    L196:
        r173 = r17;
        goto L197
    L198:
        r172 = r17;
        if (r410 != 1) goto L201;
    L204:
        r17 = r17;
        goto L158
    L161:
        AbstractC0124f.b(r17, r07);
        goto L204
    L206:
        if (r284 == false) goto L219;
        if (r31 == false) goto L209;
        j0.q r09 = AbstractC1215d.o(r135);
    L213:
        r135.E(r09);
        goto L219
    L209:
        if (r29 == null) goto L211;
        j0.q r310 = r29.v0();
    L212:
        r09 = r310;
        goto L213
    L211:
        r310 = r323;
        goto L212
    L156:
        r17.b(r24);
        goto L158
    L216:
        throw new IllegalStateException("visitChildren called on an unattached node");
    L217:
        r362 = r05;
        r342 = r13;
        r332 = r22;
        r264 = r35;
        r274 = r46;
        goto L219
    L220:
        C1585C r365 = r05;
        C1216e r345 = r13;
        C1585C r334 = r22;
        Object[] r265 = r35;
        long[] r275 = r46;
        if (r144 != 8) goto L227;
    L224:
        if (r92 == r53) goto L227;
        r92 = r92 + 1;
        r35 = r265;
        r46 = r275;
        r22 = r334;
        r13 = r345;
        r05 = r365;
    L227:
        r365.b();
        Object[] r010 = r6.f14997b;
        long[] r18 = r6.f14996a;
        int r210 = r18.length - 2;
        if (r210 < 0) goto L250;
        int r311 = 0;
    L230:
        long r411 = r18[r311];
        if (((((~r411) << 7) & r411) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L248;
        int r145 = 8 - ((~(r311 - r210)) >>> 31);
        int r8 = 0;
    L233:
        if (r8 >= r145) goto L245;
        if ((r411 & 255) >= 128) goto L243;
        j0.r r93 = (j0.r) r010[(r311 << 3) + r8];
        if (r93.f11180r == false) goto L243;
        j0.q r136 = r93.v0();
        r93.y0();
        if (r136 == r93.v0()) goto L241;
    L242:
        AbstractC1215d.A(r93);
        goto L243
    L241:
        if (r72.c(r93) == true) goto L242;
    L243:
        r411 = r411 >> 8;
        r8 = r8 + 1;
        goto L233
    L245:
        if (r145 != 8) goto L250;
    L248:
        if (r311 == r210) goto L250;
        r311 = r311 + 1;
    L250:
        r6.b();
        r72.b();
        r345.f12628b.invoke();
        if (r334.g() == true) goto L253;
        D5.b.P("Unprocessed FocusProperties nodes");
        throw null;
    L253:
        if (r365.g() == true) goto L255;
        D5.b.P("Unprocessed FocusEvent nodes");
        throw null;
    L255:
        if (r6.g() == true) goto L257;
        D5.b.P("Unprocessed FocusTarget nodes");
        throw null;
    L257:
        return C1514n.f14137a;
    L223:
        r365 = r05;
        r345 = r13;
        r334 = r22;
        r265 = r35;
        r275 = r46;
        goto L224
    L226:
        r365 = r05;
        r345 = r13;
        r334 = r22;
        goto L227
    L264:
        ((C0741G) this.receiver).e();
        return C1514n.f14137a;
    L266:
        ((C0741G) this.receiver).e();
        return C1514n.f14137a;
    L268:
        ((MainActivity) this.receiver).finish();
        return C1514n.f14137a;
    L272:
        B r19 = (B) this.receiver;
        if (r19.isFocused() == false) goto L275;
    L276:
        r19.clearFocus();
    L278:
        return C1514n.f14137a;
    L275:
        if (r19.hasFocus() == false) goto L278;
    L279:
        View r110 = (View) this.receiver;
        int r211 = Build.VERSION.SDK_INT;
        if (r211 < 30) goto L283;
        H0.h.a(r110, 1);
    L283:
        if (r211 < 29) goto L349;
        ContentCaptureSession r212 = H0.g.a(r110);
        if (r212 != null) goto L288;
        return null;
    L288:
        return new H0.e(r212, r110);
    L349:
        return null;
    L271:
        return ((B) this.receiver).A();
    }
}
