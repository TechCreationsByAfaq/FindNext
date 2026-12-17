package O;

import B3.RunnableC0079d;
import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import d4.AbstractC0984a;
import k0.C1243c;
import k0.C1246f;
import l0.C1292u;
import l0.M;

/* loaded from: classes.dex */
public final class t extends View {

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f4431f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f4432l = null;

    /* renamed from: a, reason: collision with root package name */
    public F f4433a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f4434b;

    /* renamed from: c, reason: collision with root package name */
    public Long f4435c;

    /* renamed from: d, reason: collision with root package name */
    public RunnableC0079d f4436d;

    /* renamed from: e, reason: collision with root package name */
    public kotlin.jvm.internal.m f4437e;

    static {
        f4431f = new int[]{R.attr.state_pressed, R.attr.state_enabled};
        f4432l = new int[0];
    }

    public static /* synthetic */ void a(t r02) {
        setRippleState$lambda$2(r02);
    }

    private final void setRippleState(boolean r7) {
        long r02 = AnimationUtils.currentAnimationTimeMillis();
        Runnable r22 = this.f4436d;
        if (r22 == null) goto L5;
        removeCallbacks(r22);
        r22.run();
    L5:
        Long r23 = this.f4435c;
        if (r23 == null) goto L8;
        long r24 = r23.longValue();
    L9:
        long r25 = r02 - r24;
        if (r7 == false) goto L12;
    L14:
        if (r7 == false) goto L16;
        int[] r72 = f4431f;
    L17:
        F r26 = this.f4433a;
        if (r26 == null) goto L21;
        r26.setState(r72);
    L21:
        this.f4435c = Long.valueOf(r02);
        return;
    L16:
        r72 = f4432l;
        goto L17
    L12:
        if (r25 >= 5) goto L14;
        RunnableC0079d r73 = new RunnableC0079d(this, 9);
        this.f4436d = r73;
        postDelayed(r73, 50);
        goto L21
    L8:
        r24 = 0;
        goto L9
    }

    private static final void setRippleState$lambda$2(t r22) {
        F r02 = r22.f4433a;
        if (r02 == null) goto L6;
        r02.setState(f4432l);
    L6:
        r22.f4436d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(z.l r11, boolean r12, long r13, int r15, long r16, float r18, B5.a r19) {
        if (this.f4433a != null) goto L5;
    L6:
        F r14 = new F(r12);
        setBackground(r14);
        this.f4433a = r14;
        this.f4434b = Boolean.valueOf(r12);
    L7:
        F r9 = this.f4433a;
        kotlin.jvm.internal.l.d(r9);
        this.f4437e = (kotlin.jvm.internal.m) r19;
        Integer r17 = r9.f4366c;
        if (r17 != null) goto L11;
    L12:
        r9.f4366c = Integer.valueOf(r15);
        E.f4363a.a(r9, r15);
    L13:
        e(r13, r16, r18);
        if (r12 == false) goto L16;
        r9.setHotspot(C1243c.d(r11.f17130a), C1243c.e(r11.f17130a));
    L17:
        setRippleState(true);
        return;
    L16:
        r9.setHotspot(r9.getBounds().centerX(), r9.getBounds().centerY());
        goto L17
    L11:
        if (r17.intValue() == r15) goto L13;
    L5:
        if (Boolean.valueOf(r12).equals(this.f4434b) == true) goto L7;
        goto L6
    }

    public final void c() {
        this.f4437e = null;
        RunnableC0079d r02 = this.f4436d;
        if (r02 == null) goto L5;
        removeCallbacks(r02);
        RunnableC0079d r03 = this.f4436d;
        kotlin.jvm.internal.l.d(r03);
        r03.run();
    L9:
        F r04 = this.f4433a;
        if (r04 != null) goto L12;
        return;
    L12:
        r04.setVisible(false, false);
        unscheduleDrawable(r04);
        return;
    L5:
        F r05 = this.f4433a;
        if (r05 == null) goto L9;
        r05.setState(f4432l);
        goto L9
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long r52, long r7, float r9) {
        F r02 = this.f4433a;
        if (r02 != null) goto L6;
        return;
    L6:
        if (Build.VERSION.SDK_INT >= 28) goto L8;
        r9 = r9 * 2;
    L8:
        long r72 = C1292u.b(AbstractC0984a.s(r9, 1.0f), r7);
        C1292u r92 = r02.f4365b;
        if (r92 != null) goto L11;
        boolean r93 = false;
    L12:
        if (r93 == true) goto L14;
        r02.f4365b = new C1292u(r72);
        r02.setColor(ColorStateList.valueOf(M.D(r72)));
    L14:
        Rect r73 = new Rect(0, 0, D5.b.M(C1246f.d(r52)), D5.b.M(C1246f.b(r52)));
        setLeft(r73.left);
        setTop(r73.top);
        setRight(r73.right);
        setBottom(r73.bottom);
        r02.setBounds(r73);
        return;
    L11:
        r93 = C1292u.c(r92.f13072a, r72);
        goto L12
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B5.a, kotlin.jvm.internal.m] */
    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable r12) {
        ?? r13 = this.f4437e;
        if (r13 == 0) goto L6;
        r13.invoke();
        return;
    }

    @Override // android.view.View
    public final void onMeasure(int r12, int r22) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean r12, int r22, int r32, int r42, int r52) {
    }
}
