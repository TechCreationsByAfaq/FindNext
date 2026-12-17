package x3;

import A.AbstractC0028w;
import java.util.Objects;

/* renamed from: x3.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1937B {

    /* renamed from: a, reason: collision with root package name */
    public final String f16859a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16860b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16861c;

    public C1937B(String r12, int r22, int r32) {
        this.f16859a = r12;
        this.f16860b = r22;
        this.f16861c = r32;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1937B) == true) goto L8;
        return false;
    L8:
        C1937B r53 = (C1937B) r52;
        int r12 = r53.f16860b;
        if (this.f16860b != r12) goto L16;
        if (this.f16861c != r53.f16861c) goto L16;
        if (Objects.equals(this.f16859a, r53.f16859a) == false) goto L16;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f16859a, Integer.valueOf(this.f16860b), Integer.valueOf(this.f16861c)});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("DocumentTypeBackfiller.BackfillKey(path=");
        r02.append(this.f16859a);
        r02.append(", readTimeSeconds=");
        r02.append(this.f16860b);
        r02.append(", readTimeNanos=");
        return AbstractC0028w.p(r02, this.f16861c, ")");
    }
}
