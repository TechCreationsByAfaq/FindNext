package e5;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

/* renamed from: e5.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1086v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f11823a = null;

    static {
        f11823a = Logger.getLogger(AbstractC1086v0.class.getName());
    }

    public static Object a(JsonReader r6) {
        v0.c.z("unexpected end of JSON", r6.hasNext());
        boolean r12 = false;
        switch(AbstractC1083u0.f11821a[r6.peek().ordinal()]) {
            case 1: goto L23;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        r6.nextNull();
        return null;
    L14:
        r6.beginObject();
        LinkedHashMap r02 = new LinkedHashMap();
    L16:
        if (r6.hasNext() == false) goto L19;
        r02.put(r6.nextName(), a(r6));
        goto L16
    L19:
        if (r6.peek() != JsonToken.END_OBJECT) goto L21;
        r12 = true;
    L21:
        v0.c.z("Bad token: " + r6.getPath(), r12);
        r6.endObject();
        return Collections.unmodifiableMap(r02);
    L23:
        r6.beginArray();
        ArrayList r03 = new ArrayList();
    L25:
        if (r6.hasNext() == false) goto L28;
        r03.add(a(r6));
        goto L25
    L28:
        if (r6.peek() != JsonToken.END_ARRAY) goto L30;
        r12 = true;
    L30:
        v0.c.z("Bad token: " + r6.getPath(), r12);
        r6.endArray();
        return Collections.unmodifiableList(r03);
    L5:
        throw new IllegalStateException("Bad token: " + r6.getPath());
    L9:
        return Boolean.valueOf(r6.nextBoolean());
    L11:
        return Double.valueOf(r6.nextDouble());
    L13:
        return r6.nextString();
    }
}
