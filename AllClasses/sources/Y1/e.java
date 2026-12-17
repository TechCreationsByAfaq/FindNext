package Y1;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import d4.AbstractC0984a;
import i1.AbstractC1185b;
import i1.AbstractC1192i;
import i1.AbstractC1196m;
import java.io.IOException;
import java.util.ArrayList;
import k1.AbstractC1247a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import r.C1596e;

/* loaded from: classes.dex */
public final class e extends h implements Animatable {

    /* renamed from: b, reason: collision with root package name */
    public final c f7385b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f7386c;

    /* renamed from: d, reason: collision with root package name */
    public final b f7387d;

    public e(Context r22) {
        this.f7387d = new b(this);
        this.f7386c = r22;
        this.f7385b = new c();
    }

    @Override // Y1.h, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.a(r02, r22);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable r02 = this.f7390a;
        if (r02 != null) goto L5;
        return false;
    L5:
        return AbstractC1247a.b(r02);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r32) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.draw(r32);
        return;
    L6:
        c r03 = this.f7385b;
        r03.f7380a.draw(r32);
        if (r03.f7381b.isStarted() == false) goto L10;
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getAlpha();
    L7:
        return this.f7385b.f7380a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable r02 = this.f7390a;
        if (r02 != null) goto L5;
        int r03 = super.getChangingConfigurations();
        this.f7385b.getClass();
        return r03;
    L5:
        return r02.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return AbstractC1247a.c(r02);
    L7:
        return this.f7385b.f7380a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f7390a != null) goto L5;
        return null;
    L5:
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        return null;
    L7:
        return new d(this.f7390a.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getIntrinsicHeight();
    L7:
        return this.f7385b.f7380a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getIntrinsicWidth();
    L7:
        return this.f7385b.f7380a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getOpacity();
    L7:
        return this.f7385b.f7380a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources r22, XmlPullParser r23, AttributeSet r24, Resources.Theme r25) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.d(r02, r22, r23, r24, r25);
        return;
    L6:
        int r03 = r23.getEventType();
        int r6 = r23.getDepth() + 1;
    L7:
        c r8 = this.f7385b;
        if (r03 == 1) goto L75;
        if (r23.getDepth() >= r6) goto L14;
        if (r03 == 3) goto L75;
    L14:
        if (r03 != 2) goto L73;
        String r04 = r23.getName();
        if ("animated-vector".equals(r04) == false) goto L43;
        TypedArray r10 = AbstractC1185b.g(r22, r25, r24, a.f7373e);
        int r05 = r10.getResourceId(0, 0);
        if (r05 == 0) goto L42;
        PorterDuff.Mode r14 = q.f7437o;
        if (Build.VERSION.SDK_INT < 24) goto L81;
        q r9 = new q();
        ThreadLocal r11 = AbstractC1196m.f12518a;
        r9.f7390a = AbstractC1192i.a(r22, r05, r25);
        new p(r9.f7390a.getConstantState());
    L38:
        r9.f7442f = false;
        r9.setCallback(this.f7387d);
        q r06 = r8.f7380a;
        if (r06 == null) goto L41;
        r06.setCallback(null);
    L41:
        r8.f7380a = r9;
        goto L42
    L81:
        XmlResourceParser r07 = r22.getXml(r05);     // Catch: IOException -> L31 XmlPullParserException -> L33
        AttributeSet r112 = Xml.asAttributeSet(r07);     // Catch: IOException -> L31 XmlPullParserException -> L33
    L23:
        int r12 = r07.next();     // Catch: IOException -> L31 XmlPullParserException -> L33
        if (r12 == 2) goto L27;
        if (r12 != 1) goto L23;
    L27:
        if (r12 != 2) goto L30;
        r9 = new q();     // Catch: IOException -> L31 XmlPullParserException -> L33
        r9.inflate(r22, r07, r112, r25);     // Catch: IOException -> L31 XmlPullParserException -> L33
        goto L38
    L30:
        throw new XmlPullParserException("No start tag found");     // Catch: IOException -> L31 XmlPullParserException -> L33
    L31:
        e = move-exception;
        Log.e("VectorDrawableCompat", "parser error", e);
    L37:
        r9 = null;
    L33:
        e = move-exception;
        Log.e("VectorDrawableCompat", "parser error", e);
    L42:
        r10.recycle();
        goto L73
    L43:
        XmlResourceParser r122 = null;
        if ("target".equals(r04) == false) goto L73;
        TypedArray r08 = r22.obtainAttributes(r24, a.f7374f);
        String r92 = r08.getString(0);
        int r102 = r08.getResourceId(1, 0);
        if (r102 == 0) goto L72;
        Context r142 = this.f7386c;
        if (r142 == null) goto L70;
        if (Build.VERSION.SDK_INT < 24) goto L52;
        Animator r103 = AnimatorInflater.loadAnimator(r142, r102);
    L55:
        r103.setTarget(r8.f7380a.f7438b.f7427b.f7425o.get(r92));
        if (r8.f7382c != null) goto L58;
        r8.f7382c = new ArrayList();
        r8.f7383d = new C1596e(0);
    L58:
        r8.f7382c.add(r103);
        r8.f7383d.put(r103, r92);
        goto L72
    L52:
        Resources r15 = r142.getResources();
        Resources.Theme r16 = r142.getTheme();
        r122 = r15.getAnimation(r102);     // Catch: Throwable -> L59 IOException -> L61 XmlPullParserException -> L64
        r103 = a.a(r142, r15, r16, r122, Xml.asAttributeSet(r122), null, 0);     // Catch: Throwable -> L59 IOException -> L61 XmlPullParserException -> L64
        r122.close();
        goto L55
    L59:
        th = move-exception;
        if (r122 == null) goto L69;
        r122.close();
    L69:
        throw th;
    L61:
        e = move-exception;
        Resources.NotFoundException r26 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(r102));     // Catch: Throwable -> L59
        r26.initCause(e);     // Catch: Throwable -> L59
        throw r26;     // Catch: Throwable -> L59
    L64:
        e = move-exception;
        Resources.NotFoundException r27 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(r102));     // Catch: Throwable -> L59
        r27.initCause(e);     // Catch: Throwable -> L59
        throw r27;     // Catch: Throwable -> L59
    L70:
        r08.recycle();
        throw new IllegalStateException("Context can't be null when inflating animators");
    L72:
        r08.recycle();
    L73:
        r03 = r23.next();
    L75:
        if (r8.f7381b != null) goto L77;
        r8.f7381b = new AnimatorSet();
    L77:
        r8.f7381b.playTogether(r8.f7382c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.isAutoMirrored();
    L7:
        return this.f7385b.f7380a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return ((AnimatedVectorDrawable) r02).isRunning();
    L7:
        return this.f7385b.f7381b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.isStateful();
    L7:
        return this.f7385b.f7380a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L5;
        r02.mutate();
    L5:
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setBounds(r22);
        return;
    L6:
        this.f7385b.f7380a.setBounds(r22);
    }

    @Override // Y1.h, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.setLevel(r22);
    L7:
        return this.f7385b.f7380a.setLevel(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.setState(r22);
    L7:
        return this.f7385b.f7380a.setState(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setAlpha(r22);
        return;
    L6:
        this.f7385b.f7380a.setAlpha(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setAutoMirrored(r22);
        return;
    L6:
        this.f7385b.f7380a.setAutoMirrored(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setColorFilter(r22);
        return;
    L6:
        this.f7385b.f7380a.setColorFilter(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC0984a.S(r02, r22);
        return;
    L6:
        this.f7385b.f7380a.setTint(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.h(r02, r22);
        return;
    L6:
        this.f7385b.f7380a.setTintList(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.i(r02, r22);
        return;
    L6:
        this.f7385b.f7380a.setTintMode(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r22, boolean r32) {
        Drawable r02 = this.f7390a;
        if (r02 != null) goto L5;
        this.f7385b.f7380a.setVisible(r22, r32);
        return super.setVisible(r22, r32);
    L5:
        return r02.setVisible(r22, r32);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        ((AnimatedVectorDrawable) r02).start();
        return;
    L6:
        c r03 = this.f7385b;
        if (r03.f7381b.isStarted() == false) goto L9;
        return;
    L9:
        r03.f7381b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        ((AnimatedVectorDrawable) r02).stop();
        return;
    L6:
        this.f7385b.f7381b.end();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources r22, XmlPullParser r32, AttributeSet r42) {
        inflate(r22, r32, r42, null);
    }
}
