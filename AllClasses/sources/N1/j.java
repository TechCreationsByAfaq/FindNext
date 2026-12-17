package n1;

import A.AbstractC0028w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes.dex */
public final class j implements k {

    /* renamed from: c, reason: collision with root package name */
    public static final Locale[] f13611c = null;

    /* renamed from: a, reason: collision with root package name */
    public final Locale[] f13612a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13613b;

    static {
        f13611c = new Locale[0];
        new Locale("en", "XA");
        new Locale("ar", "XB");
        String[] r12 = "en-Latn".split("-", -1);
        if (r12.length <= 2) goto L6;
        new Locale(r12[0], r12[1], r12[2]);
        return;
    L6:
        if (r12.length <= 1) goto L9;
        new Locale(r12[0], r12[1]);
        return;
    L9:
        if (r12.length != 1) goto L13;
        new Locale(r12[0]);
        return;
    L13:
        throw new IllegalArgumentException("Can not parse language tag: [en-Latn]");
    }

    public j(Locale... r8) {
        if (r8.length != 0) goto L5;
        this.f13612a = f13611c;
        this.f13613b = "";
        return;
    L5:
        ArrayList r02 = new ArrayList();
        HashSet r12 = new HashSet();
        StringBuilder r22 = new StringBuilder();
        int r42 = 0;
    L7:
        if (r42 >= r8.length) goto L24;
        Locale r52 = r8[r42];
        if (r52 == null) goto L23;
        if (r12.contains(r52) == true) goto L21;
        Locale r53 = (Locale) r52.clone();
        r02.add(r53);
        r22.append(r53.getLanguage());
        String r6 = r53.getCountry();
        if (r6 == null) goto L18;
        if (r6.isEmpty() == true) goto L18;
        r22.append('-');
        r22.append(r53.getCountry());
    L18:
        if (r42 >= (r8.length - 1)) goto L20;
        r22.append(',');
    L20:
        r12.add(r53);
    L21:
        r42 = r42 + 1;
        goto L7
    L23:
        throw new NullPointerException(AbstractC0028w.o("list[", r42, "] is null"));
    L24:
        this.f13612a = (Locale[]) r02.toArray(new Locale[0]);
        this.f13613b = r22.toString();
    }

    @Override // n1.k
    public final String a() {
        return this.f13613b;
    }

    @Override // n1.k
    public final Object b() {
        return null;
    }

    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof j) == true) goto L8;
        return false;
    L8:
        Locale[] r72 = ((j) r7).f13612a;
        Locale[] r12 = this.f13612a;
        if (r12.length == r72.length) goto L11;
        return false;
    L11:
        int r32 = 0;
    L13:
        if (r32 >= r12.length) goto L18;
        if (r12[r32].equals(r72[r32]) == false) goto L16;
        r32 = r32 + 1;
        goto L13
    L16:
        return false;
    L18:
        return true;
    }

    @Override // n1.k
    public final Locale get(int r32) {
        if (r32 < 0) goto L6;
        Locale[] r02 = this.f13612a;
        if (r32 >= r02.length) goto L6;
        return r02[r32];
    L6:
        return null;
    }

    public final int hashCode() {
        Locale[] r02 = this.f13612a;
        int r12 = r02.length;
        int r22 = 1;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L5;
        r22 = (r22 * 31) + r02[r32].hashCode();
        r32 = r32 + 1;
        goto L3
    L5:
        return r22;
    }

    @Override // n1.k
    public final boolean isEmpty() {
        if (this.f13612a.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // n1.k
    public final int size() {
        return this.f13612a.length;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("[");
        int r12 = 0;
    L3:
        Locale[] r22 = this.f13612a;
        if (r12 >= r22.length) goto L9;
        r02.append(r22[r12]);
        if (r12 >= (r22.length - 1)) goto L8;
        r02.append(',');
    L8:
        r12 = r12 + 1;
        goto L3
    L9:
        r02.append("]");
        return r02.toString();
    }
}
