package c;

import E0.E0;
import K.K;
import a.AbstractC0552a;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.InterfaceC0694j;
import androidx.lifecycle.L;
import androidx.lifecycle.N;
import androidx.lifecycle.Q;
import androidx.lifecycle.S;
import androidx.lifecycle.T;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import com.neartrack.familygps.R;
import e.C0988a;
import e.InterfaceC0989b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import m5.C1380c;
import o5.C1511k;
import q1.InterfaceC1569a;

/* renamed from: c.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0756l extends f1.h implements b0, InterfaceC0694j, V1.e, InterfaceC0742H, f.i {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f9597x = 0;

    /* renamed from: b, reason: collision with root package name */
    public final C0988a f9598b;

    /* renamed from: c, reason: collision with root package name */
    public final C.y f9599c;

    /* renamed from: d, reason: collision with root package name */
    public final K f9600d;

    /* renamed from: e, reason: collision with root package name */
    public a0 f9601e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewTreeObserverOnDrawListenerC0754j f9602f;

    /* renamed from: l, reason: collision with root package name */
    public final C1511k f9603l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicInteger f9604m;

    /* renamed from: n, reason: collision with root package name */
    public final C0755k f9605n;

    /* renamed from: o, reason: collision with root package name */
    public final CopyOnWriteArrayList f9606o;

    /* renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f9607p;

    /* renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f9608q;

    /* renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f9609r;

    /* renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f9610s;

    /* renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArrayList f9611t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f9612u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f9613v;

    /* renamed from: w, reason: collision with root package name */
    public final C1511k f9614w;

    public AbstractActivityC0756l() {
        C0988a r02 = new C0988a();
        r02.f11133a = new CopyOnWriteArraySet();
        this.f9598b = r02;
        this.f9599c = new C.y(new RunnableC0748d(this, 0));
        K r12 = new K(this);
        this.f9600d = r12;
        this.f9602f = new ViewTreeObserverOnDrawListenerC0754j(this);
        this.f9603l = I2.b.L(new S(this, 3));
        this.f9604m = new AtomicInteger();
        this.f9605n = new C0755k(this);
        this.f9606o = new CopyOnWriteArrayList();
        this.f9607p = new CopyOnWriteArrayList();
        this.f9608q = new CopyOnWriteArrayList();
        this.f9609r = new CopyOnWriteArrayList();
        this.f9610s = new CopyOnWriteArrayList();
        this.f9611t = new CopyOnWriteArrayList();
        C0705v r22 = this.f11906a;
        if (r22 == null) goto L23;
        final int r42 = 0;
        r22.a(new C0749e(this, r42));
        final int r43 = 1;
        this.f11906a.a(new C0749e(this, r43));
        this.f11906a.a(new V1.a(this, 4));
        r12.k();
        EnumC0699o r23 = this.f11906a.f9412c;
        if (r23 == EnumC0699o.f9402b) goto L12;
        if (r23 == EnumC0699o.f9403c) goto L12;
        throw new IllegalArgumentException("Failed requirement.");
    L12:
        if (((V1.d) r12.f3188d).d() != null) goto L15;
        T r24 = new T((V1.d) r12.f3188d, this);
        ((V1.d) r12.f3188d).f("androidx.lifecycle.internal.SavedStateHandlesProvider", r24);
        this.f11906a.a(new V1.a(r24, 3));
    L15:
        if (Build.VERSION.SDK_INT > 23) goto L17;
        this.f11906a.a(new C0769y(this));
    L17:
        E0 r25 = new E0(this, 2);
        ((V1.d) r12.f3188d).f("android:support:activity-result", r25);
        InterfaceC0989b r13 = new C0750f(this);
        AbstractActivityC0756l r26 = (AbstractActivityC0756l) r02.f11134b;
        if (r26 == null) goto L20;
        r13.a(r26);
    L20:
        ((CopyOnWriteArraySet) r02.f11133a).add(r13);
        I2.b.L(new S(this, 1));
        this.f9614w = I2.b.L(new S(this, 4));
        return;
    L23:
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    public static final /* synthetic */ void f(AbstractActivityC0756l r02) {
        super.onBackPressed();
    }

    @Override // c.InterfaceC0742H
    public final C0741G a() {
        return (C0741G) this.f9614w.getValue();
    }

    @Override // android.app.Activity
    public final void addContentView(View r32, ViewGroup.LayoutParams r42) {
        i();
        View r02 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r02, "window.decorView");
        this.f9602f.a(r02);
        super.addContentView(r32, r42);
    }

    @Override // V1.e
    public final V1.d b() {
        return (V1.d) this.f9600d.f3188d;
    }

    @Override // androidx.lifecycle.InterfaceC0694j
    public final P1.b d() {
        P1.c r02 = new P1.c(P1.a.f5566c);
        Application r12 = getApplication();
        LinkedHashMap r22 = (LinkedHashMap) r02.f5568b;
        if (r12 == null) goto L5;
        C1380c r13 = Y.f9381e;
        Application r32 = getApplication();
        kotlin.jvm.internal.l.f(r32, "application");
        r22.put(r13, r32);
    L5:
        r22.put(Q.f9362a, this);
        r22.put(Q.f9363b, this);
        Intent r14 = getIntent();
        if (r14 == null) goto L8;
        Bundle r15 = r14.getExtras();
    L9:
        if (r15 == null) goto L11;
        r22.put(Q.f9364c, r15);
    L11:
        return r02;
    L8:
        r15 = null;
        goto L9
    }

    @Override // f.i
    public final C0755k e() {
        return this.f9605n;
    }

    @Override // androidx.lifecycle.b0
    public final a0 g() {
        if (getApplication() == null) goto L15;
        if (this.f9601e != null) goto L12;
        C0753i r02 = (C0753i) getLastNonConfigurationInstance();
        if (r02 == null) goto L10;
        this.f9601e = r02.f9585a;
    L10:
        if (this.f9601e != null) goto L12;
        this.f9601e = new a0();
    L12:
        a0 r03 = this.f9601e;
        kotlin.jvm.internal.l.d(r03);
        return r03;
    L15:
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    @Override // androidx.lifecycle.InterfaceC0703t
    public final C0705v h() {
        return this.f11906a;
    }

    public final void i() {
        View r02 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r02, "window.decorView");
        Q.g(r02, this);
        View r03 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r03, "window.decorView");
        r03.setTag(R.id.view_tree_view_model_store_owner, this);
        View r04 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r04, "window.decorView");
        r04.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View r05 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r05, "window.decorView");
        r05.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View r06 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r06, "window.decorView");
        r06.setTag(R.id.report_drawn, this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int r22, int r32, Intent r42) {
        if (this.f9605n.a(r22, r32, r42) == true) goto L6;
        super.onActivityResult(r22, r32, r42);
        return;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a().c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration r32) {
        kotlin.jvm.internal.l.g(r32, "newConfig");
        super.onConfigurationChanged(r32);
        Iterator r02 = this.f9606o.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((InterfaceC1569a) r02.next()).accept(r32);
        goto L4
    }

    @Override // f1.h, android.app.Activity
    public void onCreate(Bundle r32) {
        this.f9600d.l(r32);
        C0988a r02 = this.f9598b;
        r02.getClass();
        r02.f11134b = this;
        Iterator r03 = ((CopyOnWriteArraySet) r02.f11133a).iterator();
    L4:
        if (r03.hasNext() == false) goto L6;
        ((InterfaceC0989b) r03.next()).a(this);
        goto L4
    L6:
        super.onCreate(r32);
        int r33 = N.f9351b;
        L.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int r22, Menu r32) {
        kotlin.jvm.internal.l.g(r32, "menu");
        if (r22 != 0) goto L9;
        super.onCreatePanelMenu(r22, r32);
        getMenuInflater();
        Iterator r23 = ((CopyOnWriteArrayList) this.f9599c.f877b).iterator();
        if (r23.hasNext() == true) goto L8;
        return true;
    L8:
        throw S0.r.o(r23);
    L9:
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int r22, MenuItem r32) {
        kotlin.jvm.internal.l.g(r32, "item");
        if (super.onMenuItemSelected(r22, r32) == false) goto L6;
        return true;
    L6:
        if (r22 != 0) goto L12;
        Iterator r23 = ((CopyOnWriteArrayList) this.f9599c.f877b).iterator();
        if (r23.hasNext() == true) goto L11;
        return false;
    L11:
        throw S0.r.o(r23);
    L12:
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean r32) {
        if (this.f9612u == false) goto L5;
        return;
    L5:
        Iterator r33 = this.f9609r.iterator();
    L7:
        if (r33.hasNext() == false) goto L9;
        ((InterfaceC1569a) r33.next()).accept(new W3.a());
        goto L7
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent r32) {
        kotlin.jvm.internal.l.g(r32, "intent");
        super.onNewIntent(r32);
        Iterator r02 = this.f9608q.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((InterfaceC1569a) r02.next()).accept(r32);
        goto L4
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int r32, Menu r42) {
        kotlin.jvm.internal.l.g(r42, "menu");
        Iterator r02 = ((CopyOnWriteArrayList) this.f9599c.f877b).iterator();
        if (r02.hasNext() == true) goto L7;
        super.onPanelClosed(r32, r42);
        return;
    L7:
        throw S0.r.o(r02);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean r42) {
        if (this.f9613v == false) goto L5;
        return;
    L5:
        Iterator r43 = this.f9610s.iterator();
    L7:
        if (r43.hasNext() == false) goto L9;
        ((InterfaceC1569a) r43.next()).accept(new Z3.a(11));
        goto L7
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int r22, View r32, Menu r42) {
        kotlin.jvm.internal.l.g(r42, "menu");
        if (r22 != 0) goto L9;
        super.onPreparePanel(r22, r32, r42);
        Iterator r23 = ((CopyOnWriteArrayList) this.f9599c.f877b).iterator();
        if (r23.hasNext() == true) goto L8;
        return true;
    L8:
        throw S0.r.o(r23);
    L9:
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int r42, String[] r52, int[] r6) {
        kotlin.jvm.internal.l.g(r52, "permissions");
        kotlin.jvm.internal.l.g(r6, "grantResults");
        Intent r02 = new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", r52).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", r6);
        if (this.f9605n.a(r42, -1, r02) == true) goto L6;
        super.onRequestPermissionsResult(r42, r52, r6);
        return;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        a0 r02 = this.f9601e;
        if (r02 != null) goto L7;
        C0753i r12 = (C0753i) getLastNonConfigurationInstance();
        if (r12 == null) goto L7;
        r02 = r12.f9585a;
    L7:
        if (r02 != null) goto L10;
        return null;
    L10:
        C0753i r13 = new C0753i();
        r13.f9585a = r02;
        return r13;
    }

    @Override // f1.h, android.app.Activity
    public void onSaveInstanceState(Bundle r32) {
        kotlin.jvm.internal.l.g(r32, "outState");
        C0705v r02 = this.f11906a;
        if ((r02 instanceof C0705v) == false) goto L5;
        kotlin.jvm.internal.l.e(r02, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
        r02.g(EnumC0699o.f9403c);
    L5:
        super.onSaveInstanceState(r32);
        this.f9600d.m(r32);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int r42) {
        super.onTrimMemory(r42);
        Iterator r02 = this.f9607p.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((InterfaceC1569a) r02.next()).accept(Integer.valueOf(r42));
        goto L4
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator r02 = this.f9611t.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((Runnable) r02.next()).run();
        goto L4
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
    L5:
        th = move-exception;
        Trace.endSection();
        throw th;
    L3:
        if (AbstractC0552a.M() == false) goto L7;
        Trace.beginSection("reportFullyDrawn() for ComponentActivity");     // Catch: Throwable -> L5
    L7:
        super.reportFullyDrawn();     // Catch: Throwable -> L5
        C0764t r02 = (C0764t) this.f9603l.getValue();     // Catch: Throwable -> L5
        Object r12 = r02.f9621b;     // Catch: Throwable -> L5
        monitor-enter(r12);     // Catch: Throwable -> L5
        r02.f9622c = true;     // Catch: Throwable -> L14
        Iterator r22 = r02.f9623d.iterator();     // Catch: Throwable -> L14
    L12:
        if (r22.hasNext() == false) goto L16;
        ((B5.a) r22.next()).invoke();     // Catch: Throwable -> L14
        goto L12
    L16:
        r02.f9623d.clear();     // Catch: Throwable -> L14
        monitor-exit(r12);     // Catch: Throwable -> L5
        Trace.endSection();
        return;
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L5
    }

    @Override // android.app.Activity
    public final void setContentView(int r32) {
        i();
        View r02 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r02, "window.decorView");
        this.f9602f.a(r02);
        super.setContentView(r32);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent r22, int r32) {
        kotlin.jvm.internal.l.g(r22, "intent");
        super.startActivityForResult(r22, r32);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender r22, int r32, Intent r42, int r52, int r6, int r7) {
        kotlin.jvm.internal.l.g(r22, "intent");
        super.startIntentSenderForResult(r22, r32, r42, r52, r6, r7);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent r22, int r32, Bundle r42) {
        kotlin.jvm.internal.l.g(r22, "intent");
        super.startActivityForResult(r22, r32, r42);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender r22, int r32, Intent r42, int r52, int r6, int r7, Bundle r8) {
        kotlin.jvm.internal.l.g(r22, "intent");
        super.startIntentSenderForResult(r22, r32, r42, r52, r6, r7, r8);
    }

    @Override // android.app.Activity
    public void setContentView(View r32) {
        i();
        View r02 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r02, "window.decorView");
        this.f9602f.a(r02);
        super.setContentView(r32);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean r22, Configuration r32) {
        kotlin.jvm.internal.l.g(r32, "newConfig");
        this.f9612u = true;
        super.onMultiWindowModeChanged(r22, r32);     // Catch: Throwable -> L9
        this.f9612u = false;
        Iterator r23 = this.f9609r.iterator();
    L6:
        if (r23.hasNext() == false) goto L8;
        ((InterfaceC1569a) r23.next()).accept(new W3.a());
        goto L6
    L8:
        return;
    L9:
        th = move-exception;
        this.f9612u = false;
        throw th;
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean r32, Configuration r42) {
        kotlin.jvm.internal.l.g(r42, "newConfig");
        this.f9613v = true;
        super.onPictureInPictureModeChanged(r32, r42);     // Catch: Throwable -> L9
        this.f9613v = false;
        Iterator r33 = this.f9610s.iterator();
    L6:
        if (r33.hasNext() == false) goto L8;
        ((InterfaceC1569a) r33.next()).accept(new Z3.a(11));
        goto L6
    L8:
        return;
    L9:
        th = move-exception;
        this.f9613v = false;
        throw th;
    }

    @Override // android.app.Activity
    public final void setContentView(View r32, ViewGroup.LayoutParams r42) {
        i();
        View r02 = getWindow().getDecorView();
        kotlin.jvm.internal.l.f(r02, "window.decorView");
        this.f9602f.a(r02);
        super.setContentView(r32, r42);
    }
}
