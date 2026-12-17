package Y1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import d4.AbstractC0984a;
import i1.AbstractC1185b;
import java.util.ArrayDeque;
import k1.AbstractC1247a;
import k1.AbstractC1248b;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import r.C1596e;

/* loaded from: classes.dex */
public final class q extends h {

    /* renamed from: o, reason: collision with root package name */
    public static final PorterDuff.Mode f7437o = null;

    /* renamed from: b, reason: collision with root package name */
    public o f7438b;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f7439c;

    /* renamed from: d, reason: collision with root package name */
    public ColorFilter f7440d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7441e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7442f;

    /* renamed from: l, reason: collision with root package name */
    public final float[] f7443l;

    /* renamed from: m, reason: collision with root package name */
    public final Matrix f7444m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f7445n;

    static {
        f7437o = PorterDuff.Mode.SRC_IN;
    }

    public q() {
        this.f7442f = true;
        this.f7443l = new float[9];
        this.f7444m = new Matrix();
        this.f7445n = new Rect();
        o r02 = new o();
        r02.f7428c = null;
        r02.f7429d = f7437o;
        r02.f7427b = new n();
        this.f7438b = r02;
    }

    public final PorterDuffColorFilter a(ColorStateList r32, PorterDuff.Mode r42) {
        if (r32 == null) goto L7;
        if (r42 != null) goto L6;
        return null;
    L6:
        return new PorterDuffColorFilter(r32.getColorForState(getState(), 0), r42);
    L7:
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        AbstractC1247a.b(r02);
        return false;
    L7:
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r19) {
        Drawable r22 = this.f7390a;
        if (r22 == null) goto L6;
        r22.draw(r19);
        return;
    L6:
        Rect r23 = this.f7445n;
        copyBounds(r23);
        if (r23.width() > 0) goto L9;
        return;
    L9:
        if (r23.height() <= 0) goto L64;
        ColorFilter r32 = this.f7440d;
        if (r32 != null) goto L14;
        r32 = this.f7439c;
    L14:
        Matrix r42 = this.f7444m;
        r19.getMatrix(r42);
        float[] r52 = this.f7443l;
        r42.getValues(r52);
        float r6 = Math.abs(r52[0]);
        float r7 = Math.abs(r52[4]);
        float r9 = Math.abs(r52[1]);
        float r53 = Math.abs(r52[3]);
        if (r9 == 0.0f) goto L17;
    L18:
        r6 = 1.0f;
        r7 = 1.0f;
    L19:
        int r54 = (int) (r23.width() * r6);
        int r55 = Math.min(2048, r54);
        int r62 = Math.min(2048, (int) (r23.height() * r7));
        if (r55 <= 0) goto L63;
        if (r62 <= 0) goto L65;
        int r72 = r19.save();
        r19.translate(r23.left, r23.top);
        if (isAutoMirrored() == true) goto L26;
    L28:
        r23.offsetTo(0, 0);
        o r92 = this.f7438b;
        Bitmap r10 = r92.f7431f;
        if (r10 != null) goto L31;
    L35:
        r92.f7431f = Bitmap.createBitmap(r55, r62, Bitmap.Config.ARGB_8888);
        r92.f7434k = true;
    L37:
        if (this.f7442f == true) goto L39;
        o r93 = this.f7438b;
        r93.f7431f.eraseColor(0);
        Canvas r15 = new Canvas(r93.f7431f);
        n r12 = r93.f7427b;
        r12.a(r12.g, n.f7412p, r15, r55, r62);
    L51:
        o r43 = this.f7438b;
        if (r43.f7427b.getRootAlpha() < 255) goto L57;
        if (r32 != null) goto L57;
        Paint r33 = null;
    L60:
        r19.drawBitmap(r43.f7431f, null, r23, r33);
        r19.restoreToCount(r72);
        return;
    L57:
        if (r43.f7435l != null) goto L59;
        Paint r56 = new Paint();
        r43.f7435l = r56;
        r56.setFilterBitmap(true);
    L59:
        r43.f7435l.setAlpha(r43.f7427b.getRootAlpha());
        r43.f7435l.setColorFilter(r32);
        r33 = r43.f7435l;
        goto L60
    L39:
        o r94 = this.f7438b;
        if (r94.f7434k == false) goto L42;
    L50:
        o r95 = this.f7438b;
        r95.f7431f.eraseColor(0);
        Canvas r152 = new Canvas(r95.f7431f);
        n r122 = r95.f7427b;
        r122.a(r122.g, n.f7412p, r152, r55, r62);
        o r57 = this.f7438b;
        r57.g = r57.f7428c;
        r57.f7432h = r57.f7429d;
        r57.f7433i = r57.f7427b.getRootAlpha();
        r57.j = r57.f7430e;
        r57.f7434k = false;
        goto L51
    L42:
        if (r94.g != r94.f7428c) goto L50;
        if (r94.f7432h != r94.f7429d) goto L50;
        if (r94.j != r94.f7430e) goto L50;
        if (r94.f7433i != r94.f7427b.getRootAlpha()) goto L50;
    L31:
        if (r55 != r10.getWidth()) goto L35;
        if (r62 != r92.f7431f.getHeight()) goto L35;
    L26:
        if (AbstractC1248b.a(this) != 1) goto L28;
        r19.translate(r23.width(), 0.0f);
        r19.scale(-1.0f, 1.0f);
        goto L28
    L65:
        return;
    L63:
        return;
    L17:
        if (r53 == 0.0f) goto L19;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getAlpha();
    L7:
        return this.f7438b.f7427b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getChangingConfigurations();
    L7:
        return super.getChangingConfigurations() | this.f7438b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return AbstractC1247a.c(r02);
    L7:
        return this.f7440d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f7390a != null) goto L5;
    L8:
        o r02 = this.f7438b;
        r02.f7426a = getChangingConfigurations();
        return this.f7438b;
    L5:
        if (Build.VERSION.SDK_INT < 24) goto L8;
        return new p(this.f7390a.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getIntrinsicHeight();
    L7:
        return (int) this.f7438b.f7427b.f7420i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.getIntrinsicWidth();
    L7:
        return (int) this.f7438b.f7427b.f7419h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable r02 = this.f7390a;
        if (r02 != null) goto L5;
        return -3;
    L5:
        return r02.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources r22, XmlPullParser r32, AttributeSet r42) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.inflate(r22, r32, r42);
        return;
    L6:
        inflate(r22, r32, r42, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.invalidateSelf();
        return;
    L6:
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.isAutoMirrored();
    L7:
        return this.f7438b.f7430e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.isStateful();
    L7:
        if (super.isStateful() == true) goto L21;
        o r03 = this.f7438b;
        if (r03 == null) goto L20;
        n r04 = r03.f7427b;
        if (r04.f7424n != null) goto L14;
        r04.f7424n = Boolean.valueOf(r04.g.a());
    L14:
        if (r04.f7424n.booleanValue() == true) goto L21;
        ColorStateList r05 = this.f7438b.f7428c;
        if (r05 == null) goto L20;
        if (r05.isStateful() == true) goto L21;
    L20:
        return false;
    L21:
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        r02.mutate();
        return this;
    L7:
        if (this.f7441e == false) goto L9;
    L20:
        return this;
    L9:
        if (super.mutate() != this) goto L20;
        o r12 = this.f7438b;
        o r03 = new o();
        r03.f7428c = null;
        r03.f7429d = f7437o;
        if (r12 == null) goto L19;
        r03.f7426a = r12.f7426a;
        n r22 = new n(r12.f7427b);
        r03.f7427b = r22;
        if (r12.f7427b.f7417e == null) goto L16;
        r22.f7417e = new Paint(r12.f7427b.f7417e);
    L16:
        if (r12.f7427b.f7416d == null) goto L18;
        n r23 = r03.f7427b;
        r23.f7416d = new Paint(r12.f7427b.f7416d);
    L18:
        r03.f7428c = r12.f7428c;
        r03.f7429d = r12.f7429d;
        r03.f7430e = r12.f7430e;
    L19:
        this.f7438b = r03;
        this.f7441e = true;
        goto L20
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setBounds(r22);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r6) {
        Drawable r02 = this.f7390a;
        if (r02 != null) goto L5;
        o r03 = this.f7438b;
        ColorStateList r12 = r03.f7428c;
        if (r12 == null) goto L11;
        PorterDuff.Mode r32 = r03.f7429d;
        if (r32 == null) goto L11;
        this.f7439c = a(r12, r32);
        invalidateSelf();
        boolean r13 = true;
    L12:
        n r33 = r03.f7427b;
        if (r33.f7424n != null) goto L16;
        r33.f7424n = Boolean.valueOf(r33.g.a());
    L16:
        if (r33.f7424n.booleanValue() == false) goto L21;
        boolean r62 = r03.f7427b.g.b(r6);
        r03.f7434k |= r62;
        if (r62 == false) goto L21;
        invalidateSelf();
        return true;
    L21:
        return r13;
    L11:
        r13 = false;
        goto L12
    L5:
        return r02.setState(r6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable r22, long r32) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.scheduleSelf(r22, r32);
        return;
    L6:
        super.scheduleSelf(r22, r32);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        r02.setAlpha(r22);
        return;
    L7:
        if (this.f7438b.f7427b.getRootAlpha() == r22) goto L10;
        this.f7438b.f7427b.setRootAlpha(r22);
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setAutoMirrored(r22);
        return;
    L6:
        this.f7438b.f7430e = r22;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.setColorFilter(r22);
        return;
    L6:
        this.f7440d = r22;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC0984a.S(r02, r22);
        return;
    L6:
        setTintList(ColorStateList.valueOf(r22));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList r32) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.h(r02, r32);
        return;
    L6:
        o r03 = this.f7438b;
        if (r03.f7428c == r32) goto L10;
        r03.f7428c = r32;
        this.f7439c = a(r32, r03.f7429d);
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode r32) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        AbstractC1247a.i(r02, r32);
        return;
    L6:
        o r03 = this.f7438b;
        if (r03.f7429d == r32) goto L10;
        r03.f7429d = r32;
        this.f7439c = a(r03.f7428c, r32);
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r22, boolean r32) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L7;
        return r02.setVisible(r22, r32);
    L7:
        return super.setVisible(r22, r32);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable r22) {
        Drawable r02 = this.f7390a;
        if (r02 == null) goto L6;
        r02.unscheduleSelf(r22);
        return;
    L6:
        super.unscheduleSelf(r22);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources r23, XmlPullParser r24, AttributeSet r25, Resources.Theme r26) {
        Drawable r52 = this.f7390a;
        if (r52 == null) goto L6;
        AbstractC1247a.d(r52, r23, r24, r25, r26);
        return;
    L6:
        o r53 = this.f7438b;
        r53.f7427b = new n();
        TypedArray r6 = AbstractC1185b.g(r23, r26, r25, a.f7369a);
        o r7 = this.f7438b;
        n r8 = r7.f7427b;
        if (AbstractC1185b.d(r24, "tintMode") == true) goto L9;
        int r9 = -1;
    L10:
        PorterDuff.Mode r12 = PorterDuff.Mode.SRC_IN;
        int r13 = 3;
        if (r9 == 3) goto L20;
        if (r9 == 5) goto L21;
        if (r9 == 9) goto L19;
        switch(r9) {
            case 14: goto L18;
            case 15: goto L17;
            case 16: goto L16;
            default: goto L21;
        };
    L16:
        r12 = PorterDuff.Mode.ADD;
        goto L21
    L17:
        r12 = PorterDuff.Mode.SCREEN;
        goto L21
    L18:
        r12 = PorterDuff.Mode.MULTIPLY;
        goto L21
    L19:
        r12 = PorterDuff.Mode.SRC_ATOP;
    L21:
        r7.f7429d = r12;
        ColorStateList r92 = AbstractC1185b.a(r6, r24, r26);
        if (r92 == null) goto L24;
        r7.f7428c = r92;
    L24:
        boolean r93 = r7.f7430e;
        if (AbstractC1185b.d(r24, "autoMirrored") == false) goto L28;
        r93 = r6.getBoolean(5, r93);
    L28:
        r7.f7430e = r93;
        float r72 = r8.j;
        if (AbstractC1185b.d(r24, "viewportWidth") == false) goto L32;
        r72 = r6.getFloat(7, r72);
    L32:
        r8.j = r72;
        float r73 = r8.f7421k;
        if (AbstractC1185b.d(r24, "viewportHeight") == false) goto L36;
        r73 = r6.getFloat(8, r73);
    L36:
        r8.f7421k = r73;
        if (r8.j <= 0.0f) goto L203;
        if (r73 <= 0.0f) goto L201;
        r8.f7419h = r6.getDimension(3, r8.f7419h);
        int r94 = 2;
        float r74 = r6.getDimension(2, r8.f7420i);
        r8.f7420i = r74;
        if (r8.f7419h <= 0.0f) goto L199;
        if (r74 <= 0.0f) goto L197;
        float r75 = r8.getAlpha();
        if (AbstractC1185b.d(r24, "alpha") == false) goto L48;
        r75 = r6.getFloat(4, r75);
    L48:
        r8.setAlpha(r75);
        boolean r76 = false;
        String r10 = r6.getString(0);
        if (r10 == null) goto L51;
        r8.f7423m = r10;
        r8.f7425o.put(r10, r8);
    L51:
        r6.recycle();
        r53.f7426a = getChangingConfigurations();
        int r62 = 1;
        r53.f7434k = true;
        o r82 = this.f7438b;
        n r102 = r82.f7427b;
        ArrayDeque r14 = new ArrayDeque();
        r14.push(r102.g);
        int r11 = r24.getEventType();
        int r15 = r24.getDepth() + 1;
        boolean r16 = true;
    L52:
        if (r11 == r62) goto L191;
        if (r24.getDepth() >= r15) goto L57;
        if (r11 == r13) goto L191;
    L57:
        if (r11 != r94) goto L185;
        String r112 = r24.getName();
        k r132 = (k) r14.peek();
        boolean r95 = "path".equals(r112);
        int r19 = r15;
        C1596e r152 = r102.f7425o;
        if (r95 == false) goto L134;
        j r63 = new j();
        r63.f7392e = 0.0f;
        r63.g = 1.0f;
        r63.f7394h = 1.0f;
        r63.f7395i = 0.0f;
        r63.j = 1.0f;
        r63.f7396k = 0.0f;
        Paint.Cap r113 = Paint.Cap.BUTT;
        r63.f7397l = r113;
        Paint.Join r96 = Paint.Join.MITER;
        r63.f7398m = r96;
        r63.f7399n = 4.0f;
        TypedArray r97 = AbstractC1185b.g(r23, r26, r25, a.f7371c);
        if (AbstractC1185b.d(r24, "pathData") == true) goto L63;
        n r20 = r102;
    L130:
        r97.recycle();
        r132.f7401b.add(r63);
        if (r63.getPathName() == null) goto L133;
        r152.put(r63.getPathName(), r63);
    L133:
        r82.f7426a = r82.f7426a;
        boolean r98 = false;
        int r114 = 1;
        r16 = false;
    L184:
        int r103 = r114;
        int r77 = 3;
    L190:
        r11 = r24.next();
        r13 = r77;
        r76 = r98;
        r62 = r103;
        r15 = r19;
        r102 = r20;
        r94 = 2;
        goto L52
    L63:
        r20 = r102;
        String r104 = r97.getString(0);
        if (r104 == null) goto L66;
        r63.f7410b = r104;
    L66:
        String r122 = r97.getString(2);
        if (r122 == null) goto L69;
        r63.f7409a = v0.c.D(r122);
    L69:
        r63.f7393f = AbstractC1185b.b(r97, r24, r26, "fillColor", 1);
        float r105 = r63.f7394h;
        if (AbstractC1185b.d(r24, "fillAlpha") == false) goto L73;
        r105 = r97.getFloat(12, r105);
    L73:
        r63.f7394h = r105;
        if (AbstractC1185b.d(r24, "strokeLineCap") == true) goto L76;
        int r106 = -1;
    L77:
        Paint.Cap r123 = r63.f7397l;
        if (r106 == 0) goto L87;
        if (r106 != 1) goto L82;
        r113 = Paint.Cap.ROUND;
        goto L87
    L82:
        if (r106 == 2) goto L84;
        r113 = r123;
        goto L87
    L84:
        r113 = Paint.Cap.SQUARE;
    L87:
        r63.f7397l = r113;
        if (AbstractC1185b.d(r24, "strokeLineJoin") == true) goto L90;
        int r124 = -1;
    L91:
        Paint.Join r107 = r63.f7398m;
        if (r124 != 0) goto L94;
        r107 = r96;
    L101:
        r63.f7398m = r107;
        float r108 = r63.f7399n;
        if (AbstractC1185b.d(r24, "strokeMiterLimit") == false) goto L105;
        r108 = r97.getFloat(10, r108);
    L105:
        r63.f7399n = r108;
        r63.f7391d = AbstractC1185b.b(r97, r24, r26, "strokeColor", 3);
        float r109 = r63.g;
        if (AbstractC1185b.d(r24, "strokeAlpha") == false) goto L109;
        r109 = r97.getFloat(11, r109);
    L109:
        r63.g = r109;
        float r1010 = r63.f7392e;
        if (AbstractC1185b.d(r24, "strokeWidth") == false) goto L113;
        r1010 = r97.getFloat(4, r1010);
    L113:
        r63.f7392e = r1010;
        float r1011 = r63.j;
        if (AbstractC1185b.d(r24, "trimPathEnd") == false) goto L117;
        r1011 = r97.getFloat(6, r1011);
    L117:
        r63.j = r1011;
        float r1012 = r63.f7396k;
        if (AbstractC1185b.d(r24, "trimPathOffset") == false) goto L121;
        r1012 = r97.getFloat(7, r1012);
    L121:
        r63.f7396k = r1012;
        float r1013 = r63.f7395i;
        if (AbstractC1185b.d(r24, "trimPathStart") == false) goto L125;
        r1013 = r97.getFloat(5, r1013);
    L125:
        r63.f7395i = r1013;
        int r1014 = r63.f7411c;
        if (AbstractC1185b.d(r24, "fillType") == false) goto L129;
        r1014 = r97.getInt(13, r1014);
    L129:
        r63.f7411c = r1014;
        goto L130
    L94:
        if (r124 != 1) goto L96;
        r107 = Paint.Join.ROUND;
        goto L101
    L96:
        if (r124 != 2) goto L101;
        r107 = Paint.Join.BEVEL;
        goto L101
    L90:
        r124 = r97.getInt(9, -1);
        goto L91
    L76:
        r106 = r97.getInt(8, -1);
        goto L77
    L134:
        r20 = r102;
        if ("clip-path".equals(r112) == false) goto L156;
        i r64 = new i();
        if (AbstractC1185b.d(r24, "pathData") == false) goto L150;
        TypedArray r99 = AbstractC1185b.g(r23, r26, r25, a.f7372d);
        String r125 = r99.getString(0);
        if (r125 == null) goto L142;
        r64.f7410b = r125;
    L142:
        String r126 = r99.getString(1);
        if (r126 == null) goto L146;
        r64.f7409a = v0.c.D(r126);
    L146:
        if (AbstractC1185b.d(r24, "fillType") == true) goto L148;
        int r127 = 0;
    L149:
        r64.f7411c = r127;
        r99.recycle();
        goto L150
    L148:
        r127 = r99.getInt(2, 0);
    L150:
        r132.f7401b.add(r64);
        if (r64.getPathName() == null) goto L153;
        r152.put(r64.getPathName(), r64);
    L153:
        r82.f7426a = r82.f7426a;
    L154:
        r98 = false;
        r114 = 1;
        goto L184
    L156:
        if ("group".equals(r112) == false) goto L154;
        k r65 = new k();
        TypedArray r78 = AbstractC1185b.g(r23, r26, r25, a.f7370b);
        float r910 = r65.f7402c;
        if (AbstractC1185b.d(r24, "rotation") == false) goto L161;
        r910 = r78.getFloat(5, r910);
    L161:
        r65.f7402c = r910;
        r114 = 1;
        r65.f7403d = r78.getFloat(1, r65.f7403d);
        r65.f7404e = r78.getFloat(2, r65.f7404e);
        float r911 = r65.f7405f;
        if (AbstractC1185b.d(r24, "scaleX") == false) goto L165;
        r911 = r78.getFloat(3, r911);
    L165:
        r65.f7405f = r911;
        float r912 = r65.g;
        if (AbstractC1185b.d(r24, "scaleY") == false) goto L169;
        r912 = r78.getFloat(4, r912);
    L169:
        r65.g = r912;
        float r913 = r65.f7406h;
        if (AbstractC1185b.d(r24, "translateX") == false) goto L173;
        r913 = r78.getFloat(6, r913);
    L173:
        r65.f7406h = r913;
        float r914 = r65.f7407i;
        if (AbstractC1185b.d(r24, "translateY") == false) goto L177;
        r914 = r78.getFloat(7, r914);
    L177:
        r65.f7407i = r914;
        r98 = false;
        String r1015 = r78.getString(0);
        if (r1015 == null) goto L180;
        r65.f7408k = r1015;
    L180:
        r65.c();
        r78.recycle();
        r132.f7401b.add(r65);
        r14.push(r65);
        if (r65.getGroupName() == null) goto L183;
        r152.put(r65.getGroupName(), r65);
    L183:
        r82.f7426a = r82.f7426a;
        goto L184
    L185:
        r98 = r76;
        r20 = r102;
        r77 = r13;
        r19 = r15;
        r103 = 1;
        if (r11 != r77) goto L190;
        if ("group".equals(r24.getName()) == false) goto L190;
        r14.pop();
    L191:
        if (r16 == true) goto L195;
        this.f7439c = a(r53.f7428c, r53.f7429d);
        return;
    L195:
        throw new XmlPullParserException("no path defined");
    L197:
        throw new XmlPullParserException(r6.getPositionDescription() + "<vector> tag requires height > 0");
    L199:
        throw new XmlPullParserException(r6.getPositionDescription() + "<vector> tag requires width > 0");
    L201:
        throw new XmlPullParserException(r6.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    L203:
        throw new XmlPullParserException(r6.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
    L20:
        r12 = PorterDuff.Mode.SRC_OVER;
        goto L21
    L9:
        r9 = r6.getInt(6, -1);
        goto L10
    }

    public q(o r22) {
        this.f7442f = true;
        this.f7443l = new float[9];
        this.f7444m = new Matrix();
        this.f7445n = new Rect();
        this.f7438b = r22;
        this.f7439c = a(r22.f7428c, r22.f7429d);
    }
}
