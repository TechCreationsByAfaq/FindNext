package e0;

/* renamed from: e0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0999j extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public static final C0999j f11162a = null;

    static {
        f11162a = new C0999j(2);
    }

    @Override // B5.e
    public final Object invoke(Object r22, Object r32) {
        String r23 = (String) r22;
        InterfaceC1004o r33 = (InterfaceC1004o) r32;
        if (r23.length() != 0) goto L6;
        return r33.toString();
    L6:
        return r23 + ", " + r33;
    }
}
