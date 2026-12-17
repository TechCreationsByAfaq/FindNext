package S3;

import com.google.protobuf.C;
import com.google.protobuf.C0920o0;
import com.google.protobuf.D;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class c extends D {
    public static final int ARRAY_CONFIG_FIELD_NUMBER = 3;
    private static final c DEFAULT_INSTANCE = null;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int ORDER_FIELD_NUMBER = 2;
    private static volatile InterfaceC0912k0 PARSER;
    private String fieldPath_;
    private int valueModeCase_;
    private Object valueMode_;

    static {
        c r02 = new c();
        DEFAULT_INSTANCE = r02;
        D.t(c.class, r02);
    }

    public c() {
        this.valueModeCase_ = 0;
        this.fieldPath_ = "";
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
        monitor-enter(c.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(c.class);     // Catch: Throwable -> L13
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
        return new a(DEFAULT_INSTANCE);
    L25:
        return new c();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003?\u0000", new Object[]{"valueMode_", "valueModeCase_", "fieldPath_"});
    L31:
        return (byte) 1;
    }

    public final String v() {
        return this.fieldPath_;
    }

    public final b w() {
        int r02 = this.valueModeCase_;
        b r12 = b.f6733b;
        if (r02 != 2) goto L15;
        int r03 = ((Integer) this.valueMode_).intValue();
        if (r03 != 0) goto L7;
    L12:
        if (r12 == null) goto L14;
        return r12;
    L14:
        return b.f6736e;
    L7:
        if (r03 == 1) goto L11;
        if (r03 == 2) goto L10;
        r12 = null;
        goto L12
    L10:
        r12 = b.f6735d;
        goto L12
    L11:
        r12 = b.f6734c;
        goto L12
    L15:
        return r12;
    }

    public final int x() {
        int r02 = this.valueModeCase_;
        if (r02 != 0) goto L5;
        return 3;
    L5:
        if (r02 == 2) goto L9;
        if (r02 == 3) goto L13;
        return 0;
    L13:
        return 2;
    L9:
        return 1;
    }
}
