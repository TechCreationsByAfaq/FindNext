package com.google.android.gms.common.internal;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public final String f10369a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10370b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10371c;

    public S(String r12, String r22, boolean r32) {
        I.e(r12);
        this.f10369a = r12;
        I.e(r22);
        this.f10370b = r22;
        this.f10371c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof S) == true) goto L8;
        return false;
    L8:
        S r53 = (S) r52;
        String r12 = r53.f10369a;
        if (I.j(this.f10369a, r12) == true) goto L11;
    L17:
        return false;
    L11:
        if (I.j(this.f10370b, r53.f10370b) == false) goto L17;
        if (I.j(null, null) == false) goto L17;
        if (this.f10371c != r53.f10371c) goto L17;
        return true;
    }

    public final int hashCode() {
        Boolean r12 = Boolean.valueOf(this.f10371c);
        return Arrays.hashCode(new Object[]{this.f10369a, this.f10370b, null, 4225, r12});
    }

    public final String toString() {
        String r02 = this.f10369a;
        if (r02 == null) goto L5;
        return r02;
    L5:
        I.g(null);
        throw null;
    }
}
