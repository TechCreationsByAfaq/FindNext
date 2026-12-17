package y3;

import C3.v;
import java.util.ArrayList;
import java.util.List;

/* renamed from: y3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1966e implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final List f17066a;

    public AbstractC1966e(List r12) {
        this.f17066a = r12;
    }

    public final AbstractC1966e a(String r32) {
        ArrayList r02 = new ArrayList(this.f17066a);
        r02.add(r32);
        return e(r02);
    }

    public final AbstractC1966e b(AbstractC1966e r32) {
        ArrayList r02 = new ArrayList(this.f17066a);
        r02.addAll(r32.f17066a);
        return e(r02);
    }

    public abstract String c();

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r12) {
        return d((AbstractC1966e) r12);
    }

    public final int d(AbstractC1966e r11) {
        int r02 = this.f17066a.size();
        int r12 = r11.f17066a.size();
        int r32 = 0;
    L3:
        if (r32 >= r02) goto L31;
        if (r32 >= r12) goto L31;
        String r42 = g(r32);
        String r52 = r11.g(r32);
        int r9 = 1;
        if (r42.startsWith("__id") == true) goto L8;
    L10:
        boolean r7 = false;
    L12:
        if (r52.startsWith("__id") == true) goto L14;
    L16:
        boolean r6 = false;
    L17:
        if (r7 == false) goto L20;
        if (r6 == true) goto L20;
        r9 = -1;
    L27:
        if (r9 != 0) goto L28;
        r32 = r32 + 1;
        goto L3
    L28:
        return r9;
    L20:
        if (r7 == true) goto L23;
        if (r6 == true) goto L27;
    L23:
        if (r7 == false) goto L26;
        if (r6 == false) goto L26;
        r9 = Long.compare(Long.parseLong(r42.substring(4, r42.length() - 2)), Long.parseLong(r52.substring(4, r52.length() - 2)));
    L26:
        r9 = v.e(r42, r52);
        goto L27
    L14:
        if (r52.endsWith("__") == false) goto L16;
        r6 = true;
        goto L17
    L8:
        if (r42.endsWith("__") == false) goto L10;
        r7 = true;
    L31:
        return Integer.compare(r02, r12);
    }

    public abstract AbstractC1966e e(List r12);

    public final boolean equals(Object r32) {
        if (this != r32) goto L6;
        return true;
    L6:
        if ((r32 instanceof AbstractC1966e) == true) goto L8;
    L10:
        return false;
    L8:
        if (d((AbstractC1966e) r32) != 0) goto L10;
        return true;
    }

    public final String f() {
        return (String) this.f17066a.get(r0.size() - 1);
    }

    public final String g(int r22) {
        return (String) this.f17066a.get(r22);
    }

    public final boolean h() {
        if (this.f17066a.size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final int hashCode() {
        int r02 = (getClass().hashCode() + 37) * 37;
        return this.f17066a.hashCode() + r02;
    }

    public final AbstractC1966e i() {
        List r22 = this.f17066a;
        int r32 = r22.size();
        if (r32 < 5) goto L5;
        boolean r52 = true;
    L6:
        D5.b.B(r52, "Can't call popFirst with count > length() (%d > %d)", new Object[]{5, Integer.valueOf(r32)});
        return new C1974m(r22.subList(5, r32));
    L5:
        r52 = false;
        goto L6
    }

    public final AbstractC1966e j() {
        return e(this.f17066a.subList(0, r0.size() - 1));
    }

    public final String toString() {
        return c();
    }
}
