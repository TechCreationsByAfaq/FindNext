package v3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import u.AbstractC1756i;
import y3.C1972k;

/* renamed from: v3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1828d extends k {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f16182a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16183b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f16184c;

    public C1828d(int r22, List r32) {
        this.f16182a = new ArrayList(r32);
        this.f16183b = r22;
    }

    @Override // v3.k
    public final String a() {
        StringBuilder r02 = new StringBuilder();
        ArrayList r12 = this.f16182a;
        Iterator r22 = r12.iterator();
    L4:
        if (r22.hasNext() == false) goto L9;
        if ((((k) r22.next()) instanceof C1828d) == false) goto L4;
    L11:
        boolean r23 = false;
    L12:
        if (r23 == false) goto L19;
        Iterator r13 = r12.iterator();
    L15:
        if (r13.hasNext() == false) goto L18;
        r02.append(((k) r13.next()).a());
        goto L15
    L18:
        return r02.toString();
    L19:
        int r24 = this.f16183b;
        if (r24 != 1) goto L22;
        String r25 = "and";
    L27:
        r02.append(r25.concat("("));
        r02.append(TextUtils.join(",", r12));
        r02.append(")");
        return r02.toString();
    L22:
        if (r24 != 2) goto L25;
        r25 = "or";
        goto L27
    L25:
        throw null;
    L9:
        if (e() == false) goto L11;
        r23 = true;
        goto L12
    }

    @Override // v3.k
    public final List b() {
        return Collections.unmodifiableList(this.f16182a);
    }

    @Override // v3.k
    public final List c() {
        ArrayList r02 = this.f16184c;
        if (r02 != null) goto L5;
        this.f16184c = new ArrayList();
        Iterator r03 = this.f16182a.iterator();
    L8:
        if (r03.hasNext() == false) goto L11;
        k r12 = (k) r03.next();
        this.f16184c.addAll(r12.c());
        goto L8
    L11:
        return Collections.unmodifiableList(this.f16184c);
    L5:
        return Collections.unmodifiableList(r02);
    }

    @Override // v3.k
    public final boolean d(C1972k r52) {
        boolean r02 = e();
        ArrayList r12 = this.f16182a;
        if (r02 == false) goto L11;
        Iterator r03 = r12.iterator();
    L6:
        if (r03.hasNext() == false) goto L10;
        if (((k) r03.next()).d(r52) == true) goto L6;
        return false;
    L10:
        return true;
    L11:
        Iterator r04 = r12.iterator();
    L13:
        if (r04.hasNext() == false) goto L17;
        if (((k) r04.next()).d(r52) == false) goto L13;
        return true;
    L17:
        return false;
    }

    public final boolean e() {
        if (this.f16183b == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public final boolean equals(Object r42) {
        if (r42 != null) goto L5;
        return false;
    L5:
        if ((r42 instanceof C1828d) == false) goto L16;
        C1828d r43 = (C1828d) r42;
        if (this.f16183b == r43.f16183b) goto L10;
        return false;
    L10:
        if (this.f16182a.equals(r43.f16182a) == false) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    }

    public final int hashCode() {
        int r02 = (AbstractC1756i.e(this.f16183b) + 1147) * 31;
        return this.f16182a.hashCode() + r02;
    }

    public final String toString() {
        return a();
    }
}
