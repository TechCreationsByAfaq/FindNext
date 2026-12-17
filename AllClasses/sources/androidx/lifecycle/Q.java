package androidx.lifecycle;

import android.os.Bundle;
import android.view.View;
import com.neartrack.familygps.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import m5.C1380c;

/* loaded from: classes.dex */
public abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final D3.f f9362a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final W3.a f9363b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1380c f9364c = null;

    static {
        f9362a = new D3.f(9);
        f9363b = new W3.a();
        f9364c = new C1380c();
    }

    public static final void a(X r22, V1.d r32, C0705v r42) {
        kotlin.jvm.internal.l.g(r32, "registry");
        kotlin.jvm.internal.l.g(r42, "lifecycle");
        Q1.a r23 = r22.f9379a;
        if (r23 == null) goto L12;
        Q1.b r12 = r23.f5745a;
        monitor-enter(r12);
        AutoCloseable r24 = (AutoCloseable) r23.f5746b.get("androidx.lifecycle.savedstate.vm.tag");     // Catch: Throwable -> L9
        monitor-exit(r12);
    L13:
        P r25 = (P) r24;
        if (r25 != null) goto L16;
        return;
    L16:
        if (r25.f9361c == true) goto L28;
        r25.m(r32, r42);
        EnumC0699o r26 = r42.f9412c;
        if (r26 != EnumC0699o.f9402b) goto L20;
    L23:
        r32.g();
        return;
    L20:
        if (r26.compareTo(EnumC0699o.f9404d) >= 0) goto L23;
        r42.a(new C0691g(r32, r42));
        return;
    L28:
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        r24 = null;
        goto L13
    }

    public static O b(Bundle r52, Bundle r6) {
        if (r52 != null) goto L11;
        if (r6 == null) goto L25;
        HashMap r53 = new HashMap();
        Iterator<String> r02 = r6.keySet().iterator();
    L7:
        if (r02.hasNext() == false) goto L10;
        String r12 = r02.next();
        kotlin.jvm.internal.l.f(r12, "key");
        r53.put(r12, r6.get(r12));
        goto L7
    L10:
        return new O(r53);
    L25:
        return new O();
    L11:
        ClassLoader r62 = O.class.getClassLoader();
        kotlin.jvm.internal.l.d(r62);
        r52.setClassLoader(r62);
        ArrayList r63 = r52.getParcelableArrayList("keys");
        ArrayList r54 = r52.getParcelableArrayList("values");
        if (r63 == null) goto L22;
        if (r54 == null) goto L22;
        if (r63.size() != r54.size()) goto L22;
        LinkedHashMap r03 = new LinkedHashMap();
        int r13 = r63.size();
        int r22 = 0;
    L17:
        if (r22 >= r13) goto L20;
        Object r32 = r63.get(r22);
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type kotlin.String");
        r03.put((String) r32, r54.get(r22));
        r22 = r22 + 1;
        goto L17
    L20:
        return new O(r03);
    L22:
        throw new IllegalStateException("Invalid bundle passed as restored state");
    }

    public static final O c(P1.c r7) {
        D3.f r02 = f9362a;
        LinkedHashMap r72 = (LinkedHashMap) r7.f5568b;
        V1.e r03 = (V1.e) r72.get(r02);
        if (r03 == null) goto L36;
        b0 r12 = (b0) r72.get(f9363b);
        if (r12 == null) goto L34;
        Bundle r22 = (Bundle) r72.get(f9364c);
        String r73 = (String) r72.get(Q1.b.f5749a);
        if (r73 == null) goto L32;
        V1.c r04 = r03.b().d();
        if ((r04 instanceof T) == false) goto L11;
        T r05 = (T) r04;
    L12:
        if (r05 == null) goto L30;
        LinkedHashMap r13 = f(r12).f9371b;
        O r32 = (O) r13.get(r73);
        if (r32 != null) goto L37;
        Class[] r33 = O.f9353f;
        r05.b();
        Bundle r34 = r05.f9369c;
        if (r34 == null) goto L18;
        Bundle r35 = r34.getBundle(r73);
    L19:
        Bundle r52 = r05.f9369c;
        if (r52 == null) goto L22;
        r52.remove(r73);
    L22:
        Bundle r53 = r05.f9369c;
        if (r53 != null) goto L25;
    L27:
        O r36 = b(r35, r22);
        r13.put(r73, r36);
        return r36;
    L25:
        if (r53.isEmpty() != true) goto L27;
        r05.f9369c = null;
        goto L27
    L18:
        r35 = null;
        goto L19
    L37:
        return r32;
    L30:
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    L11:
        r05 = null;
        goto L12
    L32:
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    L34:
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
    L36:
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final InterfaceC0703t d(View r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        return (InterfaceC0703t) J5.k.Y(J5.k.a0(J5.k.Z(c0.f9388b, r12), c0.f9389c));
    }

    public static final b0 e(View r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        return (b0) J5.k.Y(J5.k.a0(J5.k.Z(c0.f9390d, r12), c0.f9391e));
    }

    public static final U f(b0 r32) {
        Z3.a r02 = new Z3.a(9);
        a0 r12 = r32.g();
        if ((r32 instanceof InterfaceC0694j) == false) goto L5;
        P1.b r33 = ((InterfaceC0694j) r32).d();
    L6:
        kotlin.jvm.internal.l.g(r12, "store");
        kotlin.jvm.internal.l.g(r33, "defaultCreationExtras");
        return (U) new B.O(r12, r02, r33).y(kotlin.jvm.internal.y.a(U.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    L5:
        r33 = P1.a.f5566c;
        goto L6
    }

    public static final void g(View r12, InterfaceC0703t r22) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        r12.setTag(R.id.view_tree_lifecycle_owner, r22);
    }
}
