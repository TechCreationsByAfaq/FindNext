package L3;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f3524a;

    /* renamed from: b, reason: collision with root package name */
    public final c f3525b;

    public b(Set r12, c r22) {
        this.f3524a = b(r12);
        this.f3525b = r22;
    }

    public static String b(Set r32) {
        StringBuilder r02 = new StringBuilder();
        Iterator r33 = r32.iterator();
    L4:
        if (r33.hasNext() == false) goto L9;
        a r12 = (a) r33.next();
        r02.append(r12.f3522a);
        r02.append('/');
        r02.append(r12.f3523b);
        if (r33.hasNext() == false) goto L4;
        r02.append(' ');
        goto L4
    L9:
        return r02.toString();
    }

    public final String a() {
        c r02 = this.f3525b;
        HashSet r12 = (HashSet) r02.f3528b;
        monitor-enter(r12);
        Set r22 = Collections.unmodifiableSet((HashSet) r02.f3528b);     // Catch: Throwable -> L11
        monitor-exit(r12);     // Catch: Throwable -> L11
        boolean r13 = r22.isEmpty();
        String r23 = this.f3524a;
        if (r13 == false) goto L10;
        return r23;
    L10:
        return r23 + ' ' + b(r02.p());
    L11:
        th = move-exception;
        throw th;
    }
}
