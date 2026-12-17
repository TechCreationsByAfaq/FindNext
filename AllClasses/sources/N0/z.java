package N0;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* loaded from: classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static final x f4121a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final long f4122b = 0;

    static {
        f4121a = new x();
        long r02 = 0;
        f4122b = (r02 & 4294967295L) | (r02 << 32);
    }

    public static final TextDirectionHeuristic a(int r12) {
        if (r12 == 0) goto L20;
        if (r12 == 1) goto L26;
        if (r12 == 2) goto L25;
        if (r12 == 3) goto L24;
        if (r12 == 4) goto L23;
        if (r12 == 5) goto L22;
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    L22:
        return TextDirectionHeuristics.LOCALE;
    L23:
        return TextDirectionHeuristics.ANYRTL_LTR;
    L24:
        return TextDirectionHeuristics.FIRSTSTRONG_RTL;
    L25:
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    L26:
        return TextDirectionHeuristics.RTL;
    L20:
        return TextDirectionHeuristics.LTR;
    }
}
