package com.google.gson.internal;

import B3.C0091p;
import B3.C0098x;
import S0.r;
import com.google.gson.InstanceCreator;
import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes.dex */
public final class ConstructorConstructor {
    private final Map<Type, InstanceCreator<?>> instanceCreators;
    private final List<ReflectionAccessFilter> reflectionFilters;
    private final boolean useJdkUnsafe;

    public ConstructorConstructor(Map<Type, InstanceCreator<?>> r12, boolean r22, List<ReflectionAccessFilter> r32) {
        this.instanceCreators = r12;
        this.useJdkUnsafe = r22;
        this.reflectionFilters = r32;
    }

    public static /* synthetic */ Map a() {
        return lambda$newMapConstructor$17();
    }

    public static /* synthetic */ Collection b() {
        return lambda$newCollectionConstructor$10();
    }

    public static /* synthetic */ Map c() {
        return lambda$newMapConstructor$15();
    }

    public static String checkInstantiable(Class<?> r22) {
        int r02 = r22.getModifiers();
        if (Modifier.isInterface(r02) == false) goto L7;
        return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(r22.getName());
    L7:
        if (Modifier.isAbstract(r02) == true) goto L9;
        return null;
    L9:
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + r22.getName() + "\nSee " + TroubleshootingGuide.createUrl("r8-abstract-class");
    }

    public static /* synthetic */ Object d(String r02) {
        return lambda$get$3(r02);
    }

    public static /* synthetic */ Object e(Class r02) {
        return lambda$newUnsafeAllocator$19(r02);
    }

    public static /* synthetic */ Object f(Type r02) {
        return lambda$newSpecialCollectionConstructor$6(r02);
    }

    public static /* synthetic */ Object g(InstanceCreator r02, Type r12) {
        return lambda$get$0(r02, r12);
    }

    public static /* synthetic */ Map h() {
        return lambda$newMapConstructor$18();
    }

    private static boolean hasStringKeyType(Type r32) {
        if ((r32 instanceof ParameterizedType) == true) goto L5;
        return true;
    L5:
        Type[] r33 = ((ParameterizedType) r32).getActualTypeArguments();
        if (r33.length != 0) goto L9;
        return false;
    L9:
        if (GsonTypes.getRawType(r33[0]) != String.class) goto L12;
        return true;
    L12:
        return false;
    }

    public static /* synthetic */ Object i(InstanceCreator r02, Type r12) {
        return lambda$get$1(r02, r12);
    }

    public static /* synthetic */ Map j() {
        return lambda$newMapConstructor$16();
    }

    public static /* synthetic */ Object k(String r02) {
        return lambda$newDefaultConstructor$8(r02);
    }

    public static /* synthetic */ Collection l() {
        return lambda$newCollectionConstructor$11();
    }

    private static /* synthetic */ Object lambda$get$0(InstanceCreator r02, Type r12) {
        return r02.createInstance(r12);
    }

    private static /* synthetic */ Object lambda$get$1(InstanceCreator r02, Type r12) {
        return r02.createInstance(r12);
    }

    private static /* synthetic */ Object lambda$get$2(String r12) {
        throw new JsonIOException(r12);
    }

    private static /* synthetic */ Object lambda$get$3(String r12) {
        throw new JsonIOException(r12);
    }

    private static /* synthetic */ Object lambda$get$4(String r12) {
        throw new JsonIOException(r12);
    }

    private static /* synthetic */ Collection lambda$newCollectionConstructor$10() {
        return new ArrayList();
    }

    private static /* synthetic */ Collection lambda$newCollectionConstructor$11() {
        return new LinkedHashSet();
    }

    private static /* synthetic */ Collection lambda$newCollectionConstructor$12() {
        return new TreeSet();
    }

    private static /* synthetic */ Collection lambda$newCollectionConstructor$13() {
        return new ArrayDeque();
    }

    private static /* synthetic */ Object lambda$newDefaultConstructor$7(String r12) {
        throw new JsonIOException(r12);
    }

    private static /* synthetic */ Object lambda$newDefaultConstructor$8(String r12) {
        throw new JsonIOException(r12);
    }

