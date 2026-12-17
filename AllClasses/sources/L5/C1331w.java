package l5;

import S.N;
import c5.I;
import c5.K;
import e5.C1073q1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: l5.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1331w extends K {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13249a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f13250b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13251c;

    public C1331w(ArrayList r32, AtomicInteger r42) {
        v0.c.p("empty list", !r32.isEmpty());
        this.f13249a = r32;
        v0.c.t(r42, "index");
        this.f13250b = r42;
        Iterator r33 = r32.iterator();
        int r43 = 0;
    L4:
        if (r33.hasNext() == false) goto L6;
        r43 = r43 + ((K) r33.next()).hashCode();
        goto L4
    L6:
        this.f13251c = r43;
    }

    @Override // c5.K
    public final I a(C1073q1 r42) {
        int r02 = this.f13250b.getAndIncrement() & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        ArrayList r12 = this.f13249a;
        return ((K) r12.get(r02 % r12.size())).a(r42);
    }

    public final boolean equals(Object r6) {
        if ((r6 instanceof C1331w) == true) goto L5;
        return false;
    L5:
        C1331w r62 = (C1331w) r6;
        if (r62 != this) goto L8;
        return true;
    L8:
        int r22 = r62.f13251c;
        if (this.f13251c == r22) goto L11;
        return false;
    L11:
        if (this.f13250b != r62.f13250b) goto L19;
        ArrayList r23 = this.f13249a;
        int r32 = r23.size();
        ArrayList r63 = r62.f13249a;
        if (r32 == r63.size()) goto L15;
        return false;
    L15:
        if (new HashSet(r23).containsAll(r63) == true) goto L17;
        return false;
    L17:
        return true;
    L19:
        return false;
    }

    public final int hashCode() {
        return this.f13251c;
    }

    public final String toString() {
        N r02 = new N(C1331w.class.getSimpleName());
        r02.a(this.f13249a, "subchannelPickers");
        return r02.toString();
    }
}
