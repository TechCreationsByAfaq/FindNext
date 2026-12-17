package J3;

import c5.p0;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f3112a;

    public final boolean equals(Object r22) {
        if ((r22 instanceof a) == true) goto L7;
        return false;
    L7:
        return I.j(this.f3112a, ((a) r22).f3112a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3112a});
    }

    public final String toString() {
        p0 r02 = new p0(this);
        r02.b(this.f3112a, "token");
        return r02.toString();
    }
}
