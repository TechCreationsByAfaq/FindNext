package i1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.neartrack.familygps.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: i1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1186c {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f12501a = null;

    static {
        f12501a = new ThreadLocal();
    }

    public static ColorStateList a(Resources r42, XmlResourceParser r52, Resources.Theme r6) {
        AttributeSet r02 = Xml.asAttributeSet(r52);
    L3:
        int r12 = r52.next();
        if (r12 == 2) goto L8;
        if (r12 != 1) goto L3;
    L8:
        if (r12 != 2) goto L12;
        return b(r42, r52, r02, r6);
    L12:
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    public static ColorStateList b(Resources r33, XmlResourceParser r34, AttributeSet r35, Resources.Theme r36) {
        ?? r02 = r33;
        AttributeSet r12 = r35;
        Resources.Theme r22 = r36;
        String r32 = r34.getName();
        if (r32.equals("selector") == false) goto L157;
        boolean r42 = 1;
        int r37 = r34.getDepth() + 1;
        int[][] r6 = new int[20][];
        int[] r52 = new int[20];
        int r7 = 0;
        int r8 = 0;
    L5:
        int r9 = r34.next();
        if (r9 == r42) goto L154;
        int r10 = r34.getDepth();
        if (r10 >= r37) goto L11;
        if (r9 == 3) goto L154;
    L11:
        if (r9 != 2) goto L153;
        if (r10 > r37) goto L153;
        if (r34.getName().equals("item") == false) goto L153;
        int[] r92 = e1.a.f11188a;
        if (r22 != null) goto L19;
        ?? r93 = r02.obtainAttributes(r12, r92);
    L20:
        int r13 = r93.getResourceId(r7, -1);
        if (r13 == (-1)) goto L33;
        ThreadLocal r102 = f12501a;
        TypedValue r16 = (TypedValue) r102.get();
        if (r16 != null) goto L25;
        TypedValue r122 = new TypedValue();
        r102.set(r122);
    L26:
        r02.getValue(r13, r122, r42);
        int r103 = r122.type;
        if (r103 < 28) goto L158;
        if (r103 <= 31) goto L33;
    L158:
        int r104 = a(r02, r02.getXml(r13), r22).getDefaultColor();     // Catch: Exception -> L32
    L35:
        if (r93.hasValue(r42) == false) goto L38;
        float r11 = r93.getFloat(r42, 1.0f);
    L42:
        if (Build.VERSION.SDK_INT >= 31) goto L44;
    L46:
        float r43 = r93.getFloat(4, -1.0f);
    L47:
        r93.recycle();
        int r94 = r35.getAttributeCount();
        int[] r123 = new int[r94];
        int r14 = r7;
        int r15 = r14;
    L48:
        if (r15 >= r94) goto L63;
        int r132 = r12.getAttributeNameResource(r15);
        if (r132 == 16843173) goto L62;
        if (r132 == 16843551) goto L62;
        if (r132 == R.attr.alpha) goto L62;
        if (r132 == R.attr.lStar) goto L62;
        int r72 = r14 + 1;
        if (r12.getAttributeBooleanValue(r15, false) == true) goto L61;
        r132 = -r132;
    L61:
        r123[r14] = r132;
        r14 = r72;
    L62:
        r15 = r15 + 1;
        goto L48
    L63:
        int[] r03 = StateSet.trimStateSet(r123, r14);
        float r73 = 0.0f;
        float r124 = 100.0f;
        if (r43 >= 0.0f) goto L66;
    L69:
        boolean r95 = false;
    L71:
        if (r11 != 1.0f) goto L74;
        if (r95 == true) goto L74;
        int[] r74 = r03;
        int r28 = r37;
        boolean r162 = true;
    L138:
        int r04 = r8 + 1;
        int r23 = 8;
        if (r04 > r52.length) goto L141;
    L145:
        r52[r8] = r104;
        if (r04 <= r6.length) goto L152;
        Class<?> r17 = r6.getClass().getComponentType();
        if (r8 <= 4) goto L151;
        r23 = r8 * 2;
    L151:
        ?? r18 = (Object[]) Array.newInstance(r17, r23);
        System.arraycopy(r6, 0, r18, 0, r8);
        r6 = r18;
    L152:
        r6[r8] = r74;
        r6 = r6;
        r12 = r35;
        r22 = r36;
        r8 = r04;
        r42 = r162;
        r37 = r28;
        r7 = 0;
        r02 = r33;
        goto L5
    L141:
        if (r8 > 4) goto L143;
        int r19 = 8;
    L144:
        int[] r110 = new int[r19];
        System.arraycopy(r52, 0, r110, 0, r8);
        r52 = r110;
        goto L145
    L143:
        r19 = r8 * 2;
    L74:
        int r112 = (int) ((Color.alpha(r104) * r11) + 0.5f);
        if (r112 >= 0) goto L77;
        int r133 = 0;
    L81:
        if (r95 == false) goto L136;
        C1184a r96 = C1184a.a(r104);
        C1197n r105 = C1197n.f12521k;
        float r113 = r96.f12492b;
        if (r113 >= 1.0d) goto L85;
    L88:
        r74 = r03;
        r28 = r37;
        r162 = true;
        int r05 = AbstractC1185b.e(r43);
    L124:
        r104 = r05;
    L137:
        r104 = (16777215 & r104) | (r133 << 24);
        goto L138
    L85:
        if (Math.round(r43) <= 0.0d) goto L88;
        if (Math.round(r43) >= 100.0d) goto L88;
        float r97 = r96.f12491a;
        if (r97 >= 0.0f) goto L92;
        float r98 = 0.0f;
    L93:
        float r20 = 0.0f;
        float r152 = r113;
        C1184a r142 = null;
        boolean r192 = true;
    L95:
        if (Math.abs(r20 - r113) < 0.4f) goto L131;
        float r21 = 1000.0f;
        float r232 = r73;
        float r24 = r124;
        float r222 = 1000.0f;
        C1184a r25 = null;
    L98:
        if (Math.abs(r232 - r24) <= 0.01f) goto L120;
        float r75 = ((r24 - r232) / 2.0f) + r232;
        int r111 = C1184a.b(r75, r152, r98).c(C1197n.f12521k);
        float r125 = AbstractC1185b.f(Color.red(r111));
        float r282 = AbstractC1185b.f(Color.green(r111));
        float r29 = AbstractC1185b.f(Color.blue(r111));
        r162 = true;
        float[] r30 = AbstractC1185b.f12500d[1];
        float r172 = 100.0f;
        float r126 = ((r29 * r30[2]) + ((r282 * r30[1]) + (r125 * r30[0]))) / 100.0f;
        if (r126 > 0.008856452f) goto L102;
        float r127 = r126 * 903.2963f;
        r28 = r37;
    L103:
        float r26 = Math.abs(r43 - r127);
        if (r26 >= 0.2f) goto L109;
        C1184a r114 = C1184a.a(r111);
        C1184a r27 = C1184a.b(r114.f12493c, r114.f12492b, r98);
        float r302 = r75;
        float r38 = r114.f12494d - r27.f12494d;
        float r31 = r98;
        float r76 = r114.f12495e - r27.f12495e;
        float r99 = r114.f12496f - r27.f12496f;
        float r77 = r76 * r76;
        float r910 = r99 * r99;
        double r210 = Math.sqrt(r910 + (r77 + (r38 * r38)));
        r74 = r03;
        float r06 = (float) (Math.pow(r210, 0.63d) * 1.41d);
        if (r06 > 1.0f) goto L108;
        r222 = r06;
        r25 = r114;
        r21 = r26;
    L108:
        float r07 = 0.0f;
        if (r21 != 0.0f) goto L116;
        if (r222 != 0.0f) goto L116;
    L114:
        C1184a r211 = r25;
        if (r192 == false) goto L127;
        if (r211 != null) goto L123;
        r152 = ((r113 - r20) / 2.0f) + r20;
        r124 = r172;
        r37 = r28;
        r98 = r31;
        r192 = false;
    L126:
        int[] r322 = r74;
        r73 = r07;
        r03 = r322;
        goto L95
    L123:
        r05 = r211.c(r105);
        goto L124
    L127:
        if (r211 != null) goto L129;
        r113 = r152;
    L130:
        r152 = ((r113 - r20) / 2.0f) + r20;
        r124 = r172;
        r37 = r28;
        r98 = r31;
        goto L126
    L129:
        r142 = r211;
        r20 = r152;
    L116:
        if (r127 >= r43) goto L118;
        r232 = r302;
    L119:
        r124 = 100.0f;
        r37 = r28;
        r98 = r31;
        int[] r323 = r74;
        r73 = 0.0f;
        r03 = r323;
        goto L98
    L118:
        r24 = r302;
        goto L119
    L109:
        r302 = r75;
        r31 = r98;
        r74 = r03;
        goto L108
    L102:
        r28 = r37;
        r127 = (((float) Math.cbrt(r126)) * 116.0f) - 16.0f;
        goto L103
    L120:
        r28 = r37;
        r31 = r98;
        r172 = r124;
        r162 = true;
        float r324 = r73;
        r74 = r03;
        r07 = r324;
        goto L114
    L131:
        r74 = r03;
        r28 = r37;
        r162 = true;
        if (r142 != null) goto L134;
        r05 = AbstractC1185b.e(r43);
        goto L124
    L134:
        r05 = r142.c(r105);
        goto L124
    L92:
        r98 = Math.min(360.0f, r97);
        goto L93
    L136:
        r74 = r03;
        r28 = r37;
        r162 = true;
        goto L137
    L77:
        r133 = 255;
        if (r112 > 255) goto L81;
        r133 = r112;
        goto L81
    L66:
        if (r43 > 100.0f) goto L69;
        r95 = true;
        goto L71
    L44:
        if (r93.hasValue(2) == false) goto L46;
        r43 = r93.getFloat(2, -1.0f);
        goto L47
    L38:
        if (r93.hasValue(3) == false) goto L40;
        r11 = r93.getFloat(3, 1.0f);
        goto L42
    L40:
        r11 = 1.0f;
    L32:
        r104 = r93.getColor(r7, -65281);
        goto L35
    L25:
        r122 = r16;
    L33:
        r104 = r93.getColor(r7, -65281);
        goto L35
    L19:
        r93 = r22.obtainStyledAttributes(r12, r92, r7, r7);
    L153:
        r02 = r33;
        r12 = r35;
        r22 = r36;
        r42 = r42;
        r37 = r37;
        r7 = 0;
    L154:
        int[] r08 = new int[r8];
        int[][] r115 = new int[r8][];
        System.arraycopy(r52, 0, r08, 0, r8);
        System.arraycopy(r6, 0, r115, 0, r8);
        return new ColorStateList(r115, r08);
    L157:
        throw new XmlPullParserException(r34.getPositionDescription() + ": invalid color state list tag " + r32);
    }
}
