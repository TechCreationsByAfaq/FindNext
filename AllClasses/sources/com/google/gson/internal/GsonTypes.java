package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;

/* loaded from: classes.dex */
public final class GsonTypes {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final Type[] EMPTY_TYPE_ARRAY = null;

    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        public GenericArrayTypeImpl(Type r12) {
            Objects.requireNonNull(r12);
            this.componentType = GsonTypes.canonicalize(r12);
        }

        public boolean equals(Object r22) {
            if ((r22 instanceof GenericArrayType) == true) goto L5;
        L7:
            return false;
        L5:
            if (GsonTypes.equals(this, (GenericArrayType) r22) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return GsonTypes.typeToString(this.componentType) + "[]";
        }
    }

    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        public ParameterizedTypeImpl(Type r22, Class<?> r32, Type... r42) {
            Objects.requireNonNull(r32);
            if (r22 == null) goto L5;
        L9:
            if (r22 != null) goto L11;
            Type r23 = null;
        L12:
            this.ownerType = r23;
            this.rawType = GsonTypes.canonicalize(r32);
            Type[] r24 = (Type[]) r42.clone();
            this.typeArguments = r24;
            int r25 = r24.length;
            int r33 = 0;
        L13:
            if (r33 >= r25) goto L15;
            Objects.requireNonNull(this.typeArguments[r33]);
            GsonTypes.checkNotPrimitive(this.typeArguments[r33]);
            Type[] r43 = this.typeArguments;
            r43[r33] = GsonTypes.canonicalize(r43[r33]);
            r33 = r33 + 1;
            goto L13
        L15:
            return;
        L11:
            r23 = GsonTypes.canonicalize(r22);
            goto L12
        L5:
            if (GsonTypes.requiresOwnerType(r32) == false) goto L9;
            throw new IllegalArgumentException("Must specify owner type for " + r32);
        }

        private static int hashCodeOrZero(Object r02) {
            if (r02 != null) goto L6;
            return 0;
        L6:
            return r02.hashCode();
        }

        public boolean equals(Object r22) {
            if ((r22 instanceof ParameterizedType) == true) goto L5;
        L7:
            return false;
        L5:
            if (GsonTypes.equals(this, (ParameterizedType) r22) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ hashCodeOrZero(this.ownerType);
        }

        public String toString() {
            int r02 = this.typeArguments.length;
            if (r02 == 0) goto L5;
            StringBuilder r12 = new StringBuilder((r02 + 1) * 30);
            r12.append(GsonTypes.typeToString(this.rawType));
            r12.append("<");
            r12.append(GsonTypes.typeToString(this.typeArguments[0]));
            int r22 = 1;
        L7:
            if (r22 >= r02) goto L9;
            r12.append(", ");
            r12.append(GsonTypes.typeToString(this.typeArguments[r22]));
            r22 = r22 + 1;
            goto L7
        L9:
            r12.append(">");
            return r12.toString();
        L5:
            return GsonTypes.typeToString(this.rawType);
        }
    }

    public static final class WildcardTypeImpl implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type lowerBound;
        private final Type upperBound;

        public WildcardTypeImpl(Type[] r42, Type[] r52) {
            boolean r22 = true;
            if (r52.length > 1) goto L5;
            boolean r02 = true;
        L6:
            GsonPreconditions.checkArgument(r02);
            if (r42.length != 1) goto L9;
            boolean r03 = true;
        L10:
            GsonPreconditions.checkArgument(r03);
            if (r52.length != 1) goto L17;
            Objects.requireNonNull(r52[0]);
            GsonTypes.checkNotPrimitive(r52[0]);
            if (r42[0] == Object.class) goto L16;
            r22 = false;
        L16:
            GsonPreconditions.checkArgument(r22);
            this.lowerBound = GsonTypes.canonicalize(r52[0]);
            this.upperBound = Object.class;
            return;
        L17:
            Objects.requireNonNull(r42[0]);
            GsonTypes.checkNotPrimitive(r42[0]);
            this.lowerBound = null;
            this.upperBound = GsonTypes.canonicalize(r42[0]);
            return;
        L9:
            r03 = false;
            goto L10
        L5:
            r02 = false;
            goto L6
        }

        public boolean equals(Object r22) {
            if ((r22 instanceof WildcardType) == true) goto L5;
        L7:
            return false;
        L5:
            if (GsonTypes.equals(this, (WildcardType) r22) == false) goto L7;
            return true;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type r02 = this.lowerBound;
            if (r02 == null) goto L6;
            return new Type[]{r02};
        L6:
            return GsonTypes.EMPTY_TYPE_ARRAY;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        public int hashCode() {
            Type r02 = this.lowerBound;
            if (r02 == null) goto L5;
            int r03 = r02.hashCode() + 31;
        L7:
            return r03 ^ (this.upperBound.hashCode() + 31);
        L5:
            r03 = 1;
            goto L7
        }

        public String toString() {
            if (this.lowerBound == null) goto L7;
            return "? super " + GsonTypes.typeToString(this.lowerBound);
        L7:
            if (this.upperBound != Object.class) goto L11;
            return "?";
        L11:
            return "? extends " + GsonTypes.typeToString(this.upperBound);
        }
    }

