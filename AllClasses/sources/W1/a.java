package W1;

import I0.f;
import a.AbstractC0552a;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.neartrack.familygps.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile a f7173d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f7174e = null;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7175a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f7176b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f7177c;

    static {
        f7174e = new Object();
    }

    public a(Context r12) {
        this.f7177c = r12.getApplicationContext();
        this.f7176b = new HashSet();
        this.f7175a = new HashMap();
    }

    public static a c(Context r22) {
        if (f7173d != null) goto L16;
        Object r02 = f7174e;
        monitor-enter(r02);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f7173d != null) goto L11;
        f7173d = new a(r22);     // Catch: Throwable -> L9
    L11:
        monitor-exit(r02);     // Catch: Throwable -> L9
    L16:
        return f7173d;
    }

    public final void a(Bundle r7) {
        String r02 = this.f7177c.getString(R.string.androidx_startup);
        if (r7 != null) goto L23;
        return;
    L23:
        HashSet r12 = new HashSet();     // Catch: ClassNotFoundException -> L13
        Iterator<String> r22 = r7.keySet().iterator();     // Catch: ClassNotFoundException -> L13
    L5:
        boolean r32 = r22.hasNext();     // Catch: ClassNotFoundException -> L13
        HashSet r42 = this.f7176b;
        if (r32 == false) goto L15;
        String r33 = r22.next();     // Catch: ClassNotFoundException -> L13
        if (r02.equals(r7.getString(r33, null)) == false) goto L5;
        Class<?> r34 = Class.forName(r33);     // Catch: ClassNotFoundException -> L13
        if (b.class.isAssignableFrom(r34) == false) goto L5;
        r42.add(r34);     // Catch: ClassNotFoundException -> L13
        goto L5
    L15:
        Iterator r72 = r42.iterator();     // Catch: ClassNotFoundException -> L13
    L16:
        if (r72.hasNext() == false) goto L33;
        b((Class) r72.next(), r12);     // Catch: ClassNotFoundException -> L13
        goto L16
    L33:
        return;
    L13:
        e = move-exception;
        throw new f(e);
    }

    public final Object b(Class r6, HashSet r7) {
        if (AbstractC0552a.M() == false) goto L8;
        Trace.beginSection(r6.getSimpleName());     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        Trace.endSection();
        throw th;
    L8:
        if (r7.contains(r6) == true) goto L32;
        HashMap r02 = this.f7175a;
        if (r02.containsKey(r6) == true) goto L28;
        r7.add(r6);     // Catch: Throwable -> L5
        b r12 = (b) r6.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L22
        List r22 = r12.dependencies();     // Catch: Throwable -> L22
        if (r22.isEmpty() == true) goto L24;
        Iterator r23 = r22.iterator();     // Catch: Throwable -> L22
    L18:
        if (r23.hasNext() == false) goto L24;
        Class r32 = (Class) r23.next();     // Catch: Throwable -> L22
        if (r02.containsKey(r32) == true) goto L18;
        b(r32, r7);     // Catch: Throwable -> L22
    L24:
        Object r13 = r12.create(this.f7177c);     // Catch: Throwable -> L22
        r7.remove(r6);     // Catch: Throwable -> L22
        r02.put(r6, r13);     // Catch: Throwable -> L22
    L29:
        Trace.endSection();
        return r13;
    L22:
        th = move-exception;
        throw new f(th);     // Catch: Throwable -> L5
    L28:
        r13 = r02.get(r6);     // Catch: Throwable -> L5
        goto L29
    L32:
        throw new IllegalStateException("Cannot initialize " + r6.getName() + ". Cycle detected.");     // Catch: Throwable -> L5
    }

    public final Object d(Class r32) {
        Object r02 = f7174e;
        monitor-enter(r02);
        Object r12 = this.f7175a.get(r32);     // Catch: Throwable -> L7
        if (r12 != null) goto L9;
        r12 = b(r32, new HashSet());     // Catch: Throwable -> L7
    L9:
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r12;
    L7:
        th = move-exception;
        throw th;
    }
}
