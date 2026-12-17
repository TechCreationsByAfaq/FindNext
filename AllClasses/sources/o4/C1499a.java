package o4;

import A.AbstractC0028w;
import kotlin.jvm.internal.l;

/* renamed from: o4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1499a {

    /* renamed from: a, reason: collision with root package name */
    public final String f14119a;

    public C1499a(String r12) {
        this.f14119a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C1499a) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f14119a, ((C1499a) r42).f14119a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f14119a.hashCode();
    }

    public final String toString() {
        return AbstractC0028w.q(new StringBuilder("Message(message="), this.f14119a, ')');
    }
}
