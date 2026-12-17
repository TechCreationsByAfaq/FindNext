package B;

import B0.InterfaceC0066p;
import B3.AbstractC0082g;
import B3.C0077b;
import E0.C0218v0;
import E0.i1;
import a.AbstractC0552a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Xml;
import android.widget.ImageView;
import c5.m0;
import com.google.android.gms.common.api.internal.AbstractC0853m;
import com.google.android.gms.internal.common.zzg;
import e2.C1011b;
import h.AbstractC1133a;
import i1.AbstractC1185b;
import i1.AbstractC1186c;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import l0.C1278f;
import l0.C1286n;
import l2.InterfaceC1298b;
import o.AbstractC1463p0;
import o.C1466r;
import org.xmlpull.v1.XmlPullParserException;
import r.AbstractC1586D;
import r.C1596e;
import s5.AbstractC1693g;
import x0.AbstractC1925n;
import x0.C1918g;
import x0.C1927p;

/* loaded from: classes.dex */
public final class K implements InterfaceC1298b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f293a;

    /* renamed from: b, reason: collision with root package name */
    public int f294b;

    /* renamed from: c, reason: collision with root package name */
    public Object f295c;

    /* renamed from: d, reason: collision with root package name */
    public Object f296d;

    public /* synthetic */ K(int r12, char r22) {
        this.f293a = r12;
    }

    public static K c(Resources r29, int r30, Resources.Theme r31) {
        int r32 = 7;
        XmlResourceParser r42 = r29.getXml(r30);
        AttributeSet r52 = Xml.asAttributeSet(r42);
    L3:
        int r6 = r42.next();
        if (r6 == 2) goto L7;
        if (r6 != 1) goto L3;
    L7:
        if (r6 != 2) goto L126;
        String r62 = r42.getName();
        r62.getClass();
        Object r9 = null;
        if (r62.equals("gradient") == false) goto L11;
        String r63 = r42.getName();
        if (r63.equals("gradient") == false) goto L124;
        TypedArray r22 = AbstractC1185b.g(r29, r31, r52, e1.a.f11191d);
        if (AbstractC1185b.d(r42, "startX") == true) goto L21;
        float r12 = 0.0f;
    L23:
        if (AbstractC1185b.d(r42, "startY") == true) goto L25;
        float r13 = 0.0f;
    L27:
        if (AbstractC1185b.d(r42, "endX") == true) goto L29;
        float r14 = 0.0f;
    L31:
        if (AbstractC1185b.d(r42, "endY") == true) goto L33;
        float r15 = 0.0f;
    L35:
        if (AbstractC1185b.d(r42, "centerX") == true) goto L37;
        float r64 = 0.0f;
    L39:
        if (AbstractC1185b.d(r42, "centerY") == true) goto L41;
        float r92 = 0.0f;
    L43:
        if (AbstractC1185b.d(r42, "type") == true) goto L45;
        int r11 = 0;
    L47:
        if (AbstractC1185b.d(r42, "startColor") == true) goto L49;
        int r7 = 0;
    L50:
        boolean r20 = AbstractC1185b.d(r42, "centerColor");
        if (AbstractC1185b.d(r42, "centerColor") == true) goto L53;
        int r8 = 0;
    L55:
        if (AbstractC1185b.d(r42, "endColor") == true) goto L57;
        int r33 = 0;
    L59:
        if (AbstractC1185b.d(r42, "tileMode") == true) goto L61;
        float r21 = r64;
        int r65 = 0;
    L63:
        if (AbstractC1185b.d(r42, "gradientRadius") == true) goto L65;
        float r222 = r92;
        float r10 = 0.0f;
    L66:
        r22.recycle();
        int r23 = r42.getDepth() + 1;
        float r232 = r10;
        ArrayList r93 = new ArrayList(20);
        float r24 = r15;
        ArrayList r152 = new ArrayList(20);
    L67:
        int r102 = r42.next();
        float r25 = r14;
        if (r102 == 1) goto L86;
        int r142 = r42.getDepth();
        float r26 = r13;
        if (r142 >= r23) goto L74;
        if (r102 != 3) goto L74;
    L88:
        if (r152.size() <= 0) goto L90;
        C0218v0 r02 = new C0218v0(r152, r93);
    L91:
        if (r02 != null) goto L96;
        if (r20 == false) goto L95;
        r02 = new C0218v0(r7, r8, r33);
        goto L96
    L95:
        r02 = new C0218v0(r7, r33);
    L96:
        if (r11 != 1) goto L98;
        float r103 = r21;
        float r94 = r222;
        if (r232 <= 0.0f) goto L122;
        if (r65 != 1) goto L113;
        Shader.TileMode r16 = Shader.TileMode.REPEAT;
    L118:
        Object r34 = new RadialGradient(r103, r94, r232, r02.f2129a, r02.f2130b, r16);
    L120:
        return new K(r34, 0, 7, null);
    L113:
        if (r65 == 2) goto L116;
        r16 = Shader.TileMode.CLAMP;
        goto L118
    L116:
        r16 = Shader.TileMode.MIRROR;
        goto L118
    L122:
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    L98:
        if (r11 != 2) goto L100;
        r34 = new SweepGradient(r21, r222, r02.f2129a, r02.f2130b);
        goto L120
    L100:
        if (r65 == 1) goto L105;
        if (r65 == 2) goto L104;
        Shader.TileMode r17 = Shader.TileMode.CLAMP;
    L106:
        r34 = new LinearGradient(r12, r26, r25, r24, r02.f2129a, r02.f2130b, r17);
        goto L120
    L104:
        r17 = Shader.TileMode.MIRROR;
        goto L106
    L105:
        r17 = Shader.TileMode.REPEAT;
        goto L106
    L90:
        r02 = null;
    L74:
        if (r102 != 2) goto L75;
        if (r142 > r23) goto L75;
        if (r42.getName().equals("item") == false) goto L75;
        TypedArray r104 = AbstractC1185b.g(r29, r31, r52, e1.a.f11192e);
        boolean r143 = r104.hasValue(0);
        boolean r19 = r104.hasValue(1);
        if (r143 == false) goto L85;
        if (r19 == false) goto L85;
        int r27 = r104.getColor(0, 0);
        float r28 = r104.getFloat(1, 0.0f);
        r104.recycle();
        r152.add(Integer.valueOf(r27));
        r93.add(Float.valueOf(r28));
    L85:
        throw new XmlPullParserException(r42.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    L75:
        r14 = r25;
        r13 = r26;
        goto L67
    L86:
        r26 = r13;
        goto L88
    L65:
        r222 = r92;
        r10 = r22.getFloat(5, 0.0f);
        goto L66
    L61:
        r21 = r64;
        r65 = r22.getInt(6, 0);
        goto L63
    L57:
        r33 = r22.getColor(1, 0);
        goto L59
    L53:
        r8 = r22.getColor(7, 0);
        goto L55
    L49:
        r7 = r22.getColor(0, 0);
        goto L50
    L45:
        r11 = r22.getInt(2, 0);
        goto L47
    L41:
        r92 = r22.getFloat(4, 0.0f);
        goto L43
    L37:
        r64 = r22.getFloat(3, 0.0f);
        goto L39
    L33:
        r15 = r22.getFloat(11, 0.0f);
        goto L35
    L29:
        r14 = r22.getFloat(10, 0.0f);
        goto L31
    L25:
        r13 = r22.getFloat(9, 0.0f);
        goto L27
    L21:
        r12 = r22.getFloat(8, 0.0f);
        goto L23
    L124:
        throw new XmlPullParserException(r42.getPositionDescription() + ": invalid gradient color tag " + r63);
    L11:
        if (r62.equals("selector") == false) goto L15;
        ColorStateList r03 = AbstractC1186c.b(r29, r42, r52, r31);
        return new K(r9, r03.getDefaultColor(), r32, r03);
    L15:
        throw new XmlPullParserException(r42.getPositionDescription() + ": unsupported complex color tag " + r62);
    L126:
        throw new XmlPullParserException("No start tag found");
    }

    public static K i(String r8) {
        boolean r02 = r8.startsWith("HTTP/1.");
        g5.l r12 = g5.l.f12189b;
        if (r02 == false) goto L19;
        int r52 = 9;
        if (r8.length() < 9) goto L17;
        if (r8.charAt(8) != ' ') goto L17;
        int r03 = r8.charAt(7) - '0';
        if (r03 != 0) goto L12;
    L21:
        int r6 = r52 + 3;
        if (r8.length() < r6) goto L37;
        int r04 = Integer.parseInt(r8.substring(r52, r6));     // Catch: NumberFormatException -> L34
        if (r8.length() > r6) goto L27;
        String r82 = "";
    L33:
        return new K(r12, r04, r82);
    L27:
        if (r8.charAt(r6) != ' ') goto L30;
        r82 = r8.substring(r52 + 4);
        goto L33
    L30:
        throw new ProtocolException("Unexpected status line: ".concat(r8));
    L35:
        throw new ProtocolException("Unexpected status line: ".concat(r8));
    L37:
        throw new ProtocolException("Unexpected status line: ".concat(r8));
    L12:
        if (r03 != 1) goto L15;
        r12 = g5.l.f12190c;
        goto L21
    L15:
        throw new ProtocolException("Unexpected status line: ".concat(r8));
    L17:
        throw new ProtocolException("Unexpected status line: ".concat(r8));
    L19:
        if (r8.startsWith("ICY ") == false) goto L39;
        r52 = 4;
        goto L21
    L39:
        throw new ProtocolException("Unexpected status line: ".concat(r8));
    }

    public void a() {
        ImageView r02 = (ImageView) this.f295c;
        Drawable r12 = r02.getDrawable();
        if (r12 == null) goto L5;
        AbstractC1463p0.a(r12);
    L5:
        if (r12 == null) goto L10;
        g5.b r22 = (g5.b) this.f296d;
        if (r22 == null) goto L11;
        C1466r.d(r12, r22, r02.getDrawableState());
        return;
    L11:
        return;
    }

    public void b(int r42) {
        if (r42 >= 0) goto L4;
    L6:
        StringBuilder r43 = f5.f.u("Index ", r42, ", size ");
        r43.append(this.f294b);
        throw new IndexOutOfBoundsException(r43.toString());
    L4:
        if (r42 >= this.f294b) goto L6;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public void d(C1918g r12) {
        ?? r02 = r12.f16734a;
        int r13 = r02.size();
        int r22 = 0;
        int r32 = 0;
    L3:
        x0.t r9 = (x0.t) this.f296d;
        if (r32 >= r13) goto L16;
        if (((C1927p) r02.get(r32)).b() == true) goto L8;
        r32 = r32 + 1;
        goto L3
    L8:
        if (this.f294b != 2) goto L14;
        InterfaceC0066p r03 = (InterfaceC0066p) this.f295c;
        if (r03 == null) goto L13;
        AbstractC1925n.i(r12, r03.P(0), new x0.s(r9, 0), true);
        goto L14
    L13:
        throw new IllegalStateException("layoutCoordinates not set");
    L14:
        this.f294b = 3;
        return;
    L16:
        InterfaceC0066p r14 = (InterfaceC0066p) this.f295c;
        if (r14 == null) goto L29;
        AbstractC1925n.i(r12, r14.P(0), new C1286n(12, this, r9), false);
        if (this.f294b != 2) goto L34;
        int r15 = r02.size();
    L21:
        if (r22 >= r15) goto L23;
        ((C1927p) r02.get(r22)).a();
        r22 = r22 + 1;
        goto L21
    L23:
        K.K r122 = r12.f16735b;
        if (r122 == null) goto L35;
        r122.f3186b = !r9.f16775c;
        return;
    L35:
        return;
    L34:
        return;
    L29:
        throw new IllegalStateException("layoutCoordinates not set");
    }

    public C0039h e(int r42) {
        b(r42);
        C0039h r02 = (C0039h) this.f296d;
        if (r02 == null) goto L8;
        int r12 = r02.f342b;
        int r22 = r02.f341a;
        if (r42 >= (r12 + r22)) goto L8;
        if (r22 > r42) goto L8;
        return r02;
    L8:
        U.d r03 = (U.d) this.f295c;
        int r43 = AbstractC0552a.s(r42, r03);
        C0039h r04 = (C0039h) r03.f6954a[r43];
        this.f296d = r04;
        return r04;
    }

    public boolean f() {
        if (((Shader) this.f295c) != null) goto L9;
        ColorStateList r02 = (ColorStateList) this.f296d;
        if (r02 == null) goto L9;
        if (r02.isStateful() == false) goto L9;
        return true;
    L9:
        return false;
    }

    public void g(AttributeSet r9, int r10) {
        ImageView r02 = (ImageView) this.f295c;
        Context r12 = r02.getContext();
        int[] r32 = AbstractC1133a.f12210f;
        C1278f r7 = C1278f.A(r12, r9, r32, r10);
        r1.N.g(r02, r02.getContext(), r32, r9, (TypedArray) r7.f13046b, r10);
        Drawable r92 = r02.getDrawable();     // Catch: Throwable -> L12
        TypedArray r13 = (TypedArray) r7.f13046b;
        if (r92 == null) goto L7;
    L14:
        if (r92 == null) goto L17;
        AbstractC1463p0.a(r92);     // Catch: Throwable -> L12
    L17:
        if (r13.hasValue(2) == false) goto L20;
        x1.f.c(r02, r7.p(2));     // Catch: Throwable -> L12
    L20:
        if (r13.hasValue(3) == false) goto L22;
        x1.f.d(r02, AbstractC1463p0.b(r13.getInt(3, -1), null));     // Catch: Throwable -> L12
    L22:
        r7.G();
        return;
    L7:
        int r22 = r13.getResourceId(1, -1);     // Catch: Throwable -> L12
        if (r22 == (-1)) goto L14;
        r92 = AbstractC1693g.C(r02.getContext(), r22);     // Catch: Throwable -> L12
        if (r92 == null) goto L14;
        r02.setImageDrawable(r92);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        r7.G();
        throw th;
    }

    @Override // l2.InterfaceC1298b
    public Object h() {
        j2.d r02 = ((j2.h) this.f295c).f12716d;
        int r12 = this.f294b + 1;
        r02.a((C1011b) this.f296d, r12, false);
        return null;
    }

    public double[] j() {
        Object[] r02 = (Object[]) this.f295c;
        int r22 = 0;
        int r32 = 0;
    L3:
        Object r42 = r02[r32];
        if (r42 == null) goto L6;
        int r43 = ((double[]) r42).length;
    L7:
        r22 = r22 + r43;
        if (r32 == 1) goto L10;
        r32 = r32 + 1;
        goto L3
    L10:
        double[] r23 = new double[r22];
        double[] r33 = (double[]) this.f296d;
        int r44 = 0;
        int r6 = 0;
        int r7 = 0;
    L11:
        Object r8 = r02[r44];
        if (r8 == null) goto L16;
        if (r6 >= r44) goto L15;
        int r9 = r44 - r6;
        System.arraycopy(r33, r6, r23, r7, r9);
        r7 = r7 + r9;
    L15:
        int r62 = ((double[]) r8).length;
        System.arraycopy(r8, 0, r23, r7, r62);
        r7 = r7 + r62;
        r6 = r44 + 1;
    L16:
        if (r44 == 1) goto L19;
        r44 = r44 + 1;
        goto L11
    L19:
        if (r6 >= 2) goto L21;
        System.arraycopy(r33, r6, r23, r7, 2 - r6);
    L21:
        return r23;
    L6:
        r43 = 1;
        goto L7
    }

    public void k(String r32, AbstractC0853m r42) {
        Map r02 = (Map) this.f295c;
        if (r02.containsKey(r32) == true) goto L8;
        r02.put(r32, r42);
        if (this.f294b <= 0) goto L10;
        new zzg(Looper.getMainLooper()).post(new m0(this, r42, r32));
        return;
    L10:
        return;
    L8:
        StringBuilder r12 = new StringBuilder(r32.length() + 59);
        r12.append("LifecycleCallback with tag ");
        r12.append(r32);
        r12.append(" already added to this fragment.");
        throw new IllegalArgumentException(r12.toString());
    }

    public void l(Bundle r42) {
        this.f294b = 1;
        this.f296d = r42;
        Iterator r02 = ((Map) this.f295c).entrySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L10;
        Map.Entry r12 = (Map.Entry) r02.next();
        AbstractC0853m r22 = (AbstractC0853m) r12.getValue();
        if (r42 == null) goto L8;
        Bundle r13 = r42.getBundle((String) r12.getKey());
    L9:
        r22.onCreate(r13);
        goto L4
    L8:
        r13 = null;
        goto L9
    }

    public void m(Bundle r52) {
        if (r52 == null) goto L8;
        Iterator r02 = ((Map) this.f295c).entrySet().iterator();
    L6:
        if (r02.hasNext() == false) goto L10;
        Map.Entry r12 = (Map.Entry) r02.next();
        Bundle r22 = new Bundle();
        ((AbstractC0853m) r12.getValue()).onSaveInstanceState(r22);
        r52.putBundle((String) r12.getKey(), r22);
        goto L6
    L10:
        return;
    }

    public String toString() {
        switch(this.f293a) {
            case 6: goto L30;
            case 7: goto L5;
            case 8: goto L6;
            default: goto L5;
        };
    L6:
        StringBuilder r02 = new StringBuilder();
        r02.append((String) this.f295c);
        r02.append("://");
        int r32 = -1;
        if (((String) this.f296d).indexOf(58) == (-1)) goto L9;
        r02.append('[');
        r02.append((String) this.f296d);
        r02.append(']');
    L10:
        int r12 = this.f294b;
        if (r12 != (-1)) goto L20;
        String r13 = (String) this.f295c;
        if (r13.equals("http") == false) goto L17;
        r12 = 80;
        goto L20
    L17:
        if (r13.equals("https") == false) goto L19;
        r12 = 443;
        goto L20
    L19:
        r12 = -1;
    L20:
        String r8 = (String) this.f295c;
        if (r8.equals("http") == false) goto L24;
        r32 = 80;
    L26:
        if (r12 == r32) goto L29;
        r02.append(':');
        r02.append(r12);
    L29:
        return r02.toString();
    L24:
        if (r8.equals("https") == false) goto L26;
        r32 = 443;
        goto L26
    L9:
        r02.append((String) this.f296d);
        goto L10
    L30:
        StringBuilder r03 = new StringBuilder();
        if (((g5.l) this.f295c) != g5.l.f12189b) goto L33;
        String r14 = "HTTP/1.0";
    L34:
        r03.append(r14);
        r03.append(' ');
        r03.append(this.f294b);
        String r22 = (String) this.f296d;
        if (r22 == null) goto L38;
        r03.append(' ');
        r03.append(r22);
    L38:
        return r03.toString();
    L33:
        r14 = "HTTP/1.1";
        goto L34
    L5:
        return super.toString();
    }

    public /* synthetic */ K(Object r12, int r22, int r32, Object r42) {
        this.f293a = r32;
        this.f295c = r12;
        this.f296d = r42;
        this.f294b = r22;
    }

    public K(g5.l r22, int r32, String r42) {
        this.f293a = 6;
        this.f295c = r22;
        this.f294b = r32;
        this.f296d = r42;
    }

    public K(x0.t r22) {
        this.f293a = 13;
        this.f296d = r22;
        this.f294b = 1;
    }

    public K(ImageView r22) {
        this.f293a = 11;
        this.f294b = 0;
        this.f295c = r22;
    }

    public K(H5.g r6, C.x r7) {
        this.f293a = 1;
        K r72 = r7.f875a;
        int r02 = r6.f2831a;
        if (r02 < 0) goto L17;
        int r62 = Math.min(r6.f2832b, r72.f294b - 1);
        if (r62 >= r02) goto L7;
        r.w r63 = AbstractC1586D.f15001a;
        kotlin.jvm.internal.l.e(r63, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f295c = r63;
        this.f296d = new Object[0];
        this.f294b = 0;
        return;
    L7:
        int r12 = (r62 - r02) + 1;
        this.f296d = new Object[r12];
        this.f294b = r02;
        r.w r22 = new r.w(r12);
        L r13 = new L(r02, r62, r22, this);
        r72.b(r02);
        r72.b(r62);
        if (r62 < r02) goto L15;
        U.d r73 = (U.d) r72.f295c;
        int r03 = AbstractC0552a.s(r02, r73);
        int r32 = ((C0039h) r73.f6954a[r03]).f341a;
    L10:
        if (r32 > r62) goto L12;
        C0039h r42 = (C0039h) r73.f6954a[r03];
        r13.invoke(r42);
        r32 = r32 + r42.f342b;
        r03 = r03 + 1;
        goto L10
    L12:
        this.f295c = r22;
        return;
    L15:
        throw new IllegalArgumentException(("toIndex (" + r62 + ") should be not smaller than fromIndex (" + r02 + ')').toString());
    L17:
        throw new IllegalStateException("negative nearestRange.first");
    }

    public K(AbstractC0082g r22, C0077b r32) {
        this.f293a = 2;
        this.f296d = r22;
        this.f294b = 0;
        this.f295c = r32;
    }

    public K(int r22) {
        this.f293a = 12;
        this.f294b = r22;
        this.f295c = new HashSet();
        this.f296d = new ArrayList();
    }

    public K(int r12, byte r22) {
        this.f293a = r12;
        switch(r12) {
            case 5: goto L8;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        this.f295c = new U.d(new C0039h[16]);
        return;
    L6:
        this.f295c = new Object[2];
        this.f296d = new double[2];
        return;
    L8:
        this.f295c = Collections.synchronizedMap(new C1596e(0));
        this.f294b = 0;
    }

    public K(i1 r22) {
        this.f293a = 3;
        this.f295c = r22;
    }
}
