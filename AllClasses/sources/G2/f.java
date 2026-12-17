package G2;

import android.os.Build;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.I;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f2718a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f2719b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f2720c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f2721d = null;

    static {
        Process.myUid();
        Method r6 = null;
        Method r7 = WorkSource.class.getMethod("add", new Class[]{Integer.TYPE});     // Catch: Exception -> L5
    L6:
        f2718a = r7;
        Method r42 = WorkSource.class.getMethod("add", new Class[]{Integer.TYPE, String.class});     // Catch: Exception -> L9
    L10:
        f2719b = r42;
        Method r43 = WorkSource.class.getMethod("size", new Class[0]);     // Catch: Exception -> L13
    L14:
        f2720c = r43;
        WorkSource.class.getMethod("get", new Class[]{Integer.TYPE});     // Catch: Exception -> L38
    L43:
        WorkSource.class.getMethod("getName", new Class[]{Integer.TYPE});     // Catch: Exception -> L39
    L18:
        if (Build.VERSION.SDK_INT < 28) goto L20;
        boolean r44 = true;
    L22:
        if (r44 == false) goto L28;
        WorkSource.class.getMethod("createWorkChain", new Class[0]);     // Catch: Exception -> L25
    L25:
        e = move-exception;
        Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e);
    L28:
        if (Build.VERSION.SDK_INT < 28) goto L34;
        Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", new Class[]{Integer.TYPE, String.class});     // Catch: Exception -> L31
    L31:
        e = move-exception;
        Log.w("WorkSourceUtil", "Missing WorkChain class", e);
    L34:
        if (Build.VERSION.SDK_INT >= 28) goto L49;
    L36:
        f2721d = r6;
        return;
    L49:
        r6 = WorkSource.class.getMethod("isEmpty", new Class[0]);     // Catch: Exception -> L40
        r6.setAccessible(true);     // Catch: Exception -> L40
        goto L36
    L20:
        r44 = false;
    L13:
        r43 = null;
    L9:
        r42 = null;
    L5:
        r7 = null;
        goto L6
    }

    public static boolean a(WorkSource r42) {
        Method r22 = f2721d;
        if (r22 != null) goto L19;
    L8:
        Method r23 = f2720c;
        if (r23 != null) goto L21;
    L14:
        int r43 = 0;
    L15:
        if (r43 != 0) goto L18;
        return true;
    L18:
        return false;
    L21:
        Object r44 = r23.invoke(r42, new Object[0]);     // Catch: Exception -> L12
        I.g(r44);     // Catch: Exception -> L12
        r43 = ((Integer) r44).intValue();     // Catch: Exception -> L12
    L12:
        e = move-exception;
        Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
        goto L14
    L19:
        Object r24 = r22.invoke(r42, new Object[0]);     // Catch: Exception -> L6
        I.g(r24);     // Catch: Exception -> L6
        return ((Boolean) r24).booleanValue();
    L6:
        e = move-exception;
        Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e);
        goto L8
    }
}
