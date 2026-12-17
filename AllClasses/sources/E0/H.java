package E0;

import A.AbstractC0028w;
import B0.InterfaceC0066p;
import D0.C0138u;
import M0.AbstractC0328g;
import M0.AbstractC0333l;
import M0.C0325d;
import M0.C0327f;
import M0.C0332k;
import a.AbstractC0552a;
import android.R;
import android.content.ClipDescription;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import d4.AbstractC0984a;
import i.AbstractC1162k;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import k0.C1244d;
import k0.C1246f;
import l0.AbstractC1295x;
import l0.C1292u;
import o5.C1514n;
import o5.InterfaceC1503c;
import p5.AbstractC1545k;
import p5.C1553s;
import r.AbstractC1586D;
import r.C1591I;
import r.C1608q;
import s.AbstractC1670a;
import s1.AbstractC1676b;
import s1.AbstractC1679e;
import s1.C1678d;

/* loaded from: classes.dex */
public final class H extends C.y {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O f1818c;

    public H(O r12) {
        this.f1818c = r12;
        super(21);
    }

    @Override // C.y
    public final void d(int r22, s1.i r32, String r42, Bundle r52) {
        this.f1818c.e(r22, r32, r42, r52);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v64, types: [E0.o] */
    /* JADX WARN: Type inference failed for: r2v84, types: [p5.s] */
    /* JADX WARN: Type inference failed for: r2v85, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v86, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.view.accessibility.AccessibilityNodeInfo] */
    @Override // C.y
    public final s1.i s(int r34) {
        O r7 = this.f1818c;
        B r8 = r7.f1896d;
        C0200m r9 = r8.getViewTreeOwners();
        if (r9 == null) goto L7;
        C0705v r92 = r9.f2090a.h();
        if (r92 == null) goto L7;
        EnumC0699o r93 = r92.f9412c;
    L9:
        if (r93 != EnumC0699o.f9401a) goto L11;
    L10:
        int r13 = r34;
        s1.i r32 = null;
    L605:
        if (r7.f1906p == true) goto L607;
    L609:
        return r32;
    L607:
        if (r13 != r7.f1904n) goto L609;
        r7.f1905o = r32;
        goto L609
    L11:
        ?? r94 = AccessibilityNodeInfo.obtain();
        s1.i r10 = new s1.i(r94);
        AccessibilityNodeInfo r11 = r10.f15443a;
        C0180d1 r12 = (C0180d1) r7.o().f(r34);
        if (r12 == null) goto L10;
        K0.o r14 = r12.f2032a;
        if (r34 != (-1)) goto L21;
        ?? r15 = r8.getParentForAccessibility();
        if ((r15 instanceof View) == false) goto L19;
        View r33 = (View) r15;
    L20:
        r10.f15444b = -1;
        r94.setParent(r33);
    L30:
        r10.f15445c = r34;
        r94.setSource(r8, r34);
        r94.setBoundsInScreen(r7.f(r12));
        r10.f("android.view.View");
        K0.j r35 = r14.f3377d;
        if (r35.f3366a.containsKey(K0.r.f3423x) == false) goto L33;
        r10.f("android.widget.EditText");
    L33:
        K0.u r36 = K0.r.f3420u;
        K0.j r122 = r14.f3377d;
        LinkedHashMap r152 = r122.f3366a;
        if (r152.containsKey(r36) == false) goto L36;
        r10.f("android.widget.TextView");
    L36:
        Object r37 = r152.get(K0.r.f3418s);
        if (r37 != null) goto L39;
        r37 = null;
    L39:
        K0.g r38 = (K0.g) r37;
        if (r38 != null) goto L42;
    L58:
        r94.setPackageName(r8.getContext().getPackageName());
        boolean r42 = Y.s(r14);
        if (Build.VERSION.SDK_INT < 24) goto L61;
        AbstractC1162k.l(r94, r42);
    L61:
        List r43 = K0.o.h(r14, 4);
        int r52 = r43.size();
        int r132 = 0;
    L62:
        if (r132 >= r52) goto L73;
        K0.o r16 = (K0.o) r43.get(r132);
        List r18 = r43;
        if (r7.o().b(r16.g) == false) goto L71;
        b1.i r22 = r8.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(r16.f3376c);
        int r17 = r16.g;
        if (r17 == (-1)) goto L71;
        if (r22 == null) goto L70;
        r94.addChild(r22);
        goto L71
    L70:
        r94.addChild(r8, r17);
    L71:
        r132 = r132 + 1;
        r43 = r18;
        goto L62
    L73:
        if (r34 != r7.f1904n) goto L75;
        r11.setAccessibilityFocused(true);
        r10.a(C1678d.f15435d);
    L76:
        C0327f r19 = O.r(r14);
        if (r19 == null) goto L179;
        r8.getFontFamilyResolver();
        Y0.b r23 = r8.getDensity();
        String r53 = r19.f3739a;
        SpannableString r44 = new SpannableString(r53);
        List r133 = r19.f3740b;
        if (r133 == null) goto L115;
        int r6 = r133.size();
        int r02 = 0;
    L81:
        if (r02 >= r6) goto L115;
        int r24 = r6;
        C0325d r62 = (C0325d) r133.get(r02);
        List r25 = r133;
        M0.B r134 = (M0.B) r62.f3735a;
        B r26 = r8;
        s1.i r27 = r10;
        AccessibilityNodeInfo r28 = r11;
        long r102 = r134.f3673a.b();
        X0.n r82 = r134.f3673a;
        K0.o r29 = r14;
        LinkedHashMap r30 = r152;
        if (C1292u.c(r102, r82.b()) == false) goto L86;
    L89:
        long r103 = r82.b();
        int r83 = r62.f3736b;
        int r63 = r62.f3737c;
        I2.b.R(r44, r103, r83, r63);
        I2.b.S(r44, r134.f3674b, r23, r83, r63);
        R0.k r104 = r134.f3675c;
        R0.i r112 = r134.f3676d;
        if (r104 != null) goto L94;
        if (r112 != null) goto L94;
        int r105 = 33;
    L100:
        X0.j r113 = r134.f3683m;
        if (r113 == null) goto L108;
        int r114 = r113.f7276a;
        if ((r114 | 1) != r114) goto L106;
        r44.setSpan(new UnderlineSpan(), r83, r63, r105);
    L106:
        if ((r114 | 2) != r114) goto L108;
        r44.setSpan(new StrikethroughSpan(), r83, r63, r105);
    L108:
        X0.o r115 = r134.j;
        if (r115 == null) goto L111;
        r44.setSpan(new ScaleXSpan(r115.f7282a), r83, r63, r105);
    L111:
        I2.b.T(r44, r134.f3681k, r83, r63);
        long r106 = r134.f3682l;
        if (r106 == 16) goto L114;
        r44.setSpan(new BackgroundColorSpan(l0.M.D(r106)), r83, r63, 33);
    L114:
        r02 = r02 + 1;
        r6 = r24;
        r133 = r25;
        r8 = r26;
        r10 = r27;
        r11 = r28;
        r14 = r29;
        r152 = r30;
    L94:
        if (r104 != null) goto L96;
        r104 = R0.k.f6245c;
    L96:
        if (r112 == null) goto L98;
        int r116 = r112.f6242a;
    L99:
        StyleSpan r142 = new StyleSpan(I2.b.C(r104, r116));
        r105 = 33;
        r44.setSpan(r142, r83, r63, 33);
        goto L100
    L98:
        r116 = 0;
        goto L99
    L86:
        if (r102 == 16) goto L88;
        r82 = new X0.c(r102);
        goto L89
    L88:
        r82 = X0.l.f7278a;
    L115:
        B r262 = r8;
        s1.i r272 = r10;
        AccessibilityNodeInfo r282 = r11;
        K0.o r292 = r14;
        LinkedHashMap r302 = r152;
        int r03 = r53.length();
        ?? r210 = C1553s.f14914a;
        List r110 = r19.f3742d;
        if (r110 == null) goto L125;
        ArrayList r64 = new ArrayList(r110.size());
        int r84 = r110.size();
        int r107 = 0;
    L118:
        if (r107 >= r84) goto L126;
        Object r117 = r110.get(r107);
        C0325d r135 = (C0325d) r117;
        if ((r135.f3735a instanceof M0.L) == false) goto L124;
        if (AbstractC0328g.c(0, r03, r135.f3736b, r135.f3737c) == false) goto L124;
        r64.add(r117);
    L124:
        r107 = r107 + 1;
    L126:
        int r04 = r64.size();
        int r85 = 0;
    L127:
        if (r85 >= r04) goto L133;
        C0325d r108 = (C0325d) r64.get(r85);
        M0.L r118 = (M0.L) r108.f3735a;
        if ((r118 instanceof M0.L) == false) goto L132;
        r44.setSpan(new TtsSpan.VerbatimBuilder(r118.f3720a).build(), r108.f3736b, r108.f3737c, 33);
        r85 = r85 + 1;
        goto L127
    L132:
        throw new I0.f();
    L133:
        int r05 = r53.length();
        if (r110 == null) goto L143;
        ArrayList r65 = new ArrayList(r110.size());
        int r86 = r110.size();
        int r109 = 0;
    L136:
        if (r109 >= r86) goto L144;
        Object r119 = r110.get(r109);
        C0325d r136 = (C0325d) r119;
        if ((r136.f3735a instanceof M0.K) == false) goto L142;
        if (AbstractC0328g.c(0, r05, r136.f3736b, r136.f3737c) == false) goto L142;
        r65.add(r119);
    L142:
        r109 = r109 + 1;
    L144:
        int r06 = r65.size();
        int r87 = 0;
    L145:
        B.O r1010 = r7.f1891G;
        if (r87 >= r06) goto L151;
        C0325d r1110 = (C0325d) r65.get(r87);
        M0.K r137 = (M0.K) r1110.f3735a;
        WeakHashMap r1011 = (WeakHashMap) r1010.f318b;
        Object r143 = r1011.get(r137);
        if (r143 != null) goto L150;
        r143 = new URLSpan(r137.f3719a);
        r1011.put(r137, r143);
    L150:
        r44.setSpan((URLSpan) r143, r1110.f3736b, r1110.f3737c, 33);
        r87 = r87 + 1;
        goto L145
    L151:
        int r07 = r53.length();
        if (r110 == null) goto L161;
        r210 = new ArrayList(r110.size());
        int r54 = r110.size();
        int r66 = 0;
    L154:
        if (r66 >= r54) goto L161;
        Object r88 = r110.get(r66);
        C0325d r1111 = (C0325d) r88;
        if ((r1111.f3735a instanceof AbstractC0333l) == false) goto L160;
        if (AbstractC0328g.c(0, r07, r1111.f3736b, r1111.f3737c) == false) goto L160;
        r210.add(r88);
    L160:
        r66 = r66 + 1;
    L161:
        int r08 = r210.size();
        int r111 = 0;
    L162:
        if (r111 >= r08) goto L178;
        C0325d r55 = (C0325d) r210.get(r111);
        int r67 = r55.f3736b;
        int r89 = r55.f3737c;
        if (r67 == r89) goto L177;
        Object r1112 = r55.f3735a;
        AbstractC0333l r138 = (AbstractC0333l) r1112;
        if ((r138 instanceof C0332k) == false) goto L172;
        r138.getClass();
        kotlin.jvm.internal.l.e(r1112, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        C0332k r1113 = (C0332k) r1112;
        C0325d r56 = new C0325d(r1113, r67, r89);
        WeakHashMap r139 = (WeakHashMap) r1010.f319c;
        Object r144 = r139.get(r56);
        if (r144 != null) goto L170;
        r144 = new URLSpan(r1113.f3754a);
        r139.put(r56, r144);
    L170:
        r44.setSpan((URLSpan) r144, r67, r89, 33);
        goto L177
    L172:
        WeakHashMap r1114 = (WeakHashMap) r1010.f320d;
        Object r145 = r1114.get(r55);
        if (r145 != null) goto L175;
        r145 = new U0.f(r138);
        r1114.put(r55, r145);
    L175:
        r44.setSpan((ClickableSpan) r145, r67, r89, 33);
    L177:
        r111 = r111 + 1;
        goto L162
    L178:
        SpannableString r09 = (SpannableString) O.L(r44);
    L180:
        r94.setText(r09);
        K0.u r010 = K0.r.f3398D;
        LinkedHashMap r120 = r302;
        if (r120.containsKey(r010) == false) goto L186;
        r94.setContentInvalid(true);
        Object r011 = r120.get(r010);
        if (r011 != null) goto L185;
        r011 = null;
    L185:
        r94.setError((CharSequence) r011);
    L186:
        K0.o r012 = r292;
        String r211 = r7.q(r012);
        if (Build.VERSION.SDK_INT < 30) goto L189;
        AccessibilityNodeInfo r45 = r282;
        AbstractC1679e.c(r45, r211);
    L190:
        r94.setCheckable(O.p(r012));
        Object r212 = r120.get(K0.r.f3396B);
        if (r212 != null) goto L193;
        r212 = null;
    L193:
        L0.a r213 = (L0.a) r212;
        if (r213 != null) goto L196;
    L201:
        Object r214 = r120.get(K0.r.f3395A);
        if (r214 != null) goto L204;
        r214 = null;
    L204:
        Boolean r215 = (Boolean) r214;
        if (r215 == null) goto L214;
        boolean r216 = r215.booleanValue();
        if (r38 != null) goto L209;
        boolean r57 = false;
    L210:
        if (r57 == false) goto L212;
        r94.setSelected(r216);
        goto L214
    L212:
        r45.setChecked(r216);
        goto L214
    L209:
        r57 = K0.g.a(r38.f3338a, 4);
    L214:
        if (r122.f3367b == true) goto L216;
    L217:
        Object r217 = r120.get(K0.r.f3402a);
        if (r217 != null) goto L220;
        r217 = null;
    L220:
        List r218 = (List) r217;
        if (r218 == null) goto L223;
        String r219 = (String) AbstractC1545k.v0(r218);
    L224:
        r94.setContentDescription(r219);
    L225:
        Object r220 = r120.get(K0.r.f3419t);
        if (r220 != null) goto L228;
        r220 = null;
    L228:
        String r221 = (String) r220;
        if (r221 == null) goto L239;
        K0.o r58 = r012;
    L231:
        if (r58 == null) goto L236;
        K0.u r68 = K0.s.f3426a;
        K0.j r810 = r58.f3377d;
        if (r810.f3366a.containsKey(r68) == true) goto L234;
        r58 = r58.j();
        goto L231
    L234:
        boolean r59 = ((Boolean) r810.e(r68)).booleanValue();
    L237:
        if (r59 == false) goto L239;
        r94.setViewIdResourceName(r221);
        goto L239
    L236:
        r59 = false;
    L239:
        K0.u r222 = K0.r.f3402a;
        Object r223 = r120.get(K0.r.f3408h);
        if (r223 != null) goto L243;
        r223 = null;
    L243:
        if (((C1514n) r223) != null) goto L245;
    L250:
        r94.setPassword(r120.containsKey(K0.r.f3397C));
        r94.setEditable(r120.containsKey(K0.r.f3400F));
        Object r224 = r120.get(K0.r.f3401G);
        if (r224 != null) goto L253;
        r224 = null;
    L253:
        Integer r225 = (Integer) r224;
        if (r225 == null) goto L256;
        int r226 = r225.intValue();
    L257:
        r94.setMaxTextLength(r226);
        r94.setEnabled(Y.j(r012));
        K0.u r227 = K0.r.f3410k;
        r94.setFocusable(r120.containsKey(r227));
        if (r94.isFocusable() == false) goto L263;
        r94.setFocused(((Boolean) r122.e(r227)).booleanValue());
        if (r94.isFocused() == false) goto L262;
        r45.addAction(2);
        goto L263
    L262:
        r45.addAction(1);
    L263:
        r45.setVisibleToUser(Y.v(r012));
        Object r228 = r120.get(K0.r.j);
        if (r228 != null) goto L267;
        r228 = null;
    L267:
        if (((K0.e) r228) == null) goto L269;
        r94.setLiveRegion(1);
    L269:
        r45.setClickable(false);
        Object r229 = r120.get(K0.i.f3343b);
        if (r229 != null) goto L272;
        r229 = null;
    L272:
        K0.a r230 = (K0.a) r229;
        if (r230 == null) goto L301;
        Object r811 = r120.get(K0.r.f3395A);
        if (r811 != null) goto L277;
        r811 = null;
    L277:
        boolean r812 = kotlin.jvm.internal.l.c(r811, Boolean.TRUE);
        if (r38 != null) goto L280;
        boolean r1012 = false;
    L281:
        if (r1012 == true) goto L288;
        if (r38 != null) goto L284;
        boolean r39 = false;
    L285:
        if (r39 == true) goto L288;
        boolean r310 = false;
    L289:
        if (r310 == false) goto L294;
        if (r310 == false) goto L293;
        if (r812 == false) goto L294;
    L293:
        boolean r311 = false;
    L295:
        r45.setClickable(r311);
        if (Y.j(r012) == false) goto L301;
        if (r94.isClickable() == false) goto L301;
        C1678d r312 = new C1678d(null, 16, r230.f3330a, null);
        s1.i r231 = r272;
        r231.a(r312);
    L302:
        r45.setLongClickable(false);
        Object r313 = r120.get(K0.i.f3344c);
        if (r313 != null) goto L305;
        r313 = null;
    L305:
        K0.a r314 = (K0.a) r313;
        if (r314 == null) goto L310;
        r45.setLongClickable(true);
        if (Y.j(r012) == false) goto L310;
        r231.a(new C1678d(null, 32, r314.f3330a, null));
    L310:
        Object r315 = r120.get(K0.i.f3354o);
        if (r315 != null) goto L313;
        r315 = null;
    L313:
        K0.a r316 = (K0.a) r315;
        if (r316 == null) goto L317;
        r231.a(new C1678d(null, 16384, r316.f3330a, null));
    L317:
        if (Y.j(r012) == false) goto L349;
        Object r317 = r120.get(K0.i.f3349i);
        if (r317 != null) goto L321;
        r317 = null;
    L321:
        K0.a r318 = (K0.a) r317;
        if (r318 == null) goto L324;
        r231.a(new C1678d(null, 2097152, r318.f3330a, null));
    L324:
        Object r319 = r120.get(K0.i.f3353n);
        if (r319 != null) goto L327;
        r319 = null;
    L327:
        K0.a r320 = (K0.a) r319;
        if (r320 == null) goto L330;
        r231.a(new C1678d(null, R.id.accessibilityActionImeEnter, r320.f3330a, null));
    L330:
        Object r321 = r120.get(K0.i.f3355p);
        if (r321 != null) goto L333;
        r321 = null;
    L333:
        K0.a r322 = (K0.a) r321;
        if (r322 == null) goto L336;
        r231.a(new C1678d(null, 65536, r322.f3330a, null));
    L336:
        Object r323 = r120.get(K0.i.f3356q);
        if (r323 != null) goto L339;
        r323 = null;
    L339:
        K0.a r324 = (K0.a) r323;
        if (r324 == null) goto L349;
        if (r94.isFocused() == false) goto L349;
        ClipDescription r813 = r262.getClipboardManager().f2047a.getPrimaryClipDescription();
        if (r813 == null) goto L346;
        boolean r814 = r813.hasMimeType("text/*");
    L347:
        if (r814 == false) goto L349;
        r231.a(new C1678d(null, 32768, r324.f3330a, null));
        goto L349
    L346:
        r814 = false;
    L349:
        String r325 = O.s(r012);
        if (r325 != null) goto L352;
    L355:
        boolean r326 = true;
    L356:
        if (r326 == true) goto L405;
        r45.setTextSelection(r7.n(r012), r7.m(r012));
        Object r121 = r120.get(K0.i.f3348h);
        if (r121 != null) goto L360;
        r121 = null;
    L360:
        K0.a r123 = (K0.a) r121;
        if (r123 == null) goto L363;
        String r124 = r123.f3330a;
    L364:
        r231.a(new C1678d(null, 131072, r124, null));
        r45.addAction(256);
        r45.addAction(512);
        r45.setMovementGranularities(11);
        Object r125 = r122.f3366a.get(K0.r.f3402a);
        if (r125 != null) goto L367;
        r125 = null;
    L367:
        List r126 = (List) r125;
        if (r126 != null) goto L370;
    L373:
        boolean r127 = true;
    L374:
        if (r127 == false) goto L405;
        if (r122.f3366a.containsKey(K0.i.f3342a) == false) goto L405;
        K0.j r128 = r012.f3377d;
        if (r128.f3366a.containsKey(K0.r.f3423x) == false) goto L385;
        Object r129 = r012.f3377d.f3366a.get(K0.r.f3410k);
        if (r129 != null) goto L383;
        r129 = null;
    L383:
        if (kotlin.jvm.internal.l.c(r129, Boolean.TRUE) == true) goto L385;
    L384:
        boolean r130 = true;
    L403:
        if (r130 == true) goto L405;
        r45.setMovementGranularities(r45.getMovementGranularities() | 20);
    L385:
        ?? r131 = C0204o.f2105e;
        D0.F r327 = r012.f3376c.s();
    L386:
        if (r327 == null) goto L391;
        if (((Boolean) r131.invoke(r327)).booleanValue() == true) goto L392;
        r327 = r327.s();
    L392:
        if (r327 == null) goto L402;
        K0.j r140 = r327.o();
        if (r140 == null) goto L399;
        Object r141 = r140.f3366a.get(K0.r.f3410k);
        if (r141 != null) goto L398;
        r141 = null;
    L398:
        boolean r146 = kotlin.jvm.internal.l.c(r141, Boolean.TRUE);
    L400:
        if (r146 == true) goto L402;
    L399:
        r146 = false;
    L402:
        r130 = false;
        goto L403
    L391:
        r327 = null;
        goto L392
    L370:
        if (r126.isEmpty() == true) goto L373;
        r127 = false;
        goto L374
    L363:
        r124 = null;
    L405:
        int r147 = Build.VERSION.SDK_INT;
        if (r147 < 26) goto L423;
        ArrayList r815 = new ArrayList();
        r815.add("androidx.compose.ui.semantics.id");
        CharSequence r95 = r231.e();
        if (r95 != null) goto L410;
    L413:
        boolean r96 = true;
    L414:
        if (r96 == true) goto L419;
        if (r122.f3366a.containsKey(K0.i.f3342a) == false) goto L419;
        r815.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
    L419:
        if (r122.f3366a.containsKey(K0.r.f3419t) == false) goto L421;
        r815.add("androidx.compose.ui.semantics.testTag");
    L421:
        if (r147 < 26) goto L423;
        AbstractC1295x.h(r45, r815);
        goto L423
    L410:
        if (r95.length() == 0) goto L413;
        r96 = false;
    L423:
        Object r328 = r122.f3366a.get(K0.r.f3404c);
        if (r328 != null) goto L426;
        r328 = null;
    L426:
        K0.f r329 = (K0.f) r328;
        if (r329 == null) goto L446;
        K0.u r97 = K0.i.g;
        if (r122.f3366a.containsKey(r97) == false) goto L431;
        r231.f("android.widget.SeekBar");
    L433:
        if (r329 == K0.f.f3336b) goto L436;
        H5.d r1013 = r329.f3337a;
        r45.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(r1013.f2829a).floatValue(), Float.valueOf(r1013.f2830b).floatValue(), 0.0f));
    L436:
        if (r122.c(r97) == false) goto L446;
        if (Y.j(r012) == false) goto L446;
        if (0.0f >= AbstractC0984a.p(Float.valueOf(r329.a().f2830b).floatValue(), Float.valueOf(r329.a().f2829a).floatValue())) goto L443;
        r231.a(C1678d.f15436e);
    L443:
        if (0.0f <= AbstractC0984a.s(Float.valueOf(r329.a().f2829a).floatValue(), Float.valueOf(r329.a().f2830b).floatValue())) goto L446;
        r231.a(C1678d.f15437f);
        goto L446
    L431:
        r231.f("android.widget.ProgressBar");
    L446:
        if (r147 < 24) goto L448;
        F.a(r231, r012);
    L448:
        K0.j r330 = r012.i();
        Object r331 = r330.f3366a.get(K0.r.f3407f);
        if (r331 != null) goto L451;
        r331 = null;
    L451:
        K0.b r332 = (K0.b) r331;
        if (r332 == null) goto L454;
        r45.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(r332.f3332a, r332.f3333b, false, 0));
    L475:
        K2.h.P(r231, r012);
        K0.h r333 = (K0.h) T3.A.A(r012.k(), K0.r.f3414o);
        K0.a r98 = (K0.a) T3.A.A(r012.k(), K0.i.f3345d);
        if (r333 == null) goto L510;
        if (r98 == null) goto L510;
        K0.j r1014 = r012.i();
        Object r1015 = r1014.f3366a.get(K0.r.f3407f);
        if (r1015 != null) goto L481;
        r1015 = null;
    L481:
        if (r1015 != null) goto L488;
        K0.j r1016 = r012.i();
        Object r1017 = r1016.f3366a.get(K0.r.f3406e);
        if (r1017 != null) goto L485;
        r1017 = null;
    L485:
        if (r1017 != null) goto L488;
        boolean r1018 = false;
    L489:
        if (r1018 == true) goto L492;
        r231.f("android.widget.HorizontalScrollView");
    L492:
        if (((Number) r333.a().invoke()).floatValue() <= 0.0f) goto L495;
        r45.setScrollable(true);
    L495:
        if (Y.j(r012) == false) goto L510;
        if (O.y(r333) == false) goto L504;
        r231.a(C1678d.f15436e);
        if (Y.k(r012) == true) goto L501;
        C1678d r1019 = C1678d.j;
    L502:
        r231.a(r1019);
        goto L504
    L501:
        r1019 = C1678d.f15438h;
    L504:
        if (O.x(r333) == false) goto L510;
        r231.a(C1678d.f15437f);
        if (Y.k(r012) == true) goto L508;
        C1678d r334 = C1678d.f15438h;
    L509:
        r231.a(r334);
        goto L510
    L508:
        r334 = C1678d.j;
    L488:
        r1018 = true;
    L510:
        K0.h r335 = (K0.h) T3.A.A(r012.k(), K0.r.f3415p);
        if (r335 == null) goto L538;
        if (r98 == null) goto L538;
        K0.j r99 = r012.i();
        Object r910 = r99.f3366a.get(K0.r.f3407f);
        if (r910 != null) goto L516;
        r910 = null;
    L516:
        if (r910 != null) goto L523;
        K0.j r911 = r012.i();
        Object r912 = r911.f3366a.get(K0.r.f3406e);
        if (r912 != null) goto L520;
        r912 = null;
    L520:
        if (r912 != null) goto L523;
        boolean r913 = false;
    L524:
        if (r913 == true) goto L527;
        r231.f("android.widget.ScrollView");
    L527:
        if (((Number) r335.a().invoke()).floatValue() <= 0.0f) goto L530;
        r45.setScrollable(true);
    L530:
        if (Y.j(r012) == false) goto L538;
        if (O.y(r335) == false) goto L535;
        r231.a(C1678d.f15436e);
        r231.a(C1678d.f15439i);
    L535:
        if (O.x(r335) == false) goto L538;
        r231.a(C1678d.f15437f);
        r231.a(C1678d.g);
    L523:
        r913 = true;
    L538:
        if (r147 < 29) goto L540;
        G.a(r231, r012);
    L540:
        CharSequence r336 = (CharSequence) T3.A.A(r012.k(), K0.r.f3405d);
        if (r147 < 28) goto L543;
        G2.d.t(r45, r336);
    L545:
        if (Y.j(r012) == false) goto L583;
        K0.a r148 = (K0.a) T3.A.A(r012.k(), K0.i.f3357r);
        if (r148 == null) goto L549;
        r231.a(new C1678d(262144, r148.f3330a));
    L549:
        K0.a r149 = (K0.a) T3.A.A(r012.k(), K0.i.f3358s);
        if (r149 == null) goto L552;
        r231.a(new C1678d(524288, r149.f3330a));
    L552:
        K0.a r150 = (K0.a) T3.A.A(r012.k(), K0.i.f3359t);
        if (r150 == null) goto L555;
        r231.a(new C1678d(1048576, r150.f3330a));
    L555:
        K0.j r151 = r012.k();
        K0.u r337 = K0.i.f3361v;
        if (r151.c(r337) == false) goto L583;
        List r153 = (List) r012.k().e(r337);
        int r338 = r153.size();
        C1608q r816 = O.N;
        if (r338 >= r816.f15048b) goto L582;
        C1591I r339 = new C1591I(0);
        r.w r914 = AbstractC1586D.f15001a;
        r.w r915 = new r.w();
        C1591I r1020 = r7.f1910t;
        r13 = r34;
        if (AbstractC1670a.a(r1020.f15010c, r13, r1020.f15008a) < 0) goto L562;
        boolean r1115 = true;
    L563:
        if (r1115 == false) goto L577;
        r.w r1116 = (r.w) r1020.d(r13);
        C1608q r1210 = new C1608q();
        int[] r1410 = r816.f15047a;
        int r817 = r816.f15048b;
        int r154 = 0;
    L565:
        if (r154 >= r817) goto L567;
        r1210.a(r1410[r154]);
        r154 = r154 + 1;
        goto L565
    L567:
        ArrayList r69 = new ArrayList();
        if (r153.size() <= 0) goto L570;
        AbstractC0028w.s(r153.get(0));
        kotlin.jvm.internal.l.d(r1116);
        throw null;
    L570:
        if (r69.size() <= 0) goto L578;
        AbstractC0028w.s(r69.get(0));
        r1210.c(0);
        throw null;
    L578:
        r7.f1909s.f(r13, r339);
        r1020.f(r13, r915);
    L584:
        boolean r013 = r7.u(r012);
        if (Build.VERSION.SDK_INT < 28) goto L587;
        G2.d.u(r45, r013);
    L590:
        int r014 = r7.f1887C.e(r13);
        if (r014 == (-1)) goto L597;
        b1.i r155 = Y.y(r262.getAndroidViewsHandler$ui_release(), r014);
        if (r155 == null) goto L595;
        r45.setTraversalBefore(r155);
        B r156 = r262;
    L596:
        r7.e(r13, r231, r7.f1889E, null);
    L598:
        int r015 = r7.f1888D.e(r13);
        if (r015 == (-1)) goto L603;
        b1.i r016 = Y.y(r156.getAndroidViewsHandler$ui_release(), r015);
        if (r016 == null) goto L603;
        r45.setTraversalAfter(r016);
        r7.e(r13, r231, r7.f1890F, null);
    L603:
        r32 = r231;
        goto L605
    L595:
        r156 = r262;
        r45.setTraversalBefore(r156, r014);
        goto L596
    L597:
        r156 = r262;
        goto L598
    L587:
        Bundle r157 = r45.getExtras();
        if (r157 == null) goto L590;
        r157.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (r013 ? 1 : 0) | (r157.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
        goto L590
    L577:
        if (r153.size() <= 0) goto L578;
        AbstractC0028w.s(r153.get(0));
        r816.c(0);
        throw null;
    L562:
        r1115 = false;
        goto L563
    L582:
        throw new IllegalStateException(AbstractC0028w.p(new StringBuilder("Can't have more than "), r816.f15048b, " custom actions for one widget"));
    L583:
        r13 = r34;
        goto L584
    L543:
        r45.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", r336);
        goto L545
    L454:
        ArrayList r340 = new ArrayList();
        K0.j r916 = r012.i();
        Object r917 = r916.f3366a.get(K0.r.f3406e);
        if (r917 != null) goto L457;
        r917 = null;
    L457:
        if (r917 == null) goto L465;
        List r918 = K0.o.h(r012, 4);
        int r1021 = r918.size();
        int r1117 = 0;
    L459:
        if (r1117 >= r1021) goto L465;
        K0.o r1211 = (K0.o) r918.get(r1117);
        K0.j r1310 = r1211.i();
        if (r1310.f3366a.containsKey(K0.r.f3395A) == false) goto L463;
        r340.add(r1211);
    L463:
        r1117 = r1117 + 1;
    L465:
        if (r340.isEmpty() == true) goto L475;
        boolean r919 = K2.h.n(r340);
        if (r919 == false) goto L469;
        int r1022 = 1;
    L470:
        if (r919 == false) goto L473;
        int r341 = r340.size();
    L474:
        r45.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(r1022, r341, false, 0));
        goto L475
    L473:
        r341 = 1;
        goto L474
    L469:
        r1022 = r340.size();
        goto L470
    L352:
        if (r325.length() == 0) goto L355;
        r326 = false;
    L294:
        r311 = true;
        goto L295
    L284:
        r39 = K0.g.a(r38.f3338a, 3);
    L288:
        r310 = true;
        goto L289
    L280:
        r1012 = K0.g.a(r38.f3338a, 4);
    L301:
        r231 = r272;
        goto L302
    L256:
        r226 = -1;
        goto L257
    L245:
        if (Build.VERSION.SDK_INT < 28) goto L247;
        AbstractC1676b.c(r45, true);
        goto L250
    L247:
        Bundle r232 = r45.getExtras();
        if (r232 == null) goto L250;
        r232.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (r232.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
        goto L250
    L223:
        r219 = null;
        goto L224
    L216:
        if (K0.o.h(r012, 4).isEmpty() == false) goto L225;
    L196:
        if (r213 != L0.a.f3512a) goto L199;
        r45.setChecked(true);
        goto L201
    L199:
        if (r213 != L0.a.f3513b) goto L201;
        r45.setChecked(false);
        goto L201
    L189:
        r45 = r282;
        r45.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", r211);
        goto L190
    L143:
        r65 = r210;
        goto L144
    L125:
        r64 = r210;
        goto L126
    L179:
        r262 = r8;
        r272 = r10;
        r282 = r11;
        r292 = r14;
        r302 = r152;
        r09 = null;
        goto L180
    L75:
        r11.setAccessibilityFocused(false);
        r10.a(C1678d.f15434c);
        goto L76
    L42:
        if (r14.f3378e == false) goto L44;
    L45:
        int r46 = r38.f3338a;
        if (K0.g.a(r46, 4) == false) goto L49;
        r94.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", r8.getContext().getResources().getString(com.neartrack.familygps.R.string.tab));
        goto L58
    L49:
        if (K0.g.a(r46, 2) == false) goto L51;
        r94.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", r8.getContext().getResources().getString(com.neartrack.familygps.R.string.switch_role));
        goto L58
    L51:
        String r510 = Y.A(r46);
        if (K0.g.a(r46, 5) == true) goto L54;
    L57:
        r10.f(r510);
        goto L58
    L54:
        if (r14.m() == true) goto L57;
        if (r122.f3367b == false) goto L58;
    L44:
        if (K0.o.h(r14, 4).isEmpty() == false) goto L58;
    L19:
        r33 = null;
        goto L20
    L21:
        K0.o r342 = r14.j();
        if (r342 == null) goto L24;
        Integer r343 = Integer.valueOf(r342.g);
    L25:
        if (r343 == null) goto L610;
        int r344 = r343.intValue();
        if (r344 != r8.getSemanticsOwner().a().g) goto L29;
        r344 = -1;
    L29:
        r10.f15444b = r344;
        r94.setParent(r8, r344);
        goto L30
    L610:
        D5.b.Q("semanticsNode " + r34 + " has null parent");
        throw null;
    L24:
        r343 = null;
    L7:
        r93 = null;
        goto L9
    }

