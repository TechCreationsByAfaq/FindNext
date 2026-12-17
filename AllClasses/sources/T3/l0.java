package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class l0 extends com.google.protobuf.D {
    private static final l0 DEFAULT_INSTANCE = null;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
    private String parent_;
    private int queryTypeCase_;
    private Object queryType_;

    static {
        l0 r02 = new l0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(l0.class, r02);
    }

    public l0() {
        this.queryTypeCase_ = 0;
        this.parent_ = "";
    }

    public static k0 A() {
        return (k0) DEFAULT_INSTANCE.i();
    }

    public static void v(l0 r02, g0 r12) {
        r02.getClass();
        r02.queryType_ = r12;
        r02.queryTypeCase_ = 2;
    }

    public static void w(l0 r02, String r12) {
        r02.getClass();
        r12.getClass();
        r02.parent_ = r12;
    }

    public static l0 x() {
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
        monitor-enter(l0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(l0.class);     // Catch: Throwable -> L13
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
        return new k0(DEFAULT_INSTANCE);
    L25:
        return new l0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000", new Object[]{"queryType_", "queryTypeCase_", "parent_", g0.class});
    L31:
        return (byte) 1;
    }

    public final String y() {
        return this.parent_;
    }

    public final g0 z() {
        if (this.queryTypeCase_ != 2) goto L7;
        return (g0) this.queryType_;
    L7:
        return g0.B();
    }
}
