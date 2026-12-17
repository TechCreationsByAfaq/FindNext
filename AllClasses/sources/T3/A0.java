package T3;

import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class A0 extends com.google.protobuf.D {
    public static final int COMMIT_TIME_FIELD_NUMBER = 4;
    private static final A0 DEFAULT_INSTANCE = null;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 1;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 2;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 3;
    private int bitField0_;
    private com.google.protobuf.A0 commitTime_;
    private String streamId_;
    private AbstractC0911k streamToken_;
    private com.google.protobuf.J writeResults_;

    static {
        A0 r02 = new A0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(A0.class, r02);
    }

    public A0() {
        this.streamId_ = "";
        this.streamToken_ = AbstractC0911k.f10824b;
        this.writeResults_ = C0918n0.f10849d;
    }

    public static A0 w() {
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
        monitor-enter(A0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(A0.class);     // Catch: Throwable -> L13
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
        return new A0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\n\u0003\u001b\u0004ဉ\u0000", new Object[]{"bitField0_", "streamId_", "streamToken_", "writeResults_", B0.class, "commitTime_"});
    L31:
        return (byte) 1;
    }

    public final com.google.protobuf.A0 v() {
        com.google.protobuf.A0 r02 = this.commitTime_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return com.google.protobuf.A0.x();
    }

    public final AbstractC0911k x() {
        return this.streamToken_;
    }

    public final B0 y(int r22) {
        return (B0) this.writeResults_.get(r22);
    }

    public final int z() {
        return this.writeResults_.size();
    }
}
