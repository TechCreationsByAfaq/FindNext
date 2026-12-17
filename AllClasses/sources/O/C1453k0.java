package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: o.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1453k0 {

    /* renamed from: l, reason: collision with root package name */
    public static final RectF f13848l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f13849m = null;

    /* renamed from: a, reason: collision with root package name */
    public int f13850a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13851b;

    /* renamed from: c, reason: collision with root package name */
    public float f13852c;

    /* renamed from: d, reason: collision with root package name */
    public float f13853d;

    /* renamed from: e, reason: collision with root package name */
    public float f13854e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f13855f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public TextPaint f13856h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f13857i;
    public final Context j;

    /* renamed from: k, reason: collision with root package name */
    public final C1447h0 f13858k;

    static {
        f13848l = new RectF();
        f13849m = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public C1453k0(TextView r32) {
        this.f13850a = 0;
        this.f13851b = false;
        this.f13852c = -1.0f;
        this.f13853d = -1.0f;
        this.f13854e = -1.0f;
        this.f13855f = new int[0];
        this.g = false;
        this.f13857i = r32;
        this.j = r32.getContext();
        if (Build.VERSION.SDK_INT < 29) goto L5;
        this.f13858k = new C1449i0();
        return;
    L5:
        this.f13858k = new C1447h0();
    }

    public static int[] b(int[] r6) {
        int r02 = r6.length;
        if (r02 != 0) goto L5;
        return r6;
    L5:
        Arrays.sort(r6);
        ArrayList r12 = new ArrayList();
        int r22 = 0;
        int r32 = 0;
    L6:
        if (r32 >= r02) goto L14;
        int r42 = r6[r32];
        if (r42 <= 0) goto L12;
        if (Collections.binarySearch(r12, Integer.valueOf(r42)) >= 0) goto L12;
        r12.add(Integer.valueOf(r42));
    L12:
        r32 = r32 + 1;
        goto L6
    L14:
        if (r02 != r12.size()) goto L16;
        return r6;
    L16:
        int r62 = r12.size();
        int[] r03 = new int[r62];
    L17:
        if (r22 >= r62) goto L19;
        r03[r22] = ((Integer) r12.get(r22)).intValue();
        r22 = r22 + 1;
        goto L17
    L19:
        return r03;
    }

    public static Method d(String r32) {
        ConcurrentHashMap r02 = f13849m;     // Catch: Exception -> L8
        Method r12 = (Method) r02.get(r32);     // Catch: Exception -> L8
        if (r12 != null) goto L10;
        r12 = TextView.class.getDeclaredMethod(r32, new Class[0]);     // Catch: Exception -> L8
        if (r12 == null) goto L10;
        r12.setAccessible(true);     // Catch: Exception -> L8
        r02.put(r32, r12);     // Catch: Exception -> L8
    L10:
        return r12;
    L8:
        e = move-exception;
        Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + r32 + "() method", e);
        return null;
    }

    public static Object e(Object r22, String r32, Object r42) {
    L13:
        return d(r32).invoke(r22, new Object[0]);
    L6:
        e = move-exception;
        Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + r32 + "() method", e);
        return r42;
    L4:
        th = move-exception;
        throw th;
    }

    public final void a() {
        if (f() == true) goto L6;
        return;
    L6:
        if (this.f13851b == true) goto L8;
    L32:
        this.f13851b = true;
        return;
    L8:
        if (this.f13857i.getMeasuredHeight() > 0) goto L10;
        return;
    L10:
        if (this.f13857i.getMeasuredWidth() > 0) goto L13;
        return;
    L13:
        if (this.f13858k.b(this.f13857i) == false) goto L15;
        int r02 = 1048576;
    L16:
        int r12 = (this.f13857i.getHeight() - this.f13857i.getCompoundPaddingBottom()) - this.f13857i.getCompoundPaddingTop();
        if (r02 <= 0) goto L36;
        if (r12 <= 0) goto L38;
        RectF r22 = f13848l;
        monitor-enter(r22);
        r22.setEmpty();     // Catch: Throwable -> L25
        r22.right = r02;     // Catch: Throwable -> L25
        r22.bottom = r12;     // Catch: Throwable -> L25
        float r03 = c(r22);     // Catch: Throwable -> L25
        if (r03 == this.f13857i.getTextSize()) goto L27;
        g(0, r03);     // Catch: Throwable -> L25
    L27:
        monitor-exit(r22);     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L38:
        return;
    L36:
        return;
    L15:
        r02 = (this.f13857i.getMeasuredWidth() - this.f13857i.getTotalPaddingLeft()) - this.f13857i.getTotalPaddingRight();
        goto L16
    }

    public final int c(RectF r19) {
        int r22 = this.f13855f.length;
        if (r22 == 0) goto L29;
        int r23 = r22 - 1;
        int r52 = 0;
        int r42 = 1;
    L5:
        if (r42 > r23) goto L27;
        int r53 = (r42 + r23) / 2;
        int r6 = this.f13855f[r53];
        TextView r7 = this.f13857i;
        CharSequence r8 = r7.getText();
        TransformationMethod r9 = r7.getTransformationMethod();
        if (r9 == null) goto L11;
        CharSequence r92 = r9.getTransformation(r8, r7);
        if (r92 == null) goto L11;
        r8 = r92;
    L11:
        int r93 = AbstractC1441e0.b(r7);
        TextPaint r10 = this.f13856h;
        if (r10 != null) goto L14;
        this.f13856h = new TextPaint();
    L15:
        this.f13856h.set(r7.getPaint());
        this.f13856h.setTextSize(r6);
        CharSequence r102 = r8;
        StaticLayout r62 = AbstractC1445g0.a(r102, (Layout.Alignment) e(r7, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(r19.right), r93, this.f13857i, this.f13856h, this.f13858k);
        if (r93 == (-1)) goto L23;
        if (r62.getLineCount() > r93) goto L24;
        if (r62.getLineEnd(r62.getLineCount() - 1) == r8.length()) goto L23;
    L24:
        r52 = r53 - 1;
        r23 = r52;
    L23:
        if (r62.getHeight() > r19.bottom) goto L24;
        int r54 = r53 + 1;
        r52 = r42;
        r42 = r54;
        goto L5
    L14:
        r10.reset();
        goto L15
    L27:
        return this.f13855f[r52];
    L29:
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    public final boolean f() {
        if (j() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f13850a == 0) goto L7;
        return true;
    }

    public final void g(int r42, float r52) {
        Context r02 = this.j;
        if (r02 != null) goto L5;
        Resources r03 = Resources.getSystem();
    L6:
        float r43 = TypedValue.applyDimension(r42, r52, r03.getDisplayMetrics());
        TextView r53 = this.f13857i;
        if (r43 == r53.getPaint().getTextSize()) goto L24;
        r53.getPaint().setTextSize(r43);
        boolean r44 = AbstractC1443f0.a(r53);
        if (r53.getLayout() == null) goto L25;
        this.f13851b = false;
        Method r12 = d("nullLayouts");     // Catch: Exception -> L15
        if (r12 == null) goto L17;
        r12.invoke(r53, new Object[0]);     // Catch: Exception -> L15
    L17:
        if (r44 == true) goto L19;
        r53.requestLayout();
    L20:
        r53.invalidate();
        return;
    L19:
        r53.forceLayout();
    L15:
        e = move-exception;
        Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
        goto L17
    L25:
        return;
    L24:
        return;
    L5:
        r03 = r02.getResources();
        goto L6
    }

    public final boolean h() {
        int r12 = 0;
        if (j() == true) goto L5;
    L15:
        this.f13851b = false;
    L17:
        return this.f13851b;
    L5:
        if (this.f13850a != 1) goto L15;
        if (this.g == true) goto L9;
    L10:
        int r02 = ((int) Math.floor((this.f13854e - this.f13853d) / this.f13852c)) + 1;
        int[] r32 = new int[r02];
    L11:
        if (r12 >= r02) goto L13;
        r32[r12] = Math.round((r12 * this.f13852c) + this.f13853d);
        r12 = r12 + 1;
        goto L11
    L13:
        this.f13855f = b(r32);
    L14:
        this.f13851b = true;
        goto L17
    L9:
        if (this.f13855f.length != 0) goto L14;
        goto L10
    }

    public final boolean i() {
        if (this.f13855f.length <= 0) goto L5;
        boolean r42 = true;
    L6:
        this.g = r42;
        if (r42 == false) goto L9;
        this.f13850a = 1;
        this.f13853d = r0[0];
        this.f13854e = r0[r1 - 1];
        this.f13852c = -1.0f;
    L9:
        return r42;
    L5:
        r42 = false;
        goto L6
    }

    public final boolean j() {
        return !(this.f13857i instanceof C1470t);
    }

    public final void k(float r42, float r52, float r6) {
        if (r42 <= 0.0f) goto L15;
        if (r52 <= r42) goto L13;
        if (r6 <= 0.0f) goto L11;
        this.f13850a = 1;
        this.f13853d = r42;
        this.f13854e = r52;
        this.f13852c = r6;
        this.g = false;
        return;
    L11:
        throw new IllegalArgumentException("The auto-size step granularity (" + r6 + "px) is less or equal to (0px)");
    L13:
        throw new IllegalArgumentException("Maximum auto-size text size (" + r52 + "px) is less or equal to minimum auto-size text size (" + r42 + "px)");
    L15:
        throw new IllegalArgumentException("Minimum auto-size text size (" + r42 + "px) is less or equal to (0px)");
    }
}
