package f4;

import com.google.protobuf.C;
import com.google.protobuf.C0920o0;
import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: f4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1113b extends D {
    private static final C1113b DEFAULT_INSTANCE = null;
    public static final int LATITUDE_FIELD_NUMBER = 1;
    public static final int LONGITUDE_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER;
    private double latitude_;
    private double longitude_;

    static {
        C1113b r02 = new C1113b();
        DEFAULT_INSTANCE = r02;
        D.t(C1113b.class, r02);
    }

    public static C1112a A() {
        return (C1112a) DEFAULT_INSTANCE.i();
    }

    public static void v(C1113b r02, double r12) {
        r02.latitude_ = r12;
    }

    public static void w(C1113b r02, double r12) {
        r02.longitude_ = r12;
    }

    public static C1113b x() {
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
        monitor-enter(C1113b.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C1113b.class);     // Catch: Throwable -> L13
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
        return new C1112a(DEFAULT_INSTANCE);
    L25:
        return new C1113b();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"latitude_", "longitude_"});
    L31:
        return (byte) 1;
    }

    public final double y() {
        return this.latitude_;
    }

    public final double z() {
        return this.longitude_;
    }
}
