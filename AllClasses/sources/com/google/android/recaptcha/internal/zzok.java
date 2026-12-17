package com.google.android.recaptcha.internal;

import A.AbstractC0028w;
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
final class zzok {
    private static final char[] zza = null;

    static {
        char[] r02 = new char[80];
        zza = r02;
        Arrays.fill(r02, ' ');
    }

    public static String zza(zzoi r22, String r32) {
        StringBuilder r02 = new StringBuilder();
        r02.append("# ");
        r02.append(r32);
        zzd(r22, r02, 0);
        return r02.toString();
    }

    public static void zzb(StringBuilder r42, int r52, String r6, Object r7) {
        if ((r7 instanceof List) == false) goto L9;
        Iterator r72 = ((List) r7).iterator();
    L6:
        if (r72.hasNext() == false) goto L14;
        zzb(r42, r52, r6, r72.next());
        goto L6
    L14:
        return;
    L9:
        if ((r7 instanceof Map) == false) goto L15;
        Iterator r73 = ((Map) r7).entrySet().iterator();
    L12:
        if (r73.hasNext() == false) goto L48;
        zzb(r42, r52, r6, (Map.Entry) r73.next());
        goto L12
    L48:
        return;
    L15:
        r42.append('\n');
        zzc(r52, r42);
        if (r6.isEmpty() == true) goto L25;
        StringBuilder r02 = new StringBuilder();
        r02.append(Character.toLowerCase(r6.charAt(0)));
        int r12 = 1;
    L19:
        if (r12 >= r6.length()) goto L24;
        char r22 = r6.charAt(r12);
        if (Character.isUpperCase(r22) == false) goto L23;
        r02.append("_");
    L23:
        r02.append(Character.toLowerCase(r22));
        r12 = r12 + 1;
        goto L19
    L24:
        r6 = r02.toString();
    L25:
        r42.append(r6);
        if ((r7 instanceof String) == false) goto L30;
        r42.append(": \"");
        r42.append(zzpg.zza(new zzlc(((String) r7).getBytes(zznl.zza))));
        r42.append('\"');
        return;
    L30:
        if ((r7 instanceof zzle) == false) goto L34;
        r42.append(": \"");
        r42.append(zzpg.zza((zzle) r7));
        r42.append('\"');
        return;
    L34:
        if ((r7 instanceof zznd) == false) goto L38;
        r42.append(" {");
        zznd r74 = (zznd) r7;
        zzd(r74, r42, r52 + 2);
        r42.append("\n");
        zzc(r52, r42);
        r42.append("}");
        return;
    L38:
        if ((r7 instanceof Map.Entry) == false) goto L41;
        int r62 = r52 + 2;
        r42.append(" {");
        Map.Entry r75 = (Map.Entry) r7;
        zzb(r42, r62, "key", r75.getKey());
        zzb(r42, r62, "value", r75.getValue());
        r42.append("\n");
        zzc(r52, r42);
        r42.append("}");
        return;
    L41:
        r42.append(": ");
        r42.append(r7);
    }

    private static void zzc(int r32, StringBuilder r42) {
    L2:
        if (r32 <= 0) goto L8;
        int r02 = 80;
        if (r32 > 80) goto L7;
        r02 = r32;
    L7:
        r42.append(zza, 0, r02);
        r32 = r32 - r02;
        goto L2
    }

