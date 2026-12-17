package com.google.gson;

import java.lang.reflect.Field;
import java.util.List;

/* loaded from: classes.dex */
public enum FieldNamingPolicy extends Enum<FieldNamingPolicy> implements FieldNamingStrategy {
    private static final /* synthetic */ FieldNamingPolicy[] $VALUES = null;
    public static final FieldNamingPolicy IDENTITY = null;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES = null;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DOTS = null;
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES = null;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE = null;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES = null;
    public static final FieldNamingPolicy UPPER_CASE_WITH_UNDERSCORES = null;

    static {
        final String r12 = "IDENTITY";
        final int r22 = 0;
        FieldNamingPolicy r02 = new AnonymousClass1(r12, r22);
        IDENTITY = r02;
        final String r32 = "UPPER_CAMEL_CASE";
        final int r42 = 1;
        FieldNamingPolicy r13 = new AnonymousClass2(r32, r42);
        UPPER_CAMEL_CASE = r13;
        final String r52 = "UPPER_CAMEL_CASE_WITH_SPACES";
        final int r6 = 2;
        FieldNamingPolicy r33 = new AnonymousClass3(r52, r6);
        UPPER_CAMEL_CASE_WITH_SPACES = r33;
        final String r7 = "UPPER_CASE_WITH_UNDERSCORES";
        final int r8 = 3;
        FieldNamingPolicy r53 = new AnonymousClass4(r7, r8);
        UPPER_CASE_WITH_UNDERSCORES = r53;
        final String r9 = "LOWER_CASE_WITH_UNDERSCORES";
        final int r10 = 4;
        FieldNamingPolicy r72 = new AnonymousClass5(r9, r10);
        LOWER_CASE_WITH_UNDERSCORES = r72;
        final String r11 = "LOWER_CASE_WITH_DASHES";
        final int r122 = 5;
        FieldNamingPolicy r92 = new AnonymousClass6(r11, r122);
        LOWER_CASE_WITH_DASHES = r92;
        final String r132 = "LOWER_CASE_WITH_DOTS";
        final int r14 = 6;
        FieldNamingPolicy r112 = new AnonymousClass7(r132, r14);
        LOWER_CASE_WITH_DOTS = r112;
        $VALUES = new FieldNamingPolicy[]{r02, r13, r33, r53, r72, r92, r112};
    }

    FieldNamingPolicy(String r12, int r22) {
    }

    public static String separateCamelCase(String r52, char r6) {
        StringBuilder r02 = new StringBuilder();
        int r12 = r52.length();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L11;
        char r32 = r52.charAt(r22);
        if (Character.isUpperCase(r32) == false) goto L9;
        if (r02.length() == 0) goto L9;
        r02.append(r6);
    L9:
        r02.append(r32);
        r22 = r22 + 1;
        goto L3
    L11:
        return r02.toString();
    }

    public static String upperCaseFirstLetter(String r52) {
        int r02 = r52.length();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L16;
        char r32 = r52.charAt(r22);
        if (Character.isLetter(r32) == true) goto L7;
        r22 = r22 + 1;
        goto L3
    L7:
        if (Character.isUpperCase(r32) == false) goto L9;
        return r52;
    L9:
        char r03 = Character.toUpperCase(r32);
        if (r22 != 0) goto L14;
        return r03 + r52.substring(1);
    L14:
        return r52.substring(0, r22) + r03 + r52.substring(r22 + 1);
    L16:
        return r52;
    }

    public static FieldNamingPolicy valueOf(String r12) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, r12);
    }

    public static FieldNamingPolicy[] values() {
        return (FieldNamingPolicy[]) $VALUES.clone();
    }

    @Override // com.google.gson.FieldNamingStrategy
    public final /* synthetic */ List alternateNames(Field r12) {
        return a.a(this, r12);
    }

    /* synthetic */ FieldNamingPolicy(String r12, int r22, AnonymousClass1 r32) {
        this(r12, r22);
    }
}
