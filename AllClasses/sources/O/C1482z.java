package o;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import h.AbstractC1133a;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k1.AbstractC1254h;
import k1.InterfaceC1253g;
import l0.C1278f;

/* renamed from: o.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1482z {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f13984d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13985a;

    /* renamed from: b, reason: collision with root package name */
    public final View f13986b;

    /* renamed from: c, reason: collision with root package name */
    public Object f13987c;

    static {
        f13984d = new int[]{R.attr.indeterminateDrawable, R.attr.progressDrawable};
    }

    public C1482z(AbsSeekBar r22) {
        this.f13985a = 0;
        this.f13986b = r22;
    }

    public KeyListener a(KeyListener r22) {
        if ((r22 instanceof NumberKeyListener) == true) goto L14;
        ((I.v) ((C.y) this.f13987c).f877b).getClass();
        if ((r22 instanceof K1.e) == true) goto L16;
        if (r22 != null) goto L10;
        return null;
    L10:
        if ((r22 instanceof NumberKeyListener) == false) goto L13;
        return r22;
    L13:
        return new K1.e(r22);
    L16:
        return r22;
    L14:
        return r22;
    }

    public void b(AttributeSet r9, int r10) {
        switch(this.f13985a) {
            case 0: goto L15;
            default: goto L4;
        };
    L4:
        TypedArray r92 = ((EditText) this.f13986b).getContext().obtainStyledAttributes(r9, AbstractC1133a.f12212i, r10, 0);
        boolean r12 = true;
        if (r92.hasValue(14) == false) goto L11;
        r12 = r92.getBoolean(14, true);     // Catch: Throwable -> L9
    L11:
        r92.recycle();
        d(r12);
        return;
    L9:
        th = move-exception;
        r92.recycle();
        throw th;
    L15:
        AbsSeekBar r02 = (AbsSeekBar) this.f13986b;
        C1278f r93 = C1278f.A(r02.getContext(), r9, f13984d, r10);
        Drawable r13 = r93.u(0);
        if (r13 != null) goto L18;
    L25:
        Drawable r14 = r93.u(1);
        if (r14 == null) goto L28;
        r02.setProgressDrawable(e(r14, false));
    L28:
        r93.G();
        return;
    L18:
        if ((r13 instanceof AnimationDrawable) == false) goto L24;
        AnimationDrawable r15 = (AnimationDrawable) r13;
        int r32 = r15.getNumberOfFrames();
        AnimationDrawable r42 = new AnimationDrawable();
        r42.setOneShot(r15.isOneShot());
        int r52 = 0;
    L21:
        if (r52 >= r32) goto L23;
        Drawable r7 = e(r15.getFrame(r52), true);
        r7.setLevel(10000);
        r42.addFrame(r7, r15.getDuration(r52));
        r52 = r52 + 1;
        goto L21
    L23:
        r42.setLevel(10000);
        r13 = r42;
    L24:
        r02.setIndeterminateDrawable(r13);
        goto L25
    }

    public K1.b c(InputConnection r32, EditorInfo r42) {
        C.y r02 = (C.y) this.f13987c;
        if (r32 != null) goto L5;
        r02.getClass();
        r32 = null;
    L10:
        return (K1.b) r32;
    L5:
        I.v r03 = (I.v) r02.f877b;
        r03.getClass();
        if ((r32 instanceof K1.b) == true) goto L10;
        r32 = new K1.b((EditText) r03.f2902b, r32, r42);
        goto L10
    }

    public void d(boolean r6) {
        K1.i r02 = (K1.i) ((I.v) ((C.y) this.f13987c).f877b).f2903c;
        if (r02.f3448c != r6) goto L5;
        return;
    L5:
        if (r02.f3447b == null) goto L12;
        I1.j r12 = I1.j.a();
        K1.h r22 = r02.f3447b;
        r12.getClass();
        T3.A.q(r22, "initCallback cannot be null");
        ReentrantReadWriteLock r32 = r12.f2945a;
        r32.writeLock().lock();
        r12.f2946b.remove(r22);     // Catch: Throwable -> L9
        r32.writeLock().unlock();
    L9:
        th = move-exception;
        r32.writeLock().unlock();
        throw th;
    L12:
        r02.f3448c = r6;
        if (r6 == false) goto L19;
        int r62 = I1.j.a().b();
        K1.i.a(r02.f3446a, r62);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable e(Drawable r8, boolean r9) {
        if ((r8 instanceof InterfaceC1253g) == false) goto L6;
        ((AbstractC1254h) ((InterfaceC1253g) r8)).getClass();
    L30:
        return r8;
    L6:
        if ((r8 instanceof LayerDrawable) == false) goto L22;
        LayerDrawable r82 = (LayerDrawable) r8;
        int r92 = r82.getNumberOfLayers();
        Drawable[] r12 = new Drawable[r92];
        int r22 = 0;
        int r32 = 0;
    L8:
        if (r32 >= r92) goto L17;
        int r42 = r82.getId(r32);
        Drawable r52 = r82.getDrawable(r32);
        if (r42 != 16908301) goto L12;
    L15:
        boolean r43 = true;
    L16:
        r12[r32] = e(r52, r43);
        r32 = r32 + 1;
        goto L8
    L12:
        if (r42 == 16908303) goto L15;
        r43 = false;
        goto L16
    L17:
        LayerDrawable r33 = new LayerDrawable(r12);
    L18:
        if (r22 >= r92) goto L20;
        r33.setId(r22, r82.getId(r22));
        r33.setLayerGravity(r22, r82.getLayerGravity(r22));
        r33.setLayerWidth(r22, r82.getLayerWidth(r22));
        r33.setLayerHeight(r22, r82.getLayerHeight(r22));
        r33.setLayerInsetLeft(r22, r82.getLayerInsetLeft(r22));
        r33.setLayerInsetRight(r22, r82.getLayerInsetRight(r22));
        r33.setLayerInsetTop(r22, r82.getLayerInsetTop(r22));
        r33.setLayerInsetBottom(r22, r82.getLayerInsetBottom(r22));
        r33.setLayerInsetStart(r22, r82.getLayerInsetStart(r22));
        r33.setLayerInsetEnd(r22, r82.getLayerInsetEnd(r22));
        r22 = r22 + 1;
        goto L18
    L20:
        return r33;
    L22:
        if ((r8 instanceof BitmapDrawable) == false) goto L30;
        BitmapDrawable r83 = (BitmapDrawable) r8;
        Bitmap r13 = r83.getBitmap();
        if (((Bitmap) this.f13987c) != null) goto L26;
        this.f13987c = r13;
    L26:
        ShapeDrawable r23 = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
        r23.getPaint().setShader(new BitmapShader(r13, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
        r23.getPaint().setColorFilter(r83.getPaint().getColorFilter());
        if (r9 == true) goto L29;
        return r23;
    L29:
        return new ClipDrawable(r23, 3, 1);
    }

    public C1482z(EditText r22) {
        this.f13985a = 1;
        this.f13986b = r22;
        this.f13987c = new C.y(r22);
    }
}
