package c5;

import d4.AbstractC0984a;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class N {
    public abstract String a();

    public abstract M b(AbstractC0816d r12);

    public abstract c0 c(Map r12);

    public final boolean equals(Object r12) {
        if (this != r12) goto L4;
        return true;
    L4:
        return false;
    }

    public final String toString() {
        S.N r02 = AbstractC0984a.W(this);
        r02.a(a(), "policy");
        r02.d("priority", String.valueOf(5));
        r02.c("available", true);
        return r02.toString();
    }
}
