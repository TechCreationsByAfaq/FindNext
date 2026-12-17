package I2;

import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.C0023q;
import A.C0027v;
import A.C0029x;
import A.l0;
import A.n0;
import B.G;
import B.I;
import B.K;
import B0.W;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import D0.d0;
import E0.Y;
import I.v;
import I0.e;
import I0.f;
import J0.j;
import K0.h;
import K0.o;
import K0.r;
import K0.u;
import N5.g;
import P.E0;
import P.W0;
import P.j1;
import P.r1;
import R0.i;
import R0.k;
import S.AbstractC0477j0;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0500w;
import S.H0;
import S.InterfaceC0473h0;
import S.P0;
import S.Q;
import S.X;
import T3.A;
import Y0.n;
import a.AbstractC0552a;
import a2.AbstractC0590j;
import a2.AbstractC0610o;
import a2.B;
import a2.C;
import a2.C0553A;
import a2.C0562c;
import a2.C0575f0;
import a2.C0586i;
import a2.C0602m;
import a2.C0622r0;
import a2.C0649y;
import a2.C0653z;
import a2.D;
import a2.J;
import a2.N1;
import a2.S;
import a2.X0;
import a2.c3;
import a2.d3;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b0.AbstractC0724l;
import b0.AbstractC0726n;
import b0.C0719g;
import b0.InterfaceC0722j;
import com.google.android.gms.common.api.internal.C0855o;
import com.google.android.gms.common.api.internal.C0857q;
import com.google.gson.JsonPrimitive;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.TileCacheBudget;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0998i;
import e0.C1003n;
import e0.InterfaceC1006q;
import f.C1100a;
import i1.AbstractC1185b;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import k0.C1244d;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import l0.AbstractC1288p;
import l0.C1279g;
import l0.C1289q;
import l0.C1292u;
import l0.F;
import l0.M;
import l0.U;
import n1.d;
import o5.C1511k;
import o5.C1513m;
import o5.C1515o;
import o5.EnumC1506f;
import o5.InterfaceC1505e;
import org.xmlpull.v1.XmlPullParserException;
import p5.AbstractC1546l;
import p5.AbstractC1547m;
import p5.AbstractC1557w;
import p5.C1553s;
import p5.C1555u;
import q0.AbstractC1568b;
import q0.C1567a;
import r.C1609r;
import r0.AbstractC1619G;
import r0.AbstractC1624b;
import r0.C1618F;
import r0.C1621I;
import r0.C1622J;
import r0.C1626d;
import r0.C1627e;
import r0.C1628f;
import s0.AbstractC1674b;
import s0.C1673a;
import s4.C1686c;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static Context f2995a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f2996b;

    /* renamed from: c, reason: collision with root package name */
    public static C1628f f2997c;

    /* renamed from: d, reason: collision with root package name */
    public static C1628f f2998d;

    /* renamed from: e, reason: collision with root package name */
    public static C1628f f2999e;

    /* renamed from: f, reason: collision with root package name */
    public static C1628f f3000f;

    public static final boolean A(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final boolean B(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final int C(k r22, int r32) {
        if (l.h(r22.f6251a, k.f6244b.f6251a) < 0) goto L5;
        boolean r23 = true;
    L6:
        boolean r33 = i.a(r32, 1);
        if (r33 == false) goto L10;
        if (r23 == false) goto L10;
        return 3;
    L10:
        if (r23 == true) goto L16;
        if (r33 == false) goto L17;
        return 2;
    L17:
        return 0;
    L16:
        return 1;
    L5:
        r23 = false;
        goto L6
    }

    public static Object D(String r32, Bundle r42) {
        if (Build.VERSION.SDK_INT >= 34) goto L5;
        Parcelable r33 = r42.getParcelable(r32);
        if (C1100a.class.isInstance(r33) == true) goto L11;
        return null;
    L11:
        return r33;
    L5:
        return d.a(r42, r32, C1100a.class);
    }

    public static final C1628f E() {
        C1628f r02 = f2999e;
        if (r02 == null) goto L5;
        return r02;
    L5:
        C1627e r03 = new C1627e("Outlined.PhoneAndroid", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r12 = AbstractC1619G.f15121a;
        U r13 = new U(C1292u.f13066b);
        P0 r22 = new P0(4);
        r22.j(16.0f, 1.0f);
        r22.h(8.0f, 1.0f);
        r22.d(6.34f, 1.0f, 5.0f, 2.34f, 5.0f, 4.0f);
        r22.n(16.0f);
        r22.e(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r22.g(8.0f);
        r22.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r22.h(19.0f, 4.0f);
        r22.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        r22.c();
        r22.j(17.0f, 18.0f);
        r22.h(7.0f, 18.0f);
        r22.h(7.0f, 4.0f);
        r22.g(10.0f);
        r22.n(14.0f);
        r22.c();
        r22.j(14.0f, 21.0f);
        r22.g(-4.0f);
        r22.n(-1.0f);
        r22.g(4.0f);
        r22.n(1.0f);
        r22.c();
        C1627e.a(r03, r22.f6391b, r13);
        C1628f r04 = r03.b();
        f2999e = r04;
        return r04;
    }

    public static File F(Context r52) {
        File r53 = r52.getCacheDir();
        if (r53 != null) goto L5;
        return null;
    L5:
        String r12 = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        int r22 = 0;
    L7:
        if (r22 >= 100) goto L13;
        File r32 = new File(r53, r12 + r22);
        if (r32.createNewFile() == false) goto L12;
        return r32;
    L12:
        r22 = r22 + 1;
        goto L7
    L13:
        return null;
    }

    public static final boolean G(long r22) {
        long r23 = (r22 & 9187343241974906880L) ^ 9187343241974906880L;
        long r02 = r23 - 4294967297L;
        if ((((~r23) & r02) & (-9223372034707292160L)) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean H(byte r12) {
        if (r12 <= (-65)) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean I(long r22) {
        if ((r22 & 9223372034707292159L) == 9205357640488583168L) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean J(long r22) {
        if ((r22 & 9223372034707292159L) != 9205357640488583168L) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1505e K(B5.a r22) {
        EnumC1506f[] r02 = EnumC1506f.f14125a;
        C1513m r03 = C1513m.f14136a;
        C1515o r12 = new C1515o();
        r12.f14138a = (m) r22;
        r12.f14139b = r03;
        return r12;
    }

    public static C1511k L(B5.a r12) {
        l.g(r12, "initializer");
        return new C1511k(r12);
    }

    public static MappedByteBuffer M(Context r8, Uri r9) {
        ParcelFileDescriptor r82 = r8.getContentResolver().openFileDescriptor(r9, "r", null);     // Catch: IOException -> L26
        if (r82 != null) goto L29;
        if (r82 == null) goto L7;
        r82.close();     // Catch: IOException -> L26
    L7:
        return null;
    L29:
        FileInputStream r92 = new FileInputStream(r82.getFileDescriptor());     // Catch: Throwable -> L13
        FileChannel r22 = r92.getChannel();     // Catch: Throwable -> L15
        long r6 = r22.size();     // Catch: Throwable -> L15
        MappedByteBuffer r12 = r22.map(FileChannel.MapMode.READ_ONLY, 0, r6);     // Catch: Throwable -> L15
        r92.close();     // Catch: Throwable -> L13
        r82.close();     // Catch: IOException -> L26
        return r12;
    L15:
        th = move-exception;
        r92.close();     // Catch: Throwable -> L18
    L20:
        throw th;     // Catch: Throwable -> L13
    L18:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r82.close();     // Catch: Throwable -> L23
    L25:
        throw th;     // Catch: IOException -> L26
    L23:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L26
    L26:
        return null;
    }

    public static final AbstractC1568b N(int r52, C0488p r53) {
        Context r32 = (Context) r53.k(AndroidCompositionLocals_androidKt.f9091b);
        r53.k(AndroidCompositionLocals_androidKt.f9090a);
        Resources r42 = r32.getResources();
        e r54 = (e) r53.k(AndroidCompositionLocals_androidKt.f9093d);
        monitor-enter(r54);
        TypedValue r6 = (TypedValue) r54.f2933a.f(r52);     // Catch: Throwable -> L8
        if (r6 != null) goto L10;
        r6 = new TypedValue();     // Catch: Throwable -> L8
        r42.getValue(r52, r6, true);     // Catch: Throwable -> L8
        C1609r r7 = r54.f2933a;     // Catch: Throwable -> L8
        int r8 = r7.d(r52);     // Catch: Throwable -> L8
        Object[] r9 = r7.f15051c;     // Catch: Throwable -> L8
        Object r10 = r9[r8];     // Catch: Throwable -> L8
        r7.f15050b[r8] = r52;     // Catch: Throwable -> L8
        r9[r8] = r6;     // Catch: Throwable -> L8
    L10:
        monitor-exit(r54);
        CharSequence r55 = r6.string;
        if (r55 != null) goto L14;
    L207:
        r53.T(-802884675);
        Object r22 = r32.getTheme();
        boolean r23 = r53.f(r22) | (r53.f(r55) | r53.d(r52));
        Object r33 = r53.I();
        if (r23 == true) goto L223;
        if (r33 == C0480l.f6456a) goto L223;
    L214:
        C1279g r34 = (C1279g) r33;
        C1567a r02 = new C1567a(r34, g(r34.f13048a.getWidth(), r34.f13048a.getHeight()));
        r53.p(false);
        return r02;
    L223:
        Drawable r03 = r42.getDrawable(r52, null);     // Catch: Exception -> L216
        l.e(r03, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");     // Catch: Exception -> L216
        r33 = new C1279g(((BitmapDrawable) r03).getBitmap());     // Catch: Exception -> L216
        r53.c0(r33);
    L216:
        e = move-exception;
        throw new f("Error attempting to load resource: " + r55, e);
    L14:
        if (K5.f.n0(r55, ".xml") != true) goto L207;
        r53.T(-803040357);
        Resources.Theme r35 = r32.getTheme();
        int r56 = r6.changingConfigurations;
        I0.d r62 = (I0.d) r53.k(AndroidCompositionLocals_androidKt.f9092c);
        I0.c r92 = new I0.c(r35, r52);
        WeakReference r102 = (WeakReference) r62.f2932a.get(r92);
        if (r102 == null) goto L18;
        I0.b r103 = (I0.b) r102.get();
    L19:
        if (r103 != null) goto L206;
        XmlResourceParser r04 = r42.getXml(r52);
        int r104 = r04.next();
    L22:
        if (r104 == 2) goto L25;
        if (r104 == 1) goto L25;
        r104 = r04.next();
    L25:
        if (r104 != 2) goto L205;
        if (l.c(r04.getName(), "vector") == false) goto L203;
        AttributeSet r105 = Xml.asAttributeSet(r04);
        C1673a r12 = new C1673a(r04);
        TypedArray r13 = AbstractC1185b.g(r42, r35, r105, AbstractC1674b.f15427a);
        r12.b(r13.getChangingConfigurations());
        if (AbstractC1185b.d(r04, "autoMirrored") == true) goto L31;
        boolean r25 = false;
    L32:
        r12.b(r13.getChangingConfigurations());
        float r20 = r12.a(r13, "viewportWidth", 7, 0.0f);
        float r21 = r12.a(r13, "viewportHeight", 8, 0.0f);
        if (r20 <= 0.0f) goto L201;
        if (r21 <= 0.0f) goto L199;
        int r14 = 3;
        float r16 = r13.getDimension(3, 0.0f);
        r12.b(r13.getChangingConfigurations());
        float r72 = r13.getDimension(2, 0.0f);
        r12.b(r13.getChangingConfigurations());
        if (r13.hasValue(1) == false) goto L46;
        TypedValue r82 = new TypedValue();
        r13.getValue(1, r82);
        if (r82.type != 2) goto L42;
        long r17 = C1292u.g;
    L41:
        long r222 = r17;
        int r24 = r13.getInt(6, -1);
        r12.b(r13.getChangingConfigurations());
        if (r24 == (-1)) goto L53;
        if (r24 == 3) goto L58;
        if (r24 == 5) goto L53;
        if (r24 == 9) goto L57;
        switch(r24) {
            case 14: goto L56;
            case 15: goto L55;
            case 16: goto L54;
            default: goto L53;
        };
    L54:
        int r242 = 12;
    L59:
        float r18 = r16 / r42.getDisplayMetrics().density;
        float r19 = r72 / r42.getDisplayMetrics().density;
        r13.recycle();
        C1627e r26 = new C1627e(null, r18, r19, r20, r21, r222, r242, r25, 1);
        int r73 = 0;
    L61:
        if (r04.getEventType() == 1) goto L66;
        if (r04.getDepth() < 1) goto L65;
    L67:
        XmlResourceParser r83 = r12.f15424a;
        int r132 = r83.getEventType();
        if (r132 == 2) goto L84;
        if (r132 == r14) goto L72;
        XmlResourceParser r243 = r04;
        Resources.Theme r15 = r35;
        int r232 = r56;
        I0.d r223 = r62;
        I0.c r212 = r92;
        char r142 = 65535;
        char r152 = '\t';
        C1627e r63 = r26;
    L196:
        r243.next();
        r35 = r15;
        r26 = r63;
        r92 = r212;
        r62 = r223;
        r56 = r232;
        r04 = r243;
        r14 = 3;
        goto L61
    L72:
        if ("group".equals(r83.getName()) == false) goto L82;
        int r84 = 1;
        int r74 = r73 + 1;
        int r11 = 0;
    L74:
        if (r11 >= r74) goto L80;
        if (r26.f15180k == true) goto L78;
        ArrayList r133 = r26.f15179i;
        C1626d r153 = (C1626d) r133.remove(r133.size() - r84);
        ((C1626d) r133.get(r133.size() - 1)).j.add(new C1618F(r153.f15164a, r153.f15165b, r153.f15166c, r153.f15167d, r153.f15168e, r153.f15169f, r153.g, r153.f15170h, r153.f15171i, r153.j));
        r11 = r11 + 1;
        r84 = 1;
        r74 = r74;
        r92 = r92;
        r62 = r62;
        r56 = r56;
        r04 = r04;
        r26 = r26;
        r35 = r35;
        goto L74
    L78:
        D5.b.P("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    L80:
        r243 = r04;
        r232 = r56;
        r223 = r62;
        r212 = r92;
        r63 = r26;
        r15 = r35;
        r73 = 0;
    L81:
        r142 = 65535;
        r152 = '\t';
        goto L196
    L82:
        r243 = r04;
        r232 = r56;
        r223 = r62;
        r212 = r92;
        r63 = r26;
        r15 = r35;
        goto L81
    L84:
        r243 = r04;
        C1627e r252 = r26;
        Resources.Theme r262 = r35;
        r232 = r56;
        r223 = r62;
        r212 = r92;
        String r05 = r83.getName();
        if (r05 == null) goto L95;
        int r110 = r05.hashCode();
        List r36 = C1553s.f14914a;
        C2.f r37 = r12.f15426c;
        if (r110 != (-1649314686)) goto L89;
        r63 = r252;
        r15 = r262;
        r142 = 65535;
        r152 = '\t';
        if (r05.equals("clip-path") == false) goto L196;
        TypedArray r06 = AbstractC1185b.g(r42, r15, r105, AbstractC1674b.f15430d);
        r12.b(r06.getChangingConfigurations());
        String r85 = r06.getString(0);
        r12.b(r06.getChangingConfigurations());
        if (r85 != null) goto L185;
        String r38 = "";
    L186:
        String r57 = r06.getString(1);
        r12.b(r06.getChangingConfigurations());
        if (r57 != null) goto L190;
        int r27 = AbstractC1619G.f15121a;
    L189:
        List r46 = r36;
        r06.recycle();
        if (r63.f15180k == true) goto L194;
        r63.f15179i.add(new C1626d(r38, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, r46, 512));
        r73 = r73 + 1;
        goto L196
    L194:
        D5.b.P("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    L190:
        r36 = C2.f.s(r37, r57);
        goto L189
    L185:
        r38 = r85;
        goto L186
    L89:
        if (r110 != 3433509) goto L91;
        r63 = r252;
        r15 = r262;
        if (r05.equals("path") == false) goto L81;
        TypedArray r07 = AbstractC1185b.g(r42, r15, r105, AbstractC1674b.f15429c);
        r12.b(r07.getChangingConfigurations());
        if (AbstractC1185b.d(r83, "pathData") == false) goto L177;
        String r112 = r07.getString(0);
        r12.b(r07.getChangingConfigurations());
        if (r112 != null) goto L114;
        String r382 = "";
    L115:
        String r86 = r07.getString(2);
        r12.b(r07.getChangingConfigurations());
        if (r86 != null) goto L119;
        int r28 = AbstractC1619G.f15121a;
    L118:
        List r39 = r36;
        K r29 = AbstractC1185b.b(r07, r12.f15424a, r15, "fillColor", 1);
        r12.b(r07.getChangingConfigurations());
        float r422 = r12.a(r07, "fillAlpha", 12, 1.0f);
        if (AbstractC1185b.d(r12.f15424a, "strokeLineCap") == true) goto L123;
        int r310 = -1;
    L124:
        r12.b(r07.getChangingConfigurations());
        if (r310 != 0) goto L127;
        int r134 = 2;
    L130:
        int r462 = 0;
    L135:
        if (AbstractC1185b.d(r12.f15424a, "strokeLineJoin") == true) goto L137;
        int r311 = -1;
        r142 = 65535;
        r152 = '\t';
    L138:
        r12.b(r07.getChangingConfigurations());
        if (r311 != 0) goto L141;
        int r47 = 0;
    L145:
        float r48 = r12.a(r07, "strokeMiterLimit", 10, 1.0f);
        K r312 = AbstractC1185b.b(r07, r12.f15424a, r15, "strokeColor", 3);
        r12.b(r07.getChangingConfigurations());
        float r44 = r12.a(r07, "strokeAlpha", 11, 1.0f);
        float r45 = r12.a(r07, "strokeWidth", 4, 1.0f);
        float r50 = r12.a(r07, "trimPathEnd", 6, 1.0f);
        float r51 = r12.a(r07, "trimPathOffset", 7, 0.0f);
        float r49 = r12.a(r07, "trimPathStart", 5, 0.0f);
        if (AbstractC1185b.d(r12.f15424a, "fillType") == true) goto L148;
        int r162 = 0;
    L149:
        r12.b(r07.getChangingConfigurations());
        r07.recycle();
        Shader r08 = (Shader) r29.f295c;
        if (r08 == null) goto L153;
    L154:
        if (r08 == null) goto L156;
        AbstractC1288p r41 = new C1289q(r08);
    L158:
        Shader r09 = (Shader) r312.f295c;
        if (r09 == null) goto L162;
    L163:
        if (r09 == null) goto L165;
        AbstractC1288p r43 = new C1289q(r09);
    L167:
        if (r162 != 0) goto L169;
        int r40 = 0;
    L171:
        if (r63.f15180k == true) goto L174;
        ArrayList r010 = r63.f15179i;
        ((C1626d) r010.get(r010.size() - 1)).j.add(new C1622J(r382, r39, r40, r41, r422, r43, r44, r45, r462, r47, r48, r49, r50, r51));
        goto L196
    L174:
        D5.b.P("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    L169:
        r40 = 1;
        goto L171
    L165:
        r43 = new U(M.c(r312.f294b));
        goto L167
    L162:
        if (r312.f294b != 0) goto L163;
        r43 = null;
        goto L167
    L156:
        r41 = new U(M.c(r29.f294b));
        goto L158
    L153:
        if (r29.f294b != 0) goto L154;
        r41 = null;
        goto L158
    L148:
        r162 = r07.getInt(13, 0);
        goto L149
    L141:
        if (r311 == 1) goto L143;
        r47 = r134;
        goto L145
    L143:
        r47 = 1;
        goto L145
    L137:
        r142 = 65535;
        r152 = '\t';
        r311 = r07.getInt(9, -1);
        goto L138
    L127:
        if (r310 == 1) goto L132;
        r134 = 2;
        if (r310 != 2) goto L130;
        r462 = 2;
        goto L135
    L132:
        r134 = 2;
        r462 = 1;
        goto L135
    L123:
        r310 = r07.getInt(8, -1);
        goto L124
    L119:
        r36 = C2.f.s(r37, r86);
        goto L118
    L114:
        r382 = r112;
        goto L115
    L177:
        throw new IllegalArgumentException("No path data available");
    L91:
        if (r110 != 98629247) goto L95;
        if (r05.equals("group") == false) goto L95;
        r15 = r262;
        TypedArray r011 = AbstractC1185b.g(r42, r15, r105, AbstractC1674b.f15428b);
        r12.b(r011.getChangingConfigurations());
        float r292 = r12.a(r011, "rotation", 5, 0.0f);
        float r30 = r011.getFloat(1, 0.0f);
        r12.b(r011.getChangingConfigurations());
        float r31 = r011.getFloat(2, 0.0f);
        r12.b(r011.getChangingConfigurations());
        float r322 = r12.a(r011, "scaleX", 3, 1.0f);
        float r332 = r12.a(r011, "scaleY", 4, 1.0f);
        float r342 = r12.a(r011, "translateX", 6, 0.0f);
        float r352 = r12.a(r011, "translateY", 7, 0.0f);
        String r58 = r011.getString(0);
        r12.b(r011.getChangingConfigurations());
        if (r58 != null) goto L99;
        String r282 = "";
    L100:
        r011.recycle();
        int r012 = AbstractC1619G.f15121a;
        r63 = r252;
        if (r63.f15180k == true) goto L103;
        r63.f15179i.add(new C1626d(r282, r292, r30, r31, r322, r332, r342, r352, r36, 512));
        goto L81
    L103:
        D5.b.P("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    L99:
        r282 = r58;
    L95:
        r63 = r252;
        r15 = r262;
        goto L81
    L65:
        if (r04.getEventType() != r14) goto L67;
    L66:
        I0.d r224 = r62;
        I0.c r213 = r92;
        r103 = new I0.b(r26.b(), r56);
        r224.f2932a.put(r213, new WeakReference(r103));
        goto L206
    L55:
        r242 = 14;
        goto L59
    L56:
        r242 = 13;
        goto L59
    L57:
        r242 = 9;
        goto L59
    L58:
        r242 = 3;
    L53:
        r242 = 5;
        goto L59
    L42:
        ColorStateList r87 = AbstractC1185b.a(r13, r04, r35);
        r12.b(r13.getChangingConfigurations());
        if (r87 == null) goto L45;
        r17 = M.c(r87.getDefaultColor());
        goto L41
    L45:
        r17 = C1292u.g;
        goto L41
    L46:
        r17 = C1292u.g;
        goto L41
    L199:
        throw new XmlPullParserException(r13.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
    L201:
        throw new XmlPullParserException(r13.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
    L31:
        r25 = r13.getBoolean(5, false);
        goto L32
    L203:
        throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
    L205:
        throw new XmlPullParserException("No start tag found");
    L206:
        C1621I r013 = AbstractC1624b.c(r103.f2928a, r53);
        r53.p(false);
        return r013;
    L18:
        r103 = null;
    L8:
        th = move-exception;
        throw th;
    }

    public static final float O(long r42, float r6, Y0.b r7) {
        long r02 = Y0.m.b(r42);
        if (n.a(r02, 4294967296L) == false) goto L10;
        if (r7.n() <= 1.05d) goto L15;
        float r43 = Y0.m.c(r42) / Y0.m.c(r7.W(r6));
    L14:
        return r43 * r6;
    L15:
        return r7.Q(r42);
    L10:
        if (n.a(r02, 8589934592L) == false) goto L12;
        r43 = Y0.m.c(r42);
        goto L14
    L12:
        return Float.NaN;
    }

    public static final void R(Spannable r22, long r32, int r52, int r6) {
        if (r32 == 16) goto L6;
        r22.setSpan(new ForegroundColorSpan(M.D(r32)), r52, r6, 33);
        return;
    }

    public static final void S(Spannable r6, long r7, Y0.b r9, int r10, int r11) {
        long r02 = Y0.m.b(r7);
        if (n.a(r02, 4294967296L) == false) goto L6;
        r6.setSpan(new AbsoluteSizeSpan(D5.b.M(r9.Q(r7)), false), r10, r11, 33);
        return;
    L6:
        if (n.a(r02, 8589934592L) == false) goto L10;
        r6.setSpan(new RelativeSizeSpan(Y0.m.c(r7)), r10, r11, 33);
        return;
    }

    public static final void T(Spannable r22, T0.b r32, int r42, int r52) {
        if (r32 != null) goto L4;
        return;
    L4:
        if (Build.VERSION.SDK_INT < 24) goto L7;
        Object r33 = V0.a.f7081a.a(r32);
    L11:
        r22.setSpan(r33, r42, r52, 33);
        return;
    L7:
        if (r32.f6862a.isEmpty() == false) goto L9;
        T0.a r34 = T0.d.f6864a.d().c();
    L10:
        r33 = new LocaleSpan(r34.f6860a);
        goto L11
    L9:
        r34 = r32.c();
        goto L10
    }

    public static Set U(Object... r42) {
        int r02 = r42.length;
        if (r02 == 0) goto L11;
        int r12 = 0;
        if (r02 == 1) goto L9;
        LinkedHashSet r03 = new LinkedHashSet(AbstractC1557w.X(r42.length));
        int r22 = r42.length;
    L7:
        if (r12 >= r22) goto L14;
        r03.add(r42[r12]);
        r12 = r12 + 1;
        goto L7
    L14:
        return r03;
    L9:
        Set r04 = Collections.singleton(r42[0]);
        l.f(r04, "singleton(...)");
        return r04;
    L11:
        return C1555u.f14916a;
    }

    public static final long V(long r32) {
        return AbstractC0552a.r((int) (r32 >> 32), (int) (r32 & 4294967295L));
    }

    public static void W(Object r22, String r32, boolean r42) {
        if (r42 == false) goto L5;
        return;
    L5:
        throw new f(D5.b.F(r32, new Object[]{r22}));
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [B5.a, kotlin.jvm.internal.m] */
    public static final void X(o r11, int r12, j r13) {
        U.d r02 = new U.d(new o[16]);
        List r112 = r11.g(false, false);
    L3:
        r02.d(r02.f6956c, r112);
    L5:
        if (r02.m() == false) goto L33;
        o r113 = (o) r02.o(r02.f6956c - 1);
        if (Y.v(r113) == false) goto L5;
        u r22 = r.f3409i;
        K0.j r32 = r113.f3377d;
        LinkedHashMap r42 = r32.f3366a;
        if (r42.containsKey(r22) == true) goto L5;
        d0 r23 = r113.c();
        Object r52 = null;
        if (r23 == null) goto L31;
        C1244d r6 = W.e(r23);
        int r8 = Math.round(r6.f12875a);
        int r9 = Math.round(r6.f12876b);
        int r10 = Math.round(r6.f12877c);
        int r62 = Math.round(r6.f12878d);
        Y0.i r7 = new Y0.i(r8, r9, r10, r62);
        if (r8 >= r10) goto L5;
        if (r9 >= r62) goto L5;
        Object r33 = r32.f3366a.get(K0.i.f3346e);
        if (r33 != null) goto L20;
        r33 = null;
    L20:
        B5.e r34 = (B5.e) r33;
        Object r43 = r42.get(r.f3415p);
        if (r43 == null) goto L24;
        r52 = r43;
    L24:
        h r53 = (h) r52;
        if (r34 == null) goto L30;
        if (r53 == null) goto L30;
        if (((Number) r53.f3340b.invoke()).floatValue() <= 0.0f) goto L30;
        int r35 = r12 + 1;
        r13.invoke(new J0.l(r113, r35, r7, r23));
        X(r113, r35, r13);
    L30:
        r112 = r113.g(false, false);
        goto L3
    L31:
        D5.b.Q("Expected semantics node to have a coordinator.");
        throw null;
    }

    public static Value Y(Object r52) {
        l.g(r52, "value");
        if ((r52 instanceof Value) == false) goto L6;
        return (Value) r52;
    L6:
        if ((r52 instanceof C1686c) == false) goto L9;
        return (Value) r52;
    L9:
        if ((r52 instanceof TileCacheBudget) == false) goto L24;
        TileCacheBudget r53 = (TileCacheBudget) r52;
        HashMap r02 = new HashMap();
        TileCacheBudget.Type r12 = r53.getTypeInfo();
        if (r12 != null) goto L13;
        int r13 = -1;
    L15:
        if (r13 != 1) goto L17;
        r02.put("megabytes", new Value(r53.getTileCacheBudgetInMegabytes().getSize()));
    L151:
        return new Value(r02);
    L17:
        if (r13 != 2) goto L20;
        r02.put("tiles", new Value(r53.getTileCacheBudgetInTiles().getSize()));
        goto L151
    L20:
        throw new MapboxStyleException("Failed to parse TileCacheBudget: " + r53);
    L13:
        r13 = x4.d.f16989a[r12.ordinal()];
        goto L15
    L24:
        if ((r52 instanceof Integer) == false) goto L28;
        Value r03 = new Value(((Number) r52).intValue());
    L152:
        return r03;
    L28:
        if ((r52 instanceof String) == false) goto L31;
        r03 = new Value((String) r52);
        goto L152
    L31:
        if ((r52 instanceof Boolean) == false) goto L34;
        r03 = new Value(((Boolean) r52).booleanValue());
        goto L152
    L34:
        if ((r52 instanceof Double) == false) goto L43;
        Number r54 = (Number) r52;
        double r04 = r54.doubleValue();
        if (Double.isInfinite(r04) == true) goto L41;
        if (Double.isNaN(r04) == true) goto L41;
        r03 = new Value(r54.doubleValue());
    L41:
        throw new IllegalArgumentException("Value can not be Double.NaN, Double.POSITIVE_INFINITY or Double.NEGATIVE_INFINITY");
    L43:
        if ((r52 instanceof Float) == false) goto L52;
        float r05 = ((Number) r52).floatValue();
        if (Float.isInfinite(r05) == true) goto L50;
        if (Float.isNaN(r05) == true) goto L50;
        r03 = new Value(r5.floatValue());
    L50:
        throw new IllegalArgumentException("Value can not be Float.NaN, Float.POSITIVE_INFINITY or Float.NEGATIVE_INFINITY");
    L52:
        if ((r52 instanceof Long) == false) goto L54;
        r03 = new Value(((Number) r52).longValue());
        goto L152
    L54:
        int r14 = 0;
        if ((r52 instanceof int[]) == false) goto L61;
        int[] r55 = (int[]) r52;
        ArrayList r06 = new ArrayList(r55.length);
        int r22 = r55.length;
    L57:
        if (r14 >= r22) goto L153;
        r06.add(Y(Long.valueOf(r55[r14])));
        r14 = r14 + 1;
        goto L57
    L153:
        return new Value(r06);
    L61:
        if ((r52 instanceof boolean[]) == false) goto L67;
        boolean[] r56 = (boolean[]) r52;
        ArrayList r07 = new ArrayList(r56.length);
        int r23 = r56.length;
    L63:
        if (r14 >= r23) goto L154;
        r07.add(Y(Boolean.valueOf(r56[r14])));
        r14 = r14 + 1;
        goto L63
    L154:
        return new Value(r07);
    L67:
        if ((r52 instanceof double[]) == false) goto L73;
        double[] r57 = (double[]) r52;
        ArrayList r08 = new ArrayList(r57.length);
        int r24 = r57.length;
    L69:
        if (r14 >= r24) goto L155;
        r08.add(Y(Double.valueOf(r57[r14])));
        r14 = r14 + 1;
        goto L69
    L155:
        return new Value(r08);
    L73:
        if ((r52 instanceof float[]) == false) goto L79;
        float[] r58 = (float[]) r52;
        ArrayList r09 = new ArrayList(r58.length);
        int r25 = r58.length;
    L75:
        if (r14 >= r25) goto L156;
        r09.add(Y(Double.valueOf(r58[r14])));
        r14 = r14 + 1;
        goto L75
    L156:
        return new Value(r09);
    L79:
        if ((r52 instanceof long[]) == false) goto L85;
        long[] r59 = (long[]) r52;
        ArrayList r010 = new ArrayList(r59.length);
        int r26 = r59.length;
    L81:
        if (r14 >= r26) goto L157;
        r010.add(Y(Long.valueOf(r59[r14])));
        r14 = r14 + 1;
        goto L81
    L157:
        return new Value(r010);
    L85:
        if ((r52 instanceof Object[]) == false) goto L95;
        Object[] r510 = (Object[]) r52;
        ArrayList r011 = new ArrayList(r510.length);
        int r32 = r510.length;
    L87:
        if (r14 >= r32) goto L158;
        Object r42 = r510[r14];
        if (r42 == null) goto L91;
        Value r43 = Y(r42);
    L92:
        r011.add(r43);
        r14 = r14 + 1;
        goto L87
    L91:
        r43 = null;
        goto L92
    L158:
        return new Value(r011);
    L95:
        if ((r52 instanceof List) == false) goto L106;
        Iterable r511 = (Iterable) r52;
        ArrayList r012 = new ArrayList(AbstractC1547m.i0(r511));
        Iterator r512 = r511.iterator();
    L98:
        if (r512.hasNext() == false) goto L159;
        Object r15 = r512.next();
        if (r15 == null) goto L102;
        Value r16 = Y(r15);
    L103:
        r012.add(r16);
        goto L98
    L102:
        r16 = null;
        goto L103
    L159:
        return new Value(r012);
    L106:
        if ((r52 instanceof HashMap) == false) goto L118;
        HashMap r013 = new HashMap();
        HashMap r513 = (HashMap) r52;
        Set r17 = r513.keySet();
        l.f(r17, "castedValue.keys");
        Iterator r18 = r17.iterator();
    L109:
        if (r18.hasNext() == false) goto L116;
        String r27 = (String) r18.next();
        l.f(r27, "key");
        Object r33 = r513.get(r27);
        l.d(r33);
        r013.put(r27, Y(r33));
    L113:
        th = move-exception;
        throw th;
    L116:
        return new Value(r013);
    L118:
        if ((r52 instanceof JsonPrimitive) == false) goto L134;
        JsonPrimitive r014 = (JsonPrimitive) r52;
        if (r014.isBoolean() == false) goto L124;
        return new Value(r014.getAsBoolean());
    L124:
        if (r014.isNumber() == false) goto L128;
        return new Value(r014.getAsDouble());
    L128:
        if (r014.isString() == false) goto L132;
        return new Value(r014.getAsString());
    L132:
        throw new IllegalArgumentException("Failed to parse JsonPrimitive: " + r52);
    L134:
        throw new UnsupportedOperationException("Wrapping \"" + r52.getClass().getSimpleName() + "\" is not supported.");
    }

    public static final void a(final String r27, final long r28, final float r30, final String r31, C0488p r32, final int r33) {
        r32.U(1890391586);
        if (r32.f(r27) == false) goto L5;
        int r7 = 4;
    L6:
        int r72 = r33 | r7;
        if (r32.e(r28) == false) goto L9;
        int r8 = 32;
    L10:
        int r73 = r72 | r8;
        if (r32.f(r31) == false) goto L13;
        int r82 = 2048;
    L14:
        int r74 = r73 | r82;
        if ((r74 & 1171) == 1170) goto L17;
    L20:
        Context r83 = (Context) r32.k(AndroidCompositionLocals_androidKt.f9091b);
        r32.T(1352817701);
        if ((r74 & 7168) != 2048) goto L23;
        boolean r9 = true;
    L24:
        boolean r92 = r9 | r32.h(r83);
        Object r10 = r32.I();
        Object r11 = C0480l.f6456a;
        if (r92 == true) goto L27;
        if (r10 == r11) goto L27;
    L28:
        B5.e r102 = (B5.e) r10;
        r32.p(false);
        Object r84 = r32.I();
        if (r84 != r11) goto L31;
        r84 = C0464d.M(null, Q.f6396f);
        r32.c0(r84);
    L31:
        X r85 = (X) r84;
        boolean r93 = r32.h(r102);
        Object r14 = r32.I();
        if (r93 == true) goto L34;
        if (r14 == r11) goto L34;
    L35:
        C0464d.f((B5.e) r14, r32, r31);
        InterfaceC1006q r6 = androidx.compose.foundation.a.a(AbstractC0984a.n(androidx.compose.foundation.layout.c.i(C1003n.f11167a, r30), F.e.f2236a), new F(AbstractC1546l.e0(new C1292u[]{new C1292u(C1292u.b(0.72f, r28)), new C1292u(r28)}), 0, 9187343241974906880L));
        B0.F r94 = AbstractC0019m.e(C0991b.f11144e, false);
        int r103 = r32.f6496P;
        InterfaceC0473h0 r112 = r32.m();
        InterfaceC1006q r62 = AbstractC0990a.d(r32, r6);
        InterfaceC0129k.g.getClass();
        B5.a r13 = C0128j.f1283b;
        r32.W();
        if (r32.f6495O == false) goto L38;
        r32.l(r13);
    L39:
        C0464d.T(C0128j.f1287f, r32, r94);
        C0464d.T(C0128j.f1286e, r32, r112);
        C0126h r95 = C0128j.g;
        if (r32.f6495O == false) goto L42;
    L43:
        f5.f.w(r103, r32, r103, r95);
    L44:
        C0464d.T(C0128j.f1285d, r32, r62);
        C1279g r63 = (C1279g) r85.getValue();
        if (r63 == null) goto L47;
        r32.T(-712532952);
        v.U.b(r63, null, androidx.compose.foundation.layout.c.f8992c, r32, 25008, 232);
        r32.p(false);
    L48:
        r32.p(true);
    L49:
        C0481l0 r75 = r32.s();
        if (r75 == null) goto L53;
        r75.f6460d = new C0553A(r27, r28, r30, r31, r33);
        return;
    L53:
        return;
    L47:
        r32.T(-712530022);
        r1.b(r27, null, C1292u.f13067c, 0, k.f6248f, 0, null, 0, 0, false, 0, 0, null, r32, (r74 & 14) | 196992, 0, 131034);
        r32.p(false);
        goto L48
    L42:
        if (l.c(r32.I(), Integer.valueOf(r103)) == true) goto L44;
    L38:
        r32.f0();
    L34:
        r14 = new H0(r102, r85, null);
        r32.c0(r14);
    L27:
        r10 = new a2.F(r31, r83, null);
        r32.c0(r10);
        goto L28
    L23:
        r9 = false;
        goto L24
    L17:
        if (r32.z() == false) goto L20;
        r32.N();
        goto L49
    L13:
        r82 = 1024;
        goto L14
    L9:
        r8 = 16;
        goto L10
    L5:
        r7 = 2;
        goto L6
    }

    public static N5.c b(int r22, int r32, N5.a r42) {
        if ((r32 & 1) == 0) goto L6;
        r22 = 0;
    L6:
        if ((r32 & 2) == 0) goto L9;
        r42 = N5.a.f4295a;
    L9:
        if (r22 == (-2)) goto L31;
        if (r22 == (-1)) goto L26;
        if (r22 == 0) goto L22;
        if (r22 != Integer.MAX_VALUE) goto L16;
        N5.c r23 = new N5.c(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    L36:
        return r23;
    L16:
        if (r42 != N5.a.f4295a) goto L35;
        return new N5.c(r22);
    L35:
        return new N5.o(r22, r42);
    L22:
        if (r42 != N5.a.f4295a) goto L24;
        r23 = new N5.c(0);
        goto L36
    L24:
        r23 = new N5.o(1, r42);
        goto L36
    L26:
        if (r42 != N5.a.f4295a) goto L29;
        return new N5.o(1, N5.a.f4296b);
    L29:
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    L31:
        if (r42 != N5.a.f4295a) goto L33;
        g.f4332h.getClass();
        r23 = new N5.c(N5.f.f4331b);
        goto L36
    L33:
        r23 = new N5.o(1, r42);
        goto L36
    }

    public static final void c(final c3 r45, final d3 r46, final N1 r47, final C0622r0 r48, final boolean r49, final String r50, final C0602m r51, final C0575f0 r52, final String r53, final String r54, final String r55, final boolean r56, final B5.c r57, final B5.c r58, final String r59, final B5.a r60, final B5.c r61, final B5.c r62, final B5.a r63, final B5.a r64, final B5.c r65, C0488p r66, final int r67) {
        l.g(r45, "tab");
        l.g(r48, "language");
        l.g(r57, "openDevice");
        l.g(r58, "refreshLocations");
        l.g(r60, "requestFamily");
        l.g(r61, "chooseTab");
        l.g(r62, "chooseTool");
        l.g(r63, "changeLanguage");
        l.g(r64, "editProfile");
        l.g(r65, "onSharingChanged");
        r66.U(-266106516);
        if (r66.f(r45) == false) goto L5;
        int r22 = 4;
    L6:
        int r23 = r67 | r22;
        int r18 = 16;
        if (r66.f(r46) == false) goto L9;
        int r17 = 32;
    L10:
        int r24 = r23 | r17;
        int r21 = 128;
        if (r66.f(r47) == false) goto L13;
        int r172 = 256;
    L14:
        int r25 = r24 | r172;
        int r232 = 1024;
        if (r66.f(r48) == false) goto L17;
        int r173 = 2048;
    L18:
        int r26 = r25 | r173;
        int r262 = 8192;
        if (r66.g(r49) == false) goto L21;
        int r252 = 16384;
    L22:
        int r27 = r26 | r252;
        int r29 = 65536;
        if (r66.f(r50) == false) goto L25;
        int r28 = 131072;
    L26:
        int r210 = r27 | r28;
        int r31 = 524288;
        if (r66.h(r51) == false) goto L29;
        int r282 = 1048576;
    L30:
        int r211 = r210 | r282;
        int r33 = 4194304;
        if (r66.h(r52) == false) goto L33;
        int r283 = 8388608;
    L34:
        int r212 = r211 | r283;
        int r35 = 33554432;
        if (r66.f(r53) == false) goto L37;
        int r284 = 67108864;
    L38:
        int r213 = r212 | r284;
        int r37 = 268435456;
        if (r66.f(r54) == false) goto L41;
        int r285 = 536870912;
    L42:
        int r214 = r213 | r285;
        if (r66.f(r55) == false) goto L45;
        int r286 = 4;
    L47:
        if (r66.g(r56) == false) goto L49;
        r18 = 32;
    L49:
        int r182 = r286 | r18;
        if (r66.h(r57) == false) goto L52;
        r21 = 256;
    L52:
        int r183 = r182 | r21;
        if (r66.h(r58) == false) goto L55;
        r232 = 2048;
    L55:
        int r184 = r183 | r232;
        if (r66.f(r59) == false) goto L58;
        r262 = 16384;
    L58:
        int r185 = r184 | r262;
        if (r66.h(r60) == false) goto L61;
        r29 = 131072;
    L61:
        int r186 = r185 | r29;
        if (r66.h(r61) == false) goto L64;
        r31 = 1048576;
    L64:
        int r187 = r186 | r31;
        if (r66.h(r62) == false) goto L67;
        r33 = 8388608;
    L67:
        int r188 = r187 | r33;
        if (r66.h(r63) == false) goto L70;
        r35 = 67108864;
    L70:
        int r189 = r188 | r35;
        if (r66.h(r64) == false) goto L73;
        r37 = 536870912;
    L73:
        int r1810 = r189 | r37;
        if (r66.h(r65) == false) goto L76;
        int r19 = 4;
    L78:
        if ((r214 & 306783379) == 306783378) goto L80;
    L87:
        C0719g r12 = AbstractC0552a.T(r66);
        r66.T(-2130538403);
        if (r46 == null) goto L90;
        C0488p r15 = r66;
        boolean r02 = false;
    L97:
        r15.p(r02);
        AbstractC0590j.a(r45, r61, a0.f.b(1935512544, new J(r12, r46, r45, r50, r62, r48, r63, r51, r52, r53, r57, r61, r58, r54), r15), r15, ((r214 & 14) | 384) | ((r1810 >> 15) & 112));
    L98:
        C0481l0 r152 = r66.s();
        if (r152 == null) goto L103;
        final int r233 = 1;
        r152.f6460d = new C0649y(r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r67, r233);
        return;
    L103:
        return;
    L90:
        if (AbstractC1546l.e0(new c3[]{c3.f8215b, c3.f8216c, c3.f8219f}).contains(r45) == false) goto L95;
        int r13 = r1810 >> 3;
        A.c(r45, r61, r47, r51, r53, r50, r52, r49, r56, r55, r65, r58, r64, r59, r60, r66, (((((((((r214 & 14) | ((r1810 >> 15) & 112)) | (r214 & 896)) | ((r214 >> 9) & 7168)) | ((r214 >> 12) & 57344)) | (458752 & r214)) | ((r214 >> 3) & 3670016)) | ((r214 << 9) & 29360128)) | ((r1810 << 21) & 234881024)) | ((r1810 << 27) & 1879048192), ((((r19 & 14) | ((r1810 >> 6) & 112)) | ((r1810 >> 21) & 896)) | (r13 & 7168)) | (r13 & 57344));
        r66.p(false);
        C0481l0 r153 = r66.s();
        if (r153 == null) goto L102;
        final int r234 = 0;
        r153.f6460d = new C0649y(r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r67, r234);
        return;
    L102:
        return;
    L95:
        r15 = r66;
        r02 = false;
        goto L97
    L80:
        if ((r1810 & 306783379) != 306783378) goto L87;
        if ((r19 & 3) != 2) goto L87;
        if (r66.z() == false) goto L87;
        r66.N();
        goto L98
    L76:
        r19 = 2;
        goto L78
    L45:
        r286 = 2;
        goto L47
    L41:
        r285 = 268435456;
        goto L42
    L37:
        r284 = 33554432;
        goto L38
    L33:
        r283 = 4194304;
        goto L34
    L29:
        r282 = 524288;
        goto L30
    L25:
        r28 = 65536;
        goto L26
    L21:
        r252 = 8192;
        goto L22
    L17:
        r173 = 1024;
        goto L18
    L13:
        r172 = 128;
        goto L14
    L9:
        r17 = 16;
        goto L10
    L5:
        r22 = 2;
        goto L6
    }

    public static final void d(N1 r25, InterfaceC1006q r26, C0488p r27, int r28) {
        l.g(r25, "profile");
        l.g(r26, "modifier");
        r27.U(1115267847);
        if (r27.f(r25) == false) goto L5;
        int r22 = 4;
    L6:
        int r23 = r28 | r22;
        if (r27.f(r26) == false) goto L9;
        int r32 = 32;
    L11:
        if (((r23 | r32) & 19) == 18) goto L13;
    L16:
        InterfaceC1006q r24 = androidx.compose.foundation.layout.c.i(r26, 100);
        C0998i r33 = C0991b.f11144e;
        B0.F r52 = AbstractC0019m.e(r33, false);
        int r6 = r27.f6496P;
        InterfaceC0473h0 r7 = r27.m();
        InterfaceC1006q r29 = AbstractC0990a.d(r27, r24);
        InterfaceC0129k.g.getClass();
        C0127i r8 = C0128j.f1283b;
        r27.W();
        if (r27.f6495O == false) goto L19;
        r27.l(r8);
    L20:
        C0126h r10 = C0128j.f1287f;
        C0464d.T(r10, r27, r52);
        C0126h r53 = C0128j.f1286e;
        C0464d.T(r53, r27, r7);
        C0126h r72 = C0128j.g;
        if (r27.f6495O == false) goto L23;
    L24:
        f5.f.w(r6, r27, r6, r72);
    L25:
        C0126h r62 = C0128j.f1285d;
        C0464d.T(r62, r27, r29);
        androidx.compose.foundation.layout.a r11 = androidx.compose.foundation.layout.a.f8989a;
        C1003n r13 = C1003n.f11167a;
        InterfaceC1006q r210 = androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.b.f(-4), 72);
        long r14 = C1292u.b(0.23f, r25.a());
        F.d r9 = F.e.f2236a;
        InterfaceC1006q r211 = androidx.compose.foundation.a.b(r210, r14, r9);
        B0.F r34 = AbstractC0019m.e(r33, false);
        int r42 = r27.f6496P;
        InterfaceC0473h0 r142 = r27.m();
        InterfaceC1006q r212 = AbstractC0990a.d(r27, r211);
        r27.W();
        if (r27.f6495O == false) goto L28;
        r27.l(r8);
    L29:
        C0464d.T(r10, r27, r34);
        C0464d.T(r53, r27, r142);
        if (r27.f6495O == false) goto L32;
    L33:
        f5.f.w(r42, r27, r42, r72);
    L34:
        C0464d.T(r62, r27, r212);
        a(r25.b(), r25.a(), 40, r25.f7919d, r27, 384);
        r27.p(true);
        InterfaceC1006q r35 = androidx.compose.foundation.layout.b.j(androidx.compose.foundation.a.b(r11.a(r13, C0991b.f11147m).e(androidx.compose.foundation.layout.c.f8990a), X0.f8100b, r9), 0.0f, 5, 1);
        long r43 = C1292u.f13067c;
        long r63 = K2.h.B(12);
        long r232 = K2.h.B(16);
        r1.b(r25.f7916a, r35, r43, r63, k.f6248f, 0, new X0.i(3), r232, 2, false, 1, 0, null, r27, 200064, 3126, 119248);
        r27.p(true);
    L35:
        C0481l0 r213 = r27.s();
        if (r213 == null) goto L39;
        r213.f6460d = new C0562c(r25, r28, 1, r26);
        return;
    L39:
        return;
    L32:
        if (l.c(r27.I(), Integer.valueOf(r42)) == true) goto L34;
    L28:
        r27.f0();
        goto L29
    L23:
        if (l.c(r27.I(), Integer.valueOf(r6)) == true) goto L25;
    L19:
        r27.f0();
        goto L20
    L13:
        if (r27.z() == false) goto L16;
        r27.N();
        goto L35
    L9:
        r32 = 16;
        goto L11
    L5:
        r22 = 2;
        goto L6
    }

    public static final void e(String r8, String r9, B5.a r10, C0488p r11, int r12) {
        r11.U(-1845209287);
        if (r11.h(r10) == false) goto L5;
        int r02 = 256;
    L7:
        if (((r02 | r12) & 147) == 146) goto L9;
    L12:
        X0.b(androidx.compose.foundation.a.d(AbstractC0984a.n(androidx.compose.foundation.layout.c.f8990a, X0.g), false, null, null, r10, 7), 0, a0.f.b(751254363, new C0586i(1, r8, r9), r11), r11, 384, 2);
    L13:
        C0481l0 r03 = r11.s();
        if (r03 == null) goto L17;
        r03.f6460d = new B(r8, r9, r10, r12, 0);
        return;
    L17:
        return;
    L9:
        if (r11.z() == false) goto L12;
        r11.N();
        goto L13
    L5:
        r02 = 128;
        goto L7
    }

    public static final void f(B5.a r9, B5.a r10, B5.a r11, B5.a r12, C0488p r13, int r14) {
        r13.U(2108810489);
        if (r13.h(r9) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r14;
        if (r13.h(r10) == false) goto L9;
        int r15 = 32;
    L10:
        int r04 = r03 | r15;
        if (r13.h(r11) == false) goto L13;
        int r16 = 256;
    L14:
        int r05 = r04 | r16;
        if (r13.h(r12) == false) goto L17;
        int r17 = 2048;
    L19:
        if (((r05 | r17) & 1171) == 1170) goto L21;
    L24:
        l("Explore", "Family and map tools", null, a0.f.b(-758259525, new a2.K(r10, r11, r12, r9), r13), r13, 3126, 4);
    L25:
        C0481l0 r132 = r13.s();
        if (r132 == null) goto L29;
        r132.f6460d = new C0653z(r9, r10, r11, r12, r14);
        return;
    L29:
        return;
    L21:
        if (r13.z() == false) goto L24;
        r13.N();
        goto L25
    L17:
        r17 = 1024;
        goto L19
    L13:
        r16 = 128;
        goto L14
    L9:
        r15 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final long g(int r42, int r52) {
        return (r52 & 4294967295L) | (r42 << 32);
    }

    public static final void h(a0.a r10, C0488p r11, int r12) {
        int r02 = 0;
        int r13 = 1;
        r11.U(674185128);
        if ((r12 & 3) == 2) goto L5;
    L8:
        AbstractC0477j0 r22 = AbstractC0724l.f9461a;
        InterfaceC0722j r32 = (InterfaceC0722j) r11.k(r22);
        Object[] r42 = {r32};
        G r52 = G.f282a;
        B.F r6 = new B.F(r32, r13);
        v r7 = AbstractC0726n.f9462a;
        v r72 = new v(27, r52, r6);
        boolean r53 = r11.h(r32);
        Object r62 = r11.I();
        if (r53 == false) goto L11;
    L12:
        r62 = new B.J(r32, r02);
        r11.c0(r62);
    L13:
        Object r03 = (I) A.H(r42, r72, (B5.a) r62, r11, 0, 4);
        C0464d.a(r22.a(r03), a0.f.b(1863926504, new C0023q(r03, r10, 4), r11), r11, 56);
    L14:
        C0481l0 r112 = r11.s();
        if (r112 == null) goto L18;
        r112.f6460d = new A.I(r10, r12, 1);
        return;
    L18:
        return;
    L11:
        if (r62 != C0480l.f6456a) goto L13;
    L5:
        if (r11.z() == false) goto L8;
        r11.N();
        goto L14
    }

    public static final void i(String r19, B5.a r20, C0488p r21, int r22) {
        r21.U(-1290894422);
        if (r21.f(r19) == false) goto L5;
        int r12 = 4;
    L6:
        int r13 = r12 | r22;
        if (r21.h(r20) == false) goto L9;
        int r23 = 32;
    L10:
        int r14 = r13 | r23;
        if ((r14 & 19) == 18) goto L13;
    L16:
        Context r52 = (Context) r21.k(AndroidCompositionLocals_androidKt.f9091b);
        r21.T(1404406627);
        Object r15 = r21.I();
        Q r24 = C0480l.f6456a;
        if (r15 != r24) goto L19;
        r15 = new W0();
        r21.c0(r15);
    L19:
        W0 r152 = (W0) r15;
        r21.p(false);
        Object r16 = r21.I();
        if (r16 != r24) goto L22;
        C0500w r32 = new C0500w(C0464d.A(r21));
        r21.c0(r32);
        r16 = r32;
    L22:
        Q5.c r6 = ((C0500w) r16).f6594a;
        r21.T(1404409644);
        Object r17 = r21.I();
        if (r17 != r24) goto L25;
        r17 = C0464d.M(null, Q.f6396f);
        r21.c0(r17);
    L25:
        X r25 = (X) r17;
        r21.p(false);
        Point r18 = (Point) r25.getValue();
        if (r18 == null) goto L28;
        String r33 = String.format(Locale.US, "%.5f, %.5f", Arrays.copyOf(new Object[]{Double.valueOf(r18.latitude()), Double.valueOf(r18.longitude())}, 2));
    L29:
        if (r33 == null) goto L31;
        String r42 = f5.f.r("https://www.google.com/maps/search/?api=1&query=", Uri.encode(r33));
    L32:
        C1003n r7 = C1003n.f11167a;
        FillElement r110 = androidx.compose.foundation.layout.c.f8992c;
        B0.F r02 = AbstractC0019m.e(C0991b.f11140a, false);
        int r132 = r21.f6496P;
        InterfaceC0473h0 r122 = r21.m();
        InterfaceC1006q r111 = AbstractC0990a.d(r21, r110);
        InterfaceC0129k.g.getClass();
        C0127i r72 = C0128j.f1283b;
        r21.W();
        if (r21.f6495O == false) goto L35;
        r21.l(r72);
    L36:
        C0464d.T(C0128j.f1287f, r21, r02);
        C0464d.T(C0128j.f1286e, r21, r122);
        C0126h r03 = C0128j.g;
        if (r21.f6495O == false) goto L39;
    L40:
        f5.f.w(r132, r21, r132, r03);
    L41:
        C0464d.T(C0128j.f1285d, r21, r111);
        androidx.compose.foundation.layout.a r8 = androidx.compose.foundation.layout.a.f8989a;
        l("My Location", "See and share your current location.", r20, a0.f.b(-1993332238, new a2.Q(r19, r25, r33, r42, r52, r6, r152), r21), r21, ((r14 << 3) & 896) | 3126, 0);
        E0.h(r152, r8.a(r7, C0991b.f11147m), null, r21, 6);
        r21.p(true);
    L42:
        C0481l0 r04 = r21.s();
        if (r04 == null) goto L46;
        r04.f6460d = new C0562c(r19, r22, 2, r20);
        return;
    L46:
        return;
    L39:
        if (l.c(r21.I(), Integer.valueOf(r132)) == true) goto L41;
    L35:
        r21.f0();
        goto L36
    L31:
        r42 = null;
        goto L32
    L28:
        r33 = null;
        goto L29
    L13:
        if (r21.z() == false) goto L16;
        r21.N();
        goto L42
    L9:
        r23 = 16;
        goto L10
    L5:
        r12 = 2;
        goto L6
    }

    public static final long j(float r42, float r52) {
        long r02 = Float.floatToRawIntBits(r42);
        return (Float.floatToRawIntBits(r52) & 4294967295L) | (r02 << 32);
    }

    public static final void k(B5.a r9, C0488p r10, int r11) {
        r10.U(-1985746852);
        if (r10.h(r9) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r11;
        if ((r03 & 3) == 2) goto L9;
    L12:
        l("Privacy Policy", null, r9, AbstractC0610o.f8474a, r10, ((r03 << 6) & 896) | 3078, 2);
    L13:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L17;
        r102.f6460d = new K5.n(r9, r11, 2);
        return;
    L17:
        return;
    L9:
        if (r10.z() == false) goto L12;
        r10.N();
        goto L13
    L5:
        r02 = 2;
        goto L6
    }

    public static final void l(String r16, String r17, B5.a r18, a0.a r19, C0488p r20, int r21, int r22) {
        r20.U(72529876);
        if ((r21 & 6) == 0) goto L5;
        int r23 = r21;
    L10:
        int r6 = r22 & 2;
        if (r6 == 0) goto L15;
        r23 = r23 | 48;
    L13:
        String r8 = r17;
    L21:
        int r9 = r22 & 4;
        if (r9 == 0) goto L26;
        r23 = r23 | 384;
    L24:
        B5.a r10 = r18;
    L33:
        if ((r21 & 3072) != 0) goto L40;
        if (r20.h(r19) == false) goto L37;
        int r11 = 2048;
    L38:
        r23 = r23 | r11;
        goto L40
    L37:
        r11 = 1024;
    L40:
        if ((r23 & 1171) == 1170) goto L42;
    L46:
        if (r6 == 0) goto L48;
        r8 = null;
    L48:
        if (r9 == 0) goto L50;
        r10 = null;
    L50:
        C1003n r62 = C1003n.f11167a;
        InterfaceC1006q r7 = androidx.compose.foundation.layout.b.h(w3.b.e(androidx.compose.foundation.layout.c.f8992c, w3.b.d(r20)), 16);
        C0027v r92 = AbstractC0025t.a(AbstractC0014h.g(12), C0991b.f11152r, r20, 6);
        int r12 = r20.f6496P;
        InterfaceC0473h0 r14 = r20.m();
        InterfaceC1006q r72 = AbstractC0990a.d(r20, r7);
        InterfaceC0129k.g.getClass();
        C0127i r15 = C0128j.f1283b;
        r20.W();
        if (r20.f6495O == false) goto L53;
        r20.l(r15);
    L54:
        C0126h r13 = C0128j.f1287f;
        C0464d.T(r13, r20, r92);
        C0126h r93 = C0128j.f1286e;
        C0464d.T(r93, r20, r14);
        C0126h r142 = C0128j.g;
        if (r20.f6495O == false) goto L57;
    L58:
        f5.f.w(r12, r20, r12, r142);
    L59:
        C0126h r32 = C0128j.f1285d;
        C0464d.T(r32, r20, r72);
        C0029x r73 = C0029x.f217a;
        n0 r52 = l0.b(AbstractC0014h.g(8), C0991b.f11150p, r20, 54);
        int r112 = r20.f6496P;
        InterfaceC0473h0 r122 = r20.m();
        InterfaceC1006q r63 = AbstractC0990a.d(r20, r62);
        r20.W();
        if (r20.f6495O == false) goto L62;
        r20.l(r15);
    L63:
        C0464d.T(r13, r20, r52);
        C0464d.T(r93, r20, r122);
        if (r20.f6495O == false) goto L66;
    L67:
        f5.f.w(r112, r20, r112, r142);
    L68:
        C0464d.T(r32, r20, r63);
        r20.T(321435889);
        if (r10 == null) goto L71;
        X0.g(D5.b.u(), "Back", r10, r20, (r23 & 896) | 48);
    L71:
        r20.p(false);
        X0.h(r16, null, r20, r23 & 14);
        r20.p(true);
        r20.T(1481929386);
        if (r8 == null) goto L74;
        X0.a(r8, null, r20, (r23 >> 3) & 14, 2);
    L74:
        r20.p(false);
        r19.invoke(r73, r20, Integer.valueOf(((r23 >> 6) & 112) | 6));
        r20.p(true);
    L45:
        String r24 = r8;
        B5.a r33 = r10;
        C0481l0 r82 = r20.s();
        if (r82 == null) goto L79;
        r82.f6460d = new C(r16, r24, r33, r19, r21, r22, 0);
        return;
    L79:
        return;
    L66:
        if (l.c(r20.I(), Integer.valueOf(r112)) == true) goto L68;
    L62:
        r20.f0();
        goto L63
    L57:
        if (l.c(r20.I(), Integer.valueOf(r12)) == true) goto L59;
    L53:
        r20.f0();
        goto L54
    L42:
        if (r20.z() == false) goto L46;
        r20.N();
        goto L45
    L26:
        if ((r21 & 384) != 0) goto L24;
        r10 = r18;
        if (r20.h(r10) == false) goto L30;
        int r113 = 256;
    L31:
        r23 = r23 | r113;
        goto L33
    L30:
        r113 = 128;
        goto L31
    L15:
        if ((r21 & 48) != 0) goto L13;
        r8 = r17;
        if (r20.f(r8) == false) goto L19;
        int r94 = 32;
    L20:
        r23 = r23 | r94;
        goto L21
    L19:
        r94 = 16;
        goto L20
    L5:
        if (r20.f(r16) == false) goto L7;
        int r25 = 4;
    L8:
        r23 = r25 | r21;
        goto L10
    L7:
        r25 = 2;
        goto L8
    }

    public static final void m(final String r20, final C1628f r21, String r22, final B5.a r23, C0488p r24, final int r25, final int r26) {
        r24.U(-653129829);
        if (r24.f(r21) == false) goto L5;
        int r12 = 32;
    L6:
        int r13 = r25 | r12;
        int r32 = r26 & 4;
        if (r32 == 0) goto L10;
        int r14 = r13 | 384;
        String r42 = r22;
    L16:
        if (r24.h(r23) == false) goto L18;
        int r52 = 2048;
    L19:
        int r15 = r14 | r52;
        if ((r15 & 1171) == 1170) goto L22;
    L25:
        if (r32 == 0) goto L27;
        String r142 = null;
    L28:
        j1.b(r23, androidx.compose.foundation.layout.c.f8990a, false, X0.g, C1292u.f13067c, 0, 0.0f, null, null, a0.f.b(1654985254, new S(r21, r20, r142, 0), r24), r24, ((r15 >> 9) & 14) | 27696, 996);
        final String r33 = r142;
    L29:
        C0481l0 r7 = r24.s();
        if (r7 == null) goto L33;
        r7.f6460d = new D(r20, r21, r33, r23, r25, r26);
        return;
    L33:
        return;
    L27:
        r142 = r42;
        goto L28
    L22:
        if (r24.z() == false) goto L25;
        r24.N();
        r33 = r42;
        goto L29
    L18:
        r52 = 1024;
        goto L19
    L10:
        r42 = r22;
        if (r24.f(r42) == false) goto L13;
        int r53 = 256;
    L14:
        r14 = r13 | r53;
        goto L16
    L13:
        r53 = 128;
        goto L14
    L5:
        r12 = 16;
        goto L6
    }

    public static final void n(C0622r0 r10, B5.a r11, B5.a r12, B5.a r13, C0488p r14, int r15) {
        r14.U(-318028197);
        if (r14.f(r10) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r15;
        if (r14.h(r11) == false) goto L9;
        int r16 = 32;
    L10:
        int r04 = r03 | r16;
        if (r14.h(r12) == false) goto L13;
        int r17 = 256;
    L14:
        int r05 = r04 | r17;
        if (r14.h(r13) == false) goto L17;
        int r18 = 2048;
    L18:
        int r06 = r05 | r18;
        if ((r06 & 1171) == 1170) goto L21;
    L24:
        Context r7 = (Context) r14.k(AndroidCompositionLocals_androidKt.f9091b);
        String r8 = r7.getPackageName();
        String r6 = "https://play.google.com/store/apps/details?id=" + r8;
        r14.T(-1137919429);
        Object r19 = r14.I();
        if (r19 != C0480l.f6456a) goto L27;
        r19 = C0464d.M(null, Q.f6396f);
        r14.c0(r19);
    L27:
        r14.p(false);
        l("Settings", null, r13, a0.f.b(1109869085, new a2.Q(r10, r11, r12, r6, r7, r8, (X) r19), r14), r14, ((r06 >> 3) & 896) | 3078, 2);
    L28:
        C0481l0 r142 = r14.s();
        if (r142 == null) goto L32;
        r142.f6460d = new C0653z(r10, r11, r12, r13, r15);
        return;
    L32:
        return;
    L21:
        if (r14.z() == false) goto L24;
        r14.N();
        goto L28
    L17:
        r18 = 1024;
        goto L18
    L13:
        r17 = 128;
        goto L14
    L9:
        r16 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void o(InterfaceC1006q r6, a0.a r7, C0488p r8, int r9) {
        r8.U(-2105228848);
        if (r8.f(r6) == false) goto L5;
        int r02 = 4;
    L7:
        if (((r02 | r9) & 19) == 18) goto L9;
    L12:
        K.J r03 = K.J.f3184a;
        int r12 = r8.f6496P;
        InterfaceC0473h0 r22 = r8.m();
        InterfaceC1006q r32 = AbstractC0990a.d(r8, r6);
        InterfaceC0129k.g.getClass();
        C0127i r42 = C0128j.f1283b;
        r8.W();
        if (r8.f6495O == false) goto L15;
        r8.l(r42);
    L16:
        C0464d.T(C0128j.f1287f, r8, r03);
        C0464d.T(C0128j.f1286e, r8, r22);
        C0126h r04 = C0128j.g;
        if (r8.f6495O == false) goto L19;
    L20:
        f5.f.w(r12, r8, r12, r04);
    L21:
        C0464d.T(C0128j.f1285d, r8, r32);
        r7.invoke(r8, 6);
        r8.p(true);
    L22:
        C0481l0 r82 = r8.s();
        if (r82 == null) goto L26;
        r82.f6460d = new C0023q(r6, r7, r9, 8);
        return;
    L26:
        return;
    L19:
        if (l.c(r8.I(), Integer.valueOf(r12)) == true) goto L21;
    L15:
        r8.f0();
        goto L16
    L9:
        if (r8.z() == false) goto L12;
        r8.N();
        goto L22
    L5:
        r02 = 2;
        goto L7
    }

    public static final long p(int r42, int r52) {
        if (r42 < 0) goto L10;
        if (r52 < 0) goto L8;
        long r43 = (r52 & 4294967295L) | (r42 << 32);
        int r02 = M0.I.f3713c;
        return r43;
    L8:
        throw new IllegalArgumentException(("end cannot be negative. [start: " + r42 + ", end: " + r52 + ']').toString());
    L10:
        throw new IllegalArgumentException(("start cannot be negative. [start: " + r42 + ", end: " + r52 + ']').toString());
    }

    public static boolean q(Serializable r32, Object r42, Object[] r52) {
        l.g(r32, "cameraCurrentValue");
        l.g(r42, "startValue");
        l.g(r52, "values");
        if (r32.equals(r42) == true) goto L5;
        return false;
    L5:
        int r33 = r52.length;
        int r12 = 0;
    L6:
        if (r12 >= r33) goto L11;
        if (r42.equals(r52[r12]) == false) goto L15;
        r12 = r12 + 1;
        goto L6
    L15:
        return false;
    L11:
        return true;
    }

    public static void r(Closeable r02) {
        if (r02 == null) goto L8;
        r02.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    public static final long s(int r52, long r6) {
        int r02 = M0.I.f3713c;
        int r03 = (int) (r6 >> 32);
        int r22 = AbstractC0984a.w(r03, 0, r52);
        int r32 = (int) (4294967295L & r6);
        int r53 = AbstractC0984a.w(r32, 0, r52);
        if (r22 != r03) goto L8;
        if (r53 != r32) goto L8;
        return r6;
    L8:
        return p(r22, r53);
    }

    public static boolean t(File r02, Resources r12, int r22) {
        InputStream r13 = r12.openRawResource(r22);     // Catch: Throwable -> L8
        boolean r03 = u(r02, r13);     // Catch: Throwable -> L6
        r(r13);
        return r03;
    L6:
        th = th;
    L10:
        r(r13);
        throw th;
    L8:
        th = th;
        r13 = null;
        goto L10
    }

    public static boolean u(File r52, InputStream r6) {
        StrictMode.ThreadPolicy r02 = StrictMode.allowThreadDiskWrites();
        FileOutputStream r22 = null;
        FileOutputStream r32 = new FileOutputStream(r52, false);     // Catch: Throwable -> L16 IOException -> L18
        byte[] r53 = new byte[1024];     // Catch: Throwable -> L10 IOException -> L12
    L6:
        int r23 = r6.read(r53);     // Catch: Throwable -> L10 IOException -> L12
        if (r23 == (-1)) goto L14;
        r32.write(r53, 0, r23);     // Catch: Throwable -> L10 IOException -> L12
        goto L6
    L14:
        r(r32);
        StrictMode.setThreadPolicy(r02);
        return true;
    L12:
        e = e;
        r22 = r32;
    L19:
        Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());     // Catch: Throwable -> L16
        r(r22);
        StrictMode.setThreadPolicy(r02);
        return false;
    L10:
        th = th;
        r22 = r32;
    L22:
        r(r22);
        StrictMode.setThreadPolicy(r02);
        throw th;
    L18:
        e = e;
    L16:
        th = th;
        goto L22
    }

    public static C0857q v(Looper r12, Object r22, String r32) {
        com.google.android.gms.common.internal.I.h(r22, "Listener must not be null");
        com.google.android.gms.common.internal.I.h(r12, "Looper must not be null");
        com.google.android.gms.common.internal.I.h(r32, "Listener type must not be null");
        return new C0857q(r12, r22, r32);
    }

    public static C0857q w(Object r12, String r22, Executor r32) {
        com.google.android.gms.common.internal.I.h(r12, "Listener must not be null");
        com.google.android.gms.common.internal.I.h(r32, "Executor must not be null");
        return new C0857q(r12, r22, r32);
    }

    public static C0855o x(Object r12, String r22) {
        com.google.android.gms.common.internal.I.h(r12, "Listener must not be null");
        com.google.android.gms.common.internal.I.f(r22, "Listener type must not be empty");
        return new C0855o(r12, r22);
    }

    public static void y(Object r22, String r32, String r42) {
        Log.d("TransportRuntime.".concat(r32), String.format(r42, new Object[]{r22}));
    }

    public static void z(int r32, String r42, String r52, Object... r6) {
        if (AbstractC1756i.e(r32) < 1) goto L16;
        String r43 = f5.f.s("(26.0.2) [", r42, "]: ").concat(String.format(r52, r6));
        int r33 = AbstractC1756i.e(r32);
        if (r33 == 0) goto L14;
        if (r33 != 1) goto L8;
        Log.w("Firestore", r43);
        return;
    L8:
        if (r33 == 2) goto L11;
        return;
    L11:
        throw new IllegalStateException("Trying to log something on level NONE");
    L14:
        Log.i("Firestore", r43);
        return;
    }

    public abstract void Q(boolean r12);

    public void P(boolean r12) {
    }
}
