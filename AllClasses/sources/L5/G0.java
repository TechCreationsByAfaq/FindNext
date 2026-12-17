package L5;

/* loaded from: classes.dex */
public abstract class G0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f3551a = null;

    static {
        f3551a = new ThreadLocal();
    }

    public static AbstractC0284a0 a() {
        ThreadLocal r02 = f3551a;
        AbstractC0284a0 r12 = (AbstractC0284a0) r02.get();
        if (r12 != null) goto L6;
        C0299i r13 = new C0299i(Thread.currentThread());
        r02.set(r13);
        return r13;
    L6:
        return r12;
    }
}
