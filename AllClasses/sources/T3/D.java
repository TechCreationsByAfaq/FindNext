package T3;

import com.google.protobuf.C0892a0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class D extends com.google.protobuf.D {
    public static final int ADD_TARGET_FIELD_NUMBER = 2;
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final D DEFAULT_INSTANCE = null;
    public static final int LABELS_FIELD_NUMBER = 4;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int REMOVE_TARGET_FIELD_NUMBER = 3;
    private String database_;
    private C0892a0 labels_;
    private int targetChangeCase_;
    private Object targetChange_;

    static {
        D r02 = new D();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(D.class, r02);
    }

    public D() {
        this.targetChangeCase_ = 0;
        this.labels_ = C0892a0.f10787b;
        this.database_ = "";
    }

    public static B A() {
        return (B) DEFAULT_INSTANCE.i();
    }

    public static C0892a0 v(D r22) {
        C0892a0 r02 = r22.labels_;
        if (r02.f10788a == true) goto L6;
        r22.labels_ = r02.g();
    L6:
        return r22.labels_;
    }

    public static void w(D r02, String r12) {
        r02.getClass();
        r12.getClass();
        r02.database_ = r12;
    }

    public static void x(D r02, m0 r12) {
        r02.getClass();
        r02.targetChange_ = r12;
        r02.targetChangeCase_ = 2;
    }

    public static void y(D r12, int r22) {
        r12.targetChangeCase_ = 3;
        r12.targetChange_ = Integer.valueOf(r22);
    }

    public static D z() {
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
        monitor-enter(D.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(D.class);     // Catch: Throwable -> L13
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
        return new B(DEFAULT_INSTANCE);
    L25:
        return new D();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u0002<\u0000\u00037\u0000\u00042", new Object[]{"targetChange_", "targetChangeCase_", "database_", m0.class, "labels_", C.f6879a});
    L31:
        return (byte) 1;
    }
}
