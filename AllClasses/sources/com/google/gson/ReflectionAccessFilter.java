package com.google.gson;

/* loaded from: classes.dex */
public interface ReflectionAccessFilter {
    public static final ReflectionAccessFilter BLOCK_ALL_ANDROID = null;
    public static final ReflectionAccessFilter BLOCK_ALL_JAVA = null;
    public static final ReflectionAccessFilter BLOCK_ALL_PLATFORM = null;
    public static final ReflectionAccessFilter BLOCK_INACCESSIBLE_JAVA = null;

    public enum FilterResult extends Enum<FilterResult> {
        private static final /* synthetic */ FilterResult[] $VALUES = null;
        public static final FilterResult ALLOW = null;
        public static final FilterResult BLOCK_ALL = null;
        public static final FilterResult BLOCK_INACCESSIBLE = null;
        public static final FilterResult INDECISIVE = null;

        static {
            FilterResult r02 = new FilterResult("ALLOW", 0);
            ALLOW = r02;
            FilterResult r12 = new FilterResult("INDECISIVE", 1);
            INDECISIVE = r12;
            FilterResult r32 = new FilterResult("BLOCK_INACCESSIBLE", 2);
            BLOCK_INACCESSIBLE = r32;
            FilterResult r52 = new FilterResult("BLOCK_ALL", 3);
            BLOCK_ALL = r52;
            $VALUES = new FilterResult[]{r02, r12, r32, r52};
        }

        FilterResult(String r12, int r22) {
        }

        public static FilterResult valueOf(String r12) {
            return (FilterResult) Enum.valueOf(FilterResult.class, r12);
        }

        public static FilterResult[] values() {
            return (FilterResult[]) $VALUES.clone();
        }
    }

    static {
        BLOCK_INACCESSIBLE_JAVA = new AnonymousClass1();
        BLOCK_ALL_JAVA = new AnonymousClass2();
        BLOCK_ALL_ANDROID = new AnonymousClass3();
        BLOCK_ALL_PLATFORM = new AnonymousClass4();
    }

    FilterResult check(Class<?> r12);
}
