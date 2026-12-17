package T3;

import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class g0 extends com.google.protobuf.D {
    private static final g0 DEFAULT_INSTANCE = null;
    public static final int END_AT_FIELD_NUMBER = 8;
    public static final int FROM_FIELD_NUMBER = 2;
    public static final int LIMIT_FIELD_NUMBER = 5;
    public static final int OFFSET_FIELD_NUMBER = 6;
    public static final int ORDER_BY_FIELD_NUMBER = 4;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int SELECT_FIELD_NUMBER = 1;
    public static final int START_AT_FIELD_NUMBER = 7;
    public static final int WHERE_FIELD_NUMBER = 3;
    private int bitField0_;
    private C0533m endAt_;
    private com.google.protobuf.J from_;
    private com.google.protobuf.F limit_;
    private int offset_;
    private com.google.protobuf.J orderBy_;
    private c0 select_;
    private C0533m startAt_;
    private Z where_;

    static {
        g0 r02 = new g0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(g0.class, r02);
    }

    public g0() {
        C0918n0 r02 = C0918n0.f10849d;
        this.from_ = r02;
        this.orderBy_ = r02;
    }

    public static void A(g0 r02, com.google.protobuf.F r12) {
        r02.getClass();
        r02.limit_ = r12;
        r02.bitField0_ |= 16;
    }

    public static g0 B() {
        return DEFAULT_INSTANCE;
    }

    public static K O() {
        return (K) DEFAULT_INSTANCE.i();
    }

    public static void v(g0 r22, M r32) {
        r22.getClass();
        com.google.protobuf.J r02 = r22.from_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.from_ = com.google.protobuf.D.p(r02);
    L5:
        r22.from_.add(r32);
    }

    public static void w(g0 r02, Z r12) {
        r02.getClass();
        r12.getClass();
        r02.where_ = r12;
        r02.bitField0_ |= 2;
    }

    public static void x(g0 r22, C0522b0 r32) {
        r22.getClass();
        com.google.protobuf.J r02 = r22.orderBy_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.orderBy_ = com.google.protobuf.D.p(r02);
    L5:
        r22.orderBy_.add(r32);
    }

    public static void y(g0 r02, C0533m r12) {
        r02.getClass();
        r02.startAt_ = r12;
        r02.bitField0_ |= 4;
    }

    public static void z(g0 r02, C0533m r12) {
        r02.getClass();
        r02.endAt_ = r12;
        r02.bitField0_ |= 8;
    }

    public final C0533m C() {
        C0533m r02 = this.endAt_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return C0533m.y();
    }

    public final M D() {
        return (M) this.from_.get(0);
    }

    public final int E() {
        return this.from_.size();
    }

    public final com.google.protobuf.F F() {
        com.google.protobuf.F r02 = this.limit_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return com.google.protobuf.F.w();
    }

    public final C0522b0 G(int r22) {
        return (C0522b0) this.orderBy_.get(r22);
    }

    public final int H() {
        return this.orderBy_.size();
    }

    public final C0533m I() {
        C0533m r02 = this.startAt_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return C0533m.y();
    }

    public final Z J() {
        Z r02 = this.where_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return Z.z();
    }

    public final boolean K() {
        if ((this.bitField0_ & 8) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean L() {
        if ((this.bitField0_ & 16) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean M() {
        if ((this.bitField0_ & 4) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean N() {
        if ((this.bitField0_ & 2) == 0) goto L5;
        return true;
    L5:
        return false;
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
        monitor-enter(g0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(g0.class);     // Catch: Throwable -> L13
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
        return new K(DEFAULT_INSTANCE);
    L25:
        return new g0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b\u0005ဉ\u0004\u0006\u0004\u0007ဉ\u0002\bဉ\u0003", new Object[]{"bitField0_", "select_", "from_", M.class, "where_", "orderBy_", C0522b0.class, "limit_", "offset_", "startAt_", "endAt_"});
    L31:
        return (byte) 1;
    }
}
