package m5;

import I1.x;
import K2.d;
import K2.e;
import R0.i;
import R0.k;
import R0.m;
import R0.n;
import android.content.Context;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.Selection;
import e5.AbstractC1033d0;
import e5.a2;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.l;
import l0.F;
import m2.InterfaceC1365a;
import u.C1766t;

/* renamed from: m5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1380c implements e, n, T5.a, a2, InterfaceC1365a {
    public static final float[] a() {
        float[] r02 = C1766t.f15831s;
        if (r02 != null) goto L7;
        float[] r03 = new float[91];
        C1766t.f15831s = r03;
        return r03;
    L7:
        return r02;
    }

    public static Typeface d(String r12, k r22, int r32) {
        if (i.a(r32, 0) == true) goto L5;
    L11:
        int r23 = I2.b.C(r22, r32);
        if (r12 == null) goto L18;
        if (r12.length() == 0) goto L18;
        return Typeface.create(r12, r23);
    L18:
        return Typeface.defaultFromStyle(r23);
    L5:
        if (l.c(r22, k.f6245c) == false) goto L11;
        if (r12 == null) goto L10;
        if (r12.length() != 0) goto L11;
    L10:
        return Typeface.DEFAULT;
    }

    public static boolean i(K1.b r7, Editable r8, int r9, int r10, boolean r11) {
        if (r8 == null) goto L100;
        if (r9 < 0) goto L101;
        if (r10 < 0) goto L107;
        int r12 = Selection.getSelectionStart(r8);
        int r22 = Selection.getSelectionEnd(r8);
        if (r12 == (-1)) goto L102;
        if (r22 == (-1)) goto L103;
        if (r12 == r22) goto L13;
        return false;
    L13:
        if (r11 == false) goto L69;
        int r92 = Math.max(r9, 0);
        int r112 = r8.length();
        if (r12 < 0) goto L19;
        if (r112 < r12) goto L19;
        if (r92 < 0) goto L19;
    L20:
        boolean r113 = false;
    L21:
        if (r92 == 0) goto L41;
        r12 = r12 - 1;
        if (r12 < 0) goto L25;
        char r52 = r8.charAt(r12);
        if (r113 == true) goto L31;
        if (Character.isSurrogate(r52) == false) goto L36;
        if (Character.isHighSurrogate(r52) == true) goto L19;
        r113 = true;
        goto L21
    L36:
        r92 = r92 - 1;
        goto L21
    L31:
        if (Character.isHighSurrogate(r52) == false) goto L19;
        r92 = r92 - 1;
        goto L20
    L25:
        if (r113 == true) goto L19;
        r12 = 0;
    L41:
        int r93 = Math.max(r10, 0);
        int r102 = r8.length();
        if (r22 < 0) goto L46;
        if (r102 < r22) goto L46;
        if (r93 < 0) goto L46;
    L47:
        boolean r114 = false;
    L48:
        if (r93 == 0) goto L49;
        if (r22 >= r102) goto L51;
        char r53 = r8.charAt(r22);
        if (r114 == true) goto L56;
        if (Character.isSurrogate(r53) == false) goto L61;
        if (Character.isLowSurrogate(r53) == true) goto L46;
        r22 = r22 + 1;
        r114 = true;
        goto L48
    L61:
        r93 = r93 - 1;
        r22 = r22 + 1;
        goto L48
    L56:
        if (Character.isLowSurrogate(r53) == false) goto L46;
        r93 = r93 - 1;
        r22 = r22 + 1;
        goto L47
    L51:
        if (r114 == true) goto L46;
    L66:
        if (r12 == (-1)) goto L104;
        if (r102 == (-1)) goto L109;
    L70:
        x[] r94 = (x[]) r8.getSpans(r12, r102, x.class);
        if (r94 != null) goto L73;
        return false;
    L73:
        if (r94.length <= 0) goto L106;
        int r115 = r94.length;
        int r23 = 0;
    L75:
        if (r23 >= r115) goto L77;
        x r32 = r94[r23];
        int r54 = r8.getSpanStart(r32);
        int r33 = r8.getSpanEnd(r32);
        r12 = Math.min(r54, r12);
        r102 = Math.max(r33, r102);
        r23 = r23 + 1;
        goto L75
    L77:
        int r95 = Math.max(r12, 0);
        int r103 = Math.min(r102, r8.length());
        r7.beginBatchEdit();
        r8.delete(r95, r103);
        r7.endBatchEdit();
        return true;
    L106:
        return false;
    L109:
        return false;
    L104:
        return false;
    L49:
        r102 = r22;
    L46:
        r102 = -1;
    L19:
        r12 = -1;
        goto L41
    L69:
        r12 = Math.max(r12 - r9, 0);
        r102 = Math.min(r22 + r10, r8.length());
        goto L70
    L103:
        return false;
    L102:
        return false;
    L107:
        return false;
    L101:
        return false;
    L100:
        return false;
    }

    public static F j(List r6, float r7, int r8) {
        if ((r8 & 4) == 0) goto L6;
        r7 = Float.POSITIVE_INFINITY;
    L6:
        return new F(r6, I2.b.j(0.0f, 0.0f), I2.b.j(0.0f, r7));
    }

    @Override // m2.InterfaceC1365a
    public long b() {
        return System.currentTimeMillis();
    }

    @Override // e5.a2
    public Object c() {
        return Executors.newCachedThreadPool(AbstractC1033d0.e("grpc-okhttp-%d"));
    }

    @Override // R0.n
    public Typeface e(k r22, int r32) {
        return d(null, r22, r32);
    }

    @Override // e5.a2
    public void f(Object r12) {
        ((ExecutorService) ((Executor) r12)).shutdown();
    }

    @Override // K2.e
    public d g(Context r52, String r6, K2.c r7) {
        d r02 = new d();
        int r12 = r7.e(r52, r6);
        r02.f3450a = r12;
        int r22 = 1;
        int r32 = 0;
        if (r12 == 0) goto L5;
        int r53 = r7.d(r52, r6, false);
        r02.f3451b = r53;
    L6:
        int r62 = r02.f3450a;
        if (r62 != 0) goto L10;
        if (r53 != 0) goto L11;
        r22 = 0;
    L13:
        r02.f3452c = r22;
        return r02;
    L11:
        if (r32 < r53) goto L13;
        r22 = -1;
        goto L13
    L10:
        r32 = r62;
        goto L11
    L5:
        r53 = r7.d(r52, r6, true);
        r02.f3451b = r53;
        goto L6
    }

    @Override // R0.n
    public Typeface h(m r52, k r6, int r7) {
        r52.getClass();
        int r53 = r6.f6251a / 100;
        if (r53 < 0) goto L7;
        if (r53 >= 2) goto L7;
        String r54 = "sans-serif-thin";
    L24:
        Typeface r22 = null;
        if (r54.length() == 0) goto L32;
        Typeface r55 = d(r54, r6, r7);
        if (l.c(r55, Typeface.create(Typeface.DEFAULT, I2.b.C(r6, r7))) == true) goto L32;
        if (l.c(r55, d(null, r6, r7)) == true) goto L32;
        r22 = r55;
    L32:
        if (r22 == null) goto L34;
        return r22;
    L34:
        return d("sans-serif", r6, r7);
    L7:
        if (2 > r53) goto L10;
        if (r53 >= 4) goto L10;
        r54 = "sans-serif-light";
    L10:
        if (r53 != 4) goto L13;
    L23:
        r54 = "sans-serif";
        goto L24
    L13:
        if (r53 != 5) goto L16;
        r54 = "sans-serif-medium";
        goto L24
    L16:
        if (6 > r53) goto L19;
        if (r53 < 8) goto L23;
    L19:
        if (8 > r53) goto L23;
        if (r53 >= 11) goto L23;
        r54 = "sans-serif-black";
        goto L24
    }
}