    private static /* synthetic */ Object lambda$newDefaultConstructor$9(Constructor r52) {
        return r52.newInstance(new Object[0]);
    L5:
        e = move-exception;
        throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
    L9:
        e = move-exception;
        throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(r52) + "' with no args", e);
    L7:
        e = move-exception;
        throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(r52) + "' with no args", e.getCause());
    }

    private static /* synthetic */ Map lambda$newMapConstructor$14() {
        return new LinkedTreeMap();
    }

    private static /* synthetic */ Map lambda$newMapConstructor$15() {
        return new LinkedHashMap();
    }

    private static /* synthetic */ Map lambda$newMapConstructor$16() {
        return new TreeMap();
    }

    private static /* synthetic */ Map lambda$newMapConstructor$17() {
        return new ConcurrentHashMap();
    }

    private static /* synthetic */ Map lambda$newMapConstructor$18() {
        return new ConcurrentSkipListMap();
    }

    private static /* synthetic */ Object lambda$newSpecialCollectionConstructor$5(Type r32) {
        if ((r32 instanceof ParameterizedType) == false) goto L11;
        Type r02 = ((ParameterizedType) r32).getActualTypeArguments()[0];
        if ((r02 instanceof Class) == false) goto L9;
        return EnumSet.noneOf((Class) r02);
    L9:
        throw new JsonIOException("Invalid EnumSet type: " + r32.toString());
    L11:
        throw new JsonIOException("Invalid EnumSet type: " + r32.toString());
    }

    private static /* synthetic */ Object lambda$newSpecialCollectionConstructor$6(Type r32) {
        if ((r32 instanceof ParameterizedType) == false) goto L11;
        Type r02 = ((ParameterizedType) r32).getActualTypeArguments()[0];
        if ((r02 instanceof Class) == false) goto L9;
        return new EnumMap((Class) r02);
    L9:
        throw new JsonIOException("Invalid EnumMap type: " + r32.toString());
    L11:
        throw new JsonIOException("Invalid EnumMap type: " + r32.toString());
    }

    private static /* synthetic */ Object lambda$newUnsafeAllocator$19(Class r42) {
        return UnsafeAllocator.INSTANCE.newInstance(r42);
    L4:
        e = move-exception;
        throw new RuntimeException("Unable to create instance of " + r42 + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e);
    }

    private static /* synthetic */ Object lambda$newUnsafeAllocator$20(String r12) {
        throw new JsonIOException(r12);
    }

    public static /* synthetic */ Object m(Type r02) {
        return lambda$newSpecialCollectionConstructor$5(r02);
    }

    public static /* synthetic */ Object n(String r02) {
        return lambda$newDefaultConstructor$7(r02);
    }

    private static ObjectConstructor<? extends Collection<? extends Object>> newCollectionConstructor(Class<?> r12) {
        if (r12.isAssignableFrom(ArrayList.class) == false) goto L7;
        return new C0098x(23);
    L7:
        if (r12.isAssignableFrom(LinkedHashSet.class) == false) goto L11;
        return new C0098x(24);
    L11:
        if (r12.isAssignableFrom(TreeSet.class) == false) goto L15;
        return new C0098x(25);
    L15:
        if (r12.isAssignableFrom(ArrayDeque.class) == true) goto L17;
        return null;
    L17:
        return new C0098x(26);
    }

    private static <T> ObjectConstructor<T> newDefaultConstructor(Class<? super T> r32, ReflectionAccessFilter.FilterResult r42) {
        if (Modifier.isAbstract(r32.getModifiers()) == false) goto L26;
        return null;
    L26:
        Constructor<? super T> r02 = r32.getDeclaredConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L25
        ReflectionAccessFilter.FilterResult r22 = ReflectionAccessFilter.FilterResult.ALLOW;
        if (r42 != r22) goto L10;
    L18:
        if (r42 != r22) goto L24;
        String r33 = ReflectionHelper.tryMakeAccessible(r02);
        if (r33 == null) goto L24;
        return new b(r33, 2);
    L24:
        return new C0091p(r02, 8);
    L10:
        if (ReflectionAccessFilterHelper.canAccess(r02, null) == false) goto L17;
        if (r42 != ReflectionAccessFilter.FilterResult.BLOCK_ALL) goto L18;
        if (Modifier.isPublic(r02.getModifiers()) == true) goto L18;
    L17:
        return new b("Unable to invoke no-args constructor of " + r32 + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.", 1);
    L25:
        return null;
    }

    private static <T> ObjectConstructor<T> newDefaultImplementationConstructor(Type r12, Class<? super T> r22) {
        if (Collection.class.isAssignableFrom(r22) == false) goto L7;
        return (ObjectConstructor<T>) newCollectionConstructor(r22);
    L7:
        if (Map.class.isAssignableFrom(r22) == true) goto L9;
        return null;
    L9:
        return (ObjectConstructor<T>) newMapConstructor(r12, r22);
    }

    private static ObjectConstructor<? extends Map<? extends Object, Object>> newMapConstructor(Type r12, Class<?> r22) {
        if (r22.isAssignableFrom(LinkedTreeMap.class) == false) goto L9;
        if (hasStringKeyType(r12) == false) goto L9;
        return new C0098x(18);
    L9:
        if (r22.isAssignableFrom(LinkedHashMap.class) == false) goto L13;
        return new C0098x(19);
    L13:
        if (r22.isAssignableFrom(TreeMap.class) == false) goto L17;
        return new C0098x(20);
    L17:
        if (r22.isAssignableFrom(ConcurrentHashMap.class) == false) goto L21;
        return new C0098x(21);
    L21:
        if (r22.isAssignableFrom(ConcurrentSkipListMap.class) == true) goto L23;
        return null;
    L23:
        return new C0098x(22);
    }

    private static <T> ObjectConstructor<T> newSpecialCollectionConstructor(final Type r12, Class<? super T> r22) {
        if (EnumSet.class.isAssignableFrom(r22) == false) goto L7;
        final int r02 = 0;
        return new c(r12, r02);
    L7:
        if (r22 != EnumMap.class) goto L10;
        final int r03 = 1;
        return new c(r12, r03);
    L10:
        return null;
    }

    private <T> ObjectConstructor<T> newUnsafeAllocator(Class<? super T> r32) {
        if (this.useJdkUnsafe == true) goto L5;
        String r02 = "Unable to create instance of " + r32 + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (r32.getDeclaredConstructors().length != 0) goto L10;
        r02 = r.q(r02, " Or adjust your R8 configuration to keep the no-args constructor of the class.");
    L10:
        return new b(r02, 0);
    L5:
        return new C0091p(r32, 9);
    }

    public static /* synthetic */ Object o(String r02) {
        return lambda$newUnsafeAllocator$20(r02);
    }

    public static /* synthetic */ Map p() {
        return lambda$newMapConstructor$14();
    }

    public static /* synthetic */ Object q(String r02) {
        return lambda$get$2(r02);
    }

    public static /* synthetic */ Collection r() {
        return lambda$newCollectionConstructor$12();
    }

    public static /* synthetic */ Object s(Constructor r02) {
        return lambda$newDefaultConstructor$9(r02);
    }

    public static /* synthetic */ Collection t() {
        return lambda$newCollectionConstructor$13();
    }

    public static /* synthetic */ Object u(String r02) {
        return lambda$get$4(r02);
    }

    public <T> ObjectConstructor<T> get(TypeToken<T> r22) {
        return get(r22, true);
    }

    public String toString() {
        return this.instanceCreators.toString();
    }

    public <T> ObjectConstructor<T> get(TypeToken<T> r42, boolean r52) {
        final Type r02 = r42.getType();
        Class<? super T> r43 = r42.getRawType();
        final InstanceCreator<?> r12 = this.instanceCreators.get(r02);
        if (r12 == null) goto L6;
        final int r53 = 0;
        return new a(r12, r02, r53);
    L6:
        final InstanceCreator<?> r13 = this.instanceCreators.get(r43);
        if (r13 == null) goto L10;
        final int r54 = 1;
        return new a(r13, r02, r54);
    L10:
        ObjectConstructor<T> r14 = newSpecialCollectionConstructor(r02, r43);
        if (r14 == null) goto L13;
        return r14;
    L13:
        ReflectionAccessFilter.FilterResult r15 = ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters, r43);
        ObjectConstructor<T> r22 = newDefaultConstructor(r43, r15);
        if (r22 == null) goto L16;
        return r22;
    L16:
        ObjectConstructor<T> r03 = newDefaultImplementationConstructor(r02, r43);
        if (r03 == null) goto L19;
        return r03;
    L19:
        String r04 = checkInstantiable(r43);
        if (r04 == null) goto L24;
        return new b(r04, 3);
    L24:
        if (r52 == true) goto L28;
        return new b("Unable to create instance of " + r43 + "; Register an InstanceCreator or a TypeAdapter for this type.", 4);
    L28:
        if (r15 == ReflectionAccessFilter.FilterResult.ALLOW) goto L32;
        return new b("Unable to create instance of " + r43 + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.", 5);
    L32:
        return newUnsafeAllocator(r43);
    }
}
