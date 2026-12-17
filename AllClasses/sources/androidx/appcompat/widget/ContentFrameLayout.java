package androidx.appcompat.widget;

import C.y;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import i.LayoutInflaterFactory2C1170s;
import n.l;
import o.C1440e;
import o.C1448i;
import o.InterfaceC1457m0;
import o.InterfaceC1459n0;
import o.r1;
import r1.V;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public TypedValue f8824a;

    /* renamed from: b, reason: collision with root package name */
    public TypedValue f8825b;

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f8826c;

    /* renamed from: d, reason: collision with root package name */
    public TypedValue f8827d;

    /* renamed from: e, reason: collision with root package name */
    public TypedValue f8828e;

    /* renamed from: f, reason: collision with root package name */
    public TypedValue f8829f;

    /* renamed from: l, reason: collision with root package name */
    public final Rect f8830l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1457m0 f8831m;

    public ContentFrameLayout(Context r22, AttributeSet r32) {
        super(r22, r32, 0);
        this.f8830l = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f8828e != null) goto L6;
        this.f8828e = new TypedValue();
    L6:
        return this.f8828e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f8829f != null) goto L6;
        this.f8829f = new TypedValue();
    L6:
        return this.f8829f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f8826c != null) goto L6;
        this.f8826c = new TypedValue();
    L6:
        return this.f8826c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f8827d != null) goto L6;
        this.f8827d = new TypedValue();
    L6:
        return this.f8827d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f8824a != null) goto L6;
        this.f8824a = new TypedValue();
    L6:
        return this.f8824a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f8825b != null) goto L6;
        this.f8825b = new TypedValue();
    L6:
        return this.f8825b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC1457m0 r02 = this.f8831m;
        if (r02 == null) goto L6;
        r02.getClass();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC1457m0 r02 = this.f8831m;
        if (r02 == null) goto L31;
        LayoutInflaterFactory2C1170s r03 = (LayoutInflaterFactory2C1170s) ((y) r02).f877b;
        InterfaceC1459n0 r12 = r03.f12440o;
        if (r12 == null) goto L16;
        ActionBarOverlayLayout r13 = (ActionBarOverlayLayout) r12;
        r13.k();
        ActionMenuView r14 = ((r1) r13.f8792e).f13903a.f8893a;
        if (r14 == null) goto L16;
        C1448i r15 = r14.f8818y;
        if (r15 == null) goto L16;
        r15.c();
        C1440e r16 = r15.f13839y;
        if (r16 == null) goto L16;
        if (r16.b() == false) goto L16;
        r16.f13591i.dismiss();
    L16:
        if (r03.f12445t == null) goto L21;
        r03.f12436f.getDecorView().removeCallbacks(r03.f12446u);
        if (r03.f12445t.isShowing() == true) goto L29;
    L20:
        r03.f12445t = null;
        goto L21
    L29:
        r03.f12445t.dismiss();     // Catch: IllegalArgumentException -> L28
    L21:
        V r17 = r03.f12447v;
        if (r17 == null) goto L24;
        r17.b();
    L24:
        l r04 = r03.q(0).f12395h;
        if (r04 == null) goto L32;
        r04.c(true);
        return;
    L32:
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r17, int r18) {
        DisplayMetrics r12 = getContext().getResources().getDisplayMetrics();
        boolean r42 = true;
        if (r12.widthPixels >= r12.heightPixels) goto L5;
        boolean r22 = true;
    L6:
        int r32 = View.MeasureSpec.getMode(r17);
        int r6 = View.MeasureSpec.getMode(r18);
        Rect r7 = this.f8830l;
        if (r32 != Integer.MIN_VALUE) goto L22;
        if (r22 == false) goto L10;
        TypedValue r122 = this.f8827d;
    L11:
        if (r122 == null) goto L22;
        int r13 = r122.type;
        if (r13 == 0) goto L22;
        if (r13 != 5) goto L17;
        float r123 = r122.getDimension(r12);
    L16:
        int r124 = (int) r123;
    L20:
        if (r124 <= 0) goto L22;
        int r125 = View.MeasureSpec.makeMeasureSpec(Math.min(r124 - (r7.left + r7.right), View.MeasureSpec.getSize(r17)), 1073741824);
        boolean r132 = true;
    L23:
        if (r6 != Integer.MIN_VALUE) goto L38;
        if (r22 == false) goto L26;
        TypedValue r62 = this.f8828e;
    L27:
        if (r62 == null) goto L38;
        int r14 = r62.type;
        if (r14 == 0) goto L38;
        if (r14 != 5) goto L33;
        float r63 = r62.getDimension(r12);
    L32:
        int r64 = (int) r63;
    L36:
        if (r64 <= 0) goto L38;
        int r65 = View.MeasureSpec.makeMeasureSpec(Math.min(r64 - (r7.top + r7.bottom), View.MeasureSpec.getSize(r18)), 1073741824);
    L39:
        super.onMeasure(r125, r65);
        int r126 = getMeasuredWidth();
        int r142 = View.MeasureSpec.makeMeasureSpec(r126, 1073741824);
        if (r132 == true) goto L58;
        if (r32 != Integer.MIN_VALUE) goto L58;
        if (r22 == false) goto L44;
        TypedValue r23 = this.f8825b;
    L45:
        if (r23 == null) goto L58;
        int r33 = r23.type;
        if (r33 == 0) goto L58;
        if (r33 != 5) goto L51;
        float r15 = r23.getDimension(r12);
    L50:
        int r16 = (int) r15;
    L54:
        if (r16 <= 0) goto L56;
        r16 = r16 - (r7.left + r7.right);
    L56:
        if (r126 >= r16) goto L58;
        r142 = View.MeasureSpec.makeMeasureSpec(r16, 1073741824);
    L59:
        if (r42 == false) goto L62;
        super.onMeasure(r142, r65);
        return;
    L62:
        return;
    L51:
        if (r33 != 6) goto L53;
        int r19 = r12.widthPixels;
        r15 = r23.getFraction(r19, r19);
        goto L50
    L53:
        r16 = 0;
        goto L54
    L44:
        r23 = this.f8824a;
    L58:
        r42 = false;
        goto L59
    L33:
        if (r14 != 6) goto L35;
        int r143 = r12.heightPixels;
        r63 = r62.getFraction(r143, r143);
        goto L32
    L35:
        r64 = 0;
        goto L36
    L26:
        r62 = this.f8829f;
    L38:
        r65 = r18;
        goto L39
    L17:
        if (r13 != 6) goto L19;
        int r133 = r12.widthPixels;
        r123 = r122.getFraction(r133, r133);
        goto L16
    L19:
        r124 = 0;
        goto L20
    L10:
        r122 = this.f8826c;
    L22:
        r125 = r17;
        r132 = false;
        goto L23
    L5:
        r22 = false;
        goto L6
    }

    public void setAttachListener(InterfaceC1457m0 r12) {
        this.f8831m = r12;
    }
}
