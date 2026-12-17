package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class W extends com.google.protobuf.D {
    private static final W DEFAULT_INSTANCE = null;
    public static final int FIELD_PATH_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER;
    private String fieldPath_;

    static {
        W r02 = new W();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(W.class, r02);
    }

    public W() {
        this.fieldPath_ = "";
    }

    public static void v(W r02, String r12) {
        r02.getClass();
        r12.getClass();
        r02.fieldPath_ = r12;
    }

    public static W w() {
        return DEFAULT_INSTANCE;
    }

    public static V y() {
        return (V) DEFAULT_INSTANCE.i();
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
        monitor-enter(W.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(W.class);     // Catch: Throwable -> L13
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
        return new V(DEFAULT_INSTANCE);
    L25:
        return new W();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"fieldPath_"});
    L31:
        return (byte) 1;
    }

    public final String x() {
        return this.fieldPath_;
    }
}
