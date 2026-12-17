package U;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.l;
import p5.AbstractC1544j;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class d implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f6954a;

    /* renamed from: b, reason: collision with root package name */
    public a f6955b;

    /* renamed from: c, reason: collision with root package name */
    public int f6956c;

    public d(Object[] r12) {
        this.f6954a = r12;
        this.f6956c = 0;
    }

    public final void a(int r42, Object r52) {
        j(this.f6956c + 1);
        Object[] r02 = this.f6954a;
        int r12 = this.f6956c;
        if (r42 == r12) goto L5;
        AbstractC1544j.Y(r02, r42 + 1, r02, r42, r12);
    L5:
        r02[r42] = r52;
        this.f6956c++;
    }

    public final void b(Object r32) {
        j(this.f6956c + 1);
        Object[] r02 = this.f6954a;
        int r12 = this.f6956c;
        r02[r12] = r32;
        this.f6956c = r12 + 1;
    }

    public final void c(int r52, d r6) {
        if (r6.l() == false) goto L5;
        return;
    L5:
        j(this.f6956c + r6.f6956c);
        Object[] r02 = this.f6954a;
        int r12 = this.f6956c;
        if (r52 == r12) goto L8;
        AbstractC1544j.Y(r02, r6.f6956c + r52, r02, r52, r12);
    L8:
        AbstractC1544j.Y(r6.f6954a, r52, r02, 0, r6.f6956c);
        this.f6956c += r6.f6956c;
    }

    public final void d(int r6, List r7) {
        if (r7.isEmpty() == false) goto L5;
        return;
    L5:
        int r02 = this.f6956c;
        j(r7.size() + r02);
        Object[] r03 = this.f6954a;
        if (r6 == this.f6956c) goto L8;
        AbstractC1544j.Y(r03, r7.size() + r6, r03, r6, this.f6956c);
    L8:
        int r12 = r7.size();
        int r22 = 0;
    L9:
        if (r22 >= r12) goto L11;
        r03[r6 + r22] = r7.get(r22);
        r22 = r22 + 1;
        goto L9
    L11:
        int r62 = this.f6956c;
        this.f6956c = r7.size() + r62;
    }

    public final boolean e(int r6, Collection r7) {
        int r12 = 0;
        if (r7.isEmpty() == false) goto L5;
        return false;
    L5:
        int r02 = this.f6956c;
        j(r7.size() + r02);
        Object[] r03 = this.f6954a;
        if (r6 == this.f6956c) goto L8;
        AbstractC1544j.Y(r03, r7.size() + r6, r03, r6, this.f6956c);
    L8:
        Iterator r22 = r7.iterator();
    L10:
        if (r22.hasNext() == false) goto L16;
        Object r32 = r22.next();
        int r42 = r12 + 1;
        if (r12 < 0) goto L14;
        r03[r12 + r6] = r32;
        r12 = r42;
        goto L10
    L14:
        AbstractC1546l.h0();
        throw null;
    L16:
        int r62 = this.f6956c;
        this.f6956c = r7.size() + r62;
        return true;
    }

    public final List g() {
        a r02 = this.f6955b;
        if (r02 != null) goto L6;
        a r03 = new a(this);
        this.f6955b = r03;
        return r03;
    L6:
        return r02;
    }

    public final void h() {
        Object[] r02 = this.f6954a;
        int r12 = this.f6956c;
    L3:
        r12 = r12 - 1;
        if ((-1) >= r12) goto L6;
        r02[r12] = null;
        goto L3
    L6:
        this.f6956c = 0;
    }

    public final boolean i(Object r6) {
        int r02 = this.f6956c - 1;
        if (r02 < 0) goto L10;
        int r32 = 0;
    L6:
        if (l.c(this.f6954a[r32], r6) == true) goto L7;
        if (r32 == r02) goto L10;
        r32 = r32 + 1;
        goto L6
    L7:
        return true;
    L10:
        return false;
    }

    public final void j(int r32) {
        Object[] r02 = this.f6954a;
        if (r02.length >= r32) goto L6;
        Object[] r33 = Arrays.copyOf(r02, Math.max(r32, r02.length * 2));
        l.f(r33, "copyOf(this, newSize)");
        this.f6954a = r33;
        return;
    }

    public final int k(Object r52) {
        int r02 = this.f6956c;
        if (r02 <= 0) goto L10;
        Object[] r12 = this.f6954a;
        int r22 = 0;
    L6:
        if (l.c(r52, r12[r22]) == true) goto L7;
        r22 = r22 + 1;
        if (r22 < r02) goto L6;
        return -1;
    L7:
        return r22;
    L10:
        return -1;
    }

    public final boolean l() {
        if (this.f6956c != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean m() {
        if (this.f6956c == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean n(Object r12) {
        int r13 = k(r12);
        if (r13 < 0) goto L6;
        o(r13);
        return true;
    L6:
        return false;
    }

    public final Object o(int r52) {
        Object[] r02 = this.f6954a;
        Object r12 = r02[r52];
        int r22 = this.f6956c;
        if (r52 == (r22 - 1)) goto L5;
        AbstractC1544j.Y(r02, r52, r02, r52 + 1, r22);
    L5:
        int r53 = this.f6956c - 1;
        this.f6956c = r53;
        r02[r53] = null;
        return r12;
    }

    public final void p(int r42, int r52) {
        if (r52 <= r42) goto L15;
        int r02 = this.f6956c;
        if (r52 >= r02) goto L6;
        Object[] r12 = this.f6954a;
        AbstractC1544j.Y(r12, r42, r12, r52, r02);
    L6:
        int r03 = this.f6956c;
        int r43 = r03 - (r52 - r42);
        int r04 = r03 - 1;
        if (r43 > r04) goto L12;
        int r53 = r43;
    L9:
        this.f6954a[r53] = null;
        if (r53 == r04) goto L12;
        r53 = r53 + 1;
    L12:
        this.f6956c = r43;
        return;
    }

    public final void q(Comparator r42) {
        Arrays.sort(this.f6954a, 0, this.f6956c, r42);
    }
}