    static {
        EMPTY_TYPE_ARRAY = new Type[0];
    }

    private GsonTypes() {
        throw new UnsupportedOperationException();
    }

    public static GenericArrayType arrayOf(Type r12) {
        return new GenericArrayTypeImpl(r12);
    }

    public static Type canonicalize(Type r32) {
        if ((r32 instanceof Class) == false) goto L9;
        Class r33 = (Class) r32;
        if (r33.isArray() == true) goto L7;
        return r33;
    L7:
        return new GenericArrayTypeImpl(canonicalize(r33.getComponentType()));
    L9:
        if ((r32 instanceof ParameterizedType) == false) goto L13;
        ParameterizedType r34 = (ParameterizedType) r32;
        return new ParameterizedTypeImpl(r34.getOwnerType(), (Class) r34.getRawType(), r34.getActualTypeArguments());
    L13:
        if ((r32 instanceof GenericArrayType) == false) goto L17;
        return new GenericArrayTypeImpl(((GenericArrayType) r32).getGenericComponentType());
    L17:
        if ((r32 instanceof WildcardType) == false) goto L20;
        WildcardType r35 = (WildcardType) r32;
        return new WildcardTypeImpl(r35.getUpperBounds(), r35.getLowerBounds());
    L20:
        return r32;
    }

    public static void checkNotPrimitive(Type r12) {
        if ((r12 instanceof Class) == true) goto L5;
    L8:
        boolean r13 = true;
    L9:
        GsonPreconditions.checkArgument(r13);
        return;
    L5:
        if (((Class) r12).isPrimitive() == false) goto L8;
        r13 = false;
        goto L9
    }

    private static Class<?> declaringClassOf(TypeVariable<?> r12) {
        GenericDeclaration r13 = r12.getGenericDeclaration();
        if ((r13 instanceof Class) == true) goto L7;
        return null;
    L7:
        return (Class) r13;
    }

    private static boolean equal(Object r02, Object r12) {
        return Objects.equals(r02, r12);
    }

    public static boolean equals(Type r42, Type r52) {
        if (r42 != r52) goto L6;
        return true;
    L6:
        if ((r42 instanceof Class) == false) goto L10;
        return r42.equals(r52);
    L10:
        if ((r42 instanceof ParameterizedType) == false) goto L24;
        if ((r52 instanceof ParameterizedType) == true) goto L14;
        return false;
    L14:
        ParameterizedType r43 = (ParameterizedType) r42;
        ParameterizedType r53 = (ParameterizedType) r52;
        if (equal(r43.getOwnerType(), r53.getOwnerType()) == false) goto L22;
        if (r43.getRawType().equals(r53.getRawType()) == false) goto L22;
        if (Arrays.equals(r43.getActualTypeArguments(), r53.getActualTypeArguments()) == false) goto L22;
        return true;
    L22:
        return false;
    L24:
        if ((r42 instanceof GenericArrayType) == false) goto L31;
        if ((r52 instanceof GenericArrayType) == true) goto L29;
        return false;
    L29:
        return equals(((GenericArrayType) r42).getGenericComponentType(), ((GenericArrayType) r52).getGenericComponentType());
    L31:
        if ((r42 instanceof WildcardType) == false) goto L43;
        if ((r52 instanceof WildcardType) == true) goto L35;
        return false;
    L35:
        WildcardType r44 = (WildcardType) r42;
        WildcardType r54 = (WildcardType) r52;
        if (Arrays.equals(r44.getUpperBounds(), r54.getUpperBounds()) == false) goto L41;
        if (Arrays.equals(r44.getLowerBounds(), r54.getLowerBounds()) == false) goto L41;
        return true;
    L41:
        return false;
    L43:
        if ((r42 instanceof TypeVariable) == true) goto L45;
        return false;
    L45:
        if ((r52 instanceof TypeVariable) == true) goto L47;
        return false;
    L47:
        TypeVariable r45 = (TypeVariable) r42;
        TypeVariable r55 = (TypeVariable) r52;
        if (Objects.equals(r45.getGenericDeclaration(), r55.getGenericDeclaration()) == false) goto L53;
        if (r45.getName().equals(r55.getName()) == false) goto L53;
        return true;
    L53:
        return false;
    }

