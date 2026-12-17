package E0;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import java.util.LinkedHashMap;
import r.C1609r;

/* loaded from: classes.dex */
public final class U implements ViewTranslationCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final U f1938a = null;

    static {
        f1938a = new U();
    }

    public final boolean onClearTranslation(View r15) {
        kotlin.jvm.internal.l.e(r15, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        g0.c r152 = ((B) r15).getContentCaptureManager$ui_release();
        r152.f12122l = 1;
        C1609r r153 = r152.g();
        Object[] r12 = r153.f15051c;
        long[] r154 = r153.f15049a;
        int r22 = r154.length - 2;
        if (r22 < 0) goto L28;
        int r42 = 0;
    L5:
        long r52 = r154[r42];
        if (((((~r52) << 7) & r52) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r7 = 8 - ((~(r42 - r22)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L25;
        if ((255 & r52) >= 128) goto L24;
        K0.j r10 = ((C0180d1) r12[(r42 << 3) + r9]).f2032a.f3377d;
        K0.u r11 = K0.r.f3422w;
        LinkedHashMap r102 = r10.f3366a;
        Object r112 = r102.get(r11);
        Object r122 = null;
        if (r112 != null) goto L14;
        r112 = null;
    L14:
        if (r112 == null) goto L24;
        Object r103 = r102.get(K0.i.f3351l);
        if (r103 == null) goto L19;
        r122 = r103;
    L19:
        K0.a r123 = (K0.a) r122;
        if (r123 == null) goto L24;
        B5.a r104 = (B5.a) r123.f3331b;
        if (r104 == null) goto L24;
        Boolean r105 = (Boolean) r104.invoke();
    L24:
        r52 = r52 >> 8;
        r9 = r9 + 1;
        goto L8
    L25:
        if (r7 != 8) goto L28;
    L26:
        if (r42 == r22) goto L28;
        r42 = r42 + 1;
    L28:
        return true;
    }

    public final boolean onHideTranslation(View r15) {
        kotlin.jvm.internal.l.e(r15, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        g0.c r152 = ((B) r15).getContentCaptureManager$ui_release();
        r152.f12122l = 1;
        C1609r r153 = r152.g();
        Object[] r12 = r153.f15051c;
        long[] r154 = r153.f15049a;
        int r22 = r154.length - 2;
        if (r22 < 0) goto L29;
        int r42 = 0;
    L5:
        long r52 = r154[r42];
        if (((((~r52) << 7) & r52) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L27;
        int r7 = 8 - ((~(r42 - r22)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L26;
        if ((255 & r52) >= 128) goto L25;
        K0.j r10 = ((C0180d1) r12[(r42 << 3) + r9]).f2032a.f3377d;
        K0.u r11 = K0.r.f3422w;
        LinkedHashMap r102 = r10.f3366a;
        Object r112 = r102.get(r11);
        Object r122 = null;
        if (r112 != null) goto L15;
        r112 = null;
    L15:
        if (kotlin.jvm.internal.l.c(r112, Boolean.TRUE) == false) goto L25;
        Object r103 = r102.get(K0.i.f3350k);
        if (r103 == null) goto L20;
        r122 = r103;
    L20:
        K0.a r123 = (K0.a) r122;
        if (r123 == null) goto L25;
        B5.c r104 = (B5.c) r123.f3331b;
        if (r104 == null) goto L25;
        Boolean r105 = (Boolean) r104.invoke(Boolean.FALSE);
    L25:
        r52 = r52 >> 8;
        r9 = r9 + 1;
        goto L8
    L26:
        if (r7 != 8) goto L29;
    L27:
        if (r42 == r22) goto L29;
        r42 = r42 + 1;
    L29:
        return true;
    }

    public final boolean onShowTranslation(View r14) {
        kotlin.jvm.internal.l.e(r14, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        g0.c r142 = ((B) r14).getContentCaptureManager$ui_release();
        r142.f12122l = 2;
        C1609r r143 = r142.g();
        Object[] r12 = r143.f15051c;
        long[] r144 = r143.f15049a;
        int r22 = r144.length - 2;
        if (r22 < 0) goto L29;
        int r32 = 0;
    L5:
        long r42 = r144[r32];
        if (((((~r42) << 7) & r42) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L27;
        int r6 = 8 - ((~(r32 - r22)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L26;
        if ((255 & r42) >= 128) goto L25;
        K0.j r9 = ((C0180d1) r12[(r32 << 3) + r8]).f2032a.f3377d;
        K0.u r10 = K0.r.f3422w;
        LinkedHashMap r92 = r9.f3366a;
        Object r102 = r92.get(r10);
        Object r11 = null;
        if (r102 != null) goto L15;
        r102 = null;
    L15:
        if (kotlin.jvm.internal.l.c(r102, Boolean.FALSE) == false) goto L25;
        Object r93 = r92.get(K0.i.f3350k);
        if (r93 == null) goto L20;
        r11 = r93;
    L20:
        K0.a r112 = (K0.a) r11;
        if (r112 == null) goto L25;
        B5.c r94 = (B5.c) r112.f3331b;
        if (r94 == null) goto L25;
        Boolean r95 = (Boolean) r94.invoke(Boolean.TRUE);
    L25:
        r42 = r42 >> 8;
        r8 = r8 + 1;
        goto L8
    L26:
        if (r6 == 8) goto L27;
        return true;
    L27:
        if (r32 == r22) goto L40;
        r32 = r32 + 1;
        goto L5
    L40:
        return true;
    L29:
        return true;
    }
}
