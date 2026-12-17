package okhttp3.internal.concurrent;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class TaskLoggerKt {
    public static final void a(Task r42, TaskQueue r52, String r6) {
        TaskRunner.f14405h.getClass();
        TaskRunner.j.fine(r52.f14398b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{r6}, 1)) + ": " + r42.f14393a);
    }

    public static final String b(long r13) {
        if (r13 > (-999500000)) goto L6;
        String r132 = ((r13 - 500000000) / 1000000000) + " s ";
    L19:
        return String.format("%6s", Arrays.copyOf(new Object[]{r132}, 1));
    L6:
        if (r13 > (-999500)) goto L9;
        r132 = ((r13 - 500000) / 1000000) + " ms";
        goto L19
    L9:
        if (r13 > 0) goto L12;
        r132 = ((r13 - 500) / 1000) + " µs";
        goto L19
    L12:
        if (r13 >= 999500) goto L15;
        r132 = ((r13 + 500) / 1000) + " µs";
        goto L19
    L15:
        if (r13 >= 999500000) goto L17;
        r132 = ((r13 + 500000) / 1000000) + " ms";
        goto L19
    L17:
        r132 = ((r13 + 500000000) / 1000000000) + " s ";
        goto L19
    }
}
