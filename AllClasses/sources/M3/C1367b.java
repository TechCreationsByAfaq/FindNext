package m3;

import B3.C0092q;
import C3.t;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import y3.C1969h;

/* renamed from: m3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1367b extends AbstractC1368c {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f13411a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f13412b;

    /* renamed from: c, reason: collision with root package name */
    public final Comparator f13413c;

    public C1367b() {
        t r02 = C1969h.f17070b;
        this.f13411a = new Object[0];
        this.f13412b = new Object[0];
        this.f13413c = r02;
    }

    @Override // m3.AbstractC1368c
    public final boolean a(Object r22) {
        if (n(r22) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // m3.AbstractC1368c
    public final Object c(C1969h r22) {
        int r23 = n(r22);
        if (r23 != (-1)) goto L7;
        return null;
    L7:
        return this.f13412b[r23];
    }

    @Override // m3.AbstractC1368c
    public final Comparator d() {
        return this.f13413c;
    }

    @Override // m3.AbstractC1368c
    public final Object e() {
        Object[] r02 = this.f13411a;
        if (r02.length > 0) goto L7;
        return null;
    L7:
        return r02[r02.length - 1];
    }

    @Override // m3.AbstractC1368c
    public final Object i() {
        Object[] r02 = this.f13411a;
        if (r02.length > 0) goto L7;
        return null;
    L7:
        return r02[0];
    }

    @Override // m3.AbstractC1368c
    public final boolean isEmpty() {
        if (this.f13411a.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1366a(this, 0);
    }

    @Override // m3.AbstractC1368c
    public final AbstractC1368c k(Object r8, Object r9) {
        int r02 = n(r8);
        Comparator r12 = this.f13413c;
        Object[] r22 = this.f13412b;
        Object[] r32 = this.f13411a;
        int r42 = 0;
        if (r02 == (-1)) goto L12;
        if (r32[r02] == r8) goto L7;
    L9:
        int r52 = r32.length;
        Object[] r6 = new Object[r52];
        System.arraycopy(r32, 0, r6, 0, r52);
        r6[r02] = r8;
        int r82 = r22.length;
        Object[] r33 = new Object[r82];
        System.arraycopy(r22, 0, r33, 0, r82);
        r33[r02] = r9;
        return new C1367b(r12, r6, r33);
    L7:
        if (r22[r02] != r9) goto L9;
        return this;
    L12:
        if (r32.length <= 25) goto L19;
        HashMap r03 = new HashMap(r32.length + 1);
    L15:
        if (r42 >= r32.length) goto L17;
        r03.put(r32[r42], r22[r42]);
        r42 = r42 + 1;
        goto L15
    L17:
        r03.put(r8, r9);
        return C0092q.w(new ArrayList(r03.keySet()), r03, r12);
    L19:
        int r04 = 0;
    L21:
        if (r04 >= r32.length) goto L25;
        if (r12.compare(r32[r04], r8) >= 0) goto L25;
        r04 = r04 + 1;
    L25:
        Object[] r62 = new Object[r32.length + 1];
        System.arraycopy(r32, 0, r62, 0, r04);
        r62[r04] = r8;
        int r83 = r04 + 1;
        System.arraycopy(r32, r04, r62, r83, (r5 - r04) - 1);
        Object[] r53 = new Object[r22.length + 1];
        System.arraycopy(r22, 0, r53, 0, r04);
        r53[r04] = r9;
        System.arraycopy(r22, r04, r53, r83, (r3 - r04) - 1);
        return new C1367b(r12, r62, r53);
    }

    @Override // m3.AbstractC1368c
    public final Iterator l(Object r42) {
        int r02 = 0;
    L3:
        Object[] r12 = this.f13411a;
        if (r02 >= r12.length) goto L9;
        if (this.f13413c.compare(r12[r02], r42) >= 0) goto L9;
        r02 = r02 + 1;
    L9:
        return new C1366a(this, r02);
    }

    @Override // m3.AbstractC1368c
    public final AbstractC1368c m(Object r7) {
        int r72 = n(r7);
        if (r72 != (-1)) goto L5;
        return this;
    L5:
        Object[] r02 = this.f13411a;
        int r12 = r02.length - 1;
        Object[] r22 = new Object[r12];
        System.arraycopy(r02, 0, r22, 0, r72);
        int r42 = r72 + 1;
        System.arraycopy(r02, r42, r22, r72, r12 - r72);
        Object[] r03 = this.f13412b;
        int r13 = r03.length - 1;
        Object[] r52 = new Object[r13];
        System.arraycopy(r03, 0, r52, 0, r72);
        System.arraycopy(r03, r42, r52, r72, r13 - r72);
        return new C1367b(this.f13413c, r22, r52);
    }

    public final int n(Object r7) {
        Object[] r02 = this.f13411a;
        int r12 = r02.length;
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r22 >= r12) goto L8;
        if (this.f13413c.compare(r7, r02[r22]) == 0) goto L6;
        r32 = r32 + 1;
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L8:
        return -1;
    }

    @Override // m3.AbstractC1368c
    public final int size() {
        return this.f13411a.length;
    }

    public C1367b(Comparator r12, Object[] r22, Object[] r32) {
        this.f13411a = r22;
        this.f13412b = r32;
        this.f13413c = r12;
    }
}
