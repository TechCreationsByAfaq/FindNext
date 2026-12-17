package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class U extends com.google.protobuf.D {
    private static final U DEFAULT_INSTANCE = null;
    public static final int FIELD_FIELD_NUMBER = 1;
    public static final int OP_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 3;
    private int bitField0_;
    private W field_;
    private int op_;
    private t0 value_;

    static {
        U r02 = new U();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(U.class, r02);
    }

    public static S C() {
        return (S) DEFAULT_INSTANCE.i();
    }

    public static void v(U r02, W r12) {
        r02.getClass();
        r02.field_ = r12;
        r02.bitField0_ |= 1;
    }

    public static void w(U r02, T r12) {
        r02.getClass();
        r02.op_ = r12.a();
    }

    public static void x(U r02, t0 r12) {
        r02.getClass();
        r12.getClass();
        r02.value_ = r12;
        r02.bitField0_ |= 2;
    }

    public static U y() {
        return DEFAULT_INSTANCE;
    }

    public final T A() {
        switch(this.op_) {
            case 0: goto L15;
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L12;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L9;
            case 7: goto L8;
            case 8: goto L7;
            case 9: goto L6;
            case 10: goto L5;
            default: goto L4;
        };
    L4:
        T r02 = null;
    L16:
        if (r02 == null) goto L18;
        return r02;
    L18:
        return T.f6904r;
    L5:
        r02 = T.f6903q;
        goto L16
    L6:
        r02 = T.f6902p;
        goto L16
    L7:
        r02 = T.f6901o;
        goto L16
    L8:
        r02 = T.f6900n;
        goto L16
    L9:
        r02 = T.f6899m;
        goto L16
    L10:
        r02 = T.f6898l;
        goto L16
    L11:
        r02 = T.f6897f;
        goto L16
    L12:
        r02 = T.f6896e;
        goto L16
    L13:
        r02 = T.f6895d;
        goto L16
    L14:
        r02 = T.f6894c;
        goto L16
    L15:
        r02 = T.f6893b;
        goto L16
    }

    public final t0 B() {
        t0 r02 = this.value_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return t0.J();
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
        monitor-enter(U.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(U.class);     // Catch: Throwable -> L13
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
        return new S(DEFAULT_INSTANCE);
    L25:
        return new U();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "field_", "op_", "value_"});
    L31:
        return (byte) 1;
    }

    public final W z() {
        W r02 = this.field_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return W.w();
    }
}
