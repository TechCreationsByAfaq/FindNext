package com.mapbox.common.experimental.wss_backend;

/* loaded from: classes.dex */
public class Data {
    private Type type;
    private Object value;

    public enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type BYTE_ARRAY = null;
        public static final Type STRING = null;

        private static /* synthetic */ Type[] $values() {
            return new Type[]{BYTE_ARRAY, STRING};
        }

        static {
            BYTE_ARRAY = new Type("BYTE_ARRAY", 0);
            STRING = new Type("STRING", 1);
            $VALUES = $values();
        }

        Type(String r12, int r22) {
        }

        public static Type valueOf(String r12) {
            return (Type) Enum.valueOf(Type.class, r12);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public Data(byte[] r22) {
        this.type = Type.BYTE_ARRAY;
        this.value = r22;
    }

    public static Data valueOf(byte[] r12) {
        return new Data(r12);
    }

    public byte[] getByteArray() {
        if (isByteArray() == false) goto L7;
        return (byte[]) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (byte[])");
    }

    public String getString() {
        if (isString() == false) goto L7;
        return (String) this.value;
    L7:
        throw new IllegalStateException("The content of the variant does not have type (String)");
    }

    public Type getTypeInfo() {
        return this.type;
    }

    public boolean isByteArray() {
        if (this.type != Type.BYTE_ARRAY) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isString() {
        if (this.type != Type.STRING) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        return String.valueOf(this.value);
    }

    public static Data valueOf(String r12) {
        return new Data(r12);
    }

    public Data(String r22) {
        this.type = Type.STRING;
        this.value = r22;
    }
}
