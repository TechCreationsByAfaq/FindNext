package T3;

import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0527g extends com.google.protobuf.D {
    public static final int BITMAP_FIELD_NUMBER = 1;
    private static final C0527g DEFAULT_INSTANCE = null;
    public static final int PADDING_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER;
    private AbstractC0911k bitmap_;
    private int padding_;

    static {
        C0527g r02 = new C0527g();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0527g.class, r02);
    }

    public C0527g() {
        this.bitmap_ = AbstractC0911k.f10824b;
    }

    public static C0527g w() {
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
        monitor-enter(C0527g.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0527g.class);     // Catch: Throwable -> L13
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
        return new C0527g();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\u0004", new Object[]{"bitmap_", "padding_"});
    L31:
        return (byte) 1;
    }

    public final AbstractC0911k v() {
        return this.bitmap_;
    }

    public final int x() {
        return this.padding_;
    }
}
