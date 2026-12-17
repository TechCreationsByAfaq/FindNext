package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class o0 extends M1.l implements InterfaceC0854n {

    /* renamed from: V, reason: collision with root package name */
    public static final WeakHashMap f10292V = null;

    /* renamed from: U, reason: collision with root package name */
    public final B.K f10293U;

    static {
        f10292V = new WeakHashMap();
    }

    public o0() {
        this.f10293U = new B.K(5, (byte) 0);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0854n
    public final void c(String r22, AbstractC0853m r32) {
        this.f10293U.k(r22, r32);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0854n
    public final AbstractC0853m e(Class r22, String r32) {
        return (AbstractC0853m) r22.cast(((Map) this.f10293U.f295c).get(r32));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0854n
    public final Activity f() {
        M1.o r02 = this.f3980x;
        if (r02 != null) goto L6;
        return null;
    L6:
        return r02.f3987w;
    }

    @Override // M1.l
    public final void j(String r32, FileDescriptor r42, PrintWriter r52, String[] r6) {
        super.j(r32, r42, r52, r6);
        Iterator r02 = ((Map) this.f10293U.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).dump(r32, r42, r52, r6);
        goto L4
    }

    @Override // M1.l
    public final void o(int r32, int r42, Intent r52) {
        super.o(r32, r42, r52);
        Iterator r02 = ((Map) this.f10293U.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onActivityResult(r32, r42, r52);
        goto L4
    }

    @Override // M1.l
    public final void q(Bundle r22) {
        super.q(r22);
        this.f10293U.l(r22);
    }

    @Override // M1.l
    public final void r() {
        this.f3953H = true;
        B.K r12 = this.f10293U;
        r12.f294b = 5;
        Iterator r02 = ((Map) r12.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onDestroy();
        goto L4
    }

    @Override // M1.l
    public final void v() {
        this.f3953H = true;
        B.K r12 = this.f10293U;
        r12.f294b = 3;
        Iterator r02 = ((Map) r12.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onResume();
        goto L4
    }

    @Override // M1.l
    public final void w(Bundle r22) {
        this.f10293U.m(r22);
    }

    @Override // M1.l
    public final void x() {
        this.f3953H = true;
        B.K r12 = this.f10293U;
        r12.f294b = 2;
        Iterator r02 = ((Map) r12.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onStart();
        goto L4
    }

    @Override // M1.l
    public final void y() {
        this.f3953H = true;
        B.K r12 = this.f10293U;
        r12.f294b = 4;
        Iterator r02 = ((Map) r12.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onStop();
        goto L4
    }
}
