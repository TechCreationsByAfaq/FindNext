package T3;

import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import e4.C1019a;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class o0 extends com.google.protobuf.D {
    public static final int CAUSE_FIELD_NUMBER = 3;
    private static final o0 DEFAULT_INSTANCE = null;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 6;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_CHANGE_TYPE_FIELD_NUMBER = 1;
    public static final int TARGET_IDS_FIELD_NUMBER = 2;
    private int bitField0_;
    private C1019a cause_;
    private com.google.protobuf.A0 readTime_;
    private AbstractC0911k resumeToken_;
    private int targetChangeType_;
    private int targetIdsMemoizedSerializedSize;
    private com.google.protobuf.I targetIds_;

    static {
        o0 r02 = new o0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(o0.class, r02);
    }

    public o0() {
        this.targetIdsMemoizedSerializedSize = -1;
        this.targetIds_ = com.google.protobuf.G.f10718d;
        this.resumeToken_ = AbstractC0911k.f10824b;
    }

    public static o0 w() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return ((com.google.protobuf.G) this.targetIds_).size();
    }

    public final com.google.protobuf.I B() {
        return this.targetIds_;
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
        monitor-enter(o0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(o0.class);     // Catch: Throwable -> L13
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
        return new o0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0000\u0001\f\u0002'\u0003ဉ\u0000\u0004\n\u0006ဉ\u0001", new Object[]{"bitField0_", "targetChangeType_", "targetIds_", "cause_", "resumeToken_", "readTime_"});
    L31:
        return (byte) 1;
    }

    public final C1019a v() {
        C1019a r02 = this.cause_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return C1019a.w();
    }

    public final com.google.protobuf.A0 x() {
        com.google.protobuf.A0 r02 = this.readTime_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return com.google.protobuf.A0.x();
    }

    public final AbstractC0911k y() {
        return this.resumeToken_;
    }

    public final n0 z() {
        int r02 = this.targetChangeType_;
        if (r02 != 0) goto L5;
        n0 r03 = n0.f6920b;
    L18:
        if (r03 == null) goto L20;
        return r03;
    L20:
        return n0.f6925l;
    L5:
        if (r02 != 1) goto L7;
        r03 = n0.f6921c;
        goto L18
    L7:
        if (r02 != 2) goto L9;
        r03 = n0.f6922d;
        goto L18
    L9:
        if (r02 != 3) goto L11;
        r03 = n0.f6923e;
        goto L18
    L11:
        if (r02 == 4) goto L13;
        r03 = null;
        goto L18
    L13:
        r03 = n0.f6924f;
        goto L18
    }
}
