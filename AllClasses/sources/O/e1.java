package o;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public final class e1 extends TouchDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final View f13780a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f13781b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f13782c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f13783d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13784e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13785f;

    public e1(Rect r52, Rect r6, View r7) {
        super(r52, r7);
        int r02 = ViewConfiguration.get(r7.getContext()).getScaledTouchSlop();
        this.f13784e = r02;
        Rect r12 = new Rect();
        this.f13781b = r12;
        Rect r22 = new Rect();
        this.f13783d = r22;
        Rect r32 = new Rect();
        this.f13782c = r32;
        r12.set(r52);
        r22.set(r52);
        int r53 = -r02;
        r22.inset(r53, r53);
        r32.set(r6);
        this.f13780a = r7;
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent r9) {
        int r02 = (int) r9.getX();
        int r12 = (int) r9.getY();
        int r22 = r9.getAction();
        boolean r52 = true;
        if (r22 == 0) goto L17;
        if (r22 == 1) goto L11;
        if (r22 == 2) goto L11;
        if (r22 != 3) goto L19;
        boolean r23 = this.f13785f;
        this.f13785f = false;
    L10:
        r52 = r23;
        boolean r24 = true;
    L20:
        if (r52 == false) goto L29;
        Rect r42 = this.f13782c;
        View r53 = this.f13780a;
        if (r24 == true) goto L24;
    L26:
        r9.setLocation(r02 - r42.left, r12 - r42.top);
    L28:
        return r53.dispatchTouchEvent(r9);
    L24:
        if (r42.contains(r02, r12) == true) goto L26;
        r9.setLocation(r53.getWidth() / 2, r53.getHeight() / 2);
        goto L28
    L29:
        return false;
    L19:
        r24 = true;
        r52 = false;
    L11:
        r23 = this.f13785f;
        if (r23 == false) goto L10;
        if (this.f13783d.contains(r02, r12) == true) goto L10;
        r52 = r23;
        r24 = false;
        goto L20
    L17:
        if (this.f13781b.contains(r02, r12) == false) goto L19;
        this.f13785f = true;
        r24 = true;
        goto L20
    }
}
