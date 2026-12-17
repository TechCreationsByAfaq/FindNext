package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.api.internal.C0842b;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import java.util.Iterator;
import r.C1592a;
import r.C1593b;
import r.C1596e;

/* loaded from: classes.dex */
public final class k extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final C1596e f10308a;

    public k(C1596e r12) {
        this.f10308a = r12;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        ArrayList r02 = new ArrayList();
        C1596e r12 = this.f10308a;
        Iterator r22 = ((C1593b) r12.keySet()).iterator();
        boolean r42 = true;
    L3:
        C1592a r52 = (C1592a) r22;
        if (r52.hasNext() == false) goto L6;
        C0842b r53 = (C0842b) r52.next();
        com.google.android.gms.common.a r6 = (com.google.android.gms.common.a) r12.get(r53);
        I.g(r6);
        r42 = r42 & (!r6.b());
        r02.add(r53.f10235b.f10169c + ": " + String.valueOf(r6));
        goto L3
    L6:
        StringBuilder r13 = new StringBuilder();
        if (r42 == false) goto L9;
        r13.append("None of the queried APIs are available. ");
    L10:
        r13.append(TextUtils.join("; ", r02));
        return r13.toString();
    L9:
        r13.append("Some of the queried APIs are unavailable. ");
        goto L10
    }
}
