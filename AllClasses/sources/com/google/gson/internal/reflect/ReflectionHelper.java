package com.google.gson.internal.reflect;

import S0.r;
import com.google.gson.JsonIOException;
import com.google.gson.internal.TroubleshootingGuide;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* loaded from: classes.dex */
public class ReflectionHelper {
    private static final RecordHelper RECORD_HELPER = null;

    /* renamed from: com.google.gson.internal.reflect.ReflectionHelper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static abstract class RecordHelper {
        private RecordHelper() {
        }

        public abstract Method getAccessor(Class<?> r12, Field r22);

        public abstract <T> Constructor<T> getCanonicalRecordConstructor(Class<T> r12);

        public abstract String[] getRecordComponentNames(Class<?> r12);

        public abstract boolean isRecord(Class<?> r12);

        public /* synthetic */ RecordHelper(AnonymousClass1 r12) {
            this();
        }
    }

    public static class RecordNotSupportedHelper extends RecordHelper {
        private RecordNotSupportedHelper() {
            super(null);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public Method getAccessor(Class<?> r12, Field r22) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public <T> Constructor<T> getCanonicalRecordConstructor(Class<T> r22) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public String[] getRecordComponentNames(Class<?> r22) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public boolean isRecord(Class<?> r12) {
            return false;
        }

        public /* synthetic */ RecordNotSupportedHelper(AnonymousClass1 r12) {
            this();
        }
    }

    public static class RecordSupportedHelper extends RecordHelper {
        private final Method getName;
        private final Method getRecordComponents;
        private final Method getType;
        private final Method isRecord;

        public /* synthetic */ RecordSupportedHelper(AnonymousClass1 r12) {
            this();
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public Method getAccessor(Class<?> r22, Field r32) {
            return r22.getMethod(r32.getName(), new Class[0]);
        L4:
            e = move-exception;
            throw ReflectionHelper.access$300(e);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public <T> Constructor<T> getCanonicalRecordConstructor(Class<T> r8) {
            Object[] r02 = (Object[]) this.getRecordComponents.invoke(r8, new Object[0]);     // Catch: ReflectiveOperationException -> L6
            Class<?>[] r22 = new Class[r02.length];     // Catch: ReflectiveOperationException -> L6
            int r32 = 0;
        L4:
            if (r32 >= r02.length) goto L8;
            r22[r32] = (Class) this.getType.invoke(r02[r32], new Object[0]);     // Catch: ReflectiveOperationException -> L6
            r32 = r32 + 1;     // Catch: ReflectiveOperationException -> L6
            goto L4
        L8:
            return r8.getDeclaredConstructor(r22);
        L6:
            e = move-exception;
            throw ReflectionHelper.access$300(e);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public String[] getRecordComponentNames(Class<?> r7) {
            Object[] r72 = (Object[]) this.getRecordComponents.invoke(r7, new Object[0]);     // Catch: ReflectiveOperationException -> L7
            String[] r02 = new String[r72.length];     // Catch: ReflectiveOperationException -> L7
            int r22 = 0;
        L3:
            if (r22 >= r72.length) goto L9;
            r02[r22] = (String) this.getName.invoke(r72[r22], new Object[0]);     // Catch: ReflectiveOperationException -> L7
            r22 = r22 + 1;
            goto L3
        L9:
            return r02;
        L7:
            e = move-exception;
            throw ReflectionHelper.access$300(e);
        }

        @Override // com.google.gson.internal.reflect.ReflectionHelper.RecordHelper
        public boolean isRecord(Class<?> r32) {
            return ((Boolean) this.isRecord.invoke(r32, new Object[0])).booleanValue();
        L4:
            e = move-exception;
            throw ReflectionHelper.access$300(e);
        }

        private RecordSupportedHelper() {
            super(null);
            this.isRecord = Class.class.getMethod("isRecord", new Class[0]);
            this.getRecordComponents = Class.class.getMethod("getRecordComponents", new Class[0]);
            Class<?> r12 = Class.forName("java.lang.reflect.RecordComponent");
            this.getName = r12.getMethod("getName", new Class[0]);
            this.getType = r12.getMethod("getType", new Class[0]);
        }
    }

    static {
        AnonymousClass1 r02 = null;
        RecordHelper r12 = new RecordSupportedHelper(r02);     // Catch: ReflectiveOperationException -> L5
    L6:
        RECORD_HELPER = r12;
        return;
    L5:
        r12 = new RecordNotSupportedHelper(r02);
        goto L6
    }

    private ReflectionHelper() {
    }

    public static /* synthetic */ RuntimeException access$300(ReflectiveOperationException r02) {
        return createExceptionForRecordReflectionException(r02);
    }

    private static void appendExecutableParameters(AccessibleObject r22, StringBuilder r32) {
        r32.append('(');
        if ((r22 instanceof Method) == false) goto L5;
        Class<?>[] r23 = ((Method) r22).getParameterTypes();
    L6:
        int r02 = 0;
    L8:
        if (r02 >= r23.length) goto L12;
        if (r02 <= 0) goto L11;
        r32.append(", ");
    L11:
        r32.append(r23[r02].getSimpleName());
        r02 = r02 + 1;
        goto L8
    L12:
        r32.append(')');
        return;
    L5:
        r23 = ((Constructor) r22).getParameterTypes();
        goto L6
    }

    public static String constructorToString(Constructor<?> r22) {
        StringBuilder r02 = new StringBuilder(r22.getDeclaringClass().getName());
        appendExecutableParameters(r22, r02);
        return r02.toString();
    }

    private static RuntimeException createExceptionForRecordReflectionException(ReflectiveOperationException r22) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.13.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", r22);
    }

    public static RuntimeException createExceptionForUnexpectedIllegalAccess(IllegalAccessException r22) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", r22);
    }

    public static String fieldToString(Field r22) {
        return r22.getDeclaringClass().getName() + "#" + r22.getName();
    }

    public static String getAccessibleObjectDescription(AccessibleObject r42, boolean r52) {
        if ((r42 instanceof Field) == false) goto L6;
        String r43 = "field '" + fieldToString((Field) r42) + "'";
    L12:
        if (r52 == true) goto L14;
        return r43;
    L14:
        if (Character.isLowerCase(r43.charAt(0)) == true) goto L16;
        return r43;
    L16:
        return Character.toUpperCase(r43.charAt(0)) + r43.substring(1);
    L6:
        if ((r42 instanceof Method) == false) goto L9;
        Method r44 = (Method) r42;
        StringBuilder r02 = new StringBuilder(r44.getName());
        appendExecutableParameters(r44, r02);
        r43 = "method '" + r44.getDeclaringClass().getName() + "#" + r02.toString() + "'";
        goto L12
    L9:
        if ((r42 instanceof Constructor) == false) goto L11;
        r43 = "constructor '" + constructorToString((Constructor) r42) + "'";
        goto L12
    L11:
        r43 = "<unknown AccessibleObject> " + r42.toString();
        goto L12
    }

    public static Method getAccessor(Class<?> r12, Field r22) {
        return RECORD_HELPER.getAccessor(r12, r22);
    }

    public static <T> Constructor<T> getCanonicalRecordConstructor(Class<T> r12) {
        return RECORD_HELPER.getCanonicalRecordConstructor(r12);
    }

    private static String getInaccessibleTroubleshootingSuffix(Exception r22) {
        if (r22.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException") == false) goto L12;
        String r23 = r22.getMessage();
        if (r23 != null) goto L7;
    L9:
        String r24 = "reflection-inaccessible";
    L11:
        return "\nSee " + TroubleshootingGuide.createUrl(r24);
    L7:
        if (r23.contains("to module com.google.gson") == false) goto L9;
        r24 = "reflection-inaccessible-to-module-gson";
        goto L11
    L12:
        return "";
    }

    public static String[] getRecordComponentNames(Class<?> r12) {
        return RECORD_HELPER.getRecordComponentNames(r12);
    }

    public static boolean isAnonymousOrNonStaticLocal(Class<?> r12) {
        if (isStatic(r12) == false) goto L5;
    L9:
        return false;
    L5:
        if (r12.isAnonymousClass() == false) goto L7;
    L8:
        return true;
    L7:
        if (r12.isLocalClass() == false) goto L9;
        goto L8
    }

    public static boolean isRecord(Class<?> r12) {
        return RECORD_HELPER.isRecord(r12);
    }

    public static boolean isStatic(Class<?> r02) {
        return Modifier.isStatic(r02.getModifiers());
    }

    public static void makeAccessible(AccessibleObject r42) {
        r42.setAccessible(true);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        StringBuilder r43 = r.v("Failed making ", getAccessibleObjectDescription(r42, false), " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.");
        r43.append(getInaccessibleTroubleshootingSuffix(e));
        throw new JsonIOException(r43.toString(), e);
    }

    public static String tryMakeAccessible(Constructor<?> r32) {
        r32.setAccessible(true);     // Catch: Exception -> L6
        return null;
    L6:
        e = move-exception;
        return "Failed making constructor '" + constructorToString(r32) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage() + getInaccessibleTroubleshootingSuffix(e);
    }
}
