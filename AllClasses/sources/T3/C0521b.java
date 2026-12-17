package T3;

import com.google.protobuf.AbstractC0891a;
import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import java.util.List;
import u.AbstractC1756i;

/* renamed from: T3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0521b extends com.google.protobuf.D implements InterfaceC0523c {
    private static final C0521b DEFAULT_INSTANCE = null;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private com.google.protobuf.J values_;

    static {
        C0521b r02 = new C0521b();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0521b.class, r02);
    }

    public C0521b() {
        this.values_ = C0918n0.f10849d;
    }

    public static C0519a B() {
        return (C0519a) DEFAULT_INSTANCE.i();
    }

    public static void v(C0521b r22, t0 r32) {
        r22.getClass();
        r32.getClass();
        com.google.protobuf.J r02 = r22.values_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.values_ = com.google.protobuf.D.p(r02);
    L5:
        r22.values_.add(r32);
    }

    public static void w(C0521b r22, List r32) {
        com.google.protobuf.J r02 = r22.values_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.values_ = com.google.protobuf.D.p(r02);
    L5:
        AbstractC0891a.b(r32, r22.values_);
    }

    public static void x(C0521b r22, int r32) {
        com.google.protobuf.J r02 = r22.values_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.values_ = com.google.protobuf.D.p(r02);
    L5:
        r22.values_.remove(r32);
    }

    public static C0521b y() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return this.values_.size();
    }

    @Override // T3.InterfaceC0523c
    public final List a() {
        return this.values_;
    }

    @Override // com.google.protobuf.D
    public final Object j(int r42) {
        switch(AbstractC1756i.e(r42)) {
            case 0: goto L31;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L21;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        InterfaceC0912k0 r43 = PARSER;
        if (r43 == null) goto L9;
    L19:
        return r43;
    L9:
        monitor-enter(C0521b.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0521b.class);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L28:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L21:
        return DEFAULT_INSTANCE;
    L23:
        return new C0519a(DEFAULT_INSTANCE);
    L25:
        return new C0521b();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", t0.class});
    L31:
        return (byte) 1;
    }

    public final t0 z(int r22) {
        return (t0) this.values_.get(r22);
    }
}
