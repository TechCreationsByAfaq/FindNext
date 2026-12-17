package T3;

import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0530j extends com.google.protobuf.D {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final C0530j DEFAULT_INSTANCE = null;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    public static final int WRITES_FIELD_NUMBER = 2;
    private String database_;
    private AbstractC0911k transaction_;
    private com.google.protobuf.J writes_;

    static {
        C0530j r02 = new C0530j();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0530j.class, r02);
    }

    public C0530j() {
        this.database_ = "";
        this.writes_ = C0918n0.f10849d;
        this.transaction_ = AbstractC0911k.f10824b;
    }

    public static void v(C0530j r02, String r12) {
        r02.getClass();
        r12.getClass();
        r02.database_ = r12;
    }

    public static void w(C0530j r22, w0 r32) {
        r22.getClass();
        com.google.protobuf.J r02 = r22.writes_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.writes_ = com.google.protobuf.D.p(r02);
    L5:
        r22.writes_.add(r32);
    }

    public static C0530j x() {
        return DEFAULT_INSTANCE;
    }

    public static C0529i y() {
        return (C0529i) DEFAULT_INSTANCE.i();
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
        monitor-enter(C0530j.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0530j.class);     // Catch: Throwable -> L13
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
        return new C0529i(DEFAULT_INSTANCE);
    L25:
        return new C0530j();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003\n", new Object[]{"database_", "writes_", w0.class, "transaction_"});
    L31:
        return (byte) 1;
    }
}
