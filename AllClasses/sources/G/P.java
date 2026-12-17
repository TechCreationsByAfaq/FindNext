package G;

import android.view.KeyEvent;
import v.AbstractC1812s;
import v0.C1820a;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2371a;

    public /* synthetic */ P(int r12) {
        this.f2371a = r12;
    }

    public final int a(KeyEvent r11) {
        int r02 = 20;
        switch(this.f2371a) {
            case 0: goto L99;
            default: goto L5;
        };
    L99:
        int r12 = Q.f2372b;
        if (r11.isCtrlPressed() == true) goto L102;
    L107:
        boolean r42 = true;
        if (r11.isCtrlPressed() == false) goto L131;
        long r03 = v0.c.O(r11);
        if (C1820a.a(r03, d0.f2436b) == true) goto L113;
        r42 = C1820a.a(r03, d0.f2449q);
    L113:
        if (r42 == false) goto L116;
    L212:
        return 17;
    L116:
        if (C1820a.a(r03, d0.f2438d) == false) goto L119;
    L213:
        return 18;
    L119:
        if (C1820a.a(r03, d0.f2440f) == false) goto L122;
    L214:
        return 19;
    L122:
        if (C1820a.a(r03, d0.f2435a) == false) goto L125;
        return 26;
    L125:
        if (C1820a.a(r03, d0.f2439e) == false) goto L128;
    L210:
        return 47;
    L128:
        if (C1820a.a(r03, d0.g) == false) goto L211;
        return 46;
    L211:
        return 0;
    L131:
        if (r11.isCtrlPressed() == true) goto L211;
        if (r11.isShiftPressed() == false) goto L162;
        long r04 = AbstractC1812s.a(r11.getKeyCode());
        if (C1820a.a(r04, d0.f2442i) == false) goto L139;
        return 27;
    L139:
        if (C1820a.a(r04, d0.j) == false) goto L142;
        return 28;
    L142:
        if (C1820a.a(r04, d0.f2443k) == false) goto L145;
        return 29;
    L145:
        if (C1820a.a(r04, d0.f2444l) == false) goto L148;
        return 30;
    L148:
        if (C1820a.a(r04, d0.f2445m) == false) goto L151;
        return 31;
    L151:
        if (C1820a.a(r04, d0.f2446n) == false) goto L154;
        return 32;
    L154:
        if (C1820a.a(r04, d0.f2447o) == false) goto L157;
        return 39;
    L157:
        if (C1820a.a(r04, d0.f2448p) == false) goto L160;
        return 40;
    L160:
        if (C1820a.a(r04, d0.f2449q) == false) goto L211;
    L162:
        long r13 = AbstractC1812s.a(r11.getKeyCode());
        if (C1820a.a(r13, d0.f2442i) == false) goto L166;
        return 1;
    L166:
        if (C1820a.a(r13, d0.j) == false) goto L169;
        return 2;
    L169:
        if (C1820a.a(r13, d0.f2443k) == false) goto L172;
        return 11;
    L172:
        if (C1820a.a(r13, d0.f2444l) == false) goto L175;
        return 12;
    L175:
        if (C1820a.a(r13, d0.f2445m) == false) goto L178;
        return 13;
    L178:
        if (C1820a.a(r13, d0.f2446n) == false) goto L181;
        return 14;
    L181:
        if (C1820a.a(r13, d0.f2447o) == false) goto L184;
        return 7;
    L184:
        if (C1820a.a(r13, d0.f2448p) == false) goto L187;
        return 8;
    L187:
        if (C1820a.a(r13, d0.f2450r) == false) goto L190;
        return 44;
    L190:
        if (C1820a.a(r13, d0.f2451s) == false) goto L193;
        return 20;
    L193:
        if (C1820a.a(r13, d0.f2452t) == false) goto L196;
        return 21;
    L196:
        if (C1820a.a(r13, d0.f2453u) == true) goto L213;
        if (C1820a.a(r13, d0.f2454v) == true) goto L214;
        if (C1820a.a(r13, d0.f2455w) == true) goto L212;
        if (C1820a.a(r13, d0.f2456x) == false) goto L211;
        return 45;
    L102:
        if (r11.isShiftPressed() == false) goto L107;
        if (C1820a.a(AbstractC1812s.a(r11.getKeyCode()), d0.g) == false) goto L211;
    L5:
        if (r11.isShiftPressed() == false) goto L22;
        if (r11.isAltPressed() == false) goto L22;
        long r43 = AbstractC1812s.a(r11.getKeyCode());
        if (C1820a.a(r43, d0.f2442i) == false) goto L12;
        int r44 = 41;
    L35:
        if (r44 != 0) goto L208;
        C.y r45 = S.f2373a;
        r45.getClass();
        if (r11.isShiftPressed() == false) goto L54;
        if (r11.isCtrlPressed() == false) goto L54;
        long r05 = AbstractC1812s.a(r11.getKeyCode());
        if (C1820a.a(r05, d0.f2442i) == false) goto L44;
        r02 = 35;
    L95:
        if (r02 != 0) goto L98;
        return ((P) r45.f877b).a(r11);
    L98:
        return r02;
    L44:
        if (C1820a.a(r05, d0.j) == false) goto L47;
        r02 = 36;
        goto L95
    L47:
        if (C1820a.a(r05, d0.f2443k) == false) goto L50;
        r02 = 38;
        goto L95
    L50:
        if (C1820a.a(r05, d0.f2444l) == false) goto L52;
        r02 = 37;
    L52:
        r02 = 0;
    L54:
        if (r11.isCtrlPressed() == false) goto L80;
        long r14 = AbstractC1812s.a(r11.getKeyCode());
        if (C1820a.a(r14, d0.f2442i) == false) goto L59;
        r02 = 4;
        goto L95
    L59:
        if (C1820a.a(r14, d0.j) == false) goto L62;
        r02 = 3;
        goto L95
    L62:
        if (C1820a.a(r14, d0.f2443k) == false) goto L65;
        r02 = 6;
        goto L95
    L65:
        if (C1820a.a(r14, d0.f2444l) == false) goto L68;
        r02 = 5;
        goto L95
    L68:
        if (C1820a.a(r14, d0.f2437c) == true) goto L95;
        if (C1820a.a(r14, d0.f2452t) == false) goto L74;
        r02 = 23;
        goto L95
    L74:
        if (C1820a.a(r14, d0.f2451s) == false) goto L77;
        r02 = 22;
        goto L95
    L77:
        if (C1820a.a(r14, d0.f2441h) == false) goto L52;
        r02 = 43;
        goto L95
    L80:
        if (r11.isShiftPressed() == false) goto L88;
        long r52 = AbstractC1812s.a(r11.getKeyCode());
        if (C1820a.a(r52, d0.f2447o) == false) goto L85;
        r02 = 41;
        goto L95
    L85:
        if (C1820a.a(r52, d0.f2448p) == false) goto L52;
        r02 = 42;
        goto L95
    L88:
        if (r11.isAltPressed() == false) goto L52;
        long r06 = AbstractC1812s.a(r11.getKeyCode());
        if (C1820a.a(r06, d0.f2451s) == false) goto L93;
        r02 = 24;
        goto L95
    L93:
        if (C1820a.a(r06, d0.f2452t) == false) goto L52;
        r02 = 25;
        goto L95
    L208:
        return r44;
    L12:
        if (C1820a.a(r43, d0.j) == false) goto L15;
        r44 = 42;
        goto L35
    L15:
        if (C1820a.a(r43, d0.f2443k) == false) goto L18;
        r44 = 33;
        goto L35
    L18:
        if (C1820a.a(r43, d0.f2444l) == false) goto L20;
        r44 = 34;
    L20:
        r44 = 0;
    L22:
        if (r11.isAltPressed() == false) goto L20;
        long r46 = AbstractC1812s.a(r11.getKeyCode());
        if (C1820a.a(r46, d0.f2442i) == false) goto L27;
        r44 = 9;
        goto L35
    L27:
        if (C1820a.a(r46, d0.j) == false) goto L30;
        r44 = 10;
        goto L35
    L30:
        if (C1820a.a(r46, d0.f2443k) == false) goto L33;
        r44 = 15;
        goto L35
    L33:
        if (C1820a.a(r46, d0.f2444l) == false) goto L20;
        r44 = 16;
        goto L35
    }
}
