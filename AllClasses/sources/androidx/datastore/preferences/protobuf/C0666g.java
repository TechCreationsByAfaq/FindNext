package androidx.datastore.preferences.protobuf;

import A.AbstractC0028w;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0666g implements Iterable, Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final C0666g f9239c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C0664e f9240d = null;

    /* renamed from: a, reason: collision with root package name */
    public int f9241a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f9242b;

    static {
        f9239c = new C0666g(AbstractC0682x.f9306b);
        if (AbstractC0662c.a() == false) goto L5;
        C0664e r02 = new C0664e(1);
    L6:
        f9240d = r02;
        return;
    L5:
        r02 = new C0664e(0);
        goto L6
    }

    public C0666g(byte[] r22) {
        this.f9241a = 0;
        r22.getClass();
        this.f9242b = r22;
    }

    public static int c(int r32, int r42, int r52) {
        int r02 = r42 - r32;
        if ((((r32 | r42) | r02) | (r52 - r42)) >= 0) goto L12;
        if (r32 < 0) goto L11;
        if (r42 >= r32) goto L9;
        throw new IndexOutOfBoundsException(AbstractC0028w.n("Beginning index larger than ending index: ", r32, r42, ", "));
    L9:
        throw new IndexOutOfBoundsException(AbstractC0028w.n("End index: ", r42, r52, " >= "));
    L11:
        throw new IndexOutOfBoundsException(AbstractC0028w.o("Beginning index: ", r32, " < 0"));
    L12:
        return r02;
    }

    public static C0666g d(byte[] r32, int r42, int r52) {
        c(r42, r42 + r52, r32.length);
        switch(f9240d.f9230a) {
            case 0: goto L5;
            default: goto L4;
        };
    L4:
        byte[] r12 = new byte[r52];
        System.arraycopy(r32, r42, r12, 0, r52);
    L7:
        return new C0666g(r12);
    L5:
        r12 = Arrays.copyOfRange(r32, r42, r52 + r42);
        goto L7
    }

    public byte a(int r22) {
        return this.f9242b[r22];
    }

    public void e(byte[] r32, int r42) {
        System.arraycopy(this.f9242b, 0, r32, 0, r42);
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0666g) == true) goto L9;
        return false;
    L9:
        if (size() == ((C0666g) r8).size()) goto L12;
        return false;
    L12:
        if (size() != 0) goto L15;
        return true;
    L15:
        if ((r8 instanceof C0666g) == false) goto L37;
        C0666g r82 = (C0666g) r8;
        int r12 = this.f9241a;
        int r32 = r82.f9241a;
        if (r12 == 0) goto L21;
        if (r32 == 0) goto L21;
        if (r12 == r32) goto L21;
        return false;
    L21:
        int r13 = size();
        if (r13 > r82.size()) goto L35;
        if (r13 > r82.size()) goto L32;
        int r33 = i() + r13;
        int r14 = i();
        int r42 = r82.i();
    L26:
        if (r14 >= r33) goto L40;
        if (this.f9242b[r14] != r82.f9242b[r42]) goto L31;
        r14 = r14 + 1;
        r42 = r42 + 1;
        goto L26
    L31:
        return false;
    L40:
        return true;
    L32:
        StringBuilder r15 = f5.f.u("Ran off end of other: 0, ", r13, ", ");
        r15.append(r82.size());
        throw new IllegalArgumentException(r15.toString());
    L35:
        throw new IllegalArgumentException("Length too large: " + r13 + size());
    L37:
        return r8.equals(this);
    }

    public final int hashCode() {
        int r02 = this.f9241a;
        if (r02 != 0) goto L12;
        int r03 = size();
        int r12 = i();
        int r32 = r03;
        int r22 = r12;
    L6:
        if (r22 >= (r12 + r03)) goto L8;
        r32 = (r32 * 31) + this.f9242b[r22];
        r22 = r22 + 1;
        goto L6
    L8:
        if (r32 != 0) goto L10;
        r02 = 1;
    L11:
        this.f9241a = r02;
        goto L12
    L10:
        r02 = r32;
    L12:
        return r02;
    }

    public int i() {
        return 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0663d(this);
    }

    public byte k(int r22) {
        return this.f9242b[r22];
    }

    public int size() {
        return this.f9242b.length;
    }

    public final String toString() {
        Locale r02 = Locale.ROOT;
        String r03 = Integer.toHexString(System.identityHashCode(this));
        int r12 = size();
        if (size() > 50) goto L5;
        String r22 = D5.b.q(this);
    L10:
        StringBuilder r32 = new StringBuilder("<ByteString@");
        r32.append(r03);
        r32.append(" size=");
        r32.append(r12);
        r32.append(" contents=\"");
        return S0.r.u(r32, r22, "\">");
    L5:
        StringBuilder r23 = new StringBuilder();
        int r33 = c(0, 47, size());
        if (r33 != 0) goto L8;
        C0666g r34 = f9239c;
    L9:
        r23.append(D5.b.q(r34));
        r23.append("...");
        r22 = r23.toString();
        goto L10
    L8:
        int r52 = i();
        r34 = new C0665f(this.f9242b, r52, r33);
        goto L9
    }
}
