package o4;

import A.AbstractC0028w;
import kotlin.jvm.internal.l;

/* renamed from: o4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1500b {

    /* renamed from: a, reason: collision with root package name */
    public final String f14120a;

    public C1500b(String r12) {
        this.f14120a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C1500b) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f14120a, ((C1500b) r42).f14120a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f14120a.hashCode();
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("Tag(tag="), this.f14120a, ')');
    }
}
