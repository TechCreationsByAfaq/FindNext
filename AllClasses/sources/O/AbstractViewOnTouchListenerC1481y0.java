package o;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: o.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC1481y0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final float f13973a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13974b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13975c;

    /* renamed from: d, reason: collision with root package name */
    public final View f13976d;

    /* renamed from: e, reason: collision with root package name */
    public RunnableC1479x0 f13977e;

    /* renamed from: f, reason: collision with root package name */
    public RunnableC1479x0 f13978f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f13979l;

    /* renamed from: m, reason: collision with root package name */
    public int f13980m;

    /* renamed from: n, reason: collision with root package name */
    public final int[] f13981n;

    public AbstractViewOnTouchListenerC1481y0(View r32) {
        this.f13981n = new int[2];
        this.f13976d = r32;
        r32.setLongClickable(true);
        r32.addOnAttachStateChangeListener(this);
        this.f13973a = ViewConfiguration.get(r32.getContext()).getScaledTouchSlop();
        int r33 = ViewConfiguration.getTapTimeout();
        this.f13974b = r33;
        this.f13975c = (ViewConfiguration.getLongPressTimeout() + r33) / 2;
    }

    public final void a() {
        RunnableC1479x0 r02 = this.f13978f;
        View r12 = this.f13976d;
        if (r02 == null) goto L5;
        r12.removeCallbacks(r02);
    L5:
        RunnableC1479x0 r03 = this.f13977e;
        if (r03 == null) goto L9;
        r12.removeCallbacks(r03);
        return;
    }

    public abstract n.C b();

    public abstract boolean c();

    public boolean d() {
        n.C r02 = b();
        if (r02 != null) goto L5;
        return true;
    L5:
        if (r02.c() == false) goto L10;
        r02.dismiss();
        return true;
    L10:
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r13, MotionEvent r14) {
        boolean r132 = this.f13979l;
        View r02 = this.f13976d;
        if (r132 == false) goto L27;
        n.C r42 = b();
        if (r42 == null) goto L23;
        if (r42.c() == false) goto L23;
        C1475v0 r43 = r42.e();
        if (r43 == null) goto L23;
        if (r43.isShown() == false) goto L23;
        MotionEvent r52 = MotionEvent.obtainNoHistory(r14);
        int[] r6 = this.f13981n;
        r02.getLocationOnScreen(r6);
        r52.offsetLocation(r6[0], r6[1]);
        r43.getLocationOnScreen(r6);
        r52.offsetLocation(-r6[0], -r6[1]);
        boolean r03 = r43.b(r52, this.f13980m);
        r52.recycle();
        int r142 = r14.getActionMasked();
        if (r142 == 1) goto L18;
        if (r142 == 3) goto L18;
        boolean r143 = true;
    L19:
        if (r03 == false) goto L23;
        if (r143 == false) goto L23;
    L24:
        boolean r144 = true;
    L61:
        this.f13979l = r144;
        if (r144 == true) goto L67;
        if (r132 == false) goto L66;
        return true;
    L66:
        return false;
    L67:
        return true;
    L18:
        r143 = false;
    L23:
        if (d() == false) goto L24;
        r144 = false;
        goto L61
    L27:
        if (r02.isEnabled() == false) goto L58;
        int r44 = r14.getActionMasked();
        if (r44 == 0) goto L51;
        if (r44 != 1) goto L33;
    L50:
        a();
        goto L58
    L33:
        if (r44 == 2) goto L36;
        if (r44 == 3) goto L50;
    L36:
        int r12 = r14.findPointerIndex(this.f13980m);
        if (r12 < 0) goto L58;
        float r45 = r14.getX(r12);
        float r145 = r14.getY(r12);
        float r15 = this.f13973a;
        float r53 = -r15;
        if (r45 >= r53) goto L41;
    L47:
        a();
        r02.getParent().requestDisallowInterceptTouchEvent(true);
        if (c() == false) goto L58;
        r144 = true;
    L59:
        if (r144 == false) goto L61;
        long r62 = SystemClock.uptimeMillis();
        MotionEvent r16 = MotionEvent.obtain(r62, r62, 3, 0.0f, 0.0f, 0);
        r02.onTouchEvent(r16);
        r16.recycle();
        goto L61
    L41:
        if (r145 < r53) goto L47;
        if (r45 >= ((r02.getRight() - r02.getLeft()) + r15)) goto L47;
        if (r145 >= ((r02.getBottom() - r02.getTop()) + r15)) goto L47;
    L51:
        this.f13980m = r14.getPointerId(0);
        if (this.f13977e != null) goto L54;
        this.f13977e = new RunnableC1479x0(this, 0);
    L54:
        r02.postDelayed(this.f13977e, this.f13974b);
        if (this.f13978f != null) goto L57;
        this.f13978f = new RunnableC1479x0(this, 1);
    L57:
        r02.postDelayed(this.f13978f, this.f13975c);
    L58:
        r144 = false;
        goto L59
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r22) {
        this.f13979l = false;
        this.f13980m = -1;
        RunnableC1479x0 r23 = this.f13977e;
        if (r23 == null) goto L6;
        this.f13976d.removeCallbacks(r23);
        return;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r12) {
    }
}
