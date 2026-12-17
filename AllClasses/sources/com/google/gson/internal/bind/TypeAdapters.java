package com.google.gson.internal.bind;

import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes.dex */
public final class TypeAdapters {
    public static final TypeAdapter<AtomicBoolean> ATOMIC_BOOLEAN = null;
    public static final TypeAdapterFactory ATOMIC_BOOLEAN_FACTORY = null;
    public static final TypeAdapter<AtomicInteger> ATOMIC_INTEGER = null;
    public static final TypeAdapter<AtomicIntegerArray> ATOMIC_INTEGER_ARRAY = null;
    public static final TypeAdapterFactory ATOMIC_INTEGER_ARRAY_FACTORY = null;
    public static final TypeAdapterFactory ATOMIC_INTEGER_FACTORY = null;
    public static final TypeAdapter<BigDecimal> BIG_DECIMAL = null;
    public static final TypeAdapter<BigInteger> BIG_INTEGER = null;
    public static final TypeAdapter<BitSet> BIT_SET = null;
    public static final TypeAdapterFactory BIT_SET_FACTORY = null;
    public static final TypeAdapter<Boolean> BOOLEAN = null;
    public static final TypeAdapter<Boolean> BOOLEAN_AS_STRING = null;
    public static final TypeAdapterFactory BOOLEAN_FACTORY = null;
    public static final TypeAdapter<Number> BYTE = null;
    public static final TypeAdapterFactory BYTE_FACTORY = null;
    public static final TypeAdapter<Calendar> CALENDAR = null;
    public static final TypeAdapterFactory CALENDAR_FACTORY = null;
    public static final TypeAdapter<Character> CHARACTER = null;
    public static final TypeAdapterFactory CHARACTER_FACTORY = null;
    public static final TypeAdapter<Class> CLASS = null;
    public static final TypeAdapterFactory CLASS_FACTORY = null;
    public static final TypeAdapter<Currency> CURRENCY = null;
    public static final TypeAdapterFactory CURRENCY_FACTORY = null;
    public static final TypeAdapter<Number> DOUBLE = null;
    public static final TypeAdapterFactory ENUM_FACTORY = null;
    public static final TypeAdapter<Number> FLOAT = null;
    public static final TypeAdapter<InetAddress> INET_ADDRESS = null;
    public static final TypeAdapterFactory INET_ADDRESS_FACTORY = null;
    public static final TypeAdapter<Number> INTEGER = null;
    public static final TypeAdapterFactory INTEGER_FACTORY = null;
    public static final TypeAdapter<JsonElement> JSON_ELEMENT = null;
    public static final TypeAdapterFactory JSON_ELEMENT_FACTORY = null;
    public static final TypeAdapter<LazilyParsedNumber> LAZILY_PARSED_NUMBER = null;
    public static final TypeAdapter<Locale> LOCALE = null;
    public static final TypeAdapterFactory LOCALE_FACTORY = null;
    public static final TypeAdapter<Number> LONG = null;
    public static final TypeAdapter<Number> SHORT = null;
    public static final TypeAdapterFactory SHORT_FACTORY = null;
    public static final TypeAdapter<String> STRING = null;
    public static final TypeAdapter<StringBuffer> STRING_BUFFER = null;
    public static final TypeAdapterFactory STRING_BUFFER_FACTORY = null;
    public static final TypeAdapter<StringBuilder> STRING_BUILDER = null;
    public static final TypeAdapterFactory STRING_BUILDER_FACTORY = null;
    public static final TypeAdapterFactory STRING_FACTORY = null;
    public static final TypeAdapter<URI> URI = null;
    public static final TypeAdapterFactory URI_FACTORY = null;
    public static final TypeAdapter<URL> URL = null;
    public static final TypeAdapterFactory URL_FACTORY = null;
    public static final TypeAdapter<UUID> UUID = null;
    public static final TypeAdapterFactory UUID_FACTORY = null;

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$33, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass33 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken = null;