    private static void zzd(zzoi r18, StringBuilder r19, int r20) {
        HashSet r32 = new HashSet();
        HashMap r42 = new HashMap();
        TreeMap r52 = new TreeMap();
        Method[] r6 = r18.getClass().getDeclaredMethods();
        int r7 = r6.length;
        int r9 = 0;
    L3:
        int r13 = 3;
        if (r9 >= r7) goto L24;
        Method r14 = r6[r9];
        if (Modifier.isStatic(r14.getModifiers()) == true) goto L23;
        if (r14.getName().length() < 3) goto L23;
        if (r14.getName().startsWith("set") == false) goto L14;
        r32.add(r14.getName());
        goto L23
    L14:
        if (Modifier.isPublic(r14.getModifiers()) == false) goto L23;
        if (r14.getParameterTypes().length != 0) goto L23;
        if (r14.getName().startsWith("has") == false) goto L21;
        r42.put(r14.getName(), r14);
        goto L23
    L21:
        if (r14.getName().startsWith("get") == false) goto L23;
        r52.put(r14.getName(), r14);
    L23:
        r9 = r9 + 1;
        goto L3
    L24:
        Iterator r62 = r52.entrySet().iterator();
    L26:
        if (r62.hasNext() == false) goto L104;
        Map.Entry r72 = (Map.Entry) r62.next();
        String r92 = ((String) r72.getKey()).substring(r13);
        if (r92.endsWith("List") == false) goto L40;
        if (r92.endsWith("OrBuilderList") == true) goto L40;
        if (r92.equals("List") == true) goto L40;
        Method r142 = (Method) r72.getValue();
        if (r142 == null) goto L40;
        if (r142.getReturnType().equals(List.class) == false) goto L40;
        zzb(r19, r20, r92.substring(0, r92.length() - 4), zznd.zzE(r142, r18, new Object[0]));
    L38:
        r13 = 3;
    L40:
        if (r92.endsWith("Map") == false) goto L53;
        if (r92.equals("Map") == true) goto L53;
        Method r132 = (Method) r72.getValue();
        if (r132 == null) goto L53;
        if (r132.getReturnType().equals(Map.class) == false) goto L53;
        if (r132.isAnnotationPresent(Deprecated.class) == true) goto L53;
        if (Modifier.isPublic(r132.getModifiers()) == false) goto L53;
        zzb(r19, r20, r92.substring(0, r92.length() - 3), zznd.zzE(r132, r18, new Object[0]));
    L53:
        if (r32.contains("set".concat(r92)) == false) goto L38;
        if (r92.endsWith("Bytes") == true) goto L57;
    L58:
        Method r73 = (Method) r72.getValue();
        Method r133 = (Method) r42.get("has".concat(r92));
        if (r73 == null) goto L38;
        Object r74 = zznd.zzE(r73, r18, new Object[0]);
        if (r133 != null) goto L101;
        if ((r74 instanceof Boolean) == false) goto L68;
        if (((Boolean) r74).booleanValue() == false) goto L38;
    L102:
        zzb(r19, r20, r92, r74);
        goto L38
    L68:
        if ((r74 instanceof Integer) == false) goto L73;
        if (((Integer) r74).intValue() == 0) goto L38;
    L73:
        if ((r74 instanceof Float) == false) goto L78;
        if (Float.floatToRawIntBits(((Float) r74).floatValue()) == 0) goto L38;
    L78:
        if ((r74 instanceof Double) == false) goto L83;
        if (Double.doubleToRawLongBits(((Double) r74).doubleValue()) == 0) goto L38;
    L83:
        if ((r74 instanceof String) == false) goto L86;
        boolean r134 = r74.equals("");
    L88:
        if (r134 == true) goto L38;
    L86:
        if ((r74 instanceof zzle) == false) goto L91;
        r134 = r74.equals(zzle.zzb);
        goto L88
    L91:
        if ((r74 instanceof zzoi) == false) goto L96;
        if (r74 == ((zzoi) r74).zzm()) goto L38;
    L96:
        if ((r74 instanceof Enum) == false) goto L102;
        if (((Enum) r74).ordinal() == 0) goto L38;
    L101:
        if (((Boolean) zznd.zzE(r133, r18, new Object[0])).booleanValue() == false) goto L38;
    L57:
        if (r52.containsKey("get".concat(String.valueOf(r92.substring(0, r92.length() - 5)))) == true) goto L38;
    L104:
        if ((r18 instanceof zzna) == false) goto L109;
        Iterator r33 = ((zzna) r18).zzb.zzf();
    L107:
        if (r33.hasNext() == false) goto L109;
        Map.Entry r43 = (Map.Entry) r33.next();
        zzb(r19, r20, AbstractC0028w.o("[", ((zznb) r43.getKey()).zza, "]"), r43.getValue());
    L109:
        zzpm r02 = ((zznd) r18).zzc;
        if (r02 == null) goto L138;
        r02.zzi(r19, r20);
        return;
    }
}