    public static Type getArrayComponentType(Type r12) {
        if ((r12 instanceof GenericArrayType) == false) goto L6;
        return ((GenericArrayType) r12).getGenericComponentType();
    L6:
        return ((Class) r12).getComponentType();
    }

    public static Type getCollectionElementType(Type r12, Class<?> r22) {
        Type r13 = getSupertype(r12, r22, Collection.class);
        if ((r13 instanceof ParameterizedType) == true) goto L5;
        return Object.class;
    L5:
        return ((ParameterizedType) r13).getActualTypeArguments()[0];
    }

    private static Type getGenericSupertype(Type r32, Class<?> r42, Class<?> r52) {
        if (r52 != r42) goto L5;
        return r32;
    L5:
        if (r52.isInterface() == false) goto L18;
        Class<?>[] r33 = r42.getInterfaces();
        int r02 = r33.length;
        int r12 = 0;
    L7:
        if (r12 >= r02) goto L18;
        Class<?> r22 = r33[r12];
        if (r22 == r52) goto L11;
        if (r52.isAssignableFrom(r22) == true) goto L15;
        r12 = r12 + 1;
        goto L7
    L15:
        return getGenericSupertype(r42.getGenericInterfaces()[r12], r33[r12], r52);
    L11:
        return r42.getGenericInterfaces()[r12];
    L18:
        if (r42.isInterface() == false) goto L20;
    L30:
        return r52;
    L20:
        if (r42 == Object.class) goto L30;
        Class<? super Object> r34 = r42.getSuperclass();
        if (r34 == r52) goto L24;
        if (r52.isAssignableFrom(r34) == true) goto L28;
        r42 = r34;
        goto L20
    L28:
        return getGenericSupertype(r42.getGenericSuperclass(), r34, r52);
    L24:
        return r42.getGenericSuperclass();
    }

    public static Type[] getMapKeyAndValueTypes(Type r42, Class<?> r52) {
        if (Properties.class.isAssignableFrom(r52) == true) goto L5;
        Type r43 = getSupertype(r42, r52, Map.class);
        if ((r43 instanceof ParameterizedType) == false) goto L11;
        return ((ParameterizedType) r43).getActualTypeArguments();
    L11:
        return new Type[]{Object.class, Object.class};
    L5:
        return new Type[]{String.class, String.class};
    }

