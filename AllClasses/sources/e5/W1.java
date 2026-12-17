package e5;

import d4.AbstractC0984a;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes.dex */
public final class W1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f11546a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f11547b;

    public W1(Map r22, String r32) {
        v0.c.t(r32, "policyName");
        this.f11546a = r32;
        v0.c.t(r22, "rawConfigValue");
        this.f11547b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof W1) == false) goto L10;
        W1 r43 = (W1) r42;
        String r02 = r43.f11546a;
        if (this.f11546a.equals(r02) == true) goto L7;
        return false;
    L7:
        if (this.f11547b.equals(r43.f11547b) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11546a, this.f11547b});
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f11546a, "policyName");
        r02.a(this.f11547b, "rawConfigValue");
        return r02.toString();
    }
}
