package v;

import C.C0115q;
import E0.A0;
import S.C0480l;
import S.C0488p;
import T3.C0521b;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.protobuf.AbstractC0911k;
import e0.InterfaceC1006q;
import f4.C1113b;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k0.C1243c;
import p5.AbstractC1544j;
import p5.C1553s;
import u.AbstractC1756i;
import x.EnumC1865P;
import x.InterfaceC1890l0;
import x0.AbstractC1925n;
import x0.C1914c;
import x0.C1927p;
import y0.C1954b;
import y0.C1955c;
import y3.AbstractC1976o;
import y3.C1974m;

/* loaded from: classes.dex */
public abstract class x0 {
    public static final void a(C1955c r15, C1927p r16) {
        boolean r22 = AbstractC1925n.a(r16);
        C1954b r6 = r15.f17043b;
        C1954b r7 = r15.f17042a;
        if (r22 == false) goto L5;
        AbstractC1544j.e0(r7.f17037b);
        r7.f17038c = 0;
        AbstractC1544j.e0(r6.f17037b);
        r6.f17038c = 0;
        r15.f17044c = 0;
    L5:
        boolean r23 = AbstractC1925n.c(r16);
        long r8 = r16.f16749b;
        if (r23 == true) goto L15;
        List r24 = r16.f16756k;
        if (r24 != null) goto L10;
        r24 = C1553s.f14914a;
    L10:
        int r10 = r24.size();
        int r11 = 0;
    L11:
        if (r11 >= r10) goto L13;
        C1914c r12 = (C1914c) r24.get(r11);
        long r13 = r12.f16716a;
        long r32 = r12.f16718c;
        r7.a(C1243c.d(r32), r13);
        r6.a(C1243c.e(r32), r13);
        r11 = r11 + 1;
        goto L11
    L13:
        long r25 = r16.f16757l;
        r7.a(C1243c.d(r25), r8);
        r6.a(C1243c.e(r25), r8);
    L15:
        if (AbstractC1925n.c(r16) == true) goto L17;
    L19:
        r15.f17044c = r8;
        return;
    L17:
        if ((r8 - r15.f17044c) <= 40) goto L19;
        AbstractC1544j.e0(r7.f17037b);
        r7.f17038c = 0;
        AbstractC1544j.e0(r6.f17037b);
        r6.f17038c = 0;
        r15.f17044c = 0;
        goto L19
    }

    public static void b(InputStream r32, ByteArrayOutputStream r42) {
        byte[] r02 = new byte[8192];
        int r12 = r32.read(r02);
    L3:
        if (r12 < 0) goto L5;
        r42.write(r02, 0, r12);
        r12 = r32.read(r02);
        goto L3
    }

    public static final float c(float[] r52, float[] r6) {
        int r02 = r52.length;
        float r12 = 0.0f;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L5;
        r12 = r12 + (r52[r22] * r6[r22]);
        r22 = r22 + 1;
        goto L3
    L5:
        return r12;
    }

