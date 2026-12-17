package com.google.gson;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SerializationDelegatingTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.SqlTypesSupport;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class Gson {
    static final boolean DEFAULT_COMPLEX_MAP_KEYS = false;
    static final String DEFAULT_DATE_PATTERN = null;
    static final boolean DEFAULT_ESCAPE_HTML = true;
    static final FieldNamingStrategy DEFAULT_FIELD_NAMING_STRATEGY = null;
    static final FormattingStyle DEFAULT_FORMATTING_STYLE = null;
    static final boolean DEFAULT_JSON_NON_EXECUTABLE = false;
    static final ToNumberStrategy DEFAULT_NUMBER_TO_NUMBER_STRATEGY = null;
    static final ToNumberStrategy DEFAULT_OBJECT_TO_NUMBER_STRATEGY = null;
    static final boolean DEFAULT_SERIALIZE_NULLS = false;
    static final boolean DEFAULT_SPECIALIZE_FLOAT_VALUES = false;
    static final Strictness DEFAULT_STRICTNESS = null;
    static final boolean DEFAULT_USE_JDK_UNSAFE = true;
    private static final String JSON_NON_EXECUTABLE_PREFIX = ")]}'\n";
    final List<TypeAdapterFactory> builderFactories;
    final List<TypeAdapterFactory> builderHierarchyFactories;
    final boolean complexMapKeySerialization;
    private final ConstructorConstructor constructorConstructor;
    final String datePattern;
    final int dateStyle;
    final Excluder excluder;
    final List<TypeAdapterFactory> factories;
    final FieldNamingStrategy fieldNamingStrategy;
    final FormattingStyle formattingStyle;
    final boolean generateNonExecutableJson;
    final boolean htmlSafe;
    final Map<Type, InstanceCreator<?>> instanceCreators;
    private final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    final LongSerializationPolicy longSerializationPolicy;
    final ToNumberStrategy numberToNumberStrategy;
    final ToNumberStrategy objectToNumberStrategy;
    final List<ReflectionAccessFilter> reflectionFilters;
    final boolean serializeNulls;
    final boolean serializeSpecialFloatingPointValues;
    final Strictness strictness;
    private final ThreadLocal<Map<TypeToken<?>, TypeAdapter<?>>> threadLocalAdapterResults;
    final int timeStyle;
    private final ConcurrentMap<TypeToken<?>, TypeAdapter<?>> typeTokenCache;
    final boolean useJdkUnsafe;

    public static class FutureTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {
        private TypeAdapter<T> delegate;

        public FutureTypeAdapter() {
            this.delegate = null;
        }

        private TypeAdapter<T> delegate() {
            TypeAdapter<T> r02 = this.delegate;
            if (r02 == null) goto L6;
            return r02;
        L6:
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
        public TypeAdapter<T> getSerializationDelegate() {
            return delegate();
        }

        @Override // com.google.gson.TypeAdapter
        public T read(JsonReader r22) {
            return delegate().read(r22);
        }

        public void setDelegate(TypeAdapter<T> r22) {
            if (this.delegate != null) goto L7;
            this.delegate = r22;
            return;
        L7:
            throw new AssertionError("Delegate is already set");
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter r22, T r32) {
            delegate().write(r22, r32);
        }
    }

    static {
        DEFAULT_FORMATTING_STYLE = FormattingStyle.COMPACT;
        DEFAULT_DATE_PATTERN = null;
        DEFAULT_FIELD_NAMING_STRATEGY = FieldNamingPolicy.IDENTITY;
        DEFAULT_OBJECT_TO_NUMBER_STRATEGY = ToNumberPolicy.DOUBLE;
        DEFAULT_NUMBER_TO_NUMBER_STRATEGY = ToNumberPolicy.LAZILY_PARSED_NUMBER;
    }

    public Gson() {
        this(Excluder.DEFAULT, DEFAULT_FIELD_NAMING_STRATEGY, Collections.emptyMap(), false, false, false, true, DEFAULT_FORMATTING_STYLE, DEFAULT_STRICTNESS, false, true, LongSerializationPolicy.DEFAULT, DEFAULT_DATE_PATTERN, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), DEFAULT_OBJECT_TO_NUMBER_STRATEGY, DEFAULT_NUMBER_TO_NUMBER_STRATEGY, Collections.emptyList());
    }

    private static void assertFullConsumption(Object r02, JsonReader r12) {
        /*  JADX ERROR: Simple mode code generation failed
            java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
            	at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
            	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
            	at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
            	at java.base/java.util.Objects.checkIndex(Objects.java:385)
            	at java.base/java.util.ArrayList.get(ArrayList.java:427)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:361)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:323)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:286)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            if (r0 == 0) goto L23
            com.google.gson.stream.JsonToken r0 = r1.peek()     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L15
            com.google.gson.stream.JsonToken r1 = com.google.gson.stream.JsonToken.END_DOCUMENT     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L15
            if (r0 != r1) goto Lb
            goto L23
        Lb:
            com.google.gson.JsonSyntaxException r0 = new com.google.gson.JsonSyntaxException     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L15
            java.lang.String r1 = "JSON document was not fully consumed."
            r0.<init>(r1)     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L15
            throw r0     // Catch: java.io.IOException -> L13 com.google.gson.stream.MalformedJsonException -> L15
        L13:
            r0 = move-exception
            goto L17
        L15:
            r0 = move-exception
            goto L1d
        L17:
            com.google.gson.JsonIOException r1 = new com.google.gson.JsonIOException
            r1.<init>(r0)
            throw r1
        L1d:
            com.google.gson.JsonSyntaxException r1 = new com.google.gson.JsonSyntaxException
            r1.<init>(r0)
            throw r1
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.Gson.assertFullConsumption(java.lang.Object, com.google.gson.stream.JsonReader):void");
    }

    private static TypeAdapter<AtomicLong> atomicLongAdapter(final TypeAdapter<Number> r12) {
        return new AnonymousClass4(r12).nullSafe();
    }

    private static TypeAdapter<AtomicLongArray> atomicLongArrayAdapter(final TypeAdapter<Number> r12) {
        return new AnonymousClass5(r12).nullSafe();
    }

    public static void checkValidFloatingPoint(double r22) {
        if (Double.isNaN(r22) == true) goto L8;
        if (Double.isInfinite(r22) == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(r22 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    private TypeAdapter<Number> doubleAdapter(boolean r12) {
        if (r12 == false) goto L6;
        return TypeAdapters.DOUBLE;
    L6:
        return new AnonymousClass1(this);
    }

    private TypeAdapter<Number> floatAdapter(boolean r12) {
        if (r12 == false) goto L6;
        return TypeAdapters.FLOAT;
    L6:
        return new AnonymousClass2(this);
    }

    private static TypeAdapter<Number> longAdapter(LongSerializationPolicy r12) {
        if (r12 != LongSerializationPolicy.DEFAULT) goto L7;
        return TypeAdapters.LONG;
    L7:
        return new AnonymousClass3();
    }

    @Deprecated
    public Excluder excluder() {
        return this.excluder;
    }

    public FieldNamingStrategy fieldNamingStrategy() {
        return this.fieldNamingStrategy;
    }

    public <T> T fromJson(String r12, Class<T> r22) {
        return (T) fromJson(r12, TypeToken.get(r22));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> TypeAdapter<T> getAdapter(TypeToken<T> r7) {
        Objects.requireNonNull(r7, "type must not be null");
        TypeAdapter<T> r02 = (TypeAdapter) this.typeTokenCache.get(r7);
        if (r02 == null) goto L5;
        return r02;
    L5:
        Map<? extends TypeToken<?>, ? extends TypeAdapter<?>> r03 = this.threadLocalAdapterResults.get();
        if (r03 != null) goto L8;
        r03 = new HashMap();
        this.threadLocalAdapterResults.set(r03);
        boolean r12 = true;
    L32:
        FutureTypeAdapter r22 = new FutureTypeAdapter();     // Catch: Throwable -> L19
        r03.put(r7, r22);     // Catch: Throwable -> L19
        Iterator<TypeAdapterFactory> r32 = this.factories.iterator();     // Catch: Throwable -> L19
        TypeAdapter<T> r42 = null;
    L14:
        if (r32.hasNext() == false) goto L21;
        r42 = r32.next().create(this, r7);     // Catch: Throwable -> L19
        if (r42 == null) goto L14;
        r22.setDelegate(r42);     // Catch: Throwable -> L19
        r03.put(r7, r42);     // Catch: Throwable -> L19
    L21:
        if (r12 == false) goto L23;
        this.threadLocalAdapterResults.remove();
    L23:
        if (r42 == null) goto L28;
        if (r12 == false) goto L26;
        this.typeTokenCache.putAll(r03);
    L26:
        return r42;
    L28:
        throw new IllegalArgumentException("GSON (2.13.1) cannot handle " + r7);
    L19:
        th = move-exception;
        if (r12 == false) goto L31;
        this.threadLocalAdapterResults.remove();
    L31:
        throw th;
    L8:
        TypeAdapter<T> r13 = (TypeAdapter) r03.get(r7);
        if (r13 == null) goto L11;
        return r13;
    L11:
        r12 = false;
        goto L32
    }

    public <T> TypeAdapter<T> getDelegateAdapter(TypeAdapterFactory r42, TypeToken<T> r52) {
        Objects.requireNonNull(r42, "skipPast must not be null");
        Objects.requireNonNull(r52, "type must not be null");
        if (this.jsonAdapterFactory.isClassJsonAdapterFactory(r52, r42) == false) goto L5;
        r42 = this.jsonAdapterFactory;
    L5:
        Iterator<TypeAdapterFactory> r02 = this.factories.iterator();
        boolean r12 = false;
    L7:
        if (r02.hasNext() == false) goto L15;
        TypeAdapterFactory r22 = r02.next();
        if (r12 == false) goto L10;
        TypeAdapter<T> r23 = r22.create(this, r52);
        if (r23 == null) goto L7;
        return r23;
    L10:
        if (r22 != r42) goto L7;
        r12 = true;
        goto L7
    L15:
        if (r12 == true) goto L19;
        return getAdapter(r52);
    L19:
        throw new IllegalArgumentException("GSON cannot serialize or deserialize " + r52);
    }

    public boolean htmlSafe() {
        return this.htmlSafe;
    }

    public GsonBuilder newBuilder() {
        return new GsonBuilder(this);
    }

    public JsonReader newJsonReader(Reader r22) {
        JsonReader r02 = new JsonReader(r22);
        Strictness r23 = this.strictness;
        if (r23 != null) goto L5;
        r23 = Strictness.LEGACY_STRICT;
    L5:
        r02.setStrictness(r23);
        return r02;
    }

    public JsonWriter newJsonWriter(Writer r22) {
        if (this.generateNonExecutableJson == false) goto L5;
        r22.write(JSON_NON_EXECUTABLE_PREFIX);
    L5:
        JsonWriter r02 = new JsonWriter(r22);
        r02.setFormattingStyle(this.formattingStyle);
        r02.setHtmlSafe(this.htmlSafe);
        Strictness r23 = this.strictness;
        if (r23 != null) goto L8;
        r23 = Strictness.LEGACY_STRICT;
    L8:
        r02.setStrictness(r23);
        r02.setSerializeNulls(this.serializeNulls);
        return r02;
    }

    public boolean serializeNulls() {
        return this.serializeNulls;
    }

    public String toJson(Object r22) {
        if (r22 != null) goto L6;
        return toJson(JsonNull.INSTANCE);
    L6:
        return toJson(r22, r22.getClass());
    }

    public JsonElement toJsonTree(Object r22) {
        if (r22 != null) goto L6;
        return JsonNull.INSTANCE;
    L6:
        return toJsonTree(r22, r22.getClass());
    }

    public String toString() {
        return "{serializeNulls:" + this.serializeNulls + ",factories:" + this.factories + ",instanceCreators:" + this.constructorConstructor + "}";
    }

    public <T> T fromJson(String r12, Type r22) {
        return (T) fromJson(r12, TypeToken.get(r22));
    }

    public <T> T fromJson(String r22, TypeToken<T> r32) {
        if (r22 != null) goto L6;
        return null;
    L6:
        return (T) fromJson(new StringReader(r22), r32);
    }

    public String toJson(Object r22, Type r32) {
        StringWriter r02 = new StringWriter();
        toJson(r22, r32, r02);
        return r02.toString();
    }

    public JsonElement toJsonTree(Object r22, Type r32) {
        JsonTreeWriter r02 = new JsonTreeWriter();
        toJson(r22, r32, r02);
        return r02.get();
    }

    public <T> T fromJson(Reader r12, Class<T> r22) {
        return (T) fromJson(r12, TypeToken.get(r22));
    }

    public <T> T fromJson(Reader r12, Type r22) {
        return (T) fromJson(r12, TypeToken.get(r22));
    }

    public void toJson(Object r22, Appendable r32) {
        if (r22 == null) goto L4;
        toJson(r22, r22.getClass(), r32);
        return;
    L4:
        toJson(JsonNull.INSTANCE, r32);
    }

    public <T> T fromJson(Reader r12, TypeToken<T> r22) {
        JsonReader r13 = newJsonReader(r12);
        T r23 = (T) fromJson(r13, r22);
        assertFullConsumption(r23, r13);
        return r23;
    }

    public Gson(Excluder r14, FieldNamingStrategy r15, Map<Type, InstanceCreator<?>> r16, boolean r17, boolean r18, boolean r19, boolean r20, FormattingStyle r21, Strictness r22, boolean r23, boolean r24, LongSerializationPolicy r25, String r26, int r27, int r28, List<TypeAdapterFactory> r29, List<TypeAdapterFactory> r30, List<TypeAdapterFactory> r31, ToNumberStrategy r32, ToNumberStrategy r33, List<ReflectionAccessFilter> r34) {
        this.threadLocalAdapterResults = new ThreadLocal();
        this.typeTokenCache = new ConcurrentHashMap();
        this.excluder = r14;
        this.fieldNamingStrategy = r15;
        this.instanceCreators = r16;
        ConstructorConstructor r8 = new ConstructorConstructor(r16, r24, r34);
        this.constructorConstructor = r8;
        this.serializeNulls = r17;
        this.complexMapKeySerialization = r18;
        this.generateNonExecutableJson = r19;
        this.htmlSafe = r20;
        this.formattingStyle = r21;
        this.strictness = r22;
        this.serializeSpecialFloatingPointValues = r23;
        this.useJdkUnsafe = r24;
        this.longSerializationPolicy = r25;
        this.datePattern = r26;
        this.dateStyle = r27;
        this.timeStyle = r28;
        this.builderFactories = r29;
        this.builderHierarchyFactories = r30;
        this.objectToNumberStrategy = r32;
        this.numberToNumberStrategy = r33;
        this.reflectionFilters = r34;
        ArrayList r10 = new ArrayList();
        r10.add(TypeAdapters.JSON_ELEMENT_FACTORY);
        r10.add(ObjectTypeAdapter.getFactory(r32));
        r10.add(r14);
        r10.addAll(r31);
        r10.add(TypeAdapters.STRING_FACTORY);
        r10.add(TypeAdapters.INTEGER_FACTORY);
        r10.add(TypeAdapters.BOOLEAN_FACTORY);
        r10.add(TypeAdapters.BYTE_FACTORY);
        r10.add(TypeAdapters.SHORT_FACTORY);
        TypeAdapter<Number> r210 = longAdapter(r25);
        r10.add(TypeAdapters.newFactory(Long.TYPE, Long.class, r210));
        r10.add(TypeAdapters.newFactory(Double.TYPE, Double.class, doubleAdapter(r23)));
        r10.add(TypeAdapters.newFactory(Float.TYPE, Float.class, floatAdapter(r23)));
        r10.add(NumberTypeAdapter.getFactory(r33));
        r10.add(TypeAdapters.ATOMIC_INTEGER_FACTORY);
        r10.add(TypeAdapters.ATOMIC_BOOLEAN_FACTORY);
        r10.add(TypeAdapters.newFactory(AtomicLong.class, atomicLongAdapter(r210)));
        r10.add(TypeAdapters.newFactory(AtomicLongArray.class, atomicLongArrayAdapter(r210)));
        r10.add(TypeAdapters.ATOMIC_INTEGER_ARRAY_FACTORY);
        r10.add(TypeAdapters.CHARACTER_FACTORY);
        r10.add(TypeAdapters.STRING_BUILDER_FACTORY);
        r10.add(TypeAdapters.STRING_BUFFER_FACTORY);
        r10.add(TypeAdapters.newFactory(BigDecimal.class, TypeAdapters.BIG_DECIMAL));
        r10.add(TypeAdapters.newFactory(BigInteger.class, TypeAdapters.BIG_INTEGER));
        r10.add(TypeAdapters.newFactory(LazilyParsedNumber.class, TypeAdapters.LAZILY_PARSED_NUMBER));
        r10.add(TypeAdapters.URL_FACTORY);
        r10.add(TypeAdapters.URI_FACTORY);
        r10.add(TypeAdapters.UUID_FACTORY);
        r10.add(TypeAdapters.CURRENCY_FACTORY);
        r10.add(TypeAdapters.LOCALE_FACTORY);
        r10.add(TypeAdapters.INET_ADDRESS_FACTORY);
        r10.add(TypeAdapters.BIT_SET_FACTORY);
        r10.add(DefaultDateTypeAdapter.DEFAULT_STYLE_FACTORY);
        r10.add(TypeAdapters.CALENDAR_FACTORY);
        if (SqlTypesSupport.SUPPORTS_SQL_TYPES == false) goto L5;
        r10.add(SqlTypesSupport.TIME_FACTORY);
        r10.add(SqlTypesSupport.DATE_FACTORY);
        r10.add(SqlTypesSupport.TIMESTAMP_FACTORY);
    L5:
        r10.add(ArrayTypeAdapter.FACTORY);
        r10.add(TypeAdapters.CLASS_FACTORY);
        r10.add(new CollectionTypeAdapterFactory(r8));
        r10.add(new MapTypeAdapterFactory(r8, r18));
        JsonAdapterAnnotationTypeAdapterFactory r211 = new JsonAdapterAnnotationTypeAdapterFactory(r8);
        this.jsonAdapterFactory = r211;
        r10.add(r211);
        r10.add(TypeAdapters.ENUM_FACTORY);
        r10.add(new ReflectiveTypeAdapterFactory(r8, r15, r14, r211, r34));
        this.factories = Collections.unmodifiableList(r10);
    }

    public void toJson(Object r12, Type r22, Appendable r32) {
        toJson(r12, r22, newJsonWriter(Streams.writerForAppendable(r32)));     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public <T> T fromJson(JsonReader r12, Type r22) {
        return (T) fromJson(r12, TypeToken.get(r22));
    }

    public <T> T fromJson(JsonReader r9, TypeToken<T> r10) {
        Strictness r22 = r9.getStrictness();
        Strictness r32 = this.strictness;
        if (r32 == null) goto L6;
        r9.setStrictness(r32);
    L46:
        r9.peek();     // Catch: Throwable -> L17 AssertionError -> L19 IOException -> L21 IllegalStateException -> L23 EOFException -> L35
        boolean r33 = false;
        TypeAdapter<T> r42 = getAdapter(r10);     // Catch: Throwable -> L17 AssertionError -> L19 IOException -> L21 IllegalStateException -> L23 EOFException -> L25
        T r52 = r42.read(r9);     // Catch: Throwable -> L17 AssertionError -> L19 IOException -> L21 IllegalStateException -> L23 EOFException -> L25
        Class r6 = Primitives.wrap(r10.getRawType());     // Catch: Throwable -> L17 AssertionError -> L19 IOException -> L21 IllegalStateException -> L23 EOFException -> L25
        if (r52 != null) goto L13;
    L27:
        r9.setStrictness(r22);
        return r52;
    L13:
        if (r6.isInstance(r52) == true) goto L27;
        throw new ClassCastException("Type adapter '" + r42 + "' returned wrong type; requested " + r10.getRawType() + " but got instance of " + r52.getClass() + "\nVerify that the adapter was registered for the correct type.");     // Catch: Throwable -> L17 AssertionError -> L19 IOException -> L21 IllegalStateException -> L23 EOFException -> L25
    L25:
        e = e;
    L37:
        if (r33 == false) goto L41;
        r9.setStrictness(r22);
        return null;
    L41:
        throw new JsonSyntaxException(e);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r9.setStrictness(r22);
        throw th;
    L35:
        e = e;
        r33 = true;
    L21:
        e = move-exception;
        throw new JsonSyntaxException(e);     // Catch: Throwable -> L17
    L19:
        e = move-exception;
        throw new AssertionError("AssertionError (GSON 2.13.1): " + e.getMessage(), e);     // Catch: Throwable -> L17
    L23:
        e = move-exception;
        throw new JsonSyntaxException(e);     // Catch: Throwable -> L17
    L6:
        if (r9.getStrictness() != Strictness.LEGACY_STRICT) goto L46;
        r9.setStrictness(Strictness.LENIENT);
        goto L46
    }

    public void toJson(Object r6, Type r7, JsonWriter r8) {
        TypeAdapter r72 = getAdapter(TypeToken.get(r7));
        Strictness r12 = r8.getStrictness();
        Strictness r22 = this.strictness;
        if (r22 == null) goto L6;
        r8.setStrictness(r22);
    L8:
        boolean r23 = r8.isHtmlSafe();
        boolean r32 = r8.getSerializeNulls();
        r8.setHtmlSafe(this.htmlSafe);
        r8.setSerializeNulls(this.serializeNulls);
        r72.write(r8, r6);     // Catch: Throwable -> L12 AssertionError -> L14 IOException -> L17
        r8.setStrictness(r12);
        r8.setHtmlSafe(r23);
        r8.setSerializeNulls(r32);
        return;
    L12:
        th = move-exception;
        r8.setStrictness(r12);
        r8.setHtmlSafe(r23);
        r8.setSerializeNulls(r32);
        throw th;
    L17:
        e = move-exception;
        throw new JsonIOException(e);     // Catch: Throwable -> L12
    L14:
        e = move-exception;
        throw new AssertionError("AssertionError (GSON 2.13.1): " + e.getMessage(), e);     // Catch: Throwable -> L12
    L6:
        if (r8.getStrictness() != Strictness.LEGACY_STRICT) goto L8;
        r8.setStrictness(Strictness.LENIENT);
        goto L8
    }

    public <T> TypeAdapter<T> getAdapter(Class<T> r12) {
        return getAdapter(TypeToken.get(r12));
    }

    public String toJson(JsonElement r22) {
        StringWriter r02 = new StringWriter();
        toJson(r22, r02);
        return r02.toString();
    }

    public <T> T fromJson(JsonElement r12, Class<T> r22) {
        return (T) fromJson(r12, TypeToken.get(r22));
    }

    public <T> T fromJson(JsonElement r12, Type r22) {
        return (T) fromJson(r12, TypeToken.get(r22));
    }

    public void toJson(JsonElement r12, Appendable r22) {
        toJson(r12, newJsonWriter(Streams.writerForAppendable(r22)));     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new JsonIOException(e);
    }

    public <T> T fromJson(JsonElement r22, TypeToken<T> r32) {
        if (r22 != null) goto L6;
        return null;
    L6:
        return (T) fromJson(new JsonTreeReader(r22), r32);
    }

    public void toJson(JsonElement r7, JsonWriter r8) {
        Strictness r12 = r8.getStrictness();
        boolean r22 = r8.isHtmlSafe();
        boolean r32 = r8.getSerializeNulls();
        r8.setHtmlSafe(this.htmlSafe);
        r8.setSerializeNulls(this.serializeNulls);
        Strictness r42 = this.strictness;
        if (r42 == null) goto L6;
        r8.setStrictness(r42);
    L21:
        Streams.write(r7, r8);     // Catch: Throwable -> L11 AssertionError -> L13 IOException -> L16
        r8.setStrictness(r12);
        r8.setHtmlSafe(r22);
        r8.setSerializeNulls(r32);
        return;
    L11:
        th = move-exception;
        r8.setStrictness(r12);
        r8.setHtmlSafe(r22);
        r8.setSerializeNulls(r32);
        throw th;
    L16:
        e = move-exception;
        throw new JsonIOException(e);     // Catch: Throwable -> L11
    L13:
        e = move-exception;
        throw new AssertionError("AssertionError (GSON 2.13.1): " + e.getMessage(), e);     // Catch: Throwable -> L11
    L6:
        if (r8.getStrictness() != Strictness.LEGACY_STRICT) goto L21;
        r8.setStrictness(Strictness.LENIENT);
        goto L21
    }
}
