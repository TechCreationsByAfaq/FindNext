package c5;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class S implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object r6, Object r7) {
        Q r72 = (Q) r7;
        ((f5.i) ((Q) r6)).getClass();
        int r22 = 3;
        Class.forName("android.app.Application", false, f5.i.class.getClassLoader());     // Catch: Exception -> L5
        int r12 = 8;
    L6:
        ((f5.i) r72).getClass();
        Class.forName("android.app.Application", false, f5.i.class.getClassLoader());     // Catch: Exception -> L11
        r22 = 8;
    L10:
        return r12 - r22;
    L5:
        r12 = 3;
        goto L6
    }
}
