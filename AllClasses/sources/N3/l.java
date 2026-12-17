package N3;

import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f4186a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f4187b;

    /* renamed from: c, reason: collision with root package name */
    public final e f4188c;

    /* renamed from: d, reason: collision with root package name */
    public final e f4189d;

    static {
        Charset.forName("UTF-8");
        Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public l(Executor r22, e r32, e r42) {
        this.f4186a = new HashSet();
        this.f4187b = r22;
        this.f4188c = r32;
        this.f4189d = r42;
    }

    public static HashSet b(e r22) {
        HashSet r02 = new HashSet();
        g r23 = r22.c();
        if (r23 != null) goto L5;
        return r02;
    L5:
        Iterator<String> r24 = r23.f4162b.keys();
    L7:
        if (r24.hasNext() == false) goto L9;
        r02.add(r24.next());
        goto L7
    L9:
        return r02;
    }

    public final void a(M3.g r32) {
        HashSet r02 = this.f4186a;
        monitor-enter(r02);
        this.f4186a.add(r32);     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
