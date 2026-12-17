package T3;

import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0525e extends com.google.protobuf.D {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final C0525e DEFAULT_INSTANCE = null;
    public static final int DOCUMENTS_FIELD_NUMBER = 2;
    public static final int MASK_FIELD_NUMBER = 3;
    public static final int NEW_TRANSACTION_FIELD_NUMBER = 5;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 7;
    public static final int TRANSACTION_FIELD_NUMBER = 4;
    private int bitField0_;
    private int consistencySelectorCase_;
    private Object consistencySelector_;
    private String database_;
    private com.google.protobuf.J documents_;
    private C0539t mask_;

    static {
        C0525e r02 = new C0525e();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0525e.class, r02);
    }

    public C0525e() {
        this.consistencySelectorCase_ = 0;
        this.database_ = "";
        this.documents_ = C0918n0.f10849d;
    }

    public static void v(C0525e r02, String r12) {
        r02.getClass();
        r12.getClass();
        r02.database_ = r12;
    }

    public static void w(C0525e r22, String r32) {
        r22.getClass();
        r32.getClass();
        com.google.protobuf.J r02 = r22.documents_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.documents_ = com.google.protobuf.D.p(r02);
    L5:
        r22.documents_.add(r32);
    }

    public static C0525e x() {
        return DEFAULT_INSTANCE;
    }

    public static C0524d y() {
        return (C0524d) DEFAULT_INSTANCE.i();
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
        monitor-enter(C0525e.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0525e.class);     // Catch: Throwable -> L13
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
        return new C0524d(DEFAULT_INSTANCE);
    L25:
        return new C0525e();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ț\u0003ဉ\u0000\u0004=\u0000\u0005<\u0000\u0007<\u0000", new Object[]{"consistencySelector_", "consistencySelectorCase_", "bitField0_", "database_", "documents_", "mask_", r0.class, com.google.protobuf.A0.class});
    L31:
        return (byte) 1;
    }
}
