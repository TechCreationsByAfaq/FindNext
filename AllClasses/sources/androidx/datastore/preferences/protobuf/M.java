package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f9176a = null;

    static {
        char[] r02 = new char[80];
        f9176a = r02;
        Arrays.fill(r02, ' ');
    }

    public static void a(int r32, StringBuilder r42) {
    L2:
        if (r32 <= 0) goto L8;
        int r02 = 80;
        if (r32 > 80) goto L7;
        r02 = r32;
    L7:
        r42.append(f9176a, 0, r02);
        r32 = r32 - r02;
        goto L2
    }

    public static void b(StringBuilder r52, int r6, String r7, Object r8) {
        if ((r8 instanceof List) == false) goto L10;
        Iterator r82 = ((List) r8).iterator();
    L6:
        if (r82.hasNext() == false) goto L8;
        b(r52, r6, r7, r82.next());
        goto L6
    L8:
        return;
    L10:
        if ((r8 instanceof Map) == false) goto L16;
        Iterator r83 = ((Map) r8).entrySet().iterator();
    L13:
        if (r83.hasNext() == false) goto L15;
        b(r52, r6, r7, (Map.Entry) r83.next());
        goto L13
    L15:
        return;
    L16:
        r52.append('\n');
        a(r6, r52);
        if (r7.isEmpty() == true) goto L27;
        StringBuilder r12 = new StringBuilder();
        r12.append(Character.toLowerCase(r7.charAt(0)));
        int r22 = 1;
    L21:
        if (r22 >= r7.length()) goto L26;
        char r32 = r7.charAt(r22);
        if (Character.isUpperCase(r32) == false) goto L25;
        r12.append("_");
    L25:
        r12.append(Character.toLowerCase(r32));
        r22 = r22 + 1;
        goto L21
    L26:
        r7 = r12.toString();
    L27:
        r52.append(r7);
        if ((r8 instanceof String) == false) goto L31;
        r52.append(": \"");
        C0666g r62 = C0666g.f9239c;
        r52.append(D5.b.q(new C0666g(((String) r8).getBytes(AbstractC0682x.f9305a))));
        r52.append('\"');
        return;
    L31:
        if ((r8 instanceof C0666g) == false) goto L34;
        r52.append(": \"");
        r52.append(D5.b.q((C0666g) r8));
        r52.append('\"');
        return;
    L34:
        if ((r8 instanceof AbstractC0680v) == false) goto L37;
        r52.append(" {");
        c((AbstractC0680v) r8, r52, r6 + 2);
        r52.append("\n");
        a(r6, r52);
        r52.append("}");
        return;
    L37:
        if ((r8 instanceof Map.Entry) == false) goto L39;
        r52.append(" {");
        Map.Entry r84 = (Map.Entry) r8;
        int r72 = r6 + 2;
        b(r52, r72, "key", r84.getKey());
        b(r52, r72, "value", r84.getValue());
        r52.append("\n");
        a(r6, r52);
        r52.append("}");
        return;
    L39:
        r52.append(": ");
        r52.append(r8);
    }

    public static void c(AbstractC0680v r20, StringBuilder r21, int r22) {
        HashSet r32 = new HashSet();
        HashMap r42 = new HashMap();
        TreeMap r52 = new TreeMap();
        Method[] r6 = r20.getClass().getDeclaredMethods();
        int r7 = r6.length;
        int r8 = 0;
        int r9 = 0;
    L3:
        int r13 = 3;
        if (r9 >= r7) goto L27;
        Method r14 = r6[r9];
        if (Modifier.isStatic(r14.getModifiers()) == true) goto L26;
        if (r14.getName().length() < 3) goto L26;
        if (r14.getName().startsWith("set") == false) goto L15;
        r32.add(r14.getName());
        goto L26
    L15:
        if (Modifier.isPublic(r14.getModifiers()) == false) goto L26;
        if (r14.getParameterTypes().length != 0) goto L26;
        if (r14.getName().startsWith("has") == false) goto L24;
        r42.put(r14.getName(), r14);
        goto L26
    L24:
        if (r14.getName().startsWith("get") == false) goto L26;
        r52.put(r14.getName(), r14);
    L26:
        r9 = r9 + 1;
        goto L3
    L27:
        Iterator r62 = r52.entrySet().iterator();
    L29:
        if (r62.hasNext() == false) goto L108;
        Map.Entry r72 = (Map.Entry) r62.next();
        String r92 = ((String) r72.getKey()).substring(r13);
        if (r92.endsWith("List") == false) goto L43;
        if (r92.endsWith("OrBuilderList") == true) goto L43;
        if (r92.equals("List") == true) goto L43;
        Method r142 = (Method) r72.getValue();
        if (r142 == null) goto L43;
        if (r142.getReturnType().equals(List.class) == false) goto L43;
        b(r21, r22, r92.substring(0, r92.length() - 4), AbstractC0680v.g(r142, r20, new Object[0]));
    L41:
        r13 = 3;
    L43:
        if (r92.endsWith("Map") == false) goto L56;
        if (r92.equals("Map") == true) goto L56;
        Method r132 = (Method) r72.getValue();
        if (r132 == null) goto L56;
        if (r132.getReturnType().equals(Map.class) == false) goto L56;
        if (r132.isAnnotationPresent(Deprecated.class) == true) goto L56;
        if (Modifier.isPublic(r132.getModifiers()) == false) goto L56;
        b(r21, r22, r92.substring(0, r92.length() - 3), AbstractC0680v.g(r132, r20, new Object[0]));
    L56:
        if (r32.contains("set".concat(r92)) == false) goto L41;
        if (r92.endsWith("Bytes") == true) goto L61;
    L63:
        Method r73 = (Method) r72.getValue();
        Method r133 = (Method) r42.get("has".concat(r92));
        if (r73 == null) goto L41;
        Object r74 = AbstractC0680v.g(r73, r20, new Object[0]);
        if (r133 != null) goto L105;
        boolean r143 = true;
        if ((r74 instanceof Boolean) == false) goto L71;
        boolean r134 = !((Boolean) r74).booleanValue();
    L102:
        if (r134 == false) goto L106;
        r143 = false;
    L106:
        if (r143 == false) goto L41;
        b(r21, r22, r92, r74);
        goto L41
    L71:
        if ((r74 instanceof Integer) == false) goto L76;
        if (((Integer) r74).intValue() != 0) goto L101;
    L74:
        r134 = true;
    L101:
        r134 = false;
        goto L102
    L76:
        if ((r74 instanceof Float) == false) goto L81;
        if (Float.floatToRawIntBits(((Float) r74).floatValue()) != 0) goto L101;
    L81:
        if ((r74 instanceof Double) == false) goto L86;
        if (Double.doubleToRawLongBits(((Double) r74).doubleValue()) != 0) goto L101;
    L86:
        if ((r74 instanceof String) == false) goto L89;
        r134 = r74.equals("");
        goto L102
    L89:
        if ((r74 instanceof C0666g) == false) goto L92;
        r134 = r74.equals(C0666g.f9239c);
        goto L102
    L92:
        if ((r74 instanceof AbstractC0660a) == false) goto L97;
        if (r74 != ((AbstractC0680v) ((AbstractC0680v) ((AbstractC0660a) r74)).e(6))) goto L101;
    L97:
        if ((r74 instanceof Enum) == false) goto L101;
        if (((Enum) r74).ordinal() != 0) goto L101;
    L105:
        r143 = ((Boolean) AbstractC0680v.g(r133, r20, new Object[0])).booleanValue();
        goto L106
    L61:
        if (r52.containsKey("get" + r92.substring(0, r92.length() - 5)) == false) goto L63;
    L108:
        e0 r02 = r20.unknownFields;
        if (r02 != null) goto L111;
        return;
    L111:
        if (r8 >= r02.f9232a) goto L132;
        b(r21, r22, String.valueOf(r02.f9233b[r8] >>> 3), r02.f9234c[r8]);
        r8 = r8 + 1;
        goto L111
    }
}
