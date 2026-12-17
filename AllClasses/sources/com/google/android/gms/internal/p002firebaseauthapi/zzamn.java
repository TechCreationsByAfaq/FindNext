package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzalf;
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
final class zzamn {
    private static final char[] zza = null;

    static {
        char[] r02 = new char[80];
        zza = r02;
        Arrays.fill(r02, ' ');
    }

    public static String zza(zzamm r22, String r32) {
        StringBuilder r02 = new StringBuilder();
        r02.append("# ");
        r02.append(r32);
        zza(r22, r02, 0);
        return r02.toString();
    }

    private static void zza(int r32, StringBuilder r42) {
    L2:
        if (r32 <= 0) goto L8;
        char[] r02 = zza;
        if (r32 <= r02.length) goto L6;
        int r12 = r02.length;
    L7:
        r42.append(r02, 0, r12);
        r32 = r32 - r12;
        goto L2
    L6:
        r12 = r32;
        goto L7
    }

    public static void zza(StringBuilder r42, int r52, String r6, Object r7) {
        if ((r7 instanceof List) == false) goto L10;
        Iterator r72 = ((List) r7).iterator();
    L6:
        if (r72.hasNext() == false) goto L8;
        zza(r42, r52, r6, r72.next());
        goto L6
    L8:
        return;
    L10:
        if ((r7 instanceof Map) == false) goto L16;
        Iterator r73 = ((Map) r7).entrySet().iterator();
    L13:
        if (r73.hasNext() == false) goto L15;
        zza(r42, r52, r6, (Map.Entry) r73.next());
        goto L13
    L15:
        return;
    L16:
        r42.append('\n');
        zza(r52, r42);
        if (r6.isEmpty() == true) goto L27;
        StringBuilder r02 = new StringBuilder();
        r02.append(Character.toLowerCase(r6.charAt(0)));
        int r12 = 1;
    L21:
        if (r12 >= r6.length()) goto L26;
        char r22 = r6.charAt(r12);
        if (Character.isUpperCase(r22) == false) goto L25;
        r02.append("_");
    L25:
        r02.append(Character.toLowerCase(r22));
        r12 = r12 + 1;
        goto L21
    L26:
        r6 = r02.toString();
    L27:
        r42.append(r6);
        if ((r7 instanceof String) == false) goto L32;
        r42.append(": \"");
        r42.append(zzann.zza(zzajv.zza((String) r7)));
        r42.append('\"');
        return;
    L32:
        if ((r7 instanceof zzajv) == false) goto L36;
        r42.append(": \"");
        r42.append(zzann.zza((zzajv) r7));
        r42.append('\"');
        return;
    L36:
        if ((r7 instanceof zzalf) == false) goto L40;
        r42.append(" {");
        zza((zzalf) r7, r42, r52 + 2);
        r42.append("\n");
        zza(r52, r42);
        r42.append("}");
        return;
    L40:
        if ((r7 instanceof Map.Entry) == false) goto L43;
        r42.append(" {");
        Map.Entry r74 = (Map.Entry) r7;
        int r62 = r52 + 2;
        zza(r42, r62, "key", r74.getKey());
        zza(r42, r62, "value", r74.getValue());
        r42.append("\n");
        zza(r52, r42);
        r42.append("}");
        return;
    L43:
        r42.append(": ");
        r42.append(r7);
    }

