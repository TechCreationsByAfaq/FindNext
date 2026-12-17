package g0;

import B3.AbstractC0083h;
import B3.RunnableC0081f;
import E0.AbstractC0192i;
import E0.C0180d1;
import K0.i;
import K0.o;
import K0.r;
import M0.C0327f;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import com.mapbox.common.location.e;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.internal.l;

/* renamed from: g0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1118a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1118a f12110a = null;

    static {
        f12110a = new C1118a();
    }

    public static void a(c r6, LongSparseArray r7) {
        int r02 = 0;
    L4:
        if (r02 >= r7.size()) goto L24;
        int r12 = r02 + 1;
        long r22 = r7.keyAt(r02);
        ViewTranslationResponse r03 = AbstractC0192i.n(r7.get(r22));
        if (r03 == null) goto L23;
        TranslationResponseValue r04 = AbstractC0192i.k(r03);
        if (r04 == null) goto L23;
        CharSequence r05 = AbstractC0192i.o(r04);
        if (r05 == null) goto L23;
        C0180d1 r23 = (C0180d1) r6.g().f((int) r22);
        if (r23 == null) goto L23;
        o r24 = r23.f2032a;
        if (r24 == null) goto L23;
        Object r25 = r24.f3377d.f3366a.get(i.j);
        if (r25 != null) goto L18;
        r25 = null;
    L18:
        K0.a r26 = (K0.a) r25;
        if (r26 == null) goto L23;
        B5.c r27 = (B5.c) r26.f3331b;
        if (r27 == null) goto L23;
        Boolean r06 = (Boolean) r27.invoke(new C0327f(6, r05.toString(), null));
    L23:
        r02 = r12;
        goto L4
    }

    public final void b(c r7, long[] r8, int[] r9, Consumer<ViewTranslationRequest> r10) {
        int r92 = r8.length;
        int r02 = 0;
    L3:
        if (r02 >= r92) goto L17;
        C0180d1 r12 = (C0180d1) r7.g().f((int) r8[r02]);
        if (r12 == null) goto L16;
        o r13 = r12.f2032a;
        if (r13 == null) goto L16;
        AbstractC0192i.p();
        ViewTranslationRequest.Builder r22 = AbstractC0192i.l(e.f(r7.f12116a), r13.g);
        Object r14 = r13.f3377d.f3366a.get(r.f3420u);
        if (r14 != null) goto L11;
        r14 = null;
    L11:
        List r15 = (List) r14;
        if (r15 == null) goto L16;
        String r16 = v0.c.G("\n", r15);
        if (r16 == null) goto L16;
        AbstractC0192i.B(r22, AbstractC0192i.j(new C0327f(6, r16, null)));
        AbstractC0083h.y(r10, AbstractC0192i.m(r22));
    L16:
        r02 = r02 + 1;
        goto L3
    }

    public final void c(c r42, LongSparseArray<ViewTranslationResponse> r52) {
        if (Build.VERSION.SDK_INT >= 31) goto L6;
        return;
    L6:
        if (l.c(Looper.getMainLooper().getThread(), Thread.currentThread()) == false) goto L8;
        a(r42, r52);
        return;
    L8:
        r42.f12116a.post(new RunnableC0081f(16, r42, r52));
    }
}
