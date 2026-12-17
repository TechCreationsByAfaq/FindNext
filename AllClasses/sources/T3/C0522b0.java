package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0522b0 extends com.google.protobuf.D {
    private static final C0522b0 DEFAULT_INSTANCE = null;
    public static final int DIRECTION_FIELD_NUMBER = 2;
    public static final int FIELD_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER;
    private int bitField0_;
    private int direction_;
    private W field_;

    static {
        C0522b0 r02 = new C0522b0();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0522b0.class, r02);
    }

    public static void v(C0522b0 r02, W r12) {
        r02.getClass();
        r02.field_ = r12;
        r02.bitField0_ |= 1;
    }

    public static void w(C0522b0 r02, Q r12) {
        r02.getClass();
        r02.direction_ = r12.a();
    }

    public static C0520a0 z() {
        return (C0520a0) DEFAULT_INSTANCE.i();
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
        monitor-enter(C0522b0.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0522b0.class);     // Catch: Throwable -> L13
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
        return new C0520a0(DEFAULT_INSTANCE);
    L25:
        return new C0522b0();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"bitField0_", "field_", "direction_"});
    L31:
        return (byte) 1;
    }

    public final Q x() {
        int r02 = this.direction_;
        if (r02 != 0) goto L5;
        Q r03 = Q.f6887b;
    L12:
        if (r03 == null) goto L14;
        return r03;
    L14:
        return Q.f6890e;
    L5:
        if (r02 != 1) goto L7;
        r03 = Q.f6888c;
        goto L12
    L7:
        if (r02 == 2) goto L9;
        r03 = null;
        goto L12
    L9:
        r03 = Q.f6889d;
        goto L12
    }

    public final W y() {
        W r02 = this.field_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return W.w();
    }
}