    private static void zza(zzamm r20, StringBuilder r21, int r22) {
        HashSet r32 = new HashSet();
        HashMap r42 = new HashMap();
        TreeMap r52 = new TreeMap();
        Method[] r6 = r20.getClass().getDeclaredMethods();
        int r7 = r6.length;
        int r9 = 0;
    L3:
        int r13 = 3;
        if (r9 >= r7) goto L23;
        Method r14 = r6[r9];
        if (Modifier.isStatic(r14.getModifiers()) == true) goto L22;
        if (r14.getName().length() < 3) goto L22;
        if (r14.getName().startsWith("set") == false) goto L13;
        r32.add(r14.getName());
        goto L22
    L13:
        if (Modifier.isPublic(r14.getModifiers()) == false) goto L22;
        if (r14.getParameterTypes().length != 0) goto L22;
        if (r14.getName().startsWith("has") == false) goto L20;
        r42.put(r14.getName(), r14);
        goto L22
    L20:
        if (r14.getName().startsWith("get") == false) goto L22;
        r52.put(r14.getName(), r14);
    L22:
        r9 = r9 + 1;
        goto L3
    L23:
        Iterator r62 = r52.entrySet().iterator();
    L25:
        if (r62.hasNext() == false) goto L105;
        Map.Entry r72 = (Map.Entry) r62.next();
        String r92 = ((String) r72.getKey()).substring(r13);
        if (r92.endsWith("List") == false) goto L38;
        if (r92.endsWith("OrBuilderList") == true) goto L38;
        if (r92.equals("List") == true) goto L38;
        Method r142 = (Method) r72.getValue();
        if (r142 == null) goto L38;
        if (r142.getReturnType().equals(List.class) == false) goto L38;
        zza(r21, r22, r92.substring(0, r92.length() - 4), zzalf.zza(r142, r20, new Object[0]));
        r13 = 3;
    L38:
        if (r92.endsWith("Map") == true) goto L40;
    L51:
        int r143 = 3;
        if (r32.contains("set".concat(r92)) == true) goto L54;
    L50:
        r13 = r143;
        goto L25
    L54:
        if (r92.endsWith("Bytes") == true) goto L56;
    L57:
        Method r73 = (Method) r72.getValue();
        Method r132 = (Method) r42.get("has".concat(r92));
        if (r73 == null) goto L50;
        Object r74 = zzalf.zza(r73, r20, new Object[0]);
        if (r132 != null) goto L101;
        boolean r15 = true;
        if ((r74 instanceof Boolean) == false) goto L68;
        if (((Boolean) r74).booleanValue() == true) goto L66;
    L65:
        boolean r133 = true;
    L98:
        if (r133 == false) goto L102;
        r15 = false;
    L102:
        if (r15 == false) goto L50;
        zza(r21, r22, r92, r74);
    L66:
        r133 = false;
        goto L98
    L68:
        if ((r74 instanceof Integer) == false) goto L73;
        if (((Integer) r74).intValue() != 0) goto L66;
    L73:
        if ((r74 instanceof Float) == false) goto L78;
        if (Float.floatToRawIntBits(((Float) r74).floatValue()) != 0) goto L66;
    L78:
        if ((r74 instanceof Double) == false) goto L83;
        if (Double.doubleToRawLongBits(((Double) r74).doubleValue()) != 0) goto L66;
    L83:
        if ((r74 instanceof String) == false) goto L86;
        r133 = r74.equals("");
        goto L98
    L86:
        if ((r74 instanceof zzajv) == false) goto L89;
        r133 = r74.equals(zzajv.zza);
        goto L98
    L89:
        if ((r74 instanceof zzamm) == false) goto L94;
        if (r74 != ((zzamm) r74).zzs()) goto L66;
    L94:
        if ((r74 instanceof Enum) == false) goto L66;
        if (((Enum) r74).ordinal() != 0) goto L66;
    L101:
        r15 = ((Boolean) zzalf.zza(r132, r20, new Object[0])).booleanValue();
        goto L102
    L56:
        if (r52.containsKey("get" + r92.substring(0, r92.length() - 5)) == true) goto L50;
    L40:
        if (r92.equals("Map") == true) goto L51;
        Method r134 = (Method) r72.getValue();
        if (r134 == null) goto L51;
        if (r134.getReturnType().equals(Map.class) == false) goto L51;
        if (r134.isAnnotationPresent(Deprecated.class) == true) goto L51;
        if (Modifier.isPublic(r134.getModifiers()) == false) goto L51;
        r143 = 3;
        zza(r21, r22, r92.substring(0, r92.length() - 3), zzalf.zza(r134, r20, new Object[0]));
        goto L50
    L105:
        if ((r20 instanceof zzalf.zzd) == false) goto L111;
        Iterator<Map.Entry<T, Object>> r33 = ((zzalf.zzd) r20).zzc.zzd();
        if (r33.hasNext() == false) goto L111;
        zzalf.zzc r02 = (zzalf.zzc) ((Map.Entry) r33.next()).getKey();
        throw new NoSuchMethodError();
    L111:
        zzanx r03 = ((zzalf) r20).zzb;
        if (r03 == null) goto L134;
        r03.zza(r21, r22);
        return;
    }
}
