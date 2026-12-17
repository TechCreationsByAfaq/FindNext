package a2;

import java.util.List;

/* renamed from: a2.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0575f0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f8280a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8281b;

    public C0575f0(List r12, boolean r22) {
        this.f8280a = r12;
        this.f8281b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0575f0) == true) goto L8;
        return false;
    L8:
        C0575f0 r53 = (C0575f0) r52;
        List r12 = r53.f8280a;
        if (kotlin.jvm.internal.l.c(this.f8280a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f8281b == r53.f8281b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f8280a.hashCode() * 31;
        if (this.f8281b == false) goto L5;
        int r12 = 1231;
    L7:
        return r02 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    public final String toString() {
        return "FamilyLocations(devices=" + this.f8280a + ", error=" + this.f8281b + ")";
    }
}
