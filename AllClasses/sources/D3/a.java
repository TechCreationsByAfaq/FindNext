package D3;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f1565a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1566b;

    public a(String r12, ArrayList r22) {
        if (r12 == null) goto L7;
        this.f1565a = r12;
        this.f1566b = r22;
        return;
    L7:
        throw new NullPointerException("Null userAgent");
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof a) == false) goto L14;
        a r53 = (a) r52;
        String r12 = r53.f1565a;
        if (this.f1565a.equals(r12) == false) goto L13;
        if (this.f1566b.equals(r53.f1566b) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        return ((this.f1565a.hashCode() ^ 1000003) * 1000003) ^ this.f1566b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f1565a + ", usedDates=" + this.f1566b + "}";
    }
}
