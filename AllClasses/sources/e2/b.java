package E2;

import android.util.Base64;
import com.google.android.gms.common.internal.I;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class b {
    public static final void b(StringBuilder r22, a r32, Object r42) {
        int r12 = r32.f2168b;
        if (r12 != 11) goto L5;
        Class r33 = r32.f2174m;
        I.g(r33);
        r22.append(((b) r33.cast(r42)).toString());
        return;
    L5:
        if (r12 != 7) goto L8;
        r22.append("\"");
        r22.append(G2.c.a((String) r42));
        r22.append("\"");
        return;
    L8:
        r22.append(r42);
    }

    public static final Object zaD(a r12, Object r22) {
        D2.a r13 = r12.f2177p;
        if (r13 == null) goto L10;
        int r23 = ((Integer) r22).intValue();
        String r24 = (String) r13.f1559c.get(r23);
        if (r24 == null) goto L7;
        return r24;
    L7:
        if (r13.f1558b.containsKey("gms_unknown") == true) goto L9;
        return r24;
    L9:
        return "gms_unknown";
    L10:
        return r22;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(a r52, Object r6) {
        D2.a r02 = r52.f2177p;
        I.g(r02);
        HashMap r03 = r02.f1558b;
        Integer r62 = (Integer) r03.get((String) r6);
        Integer r63 = r62;
        if (r62 != null) goto L5;
        r63 = (Integer) r03.get("gms_unknown");
    L5:
        I.g(r63);
        int r04 = r52.f2170d;
        String r12 = r52.f2172f;
        switch(r04) {
            case 0: goto L23;
            case 1: goto L21;
            case 2: goto L19;
            case 3: goto L8;
            case 4: goto L17;
            case 5: goto L15;
            case 6: goto L13;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L9;
            default: goto L8;
        };
    L9:
        setDecodedBytesInternal(r52, r12, (byte[]) r63);
        return;
    L11:
        setStringInternal(r52, r12, (String) r63);
        return;
    L13:
        setBooleanInternal(r52, r12, ((Boolean) r63).booleanValue());
        return;
    L15:
        zab(r52, r12, (BigDecimal) r63);
        return;
    L17:
        zan(r52, r12, ((Double) r63).doubleValue());
        return;
    L19:
        setLongInternal(r52, r12, ((Long) r63).longValue());
        return;
    L21:
        zaf(r52, r12, (BigInteger) r63);
        return;
    L23:
        setIntegerInternal(r52, r12, r63.intValue());
        return;
    L8:
        throw new IllegalStateException(f5.f.q(r04, "Unsupported type for conversion: "));
    }

    public <T extends b> void addConcreteTypeArrayInternal(a r12, String r22, ArrayList<T> r32) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    public <T extends b> void addConcreteTypeInternal(a r12, String r22, T r32) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    public abstract Map<String, a> getFieldMappings();

    public Object getFieldValue(a r6) {
        String r12 = r6.f2172f;
        if (r6.f2174m == null) goto L17;
        if (getValueObject(r12) != null) goto L7;
        boolean r22 = true;
    L8:
        if (r22 == false) goto L15;
        return getClass().getMethod("get" + Character.toUpperCase(r12.charAt(0)) + r12.substring(1), new Class[0]).invoke(this, new Object[0]);
    L11:
        e = move-exception;
        throw new RuntimeException(e);
    L15:
        throw new IllegalStateException("Concrete field shouldn't be value object: " + r6.f2172f);
    L7:
        r22 = false;
        goto L8
    L17:
        return getValueObject(r12);
    }

    public abstract Object getValueObject(String r12);

    public boolean isFieldSet(a r32) {
        if (r32.f2170d != 11) goto L11;
        if (r32.f2171e == false) goto L9;
        throw new UnsupportedOperationException("Concrete type arrays not supported");
    L9:
        throw new UnsupportedOperationException("Concrete types not supported");
    L11:
        return isPrimitiveFieldSet(r32.f2172f);
    }

    public abstract boolean isPrimitiveFieldSet(String r12);

    public void setBooleanInternal(a r12, String r22, boolean r32) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    public void setDecodedBytesInternal(a r12, String r22, byte[] r32) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    public void setIntegerInternal(a r12, String r22, int r32) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    public void setLongInternal(a r12, String r22, long r32) {
        throw new UnsupportedOperationException("Long not supported");
    }

    public void setStringInternal(a r12, String r22, String r32) {
        throw new UnsupportedOperationException("String not supported");
    }

    public void setStringMapInternal(a r12, String r22, Map<String, String> r32) {
        throw new UnsupportedOperationException("String map not supported");
    }

    public void setStringsInternal(a r12, String r22, ArrayList<String> r32) {
        throw new UnsupportedOperationException("String list not supported");
    }

    public String toString() {
        Map<String, a> r02 = getFieldMappings();
        StringBuilder r12 = new StringBuilder(100);
        Iterator<String> r22 = r02.keySet().iterator();
    L4:
        if (r22.hasNext() == false) goto L32;
        String r32 = r22.next();
        a r42 = r02.get(r32);
        if (isFieldSet(r42) == false) goto L4;
        Object r52 = zaD(r42, getFieldValue(r42));
        if (r12.length() != 0) goto L10;
        r12.append("{");
    L11:
        r12.append("\"");
        r12.append(r32);
        r12.append("\":");
        if (r52 == null) goto L13;
        int r8 = 0;
        switch(r42.f2170d) {
            case 8: goto L30;
            case 9: goto L29;
            case 10: goto L28;
            default: goto L17;
        };
    L28:
        G2.b.f(r12, (HashMap) r52);
        goto L4
    L29:
        r12.append("\"");
        r12.append(Base64.encodeToString((byte[]) r52, 10));
        r12.append("\"");
        goto L4
    L30:
        r12.append("\"");
        r12.append(Base64.encodeToString((byte[]) r52, 0));
        r12.append("\"");
        goto L4
    L17:
        if (r42.f2169c == true) goto L18;
        b(r12, r42, r52);
        goto L4
    L18:
        ArrayList r53 = (ArrayList) r52;
        r12.append("[");
        int r33 = r53.size();
    L19:
        if (r8 >= r33) goto L26;
        if (r8 <= 0) goto L22;
        r12.append(",");
    L22:
        Object r6 = r53.get(r8);
        if (r6 == null) goto L25;
        b(r12, r42, r6);
    L25:
        r8 = r8 + 1;
        goto L19
    L26:
        r12.append("]");
        goto L4
    L13:
        r12.append("null");
        goto L4
    L10:
        r12.append(",");
        goto L11
    L32:
        if (r12.length() <= 0) goto L34;
        r12.append("}");
    L36:
        return r12.toString();
    L34:
        r12.append("{}");
        goto L36
    }

    public final void zaA(a r22, String r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        setStringInternal(r22, r22.f2172f, r32);
    }

    public final void zaB(a r22, Map r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        setStringMapInternal(r22, r22.f2172f, r32);
    }

    public final void zaC(a r22, ArrayList r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        setStringsInternal(r22, r22.f2172f, r32);
    }

    public final void zaa(a r22, BigDecimal r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zab(r22, r22.f2172f, r32);
    }

    public void zab(a r12, String r22, BigDecimal r32) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    public final void zac(a r22, ArrayList r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zad(r22, r22.f2172f, r32);
    }

    public void zad(a r12, String r22, ArrayList r32) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    public final void zae(a r22, BigInteger r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zaf(r22, r22.f2172f, r32);
    }

    public void zaf(a r12, String r22, BigInteger r32) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    public final void zag(a r22, ArrayList r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zah(r22, r22.f2172f, r32);
    }

    public void zah(a r12, String r22, ArrayList r32) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public final void zai(a r22, boolean r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, Boolean.valueOf(r32));
        return;
    L6:
        setBooleanInternal(r22, r22.f2172f, r32);
    }

    public final void zaj(a r22, ArrayList r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zak(r22, r22.f2172f, r32);
    }

    public void zak(a r12, String r22, ArrayList r32) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public final void zal(a r22, byte[] r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        setDecodedBytesInternal(r22, r22.f2172f, r32);
    }

    public final void zam(a r22, double r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, Double.valueOf(r32));
        return;
    L6:
        zan(r22, r22.f2172f, r32);
    }

    public void zan(a r12, String r22, double r32) {
        throw new UnsupportedOperationException("Double not supported");
    }

    public final void zao(a r22, ArrayList r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zap(r22, r22.f2172f, r32);
    }

    public void zap(a r12, String r22, ArrayList r32) {
        throw new UnsupportedOperationException("Double list not supported");
    }

    public final void zaq(a r22, float r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, Float.valueOf(r32));
        return;
    L6:
        zar(r22, r22.f2172f, r32);
    }

    public void zar(a r12, String r22, float r32) {
        throw new UnsupportedOperationException("Float not supported");
    }

    public final void zas(a r22, ArrayList r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zat(r22, r22.f2172f, r32);
    }

    public void zat(a r12, String r22, ArrayList r32) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    public final void zau(a r22, int r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, Integer.valueOf(r32));
        return;
    L6:
        setIntegerInternal(r22, r22.f2172f, r32);
    }

    public final void zav(a r22, ArrayList r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zaw(r22, r22.f2172f, r32);
    }

    public void zaw(a r12, String r22, ArrayList r32) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    public final void zax(a r22, long r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, Long.valueOf(r32));
        return;
    L6:
        setLongInternal(r22, r22.f2172f, r32);
    }

    public final void zay(a r22, ArrayList r32) {
        if (r22.f2177p == null) goto L6;
        a(r22, r32);
        return;
    L6:
        zaz(r22, r22.f2172f, r32);
    }

    public void zaz(a r12, String r22, ArrayList r32) {
        throw new UnsupportedOperationException("Long list not supported");
    }
}
