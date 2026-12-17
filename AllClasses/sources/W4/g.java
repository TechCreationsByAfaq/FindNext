package W4;

import B3.RunnableC0079d;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.l;
import o5.C1512l;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class g extends View implements b {

    /* renamed from: a, reason: collision with root package name */
    public List f7189a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f7190b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f7191c;

    /* renamed from: d, reason: collision with root package name */
    public final Paint f7192d;

    /* renamed from: e, reason: collision with root package name */
    public String f7193e;

    /* renamed from: f, reason: collision with root package name */
    public float f7194f;

    /* renamed from: l, reason: collision with root package name */
    public float f7195l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7196m;

    /* renamed from: n, reason: collision with root package name */
    public final d f7197n;

    /* renamed from: o, reason: collision with root package name */
    public final DecimalFormat f7198o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f7199p;

    /* renamed from: q, reason: collision with root package name */
    public Canvas f7200q;

    /* renamed from: r, reason: collision with root package name */
    public X4.b f7201r;

    /* renamed from: s, reason: collision with root package name */
    public i f7202s;

    /* renamed from: t, reason: collision with root package name */
    public float f7203t;

    public g(Context r52) {
        l.g(r52, "context");
        super(r52);
        this.f7189a = c.f7180a;
        Paint r53 = new Paint();
        this.f7190b = r53;
        Paint r02 = new Paint();
        this.f7191c = r02;
        Paint r12 = new Paint();
        this.f7192d = r12;
        this.f7193e = " m";
        this.f7195l = 1.0f;
        this.f7198o = new DecimalFormat("0.#");
        this.f7201r = K2.h.d(f.f7185b);
        r53.setAntiAlias(true);
        Paint.Align r32 = Paint.Align.CENTER;
        r53.setTextAlign(r32);
        r12.setAntiAlias(true);
        r12.setTextAlign(r32);
        r12.setStyle(Paint.Style.STROKE);
        r12.setColor(-1);
        r02.setAntiAlias(true);
        d r54 = new d(Looper.getMainLooper());
        r54.f7183b = new WeakReference(this);
        if (getUseContinuousRendering() == false) goto L5;
        r54.sendEmptyMessage(1);
    L5:
        this.f7197n = r54;
    }

    public static float b(float r12) {
        return ((int) (r12 * 10)) / 10.0f;
    }

    public final i a(float r21, float r22, List r23, Paint r24, float r25, String r26, int r27) {
        Paint r12 = r24;
        String r28 = r26;
        l.g(r23, "scaleTable");
        l.g(r12, "textPaint");
        l.g(r28, "unit");
        ListIterator r32 = r23.listIterator(r23.size());
    L4:
        if (r32.hasPrevious() == false) goto L8;
        Object r42 = r32.previous();
        if (((Number) ((Pair) r42).first).intValue() > r21) goto L4;
    L9:
        Pair r43 = (Pair) r42;
        int r33 = 0;
        if (r43 != null) goto L12;
        r43 = (Pair) r23.get(0);
    L12:
        float r02 = ((Number) r43.first).intValue();
        Object r44 = r43.second;
        l.f(r44, "pair.second");
        int r45 = ((Number) r44).intValue();
        float r52 = r02 / r45;
    L14:
        if ((r45 * r52) <= r21) goto L17;
        if (r45 <= 0) goto L17;
        r45 = r45 - 1;
        r02 = r45 * r52;
    L17:
        if (r45 != 0) goto L19;
        r52 = b(r21);
        r02 = r52;
        r45 = 1;
    L19:
        ArrayList r7 = new ArrayList();
        ArrayList r8 = new ArrayList();
        float r9 = 0.0f;
        float r11 = 0.0f;
        int r10 = 1;
    L20:
        if (r10 == 0) goto L83;
        r52 = r02 / r45;
        r11 = b(r52 / r22);
        r7.clear();
        r8.clear();
        if (r45 < 0) goto L72;
        int r102 = r33;
    L24:
        float r122 = r102;
        float r13 = r52 * r122;
        if (r13 != r9) goto L28;
        String r132 = "0";
    L27:
        ArrayList r34 = r7;
        int r6 = r102;
    L39:
        r34.add(r6, r132);
        String r72 = (String) r34.get(r6);
        float r123 = r122 * r11;
        if (r6 != 0) goto L42;
        Paint.Align r92 = Paint.Align.LEFT;
    L43:
        float r73 = r12.measureText(r72);
        float r103 = r25 / 2.0f;
        float r133 = r123 + r103;
        int[] r14 = e.f7184a;
        float r212 = r02;
        int r03 = r14[r92.ordinal()];
        if (r03 == 1) goto L52;
        if (r03 != 2) goto L47;
        float r04 = r73 / 2;
    L53:
        float r134 = r133 + r04;
        float r29 = r27;
        if (r134 <= r29) goto L56;
        r123 = r123 - (r134 - r29);
    L56:
        float r210 = r123 - r103;
        int r93 = r14[r92.ordinal()];
        if (r93 == 1) goto L65;
        if (r93 != 2) goto L60;
        r73 = r73 / 2;
    L66:
        float r211 = r210 - r73;
        float r74 = 0.0f;
        if (r211 >= 0.0f) goto L69;
        float r15 = r25 / 2;
        r211 = r211 + r15;
        r123 = r123 + r15;
        r134 = r134 + r15;
    L69:
        r8.add(r6, new C1512l(Float.valueOf(b(r211)), Float.valueOf(b(r134)), Float.valueOf(b(r123))));
        if (r6 == r45) goto L73;
        r102 = r6 + 1;
        r02 = r212;
        r12 = r24;
        r28 = r26;
        r9 = 0.0f;
        r7 = r34;
    L73:
        int r16 = r8.size() - 1;
        int r213 = 0;
    L74:
        if (r213 >= r16) goto L81;
        float r62 = ((Number) ((C1512l) r8.get(r213)).f14134b).floatValue();
        r213 = r213 + 1;
        if (r62 < ((Number) ((C1512l) r8.get(r213)).f14133a).floatValue()) goto L74;
        if (r45 == 1) goto L79;
        r45 = r45 - 1;
        r02 = r212;
        r12 = r24;
        r28 = r26;
        r10 = 1;
        float r19 = r74;
        r7 = r34;
        r33 = 0;
        r9 = r19;
        goto L20
    L79:
        int r94 = 0;
        r34.set(0, "");
    L82:
        r02 = r212;
        r12 = r24;
        r28 = r26;
        r10 = r94;
        r9 = r74;
        r7 = r34;
        r33 = r10;
        goto L20
    L81:
        r94 = 0;
        goto L82
    L60:
        if (r93 == 3) goto L66;
        throw new I0.f();
    L65:
        r73 = 0.0f;
        goto L66
    L47:
        if (r03 != 3) goto L50;
        r04 = 0.0f;
        goto L53
    L50:
        throw new I0.f();
    L52:
        r04 = r73;
        goto L53
    L42:
        r92 = Paint.Align.CENTER;
        goto L43
    L28:
        boolean r142 = " m".equals(r28);
        DecimalFormat r35 = this.f7198o;
        if (r142 == true) goto L31;
        ArrayList r214 = r7;
        int r18 = r102;
        if (r13 >= 5280.0f) goto L38;
        r132 = r35.format(Float.valueOf(r13)) + r28;
    L34:
        r34 = r214;
        r6 = r18;
        goto L39
    L38:
        r132 = r35.format((r13 * 1.0d) / 5280) + " mi";
        goto L34
    L31:
        if (r13 >= 1000.0f) goto L33;
        r132 = r35.format(Float.valueOf(r13)) + r28;
        goto L27
    L33:
        StringBuilder r143 = new StringBuilder();
        r214 = r7;
        r18 = r102;
        r143.append(r35.format((r13 * 1.0d) / 1000));
        r143.append(" km");
        r132 = r143.toString();
        goto L34
    L72:
        r212 = r02;
        r34 = r7;
        r74 = r9;
        goto L73
    L83:
        List r17 = AbstractC1545k.J0(r7);
        List r215 = AbstractC1545k.J0(r8);
        i r05 = new i();
        r05.f7211a = r52;
        r05.f7212b = r11;
        r05.f7213c = r45;
        r05.f7214d = r17;
        r05.f7215e = r215;
        return r05;
    L8:
        r42 = null;
        goto L9
    }

    public final Paint getBarPaint$plugin_scalebar_release() {
        return this.f7191c;
    }

    public float getDistancePerPixel() {
        return this.f7203t;
    }

    public boolean getEnable() {
        return this.f7199p;
    }

    public float getMapViewWidth() {
        return this.f7194f;
    }

    public float getPixelRatio() {
        return this.f7195l;
    }

    public final List<Pair<Integer, Integer>> getScaleTable$plugin_scalebar_release() {
        return this.f7189a;
    }

    public X4.b getSettings() {
        return this.f7201r;
    }

    public final Paint getStrokePaint$plugin_scalebar_release() {
        return this.f7192d;
    }

    public final Paint getTextPaint$plugin_scalebar_release() {
        return this.f7190b;
    }

    public final String getUnit$plugin_scalebar_release() {
        return this.f7193e;
    }

    public boolean getUseContinuousRendering() {
        return this.f7196m;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r25) {
        l.g(r25, "canvas");
        if (getUseContinuousRendering() == false) goto L12;
        if (this.f7199p == true) goto L9;
        r25.drawARGB(0, 0, 0, 0);
        return;
    L9:
        if (this.f7200q == null) goto L12;
        return;
    L12:
        if (getDistancePerPixel() > 0.0f) goto L14;
        return;
    L14:
        if (getMapViewWidth() > 0.0f) goto L16;
        return;
    L16:
        if (getWidth() <= 0) goto L50;
        X4.b r11 = getSettings();
        float r12 = (getDistancePerPixel() * getMapViewWidth()) * r11.f7336w;
        if (r12 > 0.1f) goto L22;
        r25.drawARGB(0, 0, 0, 0);
        return;
    L22:
        float r22 = getDistancePerPixel();
        List r32 = this.f7189a;
        Paint r122 = this.f7190b;
        Paint r13 = this.f7192d;
        i r6 = a(r12, r22, r32, r122, r13.getStrokeWidth(), this.f7193e, getWidth());
        this.f7202s = r6;
        Paint r7 = this.f7191c;
        r7.setStyle(Paint.Style.FILL_AND_STROKE);
        int r14 = r11.f7327n;
        r7.setColor(r14);
        int r15 = r6.f7213c;
        float r52 = r6.f7212b;
        float r16 = r52 * r15;
        float r42 = r11.f7330q;
        float r33 = r11.f7332s;
        float r23 = 2;
        float r17 = r11.f7328o;
        float r10 = r11.f7329p;
        r25.drawRect(0.0f, (r42 + r33) - (r17 * r23), (r17 * r23) + r16, (r17 * r23) + ((r42 + r33) + r10), r7);
        int r53 = r11.f7326m;
        r7.setColor(r53);
        float r18 = r11.f7328o;
        r25.drawRect(r18, (r42 + r33) - r18, r16 + r18, ((r42 + r33) + r10) + r18, r7);
        r7.setStyle(Paint.Style.FILL);
        if (r15 < 0) goto L43;
        int r54 = 0;
    L26:
        if ((r54 % 2) != 0) goto L28;
        int r02 = r53;
    L29:
        r7.setColor(r02);
        String r03 = (String) r6.f7214d.get(r54);
        if (r54 != 0) goto L32;
        Paint.Align r19 = Paint.Align.LEFT;
        r122.setTextAlign(r19);
        r13.setTextAlign(r19);
    L33:
        float r110 = ((Number) ((C1512l) r6.f7215e.get(r54)).f14135c).floatValue();
        if (getSettings().f7335v == false) goto L36;
        r25.drawText(r03, r110, r33, r13);
    L36:
        r25.drawText(r03, r110, r33, r122);
        if (r54 == r15) goto L39;
        i r192 = r6;
        int r62 = r54;
        r25.drawRect((r17 * r23) + (r54 * r52), r42 + r33, r52 * (r54 + 1), (r42 + r33) + r10, r7);
    L40:
        if (r62 == r15) goto L43;
        r54 = r62 + 1;
        r6 = r192;
        goto L26
    L39:
        r192 = r6;
        r62 = r54;
        goto L40
    L32:
        Paint.Align r111 = Paint.Align.CENTER;
        r122.setTextAlign(r111);
        r13.setTextAlign(r111);
        goto L33
    L28:
        r02 = r14;
    L43:
        if (getUseContinuousRendering() == false) goto L49;
        this.f7200q = r25;
        return;
    L49:
        return;
    }

    @Override // android.view.View
    public final void onMeasure(int r32, int r42) {
        float r02 = (getPixelRatio() * 10) + (getMapViewWidth() * getSettings().f7336w);
        X4.b r33 = getSettings();
        Pair r43 = new Pair(Float.valueOf(r02), Float.valueOf((r33.f7328o * 2) + ((r33.f7330q + r33.f7332s) + r33.f7329p)));
        setMeasuredDimension((int) ((Number) r43.first).floatValue(), (int) ((Number) r43.second).floatValue());
    }

    public void setDistancePerPixel(float r10) {
        if (getSettings().f7333t == true) goto L7;
        r10 = r10 * 3.2808f;
    L7:
        if (this.f7203t == r10) goto L21;
        this.f7203t = r10;
        if (getUseContinuousRendering() == false) goto L12;
        this.f7200q = null;
        return;
    L12:
        float r102 = getMapViewWidth();
        if (a((getDistancePerPixel() * r102) * getSettings().f7336w, this.f7203t, this.f7189a, this.f7190b, this.f7192d.getStrokeWidth(), this.f7193e, getWidth()).equals(this.f7202s) == true) goto L19;
        d r103 = this.f7197n;
        if (r103.hasMessages(0) == true) goto L20;
        r103.sendEmptyMessageDelayed(0, getSettings().f7334u);
        return;
    L20:
        return;
    L19:
        return;
    }

    public void setEnable(boolean r22) {
        this.f7199p = r22;
        if (getUseContinuousRendering() == true) goto L9;
        if (r22 == false) goto L6;
        int r23 = 0;
    L7:
        setVisibility(r23);
        return;
    L6:
        r23 = 8;
        goto L7
    }

    public void setMapViewWidth(float r22) {
        this.f7194f = r22;
        post(new RunnableC0079d(this, 11));
    }

    public void setPixelRatio(float r12) {
        this.f7195l = r12;
    }

    public final void setScaleTable$plugin_scalebar_release(List<? extends Pair<Integer, Integer>> r22) {
        l.g(r22, "<set-?>");
        this.f7189a = r22;
    }

    public void setSettings(X4.b r6) {
        l.g(r6, "value");
        Paint r02 = this.f7190b;
        r02.setColor(r6.f7325l);
        float r12 = r6.f7332s;
        r02.setTextSize(r12);
        Paint r03 = this.f7192d;
        r03.setTextSize(r12);
        boolean r13 = r6.f7333t;
        if (r13 == false) goto L5;
        List r22 = c.f7180a;
    L6:
        this.f7189a = r22;
        if (r13 == false) goto L9;
        String r14 = " m";
    L10:
        this.f7193e = r14;
        if (r6.f7335v == false) goto L13;
        float r15 = r6.f7331r;
    L14:
        r03.setStrokeWidth(r15);
        setEnable(r6.f7319a);
        setUseContinuousRendering(r6.f7337x);
        FrameLayout.LayoutParams r16 = null;
        if (getUseContinuousRendering() == false) goto L17;
        this.f7200q = null;
    L20:
        this.f7201r = r6;
        ViewGroup.LayoutParams r04 = getLayoutParams();
        if ((r04 instanceof FrameLayout.LayoutParams) == false) goto L23;
        r16 = (FrameLayout.LayoutParams) r04;
    L23:
        if (r16 == null) goto L25;
        r16.gravity = r6.f7320b;
        r16.setMargins((int) r6.f7321c, (int) r6.f7322d, (int) r6.f7323e, (int) r6.f7324f);
    L25:
        setMapViewWidth(getMapViewWidth());
        return;
    L17:
        d r05 = this.f7197n;
        if (r05.hasMessages(0) == true) goto L20;
        r05.sendEmptyMessageDelayed(0, r6.f7334u);
        goto L20
    L13:
        r15 = 0.0f;
        goto L14
    L9:
        r14 = " ft";
        goto L10
    L5:
        r22 = c.f7181b;
        goto L6
    }

    public final void setUnit$plugin_scalebar_release(String r22) {
        l.g(r22, "<set-?>");
        this.f7193e = r22;
    }

    public void setUseContinuousRendering(boolean r52) {
        d r12 = this.f7197n;
        if (r52 == false) goto L9;
        if (this.f7199p == true) goto L7;
        setVisibility(0);
    L7:
        r12.removeMessages(0);
        r12.sendEmptyMessage(1);
    L12:
        this.f7196m = r52;
        return;
    L9:
        if (this.f7199p == true) goto L11;
        setVisibility(8);
    L11:
        r12.removeMessages(1);
        this.f7200q = null;
        goto L12
    }
}
