package com.google.gson.internal.bind;

import S0.r;
import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.GsonTypes;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.ReflectionAccessFilterHelper;
import com.google.gson.internal.TroubleshootingGuide;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import f5.f;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    private final ConstructorConstructor constructorConstructor;
    private final Excluder excluder;
    private final FieldNamingStrategy fieldNamingPolicy;
    private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    private final List<ReflectionAccessFilter> reflectionFilters;

    public static abstract class Adapter<T, A> extends TypeAdapter<T> {
        private final FieldsData fieldsData;

        public Adapter(FieldsData r12) {
            this.fieldsData = r12;
        }

        public abstract A createAccumulator();

        public abstract T finalize(A r12);

        @Override // com.google.gson.TypeAdapter
        public T read(JsonReader r42) {
            if (r42.peek() != JsonToken.NULL) goto L6;
            r42.nextNull();
            return null;
        L6:
            A r02 = createAccumulator();
            Map<String, BoundField> r12 = this.fieldsData.deserializedFields;
            r42.beginObject();     // Catch: IllegalAccessException -> L13 IllegalStateException -> L15
        L8:
            if (r42.hasNext() == false) goto L19;
            BoundField r22 = r12.get(r42.nextName());     // Catch: IllegalAccessException -> L13 IllegalStateException -> L15
            if (r22 == null) goto L12;
            readField(r02, r42, r22);     // Catch: IllegalAccessException -> L13 IllegalStateException -> L15
            goto L8
        L12:
            r42.skipValue();     // Catch: IllegalAccessException -> L13 IllegalStateException -> L15
            goto L8
        L19:
            r42.endObject();
            return finalize(r02);
        L13:
            e = move-exception;
            throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
        L15:
            e = move-exception;
            throw new JsonSyntaxException(e);
        }

        public abstract void readField(A r12, JsonReader r22, BoundField r32);

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter r32, T r42) {
            if (r42 != null) goto L5;
            r32.nullValue();
            return;
        L5:
            r32.beginObject();
            Iterator<BoundField> r02 = this.fieldsData.serializedFields.iterator();     // Catch: IllegalAccessException -> L11
        L7:
            if (r02.hasNext() == false) goto L13;
            r02.next().write(r32, r42);     // Catch: IllegalAccessException -> L11
            goto L7
        L13:
            r32.endObject();
            return;
        L11:
            e = move-exception;
            throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
        }
    }

    public static abstract class BoundField {
        final Field field;
        final String fieldName;
        final String serializedName;

        public BoundField(String r12, Field r22) {
            this.serializedName = r12;
            this.field = r22;
            this.fieldName = r22.getName();
        }

        public abstract void readIntoArray(JsonReader r12, int r22, Object[] r32);

        public abstract void readIntoField(JsonReader r12, Object r22);

        public abstract void write(JsonWriter r12, Object r22);
    }

    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {
        private final ObjectConstructor<T> constructor;

        public FieldReflectionAdapter(ObjectConstructor<T> r12, FieldsData r22) {
            super(r22);
            this.constructor = r12;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public T createAccumulator() {
            return this.constructor.construct();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public T finalize(T r12) {
            return r12;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public void readField(T r12, JsonReader r22, BoundField r32) {
            r32.readIntoField(r22, r12);
        }
    }

    public static class FieldsData {
        public static final FieldsData EMPTY = null;
        public final Map<String, BoundField> deserializedFields;
        public final List<BoundField> serializedFields;

        static {
            EMPTY = new FieldsData(Collections.emptyMap(), Collections.emptyList());
        }

        public FieldsData(Map<String, BoundField> r12, List<BoundField> r22) {
            this.deserializedFields = r12;
            this.serializedFields = r22;
        }
    }

    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {
        static final Map<Class<?>, Object> PRIMITIVE_DEFAULTS = null;
        private final Map<String, Integer> componentIndices;
        private final Constructor<T> constructor;
        private final Object[] constructorArgsDefaults;

        static {
            PRIMITIVE_DEFAULTS = primitiveDefaults();
        }

        public RecordAdapter(Class<T> r42, FieldsData r52, boolean r6) {
            super(r52);
            this.componentIndices = new HashMap();
            Constructor<T> r53 = ReflectionHelper.getCanonicalRecordConstructor(r42);
            this.constructor = r53;
            if (r6 == false) goto L5;
            ReflectiveTypeAdapterFactory.access$000(null, r53);
        L6:
            String[] r43 = ReflectionHelper.getRecordComponentNames(r42);
            int r54 = 0;
            int r62 = 0;
        L8:
            if (r62 >= r43.length) goto L10;
            this.componentIndices.put(r43[r62], Integer.valueOf(r62));
            r62 = r62 + 1;
            goto L8
        L10:
            Class<?>[] r44 = this.constructor.getParameterTypes();
            this.constructorArgsDefaults = new Object[r44.length];
        L12:
            if (r54 >= r44.length) goto L14;
            this.constructorArgsDefaults[r54] = PRIMITIVE_DEFAULTS.get(r44[r54]);
            r54 = r54 + 1;
            goto L12
        L14:
            return;
        L5:
            ReflectionHelper.makeAccessible(r53);
            goto L6
        }

        private static Map<Class<?>, Object> primitiveDefaults() {
            HashMap r02 = new HashMap();
            r02.put(Byte.TYPE, (byte) 0);
            r02.put(Short.TYPE, (short) 0);
            r02.put(Integer.TYPE, 0);
            r02.put(Long.TYPE, 0L);
            r02.put(Float.TYPE, Float.valueOf(0.0f));
            r02.put(Double.TYPE, Double.valueOf(0.0d));
            r02.put(Character.TYPE, (char) 0);
            r02.put(Boolean.TYPE, Boolean.FALSE);
            return r02;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public /* bridge */ /* synthetic */ Object[] createAccumulator() {
            return createAccumulator2();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public /* bridge */ /* synthetic */ Object finalize(Object[] r12) {
            return finalize2(r12);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public /* bridge */ /* synthetic */ void readField(Object[] r12, JsonReader r22, BoundField r32) {
            readField2(r12, r22, r32);
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        /* renamed from: createAccumulator, reason: avoid collision after fix types in other method */
        public Object[] createAccumulator2() {
            return (Object[]) this.constructorArgsDefaults.clone();
        }

        /* renamed from: finalize, reason: avoid collision after fix types in other method */
        public T finalize2(Object[] r6) {
            return this.constructor.newInstance(r6);
        L11:
            e = move-exception;
            throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(e);
        L7:
            e = e;
        L16:
            throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.constructor) + "' with args " + Arrays.toString(r6), e);
        L9:
            e = e;
        L5:
            e = move-exception;
            throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString(this.constructor) + "' with args " + Arrays.toString(r6), e.getCause());
        }

        /* renamed from: readField, reason: avoid collision after fix types in other method */
        public void readField2(Object[] r32, JsonReader r42, BoundField r52) {
            Integer r02 = this.componentIndices.get(r52.fieldName);
            if (r02 == null) goto L6;
            r52.readIntoArray(r42, r02.intValue(), r32);
            return;
        L6:
            StringBuilder r43 = new StringBuilder("Could not find the index in the constructor '");
            r43.append(ReflectionHelper.constructorToString(this.constructor));
            r43.append("' for field with name '");
            throw new IllegalStateException(r.u(r43, r52.fieldName, "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters."));
        }
    }

    public ReflectiveTypeAdapterFactory(ConstructorConstructor r12, FieldNamingStrategy r22, Excluder r32, JsonAdapterAnnotationTypeAdapterFactory r42, List<ReflectionAccessFilter> r52) {
        this.constructorConstructor = r12;
        this.fieldNamingPolicy = r22;
        this.excluder = r32;
        this.jsonAdapterFactory = r42;
        this.reflectionFilters = r52;
    }

    public static /* synthetic */ void access$000(Object r02, AccessibleObject r12) {
        checkAccessible(r02, r12);
    }

    private static <M extends AccessibleObject & Member> void checkAccessible(Object r12, M r22) {
        if (Modifier.isStatic(r22.getModifiers()) == false) goto L6;
        r12 = null;
    L6:
        if (ReflectionAccessFilterHelper.canAccess(r22, r12) == false) goto L9;
        return;
    L9:
        throw new JsonIOException(r.q(ReflectionHelper.getAccessibleObjectDescription(r22, true), " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
    }

    private BoundField createBoundField(Gson r15, final Field r16, final Method r17, final String r18, TypeToken<?> r19, boolean r20, final boolean r21) {
        final boolean r8 = Primitives.isPrimitive(r19.getRawType());
        int r02 = r16.getModifiers();
        boolean r7 = false;
        if (Modifier.isStatic(r02) == true) goto L5;
    L7:
        boolean r11 = false;
    L8:
        JsonAdapter r42 = (JsonAdapter) r16.getAnnotation(JsonAdapter.class);
        if (r42 == null) goto L11;
        TypeAdapter<?> r03 = this.jsonAdapterFactory.getTypeAdapter(this.constructorConstructor, r15, r19, r42, false);
    L12:
        if (r03 == null) goto L15;
        r7 = true;
    L15:
        if (r03 != null) goto L17;
        r03 = r15.getAdapter(r19);
    L17:
        final TypeAdapter<?> r9 = r03;
        if (r20 == false) goto L23;
        if (r7 == false) goto L21;
        TypeAdapter<?> r04 = r9;
    L22:
        final TypeAdapter<?> r6 = r04;
    L24:
        final boolean r92 = r11;
        return new AnonymousClass2(this, r18, r16, r21, r17, r6, r9, r8, r92);
    L21:
        r04 = new TypeAdapterRuntimeTypeWrapper(r15, r9, r19.getType());
        goto L22
    L23:
        r6 = r9;
        goto L24
    L11:
        r03 = null;
        goto L12
    L5:
        if (Modifier.isFinal(r02) == false) goto L7;
        r11 = true;
        goto L8
    }

    private static IllegalArgumentException createDuplicateFieldException(Class<?> r32, String r42, Field r52, Field r6) {
        throw new IllegalArgumentException("Class " + r32.getName() + " declares multiple JSON fields named '" + r42 + "'; conflict is caused by fields " + ReflectionHelper.fieldToString(r52) + " and " + ReflectionHelper.fieldToString(r6) + "\nSee " + TroubleshootingGuide.createUrl("duplicate-fields"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v3 */
    private FieldsData getBoundFields(Gson r24, TypeToken<?> r25, Class<?> r26, boolean r27, boolean r28) {
        if (r26.isInterface() == true) goto L5;
        LinkedHashMap r10 = new LinkedHashMap();
        LinkedHashMap r11 = new LinkedHashMap();
        TypeToken<?> r12 = r25;
        boolean r02 = r27;
        Class<?> r13 = r26;
    L8:
        if (r13 == Object.class) goto L66;
        Field[] r14 = r13.getDeclaredFields();
        boolean r15 = true;
        ?? r7 = 0;
        if (r13 != r26) goto L12;
    L19:
        boolean r16 = r02;
        int r6 = r14.length;
        int r52 = 0;
    L23:
        if (r52 >= r6) goto L64;
        Field r42 = r14[r52];
        boolean r17 = includeField(r42, r15);
        boolean r03 = includeField(r42, r7);
        if (r17 == true) goto L28;
        if (r03 == true) goto L28;
        int r21 = r52;
        int r19 = r6;
        boolean r22 = r7;
    L63:
        r52 = r21 + 1;
        r6 = r19;
        r7 = r22;
        r15 = true;
    L28:
        Method r18 = null;
        if (r28 == true) goto L31;
    L43:
        boolean r182 = r03;
        Method r32 = r18;
    L44:
        if (r16 == true) goto L47;
        if (r32 != null) goto L47;
        ReflectionHelper.makeAccessible(r42);
    L47:
        Type r04 = GsonTypes.resolve(r12.getType(), r13, r42.getGenericType());
        List<String> r23 = getFieldNames(r42);
        String r110 = r23.get(r7);
        r21 = r52;
        r19 = r6;
        r22 = r7;
        BoundField r05 = createBoundField(r24, r42, r32, r110, TypeToken.get(r04), r17, r16);
        if (r182 == false) goto L57;
        Iterator<String> r111 = r23.iterator();
    L51:
        if (r111.hasNext() == false) goto L57;
        String r29 = r111.next();
        BoundField r33 = (BoundField) r10.put(r29, r05);
        if (r33 == null) goto L51;
        throw createDuplicateFieldException(r26, r29, r33.field, r42);
    L57:
        if (r17 == false) goto L63;
        BoundField r06 = (BoundField) r11.put(r110, r05);
        if (r06 == null) goto L63;
        throw createDuplicateFieldException(r26, r110, r06.field, r42);
    L31:
        if (Modifier.isStatic(r42.getModifiers()) == false) goto L33;
        r32 = null;
        r182 = r7;
        goto L44
    L33:
        r18 = ReflectionHelper.getAccessor(r13, r42);
        if (r16 == true) goto L37;
        ReflectionHelper.makeAccessible(r18);
    L37:
        if (r18.getAnnotation(SerializedName.class) == null) goto L43;
        if (r42.getAnnotation(SerializedName.class) != null) goto L43;
        throw new JsonIOException(f.s("@SerializedName on ", ReflectionHelper.getAccessibleObjectDescription(r18, r7), " is not supported"));
    L64:
        r12 = TypeToken.get(GsonTypes.resolve(r12.getType(), r13, r13.getGenericSuperclass()));
        r13 = r12.getRawType();
        r02 = r16;
        goto L8
    L12:
        if (r14.length <= 0) goto L19;
        ReflectionAccessFilter.FilterResult r07 = ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters, r13);
        if (r07 == ReflectionAccessFilter.FilterResult.BLOCK_ALL) goto L21;
        if (r07 != ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE) goto L18;
        r02 = true;
        goto L19
    L18:
        r02 = false;
        goto L19
    L21:
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + r13 + " (supertype of " + r26 + "). Register a TypeAdapter for this type or adjust the access filter.");
    L66:
        return new FieldsData(r10, new ArrayList(r11.values()));
    L5:
        return FieldsData.EMPTY;
    }

    private List<String> getFieldNames(Field r52) {
        SerializedName r02 = (SerializedName) r52.getAnnotation(SerializedName.class);
        if (r02 != null) goto L5;
        String r03 = this.fieldNamingPolicy.translateName(r52);
        List<String> r53 = this.fieldNamingPolicy.alternateNames(r52);
    L7:
        if (r53.isEmpty() == true) goto L9;
        ArrayList r12 = new ArrayList(r53.size() + 1);
        r12.add(r03);
        r12.addAll(r53);
        return r12;
    L9:
        return Collections.singletonList(r03);
    L5:
        String r54 = r02.value();
        List<String> r04 = Arrays.asList(r02.alternate());
        r03 = r54;
        r53 = r04;
        goto L7
    }

    private boolean includeField(Field r22, boolean r32) {
        return !this.excluder.excludeField(r22, r32);
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson r11, TypeToken<T> r12) {
        Class<? super T> r6 = r12.getRawType();
        if (Object.class.isAssignableFrom(r6) == true) goto L7;
        return null;
    L7:
        if (ReflectionHelper.isAnonymousOrNonStaticLocal(r6) == true) goto L9;
        ReflectionAccessFilter.FilterResult r02 = ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters, r6);
        if (r02 == ReflectionAccessFilter.FilterResult.BLOCK_ALL) goto L23;
        if (r02 != ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE) goto L15;
        boolean r7 = true;
    L17:
        if (ReflectionHelper.isRecord(r6) == false) goto L21;
        return new RecordAdapter(r6, getBoundFields(r11, r12, r6, r7, true), r7);
    L21:
        return new FieldReflectionAdapter(this.constructorConstructor.get(r12, true), getBoundFields(r11, r12, r6, r7, false));
    L15:
        r7 = false;
        goto L17
    L23:
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + r6 + ". Register a TypeAdapter for this type or adjust the access filter.");
    L9:
        return new AnonymousClass1(this);
    }
}
