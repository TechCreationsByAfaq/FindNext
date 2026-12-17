package Y2;

import a.AbstractC0552a;
import d4.AbstractC0984a;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class n implements Map, Serializable {

    /* renamed from: l, reason: collision with root package name */
    public static final n f7477l = null;

    /* renamed from: a, reason: collision with root package name */
    public transient k f7478a;

    /* renamed from: b, reason: collision with root package name */
    public transient l f7479b;

    /* renamed from: c, reason: collision with root package name */
    public transient m f7480c;

    /* renamed from: d, reason: collision with root package name */
    public final transient Object f7481d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object[] f7482e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int f7483f;

    static {
        f7477l = new n(null, new Object[0], 0);
    }

    public n(Object r12, Object[] r22, int r32) {
        this.f7481d = r12;
        this.f7482e = r22;
        this.f7483f = r32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object[]] */
    public static n b(HashMap r16) {
        Set r02 = r16.entrySet();
        boolean r12 = r02 instanceof Collection;
        if (r12 == false) goto L5;
        int r22 = r02.size();
    L6:
        int r23 = r22 * 2;
        Object[] r42 = new Object[r23];
        if (r12 == false) goto L11;
        int r13 = r02.size() * 2;
        if (r13 <= r23) goto L11;
        r42 = Arrays.copyOf(r42, b.e(r23, r13));
    L11:
        Iterator r03 = r02.iterator();
        int r24 = 0;
    L13:
        if (r03.hasNext() == false) goto L24;
        Map.Entry r52 = (Map.Entry) r03.next();
        Object r7 = r52.getKey();
        Object r53 = r52.getValue();
        int r8 = r24 + 1;
        int r9 = r8 * 2;
        if (r9 <= r42.length) goto L17;
        r42 = Arrays.copyOf(r42, b.e(r42.length, r9));
    L17:
        if (r7 == null) goto L23;
        if (r53 == null) goto L21;
        int r25 = r24 * 2;
        r42[r25] = r7;
        r42[r25 + 1] = r53;
        r24 = r8;
        goto L13
    L21:
        throw new NullPointerException("null value in entry: " + r7 + "=null");
    L23:
        throw new NullPointerException("null key in entry: null=" + r53);
    L24:
        f r04 = null;
        if (r24 != 0) goto L27;
        n r14 = f7477l;
    L93:
        if (r04 != null) goto L95;
        return r14;
    L95:
        StringBuilder r26 = new StringBuilder("Multiple entries with same key: ");
        Object r32 = r04.f7458a;
        r26.append(r32);
        r26.append("=");
        r26.append(r04.f7459b);
        r26.append(" and ");
        r26.append(r32);
        r26.append("=");
        r26.append(r04.f7460c);
        throw new IllegalArgumentException(r26.toString());
    L27:
        if (r24 != 1) goto L29;
        Objects.requireNonNull(r42[0]);
        Objects.requireNonNull(r42[1]);
        r14 = new n(null, r42, 1);
        goto L93
    L29:
        v0.c.v(r24, r42.length >> 1);
        int r54 = g.l(r24);
        if (r24 != 1) goto L32;
        Objects.requireNonNull(r42[0]);
        Objects.requireNonNull(r42[1]);
        Object r55 = null;
        char r05 = 2;
    L89:
        if ((r55 instanceof Object[]) == false) goto L91;
        Object[] r56 = (Object[]) r55;
        r04 = (f) r56[r05];
        Object r15 = r56[0];
        r24 = ((Integer) r56[1]).intValue();
        r42 = Arrays.copyOf(r42, r24 * 2);
        Object r57 = r15;
    L92:
        r14 = new n(r57, r42, r24);
        goto L93
    L91:
        r04 = null;
        r57 = r55;
        goto L92
    L32:
        int r72 = r54 - 1;
        char r10 = 65535;
        if (r54 > 128) goto L53;
        byte[] r58 = new byte[r54];
        Arrays.fill(r58, (byte) -1);
        f r11 = null;
        int r82 = 0;
        int r102 = 0;
    L35:
        if (r82 >= r24) goto L48;
        int r122 = r82 * 2;
        int r132 = r102 * 2;
        Object r142 = r42[r122];
        Objects.requireNonNull(r142);
        Object r123 = r42[r122 ^ 1];
        Objects.requireNonNull(r123);
        int r152 = AbstractC0984a.U(r142.hashCode());
    L37:
        int r153 = r152 & r72;
        int r06 = r58[r153] & 255;
        if (r06 == 255) goto L39;
        if (r142.equals(r42[r06]) == true) goto L45;
        r152 = r153 + 1;
        goto L37
    L45:
        int r07 = r06 ^ 1;
        Object r33 = r42[r07];
        Objects.requireNonNull(r33);
        r11 = new f(r142, r123, r33);
        r42[r07] = r123;
    L46:
        r82 = r82 + 1;
        goto L35
    L39:
        r58[r153] = (byte) r132;
        if (r102 >= r82) goto L42;
        r42[r132] = r142;
        r42[r132 ^ 1] = r123;
    L42:
        r102 = r102 + 1;
        goto L46
    L48:
        if (r102 == r24) goto L51;
        short[] r08 = {r58, Integer.valueOf(r102), r11};
    L86:
        r58 = r08;
    L51:
        r05 = 2;
        r55 = r58;
        goto L89
    L53:
        if (r54 > 32768) goto L71;
        r08 = new short[r54];
        Arrays.fill(r08, -1);
        int r34 = 0;
        int r59 = 0;
        f r83 = null;
    L55:
        if (r34 >= r24) goto L68;
        int r103 = r34 * 2;
        int r112 = r59 * 2;
        Object r124 = r42[r103];
        Objects.requireNonNull(r124);
        Object r104 = r42[r103 ^ 1];
        Objects.requireNonNull(r104);
        int r133 = AbstractC0984a.U(r124.hashCode());
    L57:
        int r134 = r133 & r72;
        int r143 = r08[r134] & 65535;
        if (r143 == 65535) goto L59;
        if (r124.equals(r42[r143]) == true) goto L65;
        r133 = r134 + 1;
        goto L57
    L65:
        int r113 = r143 ^ 1;
        Object r135 = r42[r113];
        Objects.requireNonNull(r135);
        r83 = new f(r124, r104, r135);
        r42[r113] = r104;
    L66:
        r34 = r34 + 1;
        goto L55
    L59:
        r08[r134] = (short) r112;
        if (r59 >= r34) goto L62;
        r42[r112] = r124;
        r42[r112 ^ 1] = r104;
    L62:
        r59 = r59 + 1;
        goto L66
    L68:
        if (r59 == r24) goto L86;
        r58 = new Object[]{r08, Integer.valueOf(r59), r83};
        goto L51
    L71:
        r08 = new int[r54];
        Arrays.fill(r08, -1);
        int r35 = 0;
        int r510 = 0;
        f r84 = null;
    L72:
        if (r35 >= r24) goto L85;
        int r114 = r35 * 2;
        int r125 = r510 * 2;
        Object r136 = r42[r114];
        Objects.requireNonNull(r136);
        Object r115 = r42[r114 ^ 1];
        Objects.requireNonNull(r115);
        int r144 = AbstractC0984a.U(r136.hashCode());
    L74:
        int r145 = r144 & r72;
        ?? r154 = r08[r145];
        if (r154 == r10) goto L76;
        if (r136.equals(r42[r154]) == true) goto L82;
        r144 = r145 + 1;
        r10 = 65535;
        goto L74
    L82:
        int r105 = r154 ^ 1;
        Object r126 = r42[r105];
        Objects.requireNonNull(r126);
        r84 = new f(r136, r115, r126);
        r42[r105] = r115;
    L83:
        r35 = r35 + 1;
        r10 = 65535;
        goto L72
    L76:
        r08[r145] = r125;
        if (r510 >= r35) goto L79;
        r42[r125] = r136;
        r42[r125 ^ 1] = r115;
    L79:
        r510 = r510 + 1;
        goto L83
    L85:
        if (r510 == r24) goto L86;
        r05 = 2;
        r55 = new Object[]{r08, Integer.valueOf(r510), r84};
        goto L89
    L5:
        r22 = 4;
        goto L6
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object r12) {
        if (get(r12) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object r52) {
        m r02 = this.f7480c;
        if (r02 != null) goto L6;
        int r22 = this.f7483f;
        r02 = new m(this.f7482e, 1, r22);
        this.f7480c = r02;
    L6:
        return r02.contains(r52);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        k r02 = this.f7478a;
        if (r02 != null) goto L6;
        int r12 = this.f7483f;
        k r03 = new k(this, this.f7482e, r12);
        this.f7478a = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // java.util.Map
    public final boolean equals(Object r22) {
        if (this != r22) goto L5;
        return true;
    L5:
        if ((r22 instanceof Map) == false) goto L7;
        Set r02 = entrySet();
        g r03 = (g) r02;
        return r03.equals(((Map) r22).entrySet());
    L7:
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object r9) {
        if (r9 != null) goto L5;
    L4:
        Object r92 = null;
    L40:
        if (r92 != null) goto L42;
        return null;
    L42:
        return r92;
    L5:
        Object[] r22 = this.f7482e;
        if (this.f7483f != 1) goto L10;
        Object r32 = r22[0];
        Objects.requireNonNull(r32);
        if (r32.equals(r9) == false) goto L4;
        r92 = r22[1];
        Objects.requireNonNull(r92);
        goto L40
    L10:
        Object r33 = this.f7481d;
        if (r33 == null) goto L4;
        if ((r33 instanceof byte[]) == false) goto L24;
        byte[] r42 = (byte[]) r33;
        int r52 = r42.length - 1;
        int r34 = AbstractC0984a.U(r9.hashCode());
    L16:
        int r35 = r34 & r52;
        int r6 = r42[r35] & 255;
        if (r6 == 255) goto L4;
        if (r9.equals(r22[r6]) == true) goto L21;
        r34 = r35 + 1;
        goto L16
    L21:
        r92 = r22[r6 ^ 1];
        goto L40
    L24:
        if ((r33 instanceof short[]) == false) goto L33;
        short[] r43 = (short[]) r33;
        int r53 = r43.length - 1;
        int r36 = AbstractC0984a.U(r9.hashCode());
    L26:
        int r37 = r36 & r53;
        int r62 = r43[r37] & 65535;
        if (r62 == 65535) goto L4;
        if (r9.equals(r22[r62]) == true) goto L31;
        r36 = r37 + 1;
        goto L26
    L31:
        r92 = r22[r62 ^ 1];
        goto L40
    L33:
        int[] r38 = (int[]) r33;
        int r44 = r38.length - 1;
        int r54 = AbstractC0984a.U(r9.hashCode());
    L34:
        int r55 = r54 & r44;
        int r63 = r38[r55];
        if (r63 == (-1)) goto L4;
        if (r9.equals(r22[r63]) == true) goto L39;
        r54 = r55 + 1;
        goto L34
    L39:
        r92 = r22[r63 ^ 1];
        goto L40
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object r12, Object r22) {
        Object r13 = get(r12);
        if (r13 == null) goto L5;
        return r13;
    L5:
        return r22;
    }

    @Override // java.util.Map
    public final int hashCode() {
        k r02 = this.f7478a;
        if (r02 != null) goto L5;
        r02 = new k(this, this.f7482e, this.f7483f);
        this.f7478a = r02;
    L5:
        Iterator r03 = r02.iterator();
        int r22 = 0;
    L7:
        if (r03.hasNext() == false) goto L13;
        Object r32 = r03.next();
        if (r32 == null) goto L11;
        int r33 = r32.hashCode();
    L12:
        r22 = ~(~(r22 + r33));
        goto L7
    L11:
        r33 = 0;
        goto L12
    L13:
        return r22;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        l r02 = this.f7479b;
        if (r02 != null) goto L6;
        int r22 = this.f7483f;
        l r12 = new l(this, new m(this.f7482e, 0, r22));
        this.f7479b = r12;
        return r12;
    L6:
        return r02;
    }

    @Override // java.util.Map
    public final Object put(Object r12, Object r22) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object r12) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.f7483f;
    }

    public final String toString() {
        int r12 = this.f7483f;
        AbstractC0552a.y(r12, "size");
        StringBuilder r02 = new StringBuilder((int) Math.min(r12 * 8, 1073741824));
        r02.append('{');
        Iterator r13 = ((k) entrySet()).iterator();
        boolean r22 = true;
    L4:
        if (r13.hasNext() == false) goto L9;
        Map.Entry r32 = (Map.Entry) r13.next();
        if (r22 == true) goto L8;
        r02.append(", ");
    L8:
        r02.append(r32.getKey());
        r02.append('=');
        r02.append(r32.getValue());
        r22 = false;
        goto L4
    L9:
        r02.append('}');
        return r02.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        m r02 = this.f7480c;
        if (r02 != null) goto L6;
        int r22 = this.f7483f;
        m r03 = new m(this.f7482e, 1, r22);
        this.f7480c = r03;
        return r03;
    L6:
        return r02;
    }
}
