package x3;

import u.AbstractC1756i;
import y3.C1972k;

/* renamed from: x3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1936A extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1936A f16853b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1936A f16854c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1936A f16855d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1936A f16856e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC1936A[] f16857f = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f16858a;

    static {
        EnumC1936A r02 = new EnumC1936A("NO_DOCUMENT", 0, 1);
        f16853b = r02;
        EnumC1936A r12 = new EnumC1936A("FOUND_DOCUMENT", 1, 2);
        f16854c = r12;
        EnumC1936A r42 = new EnumC1936A("UNKNOWN_DOCUMENT", 2, 3);
        f16855d = r42;
        EnumC1936A r6 = new EnumC1936A("INVALID_DOCUMENT", 3, 4);
        f16856e = r6;
        f16857f = new EnumC1936A[]{r02, r12, r42, r6};
    }

    EnumC1936A(String r12, int r22, int r32) {
        this.f16858a = r32;
    }

    public static EnumC1936A a(C1972k r22) {
        if (r22.e() == false) goto L7;
        return f16853b;
    L7:
        if (r22.d() == false) goto L11;
        return f16854c;
    L11:
        if (AbstractC1756i.c(r22.f17078b, 4) == true) goto L13;
        D5.b.B(!r22.f(), "MutableDocument has an unknown type", new Object[0]);
        return f16856e;
    L13:
        return f16855d;
    }

    public static EnumC1936A valueOf(String r12) {
        return (EnumC1936A) Enum.valueOf(EnumC1936A.class, r12);
    }

    public static EnumC1936A[] values() {
        return (EnumC1936A[]) f16857f.clone();
    }
}
