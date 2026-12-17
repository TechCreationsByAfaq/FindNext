package d3;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: d3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0983c {

    /* renamed from: a, reason: collision with root package name */
    public final E3.b f11117a;

    public C0983c(E3.b r12) {
        this.f11117a = r12;
    }

    public final void a(ArrayList r13) {
        E3.b r22 = this.f11117a;
        if (r22.get() == null) goto L46;
        ArrayList r32 = new ArrayList();
        Iterator r132 = r13.iterator();
    L6:
        if (r132.hasNext() == false) goto L32;
        Map r52 = (Map) r132.next();
        String[] r6 = C0982b.f11115a;
        ArrayList r7 = new ArrayList();
        String[] r8 = C0982b.f11115a;
        int r9 = 0;
    L9:
        if (r9 >= 5) goto L15;
        String r10 = r8[r9];
        if (r52.containsKey(r10) == true) goto L13;
        r7.add(r10);
    L13:
        r9 = r9 + 1;
        goto L9
    L15:
        if (r7.isEmpty() == false) goto L30;
        C0982b.f11116b.parse((String) r52.get("experimentStartTime"));     // Catch: NumberFormatException -> L19 ParseException -> L21
        Long.parseLong((String) r52.get("triggerTimeoutMillis"));     // Catch: NumberFormatException -> L19 ParseException -> L21
        Long.parseLong((String) r52.get("timeToLiveMillis"));     // Catch: NumberFormatException -> L19 ParseException -> L21
        String r82 = (String) r52.get("experimentId");     // Catch: NumberFormatException -> L19 ParseException -> L21
        String r83 = (String) r52.get("variantId");     // Catch: NumberFormatException -> L19 ParseException -> L21
        if (r52.containsKey("triggerEvent") == false) goto L24;
        String r53 = (String) r52.get("triggerEvent");     // Catch: NumberFormatException -> L19 ParseException -> L21
    L24:
        r32.add(new C0982b());
        goto L6
    L19:
        e = move-exception;
        throw new C0981a("Could not process experiment: one of the durations could not be converted into a long.", e);
    L21:
        e = move-exception;
        throw new C0981a("Could not process experiment: parsing experiment start time failed.", e);
    L30:
        throw new C0981a(String.format("The following keys are missing from the experiment info map: %s", new Object[]{r7}));
    L32:
        if (r32.isEmpty() == false) goto L40;
        if (r22.get() == null) goto L38;
        r22.get().getClass();
        throw new ClassCastException();
    L38:
        throw new C0981a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
    L40:
        if (r22.get() == null) goto L44;
        r22.get().getClass();
        throw new ClassCastException();
    L44:
        throw new C0981a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
    L46:
        throw new C0981a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
    }
}
