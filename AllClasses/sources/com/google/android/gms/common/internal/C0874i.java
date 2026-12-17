package com.google.android.gms.common.internal;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.common.internal.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0874i {

    /* renamed from: a, reason: collision with root package name */
    public final Set f10393a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f10394b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f10395c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10396d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10397e;

    /* renamed from: f, reason: collision with root package name */
    public final T2.a f10398f;
    public Integer g;

    public C0874i(Set r32, String r42, String r52) {
        T2.a r02 = T2.a.f6871a;
        if (r32 != null) goto L5;
        Set r33 = Collections.emptySet();
    L6:
        this.f10393a = r33;
        Map r12 = Collections.emptyMap();
        this.f10395c = r12;
        this.f10396d = r42;
        this.f10397e = r52;
        this.f10398f = r02;
        HashSet r43 = new HashSet(r33);
        Iterator r34 = r12.values().iterator();
        if (r34.hasNext() == true) goto L11;
        this.f10394b = Collections.unmodifiableSet(r43);
        return;
    L11:
        throw S0.r.o(r34);
    L5:
        r33 = Collections.unmodifiableSet(r32);
        goto L6
    }
}
