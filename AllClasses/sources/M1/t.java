package M1;

import r.C1590H;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: b, reason: collision with root package name */
    public static final C1590H f4003b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f4004a;

    static {
        f4003b = new C1590H(0);
    }

    public t(z r12) {
        this.f4004a = r12;
    }

    public static Class b(ClassLoader r32, String r42) {
        C1590H r02 = f4003b;
        C1590H r12 = (C1590H) r02.get(r32);
        if (r12 != null) goto L5;
        r12 = new C1590H(0);
        r02.put(r32, r12);
    L5:
        Class r03 = (Class) r12.get(r42);
        if (r03 != null) goto L9;
        Class<?> r04 = Class.forName(r42, false, r32);
        r12.put(r42, r04);
        return r04;
    L9:
        return r03;
    }

    public static Class c(ClassLoader r32, String r42) {
        return b(r32, r42);
    L5:
        e = move-exception;
        throw new I0.f(f5.f.s("Unable to instantiate fragment ", r42, ": make sure class is a valid subclass of Fragment"), e);
    L8:
        e = move-exception;
        throw new I0.f(f5.f.s("Unable to instantiate fragment ", r42, ": make sure class name exists"), e);
    }

    public final l a(String r6) {
        return (l) c(this.f4004a.f4029n.f3988x.getClassLoader(), r6).getConstructor(new Class[0]).newInstance(new Object[0]);
    L9:
        e = move-exception;
        throw new I0.f(f5.f.s("Unable to instantiate fragment ", r6, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
    L11:
        e = move-exception;
        throw new I0.f(f5.f.s("Unable to instantiate fragment ", r6, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
    L7:
        e = move-exception;
        throw new I0.f(f5.f.s("Unable to instantiate fragment ", r6, ": could not find Fragment constructor"), e);
    L5:
        e = move-exception;
        throw new I0.f(f5.f.s("Unable to instantiate fragment ", r6, ": calling Fragment constructor caused an exception"), e);
    }
}
