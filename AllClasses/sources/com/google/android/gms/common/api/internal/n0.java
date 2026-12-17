package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class n0 extends Fragment implements InterfaceC0854n {

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f10288b = null;

    /* renamed from: a, reason: collision with root package name */
    public final B.K f10289a;

    static {
        f10288b = new WeakHashMap();
    }

    public n0() {
        this.f10289a = new B.K(5, (byte) 0);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0854n
    public final void c(String r22, AbstractC0853m r32) {
        this.f10289a.k(r22, r32);
    }

    @Override // android.app.Fragment
    public final void dump(String r32, FileDescriptor r42, PrintWriter r52, String[] r6) {
        super.dump(r32, r42, r52, r6);
        Iterator r02 = ((Map) this.f10289a.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).dump(r32, r42, r52, r6);
        goto L4
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0854n
    public final AbstractC0853m e(Class r22, String r32) {
        return (AbstractC0853m) r22.cast(((Map) this.f10289a.f295c).get(r32));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0854n
    public final Activity f() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int r32, int r42, Intent r52) {
        super.onActivityResult(r32, r42, r52);
        Iterator r02 = ((Map) this.f10289a.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onActivityResult(r32, r42, r52);
        goto L4
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle r22) {
        super.onCreate(r22);
        this.f10289a.l(r22);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        B.K r12 = this.f10289a;
        r12.f294b = 5;
        Iterator r02 = ((Map) r12.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onDestroy();
        goto L4
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        B.K r12 = this.f10289a;
        r12.f294b = 3;
        Iterator r02 = ((Map) r12.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onResume();
        goto L4
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle r22) {
        super.onSaveInstanceState(r22);
        this.f10289a.m(r22);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        B.K r12 = this.f10289a;
        r12.f294b = 2;
        Iterator r02 = ((Map) r12.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onStart();
        goto L4
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        B.K r12 = this.f10289a;
        r12.f294b = 4;
        Iterator r02 = ((Map) r12.f295c).values().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((AbstractC0853m) r02.next()).onStop();
        goto L4
    }
}
