package com.google.android.gms.common.api;

import A.AbstractC0028w;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.AbstractC0845e;
import com.google.android.gms.common.api.internal.AbstractC0853m;
import com.google.android.gms.common.api.internal.AbstractC0859t;
import com.google.android.gms.common.api.internal.C0842b;
import com.google.android.gms.common.api.internal.C0849i;
import com.google.android.gms.common.api.internal.C0855o;
import com.google.android.gms.common.api.internal.C0857q;
import com.google.android.gms.common.api.internal.C0861v;
import com.google.android.gms.common.api.internal.F;
import com.google.android.gms.common.api.internal.G;
import com.google.android.gms.common.api.internal.InterfaceC0854n;
import com.google.android.gms.common.api.internal.InterfaceC0864y;
import com.google.android.gms.common.api.internal.K;
import com.google.android.gms.common.api.internal.T;
import com.google.android.gms.common.api.internal.V;
import com.google.android.gms.common.api.internal.W;
import com.google.android.gms.common.api.internal.X;
import com.google.android.gms.common.api.internal.Y;
import com.google.android.gms.common.api.internal.d0;
import com.google.android.gms.common.api.internal.e0;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.internal.AbstractC0871f;
import com.google.android.gms.common.internal.C0873h;
import com.google.android.gms.common.internal.C0874i;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import r.C1597f;

/* loaded from: classes.dex */
public abstract class m implements q {
    protected final C0849i zaa;
    private final Context zab;
    private final String zac;
    private final i zad;
    private final e zae;
    private final C0842b zaf;
    private final Looper zag;
    private final int zah;
    private final p zai;
    private final InterfaceC0864y zaj;

