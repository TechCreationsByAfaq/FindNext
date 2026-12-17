package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0528h extends com.google.protobuf.D {
    public static final int BITS_FIELD_NUMBER = 1;
    private static final C0528h DEFAULT_INSTANCE = null;
    public static final int HASH_COUNT_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER;
    private int bitField0_;
    private C0527g bits_;
    private int hashCount_;

    static {
        C0528h r02 = new C0528h();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0528h.class, r02);
    }

    public static C0528h w() {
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
        monitor-enter(C0528h.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0528h.class);     // Catch: Throwable -> L13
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
        return new C0528h();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "bits_", "hashCount_"});
    L31:
        return (byte) 1;
    }

    public final C0527g v() {
        C0527g r02 = this.bits_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return C0527g.w();
    }

    public final int x() {
        return this.hashCount_;
    }

    public final boolean y() {
        if ((this.bitField0_ & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }
}
