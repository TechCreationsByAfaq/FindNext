package v;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import e0.InterfaceC1006q;
import i0.InterfaceC1183f;
import k0.C1243c;
import k0.C1246f;
import l0.AbstractC1276d;
import l0.C1275c;
import l0.C1278f;
import n0.C1387b;
import o0.C1485b;

/* loaded from: classes.dex */
public final class G extends E0.Y implements InterfaceC1183f {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15912c;

    /* renamed from: d, reason: collision with root package name */
    public final C1807m f15913d;

    /* renamed from: e, reason: collision with root package name */
    public final H f15914e;

    /* renamed from: f, reason: collision with root package name */
    public Object f15915f;

    public G(C1807m r22, H r32) {
        this.f15912c = 1;
        this.f15913d = r22;
        this.f15914e = r32;
    }

    public static boolean C(float r12, EdgeEffect r22, Canvas r32) {
        if (r12 == 0.0f) goto L5;
        int r02 = r32.save();
        r32.rotate(r12);
        boolean r13 = r22.draw(r32);
        r32.restoreToCount(r02);
        return r13;
    L5:
        return r22.draw(r32);
    }

    public static boolean D(float r12, long r22, EdgeEffect r42, Canvas r52) {
        int r02 = r52.save();
        r52.rotate(r12);
        r52.translate(C1243c.d(r22), C1243c.e(r22));
        boolean r13 = r42.draw(r52);
        r52.restoreToCount(r02);
        return r13;
    }

