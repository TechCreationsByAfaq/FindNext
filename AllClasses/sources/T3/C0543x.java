package T3;

import com.google.protobuf.C0920o0;
import com.google.protobuf.InterfaceC0912k0;
import u.AbstractC1756i;

/* renamed from: T3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0543x extends com.google.protobuf.D {
    public static final int APPEND_MISSING_ELEMENTS_FIELD_NUMBER = 6;
    private static final C0543x DEFAULT_INSTANCE = null;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int INCREMENT_FIELD_NUMBER = 3;
    public static final int MAXIMUM_FIELD_NUMBER = 4;
    public static final int MINIMUM_FIELD_NUMBER = 5;
    private static volatile InterfaceC0912k0 PARSER = null;
    public static final int REMOVE_ALL_FROM_ARRAY_FIELD_NUMBER = 7;
    public static final int SET_TO_SERVER_VALUE_FIELD_NUMBER = 2;
    private String fieldPath_;
    private int transformTypeCase_;
    private Object transformType_;

    static {
        C0543x r02 = new C0543x();
        DEFAULT_INSTANCE = r02;
        com.google.protobuf.D.t(C0543x.class, r02);
    }

    public C0543x() {
        this.transformTypeCase_ = 0;
        this.fieldPath_ = "";
    }

    public static C0541v G() {
        return (C0541v) DEFAULT_INSTANCE.i();
    }

    public static void v(C0543x r02, C0521b r12) {
        r02.getClass();
        r02.transformType_ = r12;
        r02.transformTypeCase_ = 6;
    }

    public static void w(C0543x r02, String r12) {
        r02.getClass();
        r12.getClass();
        r02.fieldPath_ = r12;
    }

    public static void x(C0543x r02, C0521b r12) {
        r02.getClass();
        r02.transformType_ = r12;
        r02.transformTypeCase_ = 7;
    }

    public static void y(C0543x r12) {
        EnumC0542w r02 = EnumC0542w.f6936c;
        r12.getClass();
        r12.transformType_ = Integer.valueOf(r02.a());
        r12.transformTypeCase_ = 2;
    }

    public static void z(C0543x r02, t0 r12) {
        r02.getClass();
        r12.getClass();
        r02.transformType_ = r12;
        r02.transformTypeCase_ = 3;
    }

    public final C0521b A() {
        if (this.transformTypeCase_ != 6) goto L7;
        return (C0521b) this.transformType_;
    L7:
        return C0521b.y();
    }

    public final String B() {
        return this.fieldPath_;
    }

    public final t0 C() {
        if (this.transformTypeCase_ != 3) goto L7;
        return (t0) this.transformType_;
    L7:
        return t0.J();
    }

    public final C0521b D() {
        if (this.transformTypeCase_ != 7) goto L7;
        return (C0521b) this.transformType_;
    L7:
        return C0521b.y();
    }

    public final EnumC0542w E() {
        int r02 = this.transformTypeCase_;
        EnumC0542w r22 = EnumC0542w.f6935b;
        if (r02 != 2) goto L13;
        int r03 = ((Integer) this.transformType_).intValue();
        if (r03 != 0) goto L7;
    L10:
        if (r22 == null) goto L12;
        return r22;
    L12:
        return EnumC0542w.f6937d;
    L7:
        if (r03 == 1) goto L9;
        r22 = null;
        goto L10
    L9:
        r22 = EnumC0542w.f6936c;
        goto L10
    L13:
        return r22;
    }

    public final int F() {
        int r02 = this.transformTypeCase_;
        if (r02 == 0) goto L12;
        switch(r02) {
            case 2: goto L11;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            default: goto L5;
        };
    L5:
        return 0;
    L6:
        return 6;
    L7:
        return 5;
    L8:
        return 4;
    L9:
        return 3;
    L10:
        return 2;
    L11:
        return 1;
    L12:
        return 7;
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
        monitor-enter(C0543x.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new com.google.protobuf.C(DEFAULT_INSTANCE);     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(C0543x.class);     // Catch: Throwable -> L13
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
        return new C0541v(DEFAULT_INSTANCE);
    L25:
        return new C0543x();
    L27:
        return new C0920o0(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"transformType_", "transformTypeCase_", "fieldPath_", t0.class, t0.class, t0.class, C0521b.class, C0521b.class});
    L31:
        return (byte) 1;
    }
}
