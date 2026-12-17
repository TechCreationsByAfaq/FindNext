package R0;

import S0.r;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f6234a;

    public a(int r12) {
        this.f6234a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof a) == true) goto L9;
        return false;
    L9:
        if (this.f6234a == ((a) r42).f6234a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f6234a;
    }

    public final String toString() {
        return r.t(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f6234a, ')');
    }
}
