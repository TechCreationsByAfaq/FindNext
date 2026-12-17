package p5;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: p5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1550p extends AbstractC1549o {
    public static void j0(List r22, Comparator r32) {
        kotlin.jvm.internal.l.g(r22, "<this>");
        if (r22.size() <= 1) goto L6;
        Collections.sort(r22, r32);
        return;
    }
}
