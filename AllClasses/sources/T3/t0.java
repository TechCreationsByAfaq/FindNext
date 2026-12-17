package T3;

import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0920o0;
import com.google.protobuf.EnumC0910j0;
import com.google.protobuf.InterfaceC0912k0;
import f4.C1113b;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class t0 extends com.google.protobuf.D {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 9;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 1;
    public static final int BYTES_VALUE_FIELD_NUMBER = 18;
    private static final t0 DEFAULT_INSTANCE = null;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 3;
    public static final int GEO_POINT_VALUE_FIELD_NUMBER = 8;
    public static final int INTEGER_VALUE_FIELD_NUMBER = 2;
    public static final int MAP_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 11;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int REFERENCE_VALUE_FIELD_NUMBER = 5;
    public static final int STRING_VALUE_FIELD_NUMBER = 17;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 10;
    private int valueTypeCase_;
    private Object valueType_;

    static {
        t0 r02 = new t0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(t0.class, r02);
    }

    public t0() {
        this.valueTypeCase_ = 0;
    }

    public static void A(C0521b r02, t0 r12) {
        r12.getClass();
        r02.getClass();
        r12.valueType_ = r02;
        r12.valueTypeCase_ = 9;
    }

    public static void B(t0 r02, H r12) {
        r02.getClass();
        r12.getClass();
        r02.valueType_ = r12;
        r02.valueTypeCase_ = 6;
    }

    public static void C(t0 r12) {
        EnumC0910j0 r02 = EnumC0910j0.f10820b;
        r12.getClass();
        r12.valueType_ = Integer.valueOf(r02.a());
        r12.valueTypeCase_ = 11;
    }

    public static void D(t0 r12, boolean r22) {
        r12.valueTypeCase_ = 1;
        r12.valueType_ = Boolean.valueOf(r22);
    }

    public static void E(t0 r12, long r22) {
        r12.valueTypeCase_ = 2;
        r12.valueType_ = Long.valueOf(r22);
    }

    public static void F(t0 r12, double r22) {
        r12.valueTypeCase_ = 3;
        r12.valueType_ = Double.valueOf(r22);
    }

    public static t0 J() {
        return DEFAULT_INSTANCE;
    }

    public static s0 T() {
        return (s0) DEFAULT_INSTANCE.i();
    }

    public static void v(t0 r02, com.google.protobuf.A0 r12) {
        r02.getClass();
        r02.valueType_ = r12;
        r02.valueTypeCase_ = 10;
    }

    public static void w(t0 r12, String r22) {
        r12.getClass();
        r22.getClass();
        r12.valueTypeCase_ = 17;
        r12.valueType_ = r22;
    }

    public static void x(t0 r12, AbstractC0911k r22) {
        r12.getClass();
        r22.getClass();
        r12.valueTypeCase_ = 18;
        r12.valueType_ = r22;
    }

    public static void y(t0 r12, String r22) {
        r12.getClass();
        r22.getClass();
        r12.valueTypeCase_ = 5;
        r12.valueType_ = r22;
    }

    public static void z(t0 r02, C1113b r12) {
        r02.getClass();
        r02.valueType_ = r12;
        r02.valueTypeCase_ = 8;
    }

    public final C0521b G() {
        if (this.valueTypeCase_ != 9) goto L7;
        return (C0521b) this.valueType_;
    L7:
        return C0521b.y();
    }

    public final boolean H() {
        if (this.valueTypeCase_ == 1) goto L5;
        return false;
    L5:
        return ((Boolean) this.valueType_).booleanValue();
    }

    public final AbstractC0911k I() {
        if (this.valueTypeCase_ != 18) goto L7;
        return (AbstractC0911k) this.valueType_;
    L7:
        return AbstractC0911k.f10824b;
    }

    public final double K() {
        if (this.valueTypeCase_ == 3) goto L5;
        return 0.0d;
    L5:
        return ((Double) this.valueType_).doubleValue();
    }

    public final C1113b L() {
        if (this.valueTypeCase_ != 8) goto L7;
        return (C1113b) this.valueType_;
    L7:
        return C1113b.x();
    }

    public final long M() {
        if (this.valueTypeCase_ == 2) goto L5;
        return 0;
    L5:
        return ((Long) this.valueType_).longValue();
    }

    public final H N() {
        if (this.valueTypeCase_ != 6) goto L7;
        return (H) this.valueType_;
    L7:
        return H.w();
    }

    public final String O() {
        if (this.valueTypeCase_ == 5) goto L7;
        return "";
    L7:
        return (String) this.valueType_;
    }

    public final String P() {
        if (this.valueTypeCase_ == 17) goto L7;
        return "";
    L7:
        return (String) this.valueType_;
    }

    public final com.google.protobuf.A0 Q() {
        if (this.valueTypeCase_ != 10) goto L7;
        return (com.google.protobuf.A0) this.valueType_;
    L7:
        return com.google.protobuf.A0.x();
    }

    public final int R() {
        int r02 = this.valueTypeCase_;
        if (r02 != 0) goto L5;
        return 12;
    L5:
        if (r02 == 1) goto L29;
        int r32 = 3;
        if (r02 == 2) goto L36;
        if (r02 != 3) goto L10;
        return 4;
    L10:
        if (r02 == 5) goto L25;
        r32 = 6;
        if (r02 != 6) goto L14;
        return 11;
    L14:
        if (r02 == 17) goto L36;
        if (r02 == 18) goto L22;
        switch(r02) {
            case 8: goto L21;
            case 9: goto L20;
            case 10: goto L30;
            case 11: goto L32;
            default: goto L18;
        };
    L18:
        return 0;
    L20:
        return 10;
    L21:
        return 9;
    L30:
        return 5;
    L32:
        return 1;
    L22:
        return 7;
    L25:
        return 8;
    L36:
        return r32;
    L29:
        return 2;
    }

    public final boolean S() {
        if (this.valueTypeCase_ != 11) goto L5;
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
        monitor-enter(t0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(t0.class);     // Catch: Throwable -> L13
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
        return new s0(DEFAULT_INSTANCE);
    L25:
        return new t0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001\u0012\u000b\u0000\u0000\u0000\u0001:\u0000\u00025\u0000\u00033\u0000\u0005Ȼ\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b?\u0000\u0011Ȼ\u0000\u0012=\u0000", new Object[]{"valueType_", "valueTypeCase_", H.class, C1113b.class, C0521b.class, com.google.protobuf.A0.class});
    L31:
        return (byte) 1;
    }
}
