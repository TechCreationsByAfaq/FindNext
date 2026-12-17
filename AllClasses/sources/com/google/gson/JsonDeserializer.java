package com.google.gson;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public interface JsonDeserializer<T> {
    T deserialize(JsonElement r12, Type r22, JsonDeserializationContext r32);
}
