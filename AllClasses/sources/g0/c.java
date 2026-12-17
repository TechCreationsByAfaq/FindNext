package g0;

import B3.RunnableC0079d;
import D0.AbstractC0124f;
import D0.d0;
import D3.i;
import E0.B;
import E0.C0177c1;
import E0.C0206p;
import E0.Q;
import E0.Y;
import H0.d;
import H0.e;
import H0.j;
import K0.g;
import K0.o;
import K0.r;
import K0.u;
import K2.h;
import L5.F;
import M0.C0327f;
import M0.G;
import T3.A;
import Y0.m;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.lifecycle.InterfaceC0689e;
import androidx.lifecycle.InterfaceC0703t;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import k0.C1244d;
import kotlin.jvm.internal.l;
import o5.C1514n;
import p5.AbstractC1545k;
import r.AbstractC1601j;
import r.C1597f;
import r.C1609r;
import r.C1610s;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class c implements InterfaceC0689e, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final B f12116a;

    /* renamed from: b, reason: collision with root package name */
    public final C0206p f12117b;

    /* renamed from: c, reason: collision with root package name */
    public e f12118c;

    /* renamed from: d, reason: collision with root package name */
    public final C1609r f12119d;

    /* renamed from: e, reason: collision with root package name */
    public final C1610s f12120e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12121f;

    /* renamed from: l, reason: collision with root package name */
    public int f12122l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12123m;

    /* renamed from: n, reason: collision with root package name */
    public final C1597f f12124n;

    /* renamed from: o, reason: collision with root package name */
    public final N5.c f12125o;

    /* renamed from: p, reason: collision with root package name */
    public final Handler f12126p;

    /* renamed from: q, reason: collision with root package name */
    public C1609r f12127q;

    /* renamed from: r, reason: collision with root package name */
    public long f12128r;

    /* renamed from: s, reason: collision with root package name */
    public final C1609r f12129s;

    /* renamed from: t, reason: collision with root package name */
    public C0177c1 f12130t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f12131u;

    /* renamed from: v, reason: collision with root package name */
    public final RunnableC0079d f12132v;

    public c(B r32, C0206p r42) {
        this.f12116a = r32;
        this.f12117b = r42;
        this.f12119d = new C1609r();
        this.f12120e = new C1610s();
        this.f12121f = 100;
        this.f12122l = 1;
        this.f12123m = true;
        this.f12124n = new C1597f(0);
        this.f12125o = I2.b.b(1, 6, null);
        this.f12126p = new Handler(Looper.getMainLooper());
        C1609r r43 = AbstractC1601j.f15031a;
        l.e(r43, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f12127q = r43;
        this.f12129s = new C1609r();
        o r33 = r32.getSemanticsOwner().a();
        l.e(r43, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f12130t = new C0177c1(r33, r43);
        this.f12132v = new RunnableC0079d(this, 24);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008d -> B:25:0x004e). Please report as a decompilation issue!!! */
    public final Object a(AbstractC1783c r9) {
        if ((r9 instanceof b) == false) goto L7;
        b r02 = (b) r9;
        int r12 = r02.f12115e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f12115e = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.f12113c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f12115e;
        if (r22 == 0) goto L22;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        N5.b r23 = r02.f12112b;
        c r52 = r02.f12111a;
        h.R(r92);     // Catch: Throwable -> L15
    L25:
        r02.f12111a = r52;     // Catch: Throwable -> L15
        r02.f12112b = r23;     // Catch: Throwable -> L15
        r02.f12115e = 1;     // Catch: Throwable -> L15
        r92 = r23.b(r02);     // Catch: Throwable -> L15
        if (r92 != r13) goto L29;
        return r13;
    L29:
        if (((Boolean) r92).booleanValue() == false) goto L39;
        r23.c();     // Catch: Throwable -> L15
        if (r52.i() == false) goto L34;
        r52.j();     // Catch: Throwable -> L15
    L34:
        if (r52.f12131u == true) goto L36;
        r52.f12131u = true;     // Catch: Throwable -> L15
        r52.f12126p.post(r52.f12132v);     // Catch: Throwable -> L15
    L36:
        r52.f12124n.clear();     // Catch: Throwable -> L15
        long r6 = r52.f12121f;     // Catch: Throwable -> L15
        r02.f12111a = r52;     // Catch: Throwable -> L15
        r02.f12112b = r23;     // Catch: Throwable -> L15
        r02.f12115e = 2;     // Catch: Throwable -> L15
        if (F.i(r6, r02) != r13) goto L25;
        return r13;
    L39:
        r52.f12124n.clear();
        return C1514n.f14137a;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        r23 = r02.f12112b;
        r52 = r02.f12111a;
        h.R(r92);     // Catch: Throwable -> L15
        goto L29
    L22:
        h.R(r92);
        N5.c r93 = this.f12125o;     // Catch: Throwable -> L42
        r93.getClass();     // Catch: Throwable -> L42
        r23 = new N5.b(r93);     // Catch: Throwable -> L42
        r52 = this;
    L42:
        th = th;
        r52 = this;
    L44:
        r52.f12124n.clear();
        throw th;
    L15:
        th = th;
    L7:
        r02 = new b(this, r9);
        goto L8
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final void b(InterfaceC0703t r12) {
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void c(InterfaceC0703t r12) {
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void d(InterfaceC0703t r12) {
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final /* synthetic */ void f(InterfaceC0703t r12) {
    }

    public final C1609r g() {
        if (this.f12123m == false) goto L6;
        this.f12123m = false;
        this.f12127q = Y.o(this.f12116a.getSemanticsOwner());
        this.f12128r = System.currentTimeMillis();
    L6:
        return this.f12127q;
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final void h(InterfaceC0703t r12) {
        this.f12118c = (e) this.f12117b.invoke();
        o(this.f12116a.getSemanticsOwner().a());
        j();
    }

    public final boolean i() {
        if (this.f12118c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void j() {
        e r12 = this.f12118c;
        if (r12 != null) goto L6;
        return;
    L6:
        if (Build.VERSION.SDK_INT >= 29) goto L8;
        return;
    L8:
        C1609r r22 = this.f12119d;
        int r42 = r22.f15053e;
        Object r52 = r12.f2761a;
        String r7 = "TREAT_AS_VIEW_TREE_APPEARED";
        char r14 = 7;
        long r15 = -9187201950435737472L;
        View r13 = r12.f2762b;
        if (r42 == 0) goto L41;
        ArrayList r43 = new ArrayList();
        Object[] r32 = r22.f15051c;
        long[] r9 = r22.f15049a;
        int r10 = r9.length - 2;
        if (r10 < 0) goto L25;
        int r11 = 0;
    L13:
        long r122 = r9[r11];
        String r222 = r7;
        if (((((~r122) << 7) & r122) & r15) == r15) goto L23;
        int r6 = 8 - ((~(r11 - r10)) >>> 31);
        int r72 = 0;
    L16:
        if (r72 >= r6) goto L22;
        if ((r122 & 255) >= 128) goto L20;
        r43.add((j) r32[(r11 << 3) + r72]);
    L20:
        r122 = r122 >> 8;
        r72 = r72 + 1;
        goto L16
    L22:
        if (r6 == 8) goto L23;
    L26:
        ArrayList r33 = new ArrayList(r43.size());
        int r62 = r43.size();
        int r73 = 0;
    L27:
        if (r73 >= r62) goto L29;
        r33.add(((j) r43.get(r73)).f2763a);
        r73 = r73 + 1;
        goto L27
    L29:
        int r44 = Build.VERSION.SDK_INT;
        if (r44 < 34) goto L34;
        d.a(Q.e(r52), r33);
    L32:
        r7 = r222;
    L40:
        r22.a();
        goto L41
    L34:
        if (r44 < 29) goto L32;
        ViewStructure r45 = H0.c.b(Q.e(r52), r13);
        H0.b.a(r45).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
        H0.c.d(Q.e(r52), r45);
        int r46 = 0;
    L37:
        if (r46 >= r33.size()) goto L39;
        H0.c.d(Q.e(r52), (ViewStructure) r33.get(r46));
        r46 = r46 + 1;
        goto L37
    L39:
        ViewStructure r34 = H0.c.b(Q.e(r52), r13);
        r7 = r222;
        H0.b.a(r34).putBoolean(r7, true);
        H0.c.d(Q.e(r52), r34);
    L23:
        if (r11 == r10) goto L26;
        r11 = r11 + 1;
        r7 = r222;
        r15 = -9187201950435737472L;
        goto L13
    L25:
        r222 = "TREAT_AS_VIEW_TREE_APPEARED";
    L41:
        C1610s r23 = this.f12120e;
        if (r23.f15058d == 0) goto L85;
        ArrayList r35 = new ArrayList();
        int[] r47 = r23.f15056b;
        long[] r63 = r23.f15055a;
        int r92 = r63.length - 2;
        if (r92 < 0) goto L60;
        int r102 = 0;
    L46:
        long r112 = r63[r102];
        long[] r132 = r63;
        String r223 = r7;
        if (((((~r112) << r14) & r112) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L58;
        int r64 = 8 - ((~(r102 - r92)) >>> 31);
        int r74 = 0;
    L49:
        if (r74 >= r64) goto L55;
        if ((r112 & 255) >= 128) goto L53;
        r35.add(Integer.valueOf(r47[(r102 << 3) + r74]));
    L53:
        r112 = r112 >> 8;
        r74 = r74 + 1;
        goto L49
    L55:
        if (r64 == 8) goto L58;
    L61:
        ArrayList r48 = new ArrayList(r35.size());
        int r65 = r35.size();
        int r75 = 0;
    L62:
        if (r75 >= r65) goto L64;
        r48.add(Long.valueOf(((Number) r35.get(r75)).intValue()));
        r75 = r75 + 1;
        goto L62
    L64:
        long[] r36 = AbstractC1545k.K0(r48);
        int r49 = Build.VERSION.SDK_INT;
        if (r49 < 34) goto L68;
        ContentCaptureSession r410 = Q.e(r52);
        H0.a r16 = A.x(r13);
        Objects.requireNonNull(r16);
        H0.c.f(r410, i.h(r16.f2760a), r36);
    L70:
        r23.b();
        return;
    L68:
        if (r49 < 29) goto L70;
        ViewStructure r411 = H0.c.b(Q.e(r52), r13);
        H0.b.a(r411).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
        H0.c.d(Q.e(r52), r411);
        ContentCaptureSession r412 = Q.e(r52);
        H0.a r66 = A.x(r13);
        Objects.requireNonNull(r66);
        H0.c.f(r412, i.h(r66.f2760a), r36);
        ViewStructure r17 = H0.c.b(Q.e(r52), r13);
        H0.b.a(r17).putBoolean(r223, true);
        H0.c.d(Q.e(r52), r17);
    L58:
        if (r102 == r92) goto L61;
        r102 = r102 + 1;
        r63 = r132;
        r7 = r223;
        r14 = 7;
        goto L46
    L60:
        r223 = r7;
        goto L61
    }

    @Override // androidx.lifecycle.InterfaceC0689e
    public final void k(InterfaceC0703t r12) {
        p(this.f12116a.getSemanticsOwner().a());
        j();
        this.f12118c = null;
    }

    public final void l(o r19, C0177c1 r20) {
        List r32 = o.h(r19, 4);
        int r42 = r32.size();
        int r52 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r42) goto L11;
        o r7 = (o) r32.get(r6);
        if (g().b(r7.g) == false) goto L10;
        if (r20.f2027b.c(r7.g) == true) goto L10;
        o(r7);
    L10:
        r6 = r6 + 1;
        goto L3
    L11:
        C1609r r33 = this.f12129s;
        int[] r43 = r33.f15050b;
        long[] r62 = r33.f15049a;
        int r72 = r62.length - 2;
        if (r72 < 0) goto L30;
        int r8 = 0;
    L14:
        long r9 = r62[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L28;
        int r11 = 8 - ((~(r8 - r72)) >>> 31);
        int r13 = 0;
    L17:
        if (r13 >= r11) goto L27;
        if ((255 & r9) >= 128) goto L26;
        int r14 = r43[(r8 << 3) + r13];
        if (g().b(r14) == true) goto L26;
        C1609r r15 = this.f12119d;
        if (r15.c(r14) == false) goto L25;
        r15.h(r14);
        goto L26
    L25:
        this.f12120e.a(r14);
    L26:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L17
    L27:
        if (r11 != 8) goto L30;
    L28:
        if (r8 == r72) goto L30;
        r8 = r8 + 1;
    L30:
        List r12 = o.h(r19, 4);
        int r22 = r12.size();
    L31:
        if (r52 >= r22) goto L42;
        o r44 = (o) r12.get(r52);
        if (g().b(r44.g) == false) goto L41;
        int r63 = r44.g;
        if (r33.b(r63) == false) goto L41;
        Object r64 = r33.f(r63);
        if (r64 == null) goto L39;
        l(r44, (C0177c1) r64);
        goto L41
    L39:
        D5.b.Q("node not present in pruned tree before this change");
        throw null;
    L41:
        r52 = r52 + 1;
        goto L31
    }

    public final void m(int r6, String r7) {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 >= 29) goto L5;
        return;
    L5:
        e r22 = this.f12118c;
        if (r22 != null) goto L8;
        return;
    L8:
        AutofillId r62 = r22.a(r6);
        if (r62 == null) goto L13;
        if (r02 < 29) goto L15;
        H0.c.e(Q.e(r22.f2761a), r62, r7);
        return;
    L15:
        return;
    L13:
        D5.b.Q("Invalid content capture ID");
        throw null;
    }

    public final void n(o r22, C0177c1 r23) {
        C1610s r32 = new C1610s();
        List r52 = o.h(r22, 4);
        int r6 = r52.size();
        int r8 = 0;
    L3:
        N5.c r9 = this.f12125o;
        C1514n r10 = C1514n.f14137a;
        C1597f r11 = this.f12124n;
        D0.F r12 = r22.f3376c;
        if (r8 >= r6) goto L15;
        o r13 = (o) r52.get(r8);
        if (g().b(r13.g) == false) goto L14;
        C1610s r14 = r23.f2027b;
        int r132 = r13.g;
        if (r14.c(r132) == false) goto L10;
        r32.a(r132);
        goto L14
    L10:
        if (r11.add(r12) == false) goto L61;
        r9.g(r10);
        return;
    L61:
        return;
    L14:
        r8 = r8 + 1;
        goto L3
    L15:
        C1610s r24 = r23.f2027b;
        int[] r53 = r24.f15056b;
        long[] r25 = r24.f15055a;
        int r62 = r25.length - 2;
        if (r62 < 0) goto L36;
        int r82 = 0;
    L18:
        long r133 = r25[r82];
        int[] r232 = r53;
        if (((((~r133) << 7) & r133) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L34;
        int r42 = 8 - ((~(r82 - r62)) >>> 31);
        int r7 = 0;
    L21:
        if (r7 >= r42) goto L31;
        if ((r133 & 255) >= 128) goto L30;
        if (r32.c(r232[(r82 << 3) + r7]) == true) goto L30;
        if (r11.add(r12) == false) goto L62;
        r9.g(r10);
        return;
    L62:
        return;
    L30:
        r133 = r133 >> 8;
        r7 = r7 + 1;
        goto L21
    L31:
        if (r42 != 8) goto L36;
    L34:
        if (r82 == r62) goto L36;
        r82 = r82 + 1;
        r53 = r232;
    L36:
        List r15 = o.h(r22, 4);
        int r26 = r15.size();
        int r72 = 0;
    L37:
        if (r72 >= r26) goto L46;
        o r33 = (o) r15.get(r72);
        if (g().b(r33.g) == false) goto L45;
        Object r43 = this.f12129s.f(r33.g);
        if (r43 == null) goto L43;
        n(r33, (C0177c1) r43);
        goto L45
    L43:
        D5.b.Q("node not present in pruned tree before this change");
        throw null;
    L45:
        r72 = r72 + 1;
        goto L37
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(o r21) {
        if (i() == true) goto L5;
        return;
    L5:
        K0.j r22 = r21.f3377d;
        u r32 = r.f3422w;
        LinkedHashMap r23 = r22.f3366a;
        Object r33 = r23.get(r32);
        d0 r42 = null;
        if (r33 != null) goto L8;
        r33 = null;
    L8:
        Boolean r34 = (Boolean) r33;
        int r6 = 1;
        if (this.f12122l != 1) goto L21;
        if (l.c(r34, Boolean.TRUE) == false) goto L21;
        Object r24 = r23.get(K0.i.f3350k);
        if (r24 != null) goto L15;
        r24 = null;
    L15:
        K0.a r25 = (K0.a) r24;
        if (r25 == null) goto L32;
        B5.c r26 = (B5.c) r25.f3331b;
        if (r26 == null) goto L32;
        Boolean r27 = (Boolean) r26.invoke(Boolean.FALSE);
    L32:
        e r28 = this.f12118c;
        int r7 = r21.g;
        if (r28 == null) goto L105;
        int r8 = Build.VERSION.SDK_INT;
        if (r8 < 29) goto L105;
        H0.a r10 = A.x(this.f12116a);
        if (r10 == null) goto L105;
        if (r21.j() == null) goto L46;
        AutofillId r102 = r28.a(r11.g);
        if (r102 == null) goto L105;
    L47:
        long r11 = r7;
        if (r8 < 29) goto L50;
        j r82 = new j(H0.c.c(Q.e(r28.f2761a), r102, r11));
    L51:
        if (r82 == 0) goto L105;
        u r29 = r.f3397C;
        K0.j r9 = r21.f3377d;
        LinkedHashMap r103 = r9.f3366a;
        if (r103.containsKey(r29) == true) goto L105;
        ViewStructure r112 = r82.f2763a;
        Bundle r210 = H0.i.a(r112);
        if (r210 == null) goto L59;
        r210.putLong("android.view.contentcapture.EventTimestamp", this.f12128r);
    L59:
        Object r211 = r103.get(r.f3419t);
        if (r211 != null) goto L62;
        r211 = null;
    L62:
        String r212 = (String) r211;
        if (r212 == null) goto L65;
        r112.setId(r7, null, null, r212);
    L65:
        Object r213 = r103.get(r.f3420u);
        if (r213 != null) goto L68;
        r213 = null;
    L68:
        List r214 = (List) r213;
        ViewStructure r13 = r82.f2763a;
        if (r214 == null) goto L71;
        H0.i.b(r13, "android.widget.TextView");
        H0.i.e(r13, v0.c.G("\n", r214));
    L71:
        Object r215 = r103.get(r.f3423x);
        if (r215 != null) goto L74;
        r215 = null;
    L74:
        C0327f r216 = (C0327f) r215;
        if (r216 == null) goto L77;
        H0.i.b(r13, "android.widget.EditText");
        H0.i.e(r13, r216);
    L77:
        Object r217 = r103.get(r.f3402a);
        if (r217 != null) goto L80;
        r217 = null;
    L80:
        List r218 = (List) r217;
        if (r218 == null) goto L83;
        H0.i.c(r112, v0.c.G("\n", r218));
    L83:
        Object r219 = r103.get(r.f3418s);
        if (r219 != null) goto L86;
        r219 = null;
    L86:
        g r220 = (g) r219;
        if (r220 == null) goto L91;
        String r221 = Y.A(r220.f3338a);
        if (r221 == null) goto L91;
        H0.i.b(r13, r221);
    L91:
        G r222 = Y.q(r9);
        if (r222 == null) goto L94;
        M0.F r223 = r222.f3702a;
        float r92 = m.c(r223.f3695b.f3716a.f3674b);
        Y0.b r224 = r223.g;
        H0.i.f(r112, r224.n() * (r224.b() * r92), 0, 0, 0);
    L94:
        o r225 = r21.j();
        C1244d r93 = C1244d.f12874e;
        if (r225 == null) goto L104;
        d0 r104 = r21.c();
        if (r104 == null) goto L104;
        if (r104.D0().f11180r == false) goto L102;
        r42 = r104;
    L102:
        if (r42 == null) goto L104;
        r93 = AbstractC0124f.t(r225.f3374a, 8).m(r42, true);
    L104:
        H0.i.d(r112, (int) r93.f12875a, (int) r93.f12876b, 0, 0, (int) r93.c(), (int) r93.b());
        r42 = r82;
        goto L105
    L50:
        r82 = 0;
        goto L51
    L46:
        r102 = i.h(r10.f2760a);
    L105:
        if (r42 == null) goto L124;
        C1610s r226 = this.f12120e;
        if (r226.c(r7) == false) goto L123;
        int r43 = (-862048943) * r7;
        int r44 = r43 ^ (r43 << 16);
        int r83 = r44 & 127;
        int r94 = r226.f15057c;
        int r45 = (r44 >>> 7) & r94;
        int r105 = 0;
    L110:
        long[] r113 = r226.f15055a;
        int r12 = r45 >> 3;
        int r132 = (r45 & 7) << 3;
        long r52 = (((-r132) >> 63) & (r113[r12 + r6] << (64 - r132))) | (r113[r12] >>> r132);
        long r114 = (r83 * 72340172838076673L) ^ r52;
        long r115 = ((~r114) & (r114 - 72340172838076673L)) & (-9187201950435737472L);
    L112:
        if (r115 == 0) goto L118;
        int r15 = ((Long.numberOfTrailingZeros(r115) >> 3) + r45) & r94;
        if (r226.f15056b[r15] == r7) goto L120;
        r115 = r115 & (r115 - 1);
    L120:
        if (r15 < 0) goto L124;
        r226.f(r15);
        goto L124
    L118:
        if (((r52 & ((~r52) << 6)) & (-9187201950435737472L)) != 0) goto L119;
        r105 = r105 + 8;
        r45 = (r45 + r105) & r94;
        r6 = 1;
        goto L110
    L119:
        r15 = -1;
        goto L120
    L123:
        this.f12119d.i(r7, r42);
    L124:
        List r14 = o.h(r21, 4);
        int r227 = r14.size();
        int r53 = 0;
    L125:
        if (r53 >= r227) goto L127;
        o((o) r14.get(r53));
        r53 = r53 + 1;
        goto L125
    L127:
        return;
    L21:
        if (this.f12122l != 2) goto L32;
        if (l.c(r34, Boolean.FALSE) == false) goto L32;
        Object r228 = r23.get(K0.i.f3350k);
        if (r228 != null) goto L27;
        r228 = null;
    L27:
        K0.a r229 = (K0.a) r228;
        if (r229 == null) goto L32;
        B5.c r230 = (B5.c) r229.f3331b;
        if (r230 == null) goto L32;
        Boolean r231 = (Boolean) r230.invoke(Boolean.TRUE);
        goto L32
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r22) {
        this.f12126p.removeCallbacks(this.f12132v);
        this.f12118c = null;
    }

    public final void p(o r42) {
        if (i() == true) goto L5;
        return;
    L5:
        int r02 = r42.g;
        C1609r r12 = this.f12119d;
        if (r12.c(r02) == false) goto L8;
        r12.h(r02);
    L9:
        List r43 = o.h(r42, 4);
        int r03 = r43.size();
        int r13 = 0;
    L10:
        if (r13 >= r03) goto L12;
        p((o) r43.get(r13));
        r13 = r13 + 1;
        goto L10
    L12:
        return;
    L8:
        this.f12120e.a(r02);
        goto L9
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r12) {
    }
}
