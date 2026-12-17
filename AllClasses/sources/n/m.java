package n;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import i.DialogInterfaceC1157f;

/* loaded from: classes.dex */
public final class m implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, x {

    /* renamed from: a, reason: collision with root package name */
    public E f13542a;

    /* renamed from: b, reason: collision with root package name */
    public DialogInterfaceC1157f f13543b;

    /* renamed from: c, reason: collision with root package name */
    public h f13544c;

    @Override // n.x
    public final void b(l r12, boolean r22) {
        if (r22 == false) goto L4;
    L5:
        DialogInterfaceC1157f r13 = this.f13543b;
        if (r13 == null) goto L10;
        r13.dismiss();
        return;
    L10:
        return;
    L4:
        if (r12 == this.f13542a) goto L5;
    }

    @Override // n.x
    public final boolean i(l r12) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r32, int r42) {
        h r33 = this.f13544c;
        if (r33.f13512f != null) goto L5;
        r33.f13512f = new g(r33);
    L5:
        n r34 = r33.f13512f.b(r42);
        this.f13542a.q(r34, null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface r32) {
        this.f13544c.b(this.f13542a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface r42, int r52, KeyEvent r6) {
        E r02 = this.f13542a;
        if (r52 == 82) goto L7;
        if (r52 == 4) goto L7;
    L33:
        return r02.performShortcut(r52, r6, 0);
    L7:
        if (r6.getAction() != 0) goto L19;
        if (r6.getRepeatCount() != 0) goto L19;
        Window r43 = this.f13543b.getWindow();
        if (r43 == null) goto L33;
        View r44 = r43.getDecorView();
        if (r44 == null) goto L33;
        KeyEvent.DispatcherState r45 = r44.getKeyDispatcherState();
        if (r45 == null) goto L33;
        r45.startTracking(r6, this);
        return true;
    L19:
        if (r6.getAction() != 1) goto L33;
        if (r6.isCanceled() == true) goto L33;
        Window r12 = this.f13543b.getWindow();
        if (r12 == null) goto L33;
        View r13 = r12.getDecorView();
        if (r13 == null) goto L33;
        KeyEvent.DispatcherState r14 = r13.getKeyDispatcherState();
        if (r14 == null) goto L33;
        if (r14.isTracking(r6) == false) goto L33;
        r02.c(true);
        r42.dismiss();
        return true;
    }
}
