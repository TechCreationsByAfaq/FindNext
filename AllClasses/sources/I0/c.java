package I0;

import S0.r;
import android.content.res.Resources;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Resources.Theme f2930a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2931b;

    public c(Resources.Theme r12, int r22) {
        this.f2930a = r12;
        this.f2931b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof c) == true) goto L8;
        return false;
    L8:
        c r53 = (c) r52;
        Resources.Theme r12 = r53.f2930a;
        if (l.c(this.f2930a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f2931b == r53.f2931b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f2930a.hashCode() * 31) + this.f2931b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Key(theme=");
        r02.append(this.f2930a);
        r02.append(", id=");
        return r.t(r02, this.f2931b, ')');
    }
}