    public m(Context r42, Activity r52, i r6, e r7, l r8) {
        I.h(r42, "Null context is not permitted.");
        I.h(r6, "Api must not be null.");
        I.h(r8, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context r02 = r42.getApplicationContext();
        I.h(r02, "The provided context did not have an application context.");
        this.zab = r02;
        if (Build.VERSION.SDK_INT < 30) goto L5;
        String r43 = N0.h.k(r42);
    L6:
        this.zac = r43;
        this.zad = r6;
        this.zae = r7;
        this.zag = r8.f10311b;
        C0842b r12 = new C0842b(r6, r7, r43);
        this.zaf = r12;
        this.zai = new K(this);
        C0849i r44 = C0849i.g(r02);
        this.zaa = r44;
        this.zah = r44.f10269h.getAndIncrement();
        this.zaj = r8.f10310a;
        if (r52 != null) goto L9;
    L16:
        zau r45 = r44.f10274n;
        r45.sendMessage(r45.obtainMessage(7, this));
        return;
    L9:
        if ((r52 instanceof GoogleApiActivity) == true) goto L16;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L16;
        InterfaceC0854n r53 = AbstractC0853m.getFragment(r52);
        F r62 = (F) r53.e(F.class, "ConnectionlessLifecycleHelper");
        if (r62 != null) goto L15;
        r62 = new F(r53, r44, GoogleApiAvailability.getInstance());
    L15:
        r62.f10182e.add(r12);
        r44.b(r62);
        goto L16
    L5:
        r43 = getApiFallbackAttributionTag(r42);
        goto L6
    }

    public final void a(int r32, AbstractC0845e r42) {
        r42.zak();
        C0849i r02 = this.zaa;
        r02.getClass();
        T r43 = new T(new d0(r32, r42), r02.f10270i.get(), this);
        zau r33 = r02.f10274n;
        r33.sendMessage(r33.obtainMessage(4, r43));
    }

    public p asGoogleApiClient() {
        return this.zai;
    }

    public final Task b(int r52, com.google.android.gms.common.api.internal.B r6) {
        TaskCompletionSource r02 = new TaskCompletionSource();
        InterfaceC0864y r12 = this.zaj;
        C0849i r22 = this.zaa;
        r22.getClass();
        r22.f(r02, r6.f10176c, this);
        T r62 = new T(new f0(r52, r6, r02, r12), r22.f10270i.get(), this);
        zau r53 = r22.f10274n;
        r53.sendMessage(r53.obtainMessage(4, r62));
        return r02.getTask();
    }

    public C0873h createClientSettingsBuilder() {
        C0873h r02 = new C0873h();
        Set r12 = Collections.emptySet();
        if (r02.f10390a != null) goto L5;
        r02.f10390a = new C1597f(0);
    L5:
        r02.f10390a.addAll(r12);
        r02.f10392c = this.zab.getClass().getName();
        r02.f10391b = this.zab.getPackageName();
        return r02;
    }

    public Task<Boolean> disconnectService() {
        C0849i r02 = this.zaa;
        r02.getClass();
        G r12 = new G(getApiKey());
        zau r03 = r02.f10274n;
        r03.sendMessage(r03.obtainMessage(14, r12));
        return r12.f10185b.getTask();
    }

    public <A extends InterfaceC0839b, T extends AbstractC0845e> T doBestEffortWrite(T r22) {
        a(2, r22);
        return r22;
    }

    public <A extends InterfaceC0839b, T extends AbstractC0845e> T doRead(T r22) {
        a(0, r22);
        return r22;
    }

    @ResultIgnorabilityUnspecified
    @Deprecated
    public <A extends InterfaceC0839b, T extends AbstractC0859t, U extends com.google.android.gms.common.api.internal.C> Task<Void> doRegisterEventListener(T r32, U r42) {
        I.g(r32);
        I.g(r42);
        I.h(r32.f10297a.f10296c, "Listener has already been released.");
        I.h(r42.f10177a, "Listener has already been released.");
        I.a("Listener registration and unregistration methods must be constructed with the same ListenerHolder.", I.j(r32.f10297a.f10296c, r42.f10177a));
        A r02 = A.f10151a;
        return this.zaa.h(this, r32, r42, r02);
    }

    @ResultIgnorabilityUnspecified
    public Task<Boolean> doUnregisterEventListener(C0855o r22) {
        return doUnregisterEventListener(r22, 0);
    }

    public <A extends InterfaceC0839b, T extends AbstractC0845e> T doWrite(T r22) {
        a(1, r22);
        return r22;
    }

    public String getApiFallbackAttributionTag(Context r12) {
        return null;
    }

    @Override // com.google.android.gms.common.api.q
    public final C0842b getApiKey() {
        return this.zaf;
    }

    public e getApiOptions() {
        return this.zae;
    }

    public Context getApplicationContext() {
        return this.zab;
    }

    public String getContextAttributionTag() {
        return this.zac;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    public Looper getLooper() {
        return this.zag;
    }

    public <L> C0857q registerListener(L r22, String r32) {
        return I2.b.v(this.zag, r22, r32);
    }

    public final int zaa() {
        return this.zah;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g zab(Looper r9, com.google.android.gms.common.api.internal.I r10) {
        C0873h r02 = createClientSettingsBuilder();
        C0874i r42 = new C0874i(r02.f10390a, r02.f10391b, r02.f10392c);
        AbstractC0838a r12 = this.zad.f10167a;
        I.g(r12);
        e r52 = this.zae;
        g r92 = r12.buildClient(this.zab, r9, r42, r52, r10, r10);
        String r102 = getContextAttributionTag();
        if (r102 != null) goto L5;
    L7:
        if (r102 != null) goto L9;
    L13:
        return r92;
    L9:
        if ((r92 instanceof com.google.android.gms.common.api.internal.r) == false) goto L13;
        AbstractC0028w.s(r92);
        throw null;
    L5:
        if ((r92 instanceof AbstractC0871f) == false) goto L7;
        ((AbstractC0871f) r92).setAttributionTag(r102);
        goto L7
    }

    public final Y zac(Context r6, Handler r7) {
        C0873h r12 = createClientSettingsBuilder();
        return new Y(r6, r7, new C0874i(r12.f10390a, r12.f10391b, r12.f10392c));
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends InterfaceC0839b> Task<TResult> doBestEffortWrite(com.google.android.gms.common.api.internal.B r22) {
        return b(2, r22);
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends InterfaceC0839b> Task<TResult> doRead(com.google.android.gms.common.api.internal.B r22) {
        return b(0, r22);
    }

    @ResultIgnorabilityUnspecified
    public Task<Boolean> doUnregisterEventListener(C0855o r42, int r52) {
        I.h(r42, "Listener key cannot be null.");
        C0849i r02 = this.zaa;
        r02.getClass();
        TaskCompletionSource r12 = new TaskCompletionSource();
        r02.f(r12, r52, this);
        T r22 = new T(new e0(r42, r12), r02.f10270i.get(), this);
        zau r43 = r02.f10274n;
        r43.sendMessage(r43.obtainMessage(13, r22));
        return r12.getTask();
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends InterfaceC0839b> Task<TResult> doWrite(com.google.android.gms.common.api.internal.B r22) {
        return b(1, r22);
    }

    @ResultIgnorabilityUnspecified
    public <A extends InterfaceC0839b> Task<Void> doRegisterEventListener(C0861v r42) {
        I.g(r42);
        I.h(r42.f10305a.f10297a.f10296c, "Listener has already been released.");
        I.h(r42.f10306b.f10177a, "Listener has already been released.");
        W r02 = r42.f10305a;
        X r43 = r42.f10306b;
        V r12 = V.f10221a;
        return this.zaa.h(this, r02, r43, r12);
    }
}
