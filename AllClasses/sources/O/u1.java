package o;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.neartrack.familygps.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class u1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: p, reason: collision with root package name */
    public static u1 f13930p;

    /* renamed from: q, reason: collision with root package name */
    public static u1 f13931q;

    /* renamed from: a, reason: collision with root package name */
    public final View f13932a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f13933b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13934c;

    /* renamed from: d, reason: collision with root package name */
    public final t1 f13935d;

    /* renamed from: e, reason: collision with root package name */
    public final t1 f13936e;

    /* renamed from: f, reason: collision with root package name */
    public int f13937f;

    /* renamed from: l, reason: collision with root package name */
    public int f13938l;

    /* renamed from: m, reason: collision with root package name */
    public v1 f13939m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f13940n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f13941o;

    /* JADX WARN: Type inference failed for: r0v0, types: [o.t1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [o.t1] */
    public u1(View r42, CharSequence r52) {
        final int r12 = 0;
        this.f13935d = new t1(this, r12);
        final int r13 = 1;
        this.f13936e = new t1(this, r13);
        this.f13932a = r42;
        this.f13933b = r52;
        ViewConfiguration r53 = ViewConfiguration.get(r42.getContext());
        Method r02 = r1.S.f15279a;
        if (Build.VERSION.SDK_INT < 28) goto L5;
        int r54 = r1.P.a(r53);
    L6:
        this.f13934c = r54;
        this.f13941o = true;
        r42.setOnLongClickListener(this);
        r42.setOnHoverListener(this);
        return;
    L5:
        r54 = r53.getScaledTouchSlop() / 2;
        goto L6
    }

    public static void b(u1 r32) {
        u1 r02 = f13930p;
        if (r02 == null) goto L5;
        r02.f13932a.removeCallbacks(r02.f13935d);
    L5:
        f13930p = r32;
        if (r32 == null) goto L9;
        r32.f13932a.postDelayed(r32.f13935d, ViewConfiguration.getLongPressTimeout());
        return;
    }

    public final void a() {
        u1 r02 = f13931q;
        View r12 = this.f13932a;
        if (r02 != this) goto L12;
        f13931q = null;
        v1 r03 = this.f13939m;
        if (r03 == null) goto L10;
        View r32 = (View) r03.f13958b;
        if (r32.getParent() == null) goto L9;
        ((WindowManager) ((Context) r03.f13957a).getSystemService("window")).removeView(r32);
    L9:
        this.f13939m = null;
        this.f13941o = true;
        r12.removeOnAttachStateChangeListener(this);
        goto L12
    L10:
        Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
    L12:
        if (f13930p != this) goto L14;
        b(null);
    L14:
        r12.removeCallbacks(this.f13936e);
    }

    public final void c(boolean r19) {
        WeakHashMap r22 = r1.N.f15274a;
        View r23 = this.f13932a;
        if (r23.isAttachedToWindow() == true) goto L5;
        return;
    L5:
        b(null);
        u1 r32 = f13931q;
        if (r32 == null) goto L8;
        r32.a();
    L8:
        f13931q = this;
        this.f13940n = r19;
        v1 r33 = new v1(r23.getContext(), 0);
        this.f13939m = r33;
        int r42 = this.f13937f;
        int r52 = this.f13938l;
        boolean r6 = this.f13940n;
        View r7 = (View) r33.f13958b;
        ViewParent r8 = r7.getParent();
        Context r10 = (Context) r33.f13957a;
        if (r8 != null) goto L11;
    L13:
        ((TextView) r33.f13959c).setText(this.f13933b);
        WindowManager.LayoutParams r82 = (WindowManager.LayoutParams) r33.f13960d;
        r82.token = r23.getApplicationWindowToken();
        int r11 = r10.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
        if (r23.getWidth() >= r11) goto L18;
        r42 = r23.getWidth() / 2;
    L18:
        if (r23.getHeight() < r11) goto L20;
        int r112 = r10.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
        int r12 = r52 + r112;
        int r53 = r52 - r112;
    L21:
        r82.gravity = 49;
        Resources r113 = r10.getResources();
        if (r6 == false) goto L24;
        int r14 = R.dimen.tooltip_y_offset_touch;
    L25:
        int r114 = r113.getDimensionPixelOffset(r14);
        View r142 = r23.getRootView();
        ViewGroup.LayoutParams r15 = r142.getLayoutParams();
        if ((r15 instanceof WindowManager.LayoutParams) == true) goto L28;
    L30:
        Context r13 = r23.getContext();
    L32:
        if ((r13 instanceof ContextWrapper) == false) goto L37;
        if ((r13 instanceof Activity) == true) goto L35;
        r13 = ((ContextWrapper) r13).getBaseContext();
        goto L32
    L35:
        r142 = ((Activity) r13).getWindow().getDecorView();
    L37:
        if (r142 != null) goto L39;
        Log.e("TooltipPopup", "Cannot find app view");
        String r02 = "window";
    L59:
        ((WindowManager) r10.getSystemService(r02)).addView(r7, r82);
        r23.addOnAttachStateChangeListener(this);
        if (this.f13940n == false) goto L63;
        long r34 = 2500;
    L67:
        t1 r16 = this.f13936e;
        r23.removeCallbacks(r16);
        r23.postDelayed(r16, r34);
        return;
    L63:
        if ((r23.getWindowSystemUiVisibility() & 1) != 1) goto L66;
        long r35 = ViewConfiguration.getLongPressTimeout();
        long r54 = 3000;
    L65:
        r34 = r54 - r35;
        goto L67
    L66:
        r35 = ViewConfiguration.getLongPressTimeout();
        r54 = 15000;
        goto L65
    L39:
        Rect r152 = (Rect) r33.f13961e;
        r142.getWindowVisibleDisplayFrame(r152);
        if (r152.left < 0) goto L42;
    L48:
        String r17 = "window";
        int r132 = 0;
    L49:
        int[] r03 = (int[]) r33.g;
        r142.getLocationOnScreen(r03);
        int[] r18 = (int[]) r33.f13962f;
        r23.getLocationOnScreen(r18);
        int r36 = r18[r132] - r03[r132];
        r18[r132] = r36;
        r18[1] = r18[1] - r03[1];
        r82.x = (r36 + r42) - (r142.getWidth() / 2);
        int r04 = View.MeasureSpec.makeMeasureSpec(r132, r132);
        r7.measure(r04, r04);
        int r05 = r7.getMeasuredHeight();
        int r110 = r18[1];
        int r55 = ((r53 + r110) - r114) - r05;
        int r111 = (r110 + r12) + r114;
        if (r6 == false) goto L55;
        if (r55 < 0) goto L53;
        r82.y = r55;
    L58:
        r02 = r17;
        goto L59
    L53:
        r82.y = r111;
        goto L58
    L55:
        if ((r05 + r111) > r152.height()) goto L57;
        r82.y = r111;
        goto L58
    L57:
        r82.y = r55;
        goto L58
    L42:
        if (r152.top >= 0) goto L48;
        Resources r133 = r10.getResources();
        r17 = "window";
        int r06 = r133.getIdentifier("status_bar_height", "dimen", "android");
        if (r06 == 0) goto L46;
        int r07 = r133.getDimensionPixelSize(r06);
    L47:
        DisplayMetrics r115 = r133.getDisplayMetrics();
        r132 = 0;
        r152.set(0, r07, r115.widthPixels, r115.heightPixels);
        goto L49
    L46:
        r07 = 0;
        goto L47
    L28:
        if (((WindowManager.LayoutParams) r15).type != 2) goto L30;
    L24:
        r14 = R.dimen.tooltip_y_offset_non_touch;
        goto L25
    L20:
        r12 = r23.getHeight();
        r53 = 0;
        goto L21
    L11:
        if (r7.getParent() == null) goto L13;
        ((WindowManager) r10.getSystemService("window")).removeView(r7);
        goto L13
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View r42, MotionEvent r52) {
        if (this.f13939m != null) goto L5;
    L7:
        View r43 = this.f13932a;
        AccessibilityManager r12 = (AccessibilityManager) r43.getContext().getSystemService("accessibility");
        if (r12.isEnabled() == true) goto L10;
    L12:
        int r13 = r52.getAction();
        if (r13 == 7) goto L19;
        if (r13 != 10) goto L29;
        this.f13941o = true;
        a();
    L29:
        return false;
    L19:
        if (r43.isEnabled() == false) goto L29;
        if (this.f13939m != null) goto L29;
        int r44 = (int) r52.getX();
        int r53 = (int) r52.getY();
        if (this.f13941o == true) goto L28;
        int r14 = Math.abs(r44 - this.f13937f);
        int r22 = this.f13934c;
        if (r14 > r22) goto L28;
        if (Math.abs(r53 - this.f13938l) <= r22) goto L29;
    L28:
        this.f13937f = r44;
        this.f13938l = r53;
        this.f13941o = false;
        b(this);
        goto L29
    L10:
        if (r12.isTouchExplorationEnabled() == false) goto L12;
        return false;
    L5:
        if (this.f13940n == false) goto L7;
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View r22) {
        this.f13937f = r22.getWidth() / 2;
        this.f13938l = r22.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r12) {
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r12) {
    }
}
