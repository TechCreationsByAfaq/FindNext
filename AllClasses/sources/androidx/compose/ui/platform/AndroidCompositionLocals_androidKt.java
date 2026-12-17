package androidx.compose.ui.platform;

import A.C0023q;
import A.x0;
import B.C0045n;
import B5.c;
import E0.A0;
import E0.B;
import E0.C0170a0;
import E0.C0173b0;
import E0.C0200m;
import E0.C0204o;
import E0.C0205o0;
import E0.ComponentCallbacks2C0176c0;
import E0.ComponentCallbacks2C0179d0;
import E0.D0;
import E0.E0;
import E0.Z;
import O1.f;
import S.AbstractC0477j0;
import S.C0464d;
import S.C0479k0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0501x;
import S.Q;
import S.R0;
import S.X;
import V1.d;
import V1.e;
import a0.a;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import b0.AbstractC0724l;
import b0.C0723k;
import b0.InterfaceC0722j;
import com.neartrack.familygps.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import o5.C1514n;

/* loaded from: classes.dex */
public final class AndroidCompositionLocals_androidKt {

    /* renamed from: a, reason: collision with root package name */
    public static final C0501x f9090a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final R0 f9091b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final R0 f9092c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final R0 f9093d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final R0 f9094e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final R0 f9095f = null;

    static {
        f9090a = new C0501x(Z.f1975b);
        f9091b = new R0(Z.f1976c);
        f9092c = new R0(Z.f1977d);
        f9093d = new R0(Z.f1978e);
        f9094e = new R0(Z.f1979f);
        f9095f = new R0(Z.f1980l);
    }

