package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class J extends com.google.protobuf.D {
    private static final J DEFAULT_INSTANCE = null;
    public static final int EXISTS_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 2;
    private int conditionTypeCase_;
    private Object conditionType_;

    static {
        J r02 = new J();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(J.class, r02);
    }

    public J() {
        this.conditionTypeCase_ = 0;
    }

    public static I B() {
        return (I) DEFAULT_INSTANCE.i();
    }

    public static void v(J r12, boolean r22) {
        r12.conditionTypeCase_ = 1;
        r12.conditionType_ = Boolean.valueOf(r22);
    }

    public static void w(J r02, com.google.protobuf.A0 r12) {
        r02.getClass();
        r02.conditionType_ = r12;
        r02.conditionTypeCase_ = 2;
    }

    public static J y() {
        return DEFAULT_INSTANCE;
    }

    public final com.google.protobuf.A0 A() {
        if (this.conditionTypeCase_ != 2) goto L7;
        return (com.google.protobuf.A0) this.conditionType_;
    L7:
        return com.google.protobuf.A0.x();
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
        monitor-enter(J.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(J.class);     // Catch: Throwable -> L13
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
        return new I(DEFAULT_INSTANCE);
    L25:
        return new J();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001:\u0000\u0002<\u0000", new Object[]{"conditionType_", "conditionTypeCase_", com.google.protobuf.A0.class});
    L31:
        return (byte) 1;
    }

    public final int x() {
        int r02 = this.conditionTypeCase_;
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

    public final boolean z() {
        if (this.conditionTypeCase_ == 1) goto L5;
        return false;
    L5:
        return ((Boolean) this.conditionType_).booleanValue();
    }
}
