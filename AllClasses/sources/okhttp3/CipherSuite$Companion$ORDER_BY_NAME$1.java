package okhttp3;

import java.util.Comparator;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CipherSuite$Companion$ORDER_BY_NAME$1 implements Comparator<String> {
    public CipherSuite$Companion$ORDER_BY_NAME$1() {
    }

    @Override // java.util.Comparator
    public final int compare(String r7, String r8) {
        String r72 = r7;
        String r82 = r8;
        l.g(r72, "a");
        l.g(r82, "b");
        int r02 = Math.min(r72.length(), r82.length());
        int r12 = 4;
    L4:
        if (r12 >= r02) goto L11;
        char r42 = r72.charAt(r12);
        char r52 = r82.charAt(r12);
        if (r42 != r52) goto L8;
        r12 = r12 + 1;
        goto L4
    L8:
        if (l.h(r42, r52) < 0) goto L20;
        return 1;
    L20:
        return -1;
    L11:
        int r73 = r72.length();
        int r83 = r82.length();
        if (r73 == r83) goto L15;
        if (r73 < r83) goto L20;
        return 1;
    L15:
        return 0;
    }
}
