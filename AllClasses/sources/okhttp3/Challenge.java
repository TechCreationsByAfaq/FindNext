package okhttp3;

import A.AbstractC0028w;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class Challenge {

    /* renamed from: a, reason: collision with root package name */
    public final String f14171a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f14172b;

    public Challenge(Map r52, String r6) {
        this.f14171a = r6;
        LinkedHashMap r62 = new LinkedHashMap();
        Iterator r53 = r52.entrySet().iterator();
    L4:
        if (r53.hasNext() == false) goto L10;
        Map.Entry r02 = (Map.Entry) r53.next();
        String r12 = (String) r02.getKey();
        String r03 = (String) r02.getValue();
        if (r12 != null) goto L8;
        String r13 = null;
    L9:
        r62.put(r13, r03);
        goto L4
    L8:
        Locale r22 = Locale.US;
        l.f(r22, "US");
        r13 = r12.toLowerCase(r22);
        l.f(r13, "this as java.lang.String).toLowerCase(locale)");
        goto L9
    L10:
        Map r54 = Collections.unmodifiableMap(r62);
        l.f(r54, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f14172b = r54;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof Challenge) == false) goto L9;
        Challenge r33 = (Challenge) r32;
        if (l.c(r33.f14171a, this.f14171a) == false) goto L9;
        if (l.c(r33.f14172b, this.f14172b) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(899, 31, this.f14171a);
        return this.f14172b.hashCode() + r02;
    }

    public final String toString() {
        return this.f14171a + " authParams=" + this.f14172b;
    }
}
