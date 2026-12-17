package Q0;

import java.util.Map;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int[] f5742a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f5743b;

    /* renamed from: c, reason: collision with root package name */
    public int f5744c;

    public final int a(int r6, Object r7) {
        int r02 = this.f5744c;
        if (r02 != 0) goto L6;
        return -1;
    L6:
        int r12 = a.a(r02, r6, this.f5742a);
        if (r12 >= 0) goto L10;
        return r12;
    L10:
        if (l.c(r7, this.f5743b[r12 << 1]) == false) goto L12;
        return r12;
    L12:
        int r22 = r12 + 1;
    L13:
        if (r22 >= r02) goto L20;
        if (this.f5742a[r22] != r6) goto L20;
        if (l.c(r7, this.f5743b[r22 << 1]) == true) goto L18;
        r22 = r22 + 1;
        goto L13
    L18:
        return r22;
    L20:
        int r13 = r12 - 1;
    L21:
        if (r13 < 0) goto L29;
        if (this.f5742a[r13] != r6) goto L29;
        if (l.c(r7, this.f5743b[r13 << 1]) == true) goto L26;
        r13 = r13 - 1;
        goto L21
    L26:
        return r13;
    L29:
        return ~r22;
    }

    public final int b() {
        int r02 = this.f5744c;
        if (r02 != 0) goto L6;
        return -1;
    L6:
        int r12 = a.a(r02, 0, this.f5742a);
        if (r12 >= 0) goto L10;
        return r12;
    L10:
        if (this.f5743b[r12 << 1] != null) goto L12;
        return r12;
    L12:
        int r22 = r12 + 1;
    L13:
        if (r22 >= r02) goto L20;
        if (this.f5742a[r22] != 0) goto L20;
        if (this.f5743b[r22 << 1] == null) goto L18;
        r22 = r22 + 1;
        goto L13
    L18:
        return r22;
    L20:
        int r13 = r12 - 1;
    L21:
        if (r13 < 0) goto L29;
        if (this.f5742a[r13] != 0) goto L29;
        if (this.f5743b[r13 << 1] == null) goto L26;
        r13 = r13 - 1;
        goto L21
    L26:
        return r13;
    L29:
        return ~r22;
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L53;
        return true;
    L53:
        if ((r9 instanceof b) == false) goto L34;
        b r92 = (b) r9;     // Catch: Throwable -> L52
        int r22 = this.f5744c;     // Catch: Throwable -> L52
        if (r22 == r92.f5744c) goto L11;
        return false;
    L11:
        int r32 = 0;
    L12:
        if (r32 >= r22) goto L32;
        Object[] r42 = this.f5743b;     // Catch: Throwable -> L52
        int r52 = r32 << 1;     // Catch: Throwable -> L52
        Object r6 = r42[r52];     // Catch: Throwable -> L52
        Object r43 = r42[r52 + 1];     // Catch: Throwable -> L52
        if (r6 != null) goto L16;
        int r53 = r92.b();     // Catch: Throwable -> L52
    L17:
        if (r53 < 0) goto L19;
        Object r54 = r92.f5743b[(r53 << 1) + 1];     // Catch: Throwable -> L52
    L20:
        if (r43 != null) goto L29;
        if (r54 != null) goto L27;
        if (r6 != null) goto L24;
        int r44 = r92.b();     // Catch: Throwable -> L52
    L25:
        if (r44 < 0) goto L27;
    L31:
        r32 = r32 + 1;     // Catch: Throwable -> L52
        goto L12
    L24:
        r44 = r92.a(r6.hashCode(), r6);     // Catch: Throwable -> L52
    L27:
        return false;
    L29:
        if (r43.equals(r54) == true) goto L31;
        return false;
    L19:
        r54 = null;
        goto L20
    L16:
        r92.getClass();     // Catch: Throwable -> L52
        r53 = r92.a(r6.hashCode(), r6);     // Catch: Throwable -> L52
        goto L17
    L32:
        return true;
    L34:
        if ((r9 instanceof Map) == false) goto L51;
        if (this.f5744c == ((Map) r9).size()) goto L38;
        return false;
    L38:
        int r23 = this.f5744c;     // Catch: Throwable -> L52
        int r33 = 0;
    L39:
        if (r33 >= r23) goto L50;
        Object[] r45 = this.f5743b;     // Catch: Throwable -> L52
        int r55 = r33 << 1;     // Catch: Throwable -> L52
        Object r62 = r45[r55];     // Catch: Throwable -> L52
        Object r46 = r45[r55 + 1];     // Catch: Throwable -> L52
        Object r56 = ((Map) r9).get(r62);     // Catch: Throwable -> L52
        if (r46 != null) goto L47;
        if (r56 != null) goto L45;
        if (((Map) r9).containsKey(r62) == false) goto L45;
    L49:
        r33 = r33 + 1;
    L45:
        return false;
    L47:
        if (r46.equals(r56) == true) goto L49;
        return false;
    L50:
        return true;
    L51:
        return false;
    }

    public final int hashCode() {
        int[] r02 = this.f5742a;
        Object[] r12 = this.f5743b;
        int r22 = this.f5744c;
        int r42 = 1;
        int r52 = 0;
        int r6 = 0;
    L3:
        if (r52 >= r22) goto L9;
        Object r7 = r12[r42];
        int r8 = r02[r52];
        if (r7 == null) goto L7;
        int r72 = r7.hashCode();
    L8:
        r6 = r6 + (r72 ^ r8);
        r52 = r52 + 1;
        r42 = r42 + 2;
        goto L3
    L7:
        r72 = 0;
        goto L8
    L9:
        return r6;
    }

    public final String toString() {
        int r02 = this.f5744c;
        if (r02 > 0) goto L6;
        return "{}";
    L6:
        StringBuilder r12 = new StringBuilder(r02 * 28);
        r12.append('{');
        int r03 = this.f5744c;
        int r22 = 0;
    L7:
        if (r22 >= r03) goto L19;
        if (r22 <= 0) goto L10;
        r12.append(", ");
    L10:
        int r42 = r22 << 1;
        Object r32 = this.f5743b[r42];
        if (r32 == this) goto L13;
        r12.append(r32);
    L14:
        r12.append('=');
        Object r33 = this.f5743b[r42 + 1];
        if (r33 == this) goto L17;
        r12.append(r33);
    L18:
        r22 = r22 + 1;
        goto L7
    L17:
        r12.append("(this Map)");
        goto L18
    L13:
        r12.append("(this Map)");
        goto L14
    L19:
        r12.append('}');
        return r12.toString();
    }
}
