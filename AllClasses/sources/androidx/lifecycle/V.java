package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class V implements Z {

    /* renamed from: a, reason: collision with root package name */
    public final Application f9372a;

    /* renamed from: b, reason: collision with root package name */
    public final Y f9373b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f9374c;

    /* renamed from: d, reason: collision with root package name */
    public final C0705v f9375d;

    /* renamed from: e, reason: collision with root package name */
    public final V1.d f9376e;

    public V(Application r22, V1.e r32, Bundle r42) {
        this.f9376e = r32.b();
        this.f9375d = r32.h();
        this.f9374c = r42;
        this.f9372a = r22;
        if (r22 != null) goto L5;
        Y r23 = new Y(null);
    L9:
        this.f9373b = r23;
        return;
    L5:
        if (Y.f9380d != null) goto L7;
        Y.f9380d = new Y(r22);
    L7:
        r23 = Y.f9380d;
        kotlin.jvm.internal.l.d(r23);
        goto L9
    }

    @Override // androidx.lifecycle.Z
    public final X a(Class r22) {
        String r02 = r22.getCanonicalName();
        if (r02 == null) goto L7;
        return b(r22, r02);
    L7:
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final X b(Class r10, String r11) {
        C0705v r22 = this.f9375d;
        if (r22 == null) goto L46;
        boolean r32 = AbstractC0685a.class.isAssignableFrom(r10);
        if (r32 == true) goto L7;
    L9:
        Constructor r42 = W.a(W.f9378b, r10);
    L10:
        if (r42 == null) goto L12;
        V1.d r52 = this.f9376e;
        kotlin.jvm.internal.l.d(r52);
        Bundle r6 = this.f9374c;
        Bundle r7 = r52.c(r11);
        Class[] r8 = O.f9353f;
        O r62 = Q.b(r7, r6);
        P r72 = new P(r11, r62);
        r72.m(r52, r22);
        EnumC0699o r112 = r22.f9412c;
        if (r112 != EnumC0699o.f9402b) goto L22;
    L25:
        r52.g();
    L26:
        if (r32 == false) goto L30;
        Application r113 = this.f9372a;
        if (r113 == null) goto L30;
        X r102 = W.b(r10, r42, new Object[]{r113, r62});
    L31:
        r102.getClass();
        Q1.a r02 = r102.f9379a;
        if (r02 != null) goto L34;
    L44:
        return r102;
    L34:
        if (r02.f5748d == false) goto L36;
        Q1.a.a(r72);
        goto L44
    L36:
        Q1.b r12 = r02.f5745a;
        monitor-enter(r12);
        AutoCloseable r114 = (AutoCloseable) r02.f5746b.put("androidx.lifecycle.savedstate.vm.tag", r72);     // Catch: Throwable -> L41
        monitor-exit(r12);
        Q1.a.a(r114);
    L41:
        th = move-exception;
        throw th;
    L30:
        r102 = W.b(r10, r42, new Object[]{r62});
        goto L31
    L22:
        if (r112.compareTo(EnumC0699o.f9404d) >= 0) goto L25;
        r22.a(new C0691g(r52, r22));
        goto L26
    L12:
        if (this.f9372a == null) goto L15;
        return this.f9373b.a(r10);
    L15:
        if (D3.f.f1579b != null) goto L17;
        D3.f.f1579b = new D3.f(10);
    L17:
        D3.f r115 = D3.f.f1579b;
        kotlin.jvm.internal.l.d(r115);
        return r115.a(r10);
    L7:
        if (this.f9372a == null) goto L9;
        r42 = W.a(W.f9377a, r10);
        goto L10
    L46:
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.Z
    public final /* synthetic */ X f(kotlin.jvm.internal.e r12, P1.c r22) {
        return S0.r.a(this, r12, r22);
    }

    @Override // androidx.lifecycle.Z
    public final X i(Class r6, P1.c r7) {
        Q1.b r22 = Q1.b.f5749a;
        LinkedHashMap r32 = (LinkedHashMap) r7.f5568b;
        String r23 = (String) r32.get(r22);
        if (r23 == null) goto L27;
        if (r32.get(Q.f9362a) == null) goto L21;
        if (r32.get(Q.f9363b) == null) goto L21;
        Application r24 = (Application) r32.get(Y.f9381e);
        boolean r33 = AbstractC0685a.class.isAssignableFrom(r6);
        if (r33 == false) goto L12;
        if (r24 == null) goto L12;
        Constructor r42 = W.a(W.f9377a, r6);
    L13:
        if (r42 == null) goto L15;
        if (r33 == false) goto L29;
        if (r24 == null) goto L29;
        return W.b(r6, r42, new Object[]{r24, Q.c(r7)});
    L29:
        return W.b(r6, r42, new Object[]{Q.c(r7)});
    L15:
        return this.f9373b.i(r6, r7);
    L12:
        r42 = W.a(W.f9378b, r6);
    L21:
        if (this.f9375d == null) goto L25;
        return b(r6, r23);
    L25:
        throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
    L27:
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }
}
