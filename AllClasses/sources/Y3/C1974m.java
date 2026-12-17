package y3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: y3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1974m extends AbstractC1966e {

    /* renamed from: b, reason: collision with root package name */
    public static final C1974m f17087b = null;

    static {
        f17087b = new C1974m(Collections.emptyList());
    }

    public static C1974m k(String r52) {
        if (r52.contains("//") == true) goto L13;
        String[] r53 = r52.split("/");
        ArrayList r02 = new ArrayList(r53.length);
        int r12 = r53.length;
        int r22 = 0;
    L5:
        if (r22 >= r12) goto L11;
        String r32 = r53[r22];
        if (r32.isEmpty() == true) goto L9;
        r02.add(r32);
    L9:
        r22 = r22 + 1;
        goto L5
    L11:
        return new C1974m(r02);
    L13:
        throw new IllegalArgumentException(f5.f.s("Invalid path (", r52, "). Paths must not contain // in them."));
    }

    @Override // y3.AbstractC1966e
    public final String c() {
        StringBuilder r02 = new StringBuilder();
        int r12 = 0;
    L3:
        List r22 = this.f17066a;
        if (r12 >= r22.size()) goto L9;
        if (r12 <= 0) goto L7;
        r02.append("/");
    L7:
        r02.append((String) r22.get(r12));
        r12 = r12 + 1;
        goto L3
    L9:
        return r02.toString();
    }

    @Override // y3.AbstractC1966e
    public final AbstractC1966e e(List r22) {
        return new C1974m(r22);
    }
}
