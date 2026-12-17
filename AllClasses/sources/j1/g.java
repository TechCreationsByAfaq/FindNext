package j1;

import B3.C0089n;
import B3.G;
import B3.RunnableC0081f;
import I1.m;
import L5.C0;
import a2.C0620q1;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import c5.m0;
import c5.p0;
import i1.C1189f;
import i1.C1191h;
import i1.InterfaceC1188e;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o1.AbstractC1493e;
import o1.C1492d;
import o1.CallableC1491c;
import r.C1590H;
import r.C1606o;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final D5.b f12675a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C1606o f12676b = null;

    static {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 < 29) goto L6;
        f12675a = new l();
    L19:
        f12676b = new C1606o(16);
        return;
    L6:
        if (r02 < 28) goto L9;
        f12675a = new k();
        goto L19
    L9:
        if (r02 < 26) goto L12;
        f12675a = new j();
        goto L19
    L12:
        if (r02 < 24) goto L18;
        Method r03 = i.f12682k;
        if (r03 != null) goto L16;
        Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
    L16:
        if (r03 == null) goto L18;
        f12675a = new i();
    L18:
        f12675a = new h();
        goto L19
    }

    public static Typeface a(Context r15, InterfaceC1188e r16, Resources r17, int r18, String r19, int r20, int r21, C0089n r22, boolean r23) {
        int r32 = 14;
        int r52 = 17;
        boolean r6 = false;
        if ((r16 instanceof C1191h) == false) goto L75;
        C1191h r12 = (C1191h) r16;
        String r8 = r12.f12512d;
        Typeface r10 = null;
        if (r8 != null) goto L7;
    L14:
        Typeface r82 = null;
    L15:
        if (r82 == null) goto L19;
        if (r22 == null) goto L18;
        new Handler(Looper.getMainLooper()).post(new RunnableC0081f(r52, r22, r82));
    L18:
        return r82;
    L19:
        if (r23 == true) goto L21;
        if (r22 == null) goto L22;
    L23:
        boolean r53 = false;
    L27:
        if (r23 == false) goto L29;
        int r11 = r12.f12510b;
    L30:
        Handler r122 = new Handler(Looper.getMainLooper());
        C2.f r13 = new C2.f(16, r6);
        r13.f898b = r22;
        G r62 = r12.f12509a;
        p0 r14 = new p0(19, r13, r122);
        if (r53 == false) goto L53;
        C1606o r110 = AbstractC1493e.f14093a;
        String r24 = ((String) r62.f541f) + "-" + r21;
        Typeface r111 = (Typeface) AbstractC1493e.f14093a.get(r24);
        if (r111 == null) goto L36;
        r122.post(new C0(r32, r13, r111));
    L35:
        r10 = r111;
    L80:
        if (r10 == null) goto L82;
        f12676b.put(b(r17, r18, r19, r20, r21), r10);
    L82:
        return r10;
    L36:
        if (r11 != (-1)) goto L86;
        C1492d r02 = AbstractC1493e.a(r24, r15, r62, r21);
        r14.t(r02);
        r10 = r02.f14091a;
        goto L80
    L86:
    L52:
        ((Handler) r14.f10033c).post(new m((C2.f) r14.f10032b, -3));
        goto L80
    L87:
        C1492d r03 = (C1492d) AbstractC1493e.f14094b.submit(new CallableC1491c(r24, r15, r62, r21, 0)).get(r11, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L52
        r14.t(r03);     // Catch: InterruptedException -> L52
        r10 = r03.f14091a;     // Catch: InterruptedException -> L52
        goto L80
    L43:
        e = move-exception;
        throw e;     // Catch: InterruptedException -> L52
    L45:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: InterruptedException -> L52
    L48:
        throw new InterruptedException("timeout");     // Catch: InterruptedException -> L52
    L53:
        C1606o r112 = AbstractC1493e.f14093a;
        String r83 = ((String) r62.f541f) + "-" + r21;
        r111 = (Typeface) AbstractC1493e.f14093a.get(r83);
        if (r111 == null) goto L56;
        r122.post(new C0(r32, r13, r111));
        goto L35
    L56:
        C0620q1 r113 = new C0620q1(r14, 1);
        Object r33 = AbstractC1493e.f14095c;
        monitor-enter(r33);
        C1590H r25 = AbstractC1493e.f14096d;     // Catch: Throwable -> L63
        ArrayList r42 = (ArrayList) r25.get(r83);     // Catch: Throwable -> L63
        if (r42 == null) goto L65;
        r42.add(r113);     // Catch: Throwable -> L63
        monitor-exit(r33);     // Catch: Throwable -> L63
    L83:
        goto L80
    L65:
        ArrayList r43 = new ArrayList();     // Catch: Throwable -> L63
        r43.add(r113);     // Catch: Throwable -> L63
        r25.put(r83, r43);     // Catch: Throwable -> L63
        monitor-exit(r33);     // Catch: Throwable -> L63
        CallableC1491c r9 = new CallableC1491c(r83, r15, r62, r21, 1);
        ThreadPoolExecutor r04 = AbstractC1493e.f14094b;
        C0620q1 r114 = new C0620q1(r83, 2);
        if (Looper.myLooper() != null) goto L70;
        Handler r26 = new Handler(Looper.getMainLooper());
    L71:
        m0 r34 = new m0();
        r34.f10012b = r9;
        r34.f10013c = r114;
        r34.f10014d = r26;
        r04.execute(r34);
        goto L83
    L70:
        r26 = new Handler();
    L63:
        th = move-exception;
        throw th;
    L29:
        r11 = -1;
    L22:
        r53 = true;
        goto L27
    L21:
        if (r12.f12511c != 0) goto L23;
    L7:
        if (r8.isEmpty() == true) goto L14;
        r82 = Typeface.create(r8, 0);
        Typeface r115 = Typeface.create(Typeface.DEFAULT, 0);
        if (r82 == null) goto L14;
        if (r82.equals(r115) == true) goto L14;
    L75:
        r10 = f12675a.l(r15, (C1189f) r16, r17, r21);
        if (r22 == null) goto L80;
        if (r10 == null) goto L79;
        new Handler(Looper.getMainLooper()).post(new RunnableC0081f(r52, r22, r10));
        goto L80
    L79:
        r22.a(-3);
        goto L80
    }

    public static String b(Resources r12, int r22, String r32, int r42, int r52) {
        return r12.getResourcePackageName(r22) + '-' + r32 + '-' + r42 + '-' + r22 + '-' + r52;
    }
}
