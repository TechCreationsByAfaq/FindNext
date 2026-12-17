package F3;

import android.util.Log;
import c3.C0794f;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import k3.l;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements E3.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2255a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2256b;

    public /* synthetic */ b(Object r12, int r22) {
        this.f2255a = r22;
        this.f2256b = r12;
    }

    @Override // E3.b
    public final Object get() {
        switch(this.f2255a) {
            case 0: goto L31;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        String r02 = (String) this.f2256b;
        Class<?> r52 = Class.forName(r02);     // Catch: InvocationTargetException -> L10 NoSuchMethodException -> L12 InstantiationException -> L14 IllegalAccessException -> L16 ClassNotFoundException -> L28
        if (ComponentRegistrar.class.isAssignableFrom(r52) == false) goto L19;
        return (ComponentRegistrar) r52.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    L19:
        throw new l("Class " + r02 + " is not an instance of com.google.firebase.components.ComponentRegistrar");     // Catch: InvocationTargetException -> L10 NoSuchMethodException -> L12 InstantiationException -> L14 IllegalAccessException -> L16 ClassNotFoundException -> L28
    L28:
        Log.w("ComponentDiscovery", "Class " + r02 + " is not an found.");
        return null;
    L16:
        e = move-exception;
        throw new l(f5.f.s("Could not instantiate ", r02, "."), e);
    L14:
        e = move-exception;
        throw new l(f5.f.s("Could not instantiate ", r02, "."), e);
    L12:
        e = move-exception;
        throw new l(f5.f.r("Could not instantiate ", r02), e);
    L10:
        e = move-exception;
        throw new l(f5.f.r("Could not instantiate ", r02), e);
    L5:
        return (ComponentRegistrar) this.f2256b;
    L31:
        return new G3.c((C0794f) this.f2256b);
    }
}
