package Q2;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class B implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object r52, Object r6) {
        C0447b r53 = (C0447b) r52;
        C0447b r62 = (C0447b) r6;
        com.google.android.gms.common.internal.I.g(r53);
        com.google.android.gms.common.internal.I.g(r62);
        int r22 = r53.f5767a;
        int r32 = r62.f5767a;
        if (r22 == r32) goto L7;
        if (r22 >= r32) goto L14;
        return -1;
    L14:
        return 1;
    L7:
        int r54 = r53.f5768b;
        int r63 = r62.f5768b;
        if (r54 != r63) goto L10;
        return 0;
    L10:
        if (r54 >= r63) goto L13;
        return -1;
    L13:
        return 1;
    }
}
