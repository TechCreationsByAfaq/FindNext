package c5;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: c5.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0827o {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f10019a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C0827o f10020b = null;

    static {
        f10019a = Logger.getLogger(C0827o.class.getName());
        f10020b = new C0827o();
    }

    public static C0827o b() {
        ((r0) AbstractC0825m.f10010a).getClass();
        C0827o r02 = (C0827o) r0.f10044b.get();
        C0827o r12 = f10020b;
        if (r02 != null) goto L5;
        r02 = r12;
    L5:
        if (r02 != null) goto L7;
        return r12;
    L7:
        return r02;
    }

    public final C0827o a() {
        ((r0) AbstractC0825m.f10010a).getClass();
        ThreadLocal r02 = r0.f10044b;
        C0827o r12 = (C0827o) r02.get();
        C0827o r22 = f10020b;
        if (r12 != null) goto L5;
        r12 = r22;
    L5:
        r02.set(this);
        if (r12 != null) goto L8;
        return r22;
    L8:
        return r12;
    }

    public final void c(C0827o r7) {
        if (r7 == null) goto L13;
        ((r0) AbstractC0825m.f10010a).getClass();
        ThreadLocal r02 = r0.f10044b;
        C0827o r12 = (C0827o) r02.get();
        C0827o r22 = f10020b;
        if (r12 != null) goto L6;
        r12 = r22;
    L6:
        if (r12 == this) goto L8;
        Level r13 = Level.SEVERE;
        Throwable r32 = new Throwable().fillInStackTrace();
        r0.f10043a.log(r13, "Context was not attached when detaching", r32);
    L8:
        if (r7 == r22) goto L10;
        r02.set(r7);
        return;
    L10:
        r02.set(null);
        return;
    L13:
        throw new NullPointerException("toAttach");
    }
}
