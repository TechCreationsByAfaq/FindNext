package a0;

import kotlin.jvm.internal.l;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f7648a;

    public b() {
        this.f7648a = 0;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("IntRef(element = ");
        r02.append(this.f7648a);
        r02.append(")@");
        int r12 = hashCode();
        AbstractC1693g.p(16);
        String r13 = Integer.toString(r12, 16);
        l.f(r13, "toString(this, checkRadix(radix))");
        r02.append(r13);
        return r02.toString();
    }
}
