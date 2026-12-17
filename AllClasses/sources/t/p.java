package T;

import B.O;
import D0.Y;
import K.C0272m;
import S.A0;
import S.C0462c;
import S.C0464d;
import com.mapbox.maps.MapboxMap;
import java.util.ArrayList;
import p5.AbstractC1544j;

/* loaded from: classes.dex */
public final class p extends C {

    /* renamed from: c, reason: collision with root package name */
    public static final p f6849c = null;

    static {
        int r32 = 1;
        f6849c = new p(r32, 0, 2);
    }

    @Override // T.C
    public final void a(C0272m r21, O r22, A0 r23, Y r24) {
        int r25 = r21.d(0);
        if (r23.f6305n != 0) goto L5;
        boolean r32 = true;
    L7:
        if (r32 == false) goto L57;
        if (r25 < 0) goto L10;
        boolean r33 = true;
    L12:
        if (r33 == false) goto L55;
        if (r25 == 0) goto L71;
        int r34 = r23.f6311t;
        int r7 = r23.f6313v;
        int r8 = r23.f6312u;
        int r9 = r34;
    L16:
        if (r25 <= 0) goto L22;
        r9 = r9 + r23.f6295b[(r23.p(r9) * 5) + 3];
        if (r9 > r8) goto L20;
        r25 = r25 - 1;
        goto L16
    L20:
        C0464d.x("Parameter offset is out of bounds");
        throw null;
    L22:
        int r26 = r23.f6295b[(r23.p(r9) * 5) + 3];
        int r6 = r23.f(r23.f6295b, r23.p(r23.f6311t));
        int r82 = r23.f(r23.f6295b, r23.p(r9));
        int r92 = r9 + r26;
        int r10 = r23.f(r23.f6295b, r23.p(r92));
        int r11 = r10 - r82;
        r23.s(r11, Math.max(r23.f6311t - 1, 0));
        r23.r(r26);
        int[] r12 = r23.f6295b;
        int r13 = r23.p(r92) * 5;
        AbstractC1544j.V(r23.p(r34) * 5, r13, (r26 * 5) + r13, r12, r12);
        if (r11 <= 0) goto L25;
        Object[] r132 = r23.f6296c;
        AbstractC1544j.Y(r132, r6, r132, r23.g(r82 + r11), r23.g(r10 + r11));
    L25:
        int r83 = r82 + r11;
        int r62 = r83 - r6;
        int r102 = r23.f6302k;
        int r133 = r23.f6303l;
        int r14 = r23.f6296c.length;
        int r15 = r23.f6304m;
        int r16 = r34 + r26;
        int r52 = r34;
    L26:
        if (r52 >= r16) goto L32;
        int r42 = r23.p(r52);
        int r17 = r16;
        int r18 = r23.f(r12, r42) - r62;
        int r162 = r62;
        if (r15 >= r42) goto L30;
        int r63 = 0;
    L31:
        r12[(r42 * 5) + 4] = A0.h(A0.h(r18, r63, r133, r14), r23.f6302k, r23.f6303l, r23.f6296c.length);
        r52 = r52 + 1;
        r62 = r162;
        r16 = r17;
        r102 = r102;
        r133 = r133;
        goto L26
    L30:
        r63 = r102;
        goto L31
    L32:
        int r19 = r92 + r26;
        int r43 = r23.n();
        int r53 = C0464d.p(r92, r43, r23.f6297d);
        ArrayList r64 = new ArrayList();
        if (r53 >= 0) goto L35;
    L40:
        int r110 = r34 - r92;
        int r54 = r64.size();
        int r103 = 0;
    L41:
        if (r103 >= r54) goto L48;
        C0462c r122 = (C0462c) r64.get(r103);
        int r134 = r23.c(r122) + r110;
        if (r134 < r23.g) goto L45;
        r122.f6411a = -(r43 - r134);
    L46:
        r23.f6297d.add(C0464d.p(r134, r43, r23.f6297d), r122);
        r103 = r103 + 1;
        goto L41
    L45:
        r122.f6411a = r134;
        goto L46
    L48:
        if (r23.B(r92, r26) == true) goto L53;
        r23.l(r7, r23.f6312u, r34);
        if (r11 <= 0) goto L70;
        r23.C(r83, r11, r92 - 1);
        return;
    L70:
        return;
    L53:
        C0464d.x("Unexpectedly removed anchors");
        throw null;
    L35:
        if (r53 >= r23.f6297d.size()) goto L40;
        C0462c r104 = (C0462c) r23.f6297d.get(r53);
        int r123 = r23.c(r104);
        if (r123 < r92) goto L40;
        if (r123 >= r19) goto L40;
        r64.add(r104);
        r23.f6297d.remove(r53);
        goto L35
    L71:
        return;
    L55:
        C0464d.x("Parameter offset is out of bounds");
        throw null;
    L10:
        r33 = false;
        goto L12
    L57:
        C0464d.x("Cannot move a group while inserting");
        throw null;
    L5:
        r32 = false;
        goto L7
    }

    @Override // T.C
    public final String b(int r22) {
        if (I2.b.A(r22, 0) == false) goto L6;
        return MapboxMap.QFE_OFFSET;
    L6:
        return super.b(r22);
    }
}