        static {
            int[] r02 = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = r02;
            r02[JsonToken.NUMBER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BOOLEAN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        TypeAdapter<Class> r02 = new AnonymousClass1().nullSafe();
        CLASS = r02;
        CLASS_FACTORY = newFactory(Class.class, r02);
        TypeAdapter<BitSet> r03 = new AnonymousClass2().nullSafe();
        BIT_SET = r03;
        BIT_SET_FACTORY = newFactory(BitSet.class, r03);
        TypeAdapter<Boolean> r04 = new AnonymousClass3();
        BOOLEAN = r04;
        BOOLEAN_AS_STRING = new AnonymousClass4();
        BOOLEAN_FACTORY = newFactory(Boolean.TYPE, Boolean.class, r04);
        TypeAdapter<Number> r05 = new AnonymousClass5();
        BYTE = r05;
        BYTE_FACTORY = newFactory(Byte.TYPE, Byte.class, r05);
        TypeAdapter<Number> r06 = new AnonymousClass6();
        SHORT = r06;
        SHORT_FACTORY = newFactory(Short.TYPE, Short.class, r06);
        TypeAdapter<Number> r07 = new AnonymousClass7();
        INTEGER = r07;
        INTEGER_FACTORY = newFactory(Integer.TYPE, Integer.class, r07);
        TypeAdapter<AtomicInteger> r08 = new AnonymousClass8().nullSafe();
        ATOMIC_INTEGER = r08;
        ATOMIC_INTEGER_FACTORY = newFactory(AtomicInteger.class, r08);
        TypeAdapter<AtomicBoolean> r09 = new AnonymousClass9().nullSafe();
        ATOMIC_BOOLEAN = r09;
        ATOMIC_BOOLEAN_FACTORY = newFactory(AtomicBoolean.class, r09);
        TypeAdapter<AtomicIntegerArray> r010 = new AnonymousClass10().nullSafe();
        ATOMIC_INTEGER_ARRAY = r010;
        ATOMIC_INTEGER_ARRAY_FACTORY = newFactory(AtomicIntegerArray.class, r010);
        LONG = new AnonymousClass11();
        FLOAT = new AnonymousClass12();
        DOUBLE = new AnonymousClass13();
        TypeAdapter<Character> r011 = new AnonymousClass14();
        CHARACTER = r011;
        CHARACTER_FACTORY = newFactory(Character.TYPE, Character.class, r011);
        TypeAdapter<String> r012 = new AnonymousClass15();
        STRING = r012;
        BIG_DECIMAL = new AnonymousClass16();
        BIG_INTEGER = new AnonymousClass17();
        LAZILY_PARSED_NUMBER = new AnonymousClass18();
        STRING_FACTORY = newFactory(String.class, r012);
        TypeAdapter<StringBuilder> r013 = new AnonymousClass19();
        STRING_BUILDER = r013;
        STRING_BUILDER_FACTORY = newFactory(StringBuilder.class, r013);
        TypeAdapter<StringBuffer> r014 = new AnonymousClass20();
        STRING_BUFFER = r014;
        STRING_BUFFER_FACTORY = newFactory(StringBuffer.class, r014);
        TypeAdapter<URL> r015 = new AnonymousClass21();
        URL = r015;
        URL_FACTORY = newFactory(URL.class, r015);
        TypeAdapter<URI> r016 = new AnonymousClass22();
        URI = r016;
        URI_FACTORY = newFactory(URI.class, r016);
        TypeAdapter<InetAddress> r017 = new AnonymousClass23();
        INET_ADDRESS = r017;
        INET_ADDRESS_FACTORY = newTypeHierarchyFactory(InetAddress.class, r017);
        TypeAdapter<UUID> r018 = new AnonymousClass24();
        UUID = r018;
        UUID_FACTORY = newFactory(UUID.class, r018);
        TypeAdapter<Currency> r019 = new AnonymousClass25().nullSafe();
        CURRENCY = r019;
        CURRENCY_FACTORY = newFactory(Currency.class, r019);
        TypeAdapter<Calendar> r020 = new AnonymousClass26();
        CALENDAR = r020;
        CALENDAR_FACTORY = newFactoryForMultipleTypes(Calendar.class, GregorianCalendar.class, r020);
        TypeAdapter<Locale> r021 = new AnonymousClass27();
        LOCALE = r021;
        LOCALE_FACTORY = newFactory(Locale.class, r021);
        JsonElementTypeAdapter r022 = JsonElementTypeAdapter.ADAPTER;
        JSON_ELEMENT = r022;
        JSON_ELEMENT_FACTORY = newTypeHierarchyFactory(JsonElement.class, r022);
        ENUM_FACTORY = EnumTypeAdapter.FACTORY;
    }

    private TypeAdapters() {
        throw new UnsupportedOperationException();
    }

    public static <TT> TypeAdapterFactory newFactory(final TypeToken<TT> r12, final TypeAdapter<TT> r22) {
        return new AnonymousClass28(r12, r22);
    }

    public static <TT> TypeAdapterFactory newFactoryForMultipleTypes(final Class<TT> r12, final Class<? extends TT> r22, final TypeAdapter<? super TT> r32) {
        return new AnonymousClass31(r12, r22, r32);
    }

    public static <T1> TypeAdapterFactory newTypeHierarchyFactory(final Class<T1> r12, final TypeAdapter<T1> r22) {
        return new AnonymousClass32(r12, r22);
    }

    public static <TT> TypeAdapterFactory newFactory(final Class<TT> r12, final TypeAdapter<TT> r22) {
        return new AnonymousClass29(r12, r22);
    }

    public static <TT> TypeAdapterFactory newFactory(final Class<TT> r12, final Class<TT> r22, final TypeAdapter<? super TT> r32) {
        return new AnonymousClass30(r12, r22, r32);
    }
}
