package com.google.gson;

import java.lang.reflect.Field;
import java.util.List;

/* loaded from: classes.dex */
public interface FieldNamingStrategy {
    List<String> alternateNames(Field r12);

    String translateName(Field r12);
}
