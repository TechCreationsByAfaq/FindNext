package K2;

import B0.InterfaceC0066p;
import B3.G;
import G.W;
import G.f0;
import K.C0265f;
import K.InterfaceC0271l;
import K.N;
import K.O;
import K.P;
import K0.r;
import L5.F;
import M0.B;
import M0.C;
import M0.D;
import M0.J;
import M0.s;
import M0.t;
import M1.v;
import N5.u;
import Q2.InterfaceC0456k;
import R0.o;
import S.C0461b0;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0500w;
import S.X;
import T3.A;
import T3.t0;
import X0.p;
import X0.q;
import Y0.n;
import a.AbstractC0552a;
import a2.AbstractC0623r1;
import a2.C0559b0;
import a2.C0594k;
import a2.C0647x1;
import a2.C0655z1;
import a2.EnumC0554a;
import a2.G0;
import a2.I1;
import a2.K1;
import a2.L1;
import a2.M0;
import a2.M1;
import a2.U;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.findnext.app.PlaceAlertReceiver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.location.zzct;
import com.google.android.gms.internal.location.zzek;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.neartrack.familygps.R;
import d.C0966h;
import d4.AbstractC0984a;
import f1.y;
import g1.AbstractC1126h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import k0.C1243c;
import k0.C1244d;
import k0.C1246f;
import l0.C1292u;
import l0.Q;
import n0.AbstractC1390e;
import n0.C1392g;
import o5.C1509i;
import o5.C1510j;
import o5.C1514n;
import org.json.JSONArray;
import org.json.JSONObject;
import p5.AbstractC1545k;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import p5.C1553s;
import r0.C1628f;
import s4.C1684a;
import s4.C1685b;
import s4.C1686c;
import s5.AbstractC1693g;
import s5.C1697k;
import t5.EnumC1740a;
import u.AbstractC1756i;
import u5.AbstractC1783c;
import u5.AbstractC1789i;
import v3.C1828d;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static ClassLoader f3465a;

    /* renamed from: b, reason: collision with root package name */
    public static Thread f3466b;

    /* renamed from: c, reason: collision with root package name */
    public static C1628f f3467c;

    /* renamed from: d, reason: collision with root package name */
    public static C1628f f3468d;

    /* renamed from: e, reason: collision with root package name */
    public static C1628f f3469e;

    /* renamed from: f, reason: collision with root package name */
    public static C1628f f3470f;

    public static final long A(double r22) {
        return K((float) r22, 4294967296L);
    }

    public static final long B(int r22) {
        return K(r22, 4294967296L);
    }

    public static final boolean C(Context r22) {
        if (AbstractC0623r1.j(r22) == EnumC0554a.f8163c) goto L5;
    L9:
        return false;
    L5:
        if (Build.VERSION.SDK_INT >= 29) goto L7;
    L8:
        return true;
    L7:
        if (AbstractC1126h.checkSelfPermission(r22, "android.permission.ACCESS_BACKGROUND_LOCATION") != 0) goto L9;
        goto L8
    }

    public static boolean D(v3.k r22) {
        if ((r22 instanceof v3.j) == false) goto L5;
    L18:
        return true;
    L5:
        if (E(r22) == true) goto L18;
        if ((r22 instanceof C1828d) == false) goto L17;
        C1828d r23 = (C1828d) r22;
        if (r23.f16183b != 2) goto L17;
        Iterator r24 = Collections.unmodifiableList(r23.f16182a).iterator();
    L12:
        if (r24.hasNext() == false) goto L18;
        v3.k r02 = (v3.k) r24.next();
        if ((r02 instanceof v3.j) == true) goto L12;
        if (E(r02) == true) goto L12;
    L17:
        return false;
    }

    public static boolean E(v3.k r22) {
        if ((r22 instanceof C1828d) == false) goto L13;
        C1828d r23 = (C1828d) r22;
        Iterator r02 = r23.f16182a.iterator();
    L6:
        if (r02.hasNext() == false) goto L11;
        if ((((v3.k) r02.next()) instanceof C1828d) == false) goto L6;
    L11:
        if (r23.e() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public static final boolean F(O r42, boolean r52) {
        W r02 = r42.f3204d;
        if (r02 == null) goto L16;
        InterfaceC0066p r03 = r02.c();
        if (r03 == null) goto L17;
        C1244d r04 = D5.b.T(r03);
        long r43 = r42.i(r52);
        float r22 = C1243c.d(r43);
        if (r04.f12875a <= r22) goto L9;
        return false;
    L9:
        if (r22 > r04.f12877c) goto L19;
        float r44 = C1243c.e(r43);
        if (r04.f12876b <= r44) goto L13;
        return false;
    L13:
        if (r44 > r04.f12878d) goto L21;
        return true;
    L21:
        return false;
    L19:
        return false;
    L17:
        return false;
    L16:
        return false;
    }

    public static final boolean G(long r22) {
        n[] r02 = Y0.m.f7364b;
        if ((r22 & 1095216660480L) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static J5.j H(B5.e r12) {
        J5.j r02 = new J5.j();
        r02.f3148c = AbstractC1693g.u(r12, r02, r02);
        return r02;
    }

    public static final Comparable I(Comparable r12, Comparable r22) {
        kotlin.jvm.internal.l.g(r22, "b");
        if (r12.compareTo(r22) > 0) goto L6;
        return r12;
    L6:
        return r22;
    }

    public static final long J(float r12, long r22) {
        if (Float.isNaN(r12) == false) goto L5;
        return r22;
    L5:
        if (r12 < 1.0f) goto L8;
        return r22;
    L8:
        return C1292u.b(C1292u.d(r22) * r12, r22);
    }

    public static final long K(float r42, long r52) {
        long r43 = r52 | (Float.floatToIntBits(r42) & 4294967295L);
        n[] r6 = Y0.m.f7364b;
        return r43;
    }

    public static final ArrayList L(Context r7) {
        String r12 = "[]";
        String r72 = M(r7).getString("activity", "[]");
        if (r72 == null) goto L24;
        r12 = r72;
    L24:
        Object r73 = new JSONArray(r12);     // Catch: Throwable -> L8
    L11:
        if (C1510j.a(r73) == null) goto L14;
        r73 = new JSONArray();
    L14:
        JSONArray r74 = (JSONArray) r73;
        H5.g r02 = AbstractC0984a.X(0, r74.length());
        ArrayList r13 = new ArrayList();
        Iterator r03 = r02.iterator();
    L16:
        if (((H5.f) r03).f2836c == false) goto L23;
        JSONObject r22 = r74.optJSONObject(((H5.f) r03).b());
        if (r22 != null) goto L20;
        C0647x1 r23 = null;
    L21:
        if (r23 == null) goto L16;
        r13.add(r23);
        goto L16
    L20:
        String r42 = r22.optString("message");
        kotlin.jvm.internal.l.f(r42, "optString(...)");
        r23 = new C0647x1(r42, r22.optLong("time"));
        goto L21
    L23:
        return r13;
    L8:
        th = move-exception;
        r73 = s(th);
        goto L11
    }

    public static final SharedPreferences M(Context r22) {
        return r22.getSharedPreferences("findnext_places", 0);
    }

    public static final J N(J r25, Y0.k r26) {
        B r22 = r25.f3716a;
        X0.n r32 = D.f3691d;
        X0.n r6 = r22.f3673a.e(C.f3687a);
        long r33 = r22.f3674b;
        if (G(r33) == false) goto L5;
        r33 = D.f3688a;
    L5:
        long r7 = r33;
        R0.k r34 = r22.f3675c;
        if (r34 != null) goto L8;
        r34 = R0.k.f6245c;
    L8:
        R0.k r9 = r34;
        R0.i r35 = r22.f3676d;
        if (r35 == null) goto L11;
        int r36 = r35.f6242a;
    L12:
        R0.i r10 = new R0.i(r36);
        R0.j r42 = r22.f3677e;
        if (r42 == null) goto L15;
        int r43 = r42.f6243a;
    L16:
        R0.j r11 = new R0.j(r43);
        o r44 = r22.f3678f;
        if (r44 != null) goto L19;
        r44 = o.f6253a;
    L19:
        o r12 = r44;
        String r45 = r22.g;
        if (r45 != null) goto L22;
        r45 = "";
    L22:
        String r13 = r45;
        long r46 = r22.f3679h;
        if (G(r46) == false) goto L25;
        r46 = D.f3689b;
    L25:
        long r14 = r46;
        X0.a r47 = r22.f3680i;
        if (r47 == null) goto L28;
        float r48 = r47.f7256a;
    L29:
        X0.a r52 = new X0.a(r48);
        X0.o r49 = r22.j;
        if (r49 != null) goto L32;
        r49 = X0.o.f7281c;
    L32:
        X0.o r17 = r49;
        T0.b r410 = r22.f3681k;
        if (r410 != null) goto L35;
        T0.b r411 = T0.b.f6861c;
        r410 = T0.d.f6864a.d();
    L35:
        T0.b r18 = r410;
        long r37 = r22.f3682l;
        if (r37 == 16) goto L38;
    L37:
        long r19 = r37;
        X0.j r38 = r22.f3683m;
        if (r38 != null) goto L42;
        r38 = X0.j.f7273b;
    L42:
        X0.j r21 = r38;
        Q r39 = r22.f3684n;
        if (r39 != null) goto L45;
        r39 = Q.f13018d;
    L45:
        Q r222 = r39;
        AbstractC1390e r310 = r22.f3686p;
        if (r310 != null) goto L48;
        r310 = C1392g.f13602a;
    L48:
        B r311 = new B(r6, r7, r9, r10, r11, r12, r13, r14, r52, r17, r18, r19, r21, r222, r22.f3685o, r310);
        int r23 = t.f3788b;
        s r412 = r25.f3717b;
        int r72 = 5;
        if (X0.i.a(r412.f3779a, Integer.MIN_VALUE) == false) goto L51;
        int r53 = 5;
    L52:
        int r92 = r412.f3780b;
        if (X0.k.a(r92, 3) == false) goto L63;
        int r8 = r26.ordinal();
        if (r8 != 0) goto L57;
        r72 = 4;
        int r82 = 1;
    L73:
        long r93 = r412.f3781c;
        if (G(r93) == false) goto L76;
        r93 = t.f3787a;
    L76:
        p r112 = r412.f3782d;
        if (r112 != null) goto L79;
        r112 = p.f7284c;
    L79:
        int r122 = r412.g;
        if (r122 != 0) goto L82;
        r122 = X0.e.f7261b;
    L82:
        int r132 = r412.f3785h;
        if (X0.d.a(r132, Integer.MIN_VALUE) == false) goto L85;
        r132 = r82;
    L85:
        q r62 = r412.f3786i;
        if (r62 != null) goto L88;
        r62 = q.f7287c;
    L88:
        q r142 = r62;
        return new J(r311, new s(r53, r72, r93, r112, r412.f3783e, r412.f3784f, r122, r132, r142), r25.f3718c);
    L57:
        if (r8 != 1) goto L60;
        r82 = 1;
        goto L73
    L60:
        throw new I0.f();
    L63:
        if (X0.k.a(r92, Integer.MIN_VALUE) == false) goto L72;
        int r73 = r26.ordinal();
        if (r73 == 0) goto L71;
        r82 = 1;
        if (r73 != 1) goto L70;
        r72 = 2;
        goto L73
    L70:
        throw new I0.f();
    L71:
        r82 = 1;
        r72 = 1;
        goto L73
    L72:
        r82 = 1;
        r72 = r92;
        goto L73
    L51:
        r53 = r412.f3779a;
        goto L52
    L38:
        r37 = D.f3690c;
        goto L37
    L28:
        r48 = 0.0f;
        goto L29
    L15:
        r43 = 1;
        goto L16
    L11:
        r36 = 0;
        goto L12
    }

    public static final Object O(Context r7, AbstractC1783c r8) {
        if ((r8 instanceof L1) == false) goto L7;
        L1 r02 = (L1) r8;
        int r12 = r02.f7879c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f7879c = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f7878b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f7879c;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L18;
        if (r22 != 1) goto L17;
        r7 = r02.f7877a;
        R(r82);     // Catch: CancellationException -> L14 Exception -> L29
    L27:
        boolean r83 = kotlin.jvm.internal.l.c(r82, Boolean.TRUE);     // Catch: CancellationException -> L14 Exception -> L29
    L30:
        M(r7).edit().putBoolean("monitoringUnavailable", !r83).apply();
        return r32;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        R(r82);
        if (C(r7) == true) goto L21;
        return r32;
    L21:
        List r84 = h(r7);
        if (r84.isEmpty() == false) goto L24;
        return r32;
    L24:
        M1 r23 = new M1(r7, r84, null);     // Catch: CancellationException -> L14 Exception -> L29
        r02.f7877a = r7;     // Catch: CancellationException -> L14 Exception -> L29
        r02.f7879c = 1;     // Catch: CancellationException -> L14 Exception -> L29
        r82 = F.I(8000, r23, r02);     // Catch: CancellationException -> L14 Exception -> L29
        if (r82 != r13) goto L27;
        return r13;
    L14:
        e = move-exception;
        throw e;
    L29:
        r83 = false;
    L7:
        r02 = new L1(r8);
        goto L8
    }

    public static final void P(s1.i r12, K0.o r13) {
        K0.j r02 = r13.i();
        Object r03 = r02.f3366a.get(r.g);
        Object r14 = null;
        if (r03 != null) goto L5;
        r03 = null;
    L5:
        if (r03 != null) goto L50;
        K0.o r04 = r13.j();
        if (r04 != null) goto L9;
        return;
    L9:
        K0.j r22 = r04.i();
        Object r23 = r22.f3366a.get(r.f3406e);
        if (r23 != null) goto L12;
        r23 = null;
    L12:
        if (r23 == null) goto L56;
        K0.j r24 = r04.i();
        Object r25 = r24.f3366a.get(r.f3407f);
        if (r25 == null) goto L17;
        r14 = r25;
    L17:
        K0.b r15 = (K0.b) r14;
        if (r15 != null) goto L20;
    L24:
        K0.j r16 = r13.i();
        if (r16.f3366a.containsKey(r.f3395A) == true) goto L27;
        return;
    L27:
        ArrayList r17 = new ArrayList();
        List r05 = K0.o.h(r04, 4);
        int r26 = r05.size();
        int r42 = 0;
        int r52 = 0;
    L28:
        if (r42 >= r26) goto L36;
        K0.o r6 = (K0.o) r05.get(r42);
        K0.j r7 = r6.i();
        if (r7.f3366a.containsKey(r.f3395A) == false) goto L34;
        r17.add(r6);
        if (r6.f3376c.t() >= r13.f3376c.t()) goto L34;
        r52 = r52 + 1;
    L34:
        r42 = r42 + 1;
        goto L28
    L36:
        if (r17.isEmpty() == true) goto L57;
        boolean r06 = n(r17);
        if (r06 == false) goto L40;
        int r62 = 0;
    L41:
        if (r06 == false) goto L43;
        int r8 = r52;
    L44:
        K0.j r132 = r13.i();
        Object r133 = r132.f3366a.get(r.f3395A);
        if (r133 != null) goto L47;
        r133 = Boolean.FALSE;
    L47:
        r12.f15443a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(r62, 1, r8, 1, false, ((Boolean) r133).booleanValue()));
        return;
    L43:
        r8 = 0;
        goto L44
    L40:
        r62 = r52;
        goto L41
    L57:
        return;
    L20:
        if (r15.f3332a >= 0) goto L22;
        return;
    L22:
        if (r15.f3333b >= 0) goto L24;
        return;
    L56:
        return;
    L50:
        throw new ClassCastException();
    }

    public static void Q(Status r12, Object r22, TaskCompletionSource r32) {
        if (r12.b() == false) goto L6;
        r32.setResult(r22);
        return;
    L6:
        r32.setException(I.k(r12));
    }

    public static final void R(Object r12) {
        if ((r12 instanceof C1509i) == true) goto L6;
        return;
    L6:
        throw ((C1509i) r12).f14128a;
    }

    public static final void S(u r22, Object r32) {
        Object r02 = r22.g(r32);
        if ((r02 instanceof N5.i) == true) goto L5;
        C1514n r03 = (C1514n) r02;
        return;
    L5:
        N5.l r04 = new N5.l(r22, r32, null);
        Object r23 = ((N5.j) F.B(C1697k.f15469a, r04)).f4335a;
    }

    public static boolean T(Status r12, Object r22, TaskCompletionSource r32) {
        if (r12.b() == false) goto L7;
        return r32.trySetResult(r22);
    L7:
        return r32.trySetException(I.k(r12));
    }

    public static final C1686c U(Value r42) {
        kotlin.jvm.internal.l.g(r42, "<this>");
        Object r02 = r42.getContents();
        if ((r02 instanceof Double) == false) goto L7;
        return new C1686c(((Number) r02).doubleValue());
    L7:
        if ((r02 instanceof Long) == false) goto L11;
        return new C1686c(((Number) r02).longValue());
    L11:
        if ((r02 instanceof Boolean) == false) goto L15;
        Boolean r03 = (Boolean) r02;
        C1686c r12 = new C1686c(r03.booleanValue());
        r12.f15458a = r03;
        return r12;
    L15:
        if ((r02 instanceof String) == false) goto L19;
        String r04 = (String) r02;
        kotlin.jvm.internal.l.g(r04, "value");
        return new C1686c(r04);
    L19:
        if ((r02 instanceof List) == false) goto L64;
        List r05 = (List) r02;
        Object r43 = ((Value) AbstractC1545k.u0(r05)).getContents();
        if ((r43 instanceof String) == false) goto L23;
        String r44 = (String) r43;
    L24:
        if (r44 != null) goto L28;
        return new C1686c(r05);
    L28:
        if ("literal".equals(r44) == false) goto L50;
        Object r22 = ((Value) AbstractC1545k.A0(r05)).getContents();
        if ((r22 instanceof List) == false) goto L38;
        ArrayList r45 = new ArrayList();
        Iterator r06 = ((List) r22).iterator();
    L33:
        if (r06.hasNext() == false) goto L35;
        r45.add(U((Value) r06.next()));
        goto L33
    L35:
        C1684a r07 = new C1684a("literal");
        r07.a(new C1686c(r45));
        return r07.b();
    L38:
        if ((r22 instanceof HashMap) == false) goto L57;
        HashMap r46 = new HashMap();
        Iterator r08 = ((HashMap) r22).entrySet().iterator();
    L41:
        if (r08.hasNext() == false) goto L43;
        Map.Entry r23 = (Map.Entry) r08.next();
        r46.put((String) r23.getKey(), U((Value) r23.getValue()));
        goto L41
    L43:
        HashMap r09 = new HashMap();
        Iterator r47 = r46.entrySet().iterator();
    L45:
        if (r47.hasNext() == false) goto L47;
        Map.Entry r24 = (Map.Entry) r47.next();
        r09.put((String) r24.getKey(), I2.b.Y(r24.getValue()));
        goto L45
    L47:
        C1684a r48 = new C1684a("literal");
        r48.a(new C1686c(r09));
        return r48.b();
    L57:
        List r010 = AbstractC1545k.r0(r05);
        C1684a r13 = new C1684a(r44);
        Iterator r49 = r010.iterator();
    L59:
        if (r49.hasNext() == false) goto L62;
        r13.a(U((Value) r49.next()));
        goto L59
    L62:
        return r13.b();
    L50:
        if ("image".equals(r44) == false) goto L57;
        C1685b r410 = new C1685b("image");
        Iterator r011 = AbstractC1545k.r0(r05).iterator();
    L53:
        if (r011.hasNext() == false) goto L56;
        r410.a(U((Value) r011.next()));
        goto L53
    L56:
        return r410.b();
    L23:
        r44 = null;
        goto L24
    L64:
        if ((r02 instanceof HashMap) == false) goto L68;
        return new C1686c((HashMap) r02);
    L68:
        throw new UnsupportedOperationException("unable to unwrap to Expression: " + r42);
    }

    public static Status V(String r42) {
        if (TextUtils.isEmpty(r42) == true) goto L5;
        String[] r43 = r42.split(":", 2);
        r43[0] = r43[0].trim();
        if (r43.length <= 1) goto L11;
        String r22 = r43[1];
        if (r22 == null) goto L11;
        r43[1] = r22.trim();
    L11:
        List r44 = Arrays.asList(r43);
        if (r44.size() <= 1) goto L16;
        return W((String) r44.get(0), (String) r44.get(1));
    L16:
        return W((String) r44.get(0), null);
    L5:
        return new Status(17499, null, null, null);
    }

    public static Status W(String r42, String r52) {
        r42.getClass();
        char r12 = 65535;
        switch(r42.hashCode()) {
            case -2130504259: goto L330;
            case -2065866930: goto L326;
            case -2014808264: goto L322;
            case -2005236790: goto L318;
            case -2001169389: goto L314;
            case -1944433728: goto L310;
            case -1800638118: goto L306;
            case -1774756919: goto L302;
            case -1699246888: goto L298;
            case -1603818979: goto L294;
            case -1587614300: goto L290;
            case -1584641425: goto L286;
            case -1583894766: goto L282;
            case -1458751677: goto L278;
            case -1421414571: goto L274;
            case -1368998244: goto L270;
            case -1345867105: goto L266;
            case -1340100504: goto L262;
            case -1242922234: goto L258;
            case -1232010689: goto L254;
            case -1202691903: goto L250;
            case -1112393964: goto L246;
            case -1063710844: goto L242;
            case -974503964: goto L238;
            case -863830559: goto L234;
            case -828507413: goto L230;
            case -749743758: goto L226;
            case -736207500: goto L222;
            case -646022241: goto L218;
            case -595928767: goto L214;
            case -505579581: goto L210;
            case -406804866: goto L206;
            case -380728810: goto L202;
            case -333672188: goto L198;
            case -294485423: goto L194;
            case -217128228: goto L190;
            case -122667194: goto L186;
            case -75433118: goto L182;
            case -52772551: goto L178;
            case -40686718: goto L174;
            case 15352275: goto L170;
            case 210308040: goto L166;
            case 269327773: goto L162;
            case 278802867: goto L158;
            case 408411681: goto L154;
            case 423563023: goto L150;
            case 429251986: goto L146;
            case 483847807: goto L142;
            case 491979549: goto L138;
            case 492072102: goto L134;
            case 492515765: goto L130;
            case 530628231: goto L126;
            case 542728406: goto L122;
            case 582457886: goto L118;
            case 605031096: goto L114;
            case 745638750: goto L110;
            case 786916712: goto L106;
            case 799258561: goto L102;
            case 819646646: goto L98;
            case 844240628: goto L94;
            case 886186878: goto L90;
            case 895302372: goto L86;
            case 922685102: goto L82;
            case 989000548: goto L78;
            case 1034932393: goto L74;
            case 1072360691: goto L70;
            case 1094975491: goto L66;
            case 1107081238: goto L62;
            case 1113992697: goto L58;
            case 1141576252: goto L54;
            case 1199811910: goto L50;
            case 1226505451: goto L46;
            case 1308491624: goto L42;
            case 1388786705: goto L38;
            case 1433767024: goto L34;
            case 1442968770: goto L30;
            case 1494923453: goto L26;
            case 1497901284: goto L22;
            case 1803454477: goto L18;
            case 1898790704: goto L14;
            case 2063209097: goto L10;
            case 2082564316: goto L6;
            default: goto L333;
        };
    L333:
        switch(r12) {
            case 0: goto L409;
            case 1: goto L408;
            case 2: goto L407;
            case 3: goto L406;
            case 4: goto L405;
            case 5: goto L404;
            case 6: goto L403;
            case 7: goto L402;
            case 8: goto L401;
            case 9: goto L400;
            case 10: goto L399;
            case 11: goto L398;
            case 12: goto L397;
            case 13: goto L396;
            case 14: goto L395;
            case 15: goto L394;
            case 16: goto L393;
            case 17: goto L392;
            case 18: goto L391;
            case 19: goto L390;
            case 20: goto L389;
            case 21: goto L388;
            case 22: goto L387;
            case 23: goto L386;
            case 24: goto L385;
            case 25: goto L384;
            case 26: goto L383;
            case 27: goto L382;
            case 28: goto L381;
            case 29: goto L380;
            case 30: goto L379;
            case 31: goto L405;
            case 32: goto L378;
            case 33: goto L377;
            case 34: goto L376;
            case 35: goto L375;
            case 36: goto L374;
            case 37: goto L373;
            case 38: goto L372;
            case 39: goto L371;
            case 40: goto L373;
            case 41: goto L370;
            case 42: goto L369;
            case 43: goto L368;
            case 44: goto L367;
            case 45: goto L366;
            case 46: goto L365;
            case 47: goto L364;
            case 48: goto L363;
            case 49: goto L362;
            case 50: goto L361;
            case 51: goto L360;
            case 52: goto L377;
            case 53: goto L359;
            case 54: goto L358;
            case 55: goto L357;
            case 56: goto L356;
            case 57: goto L355;
            case 58: goto L354;
            case 59: goto L353;
            case 60: goto L352;
            case 61: goto L351;
            case 62: goto L350;
            case 63: goto L349;
            case 64: goto L405;
            case 65: goto L348;
            case 66: goto L347;
            case 67: goto L380;
            case 68: goto L346;
            case 69: goto L345;
            case 70: goto L344;
            case 71: goto L343;
            case 72: goto L342;
            case 73: goto L388;
            case 74: goto L341;
            case 75: goto L340;
            case 76: goto L339;
            case 77: goto L349;
            case 78: goto L338;
            case 79: goto L337;
            case 80: goto L336;
            case 81: goto L335;
            default: goto L334;
        };
    L334:
        int r13 = 17499;
    L411:
        if (r13 != 17499) goto L418;
        if (r52 == null) goto L416;
        return new Status(r13, S0.r.r(r42, ":", r52), null, null);
    L416:
        return new Status(r13, r42, null, null);
    L418:
        return new Status(r13, r52, null, null);
    L335:
        r13 = 17073;
        goto L411
    L336:
        r13 = 17090;
        goto L411
    L337:
        r13 = 17045;
        goto L411
    L338:
        r13 = 17040;
        goto L411
    L339:
        r13 = 17028;
        goto L411
    L340:
        r13 = 17042;
        goto L411
    L341:
        r13 = 17005;
        goto L411
    L342:
        r13 = 17201;
        goto L411
    L343:
        r13 = 17025;
        goto L411
    L344:
        r13 = 17043;
        goto L411
    L345:
        r13 = 17051;
        goto L411
    L346:
        r13 = 17202;
        goto L411
    L347:
        r13 = 17009;
        goto L411
    L348:
        r13 = 17000;
        goto L411
    L349:
        r13 = 17010;
        goto L411
    L350:
        r13 = 17031;
        goto L411
    L351:
        r13 = 17093;
        goto L411
    L352:
        r13 = 17078;
        goto L411
    L353:
        r13 = 17058;
        goto L411
    L354:
        r13 = 17002;
        goto L411
    L355:
        r13 = 17071;
        goto L411
    L356:
        r13 = 17049;
        goto L411
    L357:
        r13 = 17083;
        goto L411
    L358:
        r13 = 17075;
        goto L411
    L359:
        r13 = 17086;
        goto L411
    L360:
        r13 = 17205;
        goto L411
    L361:
        r13 = 17204;
        goto L411
    L362:
        r13 = 17065;
        goto L411
    L363:
        r13 = 17017;
        goto L411
    L364:
        r13 = 17007;
        goto L411
    L365:
        r13 = 17095;
        goto L411
    L366:
        r13 = 17081;
        goto L411
    L367:
        r13 = 17074;
        goto L411
    L368:
        r13 = 17041;
        goto L411
    L369:
        r13 = 17032;
        goto L411
    L370:
        r13 = 17089;
        goto L411
    L371:
        r13 = 17026;
        goto L411
    L372:
        r13 = 17056;
        goto L411
    L373:
        r13 = 17011;
        goto L411
    L374:
        r13 = 17082;
        goto L411
    L375:
        r13 = 17088;
        goto L411
    L376:
        r13 = 17062;
        goto L411
    L377:
        r13 = 17006;
        goto L411
    L378:
        r13 = 17203;
        goto L411
    L379:
        r13 = 17207;
        goto L411
    L380:
        r13 = 17020;
        goto L411
    L381:
        r13 = 17014;
        goto L411
    L382:
        r13 = 17035;
        goto L411
    L383:
        r13 = 17084;
        goto L411
    L384:
        r13 = 17016;
        goto L411
    L385:
        r13 = 17064;
        goto L411
    L386:
        r13 = 17094;
        goto L411
    L387:
        r13 = 17085;
        goto L411
    L388:
        r13 = 17008;
        goto L411
    L389:
        r13 = 17087;
        goto L411
    L390:
        r13 = 17046;
        goto L411
    L391:
        r13 = 18002;
        goto L411
    L392:
        r13 = 17079;
        goto L411
    L393:
        r13 = 17021;
        goto L411
    L394:
        r13 = 17214;
        goto L411
    L395:
        r13 = 17044;
        goto L411
    L396:
        r13 = 17034;
        goto L411
    L397:
        r13 = 17030;
        goto L411
    L398:
        r13 = 17038;
        goto L411
    L399:
        r13 = 17029;
        goto L411
    L400:
        r13 = 17200;
        goto L411
    L401:
        r13 = 17206;
        goto L411
    L402:
        r13 = 17061;
        goto L411
    L403:
        r13 = 17052;
        goto L411
    L404:
        r13 = 17068;
        goto L411
    L405:
        r13 = 17004;
        goto L411
    L406:
        r13 = 17091;
        goto L411
    L407:
        r13 = 17057;
        goto L411
    L408:
        r13 = 17033;
        goto L411
    L409:
        r13 = 18001;
        goto L411
    L6:
        if (r42.equals("UNSUPPORTED_TENANT_OPERATION") == false) goto L333;
        r12 = 'Q';
        goto L333
    L10:
        if (r42.equals("EMAIL_CHANGE_NEEDS_VERIFICATION") == false) goto L333;
        r12 = 'P';
        goto L333
    L14:
        if (r42.equals("MISSING_SESSION_INFO") == false) goto L333;
        r12 = 'O';
        goto L333
    L18:
        if (r42.equals("MISSING_CONTINUE_URI") == false) goto L333;
        r12 = 'N';
        goto L333
    L22:
        if (r42.equals("TOO_MANY_ATTEMPTS_TRY_LATER") == false) goto L333;
        r12 = 'M';
        goto L333
    L26:
        if (r42.equals("INVALID_APP_CREDENTIAL") == false) goto L333;
        r12 = 'L';
        goto L333
    L30:
        if (r42.equals("INVALID_PHONE_NUMBER") == false) goto L333;
        r12 = 'K';
        goto L333
    L34:
        if (r42.equals("USER_DISABLED") == false) goto L333;
        r12 = 'J';
        goto L333
    L38:
        if (r42.equals("INVALID_IDENTIFIER") == false) goto L333;
        r12 = 'I';
        goto L333
    L42:
        if (r42.equals("MISSING_RECAPTCHA_TOKEN") == false) goto L333;
        r12 = 'H';
        goto L333
    L46:
        if (r42.equals("FEDERATED_USER_ID_ALREADY_LINKED") == false) goto L333;
        r12 = 'G';
        goto L333
    L50:
        if (r42.equals("MISSING_CODE") == false) goto L333;
        r12 = 'F';
        goto L333
    L54:
        if (r42.equals("SESSION_EXPIRED") == false) goto L333;
        r12 = 'E';
        goto L333
    L58:
        if (r42.equals("INVALID_RECAPTCHA_TOKEN") == false) goto L333;
        r12 = 'D';
        goto L333
    L62:
        if (r42.equals("<<Network Error>>") == false) goto L333;
        r12 = 'C';
        goto L333
    L66:
        if (r42.equals("INVALID_PASSWORD") == false) goto L333;
        r12 = 'B';
        goto L333
    L70:
        if (r42.equals("INVALID_CUSTOM_TOKEN") == false) goto L333;
        r12 = 'A';
        goto L333
    L74:
        if (r42.equals("INVALID_PENDING_TOKEN") == false) goto L333;
        r12 = '@';
        goto L333
    L78:
        if (r42.equals("RESET_PASSWORD_EXCEED_LIMIT") == false) goto L333;
        r12 = '?';
        goto L333
    L82:
        if (r42.equals("INVALID_MESSAGE_PAYLOAD") == false) goto L333;
        r12 = '>';
        goto L333
    L86:
        if (r42.equals("MISSING_CLIENT_IDENTIFIER") == false) goto L333;
        r12 = '=';
        goto L333
    L90:
        if (r42.equals("REQUIRES_SECOND_FACTOR_AUTH") == false) goto L333;
        r12 = '<';
        goto L333
    L94:
        if (r42.equals("WEB_CONTEXT_CANCELED") == false) goto L333;
        r12 = ';';
        goto L333
    L98:
        if (r42.equals("CREDENTIAL_MISMATCH") == false) goto L333;
        r12 = ':';
        goto L333
    L102:
        if (r42.equals("INVALID_PROVIDER_ID") == false) goto L333;
        r12 = '9';
        goto L333
    L106:
        if (r42.equals("INVALID_VERIFICATION_PROOF") == false) goto L333;
        r12 = '8';
        goto L333
    L110:
        if (r42.equals("INVALID_MFA_PENDING_CREDENTIAL") == false) goto L333;
        r12 = '7';
        goto L333
    L114:
        if (r42.equals("REJECTED_CREDENTIAL") == false) goto L333;
        r12 = '6';
        goto L333
    L118:
        if (r42.equals("UNVERIFIED_EMAIL") == false) goto L333;
        r12 = '5';
        goto L333
    L122:
        if (r42.equals("PASSWORD_LOGIN_DISABLED") == false) goto L333;
        r12 = '4';
        goto L333
    L126:
        if (r42.equals("MISSING_RECAPTCHA_VERSION") == false) goto L333;
        r12 = '3';
        goto L333
    L130:
        if (r42.equals("MISSING_CLIENT_TYPE") == false) goto L333;
        r12 = '2';
        goto L333
    L134:
        if (r42.equals("WEB_STORAGE_UNSUPPORTED") == false) goto L333;
        r12 = '1';
        goto L333
    L138:
        if (r42.equals("INVALID_ID_TOKEN") == false) goto L333;
        r12 = '0';
        goto L333
    L142:
        if (r42.equals("EMAIL_EXISTS") == false) goto L333;
        r12 = '/';
        goto L333
    L146:
        if (r42.equals("UNSUPPORTED_PASSTHROUGH_OPERATION") == false) goto L333;
        r12 = '.';
        goto L333
    L150:
        if (r42.equals("MISSING_MFA_PENDING_CREDENTIAL") == false) goto L333;
        r12 = '-';
        goto L333
    L154:
        if (r42.equals("INVALID_DYNAMIC_LINK_DOMAIN") == false) goto L333;
        r12 = ',';
        goto L333
    L158:
        if (r42.equals("MISSING_PHONE_NUMBER") == false) goto L333;
        r12 = '+';
        goto L333
    L162:
        if (r42.equals("INVALID_SENDER") == false) goto L333;
        r12 = '*';
        goto L333
    L166:
        if (r42.equals("UNSUPPORTED_FIRST_FACTOR") == false) goto L333;
        r12 = ')';
        goto L333
    L170:
        if (r42.equals("EMAIL_NOT_FOUND") == false) goto L333;
        r12 = '(';
        goto L333
    L174:
        if (r42.equals("WEAK_PASSWORD") == false) goto L333;
        r12 = '\'';
        goto L333
    L178:
        if (r42.equals("CAPTCHA_CHECK_FAILED") == false) goto L333;
        r12 = '&';
        goto L333
    L182:
        if (r42.equals("USER_NOT_FOUND") == false) goto L333;
        r12 = '%';
        goto L333
    L186:
        if (r42.equals("MISSING_MFA_ENROLLMENT_ID") == false) goto L333;
        r12 = '$';
        goto L333
    L190:
        if (r42.equals("SECOND_FACTOR_LIMIT_EXCEEDED") == false) goto L333;
        r12 = '#';
        goto L333
    L194:
        if (r42.equals("WEB_INTERNAL_ERROR") == false) goto L333;
        r12 = '\"';
        goto L333
    L198:
        if (r42.equals("OPERATION_NOT_ALLOWED") == false) goto L333;
        r12 = '!';
        goto L333
    L202:
        if (r42.equals("INVALID_RECAPTCHA_ACTION") == false) goto L333;
        r12 = ' ';
        goto L333
    L206:
        if (r42.equals("INVALID_LOGIN_CREDENTIALS") == false) goto L333;
        r12 = 31;
        goto L333
    L210:
        if (r42.equals("INVALID_REQ_TYPE") == false) goto L333;
        r12 = 30;
        goto L333
    L214:
        if (r42.equals("TIMEOUT") == false) goto L333;
        r12 = 29;
        goto L333
    L218:
        if (r42.equals("CREDENTIAL_TOO_OLD_LOGIN_AGAIN") == false) goto L333;
        r12 = 28;
        goto L333
    L222:
        if (r42.equals("MISSING_PASSWORD") == false) goto L333;
        r12 = 27;
        goto L333
    L226:
        if (r42.equals("MFA_ENROLLMENT_NOT_FOUND") == false) goto L333;
        r12 = 26;
        goto L333
    L230:
        if (r42.equals("NO_SUCH_PROVIDER") == false) goto L333;
        r12 = 25;
        goto L333
    L234:
        if (r42.equals("INVALID_CERT_HASH") == false) goto L333;
        r12 = 24;
        goto L333
    L238:
        if (r42.equals("MISSING_OR_INVALID_NONCE") == false) goto L333;
        r12 = 23;
        goto L333
    L242:
        if (r42.equals("ADMIN_ONLY_OPERATION") == false) goto L333;
        r12 = 22;
        goto L333
    L246:
        if (r42.equals("INVALID_EMAIL") == false) goto L333;
        r12 = 21;
        goto L333
    L250:
        if (r42.equals("SECOND_FACTOR_EXISTS") == false) goto L333;
        r12 = 20;
        goto L333
    L254:
        if (r42.equals("INVALID_SESSION_INFO") == false) goto L333;
        r12 = 19;
        goto L333
    L258:
        if (r42.equals("ALTERNATE_CLIENT_IDENTIFIER_REQUIRED") == false) goto L333;
        r12 = 18;
        goto L333
    L262:
        if (r42.equals("INVALID_TENANT_ID") == false) goto L333;
        r12 = 17;
        goto L333
    L266:
        if (r42.equals("TOKEN_EXPIRED") == false) goto L333;
        r12 = 16;
        goto L333
    L270:
        if (r42.equals("INVALID_HOSTING_LINK_DOMAIN") == false) goto L333;
        r12 = 15;
        goto L333
    L274:
        if (r42.equals("INVALID_CODE") == false) goto L333;
        r12 = 14;
        goto L333
    L278:
        if (r42.equals("MISSING_EMAIL") == false) goto L333;
        r12 = '\r';
        goto L333
    L282:
        if (r42.equals("INVALID_OOB_CODE") == false) goto L333;
        r12 = '\f';
        goto L333
    L286:
        if (r42.equals("UNAUTHORIZED_DOMAIN") == false) goto L333;
        r12 = 11;
        goto L333
    L290:
        if (r42.equals("EXPIRED_OOB_CODE") == false) goto L333;
        r12 = '\n';
        goto L333
    L294:
        if (r42.equals("RECAPTCHA_NOT_ENABLED") == false) goto L333;
        r12 = '\t';
        goto L333
    L298:
        if (r42.equals("INVALID_RECAPTCHA_VERSION") == false) goto L333;
        r12 = '\b';
        goto L333
    L302:
        if (r42.equals("WEB_NETWORK_REQUEST_FAILED") == false) goto L333;
        r12 = 7;
        goto L333
    L306:
        if (r42.equals("QUOTA_EXCEEDED") == false) goto L333;
        r12 = 6;
        goto L333
    L310:
        if (r42.equals("DYNAMIC_LINK_NOT_ACTIVATED") == false) goto L333;
        r12 = 5;
        goto L333
    L314:
        if (r42.equals("INVALID_IDP_RESPONSE") == false) goto L333;
        r12 = 4;
        goto L333
    L318:
        if (r42.equals("INTERNAL_SUCCESS_SIGN_OUT") == false) goto L333;
        r12 = 3;
        goto L333
    L322:
        if (r42.equals("WEB_CONTEXT_ALREADY_PRESENTED") == false) goto L333;
        r12 = 2;
        goto L333
    L326:
        if (r42.equals("INVALID_RECIPIENT_EMAIL") == false) goto L333;
        r12 = 1;
        goto L333
    L330:
        if (r42.equals("USER_CANCELLED") == false) goto L333;
        r12 = 0;
        goto L333
    }

    public static synchronized ClassLoader X() {
        monitor-enter(h.class);
    L49:
        th = move-exception;
        throw th;
    L5:
        if (f3465a != null) goto L65;
        Thread r22 = f3466b;     // Catch: Throwable -> L49
        ClassLoader r32 = null;
        if (r22 != null) goto L53;
        ThreadGroup r23 = Looper.getMainLooper().getThread().getThreadGroup();     // Catch: Throwable -> L49
        if (r23 != null) goto L12;
        r22 = null;
    L46:
        f3466b = r22;     // Catch: Throwable -> L49
        if (r22 != null) goto L53;
    L61:
        f3465a = r32;     // Catch: Throwable -> L49
        goto L65
    L12:
        monitor-enter(Void.class);     // Catch: Throwable -> L49
        int r6 = r23.activeGroupCount();     // Catch: Throwable -> L19 SecurityException -> L21
        ThreadGroup[] r7 = new ThreadGroup[r6];     // Catch: Throwable -> L19 SecurityException -> L21
        r23.enumerate(r7);     // Catch: Throwable -> L19 SecurityException -> L21
        int r8 = 0;
        int r9 = 0;
    L14:
        if (r9 >= r6) goto L23;
        ThreadGroup r10 = r7[r9];     // Catch: Throwable -> L19 SecurityException -> L21
        if ("dynamiteLoader".equals(r10.getName()) == true) goto L24;
        r9 = r9 + 1;     // Catch: Throwable -> L19 SecurityException -> L21
    L24:
        if (r10 != null) goto L26;
        r10 = new ThreadGroup(r23, "dynamiteLoader");     // Catch: Throwable -> L19 SecurityException -> L21
    L26:
        int r24 = r10.activeCount();     // Catch: Throwable -> L19 SecurityException -> L21
        Thread[] r62 = new Thread[r24];     // Catch: Throwable -> L19 SecurityException -> L21
        r10.enumerate(r62);     // Catch: Throwable -> L19 SecurityException -> L21
    L27:
        if (r8 >= r24) goto L32;
        Thread r72 = r62[r8];     // Catch: Throwable -> L19 SecurityException -> L21
        if ("GmsDynamite".equals(r72.getName()) == true) goto L33;
        r8 = r8 + 1;
    L33:
        if (r72 == null) goto L77;
    L44:
        monitor-exit(Void.class);     // Catch: Throwable -> L19
        r22 = r72;
        goto L46
    L77:
        g r25 = new g(r10, "GmsDynamite");     // Catch: Throwable -> L19 SecurityException -> L40
        r25.setContextClassLoader(null);     // Catch: Throwable -> L19 SecurityException -> L37
        r25.start();     // Catch: Throwable -> L19 SecurityException -> L37
        r72 = r25;
    L37:
        SecurityException e6 = e;
        r72 = r25;
    L43:
        String r63 = e6.getMessage();     // Catch: Throwable -> L19
        StringBuilder r92 = new StringBuilder(String.valueOf(r63).length() + 39);     // Catch: Throwable -> L19
        r92.append("Failed to enumerate thread/threadgroup ");     // Catch: Throwable -> L19
        r92.append(r63);     // Catch: Throwable -> L19
        Log.w("DynamiteLoaderV2CL", r92.toString());     // Catch: Throwable -> L19
    L40:
        e = move-exception;
        e6 = e;
        goto L43
    L32:
        r72 = null;
        goto L33
    L23:
        r10 = null;
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L49
    L21:
        e = move-exception;
        e6 = e;
        r72 = null;
    L53:
        monitor-enter(r22);     // Catch: Throwable -> L49
        r32 = f3466b.getContextClassLoader();     // Catch: Throwable -> L56 SecurityException -> L58
    L60:
        monitor-exit(r22);     // Catch: Throwable -> L56
    L58:
        e = move-exception;
        String r42 = e.getMessage();     // Catch: Throwable -> L56
        StringBuilder r73 = new StringBuilder(String.valueOf(r42).length() + 41);     // Catch: Throwable -> L56
        r73.append("Failed to get thread context classloader ");     // Catch: Throwable -> L56
        r73.append(r42);     // Catch: Throwable -> L56
        Log.w("DynamiteLoaderV2CL", r73.toString());     // Catch: Throwable -> L56
    L56:
        th = move-exception;
        throw th;     // Catch: Throwable -> L49
    L65:
        ClassLoader r12 = f3465a;     // Catch: Throwable -> L49
        monitor-exit(h.class);
        return r12;
    }

    public static final void a(String r30, B5.a r31, C0488p r32, int r33, int r34) {
        r32.U(-94189559);
        if (r32.f(r30) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r33 | r02;
        int r12 = r34 & 2;
        if (r12 == 0) goto L10;
        int r04 = r03 | 48;
        B5.a r22 = r31;
    L9:
        int r18 = r04;
        if ((r18 & 19) != 18) goto L22;
        if (r32.z() == false) goto L22;
        r32.N();
    L89:
        C0481l0 r05 = r32.s();
        if (r05 == null) goto L93;
        r05.f6460d = new M0(r30, r22, r33, r34);
        return;
    L93:
        return;
    L22:
        if (r12 == 0) goto L24;
        B5.a r19 = null;
    L25:
        final Context r7 = (Context) r32.k(AndroidCompositionLocals_androidKt.f9091b);
        Object r06 = r32.I();
        Object r8 = C0480l.f6456a;
        if (r06 != r8) goto L28;
        Object r13 = new C0500w(C0464d.A(r32));
        r32.c0(r13);
        r06 = r13;
    L28:
        Q5.c r9 = ((C0500w) r06).f6594a;
        r32.T(238430378);
        boolean r07 = r32.f(r7);
        Object r14 = r32.I();
        if (r07 == true) goto L31;
        if (r14 == r8) goto L31;
    L32:
        SharedPreferences r10 = (SharedPreferences) r14;
        r32.p(false);
        r32.T(238432571);
        Object r08 = r32.I();
        if (r08 != r8) goto L35;
        r08 = C0464d.L(0);
        r32.c0(r08);
    L35:
        C0461b0 r09 = (C0461b0) r08;
        r32.p(false);
        r32.T(238434992);
        boolean r15 = r32.h(r10);
        Object r23 = r32.I();
        if (r15 == true) goto L38;
        if (r23 == r8) goto L38;
    L39:
        r32.p(false);
        C0464d.c(r10, (B5.c) r23, r32);
        int r16 = r09.f();
        r32.T(238444239);
        boolean r17 = r32.d(r16) | r32.f(r7);
        Object r24 = r32.I();
        if (r17 == true) goto L42;
        if (r24 == r8) goto L42;
    L43:
        List r122 = (List) r24;
        r32.p(false);
        int r110 = r09.f();
        r32.T(238446545);
        boolean r111 = r32.d(r110) | r32.f(r7);
        Object r25 = r32.I();
        if (r111 == true) goto L46;
        if (r25 == r8) goto L46;
    L47:
        List r132 = (List) r25;
        r32.p(false);
        int r010 = r09.f();
        r32.T(238449159);
        boolean r011 = r32.d(r010);
        Object r112 = r32.I();
        if (r011 == true) goto L50;
        if (r112 == r8) goto L50;
    L51:
        boolean r162 = ((Boolean) r112).booleanValue();
        r32.p(false);
        r32.T(238452566);
        Object r012 = r32.I();
        S.Q r52 = S.Q.f6396f;
        if (r012 != r8) goto L54;
        r012 = C0464d.M(Boolean.valueOf(C(r7)), r52);
        r32.c0(r012);
    L54:
        final X r42 = (X) r012;
        r32.p(false);
        r32.T(238455576);
        Object r013 = r32.I();
        if (r013 != r8) goto L57;
        r013 = C0464d.M(Boolean.valueOf(new y(r7).a()), r52);
        r32.c0(r013);
    L57:
        final X r35 = (X) r013;
        r32.p(false);
        r32.T(238459834);
        boolean r014 = r32.h(r7);
        Object r113 = r32.I();
        if (r014 == true) goto L60;
        if (r113 == r8) goto L60;
    L61:
        r32.p(false);
        AbstractC1693g.f(r7, null, (B5.c) r113, r32, 0);
        v r015 = new v(3);
        r32.T(238469341);
        boolean r114 = r32.h(r7);
        Object r26 = r32.I();
        if (r114 == true) goto L64;
        if (r26 == r8) goto L64;
    L65:
        r32.p(false);
        C0966h r172 = A.G(r015, (B5.c) r26, r32, 0);
        v r016 = new v(2);
        r32.T(238475229);
        boolean r115 = r32.h(r7);
        Object r27 = r32.I();
        if (r115 == true) goto L68;
        if (r27 == r8) goto L68;
    L69:
        r32.p(false);
        C0966h r20 = A.G(r016, (B5.c) r27, r32, 0);
        v r017 = new v(3);
        r32.T(238481026);
        boolean r116 = r32.h(r7);
        Object r28 = r32.I();
        if (r116 == true) goto L72;
        if (r28 == r8) goto L72;
    L73:
        r32.p(false);
        C0966h r21 = A.G(r017, (B5.c) r28, r32, 0);
        r32.T(238484867);
        Object r018 = r32.I();
        if (r018 != r8) goto L76;
        r018 = C0464d.M(null, r52);
        r32.c0(r018);
    L76:
        X r222 = (X) r018;
        r32.p(false);
        Object[] r019 = new Object[0];
        r32.T(238487248);
        Object r117 = r32.I();
        if (r117 != r8) goto L79;
        r117 = new G0(7);
        r32.c0(r117);
    L79:
        r32.p(false);
        X r232 = (X) A.H(r019, null, (B5.a) r117, r32, 3072, 6);
        Object[] r020 = new Object[0];
        r32.T(238489108);
        Object r118 = r32.I();
        if (r118 != r8) goto L82;
        r118 = new G0(8);
        r32.c0(r118);
    L82:
        r32.p(false);
        C0461b0 r272 = (C0461b0) A.H(r020, null, (B5.a) r118, r32, 3072, 6);
        r32.T(238490492);
        Object r021 = r32.I();
        if (r021 != r8) goto L85;
        r021 = C0464d.M(Boolean.FALSE, r52);
        r32.c0(r021);
    L85:
        X r282 = (X) r021;
        r32.p(false);
        r32.T(238492260);
        Object r022 = r32.I();
        if (r022 != r8) goto L88;
        r022 = C0464d.M(null, r52);
        r32.c0(r022);
    L88:
        r32.p(false);
        I2.b.l("Places", "Arrival and departure alerts on this phone", r19, a0.f.b(198574411, new I1(r30, r162, r122, r9, r7, r10, r132, r222, r232, r20, r172, r21, r272, r282, r42, r35, (X) r022), r32), r32, ((r18 << 3) & 896) | 3126, 0);
        r22 = r19;
    L72:
        final int r119 = 2;
        r28 = new C0655z1(r7, r35, r119);
        r32.c0(r28);
    L68:
        final int r120 = 1;
        r27 = new C0655z1(r7, r42, r120);
        r32.c0(r27);
    L64:
        final int r121 = 0;
        r26 = new C0655z1(r7, r42, r121);
        r32.c0(r26);
    L60:
        r113 = new U(r7, r42, r35);
        r32.c0(r113);
    L50:
        r112 = Boolean.valueOf(r10.getBoolean("monitoringUnavailable", false));
        r32.c0(r112);
    L46:
        r25 = L(r7);
        r32.c0(r25);
    L42:
        r24 = h(r7);
        r32.c0(r24);
    L38:
        r23 = new D3.m(7, r10, r09);
        r32.c0(r23);
    L31:
        r14 = M(r7);
        r32.c0(r14);
        goto L32
    L24:
        r19 = r22;
        goto L25
    L10:
        r22 = r31;
        if (r32.h(r22) == false) goto L13;
        int r36 = 32;
    L14:
        r04 = r03 | r36;
        goto L9
    L13:
        r36 = 16;
        goto L14
    L5:
        r02 = 2;
        goto L6
    }

    public static final boolean b(X r02) {
        return ((Boolean) r02.getValue()).booleanValue();
    }

    public static final C1244d c(long r52, long r7) {
        float r12 = C1243c.d(r52);
        float r22 = C1243c.e(r52);
        float r32 = C1243c.d(r52);
        float r42 = C1246f.d(r7) + r32;
        float r53 = C1243c.e(r52);
        return new C1244d(r12, r22, r42, C1246f.b(r7) + r53);
    }

    public static final X4.b d(B5.c r24) {
        X4.a r02 = new X4.a();
        r02.f7302a = true;
        r02.f7303b = 8388659;
        r02.f7304c = 4.0f;
        r02.f7305d = 4.0f;
        r02.f7306e = 4.0f;
        r02.f7307f = 4.0f;
        r02.g = -16777216;
        r02.f7308h = -16777216;
        r02.f7309i = -1;
        r02.j = 2.0f;
        r02.f7310k = 2.0f;
        r02.f7311l = 8.0f;
        r02.f7312m = 2.0f;
        r02.f7313n = 8.0f;
        r02.f7314o = true;
        r02.f7315p = 15;
        r02.f7316q = true;
        r02.f7317r = 0.5f;
        r24.invoke(r02);
        return new X4.b(r02.f7302a, r02.f7303b, r02.f7304c, r02.f7305d, r02.f7306e, r02.f7307f, r02.g, r02.f7308h, r02.f7309i, r02.j, r02.f7310k, r02.f7311l, r02.f7312m, r02.f7313n, r02.f7314o, r02.f7315p, r02.f7316q, r02.f7317r, r02.f7318s);
    }

    public static final void e(boolean r14, X0.h r15, O r16, C0488p r17, int r18) {
        r17.U(-1344558920);
        if ((r18 & 6) == 0) goto L5;
        int r02 = r18;
    L11:
        if ((r18 & 48) != 0) goto L18;
        if (r17.f(r15) == false) goto L15;
        int r22 = 32;
    L16:
        r02 = r02 | r22;
        goto L18
    L15:
        r22 = 16;
    L18:
        if ((r18 & 384) != 0) goto L25;
        if (r17.h(r16) == false) goto L22;
        int r23 = 256;
    L23:
        r02 = r02 | r23;
        goto L25
    L22:
        r23 = 128;
    L25:
        if ((r02 & 147) == 146) goto L27;
    L30:
        int r24 = r02 & 14;
        boolean r32 = false;
        if (r24 != 4) goto L33;
        boolean r52 = true;
    L34:
        boolean r53 = r52 | r17.f(r16);
        Object r6 = r17.I();
        Object r7 = C0480l.f6456a;
        if (r53 == true) goto L37;
        if (r6 == r7) goto L37;
    L38:
        f0 r62 = (f0) r6;
        boolean r54 = r17.h(r16);
        if (r24 != 4) goto L41;
        r32 = true;
    L41:
        boolean r12 = r54 | r32;
        Object r25 = r17.I();
        if (r12 == true) goto L44;
        if (r25 == r7) goto L44;
    L45:
        InterfaceC0271l r13 = (InterfaceC0271l) r25;
        boolean r33 = M0.I.f(r16.j().f6626b);
        boolean r26 = r17.h(r62);
        Object r42 = r17.I();
        if (r26 == true) goto L48;
        if (r42 == r7) goto L48;
    L49:
        A.i(r13, r14, r15, r33, 0, new SuspendPointerInputElement(r62, null, (B5.e) r42, 6), r17, (r02 << 3) & 1008);
    L50:
        C0481l0 r03 = r17.s();
        if (r03 == null) goto L54;
        r03.f6460d = new C0265f(r14, r15, r16, r18);
        return;
    L54:
        return;
    L48:
        r42 = new K.Q(r62, null);
        r17.c0(r42);
    L44:
        r25 = new P(r16, r14);
        r17.c0(r25);
    L37:
        r6 = new N(r16, r14);
        r17.c0(r6);
        goto L38
    L33:
        r52 = false;
        goto L34
    L27:
        if (r17.z() == false) goto L30;
        r17.N();
        goto L50
    L5:
        if (r17.g(r14) == false) goto L7;
        int r04 = 4;
    L8:
        r02 = r04 | r18;
        goto L11
    L7:
        r04 = 2;
        goto L8
    }

    public static final void f(Q5.c r22, X r32, X r42, B5.c r52) {
        if (b(r32) == true) goto L7;
        r32.setValue(Boolean.TRUE);
        r42.setValue(null);
        F.x(r22, null, new K1(r52, r42, r32, null), 3);
        return;
    }

    public static final Object g(Context r21, List r22, AbstractC1789i r23) {
        boolean r12 = r22.isEmpty();
        C1514n r24 = C1514n.f14137a;
        if (r12 == false) goto L6;
        return r24;
    L6:
        if (C(r21) == false) goto L39;
        ArrayList r13 = new ArrayList();
        ArrayList r32 = new ArrayList(AbstractC1547m.i0(r22));
        Iterator r42 = r22.iterator();
    L8:
        boolean r6 = false;
        if (r42.hasNext() == false) goto L26;
        C0594k r52 = (C0594k) r42.next();
        String r9 = r52.f8376a;
        Point r8 = r52.f8378c;
        double r122 = r8.latitude();
        double r14 = r8.longitude();
        float r53 = r52.f8379d;
        if (r122 >= (-90.0d)) goto L13;
    L15:
        boolean r82 = false;
    L16:
        StringBuilder r11 = new StringBuilder(String.valueOf(r122).length() + 18);
        r11.append("Invalid latitude: ");
        r11.append(r122);
        I.a(r11.toString(), r82);
        if (r14 >= (-180.0d)) goto L19;
    L21:
        boolean r83 = false;
    L22:
        StringBuilder r112 = new StringBuilder(String.valueOf(r14).length() + 19);
        r112.append("Invalid longitude: ");
        r112.append(r14);
        I.a(r112.toString(), r83);
        if (r53 <= 0.0f) goto L25;
        r6 = true;
    L25:
        StringBuilder r84 = new StringBuilder(String.valueOf(r53).length() + 16);
        r84.append("Invalid radius: ");
        r84.append(r53);
        I.a(r84.toString(), r6);
        r32.add(new zzek(r9, 3, 1, r122, r14, r53, -1, 0, -1));
        goto L8
    L19:
        if (r14 > 180.0d) goto L21;
        r83 = true;
        goto L22
    L13:
        if (r122 > 90.0d) goto L15;
        r82 = true;
        goto L16
    L26:
        Iterator r33 = r32.iterator();
    L28:
        if (r33.hasNext() == false) goto L30;
        InterfaceC0456k r43 = (InterfaceC0456k) r33.next();
        I.a("Geofence must be created using Geofence.Builder.", r43 instanceof zzek);
        r13.add((zzek) r43);
        goto L28
    L30:
        I.a("No geofence has been added to this request.", !r13.isEmpty());
        Q2.m r34 = new Q2.m(0, null, new ArrayList(r13));
        int r15 = Q2.r.f5820a;
        zzct r16 = new zzct(r21);
        Intent r44 = new Intent(r21, PlaceAlertReceiver.class).setAction("com.findnext.app.PLACE_TRANSITION");
        if (Build.VERSION.SDK_INT < 31) goto L33;
        int r54 = 33554432;
    L34:
        PendingIntent r02 = PendingIntent.getBroadcast(r21, 0, r44, r54 | 134217728);
        kotlin.jvm.internal.l.f(r02, "getBroadcast(...)");
        Task<Void> r03 = r16.addGeofences(r34, r02);
        kotlin.jvm.internal.l.f(r03, "addGeofences(...)");
        Object r04 = AbstractC0552a.w(r03, r23);
        if (r04 == EnumC1740a.f15587a) goto L37;
        return r24;
    L37:
        return r04;
    L33:
        r54 = 0;
        goto L34
    L39:
        throw new IllegalStateException("Check failed.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [o5.i] */
    public static final List h(Context r10) {
        Map<String, ?> r102 = M(r10).getAll();
        kotlin.jvm.internal.l.f(r102, "getAll(...)");
        ArrayList r02 = new ArrayList();
        Iterator<Map.Entry<String, ?>> r103 = r102.entrySet().iterator();
    L4:
        if (r103.hasNext() == false) goto L22;
        Map.Entry<String, ?> r12 = r103.next();
        String r22 = r12.getKey();
        Object r13 = r12.getValue();
        kotlin.jvm.internal.l.d(r22);
        C0594k r52 = null;
        if (K5.m.i0(r22, "place:", false) == true) goto L8;
    L19:
        if (r52 == null) goto L4;
        r02.add(r52);
        goto L4
    L8:
        if ((r13 instanceof String) == false) goto L19;
        JSONObject r32 = new JSONObject((String) r13);     // Catch: Throwable -> L12
        String r23 = K5.f.x0(r22, "place:");     // Catch: Throwable -> L12
        String r42 = r32.getString("name");     // Catch: Throwable -> L12
        kotlin.jvm.internal.l.f(r42, "getString(...)");     // Catch: Throwable -> L12
        Point r6 = Point.fromLngLat(r32.getDouble("longitude"), r32.getDouble("latitude"));     // Catch: Throwable -> L12
        kotlin.jvm.internal.l.f(r6, "fromLngLat(...)");     // Catch: Throwable -> L12
        C0594k r14 = new C0594k(r23, r42, r6, r32.getInt("radius"));     // Catch: Throwable -> L12
    L15:
        if ((r14 instanceof C1509i) == true) goto L18;
        r52 = r14;
    L18:
        r52 = r52;
    L12:
        th = move-exception;
        r14 = s(th);
        goto L15
    L22:
        return AbstractC1545k.E0(r02, new C0559b0(1));
    }

    public static v3.k i(v3.k r7) {
        l(r7);
        if ((r7 instanceof v3.j) == false) goto L5;
        return r7;
    L5:
        C1828d r72 = (C1828d) r7;
        List r02 = Collections.unmodifiableList(r72.f16182a);
        if (r02.size() == 1) goto L8;
        Iterator r12 = r72.f16182a.iterator();
    L11:
        if (r12.hasNext() == false) goto L51;
        if ((((v3.k) r12.next()) instanceof C1828d) == false) goto L11;
        ArrayList r13 = new ArrayList();
        Iterator r03 = r02.iterator();
    L16:
        if (r03.hasNext() == false) goto L18;
        r13.add(i((v3.k) r03.next()));
        goto L16
    L18:
        ArrayList r04 = new ArrayList();
        Iterator r14 = r13.iterator();
    L19:
        boolean r42 = r14.hasNext();
        int r52 = r72.f16183b;
        if (r42 == false) goto L31;
        v3.k r43 = (v3.k) r14.next();
        if ((r43 instanceof v3.j) == true) goto L23;
        if ((r43 instanceof C1828d) == false) goto L19;
        C1828d r44 = (C1828d) r43;
        if (AbstractC1756i.c(r44.f16183b, r52) == true) goto L28;
        r04.add(r44);
        goto L19
    L28:
        r04.addAll(Collections.unmodifiableList(r44.f16182a));
        goto L19
    L23:
        r04.add(r43);
        goto L19
    L31:
        if (r04.size() != 1) goto L35;
        return (v3.k) r04.get(0);
    L35:
        return new C1828d(r52, r04);
    L51:
        return r72;
    L8:
        return i((v3.k) r02.get(0));
    }

    public static C1828d j(v3.j r22, C1828d r32) {
        boolean r02 = r32.e();
        ArrayList r12 = r32.f16182a;
        if (r02 == false) goto L6;
        List r23 = Collections.singletonList(r22);
        ArrayList r03 = new ArrayList(r12);
        r03.addAll(r23);
        return new C1828d(r32.f16183b, r03);
    L6:
        ArrayList r33 = new ArrayList();
        Iterator r04 = Collections.unmodifiableList(r12).iterator();
    L8:
        if (r04.hasNext() == false) goto L11;
        r33.add(k(r22, (v3.k) r04.next()));
        goto L8
    L11:
        return new C1828d(2, r33);
    }

    public static v3.k k(v3.k r52, v3.k r6) {
        l(r52);
        l(r6);
        boolean r22 = r52 instanceof v3.j;
        boolean r32 = true;
        if (r22 == true) goto L5;
    L7:
        if (r22 == false) goto L12;
        if ((r6 instanceof C1828d) == false) goto L12;
        C1828d r23 = j((v3.j) r52, (C1828d) r6);
    L39:
        return i(r23);
    L12:
        if ((r52 instanceof C1828d) == true) goto L14;
    L16:
        C1828d r53 = (C1828d) r52;
        C1828d r62 = (C1828d) r6;
        if (Collections.unmodifiableList(r53.f16182a).isEmpty() == false) goto L19;
    L21:
        r32 = false;
    L22:
        D5.b.B(r32, "Found an empty composite filter", new Object[0]);
        boolean r02 = r53.e();
        int r24 = r53.f16183b;
        if (r02 == true) goto L25;
    L28:
        if (r24 != 2) goto L30;
        C1828d r03 = r53;
    L31:
        if (r24 != 2) goto L33;
        r53 = r62;
    L33:
        ArrayList r63 = new ArrayList();
        Iterator r04 = Collections.unmodifiableList(r03.f16182a).iterator();
    L35:
        if (r04.hasNext() == false) goto L37;
        r63.add(k((v3.k) r04.next(), r53));
        goto L35
    L37:
        C1828d r54 = new C1828d(2, r63);
    L27:
        r23 = r54;
        goto L39
    L30:
        r03 = r62;
        goto L31
    L25:
        if (r62.e() == false) goto L28;
        List r64 = Collections.unmodifiableList(r62.f16182a);
        ArrayList r05 = new ArrayList(r53.f16182a);
        r05.addAll(r64);
        r54 = new C1828d(r24, r05);
        goto L27
    L19:
        if (Collections.unmodifiableList(r62.f16182a).isEmpty() == true) goto L21;
    L14:
        if ((r6 instanceof v3.j) == false) goto L16;
        r23 = j((v3.j) r6, (C1828d) r52);
        goto L39
    L5:
        if ((r6 instanceof v3.j) == false) goto L7;
        r23 = new C1828d(1, Arrays.asList(new v3.k[]{(v3.j) r52, (v3.j) r6}));
        goto L39
    }

    public static void l(v3.k r22) {
        if ((r22 instanceof v3.j) == false) goto L5;
    L8:
        boolean r23 = true;
    L9:
        D5.b.B(r23, "Only field filters and composite filters are accepted.", new Object[0]);
        return;
    L5:
        if ((r22 instanceof C1828d) == true) goto L8;
        r23 = false;
        goto L9
    }

    public static void m(Object r22, StringBuilder r32) {
        if (r22 != null) goto L4;
        r32.append("null");
        return;
    L4:
        String r02 = r22.getClass().getSimpleName();
        if (r02.length() > 0) goto L9;
        r02 = r22.getClass().getName();
        int r12 = r02.lastIndexOf(46);
        if (r12 <= 0) goto L9;
        r02 = r02.substring(r12 + 1);
    L9:
        r32.append(r02);
        r32.append('{');
        r32.append(Integer.toHexString(System.identityHashCode(r22)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [p5.s] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean n(ArrayList r11) {
        if (r11.size() >= 2) goto L6;
        return true;
    L6:
        if (r11.size() != 0) goto L8;
    L13:
        ?? r02 = C1553s.f14914a;
    L15:
        if (r02.size() != 1) goto L18;
        long r32 = ((C1243c) AbstractC1545k.u0(r02)).f12873a;
    L27:
        if (C1243c.e(r32) >= C1243c.d(r32)) goto L30;
        return true;
    L30:
        return false;
    L18:
        if (r02.isEmpty() == true) goto L32;
        Object r112 = AbstractC1545k.u0(r02);
        int r33 = AbstractC1546l.d0(r02);
        if (1 > r33) goto L25;
        int r42 = 1;
    L22:
        r112 = new C1243c(C1243c.i(((C1243c) r112).f12873a, ((C1243c) r02.get(r42)).f12873a));
        if (r42 == r33) goto L25;
        r42 = r42 + 1;
    L25:
        r32 = ((C1243c) r112).f12873a;
        goto L27
    L32:
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    L8:
        if (r11.size() == 1) goto L13;
        r02 = new ArrayList();
        Object r34 = r11.get(0);
        int r43 = AbstractC1546l.d0(r11);
        int r52 = 0;
    L11:
        if (r52 >= r43) goto L15;
        r52 = r52 + 1;
        Object r6 = r11.get(r52);
        K0.o r7 = (K0.o) r6;
        K0.o r35 = (K0.o) r34;
        r02.add(new C1243c(I2.b.j(Math.abs(C1243c.d(r35.e().a()) - C1243c.d(r7.e().a())), Math.abs(C1243c.e(r35.e().a()) - C1243c.e(r7.e().a())))));
        r34 = r6;
        goto L11
    }

    public static int o(Comparable r02, Comparable r12) {
        if (r02 != r12) goto L5;
        return 0;
    L5:
        if (r02 != null) goto L8;
        return -1;
    L8:
        if (r12 != null) goto L12;
        return 1;
    L12:
        return r02.compareTo(r12);
    }

    public static v3.k p(v3.k r52) {
        l(r52);
        if ((r52 instanceof v3.j) == false) goto L5;
        return r52;
    L5:
        C1828d r02 = (C1828d) r52;
        int r22 = 1;
        if (Collections.unmodifiableList(r02.f16182a).size() == 1) goto L8;
        ArrayList r53 = new ArrayList();
        Iterator r12 = Collections.unmodifiableList(r02.f16182a).iterator();
    L11:
        if (r12.hasNext() == false) goto L13;
        r53.add(p((v3.k) r12.next()));
        goto L11
    L13:
        v3.k r54 = i(new C1828d(r02.f16183b, r53));
        if (D(r54) == false) goto L16;
        return r54;
    L16:
        D5.b.B(r54 instanceof C1828d, "field filters are already in DNF form.", new Object[0]);
        C1828d r55 = (C1828d) r54;
        D5.b.B(r55.e(), "Disjunction of filters all of which are already in DNF form is itself in DNF form.", new Object[0]);
        ArrayList r56 = r55.f16182a;
        if (Collections.unmodifiableList(r56).size() <= 1) goto L19;
        boolean r03 = true;
    L20:
        D5.b.B(r03, "Single-filter composite filters are already in DNF form.", new Object[0]);
        v3.k r04 = (v3.k) Collections.unmodifiableList(r56).get(0);
    L22:
        if (r22 >= Collections.unmodifiableList(r56).size()) goto L24;
        r04 = k(r04, (v3.k) Collections.unmodifiableList(r56).get(r22));
        r22 = r22 + 1;
        goto L22
    L24:
        return r04;
    L19:
        r03 = false;
        goto L20
    L8:
        return p((v3.k) r52.b().get(0));
    }

    public static v3.k q(v3.k r52) {
        l(r52);
        ArrayList r02 = new ArrayList();
        if ((r52 instanceof v3.j) == true) goto L5;
        C1828d r53 = (C1828d) r52;
        Iterator r12 = Collections.unmodifiableList(r53.f16182a).iterator();
    L14:
        if (r12.hasNext() == false) goto L17;
        r02.add(q((v3.k) r12.next()));
        goto L14
    L17:
        return new C1828d(r53.f16183b, r02);
    L5:
        if ((r52 instanceof v3.p) == false) goto L20;
        v3.p r54 = (v3.p) r52;
        Iterator r13 = r54.f16210b.G().a().iterator();
    L8:
        if (r13.hasNext() == false) goto L11;
        t0 r22 = (t0) r13.next();
        r02.add(v3.j.e(r54.f16211c, v3.i.f16199d, r22));
        goto L8
    L11:
        return new C1828d(2, r02);
    L20:
        return r52;
    }

    public static I1.s r(Context r8) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        W3.a r02 = new I1.c();
    L6:
        PackageManager r12 = r8.getPackageManager();
        A.q(r12, "Package manager required to locate emoji font provider");
        int r32 = 0;
        Iterator<ResolveInfo> r22 = r12.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
    L8:
        if (r22.hasNext() == false) goto L16;
        ProviderInfo r42 = r22.next().providerInfo;
        if (r42 == null) goto L8;
        ApplicationInfo r6 = r42.applicationInfo;
        if (r6 == null) goto L8;
        if ((r6.flags & 1) != 1) goto L8;
    L17:
        if (r42 != null) goto L30;
    L18:
        G r13 = null;
    L26:
        if (r13 != null) goto L29;
        return null;
    L29:
        return new I1.s(new I1.r(r8, r13));
    L30:
        String r23 = r42.authority;     // Catch: PackageManager.NameNotFoundException -> L24
        String r43 = r42.packageName;     // Catch: PackageManager.NameNotFoundException -> L24
        Signature[] r03 = r02.h(r12, r43);     // Catch: PackageManager.NameNotFoundException -> L24
        ArrayList r14 = new ArrayList();     // Catch: PackageManager.NameNotFoundException -> L24
        int r62 = r03.length;     // Catch: PackageManager.NameNotFoundException -> L24
    L20:
        if (r32 >= r62) goto L22;
        r14.add(r03[r32].toByteArray());     // Catch: PackageManager.NameNotFoundException -> L24
        r32 = r32 + 1;     // Catch: PackageManager.NameNotFoundException -> L24
        goto L20
    L22:
        r13 = new G(r23, r43, "emojicompat-emoji-font", Collections.singletonList(r14));     // Catch: PackageManager.NameNotFoundException -> L24
    L24:
        e = move-exception;
        Log.wtf("emoji2.text.DefaultEmojiConfig", e);
        goto L18
    L16:
        r42 = null;
        goto L17
    L5:
        r02 = new W3.a();
        goto L6
    }

    public static final C1509i s(Throwable r12) {
        kotlin.jvm.internal.l.g(r12, "exception");
        return new C1509i(r12);
    }

    public static final R0.e t(Context r42) {
        D3.f r12 = new D3.f(5);
        r42.getApplicationContext();
        if (Build.VERSION.SDK_INT < 31) goto L5;
        int r43 = R0.l.f6252a.a(r42);
    L7:
        return new R0.e(r12, new R0.a(r43));
    L5:
        r43 = 0;
        goto L7
    }

    public static final boolean w(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final V1.e x(View r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        return (V1.e) J5.k.Y(J5.k.a0(J5.k.Z(V1.f.f7090b, r12), V1.f.f7091c));
    }

    public static n1.i y(Configuration r22) {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return new n1.i(new n1.l(n1.e.a(r22)));
    L7:
        return n1.i.a(new Locale[]{r22.locale});
    }

    public static final B1.a z(View r22) {
        B1.a r12 = (B1.a) r22.getTag(R.id.pooling_container_listener_holder_tag);
        if (r12 != null) goto L6;
        B1.a r13 = new B1.a();
        r22.setTag(R.id.pooling_container_listener_holder_tag, r13);
        return r13;
    L6:
        return r12;
    }

    public abstract String u(byte[] r12, int r22, int r32);

    public abstract int v(String r12, byte[] r22, int r32, int r42);
}