    public static final void d(float[] r16, float[] r17, int r18, float[] r19) {
        if (r18 == 0) goto L55;
        int r12 = 2;
        if (2 < r18) goto L7;
        r12 = r18 - 1;
    L7:
        int r22 = r12 + 1;
        float[][] r32 = new float[r22][];
        int r52 = 0;
    L8:
        if (r52 >= r22) goto L10;
        r32[r52] = new float[r18];
        r52 = r52 + 1;
        goto L8
    L10:
        int r53 = 0;
    L12:
        if (r53 >= r18) goto L17;
        r32[0][r53] = 1.0f;
        int r6 = 1;
    L14:
        if (r6 >= r22) goto L16;
        r32[r6][r53] = r32[r6 - 1][r53] * r16[r53];
        r6 = r6 + 1;
        goto L14
    L16:
        r53 = r53 + 1;
        goto L12
    L17:
        float[][] r54 = new float[r22][];
        int r7 = 0;
    L18:
        if (r7 >= r22) goto L20;
        r54[r7] = new float[r18];
        r7 = r7 + 1;
        goto L18
    L20:
        float[][] r72 = new float[r22][];
        int r8 = 0;
    L21:
        if (r8 >= r22) goto L23;
        r72[r8] = new float[r22];
        r8 = r8 + 1;
        goto L21
    L23:
        int r82 = 0;
    L24:
        if (r82 >= r22) goto L44;
        float[] r9 = r54[r82];
        float[] r10 = r32[r82];
        kotlin.jvm.internal.l.g(r10, "<this>");
        kotlin.jvm.internal.l.g(r9, "destination");
        System.arraycopy(r10, 0, r9, 0, r18);
        int r102 = 0;
    L26:
        if (r102 >= r82) goto L31;
        float[] r11 = r54[r102];
        float r122 = c(r9, r11);
        int r13 = 0;
    L28:
        if (r13 >= r18) goto L30;
        r9[r13] = r9[r13] - (r11[r13] * r122);
        r13 = r13 + 1;
        goto L28
    L30:
        r102 = r102 + 1;
        goto L26
    L31:
        float r103 = (float) Math.sqrt(c(r9, r9));
        if (r103 >= 1.0E-6f) goto L34;
        r103 = 1.0E-6f;
    L34:
        float r104 = 1.0f / r103;
        int r112 = 0;
    L35:
        if (r112 >= r18) goto L37;
        r9[r112] = r9[r112] * r104;
        r112 = r112 + 1;
        goto L35
    L37:
        float[] r105 = r72[r82];
        int r113 = 0;
    L38:
        if (r113 >= r22) goto L43;
        if (r113 >= r82) goto L41;
        float r123 = 0.0f;
    L42:
        r105[r113] = r123;
        r113 = r113 + 1;
        goto L38
    L41:
        r123 = c(r9, r32[r113]);
        goto L42
    L43:
        r82 = r82 + 1;
        goto L24
    L44:
        int r02 = r12;
    L46:
        if ((-1) >= r02) goto L54;
        float r23 = c(r54[r02], r17);
        float[] r42 = r72[r02];
        int r62 = r02 + 1;
        if (r62 > r12) goto L53;
        int r83 = r12;
    L50:
        r23 = r23 - (r42[r83] * r19[r83]);
        if (r83 == r62) goto L53;
        r83 = r83 - 1;
    L53:
        r19[r02] = r23 / r42[r02];
        r02 = r02 - 1;
        goto L46
    L54:
        return;
    L55:
        D5.b.O("At least one point must be provided");
        throw null;
    }

    public static final InterfaceC1006q e(InterfaceC1006q r9, InterfaceC1890l0 r10, EnumC1865P r11, boolean r12, C.U r13, z.j r14, C0115q r15, C0488p r16, int r17) {
        if ((r17 & 64) == 0) goto L5;
        C0115q r8 = null;
    L6:
        Context r18 = (Context) r16.k(AndroidCompositionLocals_androidKt.f9091b);
        k0 r32 = (k0) r16.k(l0.f16038a);
        if (r32 == null) goto L14;
        r16.T(1586021609);
        boolean r52 = r16.f(r18) | r16.f(r32);
        Object r6 = r16.I();
        if (r52 == false) goto L11;
    L12:
        r6 = new C1807m(r18, r32);
        r16.c0(r6);
    L13:
        r16.p(false);
        m0 r33 = (C1807m) r6;
    L15:
        EnumC1865P r19 = EnumC1865P.f16471a;
        if (r11 != r19) goto L19;
        InterfaceC1006q r53 = AbstractC1792C.f15904c;
    L20:
        InterfaceC1006q r54 = r9.e(r53).e(r33.f());
        if (((Y0.k) r16.k(A0.f1710l)) != Y0.k.f7361b) goto L24;
        if (r11 == r19) goto L24;
        boolean r62 = false;
    L26:
        return androidx.compose.foundation.gestures.a.b(r54, r10, r11, r33, r12, r62, r13, r14, r8);
    L24:
        r62 = true;
        goto L26
    L19:
        r53 = AbstractC1792C.f15903b;
        goto L20
    L11:
        if (r6 != C0480l.f6456a) goto L13;
    L14:
        r16.T(1586120933);
        r16.p(false);
        r33 = j0.f16028c;
        goto L15
    L5:
        r8 = r15;
        goto L6
    }

