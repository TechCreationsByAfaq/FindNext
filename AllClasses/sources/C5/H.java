package c5;

import d4.AbstractC0984a;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9884a;

    /* renamed from: b, reason: collision with root package name */
    public List f9885b;

    /* renamed from: c, reason: collision with root package name */
    public C0814b f9886c;

    /* renamed from: d, reason: collision with root package name */
    public Object[][] f9887d;

    public /* synthetic */ H() {
        this.f9884a = 0;
    }

    public static H d() {
        H r02 = new H();
        r02.f9886c = C0814b.f9926b;
        r02.f9887d = (Object[][]) Array.newInstance(Object.class, new int[]{0, 2});
        return r02;
    }

    public void a(L r9) {
        C0820h r22 = M.f9897c;
        int r42 = 0;
    L3:
        Object[][] r52 = this.f9887d;
        if (r42 >= r52.length) goto L9;
        if (r22.equals(r52[r42][0]) == true) goto L10;
        r42 = r42 + 1;
    L10:
        if (r42 != (-1)) goto L12;
        Object[][] r43 = (Object[][]) Array.newInstance(Object.class, new int[]{this.f9887d.length + 1, 2});
        Object[][] r53 = this.f9887d;
        System.arraycopy(r53, 0, r43, 0, r53.length);
        this.f9887d = r43;
        r42 = r43.length - 1;
    L12:
        this.f9887d[r42] = new Object[]{r22, r9};
        return;
    L9:
        r42 = -1;
        goto L10
    }

    public H b() {
        return new H(this.f9885b, this.f9886c, this.f9887d);
    }

    public Object c() {
        C0820h r02 = M.f9897c;
        int r22 = 0;
    L3:
        Object[][] r32 = this.f9887d;
        if (r22 >= r32.length) goto L10;
        if (r02.equals(r32[r22][0]) == true) goto L8;
        r22 = r22 + 1;
        goto L3
    L8:
        return r32[r22][1];
    L10:
        return null;
    }

    public void e(List r32) {
        v0.c.p("addrs is empty", !r32.isEmpty());
        this.f9885b = Collections.unmodifiableList(new ArrayList(r32));
    }

    public String toString() {
        switch(this.f9884a) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        S.N r02 = AbstractC0984a.W(this);
        r02.a(this.f9885b, "addrs");
        r02.a(this.f9886c, "attrs");
        r02.a(Arrays.deepToString(this.f9887d), "customOptions");
        return r02.toString();
    L5:
        return super.toString();
    }

    public H(List r22, C0814b r32, Object[][] r42) {
        this.f9884a = 1;
        v0.c.t(r22, "addresses are not set");
        this.f9885b = r22;
        v0.c.t(r32, "attrs");
        this.f9886c = r32;
        v0.c.t(r42, "customOptions");
        this.f9887d = r42;
    }
}
