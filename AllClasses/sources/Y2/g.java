package Y2;

import d4.AbstractC0984a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class g extends a implements Set {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f7461c = 0;

    /* renamed from: b, reason: collision with root package name */
    public transient e f7462b;

    public static int l(int r52) {
        int r53 = Math.max(r52, 2);
        boolean r12 = true;
        if (r53 >= 751619276) goto L10;
        int r02 = Integer.highestOneBit(r53 - 1) << 1;
    L6:
        if ((r02 * 0.7d) >= r53) goto L8;
        r02 = r02 << 1;
        goto L6
    L8:
        return r02;
    L10:
        if (r53 < 1073741824) goto L13;
        r12 = false;
    L13:
        v0.c.p("collection too large", r12);
        return 1073741824;
    }

    public static g m(int r13, Object... r14) {
        if (r13 == 0) goto L35;
        if (r13 == 1) goto L32;
        int r22 = l(r13);
        Object[] r6 = new Object[r22];
        int r7 = r22 - 1;
        int r32 = 0;
        int r52 = 0;
        int r8 = 0;
    L6:
        if (r32 >= r13) goto L19;
        Object r42 = r14[r32];
        if (r42 == null) goto L18;
        int r9 = r42.hashCode();
        int r10 = AbstractC0984a.U(r9);
    L10:
        int r11 = r10 & r7;
        Object r12 = r6[r11];
        if (r12 == null) goto L12;
        if (r12.equals(r42) == true) goto L15;
        r10 = r10 + 1;
    L15:
        r32 = r32 + 1;
        goto L6
    L12:
        r14[r8] = r42;
        r6[r11] = r42;
        r52 = r52 + r9;
        r8 = r8 + 1;
        goto L15
    L18:
        throw new NullPointerException(f5.f.q(r32, "at index "));
    L19:
        Arrays.fill(r14, r8, r13, null);
        if (r8 != 1) goto L24;
        Object r132 = r14[0];
        Objects.requireNonNull(r132);
        return new p(r132);
    L24:
        if (l(r8) < (r22 / 2)) goto L26;
        int r133 = r14.length;
        if (r8 >= ((r133 >> 1) + (r133 >> 2))) goto L31;
        r14 = Arrays.copyOf(r14, r8);
    L31:
        return new o(r14, r52, r6, r7, r8);
    L26:
        return m(r8, r14);
    L32:
        Object r134 = r14[0];
        Objects.requireNonNull(r134);
        return new p(r134);
    L35:
        return o.f7485o;
    }

    @Override // Y2.a
    public e a() {
        e r02 = this.f7462b;
        if (r02 != null) goto L6;
        e r03 = n();
        this.f7462b = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof g) == true) goto L8;
    L14:
        if (this != r52) goto L17;
        return true;
    L17:
        if ((r52 instanceof Set) == false) goto L25;
        Set r53 = (Set) r52;
        if (size() != r53.size()) goto L25;
        if (containsAll(r53) == false) goto L25;
        return true;
    L25:
        return false;
    L8:
        if ((this instanceof o) == false) goto L14;
        g r12 = (g) r52;
        r12.getClass();
        if ((r12 instanceof o) == false) goto L14;
        if (hashCode() == r52.hashCode()) goto L14;
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator r02 = iterator();
        int r22 = 0;
    L4:
        if (r02.hasNext() == false) goto L10;
        Object r32 = r02.next();
        if (r32 == null) goto L8;
        int r33 = r32.hashCode();
    L9:
        r22 = ~(~(r22 + r33));
        goto L4
    L8:
        r33 = 0;
        goto L9
    L10:
        return r22;
    }

    public e n() {
        Object[] r02 = toArray(a.f7446a);
        c r12 = e.f7457b;
        return e.l(r02.length, r02);
    }
}
