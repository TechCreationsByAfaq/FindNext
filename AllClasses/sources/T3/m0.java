package T3;

import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class m0 extends com.google.protobuf.D {
    private static final m0 DEFAULT_INSTANCE = null;
    public static final int DOCUMENTS_FIELD_NUMBER = 3;
    public static final int EXPECTED_COUNT_FIELD_NUMBER = 12;
    public static final int ONCE_FIELD_NUMBER = 6;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 2;
    public static final int READ_TIME_FIELD_NUMBER = 11;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_ID_FIELD_NUMBER = 5;
    private int bitField0_;
    private com.google.protobuf.F expectedCount_;
    private boolean once_;
    private int resumeTypeCase_;
    private Object resumeType_;
    private int targetId_;
    private int targetTypeCase_;
    private Object targetType_;

    static {
        m0 r02 = new m0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(m0.class, r02);
    }

    public m0() {
        this.targetTypeCase_ = 0;
        this.resumeTypeCase_ = 0;
    }

    public static void A(m0 r02, com.google.protobuf.F r12) {
        r02.getClass();
        r02.expectedCount_ = r12;
        r02.bitField0_ |= 1;
    }

    public static h0 B() {
        return (h0) DEFAULT_INSTANCE.i();
    }

    public static void v(m0 r02, l0 r12) {
        r02.getClass();
        r02.targetType_ = r12;
        r02.targetTypeCase_ = 2;
    }

    public static void w(m0 r02, j0 r12) {
        r02.getClass();
        r02.targetType_ = r12;
        r02.targetTypeCase_ = 3;
    }

    public static void x(m0 r12, AbstractC0911k r22) {
        r12.getClass();
        r22.getClass();
        r12.resumeTypeCase_ = 4;
        r12.resumeType_ = r22;
    }

    public static void y(m0 r02, com.google.protobuf.A0 r12) {
        r02.getClass();
        r02.resumeType_ = r12;
        r02.resumeTypeCase_ = 11;
    }

    public static void z(m0 r02, int r12) {
        r02.targetId_ = r12;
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
        monitor-enter(m0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(m0.class);     // Catch: Throwable -> L13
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
        return new h0(DEFAULT_INSTANCE);
    L25:
        return new m0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0007\u0002\u0001\u0002\f\u0007\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004=\u0001\u0005\u0004\u0006\u0007\u000b<\u0001\fဉ\u0000", new Object[]{"targetType_", "targetTypeCase_", "resumeType_", "resumeTypeCase_", "bitField0_", l0.class, j0.class, "targetId_", "once_", com.google.protobuf.A0.class, "expectedCount_"});
    L31:
        return (byte) 1;
    }
}
