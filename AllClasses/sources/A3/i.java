package A3;

import com.google.protobuf.A0;
import com.google.protobuf.C;
import com.google.protobuf.C0920o0;
import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class i extends D {
    private static final i DEFAULT_INSTANCE = null;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_;
    private A0 version_;

    static {
        i r02 = new i();
        DEFAULT_INSTANCE = r02;
        D.t(i.class, r02);
    }

    public i() {
        this.name_ = "";
    }

    public static h A() {
        return (h) DEFAULT_INSTANCE.i();
    }

    public static void v(i r02, String r12) {
        r02.getClass();
        r12.getClass();
        r02.name_ = r12;
    }

    public static void w(i r02, A0 r12) {
        r02.getClass();
        r02.version_ = r12;
        r02.bitField0_ |= 1;
    }

    public static i x() {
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
        monitor-enter(i.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(i.class);     // Catch: Throwable -> L13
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
        return new h(DEFAULT_INSTANCE);
    L25:
        return new i();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "version_"});
    L31:
        return (byte) 1;
    }

    public final String y() {
        return this.name_;
    }

    public final A0 z() {
        A0 r02 = this.version_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return A0.x();
    }
}
