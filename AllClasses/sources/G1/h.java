package G1;

import androidx.datastore.preferences.protobuf.AbstractC0678t;
import androidx.datastore.preferences.protobuf.AbstractC0680v;
import androidx.datastore.preferences.protobuf.C0666g;
import androidx.datastore.preferences.protobuf.C0679u;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.W;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class h extends AbstractC0680v {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final h DEFAULT_INSTANCE = null;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile S PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_;
    private Object value_;

    static {
        h r02 = new h();
        DEFAULT_INSTANCE = r02;
        AbstractC0680v.l(h.class, r02);
    }

    public h() {
        this.valueCase_ = 0;
    }

    public static g F() {
        return (g) ((AbstractC0678t) DEFAULT_INSTANCE.e(5));
    }

    public static void n(h r12, long r22) {
        r12.valueCase_ = 4;
        r12.value_ = Long.valueOf(r22);
    }

    public static void o(h r12, String r22) {
        r12.getClass();
        r22.getClass();
        r12.valueCase_ = 5;
        r12.value_ = r22;
    }

    public static void p(h r02, f r12) {
        r02.getClass();
        r02.value_ = r12;
        r02.valueCase_ = 6;
    }

    public static void q(h r12, double r22) {
        r12.valueCase_ = 7;
        r12.value_ = Double.valueOf(r22);
    }

    public static void r(h r12, C0666g r22) {
        r12.getClass();
        r12.valueCase_ = 8;
        r12.value_ = r22;
    }

    public static void s(h r12, boolean r22) {
        r12.valueCase_ = 1;
        r12.value_ = Boolean.valueOf(r22);
    }

    public static void t(h r12, float r22) {
        r12.valueCase_ = 2;
        r12.value_ = Float.valueOf(r22);
    }

    public static void u(h r12, int r22) {
        r12.valueCase_ = 3;
        r12.value_ = Integer.valueOf(r22);
    }

    public static h x() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        if (this.valueCase_ == 3) goto L5;
        return 0;
    L5:
        return ((Integer) this.value_).intValue();
    }

    public final long B() {
        if (this.valueCase_ == 4) goto L5;
        return 0;
    L5:
        return ((Long) this.value_).longValue();
    }

    public final String C() {
        if (this.valueCase_ == 5) goto L7;
        return "";
    L7:
        return (String) this.value_;
    }

    public final f D() {
        if (this.valueCase_ != 6) goto L7;
        return (f) this.value_;
    L7:
        return f.o();
    }

    public final int E() {
        switch(this.valueCase_) {
            case 0: goto L13;
            case 1: goto L12;
            case 2: goto L11;
            case 3: goto L10;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            case 8: goto L5;
            default: goto L4;
        };
    L4:
        return 0;
    L5:
        return 8;
    L6:
        return 7;
    L7:
        return 6;
    L8:
        return 5;
    L9:
        return 4;
    L10:
        return 3;
    L11:
        return 2;
    L12:
        return 1;
    L13:
        return 9;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0680v
    public final Object e(int r42) {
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
        S r43 = PARSER;
        if (r43 == null) goto L9;
    L19:
        return r43;
    L9:
        monitor-enter(h.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C0679u();     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(h.class);     // Catch: Throwable -> L13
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
        return new g(DEFAULT_INSTANCE);
    L25:
        return new h();
    L27:
        return new W(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", f.class});
    L31:
        return (byte) 1;
    }

    public final boolean v() {
        if (this.valueCase_ == 1) goto L5;
        return false;
    L5:
        return ((Boolean) this.value_).booleanValue();
    }

    public final C0666g w() {
        if (this.valueCase_ != 8) goto L7;
        return (C0666g) this.value_;
    L7:
        return C0666g.f9239c;
    }

    public final double y() {
        if (this.valueCase_ == 7) goto L5;
        return 0.0d;
    L5:
        return ((Double) this.value_).doubleValue();
    }

    public final float z() {
        if (this.valueCase_ == 2) goto L5;
        return 0.0f;
    L5:
        return ((Float) this.value_).floatValue();
    }
}
