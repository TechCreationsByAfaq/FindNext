package p5;

import java.util.Collection;

/* renamed from: p5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1547m extends AbstractC1546l {
    public static int i0(Iterable r12) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        if ((r12 instanceof Collection) == true) goto L7;
        return 10;
    L7:
        return ((Collection) r12).size();
    }
}
