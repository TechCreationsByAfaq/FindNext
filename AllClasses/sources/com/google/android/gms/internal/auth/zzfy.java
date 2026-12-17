package com.google.android.gms.internal.auth;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes.dex */
final class zzfy {
    public static String zza(zzfw r22, String r32) {
        StringBuilder r02 = new StringBuilder();
        r02.append("# ");
        r02.append(r32);
        zzd(r22, r02, 0);
        return r02.toString();
    }

    public static final void zzb(StringBuilder r6, int r7, String r8, Object r9) {
        if ((r9 instanceof List) == false) goto L10;
        Iterator r92 = ((List) r9).iterator();
    L6:
        if (r92.hasNext() == false) goto L8;
        zzb(r6, r7, r8, r92.next());
        goto L6
    L8:
        return;
    L10:
        if ((r9 instanceof Map) == false) goto L16;
        Iterator r93 = ((Map) r9).entrySet().iterator();
    L13:
        if (r93.hasNext() == false) goto L15;
        zzb(r6, r7, r8, (Map.Entry) r93.next());
        goto L13
    L15:
        return;
    L16:
        r6.append('\n');
        int r02 = 0;
        int r12 = 0;
    L18:
        if (r12 >= r7) goto L20;
        r6.append(' ');
        r12 = r12 + 1;
        goto L18
    L20:
        r6.append(r8);
        if ((r9 instanceof String) == false) goto L25;
        r6.append(": \"");
        r6.append(zzgw.zza(zzee.zzl((String) r9)));
        r6.append('\"');
        return;
    L25:
        if ((r9 instanceof zzee) == false) goto L29;
        r6.append(": \"");
        r6.append(zzgw.zza((zzee) r9));
        r6.append('\"');
        return;
    L29:
        if ((r9 instanceof zzeu) == false) goto L36;
        r6.append(" {");
        zzd((zzeu) r9, r6, r7 + 2);
        r6.append("\n");
    L31:
        if (r02 >= r7) goto L33;
        r6.append(' ');
        r02 = r02 + 1;
        goto L31
    L33:
        r6.append("}");
        return;
    L36:
        if ((r9 instanceof Map.Entry) == false) goto L42;
        r6.append(" {");
        Map.Entry r94 = (Map.Entry) r9;
        int r82 = r7 + 2;
        zzb(r6, r82, "key", r94.getKey());
        zzb(r6, r82, "value", r94.getValue());
        r6.append("\n");
    L38:
        if (r02 >= r7) goto L40;
        r6.append(' ');
        r02 = r02 + 1;
        goto L38
    L40:
        r6.append("}");
        return;
    L42:
        r6.append(": ");
        r6.append(r9);
    }

    private static final String zzc(String r42) {
        StringBuilder r02 = new StringBuilder();
        int r12 = 0;
    L4:
        if (r12 >= r42.length()) goto L10;
        char r22 = r42.charAt(r12);
        if (Character.isUpperCase(r22) == false) goto L8;
        r02.append("_");
    L8:
        r02.append(Character.toLowerCase(r22));
        r12 = r12 + 1;
        goto L4
    L10:
        return r02.toString();
    }

