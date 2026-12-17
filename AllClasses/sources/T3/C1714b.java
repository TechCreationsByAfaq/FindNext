package t3;

import a2.W;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.List;
import java.util.concurrent.Executor;
import l0.C1278f;
import u.AbstractC1756i;
import v3.C1826b;
import y3.C1969h;
import y3.C1974m;

/* renamed from: t3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1714b {

    /* renamed from: a, reason: collision with root package name */
    public final v3.u f15538a;

    /* renamed from: b, reason: collision with root package name */
    public final FirebaseFirestore f15539b;

    public C1714b(C1974m r32, FirebaseFirestore r42) {
        this.f15538a = v3.u.a(r32);
        r42.getClass();
        this.f15539b = r42;
        if ((r32.f17066a.size() % 2) != 1) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Invalid collection reference. Collection references must have an odd number of segments, but " + r32.c() + " has " + r32.f17066a.size());
    }

    public final C1717e a(int r7, InterfaceC1720h r8) {
        Executor r02 = C3.p.f945a;
        T3.A.p(r02, "Provided executor must not be null.");
        if (r7 == 0) goto L15;
        v3.g r12 = new v3.g();
        boolean r32 = true;
        if (r7 != 2) goto L7;
        boolean r52 = true;
    L8:
        r12.f16192a = r52;
        if (r7 == 2) goto L12;
        r32 = false;
    L12:
        r12.f16193b = r32;
        r12.f16194c = false;
        return b(r02, r12, r8);
    L7:
        r52 = false;
        goto L8
    L15:
        throw new NullPointerException(String.valueOf("Provided MetadataChanges value must not be null."));
    }

    public final C1717e b(Executor r42, v3.g r52, InterfaceC1720h r6) {
        v3.u r02 = this.f15538a;
        if (AbstractC1756i.c(1, 2) == true) goto L5;
    L9:
        C1826b r62 = new C1826b(r42, new W(3, this, r6));
        C1278f r43 = this.f15539b.f10688i;
        monitor-enter(r43);
        r43.m();     // Catch: Throwable -> L14
        v3.o r03 = (v3.o) r43.f13046b;     // Catch: Throwable -> L14
        C1717e r12 = new C1717e(r62, r03, r03.b(this.f15538a, r52, r62), 1);     // Catch: Throwable -> L14
        monitor-exit(r43);
        return r12;
    L14:
        th = move-exception;
        throw th;
    L5:
        if (r02.f16240a.isEmpty() == false) goto L9;
        throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
    }

    public final C1718f c(String r52) {
        T3.A.p(r52, "Provided document path must not be null.");
        v3.u r02 = this.f15538a;
        C1974m r53 = (C1974m) r02.f16244e.b(C1974m.k(r52));
        List r03 = r53.f17066a;
        if ((r03.size() % 2) != 0) goto L7;
        return new C1718f(new C1969h(r53), this.f15539b);
    L7:
        throw new IllegalArgumentException("Invalid document reference. Document references must have an even number of segments, but " + r53.c() + " has " + r03.size());
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1714b) == true) goto L8;
        return false;
    L8:
        C1714b r53 = (C1714b) r52;
        v3.u r12 = r53.f15538a;
        if (this.f15538a.equals(r12) == false) goto L14;
        if (this.f15539b.equals(r53.f15539b) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f15538a.hashCode() * 31;
        return this.f15539b.hashCode() + r02;
    }
}
