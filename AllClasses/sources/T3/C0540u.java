package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0540u extends com.google.protobuf.D {
    private static final C0540u DEFAULT_INSTANCE = null;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 2;
    private int bitField0_;
    private String document_;
    private com.google.protobuf.A0 readTime_;
    private int removedTargetIdsMemoizedSerializedSize;
    private com.google.protobuf.I removedTargetIds_;

    static {
        C0540u r02 = new C0540u();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0540u.class, r02);
    }

    public C0540u() {
        this.removedTargetIdsMemoizedSerializedSize = -1;
        this.document_ = "";
        this.removedTargetIds_ = com.google.protobuf.G.f10718d;
    }

    public static C0540u v() {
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
        monitor-enter(C0540u.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0540u.class);     // Catch: Throwable -> L13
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
        return new C0540u();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0001\u0000\u0001Ȉ\u0002'\u0004ဉ\u0000", new Object[]{"bitField0_", "document_", "removedTargetIds_", "readTime_"});
    L31:
        return (byte) 1;
    }

    public final String w() {
        return this.document_;
    }

    public final com.google.protobuf.I x() {
        return this.removedTargetIds_;
    }
}
