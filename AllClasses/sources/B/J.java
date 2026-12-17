package B;

import B0.C0069t;
import B0.Z;
import C.C0102d;
import C.C0110l;
import D0.AbstractC0124f;
import D0.C0121c;
import D0.d0;
import D1.V;
import E0.C0188g0;
import E0.C0191h0;
import G.w0;
import L5.C0309n;
import L5.InterfaceC0305l;
import O.C0344a;
import O.C0345b;
import P.T0;
import P.e1;
import S.C0471g0;
import S.C0494s0;
import S.EnumC0483m0;
import S.Q0;
import S.W;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import b0.InterfaceC0722j;
import com.mapbox.maps.MapboxMap;
import e0.AbstractC1005p;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import k0.C1243c;
import o5.C1514n;
import p5.AbstractC1546l;
import p5.C1554t;
import u.C1762o;
import w.C1841i;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class J extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f292b;

    public /* synthetic */ J(Object r12, int r22) {
        this.f291a = r22;
        this.f292b = r12;
        super(0);
    }

    private final Object b() {
        C0494s0 r02 = (C0494s0) this.f292b;
        Object r12 = r02.f6551b;
        monitor-enter(r12);
        InterfaceC0305l r22 = r02.x();     // Catch: Throwable -> L13
        if (((EnumC0483m0) r02.f6565r.getValue()).compareTo(EnumC0483m0.f6465b) <= 0) goto L11;
        monitor-exit(r12);
        if (r22 == null) goto L10;
        C0309n r23 = (C0309n) r22;
        r23.resumeWith(C1514n.f14137a);
    L10:
        return C1514n.f14137a;
    L11:
        Throwable r03 = r02.f6553d;     // Catch: Throwable -> L13
        CancellationException r32 = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");     // Catch: Throwable -> L13
        r32.initCause(r03);     // Catch: Throwable -> L13
        throw r32;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v20, types: [S.M, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Object[]] */
    @Override // B5.a
    public final Object invoke() {
        int r32 = 0;
        switch(this.f291a) {
            case 0: goto L171;
            case 1: goto L159;
            case 2: goto L157;
            case 3: goto L156;
            case 4: goto L133;
            case 5: goto L128;
            case 6: goto L98;
            case 7: goto L96;
            case 8: goto L91;
            case 9: goto L89;
            case 10: goto L80;
            case 11: goto L74;
            case 12: goto L72;
            case 13: goto L70;
            case 14: goto L68;
            case 15: goto L66;
            case 16: goto L64;
            case 17: goto L63;
            case 18: goto L61;
            case 19: goto L54;
            case 20: goto L52;
            case 21: goto L51;
            case 22: goto L48;
            case 23: goto L46;
            case 24: goto L44;
            case 25: goto L42;
            case 26: goto L37;
            case 27: goto L8;
            case 28: goto L7;
            default: goto L4;
        };
    L4:
        Object r02 = ((View) ((O) this.f292b).f318b).getContext().getSystemService("input_method");
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) r02;
    L8:
        C0471g0 r03 = (C0471g0) this.f292b;
        r.z r6 = new r.z(r03.f6435a.size());
        ArrayList r04 = r03.f6435a;
        int r52 = r04.size();
        int r7 = 0;
    L9:
        if (r7 >= r52) goto L36;
        ?? r8 = (S.M) r04.get(r7);
        Object r9 = r8.f6365b;
        int r10 = r8.f6364a;
        if (r9 == null) goto L13;
        Object r92 = new S.L(Integer.valueOf(r10), r8.f6365b);
    L14:
        int r102 = r6.d(r92);
        if (r102 >= 0) goto L17;
        boolean r11 = true;
    L18:
        if (r11 == false) goto L20;
        Object r12 = null;
    L21:
        if (r12 != null) goto L24;
    L31:
        if (r11 == false) goto L33;
        int r103 = ~r102;
        r6.f15090b[r103] = r92;
        r6.f15091c[r103] = r8;
    L34:
        r7 = r7 + 1;
        goto L9
    L33:
        r6.f15091c[r102] = r8;
        goto L34
    L24:
        if ((r12 instanceof List) == true) goto L26;
    L30:
        r8 = AbstractC1546l.f0(new Object[]{r12, r8});
        goto L31
    L26:
        if ((r12 instanceof C5.a) == true) goto L28;
    L29:
        List r122 = kotlin.jvm.internal.A.b(r12);
        r122.add(r8);
        r8 = r122;
        goto L31
    L28:
        if ((r12 instanceof C5.c) == false) goto L30;
    L20:
        r12 = r6.f15091c[r102];
        goto L21
    L17:
        r11 = false;
        goto L18
    L13:
        r92 = Integer.valueOf(r10);
        goto L14
    L36:
        return new W(r6);
    L37:
        C0309n r05 = ((T0) this.f292b).f4960b;
        if (r05.w() == false) goto L41;
        r05.resumeWith(e1.f5095a);
    L41:
        return Boolean.TRUE;
    L42:
        AbstractC0124f.n((C0345b) this.f292b);
        return C1514n.f14137a;
    L44:
        ((C0344a) this.f292b).f4377o.setValue(Boolean.valueOf(!((Boolean) r0.f4377o.getValue()).booleanValue()));
        return C1514n.f14137a;
    L46:
        C1762o r06 = K.G.f3176a;
        return new C1243c(((C1243c) ((Q0) this.f292b).getValue()).f12873a);
    L48:
        J.g r07 = (J.g) this.f292b;
        r07.f3057C = null;
        AbstractC0124f.p(r07);
        AbstractC0124f.o(r07);
        AbstractC0124f.n(r07);
        return Boolean.TRUE;
    L52:
        Object r08 = ((View) ((I.v) this.f292b).f2902b).getContext().getSystemService("input_method");
        kotlin.jvm.internal.l.e(r08, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) r08;
    L54:
        File r09 = (File) ((C0110l) this.f292b).invoke();
        String r13 = r09.getName();
        kotlin.jvm.internal.l.f(r13, "getName(...)");
        if (K5.f.A0(r13, "").equals("preferences_pb") == false) goto L59;
        File r010 = r09.getAbsoluteFile();
        kotlin.jvm.internal.l.f(r010, "file.absoluteFile");
        return r010;
    L59:
        throw new IllegalStateException(("File extension for file: " + r09 + " does not match required extension for Preferences file: preferences_pb").toString());
    L64:
        ((w.l) this.f292b).f16307a.setValue(C1841i.f16305a);
        return C1514n.f14137a;
    L66:
        ((C0191h0) this.f292b).f2049b = null;
        return C1514n.f14137a;
    L68:
        L5.F.f(((C0188g0) this.f292b).f2044c, null);
        return C1514n.f14137a;
    L70:
        ((E.c) this.f292b).N.invoke(Boolean.valueOf(!r0.M));
        return C1514n.f14137a;
    L72:
        ((AnimatorSet) this.f292b).start();
        return C1514n.f14137a;
    L74:
        MapboxMap r011 = ((D4.m) this.f292b).f1645y;
        if (r011 != null) goto L77;
        kotlin.jvm.internal.l.l("mapCameraManagerDelegate");
        throw null;
    L77:
        return r011.getCameraState();
    L80:
        Object r012 = V.f1415d;
        File r14 = (File) this.f292b;
        monitor-enter(r012);
        V.f1414c.remove(r14.getAbsolutePath());     // Catch: Throwable -> L86
        monitor-exit(r012);
        return C1514n.f14137a;
    L86:
        th = move-exception;
        throw th;
    L89:
        l0.O r013 = d0.f1231J;
        ((B5.c) this.f292b).invoke(r013);
        r013.f13015t = r013.f13010o.e(r013.f13012q, r013.f13014s, r013.f13013r);
        return C1514n.f14137a;
    L91:
        d0 r014 = ((d0) this.f292b).f1244s;
        if (r014 == null) goto L95;
        r014.J0();
    L95:
        return C1514n.f14137a;
    L96:
        D0.N r015 = (D0.N) this.f292b;
        r015.a().a(r015.f1163t);
        return C1514n.f14137a;
    L98:
        D0.L r016 = (D0.L) this.f292b;
        D0.N r22 = r016.f1126K;
        r22.f1154k = 0;
        U.d r23 = r22.f1146a.w();
        int r53 = r23.f6956c;
        if (r53 <= 0) goto L106;
        Object[] r24 = r23.f6954a;
        int r72 = 0;
    L101:
        D0.L r82 = ((D0.F) r24[r72]).f1053C.f1161r;
        r82.f1128l = r82.f1129m;
        r82.f1129m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        r82.f1140x = false;
        if (r82.f1132p != 2) goto L104;
        r82.f1132p = 3;
    L104:
        r72 = r72 + 1;
        if (r72 < r53) goto L101;
    L106:
        D0.N r15 = r016.f1126K;
        U.d r25 = r15.f1146a.w();
        int r54 = r25.f6956c;
        if (r54 <= 0) goto L111;
        Object[] r26 = r25.f6954a;
        int r73 = 0;
    L109:
        ((D0.F) r26[r73]).f1053C.f1161r.f1141y.f1086d = false;
        r73 = r73 + 1;
        if (r73 < r54) goto L109;
    L111:
        r016.l().m0().q();
        D0.F r017 = r15.f1146a;
        U.d r16 = r017.w();
        int r27 = r16.f6956c;
        if (r27 <= 0) goto L121;
        Object[] r17 = r16.f6954a;
        int r55 = 0;
    L114:
        D0.F r74 = (D0.F) r17[r55];
        if (r74.f1053C.f1161r.f1128l == r74.t()) goto L119;
        r017.K();
        r017.z();
        if (r74.t() != Integer.MAX_VALUE) goto L119;
        r74.f1053C.f1161r.i0();
    L119:
        r55 = r55 + 1;
        if (r55 < r27) goto L114;
    L121:
        U.d r018 = r017.w();
        int r18 = r018.f6956c;
        if (r18 <= 0) goto L127;
        Object[] r019 = r018.f6954a;
    L124:
        D0.G r28 = ((D0.F) r019[r32]).f1053C.f1161r.f1141y;
        r28.f1087e = r28.f1086d;
        r32 = r32 + 1;
        if (r32 < r18) goto L124;
    L127:
        return C1514n.f14137a;
    L128:
        D0.N r020 = ((D0.F) this.f292b).f1053C;
        r020.f1161r.f1116A = true;
        D0.K r021 = r020.f1162s;
        if (r021 == null) goto L132;
        r021.f1113x = true;
    L132:
        return C1514n.f14137a;
    L133:
        C0.c r022 = (C0.c) this.f292b;
        r022.f887f = false;
        HashSet r19 = new HashSet();
        U.d r29 = r022.f885d;
        int r56 = r29.f6956c;
        U.d r62 = r022.f886e;
        if (r56 <= 0) goto L141;
        Object[] r75 = r29.f6954a;
        int r83 = 0;
    L136:
        D0.F r93 = (D0.F) r75[r83];
        C0.g r104 = (C0.g) r62.f6954a[r83];
        AbstractC1005p r94 = (AbstractC1005p) r93.f1052B.f1205f;
        if (r94.f11180r == false) goto L139;
        C0.c.b(r94, r104, r19);
    L139:
        r83 = r83 + 1;
        if (r83 < r56) goto L136;
    L141:
        r29.h();
        r62.h();
        U.d r210 = r022.f883b;
        int r57 = r210.f6956c;
        U.d r023 = r022.f884c;
        if (r57 <= 0) goto L149;
        Object[] r63 = r210.f6954a;
    L144:
        C0121c r76 = (C0121c) r63[r32];
        C0.g r84 = (C0.g) r023.f6954a[r32];
        if (r76.f11180r == false) goto L147;
        C0.c.b(r76, r84, r19);
    L147:
        r32 = r32 + 1;
        if (r32 < r57) goto L144;
    L149:
        r210.h();
        r023.h();
        Iterator r024 = r19.iterator();
    L151:
        if (r024.hasNext() == false) goto L154;
        ((C0121c) r024.next()).w0();
        goto L151
    L154:
        return C1514n.f14137a;
    L157:
        Object r025 = ((List) this.f292b).get(2);
        kotlin.jvm.internal.l.e(r025, "null cannot be cast to non-null type kotlin.Int");
        return (Integer) r025;
    L159:
        B0.B r026 = ((Z) this.f292b).a();
        D0.F r110 = r026.f396a;
        if (r026.f409s == ((U.a) r110.p()).f6948a.f6956c) goto L169;
        Iterator r027 = r026.f401f.entrySet().iterator();
    L163:
        if (r027.hasNext() == false) goto L166;
        ((C0069t) ((Map.Entry) r027.next()).getValue()).f479d = true;
        goto L163
    L166:
        if (r110.f1053C.f1149d == true) goto L169;
        D0.F.T(r110, false, 7);
    L169:
        return C1514n.f14137a;
    L7:
        return b();
    L51:
        return new BaseInputConnection(((I.B) this.f292b).f2840a, false);
    L61:
        return new w0((EnumC1865P) this.f292b, 0.0f);
    L63:
        return ((G.W) this.f292b).d();
    L156:
        return new C0102d(0, 0.0f, (B5.a) this.f292b);
    L171:
        return new I((InterfaceC0722j) this.f292b, C1554t.f14915a);
    }
}
