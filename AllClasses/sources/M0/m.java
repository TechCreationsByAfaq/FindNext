package M0;

import android.text.Layout;
import java.io.Serializable;
import k0.C1244d;
import l0.C1279g;
import l0.C1284l;
import n0.C1387b;
import o5.C1514n;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3756a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3757b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3758c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f3759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3760e;

    public m(long r22, float[] r42, kotlin.jvm.internal.v r52, kotlin.jvm.internal.u r6) {
        this.f3756a = 0;
        this.f3757b = r22;
        this.f3758c = r42;
        this.f3759d = r52;
        this.f3760e = r6;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r25) {
        switch(this.f3756a) {
            case 0: goto L11;
            default: goto L4;
        };
    L4:
        D0.H r22 = (D0.H) r25;
        r22.a();
        C1244d r02 = (C1244d) this.f3758c;
        kotlin.jvm.internal.x r32 = (kotlin.jvm.internal.x) this.f3759d;
        long r42 = this.f3757b;
        C1284l r9 = (C1284l) this.f3760e;
        C1387b r12 = r22.f1091a;
        C.y r6 = (C.y) r12.f13598b.f13045a;
        float r13 = r02.f12875a;
        float r14 = r02.f12876b;
        r6.A(r13, r14);
        f5.f.g(r22, (C1279g) r32.f12981a, r42, 0, 0.0f, r9, 0, 890);     // Catch: Throwable -> L8
        ((C.y) r12.f13598b.f13045a).A(-r13, -r14);
        return C1514n.f14137a;
    L8:
        th = move-exception;
        ((C.y) r12.f13598b.f13045a).A(-r13, -r14);
        throw th;
    L11:
        p r03 = (p) r25;
        int r23 = r03.f3771b;
        long r33 = this.f3757b;
        if (r23 <= I.e(r33)) goto L14;
        int r24 = r03.f3771b;
    L15:
        int r52 = I.d(r33);
        int r62 = r03.f3772c;
        if (r62 < r52) goto L19;
        r62 = I.d(r33);
    L19:
        long r26 = I2.b.p(r03.b(r24), r03.b(r62));
        kotlin.jvm.internal.v r43 = (kotlin.jvm.internal.v) this.f3759d;
        int r53 = r43.f12979a;
        C0322a r04 = r03.f3770a;
        int r63 = I.e(r26);
        int r7 = I.d(r26);
        N0.y r8 = r04.f3724d;
        Layout r92 = r8.f4111e;
        int r10 = r92.getText().length();
        if (r63 < 0) goto L66;
        if (r63 >= r10) goto L64;
        if (r7 <= r63) goto L62;
        if (r7 > r10) goto L60;
        int r102 = (r7 - r63) * 4;
        float[] r11 = (float[]) this.f3758c;
        if ((r11.length - r53) < r102) goto L58;
        int r103 = r92.getLineForOffset(r63);
        int r122 = r92.getLineForOffset(r7 - 1);
        J0.i r132 = new J0.i(r8);
        if (r103 > r122) goto L51;
    L28:
        int r142 = r92.getLineStart(r103);
        int r15 = r8.f(r103);
        int r143 = Math.max(r63, r142);
        int r152 = Math.min(r7, r15);
        float r16 = r8.g(r103);
        float r17 = r8.e(r103);
        int r252 = r53;
        int r18 = r63;
        int r19 = r7;
        boolean r72 = false;
        if (r92.getParagraphDirection(r103) != 1) goto L31;
        boolean r54 = true;
    L32:
        int r64 = r143;
        int r144 = r252;
    L33:
        if (r64 >= r152) goto L48;
        boolean r20 = r92.isRtlCharAt(r64);
        if (r54 == false) goto L38;
        if (r20 == true) goto L38;
        N0.y r21 = r8;
        float r202 = r132.a(r64, r72, r72, true);
        float r82 = r132.a(r64 + 1, true, true, true);
        Layout r222 = r92;
        r72 = false;
    L47:
        r11[r144] = r202;
        r11[r144 + 1] = r16;
        r11[r144 + 2] = r82;
        r11[r144 + 3] = r17;
        r144 = r144 + 4;
        r64 = r64 + 1;
        r8 = r21;
        r92 = r222;
    L38:
        r21 = r8;
        if (r54 == false) goto L42;
        if (r20 == false) goto L42;
        r72 = false;
        float r83 = r132.a(r64, false, false, false);
        r222 = r92;
        r202 = r132.a(r64 + 1, true, true, false);
        r82 = r83;
    L42:
        r222 = r92;
        r72 = false;
        if (r54 == true) goto L46;
        if (r20 == false) goto L46;
        r82 = r132.a(r64, false, false, true);
        r202 = r132.a(r64 + 1, true, true, true);
        r72 = false;
    L46:
        r202 = r132.a(r64, false, false, false);
        r82 = r132.a(r64 + 1, true, true, false);
        goto L47
    L48:
        N0.y r212 = r8;
        Layout r223 = r92;
        if (r103 == r122) goto L51;
        r103 = r103 + 1;
        r53 = r144;
        r63 = r18;
        r7 = r19;
        r8 = r212;
        r92 = r223;
        goto L28
    L31:
        r54 = false;
    L51:
        int r27 = (I.c(r26) * 4) + r43.f12979a;
        int r34 = r43.f12979a;
    L52:
        kotlin.jvm.internal.u r55 = (kotlin.jvm.internal.u) this.f3760e;
        if (r34 >= r27) goto L55;
        int r65 = r34 + 1;
        float r73 = r11[r65];
        float r56 = r55.f12978a;
        r11[r65] = r73 + r56;
        int r66 = r34 + 3;
        r11[r66] = r11[r66] + r56;
        r34 = r34 + 4;
        goto L52
    L55:
        r43.f12979a = r27;
        r55.f12978a = r04.b() + r55.f12978a;
        return C1514n.f14137a;
    L58:
        throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
    L60:
        throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
    L62:
        throw new IllegalArgumentException("endOffset must be greater than startOffset");
    L64:
        throw new IllegalArgumentException("startOffset must be less than text length");
    L66:
        throw new IllegalArgumentException("startOffset must be > 0");
    L14:
        r24 = I.e(r33);
        goto L15
    }

    public m(C1244d r22, kotlin.jvm.internal.x r32, long r42, C1284l r6) {
        this.f3756a = 1;
        this.f3758c = r22;
        this.f3759d = r32;
        this.f3757b = r42;
        this.f3760e = r6;
        super(1);
    }
}
