package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class E extends com.google.protobuf.D {
    private static final E DEFAULT_INSTANCE = null;
    public static final int DOCUMENT_CHANGE_FIELD_NUMBER = 3;
    public static final int DOCUMENT_DELETE_FIELD_NUMBER = 4;
    public static final int DOCUMENT_REMOVE_FIELD_NUMBER = 6;
    public static final int FILTER_FIELD_NUMBER = 5;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int TARGET_CHANGE_FIELD_NUMBER = 2;
    private int responseTypeCase_;
    private Object responseType_;

    static {
        E r02 = new E();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(E.class, r02);
    }

    public E() {
        this.responseTypeCase_ = 0;
    }

    public static E v() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        int r02 = this.responseTypeCase_;
        if (r02 == 0) goto L18;
        int r22 = 2;
        if (r02 == 2) goto L16;
        int r32 = 3;
        if (r02 == 3) goto L20;
        r22 = 4;
        if (r02 == 4) goto L21;
        r32 = 5;
        if (r02 == 5) goto L21;
        if (r02 == 6) goto L20;
        return 0;
    L21:
        return r32;
    L20:
        return r22;
    L16:
        return 1;
    L18:
        return 6;
    }

    public final o0 B() {
        if (this.responseTypeCase_ != 2) goto L7;
        return (o0) this.responseType_;
    L7:
        return o0.w();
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
        monitor-enter(E.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(E.class);     // Catch: Throwable -> L13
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
        return new E();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0002\u0006\u0005\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"responseType_", "responseTypeCase_", o0.class, C0537q.class, r.class, C0545z.class, C0540u.class});
    L31:
        return (byte) 1;
    }

    public final C0537q w() {
        if (this.responseTypeCase_ != 3) goto L7;
        return (C0537q) this.responseType_;
    L7:
        return C0537q.v();
    }

    public final r x() {
        if (this.responseTypeCase_ != 4) goto L7;
        return (r) this.responseType_;
    L7:
        return r.v();
    }

    public final C0540u y() {
        if (this.responseTypeCase_ != 6) goto L7;
        return (C0540u) this.responseType_;
    L7:
        return C0540u.v();
    }

    public final C0545z z() {
        if (this.responseTypeCase_ != 5) goto L7;
        return (C0545z) this.responseType_;
    L7:
        return C0545z.w();
    }
}
