package A3;

import T3.j0;
import T3.l0;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C;
import com.google.protobuf.C0920o0;
import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class g extends D {
    private static final g DEFAULT_INSTANCE = null;
    public static final int DOCUMENTS_FIELD_NUMBER = 6;
    public static final int LAST_LIMBO_FREE_SNAPSHOT_VERSION_FIELD_NUMBER = 7;
    public static final int LAST_LISTEN_SEQUENCE_NUMBER_FIELD_NUMBER = 4;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 5;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 3;
    public static final int SNAPSHOT_VERSION_FIELD_NUMBER = 2;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private A0 lastLimboFreeSnapshotVersion_;
    private long lastListenSequenceNumber_;
    private AbstractC0911k resumeToken_;
    private A0 snapshotVersion_;
    private int targetId_;
    private int targetTypeCase_;
    private Object targetType_;

    static {
        g r02 = new g();
        DEFAULT_INSTANCE = r02;
        D.t(g.class, r02);
    }

    public g() {
        this.targetTypeCase_ = 0;
        this.resumeToken_ = AbstractC0911k.f10824b;
    }

    public static void A(g r02, A0 r12) {
        r02.getClass();
        r02.snapshotVersion_ = r12;
        r02.bitField0_ |= 1;
    }

    public static void B(g r02, AbstractC0911k r12) {
        r02.getClass();
        r12.getClass();
        r02.resumeToken_ = r12;
    }

    public static void C(g r02, long r12) {
        r02.lastListenSequenceNumber_ = r12;
    }

    public static e L() {
        return (e) DEFAULT_INSTANCE.i();
    }

    public static g M(byte[] r12) {
        return (g) D.r(DEFAULT_INSTANCE, r12);
    }

    public static void v(g r02, l0 r12) {
        r02.getClass();
        r02.targetType_ = r12;
        r02.targetTypeCase_ = 5;
    }

    public static void w(g r02, j0 r12) {
        r02.getClass();
        r02.targetType_ = r12;
        r02.targetTypeCase_ = 6;
    }

    public static void x(g r02, A0 r12) {
        r02.getClass();
        r02.lastLimboFreeSnapshotVersion_ = r12;
        r02.bitField0_ |= 2;
    }

    public static void y(g r12) {
        r12.lastLimboFreeSnapshotVersion_ = null;
        r12.bitField0_ &= -3;
    }

    public static void z(g r02, int r12) {
        r02.targetId_ = r12;
    }

    public final j0 D() {
        if (this.targetTypeCase_ != 6) goto L7;
        return (j0) this.targetType_;
    L7:
        return j0.w();
    }

    public final A0 E() {
        A0 r02 = this.lastLimboFreeSnapshotVersion_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return A0.x();
    }

    public final long F() {
        return this.lastListenSequenceNumber_;
    }

    public final l0 G() {
        if (this.targetTypeCase_ != 5) goto L7;
        return (l0) this.targetType_;
    L7:
        return l0.x();
    }

    public final AbstractC0911k H() {
        return this.resumeToken_;
    }

    public final A0 I() {
        A0 r02 = this.snapshotVersion_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return A0.x();
    }

    public final int J() {
        return this.targetId_;
    }

    public final f K() {
        int r02 = this.targetTypeCase_;
        if (r02 == 0) goto L12;
        if (r02 == 5) goto L15;
        if (r02 == 6) goto L14;
        return null;
    L14:
        return f.f260b;
    L15:
        return f.f259a;
    L12:
        return f.f261c;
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
        monitor-enter(g.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(g.class);     // Catch: Throwable -> L13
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
        return new e(DEFAULT_INSTANCE);
    L25:
        return new g();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003\n\u0004\u0002\u0005<\u0000\u0006<\u0000\u0007ဉ\u0001", new Object[]{"targetType_", "targetTypeCase_", "bitField0_", "targetId_", "snapshotVersion_", "resumeToken_", "lastListenSequenceNumber_", l0.class, j0.class, "lastLimboFreeSnapshotVersion_"});
    L31:
        return (byte) 1;
    }
}