    public static final void a(B r19, a r20, C0488p r21, int r22) {
        int r9 = 0;
        r21.U(1396852028);
        if (r21.h(r19) == false) goto L5;
        int r10 = 4;
    L6:
        int r102 = r10 | r22;
        if (r21.h(r20) == false) goto L9;
        int r11 = 32;
    L11:
        if (((r102 | r11) & 19) == 18) goto L13;
    L16:
        Context r103 = r19.getContext();
        Object r112 = r21.I();
        Object r12 = C0480l.f6456a;
        if (r112 != r12) goto L19;
        r112 = C0464d.M(new Configuration(r103.getResources().getConfiguration()), Q.f6396f);
        r21.c0(r112);
    L19:
        X r113 = (X) r112;
        Object r13 = r21.I();
        if (r13 != r12) goto L22;
        r13 = new C0170a0(r113, r9);
        r21.c0(r13);
    L22:
        r19.setConfigurationChangeObserver((c) r13);
        Object r132 = r21.I();
        if (r132 != r12) goto L25;
        r132 = new C0205o0();
        r21.c0(r132);
    L25:
        C0205o0 r133 = (C0205o0) r132;
        C0200m r14 = r19.getViewTreeOwners();
        if (r14 == null) goto L83;
        Object r15 = r21.I();
        e r6 = r14.f2091b;
        if (r15 != r12) goto L47;
        Object r152 = r19.getParent();
        l.e(r152, "null cannot be cast to non-null type android.view.View");
        View r153 = (View) r152;
        Object r52 = r153.getTag(R.id.compose_view_saveable_id_tag);
        if ((r52 instanceof String) == false) goto L32;
        String r53 = (String) r52;
    L33:
        if (r53 != null) goto L35;
        r53 = String.valueOf(r153.getId());
    L35:
        String r42 = InterfaceC0722j.class.getSimpleName() + ':' + r53;
        d r54 = r6.b();
        Bundle r154 = r54.c(r42);
        if (r154 == null) goto L41;
        LinkedHashMap r8 = new LinkedHashMap();
        Iterator<T> r16 = r154.keySet().iterator();
    L39:
        if (r16.hasNext() == false) goto L42;
        String r7 = (String) r16.next();
        ArrayList r92 = r154.getParcelableArrayList(r7);
        l.e(r92, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
        r8.put(r7, r92);
        r154 = r154;
    L42:
        C0204o r72 = C0204o.f2106f;
        R0 r93 = AbstractC0724l.f9461a;
        C0723k r94 = new C0723k(r8, r72);
        r54.f(r42, new E0(r94, 0));     // Catch: IllegalArgumentException -> L45
        boolean r73 = true;
    L46:
        r15 = new D0(r94, new D4.l(r73, r54, r42));
        r21.c0(r15);
    L45:
        r73 = false;
        goto L46
    L41:
        r8 = null;
        goto L42
    L32:
        r53 = null;
    L47:
        Object r155 = (D0) r15;
        C1514n r43 = C1514n.f14137a;
        boolean r55 = r21.h(r155);
        Object r74 = r21.I();
        if (r55 == true) goto L50;
        if (r74 == r12) goto L50;
    L51:
        C0464d.c(r43, (c) r74, r21);
        Configuration r44 = (Configuration) r113.getValue();
        Object r56 = r21.I();
        if (r56 != r12) goto L54;
        r56 = new I0.d();
        r21.c0(r56);
    L54:
        I0.d r57 = (I0.d) r56;
        Object r75 = r21.I();
        Object r76 = r75;
        if (r75 != r12) goto L60;
        Configuration r77 = new Configuration();
        if (r44 == null) goto L59;
        r77.setTo(r44);
    L59:
        r21.c0(r77);
        r76 = r77;
    L60:
        Configuration r78 = (Configuration) r76;
        Object r45 = r21.I();
        if (r45 != r12) goto L63;
        r45 = new ComponentCallbacks2C0176c0(r78, r57);
        r21.c0(r45);
    L63:
        ComponentCallbacks2C0176c0 r46 = (ComponentCallbacks2C0176c0) r45;
        boolean r79 = r21.h(r103);
        Object r82 = r21.I();
        if (r79 == true) goto L66;
        if (r82 == r12) goto L66;
    L67:
        C0464d.c(r57, (c) r82, r21);
        Object r47 = r21.I();
        if (r47 != r12) goto L70;
        r47 = new I0.e();
        r21.c0(r47);
    L70:
        I0.e r48 = (I0.e) r47;
        Object r710 = r21.I();
        if (r710 != r12) goto L73;
        r710 = new ComponentCallbacks2C0179d0(r48);
        r21.c0(r710);
    L73:
        ComponentCallbacks2C0179d0 r711 = (ComponentCallbacks2C0179d0) r710;
        boolean r83 = r21.h(r103);
        Object r95 = r21.I();
        if (r83 == true) goto L76;
        if (r95 == r12) goto L76;
    L77:
        C0464d.c(r48, (c) r95, r21);
        AbstractC0477j0 r712 = A0.f1718t;
        C0464d.b(new C0479k0[]{f9090a.a((Configuration) r113.getValue()), f9091b.a(r103), f.f4471a.a(r14.f2090a), f9094e.a(r6), AbstractC0724l.f9461a.a(r155), f9095f.a(r19.getView()), f9092c.a(r57), f9093d.a(r48), r712.a(Boolean.valueOf(((Boolean) r21.k(r712)).booleanValue() | r19.getScrollCaptureInProgress$ui_release()))}, a0.f.b(1471621628, new C0173b0(r19, r133, r20, 0), r21), r21, 56);
    L78:
        C0481l0 r23 = r21.s();
        if (r23 == null) goto L87;
        r23.f6460d = new C0023q(r19, r20, r22, 7);
        return;
    L87:
        return;
    L76:
        r95 = new x0(5, r103, r711);
        r21.c0(r95);
    L66:
        r82 = new x0(4, r103, r46);
        r21.c0(r82);
    L50:
        r74 = new C0045n(r155, 7);
        r21.c0(r74);
        goto L51
    L83:
        throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
    L13:
        if (r21.z() == false) goto L16;
        r21.N();
        goto L78
    L9:
        r11 = 16;
        goto L11
    L5:
        r10 = 2;
        goto L6
    }

    public static final void b(String r32) {
        throw new IllegalStateException(("CompositionLocal " + r32 + " not present").toString());
    }

    public static final AbstractC0477j0 getLocalLifecycleOwner() {
        return f.f4471a;
    }
}
