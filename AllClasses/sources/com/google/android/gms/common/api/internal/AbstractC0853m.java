package com.google.android.gms.common.api.internal;

import M1.C0334a;
import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.common.api.internal.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0853m {
    protected final InterfaceC0854n mLifecycleFragment;

    public AbstractC0853m(InterfaceC0854n r12) {
        this.mLifecycleFragment = r12;
    }

    public static InterfaceC0854n getFragment(Activity r12) {
        return getFragment(new C0852l(r12));
    }

    public void dump(String r12, FileDescriptor r22, PrintWriter r32, String[] r42) {
    }

    public Activity getActivity() {
        Activity r02 = this.mLifecycleFragment.f();
        com.google.android.gms.common.internal.I.g(r02);
        return r02;
    }

    public void onActivityResult(int r12, int r22, Intent r32) {
    }

    public void onCreate(Bundle r12) {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle r12) {
    }

    public void onStart() {
    }

    public abstract void onStop();

    public static InterfaceC0854n getFragment(C0852l r52) {
        Activity r53 = r52.f10283a;
        if ((r53 instanceof M1.p) == false) goto L20;
        M1.p r54 = (M1.p) r53;
        WeakHashMap r02 = o0.f10292V;
        M1.z r12 = r54.j();
        WeakHashMap r22 = o0.f10292V;
        WeakReference r32 = (WeakReference) r22.get(r54);
        if (r32 == null) goto L39;
        o0 r33 = (o0) r32.get();
        if (r33 == null) goto L39;
    L15:
        return r33;
    L39:
        r33 = (o0) r12.v("SLifecycleFragmentImpl");     // Catch: ClassCastException -> L16
        if (r33 != null) goto L12;
    L13:
        r33 = new o0();
        C0334a r42 = new C0334a(r12);
        r42.e(0, r33, "SLifecycleFragmentImpl");
        r42.d(true);
    L14:
        r22.put(r54, new WeakReference(r33));
        goto L15
    L12:
        if (r33.f3973q == false) goto L14;
    L16:
        e = move-exception;
        throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
    L20:
        if ((r53 instanceof Activity) == false) goto L36;
        WeakHashMap r13 = n0.f10288b;
        WeakReference r23 = (WeakReference) r13.get(r53);
        if (r23 == null) goto L37;
        n0 r24 = (n0) r23.get();
        if (r24 == null) goto L37;
    L31:
        return r24;
    L37:
        r24 = (n0) r53.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");     // Catch: ClassCastException -> L32
        if (r24 != null) goto L28;
    L29:
        r24 = new n0();
        r53.getFragmentManager().beginTransaction().add(r24, "LifecycleFragmentImpl").commitAllowingStateLoss();
    L30:
        r13.put(r53, new WeakReference(r24));
        goto L31
    L28:
        if (r24.isRemoving() == false) goto L30;
    L32:
        e = move-exception;
        throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
    L36:
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public static InterfaceC0854n getFragment(ContextWrapper r02) {
        throw new UnsupportedOperationException();
    }
}
