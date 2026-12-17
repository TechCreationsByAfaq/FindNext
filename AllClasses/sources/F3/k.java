package F3;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final long f2275b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f2276c = null;

    /* renamed from: d, reason: collision with root package name */
    public static k f2277d;

    /* renamed from: a, reason: collision with root package name */
    public final W3.a f2278a;

    static {
        f2275b = TimeUnit.HOURS.toSeconds(1);
        f2276c = Pattern.compile("\\AA[\\w-]{38}\\z");
    }

    public k(W3.a r12) {
        this.f2278a = r12;
    }

    public final boolean a(G3.b r9) {
        if (TextUtils.isEmpty(r9.f2732c) == false) goto L5;
        return true;
    L5:
        long r22 = r9.f2735f + r9.f2734e;
        TimeUnit r92 = TimeUnit.MILLISECONDS;
        this.f2278a.getClass();
        if (r22 >= (r92.toSeconds(System.currentTimeMillis()) + f2275b)) goto L8;
        return true;
    L8:
        return false;
    }
}
