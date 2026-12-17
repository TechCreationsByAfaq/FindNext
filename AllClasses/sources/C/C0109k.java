package C;

import B3.C0098x;
import D0.C0137t;
import D0.d0;
import E0.AbstractC0169a;
import S.X;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.module.MapTelemetry;
import java.util.NoSuchElementException;
import k0.C1244d;
import o0.C1485b;
import o5.C1514n;
import v.C1809o;
import x.C1881h;
import x.C1887k;
import x.InterfaceC1873d;
import x.S0;

/* renamed from: C.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0109k extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f825a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f826b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f827c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f828d;

    /* JADX WARN: Multi-variable type inference failed */
    public C0109k(D.i r22, d0 r32, B5.a r42) {
        this.f825a = 2;
        this.f826b = r22;
        this.f827c = r32;
        this.f828d = (kotlin.jvm.internal.m) r42;
        super(0);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // B5.a
    public final Object invoke() {
        int r02 = 0;
        C1514n r12 = C1514n.f14137a;
        boolean r22 = true;
        Object r32 = this.f827c;
        Object r42 = this.f828d;
        Object r52 = this.f826b;
        switch(this.f825a) {
            case 0: goto L97;
            case 1: goto L95;
            case 2: goto L85;
            case 3: goto L39;
            case 4: goto L37;
            case 5: goto L33;
            case 6: goto L31;
            case 7: goto L29;
            default: goto L4;
        };
    L4:
        C1887k r53 = (C1887k) r52;
        y r6 = r53.f16574w;
    L6:
        if (((U.d) r6.f877b).m() == false) goto L18;
        U.d r7 = (U.d) r6.f877b;
        if (r7.l() == true) goto L16;
        C1244d r8 = (C1244d) ((C1881h) r7.f6954a[r7.f6956c - 1]).f16545a.invoke();
        if (r8 != null) goto L12;
        boolean r82 = true;
    L13:
        if (r82 == false) goto L18;
        ((C1881h) r7.o(r7.f6956c - 1)).f16546b.resumeWith(r12);
        goto L6
    L12:
        r82 = r53.w0(r8, r53.f16568A);
        goto L13
    L16:
        throw new NoSuchElementException("MutableVector is empty.");
    L18:
        if (r53.f16577z == false) goto L27;
        C1244d r62 = r53.v0();
        if (r62 != null) goto L22;
    L24:
        r22 = false;
    L25:
        if (r22 == false) goto L27;
        r53.f16577z = false;
        goto L27
    L22:
        if (r53.w0(r62, r53.f16568A) != true) goto L24;
    L27:
        ((S0) r32).f16499e = C1887k.u0(r53, (InterfaceC1873d) r42);
        return r12;
    L29:
        D0.H r43 = (D0.H) r42;
        ((kotlin.jvm.internal.x) r52).f12981a = ((C1809o) r32).f16051v.e(r43.f1091a.f13598b.z(), r43.getLayoutDirection(), r43);
        return r12;
    L31:
        AbstractC0169a r54 = (AbstractC0169a) r52;
        r54.removeOnAttachStateChangeListener((E0.E) r32);
        C0098x r44 = (C0098x) r42;
        kotlin.jvm.internal.l.g(r44, "listener");
        K2.h.z(r54).f501a.remove(r44);
        return r12;
    L33:
        AnimatorSet r55 = (AnimatorSet) r52;
        r55.addListener(((D4.m) r32).f1625C);
        AnimatorListenerAdapter r45 = (AnimatorListenerAdapter) r42;
        if (r45 == null) goto L36;
        r55.addListener(r45);
    L36:
        return r12;
    L37:
        l0.O r03 = d0.f1231J;
        ((d0) r52).x0((l0.r) r32, (C1485b) r42);
        return r12;
    L39:
        D0.K r56 = (D0.K) r52;
        D0.N r63 = r56.f1099C;
        r63.j = 0;
        U.d r64 = r63.f1146a.w();
        int r72 = r64.f6956c;
        if (r72 <= 0) goto L47;
        Object[] r65 = r64.f6954a;
        int r9 = 0;
    L42:
        D0.K r10 = ((D0.F) r65[r9]).f1053C.f1162s;
        kotlin.jvm.internal.l.d(r10);
        r10.f1101l = r10.f1102m;
        r10.f1102m = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        if (r10.f1103n != 2) goto L45;
        r10.f1103n = 3;
    L45:
        r9 = r9 + 1;
        if (r9 < r72) goto L42;
    L47:
        D0.N r66 = r56.f1099C;
        U.d r73 = r66.f1146a.w();
        int r92 = r73.f6956c;
        if (r92 <= 0) goto L52;
        Object[] r74 = r73.f6954a;
        int r102 = 0;
    L50:
        D0.K r11 = ((D0.F) r74[r102]).f1053C.f1162s;
        kotlin.jvm.internal.l.d(r11);
        r11.f1111v.f1086d = false;
        r102 = r102 + 1;
        if (r102 < r92) goto L50;
    L52:
        C0137t r75 = r56.l().f1319P;
        D0.N r46 = (D0.N) r42;
        if (r75 == null) goto L61;
        boolean r76 = r75.f1173m;
        U.a r93 = (U.a) r46.f1146a.n();
        int r103 = r93.f6948a.f6956c;
        int r112 = 0;
    L55:
        if (r112 >= r103) goto L61;
        D0.S r122 = ((d0) ((D0.F) r93.get(r112)).f1052B.f1203d).B0();
        if (r122 == null) goto L60;
        r122.f1173m = r76;
    L60:
        r112 = r112 + 1;
    L61:
        ((C0137t) r32).m0().q();
        if (r56.l().f1319P == null) goto L70;
        U.a r33 = (U.a) r46.f1146a.n();
        int r47 = r33.f6948a.f6956c;
        int r57 = 0;
    L64:
        if (r57 >= r47) goto L70;
        D0.S r77 = ((d0) ((D0.F) r33.get(r57)).f1052B.f1203d).B0();
        if (r77 == null) goto L69;
        r77.f1173m = false;
    L69:
        r57 = r57 + 1;
    L70:
        D0.F r34 = r66.f1146a;
        U.d r48 = r34.w();
        int r58 = r48.f6956c;
        if (r58 <= 0) goto L79;
        Object[] r49 = r48.f6954a;
        int r67 = 0;
    L73:
        D0.K r78 = ((D0.F) r49[r67]).f1053C.f1162s;
        kotlin.jvm.internal.l.d(r78);
        int r94 = r78.f1101l;
        int r104 = r78.f1102m;
        if (r94 == r104) goto L77;
        if (r104 != Integer.MAX_VALUE) goto L77;
        r78.g0();
    L77:
        r67 = r67 + 1;
        if (r67 < r58) goto L73;
    L79:
        U.d r35 = r34.w();
        int r410 = r35.f6956c;
        if (r410 <= 0) goto L84;
        Object[] r36 = r35.f6954a;
    L82:
        D0.K r59 = ((D0.F) r36[r02]).f1053C.f1162s;
        kotlin.jvm.internal.l.d(r59);
        D0.G r510 = r59.f1111v;
        r510.f1087e = r510.f1086d;
        r02 = r02 + 1;
        if (r02 < r410) goto L82;
    L84:
        return r12;
    L85:
        D.i r511 = (D.i) r52;
        C1244d r04 = D.i.u0(r511, (d0) r32, (kotlin.jvm.internal.m) r42);
        if (r04 == null) goto L92;
        C1887k r13 = r511.f1040s;
        if (Y0.j.a(r13.f16568A, 0) == true) goto L91;
        return r04.h(r13.y0(r04, r13.f16568A) ^ (-9223372034707292160L));
    L91:
        throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
    L92:
        return null;
    L95:
        return new C4.h(((C4.k) r52).f994a, (MapTelemetry) r32, (MapGeofencingConsent) r42);
    L97:
        return new x((B5.g) ((X) r52).getValue(), (B5.c) ((X) r32).getValue(), ((Number) ((B5.a) r42).invoke()).intValue());
    }

    public /* synthetic */ C0109k(Object r12, Object r22, Object r32, int r42) {
        this.f825a = r42;
        this.f826b = r12;
        this.f827c = r22;
        this.f828d = r32;
        super(0);
    }
}
