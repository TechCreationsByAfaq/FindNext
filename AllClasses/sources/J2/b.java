package J2;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.common.zzb;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class b extends zzb implements a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3111a;

    public b(Object r22) {
        super("com.google.android.gms.dynamic.IObjectWrapper");
        this.f3111a = r22;
    }

    public static a b(IBinder r32) {
        if (r32 != null) goto L5;
        return null;
    L5:
        IInterface r12 = r32.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        if ((r12 instanceof a) == false) goto L10;
        return (a) r12;
    L10:
        return new c(r32, "com.google.android.gms.dynamic.IObjectWrapper");
    }

    public static Object c(a r7) {
        if ((r7 instanceof b) == true) goto L5;
        IBinder r72 = r7.asBinder();
        Field[] r02 = r72.getClass().getDeclaredFields();
        int r12 = r02.length;
        int r22 = 0;
        Field r42 = null;
        int r32 = 0;
    L7:
        if (r22 >= r12) goto L13;
        Field r52 = r02[r22];
        if (r52.isSynthetic() == true) goto L11;
        r32 = r32 + 1;
        r42 = r52;
    L11:
        r22 = r22 + 1;
        goto L7
    L13:
        if (r32 != 1) goto L27;
        I.g(r42);
        if (r42.isAccessible() == true) goto L26;
        r42.setAccessible(true);
        return r42.get(r72);
    L19:
        e = move-exception;
        throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
    L22:
        e = move-exception;
        throw new IllegalArgumentException("Binder object is null.", e);
    L26:
        throw new IllegalArgumentException("IObjectWrapper declared field not private!");
    L27:
        int r03 = r02.length;
        StringBuilder r23 = new StringBuilder(String.valueOf(r03).length() + 53);
        r23.append("Unexpected number of IObjectWrapper declared fields: ");
        r23.append(r03);
        throw new IllegalArgumentException(r23.toString());
    L5:
        return ((b) r7).f3111a;
    }
}
