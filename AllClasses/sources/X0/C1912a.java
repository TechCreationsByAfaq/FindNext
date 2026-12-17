package x0;

/* renamed from: x0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1912a implements InterfaceC1923l {

    /* renamed from: b, reason: collision with root package name */
    public final int f16714b;

    public C1912a(int r12) {
        this.f16714b = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L5;
        return true;
    L5:
        if (r42 == null) goto L7;
        Class<?> r12 = r42.getClass();
    L9:
        if (C1912a.class.equals(r12) == true) goto L11;
        return false;
    L11:
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        if (this.f16714b == ((C1912a) r42).f16714b) goto L14;
        return false;
    L14:
        return true;
    L7:
        r12 = null;
        goto L9
    }

    public final int hashCode() {
        return this.f16714b;
    }

    public final String toString() {
        return S0.r.t(new StringBuilder("AndroidPointerIcon(type="), this.f16714b, ')');
    }
}
