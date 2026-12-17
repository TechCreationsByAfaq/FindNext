package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class f0 extends com.google.protobuf.D {
    private static final f0 DEFAULT_INSTANCE = null;
    public static final int FIELD_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER;
    private int op_;
    private int operandTypeCase_;
    private Object operandType_;

    static {
        f0 r02 = new f0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(f0.class, r02);
    }

    public f0() {
        this.operandTypeCase_ = 0;
    }

    public static d0 A() {
        return (d0) DEFAULT_INSTANCE.i();
    }

    public static void v(f0 r02, e0 r12) {
        r02.getClass();
        r02.op_ = r12.a();
    }

    public static void w(f0 r02, W r12) {
        r02.getClass();
        r02.operandType_ = r12;
        r02.operandTypeCase_ = 2;
    }

    public static f0 x() {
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
        monitor-enter(f0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(f0.class);     // Catch: Throwable -> L13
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
        return new d0(DEFAULT_INSTANCE);
    L25:
        return new f0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002<\u0000", new Object[]{"operandType_", "operandTypeCase_", "op_", W.class});
    L31:
        return (byte) 1;
    }

    public final W y() {
        if (this.operandTypeCase_ != 2) goto L7;
        return (W) this.operandType_;
    L7:
        return W.w();
    }

    public final e0 z() {
        int r02 = this.op_;
        if (r02 != 0) goto L5;
        e0 r03 = e0.f6912b;
    L18:
        if (r03 == null) goto L20;
        return r03;
    L20:
        return e0.f6917l;
    L5:
        if (r02 != 2) goto L7;
        r03 = e0.f6913c;
        goto L18
    L7:
        if (r02 != 3) goto L9;
        r03 = e0.f6914d;
        goto L18
    L9:
        if (r02 != 4) goto L11;
        r03 = e0.f6915e;
        goto L18
    L11:
        if (r02 == 5) goto L13;
        r03 = null;
        goto L18
    L13:
        r03 = e0.f6916f;
        goto L18
    }
}
