package e2;

import B.O;
import B3.RunnableC0078c;
import android.content.Context;
import b2.C0729b;
import b2.EnumC0731d;
import c2.C0786a;
import i2.InterfaceC1199b;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import m2.InterfaceC1365a;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static volatile C1012c f11216e;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1365a f11217a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1365a f11218b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1199b f11219c;

    /* renamed from: d, reason: collision with root package name */
    public final j2.h f11220d;

    public i(InterfaceC1365a r12, InterfaceC1365a r22, InterfaceC1199b r32, j2.h r42, j2.i r52) {
        this.f11217a = r12;
        this.f11218b = r22;
        this.f11219c = r32;
        this.f11220d = r42;
        r52.getClass();
        RunnableC0078c r13 = new RunnableC0078c(r52, 23);
        r52.f12719a.execute(r13);
    }

    public static i a() {
        C1012c r02 = f11216e;
        if (r02 == null) goto L7;
        return (i) r02.f11206e.get();
    L7:
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context r22) {
        if (f11216e == null) goto L5;
        return;
    L5:
        monitor-enter(i.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f11216e != null) goto L11;
        com.google.android.gms.common.h r12 = new com.google.android.gms.common.h();     // Catch: Throwable -> L9
        r22.getClass();     // Catch: Throwable -> L9
        r12.f10326a = r22;     // Catch: Throwable -> L9
        f11216e = r12.a();     // Catch: Throwable -> L9
    L11:
        monitor-exit(i.class);     // Catch: Throwable -> L9
    }

    public final O c(C0786a r7) {
        if ((r7 instanceof InterfaceC1013d) == false) goto L5;
        r7.getClass();
        Set r12 = Collections.unmodifiableSet(C0786a.f9816d);
    L6:
        EnumC0731d r22 = EnumC0731d.f9535a;
        r7.getClass();
        String r32 = "";
        String r42 = r7.f9818a;
        String r72 = r7.f9819b;
        if (r72 != null) goto L10;
        if (r42 != null) goto L10;
        byte[] r73 = null;
    L15:
        return new O(r12, new C1011b("cct", r73, r22), this, 19);
    L10:
        if (r72 == null) goto L13;
        r32 = r72;
    L13:
        r73 = ("1$" + r42 + "\\" + r32).getBytes(Charset.forName("UTF-8"));
        goto L15
    L5:
        r12 = Collections.singleton(new C0729b("proto"));
        goto L6
    }
}
