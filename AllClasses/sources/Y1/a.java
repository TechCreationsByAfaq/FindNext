package Y1;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import i1.AbstractC1185b;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f7369a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f7370b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f7371c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f7372d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f7373e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f7374f = null;
    public static final int[] g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f7375h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f7376i = null;
    public static final int[] j = null;

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f7377k = null;

    static {
        f7369a = new int[]{R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
        f7370b = new int[]{R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
        f7371c = new int[]{R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
        f7372d = new int[]{R.attr.name, R.attr.pathData, R.attr.fillType};
        f7373e = new int[]{R.attr.drawable};
        f7374f = new int[]{R.attr.name, R.attr.animation};
        g = new int[]{R.attr.interpolator, R.attr.duration, R.attr.startOffset, R.attr.repeatCount, R.attr.repeatMode, R.attr.valueFrom, R.attr.valueTo, R.attr.valueType};
        f7375h = new int[]{R.attr.ordering};
        f7376i = new int[]{R.attr.valueFrom, R.attr.valueTo, R.attr.valueType, R.attr.propertyName};
        j = new int[]{R.attr.value, R.attr.interpolator, R.attr.valueType, R.attr.fraction};
        f7377k = new int[]{R.attr.propertyName, R.attr.pathData, R.attr.propertyXName, R.attr.propertyYName};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Animator a(Context r26, Resources r27, Resources.Theme r28, XmlResourceParser r29, AttributeSet r30, AnimatorSet r31, int r32) {
        Resources r7 = r27;
        Resources.Theme r8 = r28;
        XmlResourceParser r9 = r29;
        int r11 = r29.getDepth();
        ValueAnimator r02 = null;
        ArrayList r13 = null;
    L3:
        int r12 = r29.next();
        int r14 = 0;
        int r22 = 3;
        if (r12 == 3) goto L6;
    L9:
        int r33 = 1;
        if (r12 == 1) goto L200;
        int r42 = 2;
        if (r12 != 2) goto L3;
        String r15 = r29.getName();
        if (r15.equals("objectAnimator") == false) goto L18;
        ObjectAnimator r6 = new ObjectAnimator();
        d(r26, r27, r28, r30, r6, r29);
        r02 = r6;
    L192:
        if (r31 == null) goto L197;
        if (r14 != 0) goto L197;
        if (r13 != null) goto L196;
        r13 = new ArrayList();
    L196:
        r13.add(r02);
    L197:
        r7 = r27;
        r8 = r28;
        r9 = r29;
        goto L3
    L18:
        if (r15.equals("animator") == false) goto L21;
        r02 = d(r26, r27, r28, r30, null, r29);
        goto L192
    L21:
        if (r15.equals("set") == false) goto L27;
        AnimatorSet r152 = new AnimatorSet();
        TypedArray r52 = AbstractC1185b.g(r7, r8, r30, f7375h);
        if (AbstractC1185b.d(r9, "ordering") == true) goto L25;
        int r16 = 0;
    L26:
        a(r26, r27, r28, r29, r30, r152, r16);
        r52.recycle();
        r02 = r152;
        goto L192
    L25:
        r16 = r52.getInt(0, 0);
        goto L26
    L27:
        String r53 = "propertyValuesHolder";
        if (r15.equals("propertyValuesHolder") == false) goto L199;
        AttributeSet r17 = Xml.asAttributeSet(r29);
        ArrayList r62 = null;
    L30:
        int r153 = r29.getEventType();
        if (r153 == r22) goto L181;
        if (r153 == r33) goto L181;
        if (r153 != r42) goto L34;
        if (r29.getName().equals(r53) == false) goto L179;
        TypedArray r154 = AbstractC1185b.g(r7, r8, r17, f7376i);
        String r122 = AbstractC1185b.c(r154, r9, "propertyName", r22);
        if (AbstractC1185b.d(r9, "valueType") == true) goto L40;
        int r142 = 4;
    L41:
        int r19 = r142;
        ArrayList r43 = null;
    L42:
        int r34 = r29.next();
        AttributeSet r21 = r17;
        if (r34 == r22) goto L114;
        if (r34 == 1) goto L114;
        if (r29.getName().equals("keyframe") == false) goto L112;
        int[] r18 = j;
        int r23 = r19;
        String r192 = r53;
        if (r23 != 4) goto L60;
        TypedArray r24 = AbstractC1185b.g(r7, r8, Xml.asAttributeSet(r29), r18);
        if (AbstractC1185b.d(r9, "value") == true) goto L53;
        TypedValue r54 = null;
    L54:
        if (r54 != null) goto L56;
    L58:
        int r55 = 0;
    L59:
        r24.recycle();
        r23 = r55;
        goto L60
    L56:
        if (c(r54.type) == false) goto L58;
        r55 = 3;
        goto L59
    L53:
        r54 = r24.peekValue(0);
    L60:
        TypedArray r110 = AbstractC1185b.g(r7, r8, Xml.asAttributeSet(r29), r18);
        float r72 = -1.0f;
        if (AbstractC1185b.d(r9, "fraction") == false) goto L65;
        r72 = r110.getFloat(3, -1.0f);
    L65:
        if (AbstractC1185b.d(r9, "value") == true) goto L67;
        TypedValue r56 = null;
    L69:
        if (r56 == null) goto L71;
        boolean r20 = true;
    L72:
        if (r23 != 4) goto L78;
        if (r20 == true) goto L75;
    L77:
        int r57 = 0;
    L79:
        if (r20 == false) goto L96;
        if (r57 == 0) goto L92;
        if (r57 == 1) goto L87;
        if (r57 == 3) goto L87;
        Keyframe r35 = null;
    L100:
        if (AbstractC1185b.d(r9, "interpolator") == true) goto L102;
        int r82 = 0;
    L104:
        if (r82 <= 0) goto L106;
        r35.setInterpolator(AnimationUtils.loadInterpolator(r26, r82));
    L106:
        r110.recycle();
        if (r35 == null) goto L111;
        if (r43 != null) goto L110;
        r43 = new ArrayList();
    L110:
        r43.add(r35);
    L111:
        r29.next();
    L113:
        r7 = r27;
        r8 = r28;
        r53 = r192;
        r17 = r21;
        r19 = r23;
        r22 = 3;
        goto L42
    L102:
        r82 = r110.getResourceId(1, 0);
    L87:
        if (AbstractC1185b.d(r9, "value") == true) goto L89;
        int r36 = 0;
    L90:
        r35 = Keyframe.ofInt(r72, r36);
        goto L100
    L89:
        r36 = r110.getInt(0, 0);
        goto L90
    L92:
        if (AbstractC1185b.d(r9, "value") == true) goto L94;
        float r37 = 0.0f;
    L95:
        r35 = Keyframe.ofFloat(r72, r37);
        goto L100
    L94:
        r37 = r110.getFloat(0, 0.0f);
        goto L95
    L96:
        if (r57 != 0) goto L98;
        r35 = Keyframe.ofFloat(r72);
        goto L100
    L98:
        r35 = Keyframe.ofInt(r72);
        goto L100
    L75:
        if (c(r56.type) == false) goto L77;
        r57 = 3;
        goto L79
    L78:
        r57 = r23;
        goto L79
    L71:
        r20 = false;
        goto L72
    L67:
        r56 = r110.peekValue(0);
        goto L69
    L112:
        r23 = r19;
        r192 = r53;
    L114:
        int r25 = r19;
        String r193 = r53;
        if (r43 == null) goto L170;
        int r111 = r43.size();
        if (r111 <= 0) goto L170;
        Keyframe r73 = (Keyframe) r43.get(0);
        Keyframe r38 = (Keyframe) r43.get(r111 - 1);
        float r83 = r38.getFraction();
        if (r83 < 1.0f) goto L121;
    L131:
        float r39 = r73.getFraction();
        if (r39 != 0.0f) goto L134;
    L145:
        Keyframe[] r310 = new Keyframe[r111];
        r43.toArray(r310);
        int r58 = 0;
    L146:
        if (r58 >= r111) goto L167;
        Keyframe r44 = r310[r58];
        if (r44.getFraction() >= 0.0f) goto L151;
        if (r58 != 0) goto L152;
        r44.setFraction(0.0f);
        goto L151
    L152:
        int r74 = r111 - 1;
        if (r58 != r74) goto L155;
        r44.setFraction(1.0f);
        int r242 = r111;
    L166:
        r58 = r58 + 1;
        r111 = r242;
        goto L146
    L155:
        int r45 = r58 + 1;
        int r92 = r58;
    L156:
        if (r45 >= r74) goto L162;
        if (r310[r45].getFraction() >= 0.0f) goto L162;
        r92 = r45;
        r45 = r45 + 1;
    L162:
        float r46 = (r310[r92 + 1].getFraction() - r310[r58 - 1].getFraction()) / ((r92 - r58) + 2);
        int r75 = r58;
    L163:
        if (r75 > r92) goto L165;
        r310[r75].setFraction(r310[r75 - 1].getFraction() + r46);
        r75 = r75 + 1;
        r111 = r111;
        goto L163
    L165:
        r242 = r111;
    L151:
        r242 = r111;
        goto L166
    L167:
        int r182 = 2;
        PropertyValuesHolder r112 = PropertyValuesHolder.ofKeyframe(r122, r310);
        int r311 = 3;
        if (r25 != 3) goto L171;
        r112.setEvaluator(g.f7389a);
    L171:
        int r210 = 0;
        int r47 = 1;
        if (r112 != null) goto L174;
        r112 = b(r154, r142, 0, 1, r122);
    L174:
        if (r112 == null) goto L178;
        if (r62 != null) goto L177;
        r62 = new ArrayList();
    L177:
        r62.add(r112);
    L178:
        r154.recycle();
    L180:
        r29.next();
        r7 = r27;
        r8 = r28;
        r9 = r29;
        r14 = r210;
        r22 = r311;
        r33 = r47;
        r42 = r182;
        r53 = r193;
        r17 = r21;
        goto L30
    L134:
        if (r39 >= 0.0f) goto L137;
        r73.setFraction(0.0f);
        goto L145
    L137:
        if (r73.getType() != Float.TYPE) goto L141;
        Keyframe r312 = Keyframe.ofFloat(0.0f);
    L144:
        r43.add(0, r312);
        r111 = r111 + 1;
        goto L145
    L141:
        if (r73.getType() != Integer.TYPE) goto L143;
        r312 = Keyframe.ofInt(0.0f);
        goto L144
    L143:
        r312 = Keyframe.ofObject(0.0f);
        goto L144
    L121:
        if (r83 >= 0.0f) goto L123;
        r38.setFraction(1.0f);
        goto L131
    L123:
        int r84 = r43.size();
        if (r38.getType() != Float.TYPE) goto L127;
        Keyframe r313 = Keyframe.ofFloat(1.0f);
    L130:
        r43.add(r84, r313);
        r111 = r111 + 1;
        goto L131
    L127:
        if (r38.getType() != Integer.TYPE) goto L129;
        r313 = Keyframe.ofInt(1.0f);
        goto L130
    L129:
        r313 = Keyframe.ofObject(1.0f);
    L170:
        r311 = 3;
        r182 = 2;
        r112 = null;
        goto L171
    L40:
        r142 = r154.getInt(r42, 4);
        goto L41
    L179:
        r21 = r17;
        r182 = r42;
        r193 = r53;
        r47 = r33;
        r311 = r22;
        r210 = r14;
        goto L180
    L34:
        r29.next();
    L181:
        int r48 = r33;
        int r211 = r14;
        if (r62 == null) goto L186;
        int r113 = r62.size();
        PropertyValuesHolder[] r314 = new PropertyValuesHolder[r113];
        int r143 = r211;
    L184:
        if (r143 >= r113) goto L187;
        r314[r143] = (PropertyValuesHolder) r62.get(r143);
        r143 = r143 + 1;
    L187:
        if (r314 != null) goto L189;
    L191:
        r14 = r48;
        goto L192
    L189:
        if ((r02 instanceof ValueAnimator) == false) goto L191;
        r02.setValues(r314);
        goto L191
    L186:
        r314 = null;
        goto L187
    L199:
        throw new RuntimeException("Unknown animator name: " + r29.getName());
    L200:
        if (r31 == null) goto L209;
        if (r13 == null) goto L209;
        Animator[] r114 = new Animator[r13.size()];
        Iterator r315 = r13.iterator();
        int r144 = 0;
    L204:
        if (r315.hasNext() == false) goto L206;
        r114[r144] = (Animator) r315.next();
        r144 = r144 + 1;
        goto L204
    L206:
        if (r32 != 0) goto L208;
        r31.playTogether(r114);
        goto L209
    L208:
        r31.playSequentially(r114);
    L209:
        return r02;
    L6:
        if (r29.getDepth() <= r11) goto L200;
        goto L9
    }

    public static PropertyValuesHolder b(TypedArray r11, int r12, int r13, int r14, String r15) {
        TypedValue r16 = r11.peekValue(r13);
        if (r16 == null) goto L5;
        boolean r42 = true;
    L6:
        if (r42 == false) goto L8;
        int r17 = r16.type;
    L9:
        TypedValue r52 = r11.peekValue(r14);
        if (r52 == null) goto L12;
        boolean r6 = true;
    L13:
        if (r6 == false) goto L15;
        int r53 = r52.type;
    L17:
        if (r12 != 4) goto L26;
        if (r42 == true) goto L20;
    L21:
        if (r6 == true) goto L23;
    L25:
        r12 = 0;
        goto L26
    L23:
        if (c(r53) == false) goto L25;
    L24:
        r12 = 3;
        goto L26
    L20:
        if (c(r17) == true) goto L24;
    L26:
        if (r12 != 0) goto L28;
        boolean r7 = true;
    L29:
        PropertyValuesHolder r9 = null;
        if (r12 != 2) goto L46;
        String r122 = r11.getString(r13);
        String r112 = r11.getString(r14);
        j1.f[] r132 = v0.c.D(r122);
        j1.f[] r142 = v0.c.D(r112);
        if (r132 != null) goto L34;
        if (r142 != null) goto L34;
        return null;
    L34:
        if (r132 == null) goto L44;
        f r18 = new f();
        if (r142 != null) goto L38;
        PropertyValuesHolder r113 = PropertyValuesHolder.ofObject(r15, r18, new Object[]{r132});
    L95:
        return r113;
    L38:
        if (v0.c.m(r132, r142) == false) goto L42;
        r113 = PropertyValuesHolder.ofObject(r15, r18, new Object[]{r132, r142});
        goto L95
    L42:
        throw new InflateException(" Can't morph from " + r122 + " to " + r112);
    L44:
        if (r142 != null) goto L97;
        return null;
    L97:
        return PropertyValuesHolder.ofObject(r15, new f(), new Object[]{r142});
    L46:
        if (r12 != 3) goto L48;
        g r123 = g.f7389a;
    L50:
        if (r7 == false) goto L66;
        if (r42 == false) goto L62;
        if (r17 != 5) goto L54;
        float r133 = r11.getDimension(r13, 0.0f);
    L55:
        if (r6 == false) goto L61;
        if (r53 != 5) goto L58;
        float r114 = r11.getDimension(r14, 0.0f);
    L59:
        PropertyValuesHolder r115 = PropertyValuesHolder.ofFloat(r15, new float[]{r133, r114});
    L60:
        r9 = r115;
    L90:
        if (r9 == null) goto L98;
        if (r123 == null) goto L99;
        r9.setEvaluator(r123);
        return r9;
    L99:
        return r9;
    L98:
        return r9;
    L58:
        r114 = r11.getFloat(r14, 0.0f);
        goto L59
    L61:
        r115 = PropertyValuesHolder.ofFloat(r15, new float[]{r133});
        goto L60
    L54:
        r133 = r11.getFloat(r13, 0.0f);
        goto L55
    L62:
        if (r53 != 5) goto L64;
        float r116 = r11.getDimension(r14, 0.0f);
    L65:
        r115 = PropertyValuesHolder.ofFloat(r15, new float[]{r116});
        goto L60
    L64:
        r116 = r11.getFloat(r14, 0.0f);
        goto L65
    L66:
        if (r42 == false) goto L82;
        if (r17 != 5) goto L70;
        int r134 = (int) r11.getDimension(r13, 0.0f);
    L73:
        if (r6 == false) goto L81;
        if (r53 != 5) goto L77;
        int r117 = (int) r11.getDimension(r14, 0.0f);
    L80:
        r9 = PropertyValuesHolder.ofInt(r15, new int[]{r134, r117});
        goto L90
    L77:
        if (c(r53) == false) goto L79;
        r117 = r11.getColor(r14, 0);
        goto L80
    L79:
        r117 = r11.getInt(r14, 0);
        goto L80
    L81:
        r9 = PropertyValuesHolder.ofInt(r15, new int[]{r134});
        goto L90
    L70:
        if (c(r17) == false) goto L72;
        r134 = r11.getColor(r13, 0);
        goto L73
    L72:
        r134 = r11.getInt(r13, 0);
        goto L73
    L82:
        if (r6 == false) goto L90;
        if (r53 != 5) goto L86;
        int r118 = (int) r11.getDimension(r14, 0.0f);
    L89:
        r9 = PropertyValuesHolder.ofInt(r15, new int[]{r118});
        goto L90
    L86:
        if (c(r53) == false) goto L88;
        r118 = r11.getColor(r14, 0);
        goto L89
    L88:
        r118 = r11.getInt(r14, 0);
        goto L89
    L48:
        r123 = null;
        goto L50
    L28:
        r7 = false;
        goto L29
    L15:
        r53 = 0;
        goto L17
    L12:
        r6 = false;
        goto L13
    L8:
        r17 = 0;
        goto L9
    L5:
        r42 = false;
        goto L6
    }

    public static boolean c(int r12) {
        if (r12 >= 28) goto L5;
    L7:
        return false;
    L5:
        if (r12 > 31) goto L7;
        return true;
    }

    public static ValueAnimator d(Context r20, Resources r21, Resources.Theme r22, AttributeSet r23, ObjectAnimator r24, XmlResourceParser r25) {
        TypedArray r7 = AbstractC1185b.g(r21, r22, r23, g);
        TypedArray r02 = AbstractC1185b.g(r21, r22, r23, f7377k);
        if (r24 != null) goto L5;
        ValueAnimator r12 = new ValueAnimator();
    L6:
        int r8 = 300;
        if (AbstractC1185b.d(r25, "duration") == false) goto L10;
        r8 = r7.getInt(1, 300);
    L10:
        long r82 = r8;
        if (AbstractC1185b.d(r25, "startOffset") == true) goto L13;
        int r26 = 0;
    L14:
        long r10 = r26;
        if (AbstractC1185b.d(r25, "valueType") == true) goto L17;
        int r27 = 4;
    L19:
        if (AbstractC1185b.d(r25, "valueFrom") == true) goto L21;
    L49:
        r12.setDuration(r82);
        r12.setStartDelay(r10);
        if (AbstractC1185b.d(r25, "repeatCount") == true) goto L52;
        int r42 = 0;
    L53:
        r12.setRepeatCount(r42);
        if (AbstractC1185b.d(r25, "repeatMode") == true) goto L56;
        int r43 = 1;
    L57:
        r12.setRepeatMode(r43);
        if (r02 == null) goto L99;
        ObjectAnimator r44 = (ObjectAnimator) r12;
        String r83 = AbstractC1185b.c(r02, r25, "pathData", 1);
        if (r83 == null) goto L98;
        String r9 = AbstractC1185b.c(r02, r25, "propertyXName", 2);
        String r11 = AbstractC1185b.c(r02, r25, "propertyYName", 3);
        if (r9 != null) goto L67;
        if (r11 != null) goto L67;
        throw new InflateException(r02.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    L67:
        Path r28 = new Path();
        j1.f.b(v0.c.D(r83), r28);     // Catch: RuntimeException -> L95
        PathMeasure r102 = new PathMeasure(r28, false);
        ArrayList r122 = new ArrayList();
        r122.add(Float.valueOf(0.0f));
        float r84 = 0.0f;
    L70:
        r84 = r84 + r102.getLength();
        r122.add(Float.valueOf(r84));
        if (r102.nextContour() == false) goto L72;
        r12 = r12;
        goto L70
    L72:
        PathMeasure r103 = new PathMeasure(r28, false);
        int r29 = Math.min(100, ((int) (r84 / 0.5f)) + 1);
        float[] r14 = new float[r29];
        float[] r15 = new float[r29];
        float[] r52 = new float[2];
        float r85 = r84 / (r29 - 1);
        ValueAnimator r222 = r12;
        TypedArray r18 = r7;
        int r13 = 0;
        int r6 = 0;
        float r132 = 0.0f;
    L73:
        PropertyValuesHolder r72 = null;
        if (r6 >= r29) goto L82;
        int r232 = r29;
        r103.getPosTan(r132 - ((Float) r122.get(r13)).floatValue(), r52, null);
        r14[r6] = r52[0];
        r15[r6] = r52[1];
        r132 = r132 + r85;
        int r73 = r13 + 1;
        if (r73 >= r122.size()) goto L80;
        if (r132 <= ((Float) r122.get(r73)).floatValue()) goto L80;
        r103.nextContour();
        r13 = r73;
    L80:
        r6 = r6 + 1;
        r29 = r232;
        goto L73
    L82:
        if (r9 == null) goto L84;
        PropertyValuesHolder r16 = PropertyValuesHolder.ofFloat(r9, r14);
    L85:
        if (r11 == null) goto L87;
        r72 = PropertyValuesHolder.ofFloat(r11, r15);
    L87:
        if (r16 != null) goto L90;
        r44.setValues(new PropertyValuesHolder[]{r72});
    L93:
        int r210 = 0;
    L101:
        if (AbstractC1185b.d(r25, "interpolator") == true) goto L103;
        int r53 = r210;
        TypedArray r17 = r18;
    L104:
        if (r53 <= 0) goto L106;
        ValueAnimator r32 = r222;
        r32.setInterpolator(AnimationUtils.loadInterpolator(r20, r53));
    L107:
        r17.recycle();
        if (r02 == null) goto L110;
        r02.recycle();
    L110:
        return r32;
    L106:
        r32 = r222;
        goto L107
    L103:
        r17 = r18;
        r53 = r17.getResourceId(r210, r210);
        goto L104
    L90:
        if (r72 != null) goto L92;
        r44.setValues(new PropertyValuesHolder[]{r16});
        goto L93
    L92:
        r44.setValues(new PropertyValuesHolder[]{r16, r72});
        goto L93
    L84:
        r16 = null;
    L95:
        e = move-exception;
        throw new RuntimeException("Error in parsing ".concat(r83), e);
    L98:
        r222 = r12;
        r18 = r7;
        r210 = 0;
        r44.setPropertyName(AbstractC1185b.c(r02, r25, "propertyName", 0));
        goto L101
    L99:
        r222 = r12;
        r210 = 0;
        r18 = r7;
        goto L101
    L56:
        r43 = r7.getInt(4, 1);
        goto L57
    L52:
        r42 = r7.getInt(3, 0);
        goto L53
    L21:
        if (AbstractC1185b.d(r25, "valueTo") == false) goto L49;
        if (r27 != 4) goto L46;
        TypedValue r211 = r7.peekValue(5);
        if (r211 == null) goto L27;
        boolean r162 = true;
    L28:
        if (r162 == false) goto L30;
        int r212 = r211.type;
    L31:
        TypedValue r45 = r7.peekValue(6);
        if (r45 == null) goto L34;
        boolean r172 = true;
    L35:
        if (r172 == false) goto L37;
        int r46 = r45.type;
    L38:
        if (r162 == true) goto L40;
    L41:
        if (r172 == true) goto L43;
    L45:
        r27 = 0;
        goto L46
    L43:
        if (c(r46) == false) goto L45;
    L44:
        r27 = 3;
        goto L46
    L40:
        if (c(r212) == true) goto L44;
    L37:
        r46 = 0;
        goto L38
    L34:
        r172 = false;
        goto L35
    L30:
        r212 = 0;
        goto L31
    L27:
        r162 = false;
    L46:
        PropertyValuesHolder r47 = b(r7, r27, 5, 6, "");
        if (r47 == null) goto L49;
        r12.setValues(new PropertyValuesHolder[]{r47});
        goto L49
    L17:
        r27 = r7.getInt(7, 4);
        goto L19
    L13:
        r26 = r7.getInt(2, 0);
        goto L14
    L5:
        r12 = r24;
        goto L6
    }
}
