package d4;

import A.AbstractC0028w;
import A.h0;
import B.C0048q;
import B5.e;
import C.A;
import C.C0099a;
import C.C0102d;
import C.C0113o;
import C.C0116s;
import C.H;
import C.r;
import C2.f;
import D1.C0149f;
import D1.C0151h;
import D1.C0155l;
import E0.A0;
import H5.d;
import H5.g;
import K.C0272m;
import K.C0273n;
import K.C0274o;
import K.C0276q;
import K.InterfaceC0269j;
import K.K;
import L5.C0319x;
import M0.G;
import M0.I;
import S.AbstractC0477j0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.P0;
import Y0.c;
import Y0.k;
import a.AbstractC0552a;
import a3.AbstractC0657a;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import b0.InterfaceC0715c;
import c.C0744J;
import com.google.android.gms.internal.p002firebaseauthapi.zzajb;
import com.neartrack.familygps.R;
import d1.AbstractFutureC0976h;
import d1.C0972d;
import d1.C0975g;
import e0.C0991b;
import e0.C0997h;
import e0.InterfaceC1006q;
import i3.AbstractC1202c;
import i3.C1204e;
import i3.F;
import i3.n;
import i3.o;
import i3.w;
import i3.z;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import k1.AbstractC1247a;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import l0.C1292u;
import l0.S;
import l0.U;
import o5.C1514n;
import o5.C1515o;
import o5.EnumC1506f;
import o5.InterfaceC1505e;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import r1.InterfaceC1654l;
import r1.M;
import r1.N;
import s5.C1697k;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;
import t.AbstractC1706h;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.C1770x;
import u.t0;
import u5.AbstractC1783c;
import x3.E;
import y.h;
import y.m;

