package D4;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f1647a;

    /* renamed from: b, reason: collision with root package name */
    public final Serializable f1648b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1649c;

    public n(Object[] r12, Serializable r22, String r32) {
        this.f1647a = r12;
        this.f1648b = r22;
        this.f1649c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L20:
        return false;
    L8:
        if (n.class.equals(r52.getClass()) == false) goto L20;
        n r53 = (n) r52;
        if (kotlin.jvm.internal.l.c(r53.f1649c, this.f1649c) == true) goto L14;
        return false;
    L14:
        if (Arrays.equals(r53.f1647a, this.f1647a) == true) goto L17;
        return false;
    L17:
        if (kotlin.jvm.internal.l.c(r53.f1648b, this.f1648b) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public final int hashCode() {
        int r02 = Arrays.hashCode(this.f1647a) * 31;
        int r12 = 0;
        String r22 = this.f1649c;
        if (r22 == null) goto L5;
        int r23 = r22.hashCode();
    L6:
        int r03 = (r02 + r23) * 31;
        Serializable r24 = this.f1648b;
        if (r24 == null) goto L10;
        r12 = r24.hashCode();
    L10:
        return r03 + r12;
    L5:
        r23 = 0;
        goto L6
    }
}
