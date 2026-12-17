package E0;

import D0.AbstractC0124f;
import L5.AbstractC0308m0;
import S0.C0504a;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import j0.AbstractC1215d;
import j0.C1213b;
import j0.InterfaceC1218g;
import k0.C1244d;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class r extends kotlin.jvm.internal.j implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2113a;

    public /* synthetic */ r(int r8, Object r9, Class r10, String r11, String r12, int r13, int r14) {
        this.f2113a = r14;
        super(r8, r13, r10, r9, r11, r12);
    }

    @Override // B5.c
    public final Object invoke(Object r10) {
        switch(this.f2113a) {
            case 0: goto L114;
            case 1: goto L93;
            case 2: goto L45;
            case 3: goto L43;
            case 4: goto L32;
            default: goto L4;
        };
    L4:
        int r102 = ((C1213b) r10).f12625a;
        b1.m r02 = (b1.m) this.receiver;
        r02.getClass();
        View r12 = b1.j.c(r02);
        if (r12.hasFocus() == false) goto L119;
        InterfaceC1218g r22 = ((B) AbstractC0124f.w(r02)).getFocusOwner();
        View r32 = (View) AbstractC0124f.w(r02);
        if ((r12 instanceof ViewGroup) == false) goto L10;
        Rect r23 = b1.j.b(r22, r32, r12);
        Integer r103 = AbstractC1215d.J(r102);
        if (r103 == null) goto L17;
        int r104 = r103.intValue();
    L18:
        FocusFinder r42 = FocusFinder.getInstance();
        View r03 = r02.f9526s;
        if (r03 == null) goto L21;
        View r04 = r42.findNextFocus((ViewGroup) r32, r03, r104);
    L22:
        if (r04 == null) goto L27;
        if (b1.j.a(r12, r04) == false) goto L27;
        r04.requestFocus(r104, r23);
        return j0.n.f12653c;
    L27:
        if (r32.requestFocus() == false) goto L31;
        return j0.n.f12652b;
    L31:
        throw new IllegalStateException("host view did not take focus");
    L21:
        r04 = r42.findNextFocusFromRect((ViewGroup) r32, r23, r104);
        goto L22
    L17:
        r104 = 130;
        goto L18
    L10:
        if (r32.requestFocus() == false) goto L13;
        return j0.n.f12652b;
    L13:
        throw new IllegalStateException("host view did not take focus");
    L119:
        return j0.n.f12652b;
    L32:
        int r105 = ((C1213b) r10).f12625a;
        b1.m r05 = (b1.m) this.receiver;
        r05.getClass();
        View r13 = b1.j.c(r05);
        if (r13.isFocused() == true) goto L42;
        if (r13.hasFocus() == true) goto L42;
        if (AbstractC1215d.E(r13, AbstractC1215d.J(r105), b1.j.b(((B) AbstractC0124f.w(r05)).getFocusOwner(), (View) AbstractC0124f.w(r05), r13)) == false) goto L123;
        return j0.n.f12652b;
    L123:
        return j0.n.f12653c;
    L42:
        return j0.n.f12652b;
    L43:
        ((AbstractC0308m0) this.receiver).k((Throwable) r10);
        return C1514n.f14137a;
    L45:
        KeyEvent r106 = ((v0.b) r10).f16122a;
        G.m0 r06 = (G.m0) this.receiver;
        r06.getClass();
        boolean r33 = true;
        if (r106.getAction() == 0) goto L48;
    L62:
        C0504a r43 = null;
    L63:
        K.V r14 = r06.f2541f;
        boolean r52 = r06.f2539d;
        boolean r6 = false;
        if (r43 == null) goto L70;
        if (r52 == false) goto L67;
        r06.a(v0.c.W(r43));
        r14.f3232a = null;
    L68:
        r6 = r33;
    L92:
        return Boolean.valueOf(r6);
    L67:
        r33 = false;
        goto L68
    L70:
        if (u4.c.o(v0.c.U(r106), 2) == false) goto L92;
        int r107 = r06.j.a(r106);
        if (r107 == 0) goto L92;
        boolean r24 = true;
        switch(r107) {
            case 1: goto L78;
            case 2: goto L78;
            case 3: goto L78;
            case 4: goto L78;
            case 5: goto L78;
            case 6: goto L78;
            case 7: goto L78;
            case 8: goto L78;
            case 9: goto L78;
            case 10: goto L78;
            case 11: goto L78;
            case 12: goto L78;
            case 13: goto L78;
            case 14: goto L78;
            case 15: goto L78;
            case 16: goto L78;
            case 17: goto L78;
            case 18: goto L79;
            case 19: goto L79;
            case 20: goto L79;
            case 21: goto L79;
            case 22: goto L79;
            case 23: goto L79;
            case 24: goto L79;
            case 25: goto L79;
            case 26: goto L78;
            case 27: goto L78;
            case 28: goto L78;
            case 29: goto L78;
            case 30: goto L78;
            case 31: goto L78;
            case 32: goto L78;
            case 33: goto L78;
            case 34: goto L78;
            case 35: goto L78;
            case 36: goto L78;
            case 37: goto L78;
            case 38: goto L78;
            case 39: goto L78;
            case 40: goto L78;
            case 41: goto L78;
            case 42: goto L78;
            case 43: goto L78;
            case 44: goto L79;
            case 45: goto L79;
            case 46: goto L79;
            case 47: goto L79;
            case 48: goto L79;
            default: goto L77;
        };
    L78:
        r24 = false;
    L79:
        if (r24 == false) goto L82;
        if (r52 == false) goto L92;
    L82:
        kotlin.jvm.internal.t r25 = new kotlin.jvm.internal.t();
        r25.f12977a = true;
        G.l0 r44 = new G.l0(r107, r06, r25);
        G.y0 r53 = r06.f2536a.d();
        S0.B r62 = r06.f2538c;
        K.L r108 = new K.L(r62, r06.g, r53, r14);
        r44.invoke(r108);
        if (M0.I.a(r108.f3194f, r62.f6626b) == true) goto L85;
    L86:
        r06.f2544k.invoke(S0.B.a(r62, r108.g, r108.f3194f, 4));
    L87:
        G.z0 r109 = r06.f2542h;
        if (r109 == null) goto L90;
        r109.f2694e = true;
    L90:
        r6 = r25.f12977a;
        goto L92
    L85:
        if (kotlin.jvm.internal.l.c(r108.g, r62.f6625a) == true) goto L87;
    L77:
        throw null;
    L48:
        if (Character.isISOControl(r106.getUnicodeChar()) == true) goto L62;
        G.J r15 = r06.f2543i;
        r15.getClass();
        int r45 = r106.getUnicodeChar();
        if ((Integer.MIN_VALUE & r45) == 0) goto L52;
        r15.f2354a = Integer.valueOf(r45 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        Integer r54 = null;
    L60:
        if (r54 == null) goto L62;
        r43 = new C0504a(new StringBuilder().appendCodePoint(r54.intValue()).toString(), 1);
        goto L63
    L52:
        Integer r55 = r15.f2354a;
        if (r55 == null) goto L59;
        r15.f2354a = null;
        int r16 = KeyCharacterMap.getDeadChar(r55.intValue(), r45);
        r54 = Integer.valueOf(r16);
        if (r16 != 0) goto L57;
        r54 = null;
    L57:
        if (r54 != null) goto L60;
        r54 = Integer.valueOf(r45);
        goto L60
    L59:
        r54 = Integer.valueOf(r45);
        goto L60
    L93:
        int r1010 = ((C1213b) r10).f12625a;
        B r07 = (B) this.receiver;
        r07.getClass();
        boolean r26 = false;
        if (C1213b.a(r1010, 7) == true) goto L113;
        if (C1213b.a(r1010, 8) == true) goto L113;
        Integer r1011 = AbstractC1215d.J(r1010);
        if (r1011 == null) goto L111;
        int r1012 = r1011.intValue();
        C1244d r17 = r07.A();
        if (r17 == null) goto L103;
        Rect r18 = l0.M.B(r17);
    L104:
        FocusFinder r34 = FocusFinder.getInstance();
        if (r18 != null) goto L107;
        View r08 = r34.findNextFocus(r07, r07.findFocus(), r1012);
    L108:
        if (r08 == null) goto L113;
        r26 = AbstractC1215d.E(r08, Integer.valueOf(r1012), r18);
        goto L113
    L107:
        r08 = r34.findNextFocusFromRect(r07, r18, r1012);
        goto L108
    L103:
        r18 = null;
        goto L104
    L111:
        throw new IllegalStateException("Invalid focus direction");
    L113:
        return Boolean.valueOf(r26);
    L114:
        B5.a r1013 = (B5.a) r10;
        U.d r09 = ((B) this.receiver).f1782v0;
        if (r09.i(r1013) == true) goto L118;
        r09.b(r1013);
    L118:
        return C1514n.f14137a;
    }
}
