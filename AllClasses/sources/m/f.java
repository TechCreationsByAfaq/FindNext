package m;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: c, reason: collision with root package name */
    public static final Class[] f13273c = null;

    /* renamed from: a, reason: collision with root package name */
    public Object f13274a;

    /* renamed from: b, reason: collision with root package name */
    public Method f13275b;

    static {
        f13273c = new Class[]{MenuItem.class};
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem r7) {
        Method r22 = this.f13275b;
        Class<?> r32 = r22.getReturnType();     // Catch: Exception -> L8
        Class<?> r42 = Boolean.TYPE;     // Catch: Exception -> L8
        Object r52 = this.f13274a;
        if (r32 == r42) goto L7;
        r22.invoke(r52, new Object[]{r7});     // Catch: Exception -> L8
        return true;
    L7:
        return ((Boolean) r22.invoke(r52, new Object[]{r7})).booleanValue();
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
