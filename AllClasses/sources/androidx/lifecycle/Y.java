package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import m5.C1380c;

/* loaded from: classes.dex */
public final class Y extends D3.f {

    /* renamed from: d, reason: collision with root package name */
    public static Y f9380d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1380c f9381e = null;

    /* renamed from: c, reason: collision with root package name */
    public final Application f9382c;

    static {
        f9381e = new C1380c();
    }

    public Y(Application r22) {
        super(10);
        this.f9382c = r22;
    }

    @Override // D3.f, androidx.lifecycle.Z
    public final X a(Class r22) {
        Application r02 = this.f9382c;
        if (r02 == null) goto L7;
        return j(r22, r02);
    L7:
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // D3.f, androidx.lifecycle.Z
    public final X i(Class r22, P1.c r32) {
        if (this.f9382c != null) goto L14;
        C1380c r02 = f9381e;
        Application r33 = (Application) ((LinkedHashMap) r32.f5568b).get(r02);
        if (r33 == null) goto L9;
        return j(r22, r33);
    L9:
        if (AbstractC0685a.class.isAssignableFrom(r22) == true) goto L13;
        return super.a(r22);
    L13:
        throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
    L14:
        return a(r22);
    }

    public final X j(Class r6, Application r7) {
        if (AbstractC0685a.class.isAssignableFrom(r6) == false) goto L23;
        X r72 = (X) r6.getConstructor(new Class[]{Application.class}).newInstance(new Object[]{r7});     // Catch: InvocationTargetException -> L6 InstantiationException -> L8 IllegalAccessException -> L10 NoSuchMethodException -> L12
        kotlin.jvm.internal.l.f(r72, "{\n                try {\n…          }\n            }");
        return r72;
    L10:
        e = move-exception;
        throw new RuntimeException("Cannot create an instance of " + r6, e);
    L8:
        e = move-exception;
        throw new RuntimeException("Cannot create an instance of " + r6, e);
    L12:
        e = move-exception;
        throw new RuntimeException("Cannot create an instance of " + r6, e);
    L6:
        e = move-exception;
        throw new RuntimeException("Cannot create an instance of " + r6, e);
    L23:
        return super.a(r6);
    }
}
