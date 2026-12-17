package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {
    public static final Excluder DEFAULT = null;
    private static final double IGNORE_VERSIONS = -1.0d;
    private List<ExclusionStrategy> deserializationStrategies;
    private int modifiers;
    private boolean requireExpose;
    private List<ExclusionStrategy> serializationStrategies;
    private boolean serializeInnerClasses;
    private double version;

    static {
        DEFAULT = new Excluder();
    }

    public Excluder() {
        this.version = IGNORE_VERSIONS;
        this.modifiers = 136;
        this.serializeInnerClasses = true;
        this.serializationStrategies = Collections.emptyList();
        this.deserializationStrategies = Collections.emptyList();
    }

    private static boolean isInnerClass(Class<?> r12) {
        if (r12.isMemberClass() == true) goto L5;
    L7:
        return false;
    L5:
        if (ReflectionHelper.isStatic(r12) == true) goto L7;
        return true;
    }

    private boolean isValidSince(Since r6) {
        if (r6 == null) goto L9;
        double r12 = r6.value();
        if (this.version >= r12) goto L10;
        return false;
    L10:
        return true;
    L9:
        return true;
    }

    private boolean isValidUntil(Until r6) {
        if (r6 == null) goto L9;
        double r12 = r6.value();
        if (this.version < r12) goto L10;
        return false;
    L10:
        return true;
    L9:
        return true;
    }

    private boolean isValidVersion(Since r12, Until r22) {
        if (isValidSince(r12) == true) goto L5;
    L7:
        return false;
    L5:
        if (isValidUntil(r22) == false) goto L7;
        return true;
    }

    /* renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m9clone() {
        return clone();
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(final Gson r9, final TypeToken<T> r10) {
        Class<? super T> r02 = r10.getRawType();
        final boolean r52 = excludeClass(r02, true);
        final boolean r42 = excludeClass(r02, false);
        if (r52 == true) goto L8;
        if (r42 == true) goto L8;
        return null;
    L8:
        return new AnonymousClass1(this, r42, r52, r9, r10);
    }

    public Excluder disableInnerClassSerialization() {
        Excluder r02 = clone();
        r02.serializeInnerClasses = false;
        return r02;
    }

    public boolean excludeClass(Class<?> r52, boolean r6) {
        if (this.version == IGNORE_VERSIONS) goto L8;
        if (isValidVersion((Since) r52.getAnnotation(Since.class), (Until) r52.getAnnotation(Until.class)) == true) goto L8;
        return true;
    L8:
        if (this.serializeInnerClasses == false) goto L10;
    L12:
        if (r6 == false) goto L14;
    L18:
        if (r6 == false) goto L20;
        List<ExclusionStrategy> r62 = this.serializationStrategies;
    L21:
        Iterator<ExclusionStrategy> r63 = r62.iterator();
    L23:
        if (r63.hasNext() == false) goto L27;
        if (r63.next().shouldSkipClass(r52) == false) goto L23;
        return true;
    L27:
        return false;
    L20:
        r62 = this.deserializationStrategies;
        goto L21
    L14:
        if (Enum.class.isAssignableFrom(r52) == true) goto L18;
        if (ReflectionHelper.isAnonymousOrNonStaticLocal(r52) == false) goto L18;
        return true;
    L10:
        if (isInnerClass(r52) == false) goto L12;
        return true;
    }

    public boolean excludeField(Field r7, boolean r8) {
        if ((this.modifiers & r7.getModifiers()) == 0) goto L6;
        return true;
    L6:
        if (this.version == IGNORE_VERSIONS) goto L11;
        if (isValidVersion((Since) r7.getAnnotation(Since.class), (Until) r7.getAnnotation(Until.class)) == true) goto L11;
        return true;
    L11:
        if (r7.isSynthetic() == false) goto L14;
        return true;
    L14:
        if (this.requireExpose == false) goto L25;
        Expose r02 = (Expose) r7.getAnnotation(Expose.class);
        if (r02 == null) goto L23;
        if (r8 == false) goto L22;
        if (r02.serialize() == true) goto L25;
    L22:
        if (r02.deserialize() == true) goto L25;
    L23:
        return true;
    L25:
        if (excludeClass(r7.getType(), r8) == false) goto L27;
        return true;
    L27:
        if (r8 == false) goto L29;
        List<ExclusionStrategy> r82 = this.serializationStrategies;
    L31:
        if (r82.isEmpty() == true) goto L38;
        FieldAttributes r03 = new FieldAttributes(r7);
        Iterator<ExclusionStrategy> r72 = r82.iterator();
    L34:
        if (r72.hasNext() == false) goto L43;
        if (r72.next().shouldSkipField(r03) == false) goto L34;
        return true;
    L43:
        return false;
    L38:
        return false;
    L29:
        r82 = this.deserializationStrategies;
        goto L31
    }

    public Excluder excludeFieldsWithoutExposeAnnotation() {
        Excluder r02 = clone();
        r02.requireExpose = true;
        return r02;
    }

    public Excluder withExclusionStrategy(ExclusionStrategy r32, boolean r42, boolean r52) {
        Excluder r02 = clone();
        if (r42 == false) goto L5;
        ArrayList r43 = new ArrayList(this.serializationStrategies);
        r02.serializationStrategies = r43;
        r43.add(r32);
    L5:
        if (r52 == false) goto L7;
        ArrayList r44 = new ArrayList(this.deserializationStrategies);
        r02.deserializationStrategies = r44;
        r44.add(r32);
    L7:
        return r02;
    }

    public Excluder withModifiers(int... r6) {
        Excluder r02 = clone();
        int r12 = 0;
        r02.modifiers = 0;
        int r22 = r6.length;
    L3:
        if (r12 >= r22) goto L5;
        r02.modifiers = r6[r12] | r02.modifiers;
        r12 = r12 + 1;
        goto L3
    L5:
        return r02;
    }

    public Excluder withVersion(double r22) {
        Excluder r02 = clone();
        r02.version = r22;
        return r02;
    }

    public Excluder clone() {
        return (Excluder) super.clone();
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }
}
