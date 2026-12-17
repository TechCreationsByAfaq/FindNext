package r3;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p3.f;
import p3.g;

/* loaded from: classes.dex */
public final class e implements p3.e, g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15405a;

    /* renamed from: b, reason: collision with root package name */
    public final JsonWriter f15406b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f15407c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f15408d;

    /* renamed from: e, reason: collision with root package name */
    public final a f15409e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15410f;

    public e(Writer r22, HashMap r32, HashMap r42, a r52, boolean r6) {
        this.f15405a = true;
        this.f15406b = new JsonWriter(r22);
        this.f15407c = r32;
        this.f15408d = r42;
        this.f15409e = r52;
        this.f15410f = r6;
    }

    public final e a(Object r8) {
        int r02 = 0;
        JsonWriter r32 = this.f15406b;
        if (r8 != null) goto L7;
        r32.nullValue();
        return this;
    L7:
        if ((r8 instanceof Number) == false) goto L11;
        r32.value((Number) r8);
        return this;
    L11:
        if (r8.getClass().isArray() == false) goto L47;
        if ((r8 instanceof byte[]) == false) goto L16;
        c();
        r32.value(Base64.encodeToString((byte[]) r8, 2));
        return this;
    L16:
        r32.beginArray();
        if ((r8 instanceof int[]) == false) goto L22;
        int r12 = ((int[]) r8).length;
    L19:
        if (r02 >= r12) goto L44;
        r32.value(r8[r02]);
        r02 = r02 + 1;
    L44:
        r32.endArray();
        return this;
    L22:
        if ((r8 instanceof long[]) == false) goto L27;
        long[] r82 = (long[]) r8;
        int r13 = r82.length;
    L24:
        if (r02 >= r13) goto L44;
        long r42 = r82[r02];
        c();
        r32.value(r42);
        r02 = r02 + 1;
        goto L24
    L27:
        if ((r8 instanceof double[]) == false) goto L32;
        double[] r83 = (double[]) r8;
        int r14 = r83.length;
    L29:
        if (r02 >= r14) goto L44;
        r32.value(r83[r02]);
        r02 = r02 + 1;
        goto L29
    L32:
        if ((r8 instanceof boolean[]) == false) goto L37;
        boolean[] r84 = (boolean[]) r8;
        int r15 = r84.length;
    L34:
        if (r02 >= r15) goto L44;
        r32.value(r84[r02]);
        r02 = r02 + 1;
        goto L34
    L37:
        if ((r8 instanceof Number[]) == false) goto L41;
        Number[] r85 = (Number[]) r8;
        int r16 = r85.length;
    L39:
        if (r02 >= r16) goto L44;
        a(r85[r02]);
        r02 = r02 + 1;
        goto L39
    L41:
        Object[] r86 = (Object[]) r8;
        int r17 = r86.length;
    L42:
        if (r02 >= r17) goto L44;
        a(r86[r02]);
        r02 = r02 + 1;
        goto L42
    L47:
        if ((r8 instanceof Collection) == false) goto L55;
        r32.beginArray();
        Iterator r87 = ((Collection) r8).iterator();
    L50:
        if (r87.hasNext() == false) goto L52;
        a(r87.next());
        goto L50
    L52:
        r32.endArray();
        return this;
    L55:
        if ((r8 instanceof Map) == false) goto L67;
        r32.beginObject();
        Iterator r88 = ((Map) r8).entrySet().iterator();
    L58:
        if (r88.hasNext() == false) goto L65;
        Map.Entry r43 = (Map.Entry) r88.next();
        Object r52 = r43.getKey();
        b(r43.getValue(), (String) r52);     // Catch: ClassCastException -> L62
    L62:
        e = move-exception;
        throw new p3.b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", new Object[]{r52, r52.getClass()}), e);
    L65:
        r32.endObject();
        return this;
    L67:
        p3.d r03 = (p3.d) this.f15407c.get(r8.getClass());
        if (r03 == null) goto L71;
        r32.beginObject();
        r03.encode(r8, this);
        r32.endObject();
        return this;
    L71:
        f r04 = (f) this.f15408d.get(r8.getClass());
        if (r04 == null) goto L76;
        r04.encode(r8, this);
        return this;
    L76:
        if ((r8 instanceof Enum) == false) goto L79;
        String r89 = ((Enum) r8).name();
        c();
        r32.value(r89);
        return this;
    L79:
        r32.beginObject();
        this.f15409e.encode(r8, this);
        throw null;
    }

    @Override // p3.e
    public final p3.e add(p3.c r22, long r32) {
        String r23 = r22.f14873a;
        c();
        JsonWriter r02 = this.f15406b;
        r02.name(r23);
        c();
        r02.value(r32);
        return this;
    }

    public final e b(Object r32, String r42) {
        boolean r02 = this.f15410f;
        JsonWriter r12 = this.f15406b;
        if (r02 == false) goto L8;
        if (r32 == null) goto L7;
        c();
        r12.name(r42);
        a(r32);
    L7:
        return this;
    L8:
        c();
        r12.name(r42);
        if (r32 != null) goto L11;
        r12.nullValue();
    L12:
        return this;
    L11:
        a(r32);
        goto L12
    }

    public final void c() {
        if (this.f15405a == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
    }

    @Override // p3.e
    public final p3.e add(p3.c r12, Object r22) {
        b(r22, r12.f14873a);
        return this;
    }

    @Override // p3.g
    public final g add(String r22) {
        c();
        this.f15406b.value(r22);
        return this;
    }

    @Override // p3.g
    public final g add(boolean r22) {
        c();
        this.f15406b.value(r22);
        return this;
    }
}
