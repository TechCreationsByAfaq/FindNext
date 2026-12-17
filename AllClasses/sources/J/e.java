package J;

import A.AbstractC0028w;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f3049a;

    /* renamed from: b, reason: collision with root package name */
    public String f3050b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3051c;

    /* renamed from: d, reason: collision with root package name */
    public d f3052d;

    public e(String r12, String r22) {
        this.f3049a = r12;
        this.f3050b = r22;
        this.f3051c = false;
        this.f3052d = null;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof e) == true) goto L8;
        return false;
    L8:
        e r53 = (e) r52;
        String r12 = r53.f3049a;
        if (l.c(this.f3049a, r12) == true) goto L12;
        return false;
    L12:
        if (l.c(this.f3050b, r53.f3050b) == true) goto L15;
        return false;
    L15:
        if (this.f3051c == r53.f3051c) goto L18;
        return false;
    L18:
        if (l.c(this.f3052d, r53.f3052d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(this.f3049a.hashCode() * 31, 31, this.f3050b);
        if (this.f3051c == false) goto L5;
        int r22 = 1231;
    L6:
        int r03 = (r02 + r22) * 31;
        d r12 = this.f3052d;
        if (r12 != null) goto L9;
        int r13 = 0;
    L11:
        return r03 + r13;
    L9:
        r13 = r12.hashCode();
        goto L11
    L5:
        r22 = 1237;
        goto L6
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f3052d + ", isShowingSubstitution=" + this.f3051c + ')';
    }
}