    public static void f(T3.t0 r8, w3.b r9) {
        int r42 = 5;
        switch(AbstractC1756i.e(r8.R())) {
            case 0: goto L54;
            case 1: goto L49;
            case 2: goto L48;
            case 3: goto L41;
            case 4: goto L40;
            case 5: goto L39;
            case 6: goto L26;
            case 7: goto L23;
            case 8: goto L22;
            case 9: goto L17;
            case 10: goto L6;
            default: goto L5;
        };
    L6:
        T3.t0 r02 = AbstractC1976o.f17090a;
        if (AbstractC1976o.f17093d.equals(r8.N().y().get("__type__")) == false) goto L10;
        r9.h(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
        return;
    L10:
        if (AbstractC1976o.j(r8) == false) goto L12;
        Map r82 = r8.N().y();
        r9.h(53);
        int r12 = ((T3.t0) r82.get("value")).G().A();
        r9.h(15);
        r9.h(r12);
        r9.h(25);
        r9.i("value");
        f((T3.t0) r82.get("value"), r9);
        return;
    L12:
        T3.H r83 = r8.N();
        r9.h(55);
        Iterator r84 = r83.y().entrySet().iterator();
    L14:
        if (r84.hasNext() == false) goto L16;
        Map.Entry r03 = (Map.Entry) r84.next();
        String r13 = (String) r03.getKey();
        T3.t0 r04 = (T3.t0) r03.getValue();
        r9.h(25);
        r9.i(r13);
        f(r04, r9);
        goto L14
    L16:
        r9.h(2);
        return;
    L17:
        C0521b r85 = r8.G();
        r9.h(50);
        Iterator r86 = r85.a().iterator();
    L19:
        if (r86.hasNext() == false) goto L21;
        f((T3.t0) r86.next(), r9);
        goto L19
    L21:
        r9.h(2);
        return;
    L22:
        C1113b r87 = r8.L();
        r9.h(45);
        r9.f(r87.y());
        r9.f(r87.z());
        return;
    L23:
        String r88 = r8.O();
        r9.h(37);
        C1974m r89 = C1974m.k(r88);
        int r05 = r89.f17066a.size();
    L24:
        if (r42 >= r05) goto L74;
        String r22 = r89.g(r42);
        r9.h(60);
        r9.i(r22);
        r42 = r42 + 1;
        goto L24
    L74:
        return;
    L26:
        r9.h(30);
        AbstractC0911k r810 = r8.I();
        switch(r9.f16358a) {
            case 0: goto L33;
            default: goto L28;
        };
    L28:
        w3.e r23 = r9.f16359b.f16360a;
        int r32 = 0;
    L30:
        if (r32 >= r810.size()) goto L32;
        r23.c(r810.d(r32));
        r32 = r32 + 1;
        goto L30
    L32:
        r23.e((byte) 0);
        r23.e((byte) 1);
    L38:
        r9.h(2);
        return;
    L33:
        w3.e r24 = r9.f16359b.f16360a;
        int r33 = 0;
    L35:
        if (r33 >= r810.size()) goto L37;
        r24.b(r810.d(r33));
        r33 = r33 + 1;
        goto L35
    L37:
        r24.d((byte) 0);
        r24.d((byte) 1);
        goto L38
    L39:
        String r811 = r8.P();
        r9.h(25);
        r9.i(r811);
        r9.h(2);
        return;
    L40:
        com.google.protobuf.A0 r812 = r8.Q();
        r9.h(20);
        r9.h(r812.z());
        r9.h(r812.y());
        return;
    L41:
        double r06 = r8.K();
        if (Double.isNaN(r06) == false) goto L44;
        r9.h(13);
        return;
    L44:
        r9.h(15);
        if (r06 != (-0.0d)) goto L47;
        r9.f(0.0d);
        return;
    L47:
        r9.f(r06);
        return;
    L48:
        r9.h(15);
        r9.f(r8.M());
        return;
    L49:
        r9.h(10);
        if (r8.H() == false) goto L52;
        long r07 = 1;
    L53:
        r9.h(r07);
        return;
    L52:
        r07 = 0;
        goto L53
    L54:
        r9.h(5);
        return;
    L5:
        throw new IllegalArgumentException("unknown index value type ".concat(S0.r.A(r8.R())));
    }
}
