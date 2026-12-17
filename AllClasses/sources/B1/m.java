package b1;

import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.j0;
import E0.B;
import E0.r;
import K.K;
import android.view.View;
import android.view.ViewTreeObserver;
import e0.AbstractC1005p;
import j0.AbstractC1215d;
import j0.InterfaceC1218g;
import j0.InterfaceC1220i;
import j0.InterfaceC1223l;

/* loaded from: classes.dex */
public final class m extends AbstractC1005p implements InterfaceC1223l, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {

    /* renamed from: s, reason: collision with root package name */
    public View f9526s;

    @Override // j0.InterfaceC1223l
    public final void R(InterfaceC1220i r19) {
        r19.c(false);
        int r32 = 1;
        r19.d(new r(r32, this, m.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 4));
        int r11 = 1;
        r19.b(new r(r11, this, m.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0, 5));
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        j.c(this).addOnAttachStateChangeListener(this);
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        j.c(this).removeOnAttachStateChangeListener(this);
        this.f9526s = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View r7, View r8) {
        if (AbstractC0124f.v(this).f1070n != null) goto L5;
        return;
    L5:
        View r02 = j.c(this);
        InterfaceC1218g r12 = ((B) AbstractC0124f.w(this)).getFocusOwner();
        j0 r22 = AbstractC0124f.w(this);
        if (r7 != null) goto L8;
    L12:
        boolean r72 = false;
    L13:
        if (r8 != null) goto L15;
    L19:
        boolean r03 = false;
    L20:
        if (r72 == false) goto L23;
        if (r03 == false) goto L23;
        this.f9526s = r8;
        return;
    L23:
        if (r03 == false) goto L44;
        this.f9526s = r8;
        j0.r r73 = u0();
        int r82 = r73.v0().ordinal();
        if (r82 == 0) goto L53;
        if (r82 != 1) goto L28;
        return;
    L28:
        if (r82 != 2) goto L30;
        return;
    L30:
        if (r82 != 3) goto L42;
        K r83 = ((androidx.compose.ui.focus.b) r12).f9068h;
    L35:
        th = move-exception;
        K.b(r83);
        throw th;
    L33:
        if (r83.f3186b == false) goto L37;
        K.a(r83);     // Catch: Throwable -> L35
    L37:
        r83.f3186b = true;     // Catch: Throwable -> L35
        AbstractC1215d.x(r73);     // Catch: Throwable -> L35
        K.b(r83);
        return;
    L42:
        throw new I0.f();
    L53:
        return;
    L44:
        if (r72 == false) goto L48;
        this.f9526s = null;
        if (u0().v0().a() == false) goto L57;
        ((androidx.compose.ui.focus.b) r12).a(8, false, false);
        return;
    L57:
        return;
    L48:
        this.f9526s = null;
        return;
    L15:
        if (r8.equals(r22) == true) goto L19;
        if (j.a(r02, r8) == false) goto L19;
        r03 = true;
        goto L20
    L8:
        if (r7.equals(r22) == true) goto L12;
        if (j.a(r02, r7) == false) goto L12;
        r72 = true;
        goto L13
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r12) {
        r12.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r12) {
        r12.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    public final j0.r u0() {
        AbstractC1005p r02 = this.f11168a;
        if (r02.f11180r == true) goto L5;
        D5.b.P("visitLocalDescendants called on an unattached node");
        throw null;
    L5:
        if ((r02.f11171d & 1024) == 0) goto L40;
        AbstractC1005p r03 = r02.f11173f;
        boolean r32 = false;
    L7:
        if (r03 == null) goto L40;
        if ((r03.f11170c & 1024) == 0) goto L38;
        AbstractC1005p r42 = r03;
        U.d r52 = null;
    L11:
        if (r42 == null) goto L38;
        if ((r42 instanceof j0.r) == true) goto L14;
        if ((r42.f11170c & 1024) == 0) goto L37;
        if ((r42 instanceof AbstractC0132n) == false) goto L37;
        AbstractC1005p r6 = ((AbstractC0132n) r42).f1296t;
        int r8 = 0;
    L23:
        if (r6 == null) goto L35;
        if ((r6.f11170c & 1024) == 0) goto L34;
        r8 = r8 + 1;
        if (r8 != 1) goto L29;
        r42 = r6;
        goto L34
    L29:
        if (r52 != null) goto L31;
        r52 = new U.d(new AbstractC1005p[16]);
    L31:
        if (r42 == null) goto L33;
        r52.b(r42);
        r42 = null;
    L33:
        r52.b(r6);
    L34:
        r6 = r6.f11173f;
        goto L23
    L35:
        if (r8 == 1) goto L11;
    L37:
        r42 = AbstractC0124f.f(r52);
        goto L11
    L14:
        j0.r r43 = (j0.r) r42;
        if (r32 == true) goto L16;
        r32 = true;
        goto L37
    L16:
        return r43;
    L38:
        r03 = r03.f11173f;
    L40:
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }
}
