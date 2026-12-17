package com.findnext.app;

import E0.C0226z0;
import K2.h;
import a0.a;
import a2.C0654z0;
import android.R;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Q;
import c.AbstractActivityC0756l;
import c.AbstractC0758n;
import c.C0743I;
import c.C0744J;
import c.C0759o;
import c.C0760p;
import c.C0761q;
import c.C0762r;
import c.C0763s;
import d.AbstractC0963e;
import d4.AbstractC0984a;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC0756l {
    @Override // c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6 = 1;
        super.onCreate(bundle);
        C0743I c0743i = C0743I.f9569c;
        C0744J c0744j = new C0744J(0, 0, 1, c0743i);
        int i7 = AbstractC0758n.f9618a;
        int i8 = AbstractC0758n.f9619b;
        C0743I c0743i2 = C0743I.f9568b;
        C0744J c0744j2 = new C0744J(i7, i8, 0, c0743i2);
        View decorView = getWindow().getDecorView();
        l.f(decorView, "window.decorView");
        Resources resources = decorView.getResources();
        l.f(resources, "view.resources");
        c0743i.invoke(resources);
        boolean zBooleanValue = Boolean.FALSE.booleanValue();
        Resources resources2 = decorView.getResources();
        l.f(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) c0743i2.invoke(resources2)).booleanValue();
        int i9 = Build.VERSION.SDK_INT;
        AbstractC0984a c0763s = i9 >= 30 ? new C0763s() : i9 >= 29 ? new C0762r() : i9 >= 28 ? new C0761q() : i9 >= 26 ? new C0760p() : new C0759o();
        Window window = getWindow();
        l.f(window, "window");
        c0763s.T(c0744j, c0744j2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        l.f(window2, "window");
        c0763s.g(window2);
        a aVar = new a(1408566710, new C0654z0(this, i6), true);
        ViewGroup.LayoutParams layoutParams = AbstractC0963e.f11019a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        C0226z0 c0226z0 = childAt instanceof C0226z0 ? (C0226z0) childAt : null;
        if (c0226z0 != null) {
            c0226z0.setParentCompositionContext(null);
            c0226z0.setContent(aVar);
            return;
        }
        C0226z0 c0226z02 = new C0226z0(this);
        c0226z02.setParentCompositionContext(null);
        c0226z02.setContent(aVar);
        View decorView2 = getWindow().getDecorView();
        if (Q.d(decorView2) == null) {
            Q.g(decorView2, this);
        }
        if (Q.e(decorView2) == null) {
            decorView2.setTag(com.neartrack.familygps.R.id.view_tree_view_model_store_owner, this);
        }
        if (h.x(decorView2) == null) {
            decorView2.setTag(com.neartrack.familygps.R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(c0226z02, AbstractC0963e.f11019a);
    }
}