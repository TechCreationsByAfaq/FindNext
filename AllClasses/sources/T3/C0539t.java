package T3;

import com.google.protobuf.AbstractC0893b;
import com.google.protobuf.C0918n0;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0539t extends com.google.protobuf.D {
    private static final C0539t DEFAULT_INSTANCE = null;
    public static final int FIELD_PATHS_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER;
    private com.google.protobuf.J fieldPaths_;

    static {
        C0539t r02 = new C0539t();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0539t.class, r02);
    }

    public C0539t() {
        this.fieldPaths_ = C0918n0.f10849d;
    }

    public static void v(C0539t r22, String r32) {
        r22.getClass();
        r32.getClass();
        com.google.protobuf.J r02 = r22.fieldPaths_;
        if (((AbstractC0893b) r02).f10789a == true) goto L5;
        r22.fieldPaths_ = com.google.protobuf.D.p(r02);
    L5:
        r22.fieldPaths_.add(r32);
    }

    public static C0539t w() {
        return DEFAULT_INSTANCE;
    }

    public static C0538s z() {
        return (C0538s) DEFAULT_INSTANCE.i();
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
        monitor-enter(C0539t.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0539t.class);     // Catch: Throwable -> L13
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
        return new C0538s(DEFAULT_INSTANCE);
    L25:
        return new C0539t();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"fieldPaths_"});
    L31:
        return (byte) 1;
    }

    public final String x(int r22) {
        return (String) this.fieldPaths_.get(r22);
    }

    public final int y() {
        return this.fieldPaths_.size();
    }
}
