package com.mapbox.common.module.provider;

import B5.c;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import m4.EnumC1377b;

/* loaded from: classes.dex */
public final class MapboxModuleProvider {
    public static final MapboxModuleProvider INSTANCE = null;
    private static final String TAG = "MapboxModuleProvider";
    private static final MapboxModuleProvider$defaultMapboxModuleCreator$1 defaultMapboxModuleCreator = null;
    private static final ModuleInstanceProvider[] instanceCreators = null;
    private static final MapboxModuleProvider$kotlinObjectReferenceProvider$1 kotlinObjectReferenceProvider = null;
    private static final MapboxModuleProvider$noArgConstructorCreator$1 noArgConstructorCreator = null;
    private static final MapboxModuleProvider$singletonReferenceProvider$1 singletonReferenceProvider = null;

    public interface ModuleInstanceProvider {
        Object getInstance(Class<?> r12, EnumC1377b r22, c r32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.mapbox.common.module.provider.MapboxModuleProvider$noArgConstructorCreator$1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.mapbox.common.module.provider.MapboxModuleProvider$kotlinObjectReferenceProvider$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.mapbox.common.module.provider.MapboxModuleProvider$singletonReferenceProvider$1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.mapbox.common.module.provider.MapboxModuleProvider$defaultMapboxModuleCreator$1] */
    static {
        INSTANCE = new MapboxModuleProvider();
        ?? r02 = new MapboxModuleProvider$noArgConstructorCreator$1();
        noArgConstructorCreator = r02;
        ?? r12 = new MapboxModuleProvider$kotlinObjectReferenceProvider$1();
        kotlinObjectReferenceProvider = r12;
        ?? r22 = new MapboxModuleProvider$singletonReferenceProvider$1();
        singletonReferenceProvider = r22;
        ?? r32 = new MapboxModuleProvider$defaultMapboxModuleCreator$1();
        defaultMapboxModuleCreator = r32;
        instanceCreators = new ModuleInstanceProvider[]{r02, r12, r22, r32};
    }

    private MapboxModuleProvider() {
    }

    private final String asGetterFun(String r32) {
        StringBuilder r02 = new StringBuilder("get");
        r02.append(Character.toUpperCase(r32.charAt(0)));
        String r33 = r32.substring(1);
        l.f(r33, "this as java.lang.String).substring(startIndex)");
        r02.append(r33);
        return r02.toString();
    }

    public final <T> T createModule(EnumC1377b r10, c r11) {
        int r02 = 0;
        l.g(r10, "type");
        String r32 = r10.f13431a;
        l.g(r11, "paramsProvider");
        Class<?> r22 = Class.forName("com.mapbox.module.".concat(String.format("Mapbox_%sModuleConfiguration", Arrays.copyOf(new Object[]{r32}, 1))));     // Catch: Exception -> L8
        Object r6 = null;
        Object r42 = r22.getMethod(asGetterFun("enableConfiguration"), new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L8
        l.e(r42, "null cannot be cast to non-null type kotlin.Boolean");     // Catch: Exception -> L8
        if (((Boolean) r42).booleanValue() == false) goto L12;
        Field r112 = r22.getDeclaredField("moduleProvider");     // Catch: Exception -> L8
        l.f(r112, "configurationClass.getDe…N_PROVIDER_VARIABLE_NAME)");     // Catch: Exception -> L8
        r112.setAccessible(true);     // Catch: Exception -> L8
        Object r23 = r112.get(null);     // Catch: Exception -> L8
        if (r23 == null) goto L11;
        Class<?> r113 = r112.getType();     // Catch: Exception -> L8
        l.f(r113, "providerField.type");     // Catch: Exception -> L8
        Method r114 = r113.getDeclaredMethod(String.format("create%s", Arrays.copyOf(new Object[]{r32}, 1)), new Class[0]);     // Catch: Exception -> L8
        l.f(r114, "providerClass.getDeclare…            )\n          )");     // Catch: Exception -> L8
        T r115 = (T) r114.invoke(r23, new Object[0]);
        l.f(r115, "providerMethod.invoke(provider)");     // Catch: Exception -> L8
        return r115;
    L11:
        throw new MapboxInvalidModuleException(r10);     // Catch: Exception -> L8
    L12:
        Object r24 = r22.getMethod(asGetterFun("implClass"), new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L8
        l.e(r24, "null cannot be cast to non-null type java.lang.Class<T of com.mapbox.common.module.provider.MapboxModuleProvider.createModule>");     // Catch: Exception -> L8
        Class<?> r25 = (Class) r24;     // Catch: Exception -> L8
        ArrayList r33 = new ArrayList();     // Catch: Exception -> L8
        ModuleInstanceProvider[] r43 = instanceCreators;     // Catch: Exception -> L8
        int r52 = r43.length;     // Catch: Exception -> L8
    L13:
        if (r02 >= r52) goto L22;
        r6 = r43[r02].getInstance(r25, r10, r11);     // Catch: Exception -> L17
    L21:
        if (r6 != null) goto L22;
        r02 = r02 + 1;     // Catch: Exception -> L8
        goto L13
    L17:
        e = move-exception;
        if ((e instanceof MapboxInvalidModuleException) == true) goto L24;
        r33.add(e);     // Catch: Exception -> L8
        goto L21
    L24:
        throw e;     // Catch: Exception -> L8
    L22:
        T r116 = (T) r6;
        if (r116 != null) goto L30;
        Iterator<T> r03 = r33.iterator();     // Catch: Exception -> L8
    L28:
        if (r03.hasNext() == false) goto L30;
        Log.e(TAG, "Module loading failed", (Throwable) r03.next());     // Catch: Exception -> L8
    L30:
        if (r116 == null) goto L33;
        return r116;
    L33:
        throw new MapboxInvalidModuleException(r10);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        if ((e instanceof MapboxInvalidModuleException) == true) goto L47;
        e.printStackTrace();
        throw new MapboxInvalidModuleException(r10);
    L47:
        throw e;
    }
}
