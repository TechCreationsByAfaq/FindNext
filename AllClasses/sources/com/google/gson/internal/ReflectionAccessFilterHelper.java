package com.google.gson.internal;

import com.google.gson.ReflectionAccessFilter;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class ReflectionAccessFilterHelper {

    /* renamed from: com.google.gson.internal.ReflectionAccessFilterHelper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static abstract class AccessChecker {
        public static final AccessChecker INSTANCE = null;

        static {
            if (JavaVersion.isJava9OrLater() == true) goto L12;
        L6:
            AccessChecker r12 = null;
        L7:
            if (r12 != null) goto L9;
            r12 = new AnonymousClass2();
        L9:
            INSTANCE = r12;
            return;
        L12:
            final Method r02 = AccessibleObject.class.getDeclaredMethod("canAccess", new Class[]{Object.class});     // Catch: NoSuchMethodException -> L11
            r12 = new AnonymousClass1(r02);     // Catch: NoSuchMethodException -> L11
            goto L7
        }

        private AccessChecker() {
        }

        public abstract boolean canAccess(AccessibleObject r12, Object r22);

        public /* synthetic */ AccessChecker(AnonymousClass1 r12) {
            this();
        }
    }

    private ReflectionAccessFilterHelper() {
    }

    public static boolean canAccess(AccessibleObject r12, Object r22) {
        return AccessChecker.INSTANCE.canAccess(r12, r22);
    }

    public static ReflectionAccessFilter.FilterResult getFilterResult(List<ReflectionAccessFilter> r22, Class<?> r32) {
        Iterator<ReflectionAccessFilter> r23 = r22.iterator();
    L4:
        if (r23.hasNext() == false) goto L9;
        ReflectionAccessFilter.FilterResult r02 = r23.next().check(r32);
        if (r02 == ReflectionAccessFilter.FilterResult.INDECISIVE) goto L4;
        return r02;
    L9:
        return ReflectionAccessFilter.FilterResult.ALLOW;
    }

    public static boolean isAndroidType(Class<?> r02) {
        return isAndroidType(r02.getName());
    }

    public static boolean isAnyPlatformType(Class<?> r12) {
        String r13 = r12.getName();
        if (isAndroidType(r13) == false) goto L5;
    L12:
        return true;
    L5:
        if (r13.startsWith("kotlin.") == true) goto L12;
        if (r13.startsWith("kotlinx.") == true) goto L12;
        if (r13.startsWith("scala.") == true) goto L12;
        return false;
    }

    public static boolean isJavaType(Class<?> r02) {
        return isJavaType(r02.getName());
    }

    private static boolean isAndroidType(String r12) {
        if (r12.startsWith("android.") == false) goto L5;
    L10:
        return true;
    L5:
        if (r12.startsWith("androidx.") == true) goto L10;
        if (isJavaType(r12) == true) goto L10;
        return false;
    }

    private static boolean isJavaType(String r12) {
        if (r12.startsWith("java.") == false) goto L5;
    L8:
        return true;
    L5:
        if (r12.startsWith("javax.") == true) goto L8;
        return false;
    }
}
