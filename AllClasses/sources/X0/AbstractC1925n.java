package x0;

import K.K;
import android.view.MotionEvent;
import c5.p0;
import k0.C1243c;
import k0.C1246f;

/* renamed from: x0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1925n {

    /* renamed from: a, reason: collision with root package name */
    public static final C1912a f16745a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final StackTraceElement[] f16746b = null;

    static {
        f16745a = new C1912a(1000);
        new C1912a(1007);
        new C1912a(1008);
        new C1912a(1002);
        f16746b = new StackTraceElement[0];
    }

    public static final boolean a(C1927p r12) {
        if (r12.f16754h == false) goto L5;
    L7:
        return false;
    L5:
        if (r12.f16751d == false) goto L7;
        return true;
    }

    public static final boolean b(C1927p r12) {
        if (r12.b() == false) goto L5;
    L9:
        return false;
    L5:
        if (r12.f16754h == false) goto L9;
        if (r12.f16751d == true) goto L9;
        return true;
    }

    public static final boolean c(C1927p r12) {
        if (r12.f16754h == true) goto L5;
    L7:
        return false;
    L5:
        if (r12.f16751d == true) goto L7;
        return true;
    }

    public static final boolean d(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final boolean e(int r02, int r12) {
        if (r02 != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public static final boolean f(C1927p r42, long r52) {
        long r02 = r42.f16750c;
        float r43 = C1243c.d(r02);
        float r03 = C1243c.e(r02);
        int r12 = (int) (r52 >> 32);
        int r53 = (int) (r52 & 4294967295L);
        if (r43 >= 0.0f) goto L5;
    L12:
        return true;
    L5:
        if (r43 > r12) goto L12;
        if (r03 < 0.0f) goto L12;
        if (r03 > r53) goto L12;
        return false;
    }

    public static final boolean g(C1927p r7, long r8, long r10) {
        if (e(r7.f16755i, 1) == false) goto L5;
        long r22 = r7.f16750c;
        float r72 = C1243c.d(r22);
        float r02 = C1243c.e(r22);
        float r23 = -C1246f.d(r10);
        float r42 = C1246f.d(r10) + ((int) (r8 >> 32));
        float r32 = -C1246f.b(r10);
        float r9 = C1246f.b(r10) + ((int) (r8 & 4294967295L));
        if (r72 >= r23) goto L9;
        return true;
    L9:
        if (r72 <= r42) goto L11;
        return true;
    L11:
        if (r02 >= r32) goto L13;
        return true;
    L13:
        if (r02 > r9) goto L20;
        return false;
    L20:
        return true;
    L5:
        return f(r7, r8);
    }

    public static final long h(C1927p r42, boolean r52) {
        long r02 = r42.g;
        long r03 = C1243c.h(r42.f16750c, r02);
        if (r52 == false) goto L5;
        return r03;
    L5:
        if (r42.b() == false) goto L9;
        return 0;
    L9:
        return r03;
    }

    public static final void i(C1918g r22, long r32, B5.c r52, boolean r6) {
        K r23 = r22.f16735b;
        if (r23 == null) goto L5;
        MotionEvent r24 = (MotionEvent) ((p0) r23.f3188d).f10033c;
    L6:
        if (r24 == null) goto L13;
        int r02 = r24.getAction();
        if (r6 == false) goto L10;
        r24.setAction(3);
    L10:
        r24.offsetLocation(-C1243c.d(r32), -C1243c.e(r32));
        r52.invoke(r24);
        r24.offsetLocation(C1243c.d(r32), C1243c.e(r32));
        r24.setAction(r02);
        return;
    L13:
        throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
    L5:
        r24 = null;
        goto L6
    }
}
