package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class JsonObject extends JsonElement {
    private final LinkedTreeMap<String, JsonElement> members;

    public JsonObject() {
        this.members = new LinkedTreeMap(false);
    }

    public void add(String r22, JsonElement r32) {
        LinkedTreeMap<String, JsonElement> r02 = this.members;
        if (r32 != null) goto L5;
        r32 = JsonNull.INSTANCE;
    L5:
        r02.put(r22, r32);
    }

    public void addProperty(String r22, String r32) {
        if (r32 != null) goto L4;
        JsonElement r33 = JsonNull.INSTANCE;
    L5:
        add(r22, r33);
        return;
    L4:
        r33 = new JsonPrimitive(r32);
        goto L5
    }

    public Map<String, JsonElement> asMap() {
        return this.members;
    }

    @Override // com.google.gson.JsonElement
    public /* bridge */ /* synthetic */ JsonElement deepCopy() {
        return deepCopy();
    }

    public Set<Map.Entry<String, JsonElement>> entrySet() {
        return this.members.entrySet();
    }

    public boolean equals(Object r22) {
        if (r22 != this) goto L4;
    L9:
        return true;
    L4:
        if ((r22 instanceof JsonObject) == true) goto L6;
    L8:
        return false;
    L6:
        if (((JsonObject) r22).members.equals(this.members) == false) goto L8;
        goto L8
    }

    public JsonElement get(String r22) {
        return this.members.get(r22);
    }

    public JsonArray getAsJsonArray(String r22) {
        return (JsonArray) this.members.get(r22);
    }

    public JsonObject getAsJsonObject(String r22) {
        return (JsonObject) this.members.get(r22);
    }

    public JsonPrimitive getAsJsonPrimitive(String r22) {
        return (JsonPrimitive) this.members.get(r22);
    }

    public boolean has(String r22) {
        return this.members.containsKey(r22);
    }

    public int hashCode() {
        return this.members.hashCode();
    }

    public boolean isEmpty() {
        return this.members.isEmpty();
    }

    public Set<String> keySet() {
        return this.members.keySet();
    }

    public JsonElement remove(String r22) {
        return this.members.remove(r22);
    }

    public int size() {
        return this.members.size();
    }

    public void addProperty(String r22, Number r32) {
        if (r32 != null) goto L4;
        JsonElement r33 = JsonNull.INSTANCE;
    L5:
        add(r22, r33);
        return;
    L4:
        r33 = new JsonPrimitive(r32);
        goto L5
    }

    @Override // com.google.gson.JsonElement
    public JsonObject deepCopy() {
        JsonObject r02 = new JsonObject();
        Iterator<Map.Entry<String, JsonElement>> r12 = this.members.entrySet().iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        Map.Entry<String, JsonElement> r22 = r12.next();
        r02.add(r22.getKey(), r22.getValue().deepCopy());
        goto L4
    L6:
        return r02;
    }

    public void addProperty(String r22, Boolean r32) {
        if (r32 != null) goto L4;
        JsonElement r33 = JsonNull.INSTANCE;
    L5:
        add(r22, r33);
        return;
    L4:
        r33 = new JsonPrimitive(r32);
        goto L5
    }

    public void addProperty(String r22, Character r32) {
        if (r32 != null) goto L4;
        JsonElement r33 = JsonNull.INSTANCE;
    L5:
        add(r22, r33);
        return;
    L4:
        r33 = new JsonPrimitive(r32);
        goto L5
    }
}
