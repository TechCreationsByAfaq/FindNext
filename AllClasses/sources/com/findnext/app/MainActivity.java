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
    public MainActivity() {
    }

    @Override // c.AbstractActivityC0756l, f1.h, android.app.Activity
    public final void onCreate(Bundle r12) {
        int r02 = 1;
        super.onCreate(r12);
        C0743I r122 = C0743I.f9569c;
        C0744J r22 = new C0744J(0, 0, 1, r122);
        int r13 = AbstractC0758n.f9618a;
        int r32 = AbstractC0758n.f9619b;
        C0743I r42 = C0743I.f9568b;
        C0744J r52 = new C0744J(r13, r32, 0, r42);
        View r6 = getWindow().getDecorView();
        l.f(r6, "window.decorView");
        Resources r14 = r6.getResources();
        l.f(r14, "view.resources");
        r122.invoke(r14);
        boolean r123 = Boolean.FALSE.booleanValue();
        Resources r15 = r6.getResources();
        l.f(r15, "view.resources");
        boolean r7 = ((Boolean) r42.invoke(r15)).booleanValue();
        int r16 = Build.VERSION.SDK_INT;
        if (r16 < 30) goto L7;
        AbstractC0984a r17 = new C0763s();
    L5:
        AbstractC0984a r9 = r17;
        Window r43 = getWindow();
        l.f(r43, "window");
        r9.T(r22, r52, r43, r6, r123, r7);
        Window r124 = getWindow();
        l.f(r124, "window");
        r9.g(r124);
        a r18 = new a(1408566710, new C0654z0(this, r02), true);
        ViewGroup.LayoutParams r125 = AbstractC0963e.f11019a;
        View r126 = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        if ((r126 instanceof C0226z0) == false) goto L19;
        C0226z0 r127 = (C0226z0) r126;
    L20:
        if (r127 == null) goto L22;
        r127.setParentCompositionContext(null);
        r127.setContent(r18);
        return;
    L22:
        C0226z0 r128 = new C0226z0(this);
        r128.setParentCompositionContext(null);
        r128.setContent(r18);
        View r03 = getWindow().getDecorView();
        if (Q.d(r03) != null) goto L26;
        Q.g(r03, this);
    L26:
        if (Q.e(r03) != null) goto L29;
        r03.setTag(com.neartrack.familygps.R.id.view_tree_view_model_store_owner, this);
    L29:
        if (h.x(r03) != null) goto L31;
        r03.setTag(com.neartrack.familygps.R.id.view_tree_saved_state_registry_owner, this);
    L31:
        setContentView(r128, AbstractC0963e.f11019a);
        return;
    L19:
        r127 = null;
        goto L20
    L7:
        if (r16 < 29) goto L10;
        r17 = new C0762r();
        goto L5
    L10:
        if (r16 < 28) goto L13;
        r17 = new C0761q();
        goto L5
    L13:
        if (r16 < 26) goto L15;
        r17 = new C0760p();
        goto L5
    L15:
        r17 = new C0759o();
        goto L5
    }
}
