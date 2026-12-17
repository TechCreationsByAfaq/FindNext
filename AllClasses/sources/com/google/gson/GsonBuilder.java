package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.GsonPreconditions;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.SqlTypesSupport;
import com.google.gson.reflect.TypeToken;
import f5.f;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class GsonBuilder {
    private boolean complexMapKeySerialization;
    private String datePattern;
    private int dateStyle;
    private boolean escapeHtmlChars;
    private Excluder excluder;
    private final List<TypeAdapterFactory> factories;
    private FieldNamingStrategy fieldNamingPolicy;
    private FormattingStyle formattingStyle;
    private boolean generateNonExecutableJson;
    private final List<TypeAdapterFactory> hierarchyFactories;
    private final Map<Type, InstanceCreator<?>> instanceCreators;
    private LongSerializationPolicy longSerializationPolicy;
    private ToNumberStrategy numberToNumberStrategy;
    private ToNumberStrategy objectToNumberStrategy;
    private final ArrayDeque<ReflectionAccessFilter> reflectionFilters;
    private boolean serializeNulls;
    private boolean serializeSpecialFloatingPointValues;
    private Strictness strictness;
    private int timeStyle;
    private boolean useJdkUnsafe;

    public GsonBuilder() {
        this.excluder = Excluder.DEFAULT;
        this.longSerializationPolicy = LongSerializationPolicy.DEFAULT;
        this.fieldNamingPolicy = FieldNamingPolicy.IDENTITY;
        this.instanceCreators = new HashMap();
        this.factories = new ArrayList();
        this.hierarchyFactories = new ArrayList();
        this.serializeNulls = false;
        this.datePattern = Gson.DEFAULT_DATE_PATTERN;
        this.dateStyle = 2;
        this.timeStyle = 2;
        this.complexMapKeySerialization = false;
        this.serializeSpecialFloatingPointValues = false;
        this.escapeHtmlChars = true;
        this.formattingStyle = Gson.DEFAULT_FORMATTING_STYLE;
        this.generateNonExecutableJson = false;
        this.strictness = Gson.DEFAULT_STRICTNESS;
        this.useJdkUnsafe = true;
        this.objectToNumberStrategy = Gson.DEFAULT_OBJECT_TO_NUMBER_STRATEGY;
        this.numberToNumberStrategy = Gson.DEFAULT_NUMBER_TO_NUMBER_STRATEGY;
        this.reflectionFilters = new ArrayDeque();
    }

    private static void addTypeAdaptersForDate(String r42, int r52, int r6, List<TypeAdapterFactory> r7) {
        boolean r02 = SqlTypesSupport.SUPPORTS_SQL_TYPES;
        TypeAdapterFactory r12 = null;
        if (r42 == null) goto L11;
        if (r42.trim().isEmpty() == true) goto L11;
        TypeAdapterFactory r53 = DefaultDateTypeAdapter.DateType.DATE.createAdapterFactory(r42);
        if (r02 == false) goto L9;
        r12 = SqlTypesSupport.TIMESTAMP_DATE_TYPE.createAdapterFactory(r42);
        TypeAdapterFactory r43 = SqlTypesSupport.DATE_DATE_TYPE.createAdapterFactory(r42);
    L19:
        r7.add(r53);
        if (r02 == false) goto L23;
        r7.add(r12);
        r7.add(r43);
        return;
    L23:
        return;
    L9:
        r43 = null;
    L11:
        if (r52 != 2) goto L15;
        if (r6 != 2) goto L15;
        return;
    L15:
        TypeAdapterFactory r44 = DefaultDateTypeAdapter.DateType.DATE.createAdapterFactory(r52, r6);
        if (r02 == false) goto L18;
        r12 = SqlTypesSupport.TIMESTAMP_DATE_TYPE.createAdapterFactory(r52, r6);
        TypeAdapterFactory r54 = SqlTypesSupport.DATE_DATE_TYPE.createAdapterFactory(r52, r6);
        r53 = r44;
        r43 = r54;
        goto L19
    L18:
        r53 = r44;
        goto L9
    }

    private static int checkDateFormatStyle(int r22) {
        if (r22 < 0) goto L7;
        if (r22 > 3) goto L7;
        return r22;
    L7:
        throw new IllegalArgumentException(f.q(r22, "Invalid style: "));
    }

    private static boolean hasNonOverridableAdapter(Type r12) {
        if (r12 != Object.class) goto L5;
        return true;
    L5:
        return false;
    }

    public GsonBuilder addDeserializationExclusionStrategy(ExclusionStrategy r42) {
        Objects.requireNonNull(r42);
        this.excluder = this.excluder.withExclusionStrategy(r42, false, true);
        return this;
    }

    public GsonBuilder addReflectionAccessFilter(ReflectionAccessFilter r22) {
        Objects.requireNonNull(r22);
        this.reflectionFilters.addFirst(r22);
        return this;
    }

    public GsonBuilder addSerializationExclusionStrategy(ExclusionStrategy r42) {
        Objects.requireNonNull(r42);
        this.excluder = this.excluder.withExclusionStrategy(r42, true, false);
        return this;
    }

    public Gson create() {
        int r22 = this.factories.size();
        ArrayList r12 = new ArrayList((this.hierarchyFactories.size() + r22) + 3);
        r12.addAll(this.factories);
        Collections.reverse(r12);
        ArrayList r23 = new ArrayList(this.hierarchyFactories);
        Collections.reverse(r23);
        r12.addAll(r23);
        addTypeAdaptersForDate(this.datePattern, this.dateStyle, this.timeStyle, r12);
        return new Gson(this.excluder, this.fieldNamingPolicy, new HashMap(this.instanceCreators), this.serializeNulls, this.complexMapKeySerialization, this.generateNonExecutableJson, this.escapeHtmlChars, this.formattingStyle, this.strictness, this.serializeSpecialFloatingPointValues, this.useJdkUnsafe, this.longSerializationPolicy, this.datePattern, this.dateStyle, this.timeStyle, new ArrayList(this.factories), new ArrayList(this.hierarchyFactories), r12, this.objectToNumberStrategy, this.numberToNumberStrategy, new ArrayList(this.reflectionFilters));
    }

    public GsonBuilder disableHtmlEscaping() {
        this.escapeHtmlChars = false;
        return this;
    }

    public GsonBuilder disableInnerClassSerialization() {
        this.excluder = this.excluder.disableInnerClassSerialization();
        return this;
    }

    public GsonBuilder disableJdkUnsafe() {
        this.useJdkUnsafe = false;
        return this;
    }

    public GsonBuilder enableComplexMapKeySerialization() {
        this.complexMapKeySerialization = true;
        return this;
    }

    public GsonBuilder excludeFieldsWithModifiers(int... r22) {
        Objects.requireNonNull(r22);
        this.excluder = this.excluder.withModifiers(r22);
        return this;
    }

    public GsonBuilder excludeFieldsWithoutExposeAnnotation() {
        this.excluder = this.excluder.excludeFieldsWithoutExposeAnnotation();
        return this;
    }

    public GsonBuilder generateNonExecutableJson() {
        this.generateNonExecutableJson = true;
        return this;
    }

    public GsonBuilder registerTypeAdapter(Type r42, Object r52) {
        Objects.requireNonNull(r42);
        boolean r02 = r52 instanceof JsonSerializer;
        if (r02 == false) goto L5;
    L12:
        boolean r12 = true;
    L13:
        GsonPreconditions.checkArgument(r12);
        if (hasNonOverridableAdapter(r42) == true) goto L27;
        if ((r52 instanceof InstanceCreator) == false) goto L18;
        this.instanceCreators.put(r42, (InstanceCreator) r52);
    L18:
        if (r02 == false) goto L20;
    L21:
        this.factories.add(TreeTypeAdapter.newFactoryWithMatchRawType(TypeToken.get(r42), r52));
    L23:
        if ((r52 instanceof TypeAdapter) == false) goto L25;
        this.factories.add(TypeAdapters.newFactory(TypeToken.get(r42), (TypeAdapter) r52));
    L25:
        return this;
    L20:
        if ((r52 instanceof JsonDeserializer) == false) goto L23;
    L27:
        throw new IllegalArgumentException("Cannot override built-in adapter for " + r42);
    L5:
        if ((r52 instanceof JsonDeserializer) == true) goto L12;
        if ((r52 instanceof InstanceCreator) == true) goto L12;
        if ((r52 instanceof TypeAdapter) == true) goto L12;
        r12 = false;
        goto L13
    }

    public GsonBuilder registerTypeAdapterFactory(TypeAdapterFactory r22) {
        Objects.requireNonNull(r22);
        this.factories.add(r22);
        return this;
    }

    public GsonBuilder registerTypeHierarchyAdapter(Class<?> r32, Object r42) {
        Objects.requireNonNull(r32);
        boolean r02 = r42 instanceof JsonSerializer;
        if (r02 == false) goto L5;
    L10:
        boolean r12 = true;
    L11:
        GsonPreconditions.checkArgument(r12);
        if ((r42 instanceof JsonDeserializer) == true) goto L14;
        if (r02 == true) goto L14;
    L16:
        if ((r42 instanceof TypeAdapter) == false) goto L18;
        TypeAdapterFactory r33 = TypeAdapters.newTypeHierarchyFactory(r32, (TypeAdapter) r42);
        this.factories.add(r33);
    L18:
        return this;
    L14:
        this.hierarchyFactories.add(TreeTypeAdapter.newTypeHierarchyFactory(r32, r42));
        goto L16
    L5:
        if ((r42 instanceof JsonDeserializer) == true) goto L10;
        if ((r42 instanceof TypeAdapter) == true) goto L10;
        r12 = false;
        goto L11
    }

    public GsonBuilder serializeNulls() {
        this.serializeNulls = true;
        return this;
    }

    public GsonBuilder serializeSpecialFloatingPointValues() {
        this.serializeSpecialFloatingPointValues = true;
        return this;
    }

    public GsonBuilder setDateFormat(String r52) {
        if (r52 != null) goto L10;
    L8:
        this.datePattern = r52;
        return this;
    L10:
        new SimpleDateFormat(r52);     // Catch: IllegalArgumentException -> L5
    L5:
        e = move-exception;
        throw new IllegalArgumentException(f.s("The date pattern '", r52, "' is not valid"), e);
    }

    public GsonBuilder setExclusionStrategies(ExclusionStrategy... r6) {
        Objects.requireNonNull(r6);
        int r02 = r6.length;
        int r12 = 0;
    L3:
        if (r12 >= r02) goto L5;
        ExclusionStrategy r22 = r6[r12];
        this.excluder = this.excluder.withExclusionStrategy(r22, true, true);
        r12 = r12 + 1;
        goto L3
    L5:
        return this;
    }

    public GsonBuilder setFieldNamingPolicy(FieldNamingPolicy r12) {
        return setFieldNamingStrategy(r12);
    }

    public GsonBuilder setFieldNamingStrategy(FieldNamingStrategy r12) {
        Objects.requireNonNull(r12);
        this.fieldNamingPolicy = r12;
        return this;
    }

    public GsonBuilder setFormattingStyle(FormattingStyle r12) {
        Objects.requireNonNull(r12);
        this.formattingStyle = r12;
        return this;
    }

    @Deprecated
    public GsonBuilder setLenient() {
        return setStrictness(Strictness.LENIENT);
    }

    public GsonBuilder setLongSerializationPolicy(LongSerializationPolicy r12) {
        Objects.requireNonNull(r12);
        this.longSerializationPolicy = r12;
        return this;
    }

    public GsonBuilder setNumberToNumberStrategy(ToNumberStrategy r12) {
        Objects.requireNonNull(r12);
        this.numberToNumberStrategy = r12;
        return this;
    }

    public GsonBuilder setObjectToNumberStrategy(ToNumberStrategy r12) {
        Objects.requireNonNull(r12);
        this.objectToNumberStrategy = r12;
        return this;
    }

    public GsonBuilder setPrettyPrinting() {
        return setFormattingStyle(FormattingStyle.PRETTY);
    }

    public GsonBuilder setStrictness(Strictness r12) {
        Objects.requireNonNull(r12);
        this.strictness = r12;
        return this;
    }

    public GsonBuilder setVersion(double r42) {
        if (Double.isNaN(r42) == true) goto L9;
        if (r42 < 0.0d) goto L9;
        this.excluder = this.excluder.withVersion(r42);
        return this;
    L9:
        throw new IllegalArgumentException("Invalid version: " + r42);
    }

    @Deprecated
    public GsonBuilder setDateFormat(int r12) {
        this.dateStyle = checkDateFormatStyle(r12);
        this.datePattern = null;
        return this;
    }

    public GsonBuilder setDateFormat(int r12, int r22) {
        this.dateStyle = checkDateFormatStyle(r12);
        this.timeStyle = checkDateFormatStyle(r22);
        this.datePattern = null;
        return this;
    }

    public GsonBuilder(Gson r7) {
        this.excluder = Excluder.DEFAULT;
        this.longSerializationPolicy = LongSerializationPolicy.DEFAULT;
        this.fieldNamingPolicy = FieldNamingPolicy.IDENTITY;
        HashMap r02 = new HashMap();
        this.instanceCreators = r02;
        ArrayList r12 = new ArrayList();
        this.factories = r12;
        ArrayList r22 = new ArrayList();
        this.hierarchyFactories = r22;
        this.serializeNulls = false;
        this.datePattern = Gson.DEFAULT_DATE_PATTERN;
        this.dateStyle = 2;
        this.timeStyle = 2;
        this.complexMapKeySerialization = false;
        this.serializeSpecialFloatingPointValues = false;
        this.escapeHtmlChars = true;
        this.formattingStyle = Gson.DEFAULT_FORMATTING_STYLE;
        this.generateNonExecutableJson = false;
        this.strictness = Gson.DEFAULT_STRICTNESS;
        this.useJdkUnsafe = true;
        this.objectToNumberStrategy = Gson.DEFAULT_OBJECT_TO_NUMBER_STRATEGY;
        this.numberToNumberStrategy = Gson.DEFAULT_NUMBER_TO_NUMBER_STRATEGY;
        ArrayDeque<ReflectionAccessFilter> r32 = new ArrayDeque();
        this.reflectionFilters = r32;
        this.excluder = r7.excluder;
        this.fieldNamingPolicy = r7.fieldNamingStrategy;
        r02.putAll(r7.instanceCreators);
        this.serializeNulls = r7.serializeNulls;
        this.complexMapKeySerialization = r7.complexMapKeySerialization;
        this.generateNonExecutableJson = r7.generateNonExecutableJson;
        this.escapeHtmlChars = r7.htmlSafe;
        this.formattingStyle = r7.formattingStyle;
        this.strictness = r7.strictness;
        this.serializeSpecialFloatingPointValues = r7.serializeSpecialFloatingPointValues;
        this.longSerializationPolicy = r7.longSerializationPolicy;
        this.datePattern = r7.datePattern;
        this.dateStyle = r7.dateStyle;
        this.timeStyle = r7.timeStyle;
        r12.addAll(r7.builderFactories);
        r22.addAll(r7.builderHierarchyFactories);
        this.useJdkUnsafe = r7.useJdkUnsafe;
        this.objectToNumberStrategy = r7.objectToNumberStrategy;
        this.numberToNumberStrategy = r7.numberToNumberStrategy;
        r32.addAll(r7.reflectionFilters);
    }
}
