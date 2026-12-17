package com.mapbox.bindgen;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public class HashMapKeyValueExtractor {
    private final Object[] keys;
    private final Object[] values;

    public HashMapKeyValueExtractor(HashMap<Object, Object> r52) {
        Set<Object> r02 = r52.keySet();
        int r12 = r02.size();
        this.keys = new Object[r12];
        this.values = new Object[r12];
        Iterator<Object> r03 = r02.iterator();
        int r13 = 0;
    L4:
        if (r03.hasNext() == false) goto L6;
        Object r22 = r03.next();
        this.keys[r13] = r22;
        this.values[r13] = r52.get(r22);
        r13 = r13 + 1;
        goto L4
    }

    public Object[] getKeys() {
        return this.keys;
    }

    public Object[] getValues() {
        return this.values;
    }
}
