package p3;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f14873a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f14874b;

    public c(Map r12, String r22) {
        this.f14873a = r22;
        this.f14874b = r12;
    }

    public static c b(String r22) {
        return new c(Collections.emptyMap(), r22);
    }

    public final Annotation a(Class r22) {
        return (Annotation) this.f14874b.get(r22);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof c) == true) goto L8;
        return false;
    L8:
        c r53 = (c) r52;
        String r12 = r53.f14873a;
        if (this.f14873a.equals(r12) == false) goto L14;
        if (this.f14874b.equals(r53.f14874b) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f14873a.hashCode() * 31;
        return this.f14874b.hashCode() + r02;
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f14873a + ", properties=" + this.f14874b.values() + "}";
    }
}
