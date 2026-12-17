package T3;

import com.google.protobuf.AbstractC0891a;
import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import java.util.ArrayList;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class P extends com.google.protobuf.D {
    private static final P DEFAULT_INSTANCE = null;
    public static final int FILTERS_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER;
    private com.google.protobuf.J filters_;
    private int op_;

    static {
        P r02 = new P();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(P.class, r02);
    }

    public P() {
        this.filters_ = C0918n0.f10849d;
    }

    public static N A() {
        return (N) DEFAULT_INSTANCE.i();
    }

    public static void v(P r02, O r12) {
        r02.getClass();
        r02.op_ = r12.a();
    }

    public static void w(P r22, ArrayList r32) {
        com.google.protobuf.J r02 = r22.filters_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.filters_ = com.google.protobuf.D.p(r02);
    L5:
        AbstractC0891a.b(r32, r22.filters_);
    }

    public static P x() {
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
        monitor-enter(P.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(P.class);     // Catch: Throwable -> L13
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
        return new N(DEFAULT_INSTANCE);
    L25:
        return new P();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"op_", "filters_", Z.class});
    L31:
        return (byte) 1;
    }

    public final com.google.protobuf.J y() {
        return this.filters_;
    }

    public final O z() {
        int r02 = this.op_;
        if (r02 != 0) goto L5;
        O r03 = O.f6881b;
    L12:
        if (r03 == null) goto L14;
        return r03;
    L14:
        return O.f6884e;
    L5:
        if (r02 != 1) goto L7;
        r03 = O.f6882c;
        goto L12
    L7:
        if (r02 == 2) goto L9;
        r03 = null;
        goto L12
    L9:
        r03 = O.f6883d;
        goto L12
    }
}
