package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Iterator;
import r.C1593b;
import r.C1596e;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1596e f10254a;

    /* renamed from: b, reason: collision with root package name */
    public final C1596e f10255b;

    /* renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f10256c;

    /* renamed from: d, reason: collision with root package name */
    public int f10257d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10258e;

    public h0(ArrayList r42) {
        this.f10255b = new C1596e(0);
        this.f10256c = new TaskCompletionSource();
        this.f10258e = false;
        this.f10254a = new C1596e(0);
        Iterator r43 = r42.iterator();
    L4:
        if (r43.hasNext() == false) goto L6;
        com.google.android.gms.common.api.q r02 = (com.google.android.gms.common.api.q) r43.next();
        this.f10254a.put(r02.getApiKey(), null);
        goto L4
    L6:
        this.f10257d = ((C1593b) this.f10254a.keySet()).f15016a.f15007c;
    }

    public final void a(C0842b r32, com.google.android.gms.common.a r42, String r52) {
        C1596e r02 = this.f10254a;
        r02.put(r32, r42);
        C1596e r12 = this.f10255b;
        r12.put(r32, r52);
        this.f10257d--;
        if (r42.b() == true) goto L6;
        this.f10258e = true;
    L6:
        if (this.f10257d != 0) goto L13;
        boolean r33 = this.f10258e;
        TaskCompletionSource r43 = this.f10256c;
        if (r33 == false) goto L11;
        r43.setException(new com.google.android.gms.common.api.k(r02));
        return;
    L11:
        r43.setResult(r12);
        return;
    }
}