    public static Class<?> getRawType(Type r42) {
        if ((r42 instanceof Class) == false) goto L7;
        return (Class) r42;
    L7:
        if ((r42 instanceof ParameterizedType) == false) goto L11;
        Type r43 = ((ParameterizedType) r42).getRawType();
        GsonPreconditions.checkArgument(r43 instanceof Class);
        return (Class) r43;
    L11:
        if ((r42 instanceof GenericArrayType) == false) goto L15;
        return Array.newInstance(getRawType(((GenericArrayType) r42).getGenericComponentType()), 0).getClass();
    L15:
        if ((r42 instanceof TypeVariable) == false) goto L19;
        return Object.class;
    L19:
        if ((r42 instanceof WildcardType) == true) goto L21;
        if (r42 != null) goto L24;
        String r02 = "null";
    L26:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r42 + "> is of type " + r02);
    L24:
        r02 = r42.getClass().getName();
        goto L26
    L21:
        return getRawType(((WildcardType) r42).getUpperBounds()[0]);
    }

    private static Type getSupertype(Type r12, Class<?> r22, Class<?> r32) {
        if ((r12 instanceof WildcardType) == false) goto L5;
        r12 = ((WildcardType) r12).getUpperBounds()[0];
    L5:
        GsonPreconditions.checkArgument(r32.isAssignableFrom(r22));
        return resolve(r12, r22, getGenericSupertype(r12, r22, r32));
    }

    private static int indexOf(Object[] r32, Object r42) {
        int r02 = r32.length;
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L9;
        if (r42.equals(r32[r12]) == true) goto L6;
        r12 = r12 + 1;
        goto L3
    L6:
        return r12;
    L9:
        throw new NoSuchElementException();
    }

    public static ParameterizedType newParameterizedTypeWithOwner(Type r12, Class<?> r22, Type... r32) {
        return new ParameterizedTypeImpl(r12, r22, r32);
    }

    public static boolean requiresOwnerType(Type r22) {
        if ((r22 instanceof Class) == false) goto L10;
        Class r23 = (Class) r22;
        if (Modifier.isStatic(r23.getModifiers()) == false) goto L7;
        return false;
    L7:
        if (r23.getDeclaringClass() == null) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public static Type resolve(Type r12, Class<?> r22, Type r32) {
        return resolve(r12, r22, r32, new HashMap());
    }

    private static Type resolveTypeVariable(Type r12, Class<?> r22, TypeVariable<?> r32) {
        Class<?> r02 = declaringClassOf(r32);
        if (r02 != null) goto L5;
        return r32;
    L5:
        Type r13 = getGenericSupertype(r12, r22, r02);
        if ((r13 instanceof ParameterizedType) == false) goto L9;
        int r23 = indexOf(r02.getTypeParameters(), r32);
        return ((ParameterizedType) r13).getActualTypeArguments()[r23];
    L9:
        return r32;
    }

    public static WildcardType subtypeOf(Type r22) {
        if ((r22 instanceof WildcardType) == false) goto L5;
        Type[] r23 = ((WildcardType) r22).getUpperBounds();
    L7:
        return new WildcardTypeImpl(r23, EMPTY_TYPE_ARRAY);
    L5:
        r23 = new Type[]{r22};
        goto L7
    }

    public static WildcardType supertypeOf(Type r42) {
        if ((r42 instanceof WildcardType) == false) goto L5;
        Type[] r43 = ((WildcardType) r42).getLowerBounds();
    L7:
        return new WildcardTypeImpl(new Type[]{Object.class}, r43);
    L5:
        r43 = new Type[]{r42};
        goto L7
    }

    public static String typeToString(Type r12) {
        if ((r12 instanceof Class) == false) goto L6;
        return ((Class) r12).getName();
    L6:
        return r12.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.Map, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type>] */
    private static Type resolve(Type r10, Class<?> r11, TypeVariable r12, Map<TypeVariable<?>, Type> r13) {
        TypeVariable r02 = null;
    L4:
        if ((r12 instanceof TypeVariable) == false) goto L19;
        TypeVariable r14 = r12;
        Type r22 = (Type) r13.get(r14);
        if (r22 != null) goto L8;
        r13.put(r14, Void.TYPE);
        if (r02 != null) goto L15;
        r02 = r14;
    L15:
        r12 = resolveTypeVariable(r10, r11, r14);
        if (r12 != r14) goto L4;
    L62:
        if (r02 == null) goto L64;
        r13.put(r02, r12);
    L64:
        return r12;
    L8:
        if (r22 != Void.TYPE) goto L11;
        return r12;
    L11:
        return r22;
    L19:
        if ((r12 instanceof Class) == false) goto L28;
        Class r15 = r12;
        if (r15.isArray() == false) goto L28;
        Class<?> r122 = r15.getComponentType();
        Type r102 = resolve(r10, r11, r122, r13);
        if (equal(r122, r102) == false) goto L25;
        r12 = r15;
        goto L62
    L25:
        Type r103 = arrayOf(r102);
    L26:
        r12 = r103;
    L28:
        if ((r12 instanceof GenericArrayType) == false) goto L33;
        r12 = (GenericArrayType) r12;
        Type r16 = r12.getGenericComponentType();
        Type r104 = resolve(r10, r11, r16, r13);
        if (equal(r16, r104) == true) goto L62;
        r103 = arrayOf(r104);
        goto L26
    L33:
        int r32 = 0;
        if ((r12 instanceof ParameterizedType) == false) goto L47;
        r12 = (ParameterizedType) r12;
        Type r17 = r12.getOwnerType();
        Type r42 = resolve(r10, r11, r17, r13);
        boolean r18 = equal(r42, r17);
        Type[] r52 = r12.getActualTypeArguments();
        int r6 = r52.length;
        Type[] r7 = r52;
        boolean r53 = false;
    L36:
        if (r32 >= r6) goto L43;
        Type r8 = resolve(r10, r11, r7[r32], r13);
        if (equal(r8, r7[r32]) == true) goto L42;
        if (r53 == true) goto L41;
        r7 = (Type[]) r7.clone();
        r53 = true;
    L41:
        r7[r32] = r8;
    L42:
        r32 = r32 + 1;
        goto L36
    L43:
        if (r18 == false) goto L45;
        if (r53 == false) goto L62;
    L45:
        r103 = newParameterizedTypeWithOwner(r42, (Class) r12.getRawType(), r7);
        goto L26
    L47:
        if ((r12 instanceof WildcardType) == false) goto L62;
        r12 = (WildcardType) r12;
        Type[] r19 = r12.getLowerBounds();
        Type[] r43 = r12.getUpperBounds();
        if (r19.length != 1) goto L54;
        Type r105 = resolve(r10, r11, r19[0], r13);
        if (r105 == r19[0]) goto L62;
        r12 = supertypeOf(r105);
        goto L62
    L54:
        if (r43.length != 1) goto L62;
        Type r106 = resolve(r10, r11, r43[0], r13);     // Catch: Throwable -> L60
        if (r106 == r43[0]) goto L62;
        r12 = subtypeOf(r106);
    L60:
        th = move-exception;
        throw th;
    }
}
