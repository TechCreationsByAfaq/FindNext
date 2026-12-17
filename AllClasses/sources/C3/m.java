package C3;

import c3.C0803o;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import t3.C1718f;
import t3.InterfaceC1715c;
import t3.InterfaceC1721i;
import t3.InterfaceC1731s;
import t3.InterfaceC1732t;
import t3.InterfaceC1735w;
import t3.InterfaceC1738z;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Class f934a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f935b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f936c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f937d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f938e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f939f;
    public final HashSet g;

    public m(Class r19) {
        this.f934a = r19;
        r19.isAnnotationPresent(InterfaceC1738z.class);
        r19.isAnnotationPresent(InterfaceC1731s.class);
        this.f935b = new HashMap();
        this.f937d = new HashMap();
        this.f936c = new HashMap();
        this.f938e = new HashMap();
        this.f939f = new HashSet();
        this.g = new HashSet();
        int r32 = 0;
        r19.getDeclaredConstructor(new Class[0]).setAccessible(true);     // Catch: NoSuchMethodException -> L160
    L4:
        Method[] r42 = r19.getMethods();
        int r52 = r42.length;
        int r6 = 0;
    L6:
        if (r6 >= r52) goto L51;
        Method r13 = r42[r6];
        if (r13.getName().startsWith("get") == true) goto L13;
        if (r13.getName().startsWith("is") == true) goto L13;
    L48:
        r6 = r6 + 1;
    L13:
        if (r13.getDeclaringClass().equals(Object.class) == true) goto L48;
        if (Modifier.isPublic(r13.getModifiers()) == false) goto L48;
        if (Modifier.isStatic(r13.getModifiers()) == true) goto L48;
        if (r13.getReturnType().equals(Void.TYPE) == true) goto L48;
        if (r13.getParameterTypes().length != 0) goto L48;
        if (r13.isBridge() == true) goto L48;
        if (r13.isAnnotationPresent(InterfaceC1721i.class) == true) goto L48;
        String r11 = f(r13);
        a(r11);
        r13.setAccessible(true);
        if (this.f936c.containsKey(r11) == true) goto L50;
        this.f936c.put(r11, r13);
        if (r13.isAnnotationPresent(InterfaceC1735w.class) == false) goto L46;
        Class<?> r10 = r13.getReturnType();
        if (r10 != Date.class) goto L40;
    L44:
        this.f939f.add(f(r13));
        goto L46
    L40:
        if (r10 == C0803o.class) goto L44;
        throw new IllegalArgumentException("Method " + r13.getName() + " is annotated with @ServerTimestamp but returns " + r10 + " instead of Date or Timestamp.");
    L46:
        if (r13.isAnnotationPresent(InterfaceC1715c.class) == false) goto L48;
        d("Method", "returns", r13.getReturnType());
        this.g.add(f(r13));
        goto L48
    L50:
        throw new RuntimeException("Found conflicting getters for name " + r13.getName() + " on class " + r19.getName());
    L51:
        Field[] r43 = r19.getFields();
        int r53 = r43.length;
        int r62 = 0;
    L52:
        if (r62 >= r53) goto L74;
        Field r132 = r43[r62];
        if (r132.getDeclaringClass().equals(Object.class) == true) goto L73;
        if (Modifier.isPublic(r132.getModifiers()) == false) goto L73;
        if (Modifier.isStatic(r132.getModifiers()) == true) goto L73;
        if (Modifier.isTransient(r132.getModifiers()) == true) goto L73;
        if (r132.isAnnotationPresent(InterfaceC1721i.class) == true) goto L73;
        String r14 = b(r132);
        if (r14 != null) goto L72;
        r14 = r132.getName();
    L72:
        a(r14);
        c(r132);
    L73:
        r62 = r62 + 1;
        goto L52
    L74:
        HashMap r44 = new HashMap();
        Class r54 = r19;
    L75:
        Method[] r63 = r54.getDeclaredMethods();
        int r133 = r63.length;
        int r142 = r32;
    L76:
        if (r142 >= r133) goto L126;
        Method r15 = r63[r142];
        if (r15.getName().startsWith("set") == true) goto L81;
    L94:
        HashMap r17 = r44;
        Method[] r16 = r63;
    L95:
        int r45 = 0;
    L125:
        r142 = r142 + 1;
        r32 = r45;
        r63 = r16;
        r44 = r17;
        goto L76
    L81:
        if (r15.getDeclaringClass().equals(Object.class) == true) goto L94;
        if (Modifier.isStatic(r15.getModifiers()) == true) goto L94;
        if (r15.getReturnType().equals(Void.TYPE) == false) goto L94;
        if (r15.getParameterTypes().length != 1) goto L94;
        if (r15.isAnnotationPresent(InterfaceC1721i.class) == true) goto L94;
        String r22 = f(r15);
        r16 = r63;
        String r33 = (String) this.f935b.get(r22.toLowerCase(Locale.US));
        if (r33 != null) goto L99;
    L103:
        r17 = r44;
        goto L95
    L99:
        if (r33.equals(r22) == false) goto L124;
        if (r15.isBridge() == false) goto L104;
        r44.put(r22, r15);
        goto L103
    L104:
        Method r34 = (Method) this.f937d.get(r22);
        Method r64 = (Method) r44.get(r22);
        if (r34 != null) goto L113;
        r17 = r44;
        r15.setAccessible(true);
        this.f937d.put(r22, r15);
        if (r15.isAnnotationPresent(InterfaceC1735w.class) == true) goto L112;
        if (r15.isAnnotationPresent(InterfaceC1715c.class) == false) goto L95;
        r45 = 0;
        d("Method", "accepts", r15.getParameterTypes()[0]);
        this.g.add(f(r15));
        goto L125
    L112:
        throw new IllegalArgumentException("Method " + r15.getName() + " is annotated with @ServerTimestamp but should not be. @ServerTimestamp can only be applied to fields and getters, not setters.");
    L113:
        r17 = r44;
        r45 = 0;
        if (e(r15, r34) == true) goto L125;
        if (r64 == null) goto L118;
        if (e(r15, r64) == true) goto L125;
    L118:
        if (r54 != r19) goto L122;
        throw new RuntimeException("Class " + r19.getName() + " has multiple setter overloads with name " + r15.getName());
    L122:
        throw new RuntimeException("Found conflicting setters with name: " + r15.getName() + " (conflicts with " + r34.getName() + " defined on " + r34.getDeclaringClass().getName() + ")");
    L124:
        throw new RuntimeException("Found setter on " + r54.getName() + " with invalid case-sensitive name: " + r15.getName());
    L126:
        HashMap r172 = r44;
        int r46 = r32;
        Field[] r23 = r54.getDeclaredFields();
        int r35 = r23.length;
        int r65 = r46;
    L127:
        if (r65 >= r35) goto L139;
        Field r134 = r23[r65];
        String r143 = b(r134);
        if (r143 != null) goto L133;
        r143 = r134.getName();
    L133:
        if (this.f935b.containsKey(r143.toLowerCase(Locale.US)) == false) goto L138;
        if (this.f938e.containsKey(r143) == true) goto L138;
        r134.setAccessible(true);
        this.f938e.put(r143, r134);
        c(r134);
    L138:
        r65 = r65 + 1;
        goto L127
    L139:
        r54 = r54.getSuperclass();
        if (r54 == null) goto L146;
        if (r54.equals(Object.class) == true) goto L146;
        r44 = r172;
        r32 = 0;
    L146:
        if (this.f935b.isEmpty() == true) goto L159;
        Iterator r24 = this.g.iterator();
    L149:
        if (r24.hasNext() == false) goto L157;
        String r36 = (String) r24.next();
        if (this.f937d.containsKey(r36) == true) goto L149;
        if (this.f938e.containsKey(r36) == true) goto L149;
        StringBuilder r37 = S0.r.v("@DocumentId is annotated on property ", r36, " of class ");
        r37.append(r19.getName());
        r37.append(" but no field or public setter was found");
        throw new RuntimeException(r37.toString());
    L157:
        return;
    L159:
        throw new RuntimeException("No properties to serialize found on class ".concat(r19.getName()));
    }

    public static String b(AccessibleObject r22) {
        if (r22.isAnnotationPresent(InterfaceC1732t.class) == true) goto L5;
        return null;
    L5:
        return ((InterfaceC1732t) r22.getAnnotation(InterfaceC1732t.class)).value();
    }

    public static void d(String r22, String r32, Class r42) {
        if (r42 != String.class) goto L5;
        return;
    L5:
        if (r42 != C1718f.class) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(r22 + " is annotated with @DocumentId but " + r32 + " " + r42 + " instead of String or DocumentReference.");
    }

    public static boolean e(Method r6, Method r7) {
        o.a("Expected override from a base class", r6.getDeclaringClass().isAssignableFrom(r7.getDeclaringClass()));
        Class<?> r02 = r6.getReturnType();
        Class r12 = Void.TYPE;
        o.a("Expected void return type", r02.equals(r12));
        o.a("Expected void return type", r7.getReturnType().equals(r12));
        Class<?>[] r03 = r6.getParameterTypes();
        Class<?>[] r13 = r7.getParameterTypes();
        if (r03.length != 1) goto L5;
        boolean r22 = true;
    L6:
        o.a("Expected exactly one parameter", r22);
        if (r13.length != 1) goto L9;
        boolean r23 = true;
    L10:
        o.a("Expected exactly one parameter", r23);
        if (r6.getName().equals(r7.getName()) == true) goto L13;
        return false;
    L13:
        if (r03[0].equals(r13[0]) == true) goto L15;
        return false;
    L15:
        return true;
    L9:
        r23 = false;
        goto L10
    L5:
        r22 = false;
        goto L6
    }

    public static String f(Method r6) {
        String r02 = b(r6);
        if (r02 != null) goto L28;
        String r62 = r6.getName();
        String[] r03 = {"get", "set", "is"};
        String r12 = null;
        int r22 = 0;
        int r32 = 0;
    L7:
        if (r32 >= 3) goto L12;
        String r42 = r03[r32];
        if (r62.startsWith(r42) == false) goto L11;
        r12 = r42;
    L11:
        r32 = r32 + 1;
        goto L7
    L12:
        if (r12 == null) goto L22;
        char[] r63 = r62.substring(r12.length()).toCharArray();
    L15:
        if (r22 >= r63.length) goto L20;
        if (Character.isUpperCase(r63[r22]) == false) goto L20;
        r63[r22] = Character.toLowerCase(r63[r22]);
        r22 = r22 + 1;
    L20:
        return new String(r63);
    L22:
        throw new IllegalArgumentException(f5.f.r("Unknown Bean prefix for method: ", r62));
    L28:
        return r02;
    }

    public final void a(String r52) {
        Locale r02 = Locale.US;
        String r12 = (String) this.f935b.put(r52.toLowerCase(r02), r52);
        if (r12 != null) goto L5;
        return;
    L5:
        if (r52.equals(r12) == false) goto L8;
        return;
    L8:
        throw new RuntimeException("Found two getters or fields with conflicting case sensitivity for property: " + r52.toLowerCase(r02));
    }

    public final void c(Field r52) {
        if (r52.isAnnotationPresent(InterfaceC1735w.class) == false) goto L17;
        Class<?> r02 = r52.getType();
        if (r02 != Date.class) goto L7;
    L11:
        String r03 = b(r52);
        if (r03 != null) goto L15;
        r03 = r52.getName();
    L15:
        this.f939f.add(r03);
        goto L17
    L7:
        if (r02 == C0803o.class) goto L11;
        throw new IllegalArgumentException("Field " + r52.getName() + " is annotated with @ServerTimestamp but is " + r02 + " instead of Date or Timestamp.");
    L17:
        if (r52.isAnnotationPresent(InterfaceC1715c.class) == false) goto L24;
        d("Field", "is", r52.getType());
        String r04 = b(r52);
        if (r04 != null) goto L22;
        r04 = r52.getName();
    L22:
        this.g.add(r04);
        return;
    }
}