    @Override // C.y
    public final s1.i t() {
        return s(this.f1818c.f1904n);
    }

    @Override // C.y
    public final boolean v(int r19, int r20, Bundle r21) {
        O r42 = this.f1818c;
        C0180d1 r52 = (C0180d1) r42.o().f(r19);
        if (r52 == null) goto L6;
        K0.o r53 = r52.f2032a;
        if (r53 == null) goto L6;
        boolean r15 = true;
        AbstractC0172b r9 = null;
        Object r92 = null;
        Object r93 = null;
        Object r94 = null;
        Object r95 = null;
        Object r96 = null;
        Object r97 = null;
        Object r98 = null;
        Object r99 = null;
        Object r910 = null;
        Object r911 = null;
        Object r912 = null;
        Object r913 = null;
        Object r914 = null;
        Object r915 = null;
        Object r916 = null;
        Object r917 = null;
        Object r918 = null;
        Object r919 = null;
        Object r920 = null;
        Object r921 = null;
        Object r922 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        B r12 = r42.f1896d;
        if (r20 != 64) goto L10;
        boolean r10 = false;
        AccessibilityManager r13 = r42.g;
        if (r13.isEnabled() == true) goto L536;
    L607:
        return r10;
    L536:
        if (r13.isTouchExplorationEnabled() == false) goto L607;
        int r14 = r42.f1904n;
        if (r14 == r19) goto L607;
        if (r14 == Integer.MIN_VALUE) goto L543;
        O.D(r42, r14, 65536, null, 12);
    L543:
        r42.f1904n = r19;
        r12.invalidate();
        O.D(r42, r19, 32768, null, 12);
    L603:
        return true;
    L10:
        if (r20 == 128) goto L530;
        K0.j r7 = r53.f3377d;
        int r102 = r53.g;
        LinkedHashMap r8 = r7.f3366a;
        if (r20 == 256) goto L434;
        if (r20 == 512) goto L434;
        if (r20 != 16384) goto L17;
        Object r02 = r8.get(K0.i.f3354o);
        if (r02 == null) goto L429;
        r922 = r02;
    L429:
        K0.a r923 = (K0.a) r922;
        if (r923 != null) goto L431;
    L374:
        return false;
    L431:
        B5.a r03 = (B5.a) r923.f3331b;
        if (r03 == null) goto L374;
        return ((Boolean) r03.invoke()).booleanValue();
    L17:
        if (r20 != 131072) goto L19;
        if (r21 == null) goto L416;
        int r16 = -1;
        int r04 = r21.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
    L417:
        if (r21 == null) goto L420;
        int r17 = r21.getInt("ACTION_ARGUMENT_SELECTION_END_INT", r16);
    L421:
        boolean r05 = r42.J(r53, r04, r17, false);
        if (r05 == false) goto L605;
        O.D(r42, r42.z(r102), 0, null, 12);
    L605:
        return r05;
    L420:
        r17 = -1;
        goto L421
    L416:
        r16 = -1;
        r04 = -1;
        goto L417
    L19:
        if (Y.j(r53) == false) goto L608;
        if (r20 == 1) goto L405;
        if (r20 == 2) goto L397;
        float r72 = 0.0f;
        switch(r20) {
            case 16: goto L384;
            case 32: goto L375;
            case 4096: goto L223;
            case 8192: goto L223;
            case 32768: goto L213;
            case 65536: goto L204;
            case 262144: goto L195;
            case 524288: goto L186;
            case 1048576: goto L177;
            case 2097152: goto L163;
            case 16908342: goto L102;
            case 16908349: goto L89;
            case 16908372: goto L80;
            default: goto L25;
        };
    L25:
        switch(r20) {
            case 16908344: goto L223;
            case 16908345: goto L223;
            case 16908346: goto L223;
            case 16908347: goto L223;
            default: goto L26;
        };
    L26:
        switch(r20) {
            case 16908358: goto L71;
            case 16908359: goto L62;
            case 16908360: goto L53;
            case 16908361: goto L44;
            default: goto L27;
        };
    L27:
        C1591I r06 = (C1591I) r42.f1909s.d(r19);
        if (r06 != null) goto L30;
        return false;
    L30:
        if (((CharSequence) r06.d(r20)) == null) goto L609;
        Object r07 = r8.get(K0.i.f3361v);
        if (r07 == null) goto L36;
        r92 = r07;
    L36:
        List r924 = (List) r92;
        if (r924 != null) goto L40;
        return false;
    L40:
        if (r924.size() <= 0) goto L611;
        r924.get(0).getClass();
        throw new ClassCastException();
    L611:
        return false;
    L609:
        return false;
    L44:
        Object r08 = r8.get(K0.i.f3365z);
        if (r08 == null) goto L48;
        r93 = r08;
    L48:
        K0.a r925 = (K0.a) r93;
        if (r925 == null) goto L554;
        B5.a r09 = (B5.a) r925.f3331b;
        if (r09 != null) goto L556;
        return false;
    L556:
        return ((Boolean) r09.invoke()).booleanValue();
    L554:
        return false;
    L53:
        Object r010 = r8.get(K0.i.f3363x);
        if (r010 == null) goto L57;
        r94 = r010;
    L57:
        K0.a r926 = (K0.a) r94;
        if (r926 == null) goto L557;
        B5.a r011 = (B5.a) r926.f3331b;
        if (r011 != null) goto L559;
        return false;
    L559:
        return ((Boolean) r011.invoke()).booleanValue();
    L557:
        return false;
    L62:
        Object r012 = r8.get(K0.i.f3364y);
        if (r012 == null) goto L66;
        r95 = r012;
    L66:
        K0.a r927 = (K0.a) r95;
        if (r927 == null) goto L560;
        B5.a r013 = (B5.a) r927.f3331b;
        if (r013 != null) goto L562;
        return false;
    L562:
        return ((Boolean) r013.invoke()).booleanValue();
    L560:
        return false;
    L71:
        Object r014 = r8.get(K0.i.f3362w);
        if (r014 == null) goto L75;
        r96 = r014;
    L75:
        K0.a r928 = (K0.a) r96;
        if (r928 == null) goto L563;
        B5.a r015 = (B5.a) r928.f3331b;
        if (r015 != null) goto L565;
        return false;
    L565:
        return ((Boolean) r015.invoke()).booleanValue();
    L563:
        return false;
    L80:
        Object r016 = r8.get(K0.i.f3353n);
        if (r016 == null) goto L84;
        r97 = r016;
    L84:
        K0.a r929 = (K0.a) r97;
        if (r929 == null) goto L566;
        B5.a r017 = (B5.a) r929.f3331b;
        if (r017 != null) goto L568;
        return false;
    L568:
        return ((Boolean) r017.invoke()).booleanValue();
    L566:
        return false;
    L89:
        if (r21 != null) goto L91;
        return false;
    L91:
        if (r21.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") == false) goto L612;
        Object r18 = r8.get(K0.i.g);
        if (r18 == null) goto L97;
        r98 = r18;
    L97:
        K0.a r930 = (K0.a) r98;
        if (r930 == null) goto L570;
        B5.c r110 = (B5.c) r930.f3331b;
        if (r110 != null) goto L572;
        return false;
    L572:
        return ((Boolean) r110.invoke(Float.valueOf(r21.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
    L570:
        return false;
    L612:
        return false;
    L102:
        K0.o r018 = r53.j();
        if (r018 == null) goto L108;
        K0.j r111 = r018.f3377d;
        Object r112 = r111.f3366a.get(K0.i.f3345d);
        if (r112 != null) goto L107;
        r112 = null;
    L107:
        K0.a r113 = (K0.a) r112;
    L109:
        if (r018 == null) goto L118;
        if (r113 != null) goto L118;
        r018 = r018.j();
        if (r018 == null) goto L108;
        K0.j r114 = r018.f3377d;
        Object r115 = r114.f3366a.get(K0.i.f3345d);
        if (r115 != null) goto L117;
        r115 = null;
    L117:
        r113 = (K0.a) r115;
        goto L109
    L108:
        r113 = null;
    L118:
        if (r018 == null) goto L613;
        D0.F r22 = r018.f3376c;
        C1244d r43 = B0.W.d((C0138u) r22.f1052B.f1202c);
        InterfaceC0066p r23 = ((C0138u) r22.f1052B.f1202c).k();
        long r103 = 0;
        if (r23 == null) goto L123;
        long r122 = ((D0.d0) r23).P(0);
    L124:
        C1244d r24 = r43.h(r122);
        D0.d0 r44 = r53.c();
        if (r44 != null) goto L127;
    L132:
        long r123 = 0;
    L133:
        D0.d0 r45 = r53.c();
        if (r45 == null) goto L136;
        r103 = r45.f425c;
    L136:
        C1244d r46 = K2.h.c(r123, I2.b.V(r103));
        K0.u r82 = K0.r.f3414o;
        LinkedHashMap r019 = r018.f3377d.f3366a;
        Object r83 = r019.get(r82);
        if (r83 != null) goto L139;
        r83 = null;
    L139:
        K0.h r84 = (K0.h) r83;
        Object r020 = r019.get(K0.r.f3415p);
        if (r020 == null) goto L143;
        r99 = r020;
    L143:
        K0.h r931 = (K0.h) r99;
        float r021 = r46.f12875a - r24.f12875a;
        float r85 = r46.f12877c - r24.f12877c;
        if (Math.signum(r021) == Math.signum(r85)) goto L146;
        r021 = 0.0f;
    L151:
        if (Y.k(r53) == false) goto L153;
        r021 = -r021;
    L153:
        float r54 = r46.f12876b - r24.f12876b;
        float r47 = r46.f12878d - r24.f12878d;
        if (Math.signum(r54) == Math.signum(r47)) goto L156;
    L159:
        if (r113 == null) goto L573;
        B5.e r116 = (B5.e) r113.f3331b;
        if (r116 != null) goto L575;
        return false;
    L575:
        return ((Boolean) r116.invoke(Float.valueOf(r021), Float.valueOf(r72))).booleanValue();
    L573:
        return false;
    L156:
        if (Math.abs(r54) >= Math.abs(r47)) goto L158;
        r72 = r54;
        goto L159
    L158:
        r72 = r47;
        goto L159
    L146:
        if (Math.abs(r021) < Math.abs(r85)) goto L151;
        r021 = r85;
        goto L151
    L127:
        if (r44.D0().f11180r == true) goto L130;
        r44 = null;
    L130:
        if (r44 == null) goto L132;
        r123 = r44.P(0);
        goto L133
    L123:
        r122 = 0;
        goto L124
    L613:
        return false;
    L545:
        r113 = null;
        goto L109
    L163:
        if (r21 == null) goto L165;
        String r022 = r21.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
    L166:
        Object r117 = r8.get(K0.i.f3349i);
        if (r117 != null) goto L169;
        r117 = null;
    L169:
        K0.a r118 = (K0.a) r117;
        if (r118 == null) goto L576;
        B5.c r119 = (B5.c) r118.f3331b;
        if (r119 != null) goto L174;
        return false;
    L174:
        if (r022 != null) goto L578;
        r022 = "";
    L578:
        return ((Boolean) r119.invoke(new C0327f(6, r022, null))).booleanValue();
    L576:
        return false;
    L165:
        r022 = null;
        goto L166
    L177:
        Object r023 = r8.get(K0.i.f3359t);
        if (r023 == null) goto L181;
        r910 = r023;
    L181:
        K0.a r932 = (K0.a) r910;
        if (r932 == null) goto L579;
        B5.a r024 = (B5.a) r932.f3331b;
        if (r024 != null) goto L581;
        return false;
    L581:
        return ((Boolean) r024.invoke()).booleanValue();
    L579:
        return false;
    L186:
        Object r025 = r8.get(K0.i.f3358s);
        if (r025 == null) goto L190;
        r911 = r025;
    L190:
        K0.a r933 = (K0.a) r911;
        if (r933 == null) goto L582;
        B5.a r026 = (B5.a) r933.f3331b;
        if (r026 != null) goto L584;
        return false;
    L584:
        return ((Boolean) r026.invoke()).booleanValue();
    L582:
        return false;
    L195:
        Object r027 = r8.get(K0.i.f3357r);
        if (r027 == null) goto L199;
        r912 = r027;
    L199:
        K0.a r934 = (K0.a) r912;
        if (r934 == null) goto L585;
        B5.a r028 = (B5.a) r934.f3331b;
        if (r028 != null) goto L587;
        return false;
    L587:
        return ((Boolean) r028.invoke()).booleanValue();
    L585:
        return false;
    L204:
        Object r029 = r8.get(K0.i.f3355p);
        if (r029 == null) goto L208;
        r913 = r029;
    L208:
        K0.a r935 = (K0.a) r913;
        if (r935 == null) goto L588;
        B5.a r030 = (B5.a) r935.f3331b;
        if (r030 != null) goto L590;
        return false;
    L590:
        return ((Boolean) r030.invoke()).booleanValue();
    L588:
        return false;
    L213:
        Object r031 = r8.get(K0.i.f3356q);
        if (r031 == null) goto L217;
        r914 = r031;
    L217:
        K0.a r936 = (K0.a) r914;
        if (r936 == null) goto L591;
        B5.a r032 = (B5.a) r936.f3331b;
        if (r032 != null) goto L593;
        return false;
    L593:
        return ((Boolean) r032.invoke()).booleanValue();
    L591:
        return false;
    L375:
        Object r033 = r8.get(K0.i.f3344c);
        if (r033 == null) goto L379;
        r919 = r033;
    L379:
        K0.a r937 = (K0.a) r919;
        if (r937 == null) goto L374;
        B5.a r034 = (B5.a) r937.f3331b;
        if (r034 == null) goto L374;
        return ((Boolean) r034.invoke()).booleanValue();
    L384:
        Object r120 = r8.get(K0.i.f3343b);
        if (r120 != null) goto L387;
        r120 = null;
    L387:
        K0.a r121 = (K0.a) r120;
        if (r121 == null) goto L393;
        B5.a r124 = (B5.a) r121.f3331b;
        if (r124 == null) goto L393;
        Boolean r125 = (Boolean) r124.invoke();
    L394:
        O.D(r42, r19, 1, null, 12);
        if (r125 == null) goto L374;
        return r125.booleanValue();
    L393:
        r125 = null;
    L223:
        if (r20 != 4096) goto L225;
        boolean r035 = true;
    L227:
        if (r20 != 8192) goto L229;
        boolean r25 = true;
    L231:
        if (r20 != 16908345) goto L233;
        boolean r48 = true;
    L235:
        if (r20 != 16908347) goto L237;
        boolean r104 = true;
    L239:
        if (r20 != 16908344) goto L241;
        boolean r11 = true;
    L243:
        if (r20 != 16908346) goto L245;
        boolean r126 = true;
    L246:
        if (r48 == true) goto L252;
        if (r104 == true) goto L252;
        if (r035 == true) goto L252;
        if (r25 == true) goto L252;
        boolean r127 = false;
    L253:
        if (r11 == true) goto L259;
        if (r126 == true) goto L259;
        if (r035 == true) goto L259;
        if (r25 == true) goto L259;
        r15 = false;
    L259:
        if (r035 == true) goto L261;
        if (r25 == true) goto L261;
    L276:
        C1244d r036 = B0.W.d((C0138u) r53.f3376c.f1052B.f1202c);
        long r037 = AbstractC0552a.r(r036.c(), r036.b());
        ArrayList r132 = new ArrayList();
        Object r142 = r8.get(K0.i.f3341A);
        if (r142 != null) goto L279;
        r142 = null;
    L279:
        K0.a r143 = (K0.a) r142;
        if (r143 == null) goto L286;
        B5.c r144 = (B5.c) r143.f3331b;
        if (r144 == null) goto L286;
        if (((Boolean) r144.invoke(r132)).booleanValue() == false) goto L286;
        Float r133 = (Float) r132.get(0);
    L287:
        Object r145 = r8.get(K0.i.f3345d);
        if (r145 != null) goto L290;
        r145 = null;
    L290:
        K0.a r146 = (K0.a) r145;
        if (r146 == null) goto L614;
        Object r6 = r8.get(K0.r.f3414o);
        if (r6 != null) goto L296;
        r6 = null;
    L296:
        K0.h r62 = (K0.h) r6;
        InterfaceC1503c r147 = r146.f3331b;
        if (r62 == null) goto L336;
        if (r127 == false) goto L336;
        if (r133 == null) goto L301;
        float r128 = r133.floatValue();
    L302:
        if (r48 == true) goto L304;
        if (r25 == true) goto L304;
    L306:
        if (Y.k(r53) == false) goto L311;
        if (r48 == true) goto L309;
        if (r104 == false) goto L311;
    L309:
        r128 = -r128;
    L311:
        if (O.w(r62, r128) == false) goto L336;
        K0.u r038 = K0.i.f3363x;
        if (r8.containsKey(r038) == true) goto L321;
        if (r8.containsKey(K0.i.f3365z) == true) goto L321;
        B5.e r148 = (B5.e) r147;
        if (r148 == null) goto L374;
        return ((Boolean) r148.invoke(Float.valueOf(r128), Float.valueOf(0.0f))).booleanValue();
    L321:
        if (r128 <= 0.0f) goto L327;
        Object r039 = r8.get(K0.i.f3365z);
        if (r039 == null) goto L326;
        r915 = r039;
    L326:
        K0.a r938 = (K0.a) r915;
    L332:
        if (r938 == null) goto L374;
        B5.a r040 = (B5.a) r938.f3331b;
        if (r040 == null) goto L374;
        return ((Boolean) r040.invoke()).booleanValue();
    L327:
        Object r041 = r8.get(r038);
        if (r041 == null) goto L331;
        r916 = r041;
    L331:
        r938 = (K0.a) r916;
    L304:
        r128 = -r128;
        goto L306
    L301:
        r128 = C1246f.d(r037);
    L336:
        Object r49 = r8.get(K0.r.f3415p);
        if (r49 != null) goto L339;
        r49 = null;
    L339:
        K0.h r410 = (K0.h) r49;
        if (r410 == null) goto L374;
        if (r15 == false) goto L374;
        if (r133 == null) goto L344;
        float r042 = r133.floatValue();
    L345:
        if (r11 == true) goto L347;
        if (r25 == true) goto L347;
    L349:
        if (O.w(r410, r042) == false) goto L374;
        K0.u r129 = K0.i.f3362w;
        if (r8.containsKey(r129) == true) goto L359;
        if (r8.containsKey(K0.i.f3364y) == true) goto L359;
        B5.e r149 = (B5.e) r147;
        if (r149 == null) goto L374;
        return ((Boolean) r149.invoke(Float.valueOf(0.0f), Float.valueOf(r042))).booleanValue();
    L359:
        if (r042 <= 0.0f) goto L365;
        Object r043 = r8.get(K0.i.f3364y);
        if (r043 == null) goto L364;
        r917 = r043;
    L364:
        K0.a r939 = (K0.a) r917;
    L370:
        if (r939 == null) goto L374;
        B5.a r044 = (B5.a) r939.f3331b;
        if (r044 == null) goto L374;
        return ((Boolean) r044.invoke()).booleanValue();
    L365:
        Object r045 = r8.get(r129);
        if (r045 == null) goto L369;
        r918 = r045;
    L369:
        r939 = (K0.a) r918;
    L347:
        r042 = -r042;
        goto L349
    L344:
        r042 = C1246f.b(r037);
        goto L345
    L614:
        return false;
    L286:
        r133 = null;
    L261:
        Object r046 = r8.get(K0.r.f3404c);
        if (r046 != null) goto L264;
        r046 = null;
    L264:
        K0.f r047 = (K0.f) r046;
        Object r130 = r8.get(K0.i.g);
        if (r130 != null) goto L267;
        r130 = null;
    L267:
        K0.a r131 = (K0.a) r130;
        if (r047 == null) goto L276;
        if (r131 == null) goto L276;
        H5.d r048 = r047.f3337a;
        float r411 = r048.f2830b;
        float r049 = r048.f2829a;
        float r55 = (AbstractC0984a.p(r411, r049) - AbstractC0984a.s(r049, r411)) / 20;
        if (r25 == false) goto L273;
        r55 = -r55;
    L273:
        B5.c r050 = (B5.c) r131.f3331b;
        if (r050 != null) goto L595;
        return false;
    L595:
        return ((Boolean) r050.invoke(Float.valueOf(0.0f + r55))).booleanValue();
    L252:
        r127 = true;
        goto L253
    L245:
        r126 = false;
        goto L246
    L241:
        r11 = false;
        goto L243
    L237:
        r104 = false;
        goto L239
    L233:
        r48 = false;
        goto L235
    L229:
        r25 = false;
        goto L231
    L225:
        r035 = false;
        goto L227
    L397:
        Object r051 = r8.get(K0.r.f3410k);
        if (r051 == null) goto L402;
        r920 = r051;
    L402:
        if (kotlin.jvm.internal.l.c(r920, Boolean.TRUE) == false) goto L374;
        ((androidx.compose.ui.focus.b) r12.getFocusOwner()).a(8, false, true);
        goto L603
    L405:
        Object r052 = r8.get(K0.i.f3360u);
        if (r052 == null) goto L409;
        r921 = r052;
    L409:
        K0.a r940 = (K0.a) r921;
        if (r940 == null) goto L374;
        B5.a r053 = (B5.a) r940.f3331b;
        if (r053 == null) goto L374;
        return ((Boolean) r053.invoke()).booleanValue();
    L608:
        return false;
    L434:
        if (r21 == null) goto L528;
        int r054 = r21.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean r26 = r21.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        if (r20 != 256) goto L438;
        boolean r134 = true;
    L439:
        Integer r63 = r42.f1912v;
        if (r63 != null) goto L443;
    L445:
        r42.f1911u = -1;
        r42.f1912v = Integer.valueOf(r102);
    L446:
        String r64 = O.s(r53);
        if (r64 == null) goto L528;
        if (r64.length() == 0) goto L528;
        String r105 = O.s(r53);
        if (r105 != null) goto L454;
    L493:
        if (r9 == null) goto L374;
        int r73 = r42.m(r53);
        if (r73 != (-1)) goto L501;
        if (r134 == false) goto L499;
        int r65 = 0;
    L500:
        r73 = r65;
        goto L501
    L499:
        r65 = r64.length();
    L501:
        if (r134 == false) goto L503;
        int[] r66 = r9.e(r73);
    L504:
        if (r66 == null) goto L374;
        int r1110 = r66[0];
        int r1210 = r66[1];
        if (r26 == true) goto L509;
    L520:
        if (r134 == false) goto L522;
        int r27 = r1210;
    L523:
        int r67 = r27;
    L524:
        if (r134 == false) goto L526;
        int r941 = 256;
    L527:
        r42.f1916z = new J(r53, r941, r054, r1110, r1210, SystemClock.uptimeMillis());
        r42.J(r53, r27, r67, true);
        goto L603
    L526:
        r941 = 512;
        goto L527
    L522:
        r27 = r1110;
        goto L523
    L509:
        if (r8.containsKey(K0.r.f3402a) == true) goto L520;
        if (r8.containsKey(K0.r.f3423x) == false) goto L520;
        r27 = r42.n(r53);
        if (r27 != (-1)) goto L517;
        if (r134 == false) goto L516;
        r27 = r1110;
        goto L517
    L516:
        r27 = r1210;
    L517:
        if (r134 == false) goto L519;
        r67 = r1210;
        goto L524
    L519:
        r67 = r1110;
        goto L524
    L503:
        r66 = r9.k(r73);
        goto L504
    L454:
        if (r105.length() == 0) goto L493;
        if (r054 == 1) goto L489;
        if (r054 != 2) goto L459;
        Locale r74 = r12.getContext().getResources().getConfiguration().locale;
        if (C0175c.f2021f != null) goto L488;
        C0175c r942 = new C0175c(1);
        r942.f2023d = BreakIterator.getWordInstance(r74);
        C0175c.f2021f = r942;
    L488:
        C0175c r75 = C0175c.f2021f;
        kotlin.jvm.internal.l.e(r75, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
        r75.n(r105);
        AbstractC0172b r76 = r75;
    L469:
        r9 = r76;
        goto L493
    L459:
        if (r054 == 4) goto L471;
        if (r054 == 8) goto L466;
        if (r054 == 16) goto L471;
    L466:
        if (C0181e.f2034c != null) goto L468;
        C0181e.f2034c = new C0181e();
    L468:
        C0181e r77 = C0181e.f2034c;
        kotlin.jvm.internal.l.e(r77, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
        r77.f2008a = r105;
        r76 = r77;
    L471:
        if (r8.containsKey(K0.i.f3342a) == false) goto L493;
        M0.G r78 = Y.q(r7);
        if (r78 == null) goto L493;
        if (r054 != 4) goto L482;
        if (C0175c.g != null) goto L480;
        C0175c.g = new C0175c(2);
    L480:
        C0175c r943 = C0175c.g;
        kotlin.jvm.internal.l.e(r943, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
        r943.f2008a = r105;
        r943.f2023d = r78;
        r9 = r943;
        goto L493
    L482:
        if (C0178d.f2028e != null) goto L484;
        C0178d r944 = new C0178d();
        new Rect();
        C0178d.f2028e = r944;
    L484:
        C0178d r945 = C0178d.f2028e;
        kotlin.jvm.internal.l.e(r945, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
        r945.f2008a = r105;
        r945.f2029c = r78;
        r945.f2030d = r53;
        r9 = r945;
        goto L493
    L489:
        Locale r79 = r12.getContext().getResources().getConfiguration().locale;
        if (C0175c.f2020e != null) goto L492;
        C0175c r946 = new C0175c(0);
        r946.f2023d = BreakIterator.getCharacterInstance(r79);
        C0175c.f2020e = r946;
    L492:
        C0175c r710 = C0175c.f2020e;
        kotlin.jvm.internal.l.e(r710, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
        r710.n(r105);
        r76 = r710;
        goto L469
    L443:
        if (r102 == r63.intValue()) goto L446;
    L438:
        r134 = false;
    L528:
        r10 = false;
        goto L607
    L530:
        r10 = false;
        if (r42.f1904n != r19) goto L607;
        r42.f1904n = Integer.MIN_VALUE;
        r42.f1905o = null;
        r12.invalidate();
        O.D(r42, r19, 65536, null, 12);
    L6:
        r10 = false;
        goto L607
    }
}
