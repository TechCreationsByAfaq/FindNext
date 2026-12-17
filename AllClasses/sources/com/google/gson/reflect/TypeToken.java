package com.google.gson.reflect;

import com.google.gson.internal.GsonTypes;
import com.google.gson.internal.TroubleshootingGuide;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class TypeToken<T> {
    private final int hashCode;
    private final Class<? super T> rawType;
    private final Type type;

    public TypeToken() {
        Type r02 = getTypeTokenTypeArgument();
        this.type = r02;
        this.rawType = (Class<? super T>) GsonTypes.getRawType(r02);
        this.hashCode = r02.hashCode();
    }

    private static IllegalArgumentException buildUnsupportedTypeException(Type r42, Class<?>... r52) {
        StringBuilder r02 = new StringBuilder("Unsupported type, expected one of: ");
        int r12 = r52.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        r02.append(r52[r22].getName());
        r02.append(", ");
        r22 = r22 + 1;
        goto L3
    L5:
        r02.append("but got: ");
        r02.append(r42.getClass().getName());
        r02.append(", for type token: ");
        r02.append(r42.toString());
        return new IllegalArgumentException(r02.toString());
    }

    public static TypeToken<?> get(Type r12) {
        return new TypeToken(r12);
    }

    public static TypeToken<?> getArray(Type r12) {
        return new TypeToken(GsonTypes.arrayOf(r12));
    }

    public static TypeToken<?> getParameterized(Type r12, Type... r13) {
        Objects.requireNonNull(r12);
        Objects.requireNonNull(r13);
        if ((r12 instanceof Class) == false) goto L29;
        Class r02 = (Class) r12;
        TypeVariable<Class<T>>[] r14 = r02.getTypeParameters();
        int r22 = r14.length;
        int r32 = r13.length;
        if (r32 != r22) goto L27;
        if (r13.length != 0) goto L11;
        return get(r02);
    L11:
        if (GsonTypes.requiresOwnerType(r12) == true) goto L25;
        int r42 = 0;
    L13:
        if (r42 >= r22) goto L23;
        Type r52 = r13[r42];
        Objects.requireNonNull(r52, "Type argument must not be null");
        Type r53 = r52;
        Class<?> r6 = GsonTypes.getRawType(r53);
        TypeVariable<Class<T>> r7 = r14[r42];
        Type[] r8 = r7.getBounds();
        int r9 = r8.length;
        int r10 = 0;
    L15:
        if (r10 >= r9) goto L21;
        if (GsonTypes.getRawType(r8[r10]).isAssignableFrom(r6) == false) goto L20;
        r10 = r10 + 1;
        goto L15
    L20:
        throw new IllegalArgumentException("Type argument " + r53 + " does not satisfy bounds for type variable " + r7 + " declared by " + r12);
    L21:
        r42 = r42 + 1;
        goto L13
    L23:
        return new TypeToken(GsonTypes.newParameterizedTypeWithOwner(null, r02, r13));
    L25:
        throw new IllegalArgumentException("Raw type " + r02.getName() + " is not supported because it requires specifying an owner type");
    L27:
        throw new IllegalArgumentException(r02.getName() + " requires " + r22 + " type arguments, but got " + r32);
    L29:
        throw new IllegalArgumentException("rawType must be of type Class, but was " + r12);
    }

    private Type getTypeTokenTypeArgument() {
        Type r02 = getClass().getGenericSuperclass();
        if ((r02 instanceof ParameterizedType) == false) goto L10;
        ParameterizedType r03 = (ParameterizedType) r02;
        if (r03.getRawType() != TypeToken.class) goto L14;
        Type r04 = GsonTypes.canonicalize(r03.getActualTypeArguments()[0]);
        if (isCapturingTypeVariablesForbidden() == false) goto L9;
        verifyNoTypeVariable(r04);
    L9:
        return r04;
    L14:
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    L10:
        if (r02 != TypeToken.class) goto L14;
        throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee " + TroubleshootingGuide.createUrl("type-token-raw"));
    }

    private static boolean isCapturingTypeVariablesForbidden() {
        return !Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true");
    }

    private static boolean matches(Type r12, Type r22, Map<String, Type> r32) {
        if (r22.equals(r12) == false) goto L5;
    L10:
        return true;
    L5:
        if ((r12 instanceof TypeVariable) == true) goto L7;
    L9:
        return false;
    L7:
        if (r22.equals(r32.get(((TypeVariable) r12).getName())) == false) goto L9;
        goto L9
    }

    private static boolean typeEquals(ParameterizedType r42, ParameterizedType r52, Map<String, Type> r6) {
        if (r42.getRawType().equals(r52.getRawType()) == false) goto L13;
        Type[] r43 = r42.getActualTypeArguments();
        Type[] r53 = r52.getActualTypeArguments();
        int r02 = 0;
    L6:
        if (r02 >= r43.length) goto L11;
        if (matches(r43[r02], r53[r02], r6) == false) goto L9;
        r02 = r02 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    L13:
        return false;
    }

    private static void verifyNoTypeVariable(Type r52) {
        if ((r52 instanceof TypeVariable) == false) goto L5;
        TypeVariable r53 = (TypeVariable) r52;
        throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + r53.getName() + " declared by " + r53.getGenericDeclaration() + "\nSee " + TroubleshootingGuide.createUrl("typetoken-type-variable"));
    L5:
        if ((r52 instanceof GenericArrayType) == false) goto L7;
        verifyNoTypeVariable(((GenericArrayType) r52).getGenericComponentType());
        return;
    L7:
        int r12 = 0;
        if ((r52 instanceof ParameterizedType) == false) goto L16;
        ParameterizedType r54 = (ParameterizedType) r52;
        Type r02 = r54.getOwnerType();
        if (r02 == null) goto L12;
        verifyNoTypeVariable(r02);
    L12:
        Type[] r55 = r54.getActualTypeArguments();
        int r03 = r55.length;
    L13:
        if (r12 >= r03) goto L39;
        verifyNoTypeVariable(r55[r12]);
        r12 = r12 + 1;
        goto L13
    L39:
        return;
    L16:
        if ((r52 instanceof WildcardType) == false) goto L27;
        WildcardType r56 = (WildcardType) r52;
        Type[] r04 = r56.getLowerBounds();
        int r22 = r04.length;
        int r32 = 0;
    L18:
        if (r32 >= r22) goto L20;
        verifyNoTypeVariable(r04[r32]);
        r32 = r32 + 1;
        goto L18
    L20:
        Type[] r57 = r56.getUpperBounds();
        int r05 = r57.length;
    L21:
        if (r12 >= r05) goto L40;
        verifyNoTypeVariable(r57[r12]);     // Catch: Throwable -> L25
        r12 = r12 + 1;
    L25:
        th = move-exception;
        throw th;
    L40:
        return;
    L27:
        if (r52 == null) goto L30;
        return;
    L30:
        throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof TypeToken) == true) goto L5;
    L7:
        return false;
    L5:
        if (GsonTypes.equals(this.type, ((TypeToken) r22).type) == false) goto L7;
        return true;
    }

    public final Class<? super T> getRawType() {
        return this.rawType;
    }

    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    @Deprecated
    public boolean isAssignableFrom(Class<?> r12) {
        return isAssignableFrom(r12);
    }

    public final String toString() {
        return GsonTypes.typeToString(this.type);
    }

    public static <T> TypeToken<T> get(Class<T> r12) {
        return new TypeToken(r12);
    }

    @Deprecated
    public boolean isAssignableFrom(Type r52) {
        if (r52 != null) goto L6;
        return false;
    L6:
        if (this.type.equals(r52) == false) goto L8;
        return true;
    L8:
        Type r22 = this.type;
        if ((r22 instanceof Class) == false) goto L13;
        return this.rawType.isAssignableFrom(GsonTypes.getRawType(r52));
    L13:
        if ((r22 instanceof ParameterizedType) == false) goto L17;
        return isAssignableFrom(r52, (ParameterizedType) r22, new HashMap());
    L17:
        if ((r22 instanceof GenericArrayType) == false) goto L26;
        if (this.rawType.isAssignableFrom(GsonTypes.getRawType(r52)) == false) goto L24;
        if (isAssignableFrom(r52, (GenericArrayType) this.type) == false) goto L24;
        return true;
    L24:
        return false;
    L26:
        throw buildUnsupportedTypeException(r22, new Class[]{Class.class, ParameterizedType.class, GenericArrayType.class});
    }

    private TypeToken(Type r22) {
        Objects.requireNonNull(r22);
        Type r23 = GsonTypes.canonicalize(r22);
        this.type = r23;
        this.rawType = (Class<? super T>) GsonTypes.getRawType(r23);
        this.hashCode = r23.hashCode();
    }

    @Deprecated
    public boolean isAssignableFrom(TypeToken<?> r12) {
        return isAssignableFrom(r12.getType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static boolean isAssignableFrom(Type r12, GenericArrayType r22) {
        Type r23 = r22.getGenericComponentType();
        if ((r23 instanceof ParameterizedType) == true) goto L5;
        return true;
    L5:
        if ((r12 instanceof GenericArrayType) == false) goto L8;
        r12 = ((GenericArrayType) r12).getGenericComponentType();
    L14:
        return isAssignableFrom(r12, (ParameterizedType) r23, new HashMap());
    L8:
        if ((r12 instanceof Class) == false) goto L14;
        r12 = (Class) r12;
    L11:
        if (r12.isArray() == false) goto L14;
        r12 = r12.getComponentType();
        goto L11
    }

    private static boolean isAssignableFrom(Type r9, ParameterizedType r10, Map<String, Type> r11) {
        int r02 = 0;
        if (r9 != null) goto L6;
        return false;
    L6:
        if (r10.equals(r9) == false) goto L8;
        return true;
    L8:
        Class<?> r12 = GsonTypes.getRawType(r9);
        if ((r9 instanceof ParameterizedType) == false) goto L11;
        ParameterizedType r92 = (ParameterizedType) r9;
    L12:
        if (r92 == null) goto L24;
        Type[] r32 = r92.getActualTypeArguments();
        TypeVariable<Class<?>>[] r42 = r12.getTypeParameters();
        int r52 = 0;
    L15:
        if (r52 >= r32.length) goto L22;
        Type r6 = r32[r52];
        TypeVariable<Class<?>> r7 = r42[r52];
    L18:
        if ((r6 instanceof TypeVariable) == false) goto L20;
        r6 = r11.get(((TypeVariable) r6).getName());
        goto L18
    L20:
        r11.put(r7.getName(), r6);
        r52 = r52 + 1;
        goto L15
    L22:
        if (typeEquals(r92, r10, r11) == false) goto L24;
        return true;
    L24:
        Type[] r93 = r12.getGenericInterfaces();
        int r33 = r93.length;
    L25:
        if (r02 >= r33) goto L31;
        if (isAssignableFrom(r93[r02], r10, new HashMap(r11)) == true) goto L28;
        r02 = r02 + 1;
        goto L25
    L28:
        return true;
    L31:
        return isAssignableFrom(r12.getGenericSuperclass(), r10, new HashMap(r11));
    L11:
        r92 = null;
        goto L12
    }
}
