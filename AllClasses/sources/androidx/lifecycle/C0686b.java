package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0686b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9384a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f9385b;

    public C0686b(HashMap r52) {
        this.f9385b = r52;
        this.f9384a = new HashMap();
        Iterator r53 = r52.entrySet().iterator();
    L4:
        if (r53.hasNext() == false) goto L9;
        Map.Entry r02 = (Map.Entry) r53.next();
        EnumC0698n r12 = (EnumC0698n) r02.getValue();
        List r22 = (List) this.f9384a.get(r12);
        if (r22 != null) goto L8;
        r22 = new ArrayList();
        this.f9384a.put(r12, r22);
    L8:
        r22.add((C0687c) r02.getKey());
        goto L4
    }

    public static void a(List r6, InterfaceC0703t r7, EnumC0698n r8, InterfaceC0702s r9) {
        if (r6 == null) goto L25;
        int r32 = r6.size() - 1;
    L5:
        if (r32 < 0) goto L33;
        C0687c r42 = (C0687c) r6.get(r32);
        r42.getClass();
        int r52 = r42.f9386a;     // Catch: IllegalAccessException -> L14 InvocationTargetException -> L16
        Method r43 = r42.f9387b;
        if (r52 == 0) goto L19;
        if (r52 == 1) goto L18;
        if (r52 != 2) goto L20;
        r43.invoke(r9, new Object[]{r7, r8});     // Catch: IllegalAccessException -> L14 InvocationTargetException -> L16
    L20:
        r32 = r32 - 1;
        goto L5
    L18:
        r43.invoke(r9, new Object[]{r7});     // Catch: IllegalAccessException -> L14 InvocationTargetException -> L16
        goto L20
    L19:
        r43.invoke(r9, new Object[0]);     // Catch: IllegalAccessException -> L14 InvocationTargetException -> L16
        goto L20
    L14:
        e = move-exception;
        throw new RuntimeException(e);
    L16:
        e = move-exception;
        throw new RuntimeException("Failed to call observer method", e.getCause());
    L33:
        return;
    }
}
