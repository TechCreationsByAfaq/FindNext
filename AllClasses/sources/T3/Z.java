package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class Z extends com.google.protobuf.D {
    public static final int COMPOSITE_FILTER_FIELD_NUMBER = 1;
    private static final Z DEFAULT_INSTANCE = null;
    public static final int FIELD_FILTER_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int UNARY_FILTER_FIELD_NUMBER = 3;
    private int filterTypeCase_;
    private Object filterType_;

    static {
        Z r02 = new Z();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(Z.class, r02);
    }

    public Z() {
        this.filterTypeCase_ = 0;
    }

    public static X D() {
        return (X) DEFAULT_INSTANCE.i();
    }

    public static void v(Z r02, U r12) {
        r02.getClass();
        r02.filterType_ = r12;
        r02.filterTypeCase_ = 2;
    }

    public static void w(Z r02, f0 r12) {
        r02.getClass();
        r02.filterType_ = r12;
        r02.filterTypeCase_ = 3;
    }

    public static void x(Z r02, P r12) {
        r02.getClass();
        r02.filterType_ = r12;
        r02.filterTypeCase_ = 1;
    }

    public static Z z() {
        return DEFAULT_INSTANCE;
    }

    public final U A() {
        if (this.filterTypeCase_ != 2) goto L7;
        return (U) this.filterType_;
    L7:
        return U.y();
    }

    public final Y B() {
        int r02 = this.filterTypeCase_;
        if (r02 == 0) goto L15;
        if (r02 == 1) goto L19;
        if (r02 == 2) goto L18;
        if (r02 == 3) goto L17;
        return null;
    L17:
        return Y.f6909c;
    L18:
        return Y.f6908b;
    L19:
        return Y.f6907a;
    L15:
        return Y.f6910d;
    }

    public final f0 C() {
        if (this.filterTypeCase_ != 3) goto L7;
        return (f0) this.filterType_;
    L7:
        return f0.x();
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
        monitor-enter(Z.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(Z.class);     // Catch: Throwable -> L13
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
        return new X(DEFAULT_INSTANCE);
    L25:
        return new Z();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"filterType_", "filterTypeCase_", P.class, U.class, f0.class});
    L31:
        return (byte) 1;
    }

    public final P y() {
        if (this.filterTypeCase_ != 1) goto L7;
        return (P) this.filterType_;
    L7:
        return P.x();
    }
}
