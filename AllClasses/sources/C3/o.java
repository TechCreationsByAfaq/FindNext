package C3;

import A.AbstractC0028w;
import android.net.Uri;
import c3.C0803o;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import t3.AbstractC1725m;
import t3.C1712A;
import t3.C1713a;
import t3.C1718f;
import t3.C1730r;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f944a = null;

    static {
        f944a = new ConcurrentHashMap();
    }

    public static void a(String r12, boolean r22) {
        if (r22 == false) goto L5;
        return;
    L5:
        throw new RuntimeException("Hard assert failed: ".concat(r12));
    }

    public static Object b(Object r9, n r10) {
        int r12 = r10.f941a;
        if (r12 > 500) goto L130;
        if (r9 != null) goto L8;
        return null;
    L8:
        if ((r9 instanceof Number) == false) goto L22;
        if ((r9 instanceof Long) == false) goto L12;
    L20:
        return r9;
    L12:
        if ((r9 instanceof Integer) == true) goto L20;
        if ((r9 instanceof Double) == true) goto L20;
        if ((r9 instanceof Float) == true) goto L20;
        throw c(r10, "Numbers of type " + r9.getClass().getSimpleName() + " are not supported, please use an int, long, float or double");
    L22:
        if ((r9 instanceof String) == false) goto L25;
        return r9;
    L25:
        if ((r9 instanceof Boolean) == false) goto L28;
        return r9;
    L28:
        if ((r9 instanceof Character) == true) goto L128;
        if ((r9 instanceof Map) == false) goto L40;
        HashMap r02 = new HashMap();
        Iterator r92 = ((Map) r9).entrySet().iterator();
    L33:
        if (r92.hasNext() == false) goto L39;
        Map.Entry r22 = (Map.Entry) r92.next();
        Object r32 = r22.getKey();
        if ((r32 instanceof String) == false) goto L38;
        String r33 = (String) r32;
        r02.put(r33, b(r22.getValue(), new n(r10, r33, r12 + 1)));
        goto L33
    L38:
        throw c(r10, "Maps with non-string keys are not supported");
    L39:
        return r02;
    L40:
        int r23 = 0;
        if ((r9 instanceof Collection) == false) goto L52;
        if ((r9 instanceof List) == false) goto L50;
        List r93 = (List) r9;
        ArrayList r03 = new ArrayList(r93.size());
    L46:
        if (r23 >= r93.size()) goto L48;
        r03.add(b(r93.get(r23), new n(r10, AbstractC0028w.o("[", r23, "]"), r12 + 1)));
        r23 = r23 + 1;
        goto L46
    L48:
        return r03;
    L50:
        throw c(r10, "Serializing Collections is not supported, please use Lists instead");
    L52:
        if (r9.getClass().isArray() == true) goto L126;
        if ((r9 instanceof Enum) == false) goto L63;
        String r102 = ((Enum) r9).name();
        Field r94 = r9.getClass().getField(r102);     // Catch: NoSuchFieldException -> L61
        String r04 = m.b(r94);     // Catch: NoSuchFieldException -> L61
        if (r04 != null) goto L146;
        return r94.getName();
    L146:
        return r04;
    L61:
        return r102;
    L63:
        if ((r9 instanceof Date) == false) goto L65;
        return r9;
    L65:
        if ((r9 instanceof C0803o) == false) goto L67;
        return r9;
    L67:
        if ((r9 instanceof C1730r) == false) goto L69;
        return r9;
    L69:
        if ((r9 instanceof C1713a) == false) goto L71;
        return r9;
    L71:
        if ((r9 instanceof C1718f) == false) goto L73;
        return r9;
    L73:
        if ((r9 instanceof AbstractC1725m) == false) goto L75;
        return r9;
    L75:
        if ((r9 instanceof C1712A) == false) goto L78;
        return r9;
    L78:
        if ((r9 instanceof Uri) == true) goto L124;
        if ((r9 instanceof URI) == true) goto L124;
        if ((r9 instanceof URL) == true) goto L124;
        Class<?> r05 = r9.getClass();
        ConcurrentHashMap r34 = f944a;
        m r42 = (m) r34.get(r05);
        if (r42 != null) goto L87;
        r42 = new m(r05);
        r34.put(r05, r42);
    L87:
        Class<?> r06 = r9.getClass();
        Class r35 = r42.f934a;
        if (r35.isAssignableFrom(r06) == false) goto L122;
        HashMap r07 = new HashMap();
        Iterator r36 = r42.f935b.values().iterator();
    L91:
        if (r36.hasNext() == false) goto L120;
        String r52 = (String) r36.next();
        if (r42.g.contains(r52) == true) goto L91;
        HashMap r6 = r42.f936c;
        if (r6.containsKey(r52) == true) goto L135;
        Field r62 = (Field) r42.f938e.get(r52);
        if (r62 == null) goto L119;
        Object r63 = r62.get(r9);     // Catch: IllegalAccessException -> L115
    L110:
        if (r42.f939f.contains(r52) == false) goto L113;
        if (r63 != null) goto L113;
        Object r64 = AbstractC1725m.f15555a;
    L114:
        r07.put(r52, r64);
    L113:
        r64 = b(r63, new n(r10, r52, r12 + 1));
    L115:
        e = move-exception;
        throw new RuntimeException(e);
    L119:
        throw new IllegalStateException(f5.f.r("Bean property without field or getter: ", r52));
    L135:
        r63 = ((Method) r6.get(r52)).invoke(r9, new Object[0]);     // Catch: InvocationTargetException -> L100 IllegalAccessException -> L103
    L103:
        e = move-exception;
        throw new RuntimeException(e);
    L100:
        e = move-exception;
        throw new RuntimeException(e);
    L120:
        return r07;
    L122:
        throw new IllegalArgumentException("Can't serialize object of class " + r9.getClass() + " with BeanMapper for class " + r35);
    L124:
        return r9.toString();
    L126:
        throw c(r10, "Serializing Arrays is not supported, please use Lists instead");
    L128:
        throw c(r10, "Characters are not supported, please use Strings");
    L130:
        throw c(r10, "Exceeded maximum depth of 500, which likely indicates there's an object cycle");
    }

    public static IllegalArgumentException c(n r12, String r22) {
        String r23 = "Could not serialize object. ".concat(r22);
        if (r12.f941a <= 0) goto L6;
        r23 = r23 + " (found in field '" + r12.toString() + "')";
    L6:
        return new IllegalArgumentException(r23);
    }
}