/* renamed from: d4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0984a {

    /* renamed from: a, reason: collision with root package name */
    public static C1628f f11118a = null;

    /* renamed from: b, reason: collision with root package name */
    public static C1628f f11119b = null;

    /* renamed from: c, reason: collision with root package name */
    public static C1628f f11120c = null;

    /* renamed from: d, reason: collision with root package name */
    public static C1628f f11121d = null;

    /* renamed from: e, reason: collision with root package name */
    public static C1628f f11122e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f11123f = false;
    public static Method g = null;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f11124h = false;

    /* renamed from: i, reason: collision with root package name */
    public static Field f11125i;

    public static boolean A(InterfaceC1654l r7, View r8, Window.Callback r9, KeyEvent r10) {
        boolean r12 = false;
        if (r7 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT >= 28) goto L8;
        KeyEvent.DispatcherState r32 = null;
        if ((r9 instanceof Activity) == false) goto L39;
        Activity r92 = (Activity) r9;
        r92.onUserInteraction();
        Window r72 = r92.getWindow();
        if (r72.hasFeature(8) == false) goto L29;
        ActionBar r82 = r92.getActionBar();
        if (r10.getKeyCode() != 82) goto L29;
        if (r82 == null) goto L29;
        if (f11123f == false) goto L79;
    L20:
        Method r22 = g;
        if (r22 != null) goto L81;
    L26:
        if (r12 == false) goto L29;
        return true;
    L81:
        Object r83 = r22.invoke(r82, new Object[]{r10});     // Catch: Throwable -> L71
        if (r83 == null) goto L26;
        r12 = ((Boolean) r83).booleanValue();     // Catch: Throwable -> L71
        goto L26
    L79:
        g = r82.getClass().getMethod("onMenuKeyEvent", new Class[]{KeyEvent.class});     // Catch: NoSuchMethodException -> L72
    L19:
        f11123f = true;
    L29:
        if (r72.superDispatchKeyEvent(r10) == true) goto L84;
        View r73 = r72.getDecorView();
        if (N.b(r73, r10) == true) goto L85;
        if (r73 == null) goto L37;
        r32 = r73.getKeyDispatcherState();
    L37:
        return r10.dispatch(r92, r32, r92);
    L85:
        return true;
    L84:
        return true;
    L39:
        if ((r9 instanceof Dialog) == false) goto L63;
        Dialog r93 = (Dialog) r9;
        if (f11124h == false) goto L75;
    L44:
        Field r74 = f11125i;
        if (r74 != null) goto L77;
    L48:
        DialogInterface.OnKeyListener r75 = null;
    L49:
        if (r75 != null) goto L51;
    L53:
        Window r76 = r93.getWindow();
        if (r76.superDispatchKeyEvent(r10) == true) goto L87;
        View r77 = r76.getDecorView();
        if (N.b(r77, r10) == true) goto L88;
        if (r77 == null) goto L62;
        r32 = r77.getKeyDispatcherState();
    L62:
        return r10.dispatch(r93, r32, r93);
    L88:
        return true;
    L87:
        return true;
    L51:
        if (r75.onKey(r93, r10.getKeyCode(), r10) == false) goto L53;
        return true;
    L77:
        r75 = (DialogInterface.OnKeyListener) r74.get(r93);     // Catch: IllegalAccessException -> L73
    L75:
        Field r78 = Dialog.class.getDeclaredField("mOnKeyListener");     // Catch: NoSuchFieldException -> L74
        f11125i = r78;     // Catch: NoSuchFieldException -> L74
        r78.setAccessible(true);     // Catch: NoSuchFieldException -> L74
    L43:
        f11124h = true;
        goto L44
    L63:
        if (r8 == null) goto L67;
        if (N.b(r8, r10) == false) goto L67;
        return true;
    L67:
        if (r7.c(r10) == false) goto L70;
        return true;
    L70:
        return false;
    L8:
        return r7.c(r10);
    }

    public static int B(int r52, int r6, RoundingMode r7) {
        r7.getClass();
        if (r6 == 0) goto L37;
        int r02 = r52 / r6;
        int r12 = r52 - (r6 * r02);
        if (r12 != 0) goto L7;
        return r02;
    L7:
        boolean r22 = true;
        int r53 = ((r52 ^ r6) >> 31) | 1;
        switch(AbstractC0657a.f8714a[r7.ordinal()]) {
            case 1: goto L32;
            case 2: goto L33;
            case 3: goto L30;
            case 4: goto L42;
            case 5: goto L28;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L11;
            default: goto L10;
        };
    L11:
        int r13 = Math.abs(r12);
        int r14 = r13 - (Math.abs(r6) - r13);
        if (r14 == 0) goto L14;
        if (r14 > 0) goto L42;
        return r02;
    L14:
        if (r7 == RoundingMode.HALF_UP) goto L42;
        if (r7 != RoundingMode.HALF_EVEN) goto L18;
        boolean r62 = true;
    L20:
        if ((r02 & 1) != 0) goto L24;
        r22 = false;
    L24:
        if ((r62 & r22) == true) goto L42;
        return r02;
    L18:
        r62 = false;
        goto L20
    L28:
        if (r53 > 0) goto L42;
        return r02;
    L30:
        if (r53 < 0) goto L42;
        return r02;
    L32:
        if (r12 != 0) goto L35;
        return r02;
    L35:
        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
    L33:
        return r02;
    L10:
        throw new AssertionError();
    L42:
        return r02 + r53;
    L37:
        throw new ArithmeticException("/ by zero");
    }

    public static Object C(InterfaceC1694h r12, Object r22, e r32) {
        l.g(r32, "operation");
        return r32.invoke(r22, r12);
    }

    public static InterfaceC1694h D(InterfaceC1694h r12, InterfaceC1695i r22) {
        l.g(r22, "key");
        if (l.c(r12.getKey(), r22) == true) goto L7;
        return null;
    L7:
        return r12;
    }

    public static final C1628f F() {
        C1628f r02 = f11122e;
        if (r02 == null) goto L5;
        return r02;
    L5:
        C1627e r03 = new C1627e("Rounded.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r12 = AbstractC1619G.f15121a;
        U r13 = new U(C1292u.f13066b);
        P0 r22 = new P0(4);
        r22.j(18.0f, 16.08f);
        r22.e(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
        r22.h(8.91f, 12.7f);
        r22.e(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
        r22.l(-0.04f, -0.47f, -0.09f, -0.7f);
        r22.i(7.05f, -4.11f);
        r22.e(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
        r22.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r22.l(-1.34f, -3.0f, -3.0f, -3.0f);
        r22.l(-3.0f, 1.34f, -3.0f, 3.0f);
        r22.e(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
        r22.h(8.04f, 9.81f);
        r22.d(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
        r22.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r22.l(1.34f, 3.0f, 3.0f, 3.0f);
        r22.e(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
        r22.i(7.12f, 4.16f);
        r22.e(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        r22.e(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
        r22.l(2.92f, -1.31f, 2.92f, -2.92f);
        r22.l(-1.31f, -2.92f, -2.92f, -2.92f);
        r22.c();
        C1627e.a(r03, r22.f6391b, r13);
        C1628f r04 = r03.b();
        f11122e = r04;
        return r04;
    }

    public static final int G(int r02, int r12) {
        return (r02 >> r12) & 31;
    }

    public static boolean I(int r12) {
        int r13 = Character.getType(r12);
        if (r13 != 23) goto L5;
    L18:
        return true;
    L5:
        if (r13 == 20) goto L18;
        if (r13 == 22) goto L18;
        if (r13 == 30) goto L18;
        if (r13 == 29) goto L18;
        if (r13 == 24) goto L18;
        if (r13 == 21) goto L18;
        return false;
    }

    public static int J(int r32, RoundingMode r42) {
        if (r32 <= 0) goto L26;
        boolean r02 = true;
        switch(AbstractC0657a.f8714a[r42.ordinal()]) {
            case 1: goto L12;
            case 2: goto L22;
            case 3: goto L22;
            case 4: goto L10;
            case 5: goto L10;
            case 6: goto L7;
            case 7: goto L7;
            case 8: goto L7;
            default: goto L6;
        };
    L7:
        int r43 = Integer.numberOfLeadingZeros(r32);
        return (31 - r43) + ((~(~(((-1257966797) >>> r43) - r32))) >>> 31);
    L6:
        throw new AssertionError();
    L10:
        return 32 - Integer.numberOfLeadingZeros(r32 - 1);
    L12:
        if (r32 <= 0) goto L14;
        boolean r12 = true;
    L16:
        if (((r32 - 1) & r32) == 0) goto L20;
        r02 = false;
    L20:
        if ((r12 & r02) == true) goto L22;
        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
    L14:
        r12 = false;
    L22:
        return 31 - Integer.numberOfLeadingZeros(r32);
    L26:
        throw new IllegalArgumentException(AbstractC0028w.o("x (", r32, ") must be > 0"));
    }

    public static InterfaceC1696j K(InterfaceC1694h r12, InterfaceC1695i r22) {
        l.g(r22, "key");
        if (l.c(r12.getKey(), r22) == true) goto L5;
        return r12;
    L5:
        return C1697k.f15469a;
    }

    public static void L(InputConnection r02, EditorInfo r12, TextView r22) {
        if (r02 != null) goto L4;
        return;
    L4:
        if (r12.hintText != null) goto L11;
        ViewParent r03 = r22.getParent();
    L7:
        if ((r03 instanceof View) == false) goto L12;
        r03 = r03.getParent();
        goto L7
    L12:
        return;
    }

    public static InterfaceC1696j M(InterfaceC1694h r32, InterfaceC1696j r42) {
        l.g(r42, "context");
        if (r42 != C1697k.f15469a) goto L6;
        return r32;
    L6:
        return (InterfaceC1696j) r42.fold(r32, new C0319x(9, 0));
    }

    public static J1.b P(MappedByteBuffer r13) {
        ByteBuffer r132 = r13.duplicate();
        r132.order(ByteOrder.BIG_ENDIAN);
        r132.position(r132.position() + 4);
        int r02 = r132.getShort() & 65535;
        if (r02 > 100) goto L28;
        r132.position(r132.position() + 6);
        int r12 = 0;
        int r32 = 0;
    L6:
        if (r32 >= r02) goto L11;
        int r8 = r132.getInt();
        r132.position(r132.position() + 4);
        long r9 = r132.getInt() & 4294967295L;
        r132.position(r132.position() + 4);
        if (1835365473 == r8) goto L13;
        r32 = r32 + 1;
    L13:
        if (r9 == (-1)) goto L26;
        r132.position(r132.position() + ((int) (r9 - r132.position())));
        r132.position(r132.position() + 12);
        long r6 = r132.getInt() & 4294967295L;
    L16:
        if (r12 >= r6) goto L26;
        int r03 = r132.getInt();
        long r11 = r132.getInt() & 4294967295L;
        r132.getInt();
        if (1164798569 == r03) goto L23;
        if (1701669481 == r03) goto L23;
        r12 = r12 + 1;
    L23:
        r132.position((int) (r11 + r9));
        J1.b r04 = new J1.b();
        r132.order(ByteOrder.LITTLE_ENDIAN);
        int r22 = r132.position() + r132.getInt(r132.position());
        r04.f3110d = r132;
        r04.f3107a = r22;
        int r23 = r22 - r132.getInt(r22);
        r04.f3108b = r23;
        r04.f3109c = ((ByteBuffer) r04.f3110d).getShort(r23);
        return r04;
    L26:
        throw new IOException("Cannot read metadata.");
    L11:
        r9 = -1;
        goto L13
    L28:
        throw new IOException("Cannot read metadata.");
    }

    public static void S(Drawable r02, int r12) {
        AbstractC1247a.g(r02, r12);
    }

    public static int U(int r42) {
        return (int) (Integer.rotateLeft((int) (r42 * (-862048943)), 15) * 461845907);
    }

    public static H5.e V(g r22, int r32) {
        l.g(r22, "<this>");
        if (r32 <= 0) goto L5;
        boolean r02 = true;
    L6:
        Integer r12 = Integer.valueOf(r32);
        if (r02 == false) goto L15;
        if (r22.f2833c > 0) goto L13;
        r32 = -r32;
    L13:
        return new H5.e(r22.f2831a, r22.f2832b, r32);
    L15:
        throw new IllegalArgumentException("Step must be positive, was: " + r12 + '.');
    L5:
        r02 = false;
        goto L6
    }

    public static S.N W(Object r12) {
        return new S.N(r12.getClass().getSimpleName());
    }

    public static g X(int r22, int r32) {
        if (r32 > Integer.MIN_VALUE) goto L7;
        g r23 = g.f2838d;
        return g.f2838d;
    L7:
        return new g(r22, r32 - 1, 1);
    }

    public static final long Y(long r42, long r6) {
        int r02 = I.e(r42);
        int r12 = I.d(r42);
        if (I.e(r6) >= I.d(r42)) goto L23;
        if (I.e(r42) >= I.d(r6)) goto L23;
        if (I.e(r6) > I.e(r42)) goto L12;
        if (I.d(r42) > I.d(r6)) goto L12;
        r02 = I.e(r6);
        r12 = r02;
    L26:
        return I2.b.p(r02, r12);
    L12:
        if (I.e(r42) <= I.e(r6)) goto L14;
    L17:
        int r43 = I.e(r6);
        if (r02 >= I.d(r6)) goto L21;
        if (r43 > r02) goto L21;
        r02 = I.e(r6);
        int r44 = I.c(r6);
    L16:
        r12 = r12 - r44;
    L21:
        r12 = I.e(r6);
        goto L26
    L14:
        if (I.d(r6) > I.d(r42)) goto L17;
        r44 = I.c(r6);
    L23:
        if (r12 <= I.e(r6)) goto L26;
        r02 = r02 - I.c(r6);
        r44 = I.c(r6);
        goto L16
    }

    public static zzajb Z(AbstractC1202c r11, String r12) {
        if ((r11 instanceof o) == false) goto L7;
        o r112 = (o) r11;
        return new zzajb(r112.f12594a, r112.f12595b, "google.com", null, null, null, r12, null, null);
    L7:
        if ((r11 instanceof C1204e) == false) goto L11;
        return new zzajb(null, ((C1204e) r11).f12586a, "facebook.com", null, null, null, r12, null, null);
    L11:
        if ((r11 instanceof z) == false) goto L15;
        z r113 = (z) r11;
        String r52 = r113.f12611b;
        return new zzajb(null, r113.f12610a, "twitter.com", null, r52, null, r12, null, null);
    L15:
        if ((r11 instanceof n) == false) goto L19;
        return new zzajb(null, ((n) r11).f12593a, "github.com", null, null, null, r12, null, null);
    L19:
        if ((r11 instanceof w) == false) goto L23;
        return new zzajb(null, null, "playgames.google.com", null, null, ((w) r11).f12605a, r12, null, null);
    L23:
        if ((r11 instanceof F) == false) goto L30;
        F r114 = (F) r11;
        zzajb r02 = r114.f12552d;
        if (r02 != null) goto L31;
        String r9 = r114.f12553e;
        String r10 = r114.f12555l;
        return new zzajb(r114.f12550b, r114.f12551c, r114.f12549a, null, r114.f12554f, null, r12, r9, r10);
    L31:
        return r02;
    L30:
        throw new IllegalArgumentException("Unsupported credential type.");
    }

    public static c a() {
        return new c(1.0f, 1.0f);
    }

    public static final void b(C0102d r24, InterfaceC1006q r25, h0 r26, C0113o r27, float r28, C0997h r29, h r30, boolean r31, C0099a r32, m r33, a0.a r34, C0488p r35, int r36) {
        r35.U(1870896258);
        if (r35.f(r24) == false) goto L5;
        int r22 = 4;
    L6:
        int r23 = (r36 | r22) | 911961472;
        if ((306783379 & r23) == 306783378) goto L9;
    L12:
        r35.P();
        if ((r36 & 1) != 0) goto L15;
    L18:
        float r42 = 0;
        h0 r6 = new h0(r42, r42, r42, r42);
        C0113o r43 = C0113o.f845a;
        float r7 = 0;
        C0997h r8 = C0991b.f11150p;
        int r9 = (r23 & 14) | 196608;
        H r10 = new H();
        Object r11 = C0480l.f6456a;
        float r12 = AbstractC1706h.f15482a;
        AbstractC0477j0 r122 = A0.f1706f;
        Y0.b r13 = (Y0.b) r35.k(r122);
        boolean r52 = r35.c(r13.b());
        Object r02 = r35.I();
        if (r52 == true) goto L21;
        if (r02 == r11) goto L21;
    L22:
        C1770x r03 = (C1770x) r02;
        Object r53 = t0.f15848a;
        u.U r54 = AbstractC1751d.n(1, Float.valueOf(1));
        Object r123 = (Y0.b) r35.k(r122);
        Object r132 = (k) r35.k(A0.f1710l);
        if (((r9 & 14) ^ 6) <= 4) goto L27;
        if (r35.f(r24) == false) goto L27;
    L28:
        boolean r14 = true;
    L30:
        boolean r15 = ((((r14 | r35.f(r03)) | r35.f(r54)) | r35.f(r10)) | r35.f(r123)) | r35.f(r132);
        Object r92 = r35.I();
        if (r15 == true) goto L35;
        if (r92 == r11) goto L35;
        Object r16 = r92;
        int r93 = 0;
    L36:
        h r04 = (h) r16;
        int r17 = (-29360129) & r23;
        int r210 = (r23 & 14) | 432;
        if (((r210 & 14) ^ 6) <= 4) goto L41;
        if (r35.f(r24) == false) goto L41;
    L42:
        r93 = 1;
    L43:
        Object r211 = r35.I();
        if (r93 != 0) goto L46;
        if (r211 == r11) goto L46;
    L47:
        h r20 = r04;
        int r05 = r17;
        C0099a r222 = (C0099a) r211;
        m r232 = m.f17033a;
        C0113o r172 = r43;
        h0 r162 = r6;
        float r18 = r7;
        C0997h r19 = r8;
        boolean r21 = true;
    L48:
        r35.q();
        AbstractC0552a.n(r25, r24, r162, r20, r21, r18, r172, r222, r19, r232, r34, r35, ((r05 << 3) & 112) | 920153478, 224688);
        h0 r37 = r162;
        C0113o r44 = r172;
        float r55 = r18;
        C0997h r62 = r19;
        h r72 = r20;
        boolean r82 = r21;
        C0099a r94 = r222;
        m r102 = r232;
    L49:
        C0481l0 r133 = r35.s();
        if (r133 == null) goto L53;
        r133.f6460d = new C0116s(r24, r25, r37, r44, r55, r62, r72, r82, r94, r102, r34, r36);
        return;
    L53:
        return;
    L46:
        r211 = new C0099a(r24);
        r35.c0(r211);
    L41:
        if ((r210 & 6) != 4) goto L43;
    L35:
        r93 = 0;
        E r124 = new E(r24, new r(r93, r24, r132), r10);
        float r110 = y.l.f17032a;
        r16 = new h(r124, r03, r54);
        r35.c0(r16);
    L27:
        if ((r9 & 6) == 4) goto L28;
        r14 = false;
    L21:
        Object r56 = new C1770x(new f(r13));
        r35.c0(r56);
        r02 = r56;
        goto L22
    L15:
        if (r35.x() == true) goto L18;
        r35.N();
        r05 = r23 & (-29360129);
        r162 = r26;
        r172 = r27;
        r18 = r28;
        r19 = r29;
        r20 = r30;
        r21 = r31;
        r222 = r32;
        r232 = r33;
        goto L48
    L9:
        if (r35.z() == false) goto L12;
        r35.N();
        r37 = r26;
        r44 = r27;
        r55 = r28;
        r62 = r29;
        r72 = r30;
        r82 = r31;
        r94 = r32;
        r102 = r33;
        goto L49
    L5:
        r22 = 2;
        goto L6
    }

    public static final void c(A r7, Object r8, int r9, Object r10, C0488p r11, int r12) {
        r11.U(1439843069);
        if ((r12 & 6) == 0) goto L5;
        int r02 = r12;
    L11:
        if ((r12 & 48) != 0) goto L18;
        if (r11.f(r8) == false) goto L15;
        int r13 = 32;
    L16:
        r02 = r02 | r13;
        goto L18
    L15:
        r13 = 16;
    L18:
        if ((r12 & 384) != 0) goto L25;
        if (r11.d(r9) == false) goto L22;
        int r14 = 256;
    L23:
        r02 = r02 | r14;
        goto L25
    L22:
        r14 = 128;
    L25:
        if ((r12 & 3072) != 0) goto L32;
        if (r11.f(r10) == false) goto L29;
        int r15 = 2048;
    L30:
        r02 = r02 | r15;
        goto L32
    L29:
        r15 = 1024;
    L32:
        if ((r02 & 1171) == 1170) goto L34;
    L37:
        ((InterfaceC0715c) r8).a(r10, a0.f.b(980966366, new C0048q(r9, r7, r10), r11), r11, 48);
    L38:
        C0481l0 r112 = r11.s();
        if (r112 == null) goto L42;
        r112.f6460d = new A.r(r7, r8, r9, r10, r12);
        return;
    L42:
        return;
    L34:
        if (r11.z() == false) goto L37;
        r11.N();
        goto L38
    L5:
        if (r11.f(r7) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r12;
        goto L11
    L7:
        r03 = 2;
        goto L8
    }

    public static final C0274o d(K r42, InterfaceC0269j r52) {
        if (r42.i() != 1) goto L5;
        boolean r02 = true;
    L6:
        C0272m r43 = (C0272m) r42.f3188d;
        return new C0274o(h(r43, r02, true, r52), h(r43, r02, false, r52), r02);
    L5:
        r02 = false;
        goto L6
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public static final Object e(List r6, C0155l r7, AbstractC1783c r8) {
        if ((r8 instanceof C0149f) == false) goto L7;
        C0149f r02 = (C0149f) r8;
        int r12 = r02.f1460d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f1460d = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f1459c;
        Object r13 = EnumC1740a.f15587a;
        int r22 = r02.f1460d;
        if (r22 == 0) goto L20;
        if (r22 == 1) goto L19;
        if (r22 != 2) goto L18;
        Iterator r62 = r02.f1458b;
        x r72 = (x) r02.f1457a;
        K2.h.R(r82);     // Catch: Throwable -> L15
    L26:
        if (r62.hasNext() == false) goto L35;
        B5.c r83 = (B5.c) r62.next();
        r02.f1457a = r72;     // Catch: Throwable -> L15
        r02.f1458b = r62;     // Catch: Throwable -> L15
        r02.f1460d = 2;     // Catch: Throwable -> L15
        if (r83.invoke(r02) != r13) goto L26;
        return r13;
    L35:
        Throwable r63 = (Throwable) r72.f12981a;
        if (r63 == null) goto L38;
        throw r63;
    L38:
        return C1514n.f14137a;
    L15:
        th = move-exception;
        Object r23 = r72.f12981a;
        if (r23 != null) goto L34;
        r72.f12981a = th;
        goto L26
    L34:
        D5.b.i((Throwable) r23, th);
        goto L26
    L18:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L19:
        List r64 = (List) r02.f1457a;
        K2.h.R(r82);
    L24:
        r72 = new x();
        r62 = r64.iterator();
        goto L26
    L20:
        K2.h.R(r82);
        ArrayList r84 = new ArrayList();
        C0151h r24 = new C0151h(r6, r84, null);
        r02.f1457a = r84;
        r02.f1460d = 1;
        if (r7.a(r24, r02) == r13) goto L46;
        r64 = r84;
        goto L24
    L46:
        return r13;
    L7:
        r02 = new C0149f(r8);
        goto L8
    }

    public static final C0273n f(K r12, C0272m r13, C0273n r14) {
        boolean r02 = r12.f3186b;
        int r15 = r13.f3277c;
        int r22 = r13.f3276b;
        if (r02 == false) goto L5;
        int r9 = r22;
    L6:
        EnumC1506f[] r32 = EnumC1506f.f14125a;
        InterfaceC1505e r10 = I2.b.K(new K.r(r13, r9));
        if (r02 == false) goto L9;
        int r6 = r15;
    L10:
        InterfaceC1505e r122 = I2.b.K(new C0276q(r13, r9, r6, r12, r10));
        if (1 != r14.f3282c) goto L43;
        int r33 = r13.f3278d;
        if (r9 == r33) goto L47;
        G r42 = (G) r13.f3279e;
        int r52 = r42.e(r33);
        if (((Number) ((C1515o) r10).getValue()).intValue() != r52) goto L44;
        int r142 = r14.f3281b;
        long r43 = r42.k(r142);
        if (r33 == (-1)) goto L34;
        if (r9 == r33) goto L42;
        if (r22 < r15) goto L28;
        if (r22 <= r15) goto L28;
        boolean r16 = true;
    L30:
        if ((r02 ^ r16) == false) goto L33;
        if (r9 >= r33) goto L42;
    L33:
        if (r9 <= r33) goto L42;
    L28:
        r16 = false;
    L42:
        return r13.a(r9);
    L34:
        int r03 = I.f3713c;
        if (r142 == ((int) (r43 >> 32))) goto L46;
        if (r142 == ((int) (4294967295L & r43))) goto L46;
        return r13.a(r9);
    L46:
        return (C0273n) ((C1515o) r122).getValue();
    L44:
        return (C0273n) ((C1515o) r122).getValue();
    L47:
        return r14;
    L43:
        return (C0273n) ((C1515o) r122).getValue();
    L9:
        r6 = r22;
        goto L10
    L5:
        r9 = r15;
        goto L6
    }

    public static final C0273n h(C0272m r22, boolean r32, boolean r42, InterfaceC0269j r52) {
        if (r42 == false) goto L4;
        int r02 = r22.f3276b;
    L5:
        long r03 = r52.a(r22, r02);
        if ((r32 ^ r42) == false) goto L9;
        int r33 = I.f3713c;
        long r34 = r03 >> 32;
    L11:
        return r22.a((int) r34);
    L9:
        int r35 = I.f3713c;
        r34 = 4294967295L & r03;
        goto L11
    L4:
        r02 = r22.f3277c;
        goto L5
    }

    public static final C0273n l(C0273n r22, C0272m r32, int r42) {
        return new C0273n(((G) r32.f3279e).a(r42), r42, r22.f3282c);
    }

    public static void m(int r32, int r42, int r52) {
        if (r32 < 0) goto L10;
        if (r42 > r52) goto L10;
        if (r32 > r42) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(AbstractC0028w.n("fromIndex: ", r32, r42, " > toIndex: "));
    L10:
        throw new IndexOutOfBoundsException("fromIndex: " + r32 + ", toIndex: " + r42 + ", size: " + r52);
    }

    public static final InterfaceC1006q n(InterfaceC1006q r8, S r9) {
        return androidx.compose.ui.graphics.a.b(r8, 0.0f, 0.0f, 0.0f, 0.0f, r9, true, 124927);
    }

    public static final InterfaceC1006q o(InterfaceC1006q r8) {
        return androidx.compose.ui.graphics.a.b(r8, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 126975);
    }

    public static float p(float r12, float r22) {
        if (r12 < r22) goto L5;
        return r12;
    L5:
        return r22;
    }

    public static long q(long r12, long r32) {
        if (r12 < r32) goto L5;
        return r12;
    L5:
        return r32;
    }

    public static Comparable r(Y0.e r12, Y0.e r22) {
        if (r12.compareTo(r22) < 0) goto L5;
        return r12;
    L5:
        return r22;
    }

    public static float s(float r12, float r22) {
        if (r12 > r22) goto L5;
        return r12;
    L5:
        return r22;
    }

    public static long t(long r12, long r32) {
        if (r12 > r32) goto L5;
        return r12;
    L5:
        return r32;
    }

    public static double u(double r12, double r32, double r52) {
        if (r32 > r52) goto L12;
        if (r12 >= r32) goto L8;
        return r32;
    L8:
        if (r12 <= r52) goto L10;
        return r52;
    L10:
        return r12;
    L12:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r52 + " is less than minimum " + r32 + '.');
    }

    public static float v(float r22, float r32, float r42) {
        if (r32 > r42) goto L12;
        if (r22 >= r32) goto L8;
        return r32;
    L8:
        if (r22 <= r42) goto L10;
        return r42;
    L10:
        return r22;
    L12:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r42 + " is less than minimum " + r32 + '.');
    }

    public static int w(int r22, int r32, int r42) {
        if (r32 > r42) goto L9;
        if (r22 >= r32) goto L5;
        return r32;
    L5:
        if (r22 <= r42) goto L7;
        return r42;
    L7:
        return r22;
    L9:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r42 + " is less than minimum " + r32 + '.');
    }

    public static long x(long r12, long r32, long r52) {
        if (r32 > r52) goto L12;
        if (r12 >= r32) goto L8;
        return r32;
    L8:
        if (r12 <= r52) goto L10;
        return r52;
    L10:
        return r12;
    L12:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r52 + " is less than minimum " + r32 + '.');
    }

    public static Comparable y(Float r22, d r32) {
        if (r32.a() == true) goto L16;
        float r02 = r32.f2829a;
        if (d.b(r22, Float.valueOf(r02)) == true) goto L7;
    L9:
        float r33 = r32.f2830b;
        if (d.b(Float.valueOf(r33), r22) == true) goto L12;
        return r22;
    L12:
        if (d.b(r22, Float.valueOf(r33)) == false) goto L14;
        return r22;
    L14:
        return Float.valueOf(r33);
    L7:
        if (d.b(Float.valueOf(r02), r22) == true) goto L9;
        return Float.valueOf(r02);
    L16:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + r32 + '.');
    }

    public static boolean z(View r42, KeyEvent r52) {
        WeakHashMap r02 = N.f15274a;
        if (Build.VERSION.SDK_INT >= 28) goto L38;
        ArrayList r03 = M.f15270d;
        M r12 = (M) r42.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference r32 = null;
        if (r12 != null) goto L8;
        r12 = new M();
        r12.f15271a = null;
        r12.f15272b = null;
        r12.f15273c = null;
        r42.setTag(R.id.tag_unhandled_key_event_manager, r12);
    L8:
        WeakReference r43 = r12.f15273c;
        if (r43 != null) goto L11;
    L13:
        r12.f15273c = new WeakReference(r52);
        if (r12.f15272b != null) goto L16;
        r12.f15272b = new SparseArray();
    L16:
        SparseArray r44 = r12.f15272b;
        if (r52.getAction() != 1) goto L21;
        int r04 = r44.indexOfKey(r52.getKeyCode());
        if (r04 < 0) goto L21;
        r32 = (WeakReference) r44.valueAt(r04);
        r44.removeAt(r04);
    L21:
        if (r32 != null) goto L23;
        r32 = (WeakReference) r44.get(r52.getKeyCode());
    L23:
        if (r32 == null) goto L37;
        View r45 = (View) r32.get();
        if (r45 == null) goto L36;
        if (r45.isAttachedToWindow() == false) goto L36;
        ArrayList r46 = (ArrayList) r45.getTag(R.id.tag_unhandled_key_listeners);
        if (r46 == null) goto L36;
        int r53 = r46.size() - 1;
        if (r53 < 0) goto L36;
        r46.get(r53).getClass();
        throw new ClassCastException();
    L36:
        return true;
    L37:
        return false;
    L11:
        if (r43.get() != r52) goto L13;
        return false;
    L38:
        return false;
    }

    public abstract InputFilter[] E(InputFilter[] r12);

    public abstract boolean H();

    public abstract void N(C0975g r12, C0975g r22);

    public abstract void O(C0975g r12, Thread r22);

    public abstract void Q(boolean r12);

    public abstract void R(boolean r12);

    public abstract void T(C0744J r12, C0744J r22, Window r32, View r42, boolean r52, boolean r6);

    public abstract boolean i(AbstractFutureC0976h r12, C0972d r22);

    public abstract boolean j(AbstractFutureC0976h r12, Object r22, Object r32);

    public abstract boolean k(AbstractFutureC0976h r12, C0975g r22, C0975g r32);

    public void g(Window r12) {
    }
}
