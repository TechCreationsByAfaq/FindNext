package com.google.firebase.concurrent;

import M3.h;
import com.google.firebase.components.ComponentRegistrar;
import g3.InterfaceC1129a;
import g3.InterfaceC1130b;
import g3.InterfaceC1131c;
import g3.d;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import k3.b;
import k3.m;
import k3.o;
import k3.r;
import v0.c;

/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a, reason: collision with root package name */
    public static final m f10677a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final m f10678b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final m f10679c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final m f10680d = null;

    static {
        f10677a = new m(new h(3));
        f10678b = new m(new h(4));
        f10679c = new m(new h(5));
        f10680d = new m(new h(6));
    }

    public ExecutorsRegistrar() {
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        r r52 = new r(InterfaceC1129a.class, ScheduledExecutorService.class);
        r[] r6 = {new r(InterfaceC1129a.class, ExecutorService.class), new r(InterfaceC1129a.class, Executor.class)};
        HashSet r8 = new HashSet();
        HashSet r10 = new HashSet();
        HashSet r19 = new HashSet();
        r8.add(r52);
        int r53 = r6.length;
        int r12 = 0;
    L4:
        if (r12 >= r53) goto L6;
        c.u(r6[r12], "Null interface");
        r12 = r12 + 1;
        goto L4
    L6:
        Collections.addAll(r8, r6);
        b r62 = new b(null, new HashSet(r8), new HashSet(r10), 0, 0, new o(1), r19);
        r r54 = new r(InterfaceC1130b.class, ScheduledExecutorService.class);
        r[] r82 = {new r(InterfaceC1130b.class, ExecutorService.class), new r(InterfaceC1130b.class, Executor.class)};
        HashSet r122 = new HashSet();
        HashSet r13 = new HashSet();
        HashSet r21 = new HashSet();
        r122.add(r54);
        int r55 = r82.length;
        int r14 = 0;
    L7:
        if (r14 >= r55) goto L9;
        c.u(r82[r14], "Null interface");
        r14 = r14 + 1;
        goto L7
    L9:
        Collections.addAll(r122, r82);
        b r83 = new b(null, new HashSet(r122), new HashSet(r13), 0, 0, new o(2), r21);
        r r56 = new r(InterfaceC1131c.class, ScheduledExecutorService.class);
        r[] r123 = {new r(InterfaceC1131c.class, ExecutorService.class), new r(InterfaceC1131c.class, Executor.class)};
        HashSet r7 = new HashSet();
        HashSet r9 = new HashSet();
        HashSet r20 = new HashSet();
        r7.add(r56);
        int r57 = r123.length;
        int r132 = 0;
    L10:
        if (r132 >= r57) goto L12;
        c.u(r123[r132], "Null interface");
        r132 = r132 + 1;
        goto L10
    L12:
        Collections.addAll(r7, r123);
        b r124 = new b(null, new HashSet(r7), new HashSet(r9), 0, 0, new o(3), r20);
        r r58 = new r(d.class, Executor.class);
        r[] r72 = new r[0];
        HashSet r92 = new HashSet();
        HashSet r11 = new HashSet();
        HashSet r202 = new HashSet();
        r92.add(r58);
        int r59 = r72.length;
        int r133 = 0;
    L13:
        if (r133 >= r59) goto L15;
        c.u(r72[r133], "Null interface");
        r133 = r133 + 1;
        goto L13
    L15:
        Collections.addAll(r92, r72);
        return Arrays.asList(new b[]{r62, r83, r124, new b(null, new HashSet(r92), new HashSet(r11), 0, 0, new o(4), r202)});
    }
}
