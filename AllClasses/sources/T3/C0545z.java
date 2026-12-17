package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0545z extends com.google.protobuf.D {
    public static final int COUNT_FIELD_NUMBER = 2;
    private static final C0545z DEFAULT_INSTANCE = null;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    public static final int UNCHANGED_NAMES_FIELD_NUMBER = 3;
    private int bitField0_;
    private int count_;
    private int targetId_;
    private C0528h unchangedNames_;

    static {
        C0545z r02 = new C0545z();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0545z.class, r02);
    }

    public static C0545z w() {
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
        monitor-enter(C0545z.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0545z.class);     // Catch: Throwable -> L13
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
        return new C0545z();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003ဉ\u0000", new Object[]{"bitField0_", "targetId_", "count_", "unchangedNames_"});
    L31:
        return (byte) 1;
    }

    public final int v() {
        return this.count_;
    }

    public final int x() {
        return this.targetId_;
    }

    public final C0528h y() {
        C0528h r02 = this.unchangedNames_;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return C0528h.w();
    }
}