    private static void zzd(zzfw r12, StringBuilder r13, int r14) {
        HashMap r02 = new HashMap();
        HashMap r15 = new HashMap();
        TreeSet r22 = new TreeSet();
        Method[] r32 = r12.getClass().getDeclaredMethods();
        int r42 = r32.length;
        int r6 = 0;
    L4:
        if (r6 >= r42) goto L11;
        Method r8 = r32[r6];
        r15.put(r8.getName(), r8);
        if (r8.getParameterTypes().length != 0) goto L10;
        r02.put(r8.getName(), r8);
        if (r8.getName().startsWith("get") == false) goto L10;
        r22.add(r8.getName());
    L10:
        r6 = r6 + 1;
        goto L4
    L11:
        Iterator r23 = r22.iterator();
    L13:
        if (r23.hasNext() == false) goto L94;
        String r33 = (String) r23.next();
        if (r33.startsWith("get") == false) goto L17;
        String r43 = r33.substring(3);
    L19:
        if (r43.endsWith("List") == false) goto L30;
        if (r43.endsWith("OrBuilderList") == true) goto L30;
        if (r43.equals("List") == true) goto L30;
        String r62 = String.valueOf(r43.substring(0, 1).toLowerCase()).concat(String.valueOf(r43.substring(1, r43.length() - 4)));
        Method r82 = (Method) r02.get(r33);
        if (r82 == null) goto L30;
        if (r82.getReturnType().equals(List.class) == false) goto L30;
        zzb(r13, r14, zzc(r62), zzeu.zze(r82, r12, new Object[0]));
    L30:
        if (r43.endsWith("Map") == false) goto L43;
        if (r43.equals("Map") == true) goto L43;
        String r63 = String.valueOf(r43.substring(0, 1).toLowerCase()).concat(String.valueOf(r43.substring(1, r43.length() - 3)));
        Method r34 = (Method) r02.get(r33);
        if (r34 == null) goto L43;
        if (r34.getReturnType().equals(Map.class) == false) goto L43;
        if (r34.isAnnotationPresent(Deprecated.class) == true) goto L43;
        if (Modifier.isPublic(r34.getModifiers()) == false) goto L43;
        zzb(r13, r14, zzc(r63), zzeu.zze(r34, r12, new Object[0]));
    L43:
        if (((Method) r15.get("set".concat(r43))) == null) goto L13;
        if (r43.endsWith("Bytes") == false) goto L48;
        if (r02.containsKey("get".concat(String.valueOf(r43.substring(0, r43.length() - 5)))) == true) goto L13;
    L48:
        String r35 = String.valueOf(r43.substring(0, 1).toLowerCase()).concat(String.valueOf(r43.substring(1)));
        Method r64 = (Method) r02.get("get".concat(r43));
        Method r44 = (Method) r02.get("has".concat(r43));
        if (r64 == null) goto L13;
        Object r65 = zzeu.zze(r64, r12, new Object[0]);
        if (r44 == null) goto L53;
        if (((Boolean) zzeu.zze(r44, r12, new Object[0])).booleanValue() == false) goto L13;
    L92:
        zzb(r13, r14, zzc(r35), r65);
        goto L13
    L53:
        if ((r65 instanceof Boolean) == true) goto L55;
        if ((r65 instanceof Integer) == true) goto L60;
        if ((r65 instanceof Float) == true) goto L65;
        if ((r65 instanceof Double) == true) goto L70;
        if ((r65 instanceof String) == true) goto L74;
        if ((r65 instanceof zzee) == true) goto L77;
        if ((r65 instanceof zzfw) == true) goto L83;
        if ((r65 instanceof Enum) == false) goto L92;
        if (((Enum) r65).ordinal() == 0) goto L13;
    L83:
        if (r65 == ((zzfw) r65).zzh()) goto L13;
    L77:
        boolean r45 = r65.equals(zzee.zzb);
    L78:
        if (r45 == true) goto L13;
    L74:
        r45 = r65.equals("");
        goto L78
    L70:
        if (Double.doubleToRawLongBits(((Double) r65).doubleValue()) == 0) goto L13;
    L65:
        if (Float.floatToRawIntBits(((Float) r65).floatValue()) == 0) goto L13;
    L60:
        if (((Integer) r65).intValue() == 0) goto L13;
    L55:
        if (((Boolean) r65).booleanValue() == false) goto L13;
    L17:
        r43 = r33;
        goto L19
    L94:
        if ((r12 instanceof zzet) == true) goto L99;
        zzgz r122 = ((zzeu) r12).zzc;
        if (r122 == null) goto L162;
        r122.zze(r13, r14);
        return;
    L162:
        return;
    L99:
        zzet r123 = (zzet) r12;
        throw null;
    }
}
