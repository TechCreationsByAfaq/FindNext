package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* loaded from: classes.dex */
public final class NumberTypeAdapter extends TypeAdapter<Number> {
    private static final TypeAdapterFactory LAZILY_PARSED_NUMBER_FACTORY = null;
    private final ToNumberStrategy toNumberStrategy;

    /* renamed from: com.google.gson.internal.bind.NumberTypeAdapter$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken = null;

        static {
            int[] r02 = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = r02;
            r02[JsonToken.NULL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NUMBER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        LAZILY_PARSED_NUMBER_FACTORY = newFactory(ToNumberPolicy.LAZILY_PARSED_NUMBER);
    }

    private NumberTypeAdapter(ToNumberStrategy r12) {
        this.toNumberStrategy = r12;
    }

    public static TypeAdapterFactory getFactory(ToNumberStrategy r12) {
        if (r12 != ToNumberPolicy.LAZILY_PARSED_NUMBER) goto L7;
        return LAZILY_PARSED_NUMBER_FACTORY;
    L7:
        return newFactory(r12);
    }

    private static TypeAdapterFactory newFactory(ToNumberStrategy r12) {
        final NumberTypeAdapter r02 = new NumberTypeAdapter(r12);
        return new AnonymousClass1(r02);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Number read(JsonReader r12) {
        return read(r12);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter r12, Number r22) {
        write2(r12, r22);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    public Number read(JsonReader r52) {
        JsonToken r02 = r52.peek();
        int r12 = AnonymousClass2.$SwitchMap$com$google$gson$stream$JsonToken[r02.ordinal()];
        if (r12 != 1) goto L5;
        r52.nextNull();
        return null;
    L5:
        if (r12 == 2) goto L12;
        if (r12 == 3) goto L12;
        throw new JsonSyntaxException("Expecting number, got: " + r02 + "; at path " + r52.getPath());
    L12:
        return this.toNumberStrategy.readNumber(r52);
    }

    /* renamed from: write, reason: avoid collision after fix types in other method */
    public void write2(JsonWriter r12, Number r22) {
        r12.value(r22);
    }
}
