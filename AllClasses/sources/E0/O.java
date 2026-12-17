package E0;

import B3.RunnableC0079d;
import C.C0110l;
import M0.C0327f;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import k0.C1243c;
import k0.C1244d;
import o5.C1507g;
import o5.C1514n;
import o5.InterfaceC1503c;
import p5.AbstractC1544j;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1550p;
import r.AbstractC1600i;
import r.AbstractC1601j;
import r.AbstractC1602k;
import r.C1591I;
import r.C1597f;
import r.C1607p;
import r.C1608q;
import r.C1609r;
import r.C1610s;
import r1.C1644b;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class O extends C1644b {
    public static final C1608q N = null;

    /* renamed from: A, reason: collision with root package name */
    public C1609r f1885A;

    /* renamed from: B, reason: collision with root package name */
    public final C1610s f1886B;

    /* renamed from: C, reason: collision with root package name */
    public final C1607p f1887C;

    /* renamed from: D, reason: collision with root package name */
    public final C1607p f1888D;

    /* renamed from: E, reason: collision with root package name */
    public final String f1889E;

    /* renamed from: F, reason: collision with root package name */
    public final String f1890F;

    /* renamed from: G, reason: collision with root package name */
    public final B.O f1891G;

    /* renamed from: H, reason: collision with root package name */
    public final C1609r f1892H;

    /* renamed from: I, reason: collision with root package name */
    public C0177c1 f1893I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f1894J;

    /* renamed from: K, reason: collision with root package name */
    public final RunnableC0079d f1895K;
    public final ArrayList L;
    public final L M;

    /* renamed from: d, reason: collision with root package name */
    public final B f1896d;

    /* renamed from: e, reason: collision with root package name */
    public int f1897e;

    /* renamed from: f, reason: collision with root package name */
    public final L f1898f;
    public final AccessibilityManager g;

    /* renamed from: h, reason: collision with root package name */
    public long f1899h;

    /* renamed from: i, reason: collision with root package name */
    public final C f1900i;
    public final D j;

    /* renamed from: k, reason: collision with root package name */
    public List f1901k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f1902l;

    /* renamed from: m, reason: collision with root package name */
    public final H f1903m;

    /* renamed from: n, reason: collision with root package name */
    public int f1904n;

    /* renamed from: o, reason: collision with root package name */
    public s1.i f1905o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1906p;

    /* renamed from: q, reason: collision with root package name */
    public final C1609r f1907q;

    /* renamed from: r, reason: collision with root package name */
    public final C1609r f1908r;

    /* renamed from: s, reason: collision with root package name */
    public final C1591I f1909s;

    /* renamed from: t, reason: collision with root package name */
    public final C1591I f1910t;

    /* renamed from: u, reason: collision with root package name */
    public int f1911u;

    /* renamed from: v, reason: collision with root package name */
    public Integer f1912v;

    /* renamed from: w, reason: collision with root package name */
    public final C1597f f1913w;

    /* renamed from: x, reason: collision with root package name */
    public final N5.c f1914x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f1915y;

    /* renamed from: z, reason: collision with root package name */
    public J f1916z;

    static {
        int[] r12 = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int r22 = AbstractC1600i.f15030a;
        C1608q r23 = new C1608q(32);
        int r32 = r23.f15048b;
        if (r32 < 0) goto L9;
        int r42 = r32 + 32;
        r23.b(r42);
        int[] r52 = r23.f15047a;
        int r6 = r23.f15048b;
        if (r32 == r6) goto L7;
        AbstractC1544j.V(r42, r32, r6, r52, r52);
    L7:
        AbstractC1544j.Z(r32, 0, 12, r12, r52);
        r23.f15048b += 32;
        N = r23;
        return;
    L9:
        StringBuilder r13 = f5.f.u("Index ", r32, " must be in 0..");
        r13.append(r23.f15048b);
        throw new IndexOutOfBoundsException(r13.toString());
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [E0.C] */
    /* JADX WARN: Type inference failed for: r2v5, types: [E0.D] */
    public O(B r52) {
        this.f1896d = r52;
        this.f1897e = Integer.MIN_VALUE;
        this.f1898f = new L(this, 0);
        Object r12 = r52.getContext().getSystemService("accessibility");
        kotlin.jvm.internal.l.e(r12, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager r13 = (AccessibilityManager) r12;
        this.g = r13;
        this.f1899h = 100;
        this.f1900i = new C(this);
        this.j = new D(this);
        this.f1901k = r13.getEnabledAccessibilityServiceList(-1);
        this.f1902l = new Handler(Looper.getMainLooper());
        this.f1903m = new H(this);
        this.f1904n = Integer.MIN_VALUE;
        this.f1907q = new C1609r();
        this.f1908r = new C1609r();
        this.f1909s = new C1591I(0);
        this.f1910t = new C1591I(0);
        this.f1911u = -1;
        this.f1913w = new C1597f(0);
        this.f1914x = I2.b.b(1, 6, null);
        this.f1915y = true;
        C1609r r02 = AbstractC1601j.f15031a;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f1885A = r02;
        this.f1886B = new C1610s();
        this.f1887C = new C1607p();
        this.f1888D = new C1607p();
        this.f1889E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f1890F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f1891G = new B.O(15);
        this.f1892H = new C1609r();
        K0.o r32 = r52.getSemanticsOwner().a();
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f1893I = new C0177c1(r32, r02);
        r52.addOnAttachStateChangeListener(new E(this, 0));
        this.f1895K = new RunnableC0079d(this, 5);
        this.L = new ArrayList();
        this.M = new L(this, 1);
    }

    public static /* synthetic */ void D(O r12, int r22, int r32, Integer r42, int r52) {
        if ((r52 & 4) == 0) goto L5;
        r42 = null;
    L5:
        r12.C(r22, r32, r42, null);
    }

    public static CharSequence L(CharSequence r32) {
        if (r32.length() == 0) goto L7;
        int r12 = 100000;
        if (r32.length() <= 100000) goto L7;
        if (Character.isHighSurrogate(r32.charAt(99999)) == true) goto L11;
    L13:
        CharSequence r33 = r32.subSequence(0, r12);
        kotlin.jvm.internal.l.e(r33, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return r33;
    L11:
        if (Character.isLowSurrogate(r32.charAt(100000)) == false) goto L13;
        r12 = 99999;
    L7:
        return r32;
    }

    public static boolean p(K0.o r6) {
        K0.j r02 = r6.f3377d;
        Object r03 = r02.f3366a.get(K0.r.f3396B);
        Object r12 = null;
        if (r03 != null) goto L5;
        r03 = null;
    L5:
        L0.a r04 = (L0.a) r03;
        K0.u r22 = K0.r.f3418s;
        LinkedHashMap r62 = r6.f3377d.f3366a;
        Object r23 = r62.get(r22);
        if (r23 != null) goto L8;
        r23 = null;
    L8:
        K0.g r24 = (K0.g) r23;
        boolean r32 = true;
        boolean r42 = false;
        if (r04 == null) goto L11;
        boolean r05 = true;
    L12:
        Object r63 = r62.get(K0.r.f3395A);
        if (r63 == null) goto L17;
        r12 = r63;
    L17:
        if (((Boolean) r12) == null) goto L26;
        if (r24 == null) goto L21;
        r42 = K0.g.a(r24.f3338a, 4);
    L21:
        if (r42 == false) goto L25;
        r32 = r05;
    L25:
        return r32;
    L26:
        return r05;
    L11:
        r05 = false;
        goto L12
    }

    public static C0327f r(K0.o r32) {
        K0.j r02 = r32.f3377d;
        Object r03 = r02.f3366a.get(K0.r.f3423x);
        C0327f r12 = null;
        if (r03 != null) goto L5;
        r03 = null;
    L5:
        C0327f r04 = (C0327f) r03;
        Object r33 = r32.f3377d.f3366a.get(K0.r.f3420u);
        if (r33 != null) goto L8;
        r33 = null;
    L8:
        List r34 = (List) r33;
        if (r34 == null) goto L11;
        r12 = (C0327f) AbstractC1545k.v0(r34);
    L11:
        if (r04 == null) goto L13;
        return r04;
    L13:
        return r12;
    }

    public static String s(K0.o r42) {
        if (r42 != null) goto L5;
        return null;
    L5:
        K0.u r12 = K0.r.f3402a;
        K0.j r43 = r42.f3377d;
        LinkedHashMap r22 = r43.f3366a;
        if (r22.containsKey(r12) == true) goto L8;
        K0.u r44 = K0.r.f3423x;
        if (r22.containsKey(r44) == false) goto L18;
        Object r45 = r22.get(r44);
        if (r45 != null) goto L14;
        r45 = null;
    L14:
        C0327f r46 = (C0327f) r45;
        if (r46 != null) goto L17;
        return null;
    L17:
        return r46.f3739a;
    L18:
        Object r47 = r22.get(K0.r.f3420u);
        if (r47 != null) goto L21;
        r47 = null;
    L21:
        List r48 = (List) r47;
        if (r48 == null) goto L28;
        C0327f r49 = (C0327f) AbstractC1545k.v0(r48);
        if (r49 != null) goto L26;
        return null;
    L26:
        return r49.f3739a;
    L28:
        return null;
    L8:
        return v0.c.G(",", (List) r43.e(r12));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r3v2, types: [B5.a, kotlin.jvm.internal.m] */
    public static final boolean w(K0.h r32, float r42) {
        ?? r22 = r32.f3339a;
        if (r42 >= 0.0f) goto L7;
        if (((Number) r22.invoke()).floatValue() <= 0.0f) goto L7;
    L10:
        return true;
    L7:
        if (r42 > 0.0f) goto L9;
    L11:
        return false;
    L9:
        if (((Number) r22.invoke()).floatValue() >= ((Number) r32.f3340b.invoke()).floatValue()) goto L11;
        goto L10
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r3v1, types: [B5.a, kotlin.jvm.internal.m] */
    public static final boolean x(K0.h r32) {
        ?? r02 = r32.f3339a;
        if (((Number) r02.invoke()).floatValue() <= 0.0f) goto L5;
        return true;
    L5:
        ((Number) r02.invoke()).floatValue();
        ((Number) r32.f3340b.invoke()).floatValue();
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r2v1, types: [B5.a, kotlin.jvm.internal.m] */
    public static final boolean y(K0.h r22) {
        ?? r02 = r22.f3339a;
        if (((Number) r02.invoke()).floatValue() >= ((Number) r22.f3340b.invoke()).floatValue()) goto L5;
        return true;
    L5:
        ((Number) r02.invoke()).floatValue();
        return false;
    }

    public final void A(K0.o r20, C0177c1 r21) {
        int[] r32 = AbstractC1602k.f15032a;
        C1610s r33 = new C1610s();
        List r52 = K0.o.h(r20, 4);
        int r6 = r52.size();
        int r7 = 0;
        int r8 = 0;
    L3:
        D0.F r9 = r20.f3376c;
        if (r8 >= r6) goto L13;
        K0.o r10 = (K0.o) r52.get(r8);
        if (o().b(r10.g) == false) goto L12;
        C1610s r11 = r21.f2027b;
        int r102 = r10.g;
        if (r11.c(r102) == false) goto L9;
        r33.a(r102);
        goto L12
    L9:
        v(r9);
        return;
    L12:
        r8 = r8 + 1;
        goto L3
    L13:
        C1610s r22 = r21.f2027b;
        int[] r53 = r22.f15056b;
        long[] r23 = r22.f15055a;
        int r62 = r23.length - 2;
        if (r62 < 0) goto L30;
        int r82 = 0;
    L16:
        long r103 = r23[r82];
        if (((((~r103) << 7) & r103) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L28;
        int r12 = 8 - ((~(r82 - r62)) >>> 31);
        int r14 = 0;
    L19:
        if (r14 >= r12) goto L27;
        if ((255 & r103) >= 128) goto L26;
        if (r33.c(r53[(r82 << 3) + r14]) == true) goto L26;
        v(r9);
        return;
    L26:
        r103 = r103 >> 8;
        r14 = r14 + 1;
        goto L19
    L27:
        if (r12 != 8) goto L30;
    L28:
        if (r82 == r62) goto L30;
        r82 = r82 + 1;
    L30:
        List r13 = K0.o.h(r20, 4);
        int r24 = r13.size();
    L31:
        if (r7 >= r24) goto L36;
        K0.o r34 = (K0.o) r13.get(r7);
        if (o().b(r34.g) == false) goto L35;
        Object r42 = this.f1892H.f(r34.g);
        kotlin.jvm.internal.l.d(r42);
        A(r34, (C0177c1) r42);
    L35:
        r7 = r7 + 1;
        goto L31
    }

    public final boolean B(AccessibilityEvent r42) {
        if (t() == true) goto L6;
        return false;
    L6:
        if (r42.getEventType() != 2048) goto L8;
    L9:
        this.f1906p = true;
    L16:
        boolean r43 = ((Boolean) this.f1898f.invoke(r42)).booleanValue();     // Catch: Throwable -> L13
        this.f1906p = false;
        return r43;
    L13:
        th = move-exception;
        this.f1906p = false;
        throw th;
    L8:
        if (r42.getEventType() != 32768) goto L16;
        goto L9
    }

    public final boolean C(int r22, int r32, Integer r42, List r52) {
        if (r22 != Integer.MIN_VALUE) goto L5;
        return false;
    L5:
        if (t() == false) goto L23;
        AccessibilityEvent r23 = j(r22, r32);
        if (r42 == null) goto L10;
        r23.setContentChangeTypes(r42.intValue());
    L10:
        if (r52 == null) goto L12;
        r23.setContentDescription(v0.c.G(",", r52));
    L12:
        Trace.beginSection("sendEvent");
        boolean r24 = B(r23);     // Catch: Throwable -> L16
        Trace.endSection();
        return r24;
    L16:
        th = move-exception;
        Trace.endSection();
        throw th;
    L23:
        return false;
    }

    public final void E(int r22, int r32, String r42) {
        AccessibilityEvent r23 = j(z(r22), 32);
        r23.setContentChangeTypes(r32);
        if (r42 == null) goto L5;
        r23.getText().add(r42);
    L5:
        B(r23);
    }

    public final void F(int r7) {
        J r02 = this.f1916z;
        if (r02 == null) goto L10;
        K0.o r12 = r02.f1829a;
        if (r7 == r12.g) goto L8;
        return;
    L8:
        if ((SystemClock.uptimeMillis() - r02.f1834f) > 1000) goto L10;
        AccessibilityEvent r72 = j(z(r12.g), 131072);
        r72.setFromIndex(r02.f1832d);
        r72.setToIndex(r02.f1833e);
        r72.setAction(r02.f1830b);
        r72.setMovementGranularity(r02.f1831c);
        r72.getText().add(s(r12));
        B(r72);
    L10:
        this.f1916z = null;
    }

    public final void G(C1609r r40) {
        C1609r r7 = r40;
        ArrayList r9 = this.L;
        ArrayList r8 = new ArrayList(r9);
        r9.clear();
        int[] r10 = r7.f15050b;
        long[] r11 = r7.f15049a;
        int r13 = r11.length - 2;
        if (r13 < 0) goto L275;
        int r15 = 0;
    L5:
        long r02 = r11[r15];
        if (((((~r02) << 7) & r02) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L272;
        int r52 = 8;
        int r42 = 8 - ((~(r15 - r13)) >>> 31);
        long r16 = r02;
        int r32 = 0;
    L8:
        if (r32 >= r42) goto L269;
        if ((r16 & 255) >= 128) goto L267;
        int r22 = r10[(r15 << 3) + r32];
        C0177c1 r12 = (C0177c1) this.f1892H.f(r22);
        if (r12 == null) goto L267;
        C0180d1 r03 = (C0180d1) r7.f(r22);
        if (r03 == null) goto L17;
        K0.o r04 = r03.f2032a;
    L18:
        if (r04 == null) goto L265;
        K0.j r122 = r04.f3377d;
        Iterator r20 = r122.iterator();
        boolean r21 = false;
    L20:
        boolean r222 = r20.hasNext();
        K0.j r14 = r12.f2026a;
        if (r222 == false) goto L253;
        Map.Entry r223 = (Map.Entry) r20.next();
        Object r53 = r223.getKey();
        C0177c1 r27 = r12;
        K0.u r17 = K0.r.f3414o;
        if (kotlin.jvm.internal.l.c(r53, r17) == true) goto L28;
        int r28 = r32;
        if (kotlin.jvm.internal.l.c(r223.getKey(), K0.r.f3415p) == true) goto L29;
        boolean r54 = false;
    L40:
        LinkedHashMap r33 = r14.f3366a;
        if (r54 == true) goto L49;
        Object r55 = r223.getValue();
        Object r142 = r33.get((K0.u) r223.getKey());
        if (r142 != null) goto L46;
        r142 = null;
    L46:
        if (kotlin.jvm.internal.l.c(r55, r142) == false) goto L49;
    L47:
        int r143 = r22;
        ArrayList r31 = r8;
        int[] r322 = r10;
        long[] r37 = r11;
        int r38 = r13;
        C0177c1 r19 = r27;
        int r272 = r28;
        char r132 = '\b';
        K0.o r102 = r04;
    L48:
        int r05 = r42;
    L223:
        r42 = r05;
        r04 = r102;
        r22 = r143;
        r12 = r19;
        r32 = r272;
        r8 = r31;
        r10 = r322;
        r11 = r37;
        r13 = r38;
    L49:
        K0.u r56 = (K0.u) r223.getKey();
        K0.u r144 = K0.r.f3405d;
        if (kotlin.jvm.internal.l.c(r56, r144) == true) goto L51;
        if (kotlin.jvm.internal.l.c(r56, K0.r.f3403b) == false) goto L57;
        boolean r145 = true;
    L59:
        if (r145 == true) goto L60;
        int r30 = r42;
        if (kotlin.jvm.internal.l.c(r56, K0.r.f3404c) == true) goto L63;
        K0.u r43 = K0.r.f3395A;
        boolean r146 = kotlin.jvm.internal.l.c(r56, r43);
        D0.F r72 = r04.f3376c;
        r31 = r8;
        LinkedHashMap r82 = r122.f3366a;
        r322 = r10;
        if (r146 == true) goto L67;
        if (kotlin.jvm.internal.l.c(r56, K0.r.f3402a) == true) goto L104;
        K0.u r44 = K0.r.f3423x;
        String r29 = "";
        if (kotlin.jvm.internal.l.c(r56, r44) == true) goto L108;
        r102 = r04;
        r143 = r22;
        r37 = r11;
        r38 = r13;
        r272 = r28;
        r05 = r30;
        K0.u r23 = K0.r.f3424y;
        boolean r192 = kotlin.jvm.internal.l.c(r56, r23);
        int r112 = r102.g;
        if (r192 == true) goto L167;
        r19 = r27;
        r132 = '\b';
        if (kotlin.jvm.internal.l.c(r56, r17) == false) goto L180;
        boolean r24 = true;
    L181:
        if (r24 == true) goto L182;
        if (kotlin.jvm.internal.l.c(r56, K0.r.f3410k) == true) goto L201;
        K0.u r18 = K0.i.f3361v;
        if (kotlin.jvm.internal.l.c(r56, r18) == false) goto L232;
        List r25 = (List) r122.e(r18);
        Object r110 = r33.get(r18);
        if (r110 != null) goto L210;
        r110 = null;
    L210:
        List r111 = (List) r110;
        if (r111 != null) goto L212;
        if (r25.isEmpty() == true) goto L223;
        r42 = r05;
        r04 = r102;
        r22 = r143;
        r12 = r19;
        r32 = r272;
        r8 = r31;
        r10 = r322;
        r11 = r37;
        r13 = r38;
        r21 = true;
        goto L20
    L212:
        LinkedHashSet r34 = new LinkedHashSet();
        if (r25.size() > 0) goto L226;
        LinkedHashSet r26 = new LinkedHashSet();
        if (r111.size() > 0) goto L224;
        if (r34.containsAll(r26) == true) goto L219;
    L222:
        r21 = true;
        goto L223
    L219:
        if (r26.containsAll(r34) == false) goto L222;
    L221:
        r21 = false;
        goto L223
    L224:
        r111.get(0).getClass();
        throw new ClassCastException();
    L226:
        r25.get(0).getClass();
        throw new ClassCastException();
    L232:
        if ((r223.getValue() instanceof K0.a) == false) goto L222;
        Object r113 = r223.getValue();
        kotlin.jvm.internal.l.e(r113, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
        K0.a r114 = (K0.a) r113;
        Object r210 = r33.get((K0.u) r223.getKey());
        if (r210 != null) goto L236;
        r210 = null;
    L236:
        if (r114 != r210) goto L239;
    L237:
        boolean r115 = true;
    L251:
        if (r115 == true) goto L221;
    L239:
        if ((r210 instanceof K0.a) == true) goto L241;
    L240:
        r115 = false;
        goto L251
    L241:
        K0.a r211 = (K0.a) r210;
        if (kotlin.jvm.internal.l.c(r114.f3330a, r211.f3330a) == false) goto L240;
        InterfaceC1503c r212 = r211.f3331b;
        InterfaceC1503c r116 = r114.f3331b;
        if (r116 != null) goto L248;
        if (r212 != null) goto L240;
    L248:
        if (r116 == null) goto L237;
        if (r212 != null) goto L237;
    L201:
        Object r117 = r223.getValue();
        kotlin.jvm.internal.l.e(r117, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r117).booleanValue() == false) goto L204;
        B(j(z(r112), 8));
    L204:
        D(this, z(r112), 2048, 0, 8);
        goto L223
    L182:
        v(r72);
        int r213 = r9.size();
        int r35 = 0;
    L183:
        if (r35 >= r213) goto L188;
        if (((C0174b1) r9.get(r35)).f2014a == r143) goto L186;
        r35 = r35 + 1;
        goto L183
    L186:
        C0174b1 r214 = (C0174b1) r9.get(r35);
    L189:
        kotlin.jvm.internal.l.d(r214);
        Object r118 = r82.get(r17);
        if (r118 != null) goto L192;
        r118 = null;
    L192:
        r214.f2018e = (K0.h) r118;
        Object r119 = r82.get(K0.r.f3415p);
        if (r119 != null) goto L195;
        r119 = null;
    L195:
        r214.f2019f = (K0.h) r119;
        if (r214.f2015b.contains(r214) == false) goto L223;
        this.f1896d.getSnapshotObserver().a(r214, this.M, new C0110l(8, r214, this));
        goto L223
    L188:
        r214 = null;
        goto L189
    L180:
        r24 = kotlin.jvm.internal.l.c(r56, K0.r.f3415p);
        goto L181
    L167:
        Object r120 = r82.get(r44);
        if (r120 != null) goto L170;
        r120 = null;
    L170:
        C0327f r121 = (C0327f) r120;
        if (r121 == null) goto L176;
        String r123 = r121.f3739a;
        if (r123 == null) goto L176;
        r29 = r123;
    L176:
        M0.I r124 = (M0.I) r122.e(r23);
        int r215 = z(r143);
        long r36 = r124.f3714a;
        r19 = r27;
        r132 = '\b';
        B(k(r215, Integer.valueOf((int) (r36 >> 32)), Integer.valueOf((int) (r36 & 4294967295L)), Integer.valueOf(r29.length()), L(r29)));
        F(r112);
        r05 = r05;
        goto L223
    L108:
        if (r82.containsKey(K0.i.f3349i) == false) goto L164;
        Object r125 = r33.get(r44);
        if (r125 != null) goto L112;
        r125 = null;
    L112:
        C0327f r126 = (C0327f) r125;
        if (r126 != null) goto L116;
        r126 = "";
    L116:
        Object r45 = r82.get(r44);
        if (r45 != null) goto L119;
        r45 = null;
    L119:
        CharSequence r46 = (C0327f) r45;
        if (r46 != null) goto L123;
        r46 = "";
    L123:
        CharSequence r57 = L(r46);
        int r73 = r126.length();
        int r103 = r46.length();
        if (r73 <= r103) goto L126;
        int r147 = r103;
    L127:
        K0.o r362 = r04;
        int r06 = 0;
    L128:
        r37 = r11;
        if (r06 >= r147) goto L134;
        r38 = r13;
        if (r126.charAt(r06) != r46.charAt(r06)) goto L135;
        r06 = r06 + 1;
        r11 = r37;
        r13 = r38;
    L135:
        int r1110 = 0;
    L137:
        if (r1110 >= (r147 - r06)) goto L142;
        int r262 = r147;
        if (r126.charAt((r73 - 1) - r1110) != r46.charAt((r103 - 1) - r1110)) goto L142;
        r1110 = r1110 + 1;
        r147 = r262;
    L142:
        int r74 = (r73 - r1110) - r06;
        int r47 = (r103 - r1110) - r06;
        K0.u r1111 = K0.r.f3397C;
        boolean r133 = r33.containsKey(r1111);
        boolean r83 = r82.containsKey(r1111);
        boolean r39 = r33.containsKey(K0.r.f3423x);
        if (r39 == false) goto L147;
        if (r133 == true) goto L147;
        if (r83 == false) goto L147;
        boolean r1112 = true;
    L148:
        if (r39 == false) goto L152;
        if (r133 == false) goto L152;
        if (r83 == true) goto L152;
        boolean r352 = true;
    L153:
        if (r1112 == true) goto L157;
        if (r352 == true) goto L157;
        AccessibilityEvent r310 = j(z(r22), 16);
        r310.setFromIndex(r06);
        r310.setRemovedCount(r74);
        r310.setAddedCount(r47);
        r310.setBeforeText(r126);
        r310.getText().add(r57);
        r143 = r22;
        char r75 = '\b';
        C0177c1 r134 = r27;
        r272 = r28;
        int r84 = r30;
        r102 = r362;
    L158:
        r310.setClassName("android.widget.EditText");
        B(r310);
        if (r1112 == true) goto L163;
        if (r352 == true) goto L163;
    L162:
        r05 = r84;
        r19 = r134;
        r132 = r75;
    L163:
        long r07 = ((M0.I) r122.e(K0.r.f3424y)).f3714a;
        r310.setFromIndex((int) (r07 >> 32));
        r310.setToIndex((int) (r07 & 4294967295L));
        B(r310);
    L157:
        int r127 = z(r22);
        Integer r76 = Integer.valueOf(r103);
        r102 = r362;
        r134 = r27;
        r143 = r22;
        r272 = r28;
        r84 = r30;
        r75 = '\b';
        r310 = k(r127, 0, 0, r76, r57);
    L152:
        r352 = false;
    L147:
        r1112 = false;
        goto L148
    L134:
        r38 = r13;
        goto L135
    L126:
        r147 = r73;
        goto L127
    L164:
        r102 = r04;
        r143 = r22;
        r37 = r11;
        r38 = r13;
        r75 = '\b';
        r134 = r27;
        r272 = r28;
        r84 = r30;
        D(this, z(r143), 2048, 2, 8);
        goto L162
    L104:
        int r128 = z(r22);
        Object r48 = r223.getValue();
        kotlin.jvm.internal.l.e(r48, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        C(r128, 2048, 4, (List) r48);
        r102 = r04;
        r143 = r22;
        r37 = r11;
        r38 = r13;
        r132 = '\b';
        r19 = r27;
        r272 = r28;
    L64:
        r05 = r30;
        goto L223
    L67:
        Object r129 = r82.get(K0.r.f3418s);
        if (r129 != null) goto L70;
        r129 = null;
    L70:
        K0.g r130 = (K0.g) r129;
        if (r130 != null) goto L73;
        boolean r131 = false;
    L74:
        if (r131 == false) goto L101;
        Object r135 = r82.get(r43);
        if (r135 != null) goto L79;
        r135 = null;
    L79:
        if (kotlin.jvm.internal.l.c(r135, Boolean.TRUE) == false) goto L99;
        AccessibilityEvent r136 = j(z(r22), 4);
        K0.o r311 = new K0.o(r04.f3374a, true, r72, r122);
        K0.j r49 = r311.i();
        Object r410 = r49.f3366a.get(K0.r.f3402a);
        if (r410 != null) goto L83;
        r410 = null;
    L83:
        List r411 = (List) r410;
        if (r411 == null) goto L86;
        String r412 = v0.c.G(",", r411);
    L87:
        K0.j r312 = r311.i();
        Object r313 = r312.f3366a.get(K0.r.f3420u);
        if (r313 != null) goto L90;
        r313 = null;
    L90:
        List r314 = (List) r313;
        if (r314 == null) goto L93;
        String r315 = v0.c.G(",", r314);
    L94:
        if (r412 == null) goto L96;
        r136.setContentDescription(r412);
    L96:
        if (r315 == null) goto L98;
        r136.getText().add(r315);
    L98:
        B(r136);
        r102 = r04;
        r143 = r22;
        r37 = r11;
        r38 = r13;
        r19 = r27;
        r272 = r28;
        r05 = r30;
        r132 = '\b';
        goto L223
    L93:
        r315 = null;
        goto L94
    L86:
        r412 = null;
        goto L87
    L99:
        char r58 = '\b';
        D(this, z(r22), 2048, 0, 8);
    L100:
        r102 = r04;
        r143 = r22;
        r37 = r11;
        r38 = r13;
        r19 = r27;
        r272 = r28;
        r05 = r30;
        r132 = r58;
        goto L223
    L101:
        r58 = '\b';
        D(this, z(r22), 2048, 64, 8);
        D(this, z(r22), 2048, 0, 8);
        goto L100
    L73:
        r131 = K0.g.a(r130.f3338a, 4);
        goto L74
    L63:
        D(this, z(r22), 2048, 64, 8);
        D(this, z(r22), 2048, 0, 8);
        r31 = r8;
        r322 = r10;
        r37 = r11;
        r38 = r13;
        r132 = '\b';
        r19 = r27;
        r272 = r28;
        r102 = r04;
        r143 = r22;
        goto L64
    L60:
        D(this, z(r22), 2048, 64, 8);
        D(this, z(r22), 2048, 0, 8);
        r31 = r8;
        r322 = r10;
        r37 = r11;
        r38 = r13;
        r132 = '\b';
        r19 = r27;
        r272 = r28;
        r102 = r04;
        r143 = r22;
        goto L48
    L57:
        r145 = kotlin.jvm.internal.l.c(r56, K0.r.f3396B);
        goto L59
    L51:
        Object r137 = r223.getValue();
        kotlin.jvm.internal.l.e(r137, "null cannot be cast to non-null type kotlin.String");
        String r138 = (String) r137;
        if (r33.containsKey(r144) == false) goto L47;
        E(r22, 8, r138);
        r143 = r22;
        r31 = r8;
        r322 = r10;
        r37 = r11;
        r38 = r13;
        r19 = r27;
        r272 = r28;
        r102 = r04;
        r132 = '\b';
    L29:
        int r316 = r8.size();
        int r59 = 0;
    L30:
        if (r59 >= r316) goto L35;
        int r302 = r316;
        if (((C0174b1) r8.get(r59)).f2014a == r22) goto L33;
        r59 = r59 + 1;
        r316 = r302;
        goto L30
    L33:
        C0174b1 r317 = (C0174b1) r8.get(r59);
    L36:
        if (r317 == null) goto L38;
        r54 = false;
    L39:
        r9.add(r317);
        goto L40
    L38:
        r317 = new C0174b1(r22, r9);
        r54 = true;
        goto L39
    L35:
        r317 = null;
        goto L36
    L28:
        r28 = r32;
        goto L29
    L253:
        int r139 = r22;
        int r273 = r32;
        ArrayList r318 = r8;
        int[] r323 = r10;
        long[] r372 = r11;
        int r382 = r13;
        int r1310 = 8;
        K0.o r104 = r04;
        int r08 = r42;
        if (r21 == true) goto L262;
        Iterator r319 = r14.iterator();
    L257:
        if (r319.hasNext() == false) goto L261;
        Map.Entry r413 = (Map.Entry) r319.next();
        K0.j r510 = r104.i();
        if (r510.f3366a.containsKey((K0.u) r413.getKey()) == true) goto L257;
        r21 = true;
        goto L262
    L261:
        r21 = false;
    L262:
        if (r21 == false) goto L268;
        D(this, z(r139), 2048, 0, 8);
    L268:
        r16 = r16 >> r1310;
        r32 = r273 + 1;
        r7 = r40;
        r42 = r08;
        r52 = r1310;
        r8 = r318;
        r10 = r323;
        r11 = r372;
        r13 = r382;
        goto L8
    L265:
        D5.b.Q("no value for specified key");
        throw null;
    L17:
        r04 = null;
    L267:
        r273 = r32;
        r08 = r42;
        r318 = r8;
        r323 = r10;
        r372 = r11;
        r382 = r13;
        r1310 = r52;
        goto L268
    L269:
        ArrayList r3110 = r8;
        int[] r324 = r10;
        long[] r373 = r11;
        int r383 = r13;
        if (r42 != r52) goto L314;
        int r09 = r383;
    L273:
        if (r15 == r09) goto L315;
        r15 = r15 + 1;
        r7 = r40;
        r13 = r09;
        r8 = r3110;
        r10 = r324;
        r11 = r373;
        goto L5
    L315:
        return;
    L314:
        return;
    L272:
        r3110 = r8;
        r324 = r10;
        r373 = r11;
        r09 = r13;
        goto L273
    }

    public final void H(D0.F r6, C1610s r7) {
        if (r6.E() == true) goto L6;
        return;
    L6:
        if (this.f1896d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(r6) == false) goto L8;
        return;
    L8:
        D0.F r22 = null;
        if (r6.f1052B.f(8) == true) goto L18;
        r6 = r6.s();
    L12:
        if (r6 == null) goto L17;
        if (r6.f1052B.f(8) == true) goto L18;
        r6 = r6.s();
        goto L12
    L17:
        r6 = null;
    L18:
        if (r6 == null) goto L45;
        K0.j r02 = r6.o();
        if (r02 != null) goto L23;
        return;
    L23:
        if (r02.f3367b == true) goto L34;
        D0.F r03 = r6.s();
    L25:
        if (r03 == null) goto L32;
        K0.j r42 = r03.o();
        if (r42 == null) goto L31;
        if (r42.f3367b != true) goto L31;
        r22 = r03;
    L31:
        r03 = r03.s();
    L32:
        if (r22 == null) goto L34;
        r6 = r22;
    L34:
        int r62 = r6.f1063b;
        if (r7.a(r62) == true) goto L37;
        return;
    L37:
        D(this, z(r62), 2048, 1, 8);
        return;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v18, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r0v8, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r2v1, types: [B5.a, kotlin.jvm.internal.m] */
    public final void I(D0.F r42) {
        if (r42.E() == true) goto L6;
        return;
    L6:
        if (this.f1896d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(r42) == false) goto L8;
        return;
    L8:
        int r43 = r42.f1063b;
        K0.h r02 = (K0.h) this.f1907q.f(r43);
        K0.h r12 = (K0.h) this.f1908r.f(r43);
        if (r02 != null) goto L12;
        if (r12 != null) goto L12;
        return;
    L12:
        AccessibilityEvent r44 = j(r43, 4096);
        if (r02 == null) goto L15;
        r44.setScrollX((int) ((Number) r02.f3339a.invoke()).floatValue());
        r44.setMaxScrollX((int) ((Number) r02.f3340b.invoke()).floatValue());
    L15:
        if (r12 == null) goto L17;
        r44.setScrollY((int) ((Number) r12.f3339a.invoke()).floatValue());
        r44.setMaxScrollY((int) ((Number) r12.f3340b.invoke()).floatValue());
    L17:
        B(r44);
    }

    public final boolean J(K0.o r10, int r11, int r12, boolean r13) {
        K0.j r02 = r10.f3377d;
        K0.u r14 = K0.i.f3348h;
        boolean r22 = false;
        if (r02.f3366a.containsKey(r14) == true) goto L5;
    L10:
        if (r11 == r12) goto L12;
    L14:
        String r8 = s(r10);
        if (r8 != null) goto L17;
        return false;
    L17:
        if (r11 < 0) goto L22;
        if (r11 != r12) goto L22;
        if (r12 > r8.length()) goto L22;
    L23:
        this.f1911u = r11;
        if (r8.length() <= 0) goto L26;
        r22 = true;
    L26:
        int r102 = r10.g;
        int r42 = z(r102);
        Integer r112 = null;
        if (r22 == false) goto L29;
        Integer r52 = Integer.valueOf(this.f1911u);
    L30:
        if (r22 == false) goto L32;
        Integer r6 = Integer.valueOf(this.f1911u);
    L33:
        if (r22 == false) goto L35;
        r112 = Integer.valueOf(r8.length());
    L35:
        B(k(r42, r52, r6, r112, r8));
        F(r102);
        return true;
    L32:
        r6 = null;
        goto L33
    L29:
        r52 = null;
    L22:
        r11 = -1;
        goto L23
    L12:
        if (r12 != this.f1911u) goto L14;
        return false;
    L5:
        if (Y.j(r10) == false) goto L10;
        B5.f r103 = (B5.f) ((K0.a) r10.f3377d.e(r14)).f3331b;
        if (r103 != null) goto L9;
        return false;
    L9:
        return ((Boolean) r103.invoke(Integer.valueOf(r11), Integer.valueOf(r12), Boolean.valueOf(r13))).booleanValue();
    }

    public final ArrayList K(ArrayList r18, boolean r19) {
        C1609r r32 = AbstractC1601j.f15031a;
        C1609r r33 = new C1609r();
        ArrayList r42 = new ArrayList();
        int r52 = r18.size();
        int r6 = 0;
    L3:
        if (r6 >= r52) goto L5;
        l((K0.o) r18.get(r6), r42, r33);
        r6 = r6 + 1;
        goto L3
    L5:
        ArrayList r53 = new ArrayList();
        int r62 = AbstractC1546l.d0(r42);
        if (r62 < 0) goto L31;
        int r7 = 0;
    L8:
        K0.o r8 = (K0.o) r42.get(r7);
        if (r7 == 0) goto L28;
        C1244d r9 = r8.f();
        C1244d r10 = r8.f();
        float r92 = r9.f12876b;
        float r102 = r10.f12878d;
        if (r92 < r102) goto L13;
        boolean r11 = true;
    L14:
        int r12 = AbstractC1546l.d0(r53);
        if (r12 < 0) goto L28;
        int r13 = 0;
    L17:
        C1244d r14 = (C1244d) ((C1507g) r53.get(r13)).f14126a;
        float r15 = r14.f12876b;
        float r16 = r14.f12878d;
        if (r15 < r16) goto L20;
        boolean r162 = true;
    L21:
        if (r11 == true) goto L26;
        if (r162 == true) goto L26;
        if (Math.max(r92, r15) >= Math.min(r102, r16)) goto L26;
        r53.set(r13, new C1507g(new C1244d(Math.max(r14.f12875a, 0.0f), Math.max(r14.f12876b, r92), Math.min(r14.f12877c, Float.POSITIVE_INFINITY), Math.min(r16, r102)), ((C1507g) r53.get(r13)).f14127b));
        ((List) ((C1507g) r53.get(r13)).f14127b).add(r8);
        int r112 = 0;
    L29:
        if (r7 == r62) goto L32;
        r7 = r7 + 1;
    L32:
        AbstractC1550p.j0(r53, I.f1825d);
        ArrayList r17 = new ArrayList();
        int r43 = r53.size();
        int r63 = r112;
    L33:
        if (r63 >= r43) goto L39;
        C1507g r72 = (C1507g) r53.get(r63);
        List r82 = (List) r72.f14127b;
        if (r19 == false) goto L37;
        I r93 = I.f1824c;
    L38:
        AbstractC1550p.j0(r82, new M(new M(r93), 1));
        r17.addAll((Collection) r72.f14127b);
        r63 = r63 + 1;
        goto L33
    L37:
        r93 = I.f1823b;
        goto L38
    L39:
        AbstractC1550p.j0(r17, new C3.t(2));
    L41:
        if (r112 > AbstractC1546l.d0(r17)) goto L50;
        List r44 = (List) r33.f(((K0.o) r17.get(r112)).g);
        if (r44 != null) goto L45;
        r112 = r112 + 1;
        goto L41
    L45:
        if (u((K0.o) r17.get(r112)) == true) goto L47;
        r17.remove(r112);
    L48:
        r17.addAll(r112, r44);
        r112 = r112 + r44.size();
        goto L41
    L47:
        r112 = r112 + 1;
        goto L48
    L50:
        return r17;
    L26:
        if (r13 == r12) goto L28;
        r13 = r13 + 1;
        goto L17
    L20:
        r162 = false;
        goto L21
    L13:
        r11 = false;
    L28:
        r112 = 0;
        r53.add(new C1507g(r8.f(), AbstractC1546l.f0(new K0.o[]{r8})));
        goto L29
    L31:
        r112 = 0;
        goto L32
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        C1610s r12 = new C1610s();
        C1610s r22 = this.f1886B;
        int[] r32 = r22.f15056b;
        long[] r42 = r22.f15055a;
        int r52 = r42.length - 2;
        C1609r r6 = this.f1892H;
        char r122 = 7;
        long r13 = -9187201950435737472L;
        int r15 = 8;
        if (r52 < 0) goto L30;
        int r7 = 0;
    L5:
        long r8 = r42[r7];
        if (((((~r8) << r122) & r8) & r13) == r13) goto L28;
        int r10 = 8 - ((~(r7 - r52)) >>> 31);
        int r11 = 0;
    L8:
        if (r11 >= r10) goto L27;
        if ((r8 & 255) >= 128) goto L26;
        int r132 = r32[(r7 << 3) + r11];
        C0180d1 r14 = (C0180d1) o().f(r132);
        String r20 = null;
        if (r14 == null) goto L14;
        K0.o r142 = r14.f2032a;
    L15:
        if (r142 != null) goto L17;
    L18:
        r12.a(r132);
        C0177c1 r123 = (C0177c1) r6.f(r132);
        if (r123 == null) goto L25;
        K0.j r124 = r123.f2026a;
        Object r125 = r124.f3366a.get(K0.r.f3405d);
        if (r125 == 0) goto L24;
        r20 = r125;
    L24:
        r20 = r20;
    L25:
        E(r132, 32, r20);
        goto L26
    L17:
        if (r142.f3377d.f3366a.containsKey(K0.r.f3405d) == true) goto L26;
    L14:
        r142 = null;
    L26:
        r8 = r8 >> 8;
        r11 = r11 + 1;
        goto L8
    L27:
        if (r10 != 8) goto L30;
    L28:
        if (r7 == r52) goto L30;
        r7 = r7 + 1;
        r122 = 7;
        r13 = -9187201950435737472L;
    L30:
        int[] r33 = r12.f15056b;
        long[] r16 = r12.f15055a;
        int r43 = r16.length - 2;
        if (r43 < 0) goto L62;
        int r53 = 0;
    L33:
        long r72 = r16[r53];
        if (((((~r72) << 7) & r72) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L59;
        int r9 = 8 - ((~(r53 - r43)) >>> 31);
        int r102 = 0;
    L36:
        if (r102 >= r9) goto L56;
        if ((r72 & 255) >= 128) goto L54;
        int r112 = r33[(r53 << 3) + r102];
        int r126 = (-862048943) * r112;
        int r127 = r126 ^ (r126 << 16);
        int r133 = r127 & 127;
        int r143 = r22.f15057c;
        int r128 = (r127 >>> 7) & r143;
        int r202 = 0;
    L40:
        long[] r152 = r22.f15055a;
        int r23 = r128 >> 3;
        long[] r25 = r16;
        int r17 = (r128 & 7) << 3;
        long r02 = (r152[r23] >>> r17) | ((r152[r23 + 1] << (64 - r17)) & ((-r17) >> 63));
        int[] r153 = r33;
        int r232 = r43;
        long r34 = (r133 * 72340172838076673L) ^ r02;
        long r35 = ((r34 - 72340172838076673L) & (~r34)) & (-9187201950435737472L);
    L42:
        if (r35 == 0) goto L47;
        int r24 = (r128 + (Long.numberOfTrailingZeros(r35) >> 3)) & r143;
        int r28 = r133;
        if (r22.f15056b[r24] == r112) goto L45;
        r35 = r35 & (r35 - 1);
        r133 = r28;
    L45:
        int r03 = r24;
        if (r03 < 0) goto L52;
        r22.f(r03);
    L52:
        int r04 = 8;
    L55:
        r72 = r72 >> r04;
        r102 = r102 + 1;
        r33 = r153;
        r43 = r232;
        r16 = r25;
        r15 = r04;
        goto L36
    L47:
        int r282 = r133;
        if (((r02 & ((~r02) << 6)) & (-9187201950435737472L)) != 0) goto L49;
        r202 = r202 + 8;
        r128 = (r128 + r202) & r143;
        r33 = r153;
        r43 = r232;
        r16 = r25;
        r133 = r282;
        goto L40
    L49:
        r24 = -1;
        goto L45
    L54:
        r25 = r16;
        r232 = r43;
        r04 = r15;
        r153 = r33;
        goto L55
    L56:
        long[] r252 = r16;
        int r233 = r43;
        int r05 = r15;
        int[] r154 = r33;
        if (r9 != r05) goto L62;
        r43 = r233;
    L60:
        if (r53 == r43) goto L62;
        r53 = r53 + 1;
        r33 = r154;
        r16 = r252;
        r15 = 8;
        goto L33
    L59:
        r252 = r16;
        r154 = r33;
    L62:
        r6.a();
        C1609r r06 = o();
        int[] r18 = r06.f15050b;
        Object[] r36 = r06.f15051c;
        long[] r07 = r06.f15049a;
        int r44 = r07.length - 2;
        if (r44 < 0) goto L87;
        int r54 = 0;
    L65:
        long r73 = r07[r54];
        if (((((~r73) << 7) & r73) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L84;
        int r155 = 8 - ((~(r54 - r44)) >>> 31);
        int r92 = 0;
    L68:
        if (r92 >= r155) goto L81;
        if ((r73 & 255) >= 128) goto L80;
        int r103 = (r54 << 3) + r92;
        int r144 = r18[r103];
        C0180d1 r104 = (C0180d1) r36[r103];
        K0.j r113 = r104.f2032a.f3377d;
        K0.u r129 = K0.r.f3405d;
        boolean r114 = r113.f3366a.containsKey(r129);
        K0.o r105 = r104.f2032a;
        if (r114 == false) goto L77;
        if (r22.a(r144) == false) goto L77;
        E(r144, 16, (String) r105.f3377d.e(r129));
    L77:
        r6.i(r144, new C0177c1(r105, o()));
    L80:
        r73 = r73 >> 8;
        r92 = r92 + 1;
        goto L68
    L81:
        O r134 = this;
        if (r155 != 8) goto L88;
    L85:
        if (r54 == r44) goto L88;
        r54 = r54 + 1;
    L88:
        r134.f1893I = new C0177c1(r134.f1896d.getSemanticsOwner().a(), o());
        return;
    L84:
        r134 = this;
        goto L85
    L87:
        r134 = this;
        goto L88
    }

    @Override // r1.C1644b
    public final C.y a(View r12) {
        return this.f1903m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int r17, s1.i r18, String r19, Bundle r20) {
        C0180d1 r42 = (C0180d1) o().f(r17);
        if (r42 == null) goto L77;
        K0.o r43 = r42.f2032a;
        if (r43 == null) goto L86;
        String r52 = s(r43);
        boolean r6 = kotlin.jvm.internal.l.c(r19, this.f1889E);
        AccessibilityNodeInfo r7 = r18.f15443a;
        if (r6 == false) goto L13;
        int r12 = this.f1887C.e(r17);
        if (r12 == (-1)) goto L78;
        r7.getExtras().putInt(r19, r12);
        return;
    L78:
        return;
    L13:
        if (kotlin.jvm.internal.l.c(r19, this.f1890F) == false) goto L17;
        int r13 = this.f1888D.e(r17);
        if (r13 == (-1)) goto L80;
        r7.getExtras().putInt(r19, r13);
        return;
    L80:
        return;
    L17:
        K0.u r14 = K0.i.f3342a;
        K0.j r62 = r43.f3377d;
        LinkedHashMap r9 = r62.f3366a;
        D0.d0 r10 = null;
        if (r9.containsKey(r14) == false) goto L58;
        if (r20 == null) goto L58;
        if (kotlin.jvm.internal.l.c(r19, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY") == false) goto L58;
        int r15 = r20.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int r32 = r20.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (r32 <= 0) goto L56;
        if (r15 < 0) goto L56;
        if (r52 == null) goto L27;
        int r53 = r52.length();
    L28:
        if (r15 >= r53) goto L56;
        M0.G r54 = Y.q(r62);
        if (r54 != null) goto L33;
        return;
    L33:
        ArrayList r63 = new ArrayList();
        int r92 = 0;
    L34:
        if (r92 >= r32) goto L55;
        int r11 = r15 + r92;
        if (r11 < r54.f3702a.f3694a.f3739a.length()) goto L38;
        r63.add(r10);
    L54:
        r92 = r92 + 1;
        r10 = null;
        goto L34
    L38:
        C1244d r112 = r54.b(r11);
        D0.d0 r122 = r43.c();
        long r132 = 0;
        if (r122 != null) goto L41;
    L46:
        C1244d r113 = r112.h(r132);
        C1244d r123 = r43.e();
        if (r113.f(r123) == false) goto L49;
        C1244d r114 = r113.d(r123);
    L50:
        if (r114 == 0) goto L52;
        long r124 = I2.b.j(r114.f12875a, r114.f12876b);
        B r142 = this.f1896d;
        long r125 = r142.v(r124);
        long r102 = r142.v(I2.b.j(r114.f12877c, r114.f12878d));
        RectF r143 = new RectF(C1243c.d(r125), C1243c.e(r125), C1243c.d(r102), C1243c.e(r102));
    L53:
        r63.add(r143);
        goto L54
    L52:
        r143 = null;
        goto L53
    L49:
        r114 = r10;
        goto L50
    L41:
        if (r122.D0().f11180r == true) goto L44;
        r122 = r10;
    L44:
        if (r122 == null) goto L46;
        r132 = r122.P(0);
        goto L46
    L55:
        r7.getExtras().putParcelableArray(r19, (Parcelable[]) r63.toArray(new RectF[0]));
        return;
    L27:
        r53 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L56:
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
        return;
    L58:
        K0.u r16 = K0.r.f3419t;
        if (r9.containsKey(r16) == false) goto L71;
        if (r20 == null) goto L71;
        if (kotlin.jvm.internal.l.c(r19, "androidx.compose.ui.semantics.testTag") == false) goto L71;
        Object r110 = r9.get(r16);
        if (r110 != null) goto L66;
        Object r103 = null;
    L67:
        String r104 = (String) r103;
        if (r104 == null) goto L83;
        r7.getExtras().putCharSequence(r19, r104);
        return;
    L83:
        return;
    L66:
        r103 = r110;
    L71:
        if (kotlin.jvm.internal.l.c(r19, "androidx.compose.ui.semantics.id") == false) goto L85;
        r7.getExtras().putInt(r19, r43.g);
        return;
    L85:
        return;
    L86:
        return;
    }

    public final Rect f(C0180d1 r8) {
        Rect r82 = r8.f2033b;
        long r02 = I2.b.j(r82.left, r82.top);
        B r22 = this.f1896d;
        long r03 = r22.v(r02);
        long r23 = r22.v(I2.b.j(r82.right, r82.bottom));
        return new Rect((int) Math.floor(C1243c.d(r03)), (int) Math.floor(C1243c.e(r03)), (int) Math.ceil(C1243c.d(r23)), (int) Math.ceil(C1243c.e(r23)));
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007d -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00be -> B:43:0x00c1). Please report as a decompilation issue!!! */
    public final Object g(AbstractC1783c r12) {
        if ((r12 instanceof K) == false) goto L7;
        K r02 = (K) r12;
        int r13 = r02.f1860f;
        if ((r13 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1860f = r13 - Integer.MIN_VALUE;
    L8:
        Object r122 = r02.f1858d;
        EnumC1740a r14 = EnumC1740a.f15587a;
        int r22 = r02.f1860f;
        if (r22 == 0) goto L22;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        N5.b r23 = r02.f1857c;
        C1610s r52 = r02.f1856b;
        O r6 = r02.f1855a;
        K2.h.R(r122);     // Catch: Throwable -> L15
    L43:
        C1610s r123 = r52;
        N5.b r53 = r23;
    L25:
        r02.f1855a = r6;     // Catch: Throwable -> L15
        r02.f1856b = r123;     // Catch: Throwable -> L15
        r02.f1857c = r53;     // Catch: Throwable -> L15
        r02.f1860f = 1;     // Catch: Throwable -> L15
        Object r24 = r53.b(r02);     // Catch: Throwable -> L15
        if (r24 != r14) goto L28;
        return r14;
    L28:
        N5.b r10 = r53;
        r52 = r123;
        r122 = r24;
        r23 = r10;
    L30:
        if (((Boolean) r122).booleanValue() == false) goto L44;
        r23.c();     // Catch: Throwable -> L15
        boolean r124 = r6.t();     // Catch: Throwable -> L15
        C1597f r7 = r6.f1913w;
        if (r124 == false) goto L43;
        int r125 = r7.f15027c;     // Catch: Throwable -> L15
        int r8 = 0;
    L35:
        if (r8 >= r125) goto L37;
        D0.F r9 = (D0.F) r7.f15026b[r8];     // Catch: Throwable -> L15
        r6.H(r9, r52);     // Catch: Throwable -> L15
        r6.I(r9);     // Catch: Throwable -> L15
        r8 = r8 + 1;     // Catch: Throwable -> L15
        goto L35
    L37:
        r52.b();     // Catch: Throwable -> L15
        if (r6.f1894J == true) goto L40;
        r6.f1894J = true;     // Catch: Throwable -> L15
        r6.f1902l.post(r6.f1895K);     // Catch: Throwable -> L15
    L40:
        r7.clear();     // Catch: Throwable -> L15
        r6.f1907q.a();     // Catch: Throwable -> L15
        r6.f1908r.a();     // Catch: Throwable -> L15
        long r72 = r6.f1899h;     // Catch: Throwable -> L15
        r02.f1855a = r6;     // Catch: Throwable -> L15
        r02.f1856b = r52;     // Catch: Throwable -> L15
        r02.f1857c = r23;     // Catch: Throwable -> L15
        r02.f1860f = 2;     // Catch: Throwable -> L15
        if (L5.F.i(r72, r02) != r14) goto L43;
        return r14;
    L44:
        r6.f1913w.clear();
        return C1514n.f14137a;
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        r23 = r02.f1857c;
        r52 = r02.f1856b;
        r6 = r02.f1855a;
        K2.h.R(r122);     // Catch: Throwable -> L15
        goto L30
    L22:
        K2.h.R(r122);
        r123 = new C1610s();     // Catch: Throwable -> L47
        N5.c r25 = this.f1914x;     // Catch: Throwable -> L47
        r25.getClass();     // Catch: Throwable -> L47
        r53 = new N5.b(r25);     // Catch: Throwable -> L47
        r6 = this;
    L47:
        th = th;
        r6 = this;
    L49:
        r6.f1913w.clear();
        throw th;
    L15:
        th = th;
    L7:
        r02 = new K(this, r12);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r1v23, types: [B5.a, kotlin.jvm.internal.m] */
    /* JADX WARN: Type inference failed for: r2v10, types: [B5.a, kotlin.jvm.internal.m] */
    public final boolean h(boolean r21, int r22, long r23) {
        int r24 = 0;
        if (kotlin.jvm.internal.l.c(Looper.getMainLooper().getThread(), Thread.currentThread()) == true) goto L5;
        return false;
    L5:
        C1609r r12 = o();
        if (C1243c.b(r23, 9205357640488583168L) == false) goto L8;
    L62:
        return false;
    L8:
        if (C1243c.g(r23) == false) goto L62;
        if (r21 != true) goto L13;
        K0.u r02 = K0.r.f3415p;
    L15:
        Object[] r42 = r12.f15051c;
        long[] r13 = r12.f15049a;
        int r7 = r13.length - 2;
        if (r7 < 0) goto L62;
        int r8 = 0;
        boolean r9 = false;
    L18:
        long r10 = r13[r8];
        if (((((~r10) << 7) & r10) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L56;
        int r132 = 8;
        int r122 = 8 - ((~(r8 - r7)) >>> 31);
        int r14 = r24;
    L21:
        if (r14 >= r122) goto L53;
        if ((255 & r10) >= 128) goto L51;
        C0180d1 r15 = (C0180d1) r42[(r8 << 3) + r14];
        Rect r25 = r15.f2033b;
        float r32 = r25.left;
        float r133 = r25.top;
        long[] r18 = r13;
        float r16 = r25.right;
        float r26 = r25.bottom;
        if (C1243c.d(r23) >= r32) goto L27;
    L33:
        boolean r17 = false;
    L34:
        if (r17 == false) goto L50;
        Object r19 = r15.f2032a.f3377d.f3366a.get(r02);
        if (r19 != null) goto L39;
        r19 = null;
    L39:
        K0.h r110 = (K0.h) r19;
        if (r110 == null) goto L50;
        ?? r27 = r110.f3339a;
        if (r22 >= 0) goto L48;
        if (((Number) r27.invoke()).floatValue() <= 0.0f) goto L50;
    L46:
        r9 = true;
        goto L50
    L48:
        if (((Number) r27.invoke()).floatValue() < ((Number) r110.f3340b.invoke()).floatValue()) goto L46;
    L50:
        int r111 = 8;
    L52:
        r10 = r10 >> r111;
        r14 = r14 + 1;
        r132 = r111;
        r13 = r18;
        goto L21
    L27:
        if (C1243c.d(r23) >= r16) goto L33;
        if (C1243c.e(r23) < r133) goto L33;
        if (C1243c.e(r23) >= r26) goto L33;
        r17 = true;
        goto L34
    L51:
        r18 = r13;
        r111 = r132;
        goto L52
    L53:
        long[] r182 = r13;
        if (r122 != r132) goto L69;
    L57:
        if (r8 == r7) goto L69;
        r8 = r8 + 1;
        r13 = r182;
        r24 = 0;
    L69:
        return r9;
    L56:
        r182 = r13;
        goto L57
    L13:
        if (r21 == true) goto L61;
        r02 = K0.r.f3414o;
        goto L15
    L61:
        throw new I0.f();
    }

    public final void i() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
    L7:
        th = move-exception;
        Trace.endSection();
        throw th;
    L4:
        if (t() == false) goto L9;
        A(this.f1896d.getSemanticsOwner().a(), this.f1893I);     // Catch: Throwable -> L7
    L9:
        Trace.endSection();
        Trace.beginSection("sendSemanticsPropertyChangeEvents");
        G(o());     // Catch: Throwable -> L18
        Trace.endSection();
        Trace.beginSection("updateSemanticsNodesCopyAndPanes");
        M();     // Catch: Throwable -> L15
        Trace.endSection();
        return;
    L15:
        th = move-exception;
        Trace.endSection();
        throw th;
    L18:
        th = move-exception;
        Trace.endSection();
        throw th;
    }

    public final AccessibilityEvent j(int r32, int r42) {
        AccessibilityEvent r43 = AccessibilityEvent.obtain(r42);
        r43.setEnabled(true);
        r43.setClassName("android.view.View");
        B r02 = this.f1896d;
        r43.setPackageName(r02.getContext().getPackageName());
        r43.setSource(r02, r32);
        if (t() == false) goto L7;
        C0180d1 r33 = (C0180d1) o().f(r32);
        if (r33 == null) goto L7;
        K0.j r34 = r33.f2032a.f3377d;
        K0.u r03 = K0.r.f3397C;
        r43.setPassword(r34.f3366a.containsKey(r03));
    L7:
        return r43;
    }

    public final AccessibilityEvent k(int r22, Integer r32, Integer r42, Integer r52, CharSequence r6) {
        AccessibilityEvent r23 = j(r22, 8192);
        if (r32 == null) goto L5;
        r23.setFromIndex(r32.intValue());
    L5:
        if (r42 == null) goto L7;
        r23.setToIndex(r42.intValue());
    L7:
        if (r52 == null) goto L9;
        r23.setItemCount(r52.intValue());
    L9:
        if (r6 == null) goto L11;
        r23.getText().add(r6);
    L11:
        return r23;
    }

    public final void l(K0.o r52, ArrayList r6, C1609r r7) {
        boolean r02 = Y.k(r52);
        K0.u r12 = K0.r.f3411l;
        Object r13 = r52.f3377d.f3366a.get(r12);
        if (r13 != null) goto L5;
        r13 = Boolean.FALSE;
    L5:
        boolean r14 = ((Boolean) r13).booleanValue();
        int r22 = r52.g;
        if (r14 == true) goto L10;
        if (u(r52) == true) goto L10;
    L13:
        if (r14 == false) goto L15;
        r7.i(r22, K(AbstractC1545k.L0(K0.o.h(r52, 7)), r02));
        return;
    L15:
        List r53 = K0.o.h(r52, 7);
        int r03 = r53.size();
        int r15 = 0;
    L16:
        if (r15 >= r03) goto L20;
        l((K0.o) r53.get(r15), r6, r7);
        r15 = r15 + 1;
        goto L16
    L20:
        return;
    L10:
        if (o().c(r22) == false) goto L13;
        r6.add(r52);
        goto L13
    }

    public final int m(K0.o r52) {
        K0.j r02 = r52.f3377d;
        K0.u r12 = K0.r.f3402a;
        if (r02.f3366a.containsKey(r12) == true) goto L9;
        K0.u r03 = K0.r.f3424y;
        K0.j r53 = r52.f3377d;
        if (r53.f3366a.containsKey(r03) == false) goto L9;
        return (int) (4294967295L & ((M0.I) r53.e(r03)).f3714a);
    L9:
        return this.f1911u;
    }

    public final int n(K0.o r42) {
        K0.j r02 = r42.f3377d;
        K0.u r12 = K0.r.f3402a;
        if (r02.f3366a.containsKey(r12) == true) goto L9;
        K0.u r03 = K0.r.f3424y;
        K0.j r43 = r42.f3377d;
        if (r43.f3366a.containsKey(r03) == false) goto L9;
        return (int) (((M0.I) r43.e(r03)).f3714a >> 32);
    L9:
        return this.f1911u;
    }

    public final C1609r o() {
        if (this.f1915y == false) goto L17;
        this.f1915y = false;
        this.f1885A = Y.o(this.f1896d.getSemanticsOwner());
        if (t() == false) goto L17;
        C1607p r22 = this.f1887C;
        r22.a();
        C1607p r32 = this.f1888D;
        r32.a();
        C0180d1 r42 = (C0180d1) o().f(-1);
        if (r42 == null) goto L9;
        K0.o r43 = r42.f2032a;
    L10:
        kotlin.jvm.internal.l.d(r43);
        ArrayList r02 = K(AbstractC1546l.f0(new K0.o[]{r43}), Y.k(r43));
        int r44 = AbstractC1546l.d0(r02);
        if (1 > r44) goto L17;
        int r52 = 1;
    L13:
        int r6 = ((K0.o) r02.get(r52 - 1)).g;
        int r7 = ((K0.o) r02.get(r52)).g;
        r22.g(r6, r7);
        r32.g(r7, r6);
        if (r52 == r44) goto L17;
        r52 = r52 + 1;
        goto L13
    L9:
        r43 = null;
    L17:
        return this.f1885A;
    }

    public final String q(K0.o r11) {
        Object r22 = r11.f3377d.f3366a.get(K0.r.f3403b);
        String r32 = null;
        if (r22 != null) goto L5;
        r22 = null;
    L5:
        K0.u r42 = K0.r.f3396B;
        K0.j r52 = r11.f3377d;
        LinkedHashMap r6 = r52.f3366a;
        Object r43 = r6.get(r42);
        if (r43 != null) goto L8;
        r43 = null;
    L8:
        L0.a r44 = (L0.a) r43;
        Object r7 = r6.get(K0.r.f3418s);
        if (r7 != null) goto L11;
        r7 = null;
    L11:
        K0.g r72 = (K0.g) r7;
        B r8 = this.f1896d;
        if (r44 == null) goto L32;
        int r45 = r44.ordinal();
        if (r45 == 0) goto L26;
        if (r45 == 1) goto L20;
        if (r45 != 2) goto L32;
        if (r22 != null) goto L32;
        r22 = r8.getContext().getResources().getString(R.string.indeterminate);
        goto L32
    L20:
        if (r72 != null) goto L22;
        boolean r46 = false;
    L23:
        if (r46 == false) goto L32;
        if (r22 != null) goto L32;
        r22 = r8.getContext().getResources().getString(R.string.state_off);
        goto L32
    L22:
        r46 = K0.g.a(r72.f3338a, 2);
        goto L23
    L26:
        if (r72 != null) goto L28;
        boolean r47 = false;
    L29:
        if (r47 == false) goto L32;
        if (r22 != null) goto L32;
        r22 = r8.getContext().getResources().getString(R.string.state_on);
        goto L32
    L28:
        r47 = K0.g.a(r72.f3338a, 2);
    L32:
        Object r48 = r6.get(K0.r.f3395A);
        if (r48 != null) goto L35;
        r48 = null;
    L35:
        Boolean r49 = (Boolean) r48;
        if (r49 == null) goto L46;
        boolean r410 = r49.booleanValue();
        if (r72 != null) goto L40;
        boolean r73 = false;
    L41:
        if (r73 == true) goto L46;
        if (r22 != null) goto L46;
        if (r410 == false) goto L45;
        r22 = r8.getContext().getResources().getString(R.string.selected);
        goto L46
    L45:
        r22 = r8.getContext().getResources().getString(R.string.not_selected);
        goto L46
    L40:
        r73 = K0.g.a(r72.f3338a, 4);
    L46:
        Object r411 = r6.get(K0.r.f3404c);
        if (r411 != null) goto L49;
        r411 = null;
    L49:
        K0.f r412 = (K0.f) r411;
        if (r412 != null) goto L52;
    L84:
        K0.u r02 = K0.r.f3423x;
        if (r6.containsKey(r02) == false) goto L110;
        K0.j r112 = new K0.o(r11.f3374a, true, r11.f3376c, r52).i();
        K0.u r12 = K0.r.f3402a;
        LinkedHashMap r113 = r112.f3366a;
        Object r13 = r113.get(r12);
        if (r13 != null) goto L89;
        r13 = null;
    L89:
        Collection r14 = (Collection) r13;
        if (r14 != null) goto L92;
    L93:
        Object r15 = r113.get(K0.r.f3420u);
        if (r15 != null) goto L96;
        r15 = null;
    L96:
        Collection r16 = (Collection) r15;
        if (r16 != null) goto L99;
    L100:
        Object r114 = r113.get(r02);
        if (r114 != null) goto L103;
        r114 = null;
    L103:
        CharSequence r115 = (CharSequence) r114;
        if (r115 != null) goto L106;
    L107:
        r32 = r8.getContext().getResources().getString(R.string.state_empty);
    L108:
        r22 = r32;
        goto L110
    L106:
        if (r115.length() != 0) goto L108;
    L99:
        if (r16.isEmpty() == false) goto L108;
    L92:
        if (r14.isEmpty() == false) goto L108;
    L110:
        return (String) r22;
    L52:
        if (r412 == K0.f.f3336b) goto L82;
        if (r22 != null) goto L84;
        H5.d r23 = r412.f3337a;
        float r413 = r23.f2830b;
        float r24 = r23.f2829a;
        if ((r413 - r24) != 0.0f) goto L57;
        boolean r74 = true;
    L58:
        if (r74 == false) goto L60;
        float r75 = 0.0f;
    L62:
        if (r75 >= 0.0f) goto L65;
        r75 = 0.0f;
    L65:
        if (r75 <= 1.0f) goto L68;
        r75 = 1.0f;
    L68:
        if (r75 != 0.0f) goto L70;
        boolean r414 = true;
    L71:
        if (r414 == false) goto L74;
        int r415 = 0;
    L81:
        r22 = r8.getContext().getResources().getString(R.string.template_percent, new Object[]{Integer.valueOf(r415)});
        goto L84
    L74:
        if (r75 != 1.0f) goto L76;
        boolean r25 = true;
    L77:
        r415 = 100;
        if (r25 == true) goto L81;
        r415 = AbstractC0984a.w(Math.round(r75 * 100), 1, 99);
        goto L81
    L76:
        r25 = false;
        goto L77
    L70:
        r414 = false;
        goto L71
    L60:
        r75 = (0.0f - r24) / (r413 - r24);
        goto L62
    L57:
        r74 = false;
        goto L58
    L82:
        if (r22 != null) goto L84;
        r22 = r8.getContext().getResources().getString(R.string.in_progress);
        goto L84
    }

    public final boolean t() {
        if (this.g.isEnabled() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f1901k.isEmpty() == true) goto L7;
        return true;
    }

    public final boolean u(K0.o r52) {
        K0.j r02 = r52.f3377d;
        Object r03 = r02.f3366a.get(K0.r.f3402a);
        String r12 = null;
        if (r03 != null) goto L5;
        r03 = null;
    L5:
        List r04 = (List) r03;
        if (r04 == null) goto L9;
        r12 = (String) AbstractC1545k.v0(r04);
    L9:
        if (r12 == null) goto L11;
    L18:
        boolean r13 = true;
    L20:
        if (Y.v(r52) == false) goto L28;
        if (r52.f3377d.f3367b == false) goto L24;
        return true;
    L24:
        if (r52.m() == false) goto L28;
        if (r13 == false) goto L28;
        return true;
    L28:
        return false;
    L11:
        if (r(r52) != null) goto L18;
        if (q(r52) != null) goto L18;
        if (p(r52) == true) goto L18;
        r13 = false;
        goto L20
    }

    public final void v(D0.F r22) {
        if (this.f1913w.add(r22) == false) goto L6;
        C1514n r23 = C1514n.f14137a;
        this.f1914x.g(r23);
        return;
    }

    public final int z(int r22) {
        if (r22 != this.f1896d.getSemanticsOwner().a().g) goto L6;
        return -1;
    L6:
        return r22;
    }
}
