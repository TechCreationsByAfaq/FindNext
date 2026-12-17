package c1;

import E0.j1;
import android.content.Context;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Q;
import c.AbstractDialogC0757m;
import c.C0741G;
import com.neartrack.familygps.R;
import java.util.UUID;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class q extends AbstractDialogC0757m {

    /* renamed from: d, reason: collision with root package name */
    public B5.a f9781d;

    /* renamed from: e, reason: collision with root package name */
    public p f9782e;

    /* renamed from: f, reason: collision with root package name */
    public final View f9783f;

    /* renamed from: l, reason: collision with root package name */
    public final o f9784l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9785m;

    public q(B5.a r52, p r6, View r7, Y0.k r8, Y0.b r9, UUID r10) {
        Context r12 = r7.getContext();
        if (Build.VERSION.SDK_INT >= 31) goto L5;
        r6.getClass();
    L5:
        super(new ContextThemeWrapper(r12, R.style.DialogWindowTheme), 0);
        this.f9781d = r52;
        this.f9782e = r6;
        this.f9783f = r7;
        float r53 = 8;
        Window r62 = getWindow();
        if (r62 == null) goto L16;
        this.f9785m = r62.getAttributes().softInputMode & 240;
        r62.requestFeature(1);
        r62.setBackgroundDrawableResource(android.R.color.transparent);
        this.f9782e.getClass();
        v0.c.X(r62, true);
        o r02 = new o(getContext(), r62);
        r02.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + r10);
        r02.setClipChildren(false);
        r02.setElevation(r9.t(r53));
        r02.setOutlineProvider(new j1(1));
        this.f9784l = r02;
        View r54 = r62.getDecorView();
        if ((r54 instanceof ViewGroup) == false) goto L10;
        ViewGroup r55 = (ViewGroup) r54;
    L11:
        if (r55 == null) goto L13;
        f(r55);
    L13:
        setContentView(r02);
        Q.g(r02, Q.d(r7));
        r02.setTag(R.id.view_tree_view_model_store_owner, Q.e(r7));
        r02.setTag(R.id.view_tree_saved_state_registry_owner, K2.h.x(r7));
        g(this.f9781d, this.f9782e, r8);
        C0741G r56 = this.f9617c;
        C0783a r63 = new C0783a(this, 1);
        kotlin.jvm.internal.l.g(r56, "<this>");
        r56.a(this, new M1.s(r63));
        return;
    L10:
        r55 = null;
        goto L11
    L16:
        throw new IllegalStateException("Dialog has no window");
    }

    public static final void f(ViewGroup r42) {
        int r02 = 0;
        r42.setClipChildren(false);
        if ((r42 instanceof o) == false) goto L5;
        return;
    L5:
        int r12 = r42.getChildCount();
    L6:
        if (r02 >= r12) goto L14;
        View r22 = r42.getChildAt(r02);
        if ((r22 instanceof ViewGroup) == false) goto L10;
        ViewGroup r23 = (ViewGroup) r22;
    L11:
        if (r23 == null) goto L13;
        f(r23);
    L13:
        r02 = r02 + 1;
        goto L6
    L10:
        r23 = null;
        goto L11
    }

    public final void g(B5.a r42, p r52, Y0.k r6) {
        this.f9781d = r42;
        this.f9782e = r52;
        r52.getClass();
        boolean r43 = j.b(this.f9783f);
        int r02 = AbstractC1756i.e(1);
        int r12 = 0;
        if (r02 == 0) goto L11;
        if (r02 != 1) goto L6;
        r43 = true;
        goto L11
    L6:
        if (r02 != 2) goto L9;
        r43 = false;
        goto L11
    L9:
        throw new I0.f();
    L11:
        Window r03 = getWindow();
        kotlin.jvm.internal.l.d(r03);
        if (r43 == false) goto L14;
        int r44 = 8192;
    L15:
        r03.setFlags(r44, 8192);
        int r45 = r6.ordinal();
        if (r45 == 0) goto L21;
        if (r45 != 1) goto L20;
        r12 = 1;
        goto L21
    L20:
        throw new I0.f();
    L21:
        o r46 = this.f9784l;
        r46.setLayoutDirection(r12);
        if (r46.f9779p == true) goto L26;
        Window r62 = getWindow();
        if (r62 == null) goto L26;
        r62.setLayout(-2, -2);
    L26:
        r46.f9779p = true;
        if (Build.VERSION.SDK_INT >= 31) goto L32;
        Window r47 = getWindow();
        if (r47 == null) goto L33;
        r47.setSoftInputMode(this.f9785m);
        return;
    L33:
        return;
    L32:
        return;
    L14:
        r44 = -8193;
        goto L15
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent r22) {
        boolean r23 = super.onTouchEvent(r22);
        if (r23 == false) goto L5;
        this.f9782e.getClass();
        this.f9781d.invoke();
    L5:
        return r23;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