    public RenderNode E() {
        RenderNode r02 = (RenderNode) this.f15915f;
        if (r02 != null) goto L6;
        RenderNode r03 = r1.i0.d();
        this.f15915f = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // e0.InterfaceC1006q
    public final boolean b(B5.c r22) {
        switch(this.f15912c) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return ((Boolean) r22.invoke(this)).booleanValue();
    L7:
        return ((Boolean) r22.invoke(this)).booleanValue();
    }

    @Override // i0.InterfaceC1183f
    public final void c(D0.H r20) {
        switch(this.f15912c) {
            case 0: goto L166;
            default: goto L4;
        };
    L4:
        C1387b r22 = r20.f1091a;
        long r32 = r22.f13598b.z();
        C1807m r52 = this.f15913d;
        r52.l(r32);
        if (C1246f.e(r22.f13598b.z()) == false) goto L7;
        r20.a();
        return;
    L7:
        r52.f16041c.getValue();
        float r33 = r20.t(AbstractC1792C.f15902a);
        C1278f r42 = r22.f13598b;
        Canvas r6 = AbstractC1276d.a(r42.o());
        H r7 = this.f15914e;
        if (H.f(r7.f15919d) == false) goto L10;
    L17:
        boolean r8 = true;
    L19:
        if (H.f(r7.f15921f) == false) goto L21;
    L28:
        boolean r11 = true;
    L29:
        if (r8 == false) goto L32;
        if (r11 == false) goto L32;
        r1.i0.j(E(), r6.getWidth(), r6.getHeight());
    L36:
        RecordingCanvas r12 = r1.i0.c(E());
        if (H.g(r7.j) == false) goto L42;
        EdgeEffect r13 = r7.j;
        if (r13 != null) goto L41;
        r13 = r7.a();
        r7.j = r13;
    L41:
        C(90.0f, r13, r12);
        r13.finish();
    L42:
        boolean r132 = H.f(r7.f15921f);
        C1808n r15 = C1808n.f16047a;
        if (r132 == false) goto L59;
        EdgeEffect r133 = r7.c();
        boolean r16 = C(270.0f, r133, r12);
        if (H.g(r7.f15921f) == false) goto L58;
        float r10 = C1243c.e(r52.e());
        EdgeEffect r9 = r7.j;
        if (r9 != null) goto L49;
        r9 = r7.a();
        r7.j = r9;
    L49:
        float r18 = r33;
        int r34 = Build.VERSION.SDK_INT;
        if (r34 < 31) goto L53;
        float r134 = r15.b(r133);
    L54:
        float r14 = 1 - r10;
        if (r34 < 31) goto L57;
        r15.c(r9, r134, r14);
    L61:
        if (H.g(r7.f15922h) == false) goto L67;
        EdgeEffect r17 = r7.f15922h;
        if (r17 != null) goto L65;
        r17 = r7.a();
        r7.f15922h = r17;
    L65:
        C(180.0f, r17, r12);
        r17.finish();
    L67:
        if (H.f(r7.f15919d) == false) goto L88;
        EdgeEffect r19 = r7.e();
        if (C(0.0f, r19, r12) == true) goto L73;
        if (r16 == true) goto L73;
        boolean r142 = false;
    L75:
        if (H.g(r7.f15919d) == false) goto L86;
        float r92 = C1243c.d(r52.e());
        EdgeEffect r102 = r7.f15922h;
        if (r102 != null) goto L79;
        r102 = r7.a();
        r7.f15922h = r102;
    L79:
        int r135 = Build.VERSION.SDK_INT;
        if (r135 < 31) goto L82;
        float r110 = r15.b(r19);
    L83:
        if (r135 < 31) goto L85;
        r15.c(r102, r110, r92);
        goto L86
    L85:
        r102.onPull(r110, r92);
        goto L86
    L82:
        r110 = 0.0f;
    L86:
        r16 = r142;
    L73:
        r142 = true;
    L88:
        if (H.g(r7.f15924k) == false) goto L94;
        EdgeEffect r111 = r7.f15924k;
        if (r111 != null) goto L92;
        r111 = r7.a();
        r7.f15924k = r111;
    L92:
        C(270.0f, r111, r12);
        r111.finish();
    L94:
        if (H.f(r7.g) == false) goto L115;
        EdgeEffect r112 = r7.d();
        if (C(90.0f, r112, r12) == true) goto L100;
        if (r16 == true) goto L100;
        boolean r143 = false;
    L102:
        if (H.g(r7.g) == false) goto L113;
        float r35 = C1243c.e(r52.e());
        EdgeEffect r93 = r7.f15924k;
        if (r93 != null) goto L106;
        r93 = r7.a();
        r7.f15924k = r93;
    L106:
        int r103 = Build.VERSION.SDK_INT;
        if (r103 < 31) goto L109;
        float r113 = r15.b(r112);
    L110:
        if (r103 < 31) goto L112;
        r15.c(r93, r113, r35);
        goto L113
    L112:
        r93.onPull(r113, r35);
        goto L113
    L109:
        r113 = 0.0f;
    L113:
        r16 = r143;
    L100:
        r143 = true;
    L115:
        if (H.g(r7.f15923i) == false) goto L120;
        EdgeEffect r114 = r7.f15923i;
        if (r114 != null) goto L119;
        r114 = r7.a();
        r7.f15923i = r114;
    L119:
        float r94 = 0.0f;
        C(0.0f, r114, r12);
        r114.finish();
    L122:
        if (H.f(r7.f15920e) == false) goto L144;
        EdgeEffect r115 = r7.b();
        if (C(180.0f, r115, r12) == true) goto L128;
        if (r16 == true) goto L128;
        boolean r104 = false;
    L130:
        if (H.g(r7.f15920e) == false) goto L143;
        float r36 = C1243c.d(r52.e());
        EdgeEffect r136 = r7.f15923i;
        if (r136 != null) goto L134;
        r136 = r7.a();
        r7.f15923i = r136;
    L134:
        int r72 = Build.VERSION.SDK_INT;
        if (r72 < 31) goto L138;
        float r116 = r15.b(r115);
    L139:
        float r95 = 1 - r36;
        if (r72 < 31) goto L142;
        r15.c(r136, r116, r95);
        goto L143
    L142:
        r136.onPull(r116, r95);
        goto L143
    L138:
        r116 = r94;
    L143:
        r16 = r104;
    L128:
        r104 = true;
    L144:
        if (r16 == false) goto L146;
        r52.g();
    L146:
        if (r11 == false) goto L148;
        float r96 = 0.0f;
    L149:
        if (r8 == false) goto L151;
        float r37 = 0.0f;
    L152:
        Y0.k r117 = r20.getLayoutDirection();
        C1275c r53 = new C1275c();
        r53.f13040a = r12;
        long r73 = r42.z();
        Y0.b r43 = r22.f13598b.q();
        Y0.k r105 = r22.f13598b.x();
        l0.r r118 = r22.f13598b.o();
        long r122 = r22.f13598b.z();
        C1278f r144 = r22.f13598b;
        C1485b r152 = (C1485b) r144.f13046b;
        r144.K(r20);
        r144.M(r117);
        r144.J(r53);
        r144.N(r73);
        r144.f13046b = null;
        r53.p();
        ((C.y) r22.f13598b.f13045a).A(r96, r37);     // Catch: Throwable -> L161
        r20.a();     // Catch: Throwable -> L157
        float r119 = -r96;
        float r38 = -r37;
        ((C.y) r22.f13598b.f13045a).A(r119, r38);     // Catch: Throwable -> L161
        r53.m();
        C1278f r02 = r22.f13598b;
        r02.K(r43);
        r02.M(r105);
        r02.J(r118);
        r02.N(r122);
        r02.f13046b = r152;
        r1.i0.i(E());
        int r03 = r6.save();
        r6.translate(r119, r38);
        r1.i0.h(r6, E());
        r6.restoreToCount(r03);
        return;
    L157:
        th = move-exception;
        ((C.y) r22.f13598b.f13045a).A(-r96, -r37);     // Catch: Throwable -> L161
        throw th;     // Catch: Throwable -> L161
    L161:
        th = move-exception;
        r53.m();
        C1278f r120 = r22.f13598b;
        r120.K(r43);
        r120.M(r105);
        r120.J(r118);
        r120.N(r122);
        r120.f13046b = r152;
        throw th;
    L151:
        r37 = r18;
        goto L152
    L148:
        r96 = r18;
        goto L149
    L120:
        r94 = 0.0f;
        goto L122
    L57:
        r9.onPull(r134, r14);
        goto L61
    L53:
        r134 = 0.0f;
        goto L54
    L58:
        r18 = r33;
        goto L61
    L59:
        r18 = r33;
        r16 = false;
    L32:
        if (r8 == false) goto L34;
        r1.i0.j(E(), (D5.b.M(r33) * 2) + r6.getWidth(), r6.getHeight());
        goto L36
    L34:
        if (r11 == false) goto L164;
        r1.i0.j(E(), r6.getWidth(), (D5.b.M(r33) * 2) + r6.getHeight());
        goto L36
    L164:
        r20.a();
        return;
    L21:
        if (H.g(r7.j) == true) goto L28;
        if (H.f(r7.g) == true) goto L28;
        if (H.g(r7.f15924k) == true) goto L28;
        r11 = false;
        goto L29
    L10:
        if (H.g(r7.f15922h) == true) goto L17;
        if (H.f(r7.f15920e) == true) goto L17;
        if (H.g(r7.f15923i) == true) goto L17;
        r8 = false;
        goto L19
    L166:
        C1387b r121 = r20.f1091a;
        long r23 = r121.f13598b.z();
        C1807m r54 = this.f15913d;
        r54.l(r23);
        if (C1246f.e(r121.f13598b.z()) == false) goto L169;
        r20.a();
        return;
    L169:
        r20.a();
        r54.f16041c.getValue();
        Canvas r123 = AbstractC1276d.a(r121.f13598b.o());
        H r24 = this.f15914e;
        boolean r39 = H.f(r24.f15921f);
        A.h0 r62 = ((k0) this.f15915f).f16034b;
        boolean r74 = false;
        if (r39 == false) goto L172;
        boolean r310 = D(270.0f, I2.b.j(-C1246f.b(r20.e()), r20.t(r62.a(r20.getLayoutDirection()))), r24.c(), r123);
    L174:
        if (H.f(r24.f15919d) == false) goto L182;
        if (D(0.0f, I2.b.j(0.0f, r20.t(r62.f137b)), r24.e(), r123) == true) goto L180;
        if (r310 == true) goto L180;
        r310 = false;
    L180:
        r310 = true;
    L182:
        if (H.f(r24.g) == false) goto L190;
        EdgeEffect r82 = r24.d();
        int r1110 = D5.b.M(C1246f.d(r20.e()));
        if (D(90.0f, I2.b.j(0.0f, r20.t(r62.b(r20.getLayoutDirection())) + (-r1110)), r82, r123) == true) goto L188;
        if (r310 == true) goto L188;
        r310 = false;
    L188:
        r310 = true;
    L190:
        if (H.f(r24.f15920e) == true) goto L192;
    L196:
        if (r310 == false) goto L205;
        r54.g();
        return;
    L205:
        return;
    L192:
        if (D(180.0f, I2.b.j(-C1246f.d(r20.e()), (-C1246f.b(r20.e())) + r20.t(r62.f139d)), r24.b(), r123) == true) goto L194;
        if (r310 == true) goto L194;
    L195:
        r310 = r74;
    L194:
        r74 = true;
        goto L195
    L172:
        r310 = false;
        goto L174
    }

    @Override // e0.InterfaceC1006q
    public final /* synthetic */ InterfaceC1006q e(InterfaceC1006q r22) {
        int r02 = this.f15912c;
        return S0.r.d(this, r22);
    }

    @Override // e0.InterfaceC1006q
    public final Object i(Object r22, B5.e r32) {
        switch(this.f15912c) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return r32.invoke(r22, this);
    L7:
        return r32.invoke(r22, this);
    }

    public G(C1807m r22, H r32, k0 r42) {
        this.f15912c = 0;
        this.f15913d = r22;
        this.f15914e = r32;
        this.f15915f = r42;
    }
}
