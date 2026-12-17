package D3;

import S0.r;
import T3.A;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import f5.u;
import g2.InterfaceC1128b;
import java.util.concurrent.Executors;
import l0.I;
import l0.K;
import l0.S;
import u.p0;

/* loaded from: classes.dex */
public class f implements Z, InterfaceC1128b, S, p0 {

    /* renamed from: b, reason: collision with root package name */
    public static f f1579b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1580a;

    public /* synthetic */ f(int r12) {
        this.f1580a = r12;
    }

    public static u c(int r22) {
        int r23 = Math.min(1048576, Math.max(4096, r22));
        return new u(new Y5.g(), r23);
    }

    @Override // androidx.lifecycle.Z
    public X a(Class r52) {
        switch(this.f1580a) {
            case 6: goto L20;
            default: goto L21;
        };
    L21:
        Object r12 = r52.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: IllegalAccessException -> L7 InstantiationException -> L9 NoSuchMethodException -> L11
        kotlin.jvm.internal.l.f(r12, "{\n            modelClass…).newInstance()\n        }");     // Catch: IllegalAccessException -> L7 InstantiationException -> L9 NoSuchMethodException -> L11
        return (X) r12;
    L7:
        e = move-exception;
        throw new RuntimeException("Cannot create an instance of " + r52, e);
    L9:
        e = move-exception;
        throw new RuntimeException("Cannot create an instance of " + r52, e);
    L11:
        e = move-exception;
        throw new RuntimeException("Cannot create an instance of " + r52, e);
    L20:
        return new R1.c();
    }

    @Override // u.o0
    public /* synthetic */ boolean b() {
        return false;
    }

    public boolean d(CharSequence r12) {
        return r12 instanceof p1.e;
    }

    @Override // l0.S
    public K e(long r32, Y0.k r52, Y0.b r6) {
        return new I(K2.h.c(0, r32));
    }

    @Override // androidx.lifecycle.Z
    public X f(kotlin.jvm.internal.e r22, P1.c r32) {
        switch(this.f1580a) {
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        return i(A.y(r22), r32);
    L7:
        return r.a(this, r22, r32);
    }

    @Override // u.o0
    public u.r g(long r52, u.r r7, u.r r8, u.r r9) {
        if (r52 >= (0 * 1000000)) goto L5;
        return r7;
    L5:
        return r8;
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        return new H2.a(Executors.newSingleThreadExecutor(), 2);
    }

    @Override // u.p0
    public int h() {
        return 0;
    }

    @Override // androidx.lifecycle.Z
    public X i(Class r12, P1.c r22) {
        switch(this.f1580a) {
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        return a(r12);
    L7:
        return a(r12);
    }

    @Override // u.o0
    public long m(u.r r32, u.r r42, u.r r52) {
        return 0 * 1000000;
    }

    @Override // u.p0
    public int o() {
        return 0;
    }

    @Override // u.o0
    public u.r r(u.r r12, u.r r22, u.r r32) {
        return r32;
    }

    public String toString() {
        switch(this.f1580a) {
            case 13: goto L6;
            default: goto L5;
        };
    L6:
        return "RectangleShape";
    L5:
        return super.toString();
    }

    @Override // u.o0
    public u.r p(long r12, u.r r32, u.r r42, u.r r52) {
        return r52;
    }
}
