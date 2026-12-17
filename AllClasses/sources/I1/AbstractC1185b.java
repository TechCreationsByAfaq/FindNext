package i1;

import B.K;
import B3.G;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import j1.AbstractC1224a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: i1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1185b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[][] f12497a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final float[][] f12498b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final float[] f12499c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final float[][] f12500d = null;

    static {
        f12497a = new float[][]{new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
        f12498b = new float[][]{new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
        f12499c = new float[]{95.047f, 100.0f, 108.883f};
        f12500d = new float[][]{new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    }

    public static ColorStateList a(TypedArray r42, XmlPullParser r52, Resources.Theme r6) {
        if (d(r52, "tint") == false) goto L20;
        TypedValue r53 = new TypedValue();
        r42.getValue(1, r53);
        int r22 = r53.type;
        if (r22 == 2) goto L19;
        if (r22 >= 28) goto L9;
    L12:
        Resources r54 = r42.getResources();
        int r43 = r42.getResourceId(1, 0);
        ThreadLocal r12 = AbstractC1186c.f12501a;
        return AbstractC1186c.a(r54, r54.getXml(r43), r6);
    L15:
        e = move-exception;
        Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
        return null;
    L9:
        if (r22 > 31) goto L12;
        return ColorStateList.valueOf(r53.data);
    L19:
        throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + r53);
    L20:
        return null;
    }

    public static K b(TypedArray r32, XmlPullParser r42, Resources.Theme r52, String r6, int r7) {
        boolean r43 = d(r42, r6);
        Object r62 = null;
        int r02 = 0;
        if (r43 == false) goto L18;
        TypedValue r44 = new TypedValue();
        r32.getValue(r7, r44);
        int r12 = r44.type;
        if (r12 < 28) goto L19;
        if (r12 > 31) goto L19;
        return new K(r62, r44.data, 7, r62);
    L19:
        K r33 = K.c(r32.getResources(), r32.getResourceId(r7, 0), r52);     // Catch: Exception -> L13
    L15:
        if (r33 == null) goto L18;
        return r33;
    L13:
        e = move-exception;
        Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
        r33 = null;
    L18:
        return new K(r62, r02, 7, r62);
    }

    public static String c(TypedArray r02, XmlResourceParser r12, String r22, int r32) {
        if (d(r12, r22) == true) goto L7;
        return null;
    L7:
        return r02.getString(r32);
    }

    public static boolean d(XmlPullParser r12, String r22) {
        if (r12.getAttributeValue("http://schemas.android.com/apk/res/android", r22) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static int e(float r15) {
        if (r15 >= 1.0f) goto L7;
        return -16777216;
    L7:
        if (r15 <= 99.0f) goto L10;
        return -1;
    L10:
        float r12 = (r15 + 16.0f) / 116.0f;
        if (r15 <= 8.0f) goto L13;
        float r152 = (r12 * r12) * r12;
    L14:
        float r32 = (r12 * r12) * r12;
        if (r32 <= 0.008856452f) goto L17;
        boolean r52 = true;
    L18:
        if (r52 == false) goto L20;
        float r8 = r32;
    L21:
        if (r52 == true) goto L24;
        r32 = ((r12 * 116.0f) - 16.0f) / 903.2963f;
    L24:
        float[] r02 = f12499c;
        return AbstractC1224a.a(r8 * r02[0], r152 * r02[1], r32 * r02[2]);
    L20:
        r8 = ((r12 * 116.0f) - 16.0f) / 903.2963f;
        goto L21
    L17:
        r52 = false;
        goto L18
    L13:
        r152 = r15 / 903.2963f;
        goto L14
    }

    public static float f(int r6) {
        float r62 = r6 / 255.0f;
        if (r62 > 0.04045f) goto L7;
        float r63 = r62 / 12.92f;
    L6:
        return r63 * 100.0f;
    L7:
        r63 = (float) Math.pow((r62 + 0.055f) / 1.055f, 2.4000000953674316d);
        goto L6
    }

    public static TypedArray g(Resources r02, Resources.Theme r12, AttributeSet r22, int[] r32) {
        if (r12 != null) goto L6;
        return r02.obtainAttributes(r22, r32);
    L6:
        return r12.obtainStyledAttributes(r22, r32, 0, 0);
    }

    public static InterfaceC1188e h(XmlResourceParser r23, Resources r24) {
    L3:
        int r12 = r23.next();
        if (r12 == 2) goto L7;
        if (r12 != 1) goto L3;
    L7:
        if (r12 != 2) goto L64;
        r23.require(2, null, "font-family");
        if (r23.getName().equals("font-family") == false) goto L60;
        TypedArray r42 = r24.obtainAttributes(Xml.asAttributeSet(r23), e1.a.f11189b);
        String r7 = r42.getString(0);
        String r9 = r42.getString(4);
        String r11 = r42.getString(5);
        int r122 = r42.getResourceId(1, 0);
        int r13 = r42.getInteger(2, 1);
        int r15 = r42.getInteger(3, 500);
        String r8 = r42.getString(6);
        r42.recycle();
        if (r7 == null) goto L18;
        if (r9 == null) goto L18;
        if (r11 == null) goto L18;
    L15:
        if (r23.next() == 3) goto L78;
        j(r23);
        goto L15
    L78:
        return new C1191h(new G(r7, r9, r11, i(r24, r122)), r13, r15, r8);
    L18:
        ArrayList r43 = new ArrayList();
    L20:
        if (r23.next() == 3) goto L57;
        if (r23.getEventType() != 2) goto L20;
        if (r23.getName().equals("font") == true) goto L26;
        j(r23);
        goto L20
    L26:
        TypedArray r72 = r24.obtainAttributes(Xml.asAttributeSet(r23), e1.a.f11190c);
        int r82 = 8;
        if (r72.hasValue(8) == true) goto L30;
        r82 = 1;
    L30:
        int r17 = r72.getInt(r82, 400);
        if (r72.hasValue(6) == false) goto L33;
        int r83 = 6;
    L35:
        if (1 != r72.getInt(r83, 0)) goto L37;
        boolean r22 = true;
    L38:
        int r84 = 9;
        if (r72.hasValue(9) == true) goto L42;
        r84 = 3;
    L42:
        int r92 = 7;
        if (r72.hasValue(7) == true) goto L46;
        r92 = 4;
    L46:
        String r21 = r72.getString(r92);
        int r18 = r72.getInt(r84, 0);
        if (r72.hasValue(5) == false) goto L49;
        int r85 = 5;
    L50:
        int r19 = r72.getResourceId(r85, 0);
        String r20 = r72.getString(r85);
        r72.recycle();
    L52:
        if (r23.next() == 3) goto L54;
        j(r23);
        goto L52
    L54:
        r43.add(new C1190g(r17, r18, r19, r20, r21, r22));
        goto L20
    L49:
        r85 = 0;
        goto L50
    L37:
        r22 = false;
        goto L38
    L33:
        r83 = 2;
        goto L35
    L57:
        if (r43.isEmpty() == false) goto L79;
    L61:
        return null;
    L79:
        return new C1189f((C1190g[]) r43.toArray(new C1190g[0]));
    L60:
        j(r23);
        goto L61
    L64:
        throw new XmlPullParserException("No start tag found");
    }

    public static List i(Resources r8, int r9) {
        if (r9 == 0) goto L4;
        TypedArray r02 = r8.obtainTypedArray(r9);
    L11:
        th = move-exception;
        r02.recycle();
        throw th;
    L7:
        if (r02.length() != 0) goto L13;
        List r82 = Collections.emptyList();     // Catch: Throwable -> L11
        r02.recycle();
        return r82;
    L13:
        ArrayList r12 = new ArrayList();     // Catch: Throwable -> L11
        if (AbstractC1187d.a(r02, 0) != 1) goto L25;
        int r92 = 0;
    L17:
        if (r92 >= r02.length()) goto L29;
        int r32 = r02.getResourceId(r92, 0);     // Catch: Throwable -> L11
        if (r32 == 0) goto L24;
        String[] r33 = r8.getStringArray(r32);     // Catch: Throwable -> L11
        ArrayList r42 = new ArrayList();     // Catch: Throwable -> L11
        int r52 = r33.length;     // Catch: Throwable -> L11
        int r6 = 0;
    L21:
        if (r6 >= r52) goto L23;
        r42.add(Base64.decode(r33[r6], 0));     // Catch: Throwable -> L11
        r6 = r6 + 1;     // Catch: Throwable -> L11
        goto L21
    L23:
        r12.add(r42);     // Catch: Throwable -> L11
    L24:
        r92 = r92 + 1;     // Catch: Throwable -> L11
    L29:
        r02.recycle();
        return r12;
    L25:
        String[] r83 = r8.getStringArray(r9);     // Catch: Throwable -> L11
        ArrayList r93 = new ArrayList();     // Catch: Throwable -> L11
        int r34 = r83.length;     // Catch: Throwable -> L11
        int r43 = 0;
    L26:
        if (r43 >= r34) goto L28;
        r93.add(Base64.decode(r83[r43], 0));     // Catch: Throwable -> L11
        r43 = r43 + 1;     // Catch: Throwable -> L11
        goto L26
    L28:
        r12.add(r93);     // Catch: Throwable -> L11
        goto L29
    L4:
        return Collections.emptyList();
    }

    public static void j(XmlResourceParser r32) {
        int r02 = 1;
    L3:
        if (r02 <= 0) goto L11;
        int r12 = r32.next();
        if (r12 != 2) goto L7;
        r02 = r02 + 1;
        goto L3
    L7:
        if (r12 != 3) goto L3;
        r02 = r02 - 1;
        goto L3
    }

    public static float k() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }
}
