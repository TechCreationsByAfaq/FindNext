package v3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import y3.C1969h;
import y3.C1975n;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: f, reason: collision with root package name */
    public static final ThreadPoolExecutor f16148f = null;

    /* renamed from: a, reason: collision with root package name */
    public final B3.r f16149a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f16150b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f16151c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16152d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f16153e;

    static {
        ThreadPoolExecutor r7 = new ThreadPoolExecutor(5, 5, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());
        r7.allowCoreThreadTimeOut(true);
        f16148f = r7;
    }

    public B(B3.r r22) {
        this.f16150b = new HashMap();
        this.f16151c = new ArrayList();
        this.f16153e = new HashSet();
        this.f16149a = r22;
    }

    public final z3.m a(C1969h r32) {
        C1975n r02 = (C1975n) this.f16150b.get(r32);
        if (this.f16153e.contains(r32) == true) goto L12;
        if (r02 == null) goto L12;
        if (r02.equals(C1975n.f17088b) == false) goto L10;
        return new z3.m(null, Boolean.FALSE);
    L10:
        return new z3.m(r02, null);
    L12:
        return z3.m.f17155c;
    }
}
