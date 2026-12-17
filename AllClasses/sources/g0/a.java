package G0;

import B.J;
import B3.E;
import G.C0253z;
import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import k0.C1244d;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a extends ActionMode.Callback2 {

    /* renamed from: a, reason: collision with root package name */
    public final E f2695a;

    public a(E r12) {
        this.f2695a = r12;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode r42, MenuItem r52) {
        E r02 = this.f2695a;
        r02.getClass();
        l.d(r52);
        int r53 = r52.getItemId();
        if (r53 != 0) goto L7;
        C0253z r54 = (C0253z) r02.f526c;
        if (r54 == null) goto L21;
        r54.invoke();
    L21:
        if (r42 == null) goto L25;
        r42.finish();
        return true;
    L25:
        return true;
    L7:
        if (r53 != 1) goto L12;
        C0253z r55 = (C0253z) r02.f527d;
        if (r55 == null) goto L21;
        r55.invoke();
        goto L21
    L12:
        if (r53 != 2) goto L17;
        C0253z r56 = (C0253z) r02.f528e;
        if (r56 == null) goto L21;
        r56.invoke();
        goto L21
    L17:
        if (r53 != 3) goto L23;
        C0253z r57 = (C0253z) r02.f529f;
        if (r57 == null) goto L21;
        r57.invoke();
        goto L21
    L23:
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode r32, Menu r42) {
        E r02 = this.f2695a;
        r02.getClass();
        if (r42 == null) goto L21;
        if (r32 == null) goto L19;
        if (((C0253z) r02.f526c) == null) goto L9;
        E.a(1, r42);
    L9:
        if (((C0253z) r02.f527d) == null) goto L12;
        E.a(2, r42);
    L12:
        if (((C0253z) r02.f528e) == null) goto L15;
        E.a(3, r42);
    L15:
        if (((C0253z) r02.f529f) == null) goto L17;
        E.a(4, r42);
    L17:
        return true;
    L19:
        throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
    L21:
        throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode r12) {
        ((J) this.f2695a.f524a).invoke();
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode r32, View r42, Rect r52) {
        C1244d r33 = (C1244d) this.f2695a.f525b;
        if (r52 == null) goto L6;
        r52.set((int) r33.f12875a, (int) r33.f12876b, (int) r33.f12877c, (int) r33.f12878d);
        return;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode r42, Menu r52) {
        E r02 = this.f2695a;
        r02.getClass();
        if (r42 == null) goto L7;
        if (r52 == null) goto L7;
        E.c(r52, 1, (C0253z) r02.f526c);
        E.c(r52, 2, (C0253z) r02.f527d);
        E.c(r52, 3, (C0253z) r02.f528e);
        E.c(r52, 4, (C0253z) r02.f529f);
        return true;
    L7:
        return false;
    }
}
