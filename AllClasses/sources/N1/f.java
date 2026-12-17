package n1;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public abstract class f {
    public static Handler a(Looper r02) {
        return Handler.createAsync(r02);
    }

    public static Handler b(Looper r02) {
        return Handler.createAsync(r02);
    }

    public static boolean c(Handler r02, Runnable r12, Object r22, long r32) {
        return r02.postDelayed(r12, r22, r32);
    }
}
