package T3;

import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0526f extends com.google.protobuf.D {
    private static final C0526f DEFAULT_INSTANCE = null;
    public static final int FOUND_FIELD_NUMBER = 1;
    public static final int MISSING_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    private int bitField0_;
    private com.google.protobuf.A0 readTime_;
    private int resultCase_;
    private Object result_;
    private AbstractC0911k transaction_;

    static {
        C0526f r02 = new C0526f();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0526f.class, r02);
    }

    public C0526f() {
        this.resultCase_ = 0;
        this.transaction_ = AbstractC0911k.f10824b;
    }

    public static C0526f v() {
        return DEFAULT_INSTANCE;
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
        monitor-enter(C0526f.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0526f.class);     // Catch: Throwable -> L13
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
        return new S3.a(DEFAULT_INSTANCE);
    L25:
        return new C0526f();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003\n\u0004ဉ\u0000", new Object[]{"result_", "resultCase_", "bitField0_", C0536p.class, "transaction_", "readTime_"});
    L31:
        return (byte) 1;
    }

    public final C0536p w() {
        if (this.resultCase_ != 1) goto L7;
        return (C0536p) this.result_;
    L7:
        return C0536p.y();
    }

    public final String x() {
        if (this.resultCase_ == 2) goto L7;
        return "";
    L7:
        return (String) this.result_;
    }

    public final com.google.protobuf.A0 y() {
        com.google.protobuf.A0 r02 = this.readTime_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return com.google.protobuf.A0.x();
    }

    public final int z() {
        int r02 = this.resultCase_;
        if (r02 != 0) goto L5;
        return 3;
    L5:
        if (r02 != 1) goto L7;
        return 1;
    L7:
        if (r02 == 2) goto L12;
        return 0;
    L12:
        return 2;
    }
}
