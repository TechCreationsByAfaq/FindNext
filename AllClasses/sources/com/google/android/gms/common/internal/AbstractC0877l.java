package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.InterfaceC0848h;
import com.google.android.gms.common.api.internal.InterfaceC0858s;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.common.internal.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0877l extends AbstractC0871f implements com.google.android.gms.common.api.g {
    private static volatile Executor zaa;
    private final C0874i zab;
    private final Set zac;
    private final Account zad;

    public AbstractC0877l(Context r12, Looper r13, int r14, C0874i r15, InterfaceC0848h r16, InterfaceC0858s r17) {
        Object r18 = AbstractC0878m.f10421a;
        monitor-enter(r18);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (AbstractC0878m.f10422b != null) goto L9;
        AbstractC0878m.f10422b = new V(r12.getApplicationContext(), r12.getMainLooper());     // Catch: Throwable -> L7
    L9:
        monitor-exit(r18);     // Catch: Throwable -> L7
        V r42 = AbstractC0878m.f10422b;
        GoogleApiAvailability r52 = GoogleApiAvailability.getInstance();
        I.g(r16);
        I.g(r17);
        super(r12, r13, r42, r52, r14, new C0885u(r16), new C0885u(r17), r15.f10397e);
        this.zab = r15;
        this.zad = null;
        Set<Scope> r02 = r15.f10394b;
        Set<Scope> r19 = validateScopes(r02);
        Iterator<Scope> r22 = r19.iterator();
    L12:
        if (r22.hasNext() == false) goto L18;
        if (r02.contains(r22.next()) == true) goto L12;
        throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
    L18:
        this.zac = r19;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Account getAccount() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public Executor getBindServiceExecutor() {
        return null;
    }

    public final C0874i getClientSettings() {
        return this.zab;
    }

    public com.google.android.gms.common.c[] getRequiredFeatures() {
        return new com.google.android.gms.common.c[0];
    }

    @Override // com.google.android.gms.common.internal.AbstractC0871f
    public final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // com.google.android.gms.common.api.g
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        if (requiresSignIn() == false) goto L6;
        return this.zac;
    L6:
        return Collections.emptySet();
    }

    public Set<Scope> validateScopes(Set<Scope> r12) {
        return r12;
    }
}
