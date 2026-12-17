package z3;

import c3.C0803o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import y3.C1972k;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f17146a;

    /* renamed from: b, reason: collision with root package name */
    public final C0803o f17147b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f17148c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f17149d;

    public i(int r42, C0803o r52, ArrayList r6, ArrayList r7) {
        D5.b.B(!r7.isEmpty(), "Cannot create an empty mutation batch", new Object[0]);
        this.f17146a = r42;
        this.f17147b = r52;
        this.f17148c = r6;
        this.f17149d = r7;
    }

    public final f a(C1972k r7, f r8) {
        int r02 = 0;
        int r12 = 0;
    L3:
        ArrayList r22 = this.f17148c;
        int r32 = r22.size();
        C0803o r42 = this.f17147b;
        if (r12 >= r32) goto L9;
        h r23 = (h) r22.get(r12);
        if (r23.f17143a.equals(r7.f17077a) == false) goto L8;
        r8 = r23.a(r7, r8, r42);
    L8:
        r12 = r12 + 1;
    L9:
        ArrayList r13 = this.f17149d;
        if (r02 >= r13.size()) goto L15;
        h r14 = (h) r13.get(r02);
        if (r14.f17143a.equals(r7.f17077a) == false) goto L14;
        r8 = r14.a(r7, r8, r42);
    L14:
        r02 = r02 + 1;
        goto L9
    L15:
        return r8;
    }

    public final HashSet b() {
        HashSet r02 = new HashSet();
        Iterator r12 = this.f17149d.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        r02.add(((h) r12.next()).f17143a);
        goto L4
    L6:
        return r02;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L21:
        return false;
    L8:
        if (i.class != r52.getClass()) goto L21;
        i r53 = (i) r52;
        if (this.f17146a != r53.f17146a) goto L20;
        if (this.f17147b.equals(r53.f17147b) == false) goto L20;
        if (this.f17148c.equals(r53.f17148c) == false) goto L20;
        if (this.f17149d.equals(r53.f17149d) == false) goto L20;
        return true;
    L20:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f17146a * 31;
        int r12 = (this.f17147b.hashCode() + r02) * 31;
        int r03 = (this.f17148c.hashCode() + r12) * 31;
        return this.f17149d.hashCode() + r03;
    }

    public final String toString() {
        return "MutationBatch(batchId=" + this.f17146a + ", localWriteTime=" + this.f17147b + ", baseMutations=" + this.f17148c + ", mutations=" + this.f17149d + ')';
    }
}
