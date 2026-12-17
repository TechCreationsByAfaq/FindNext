package F3;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final byte f2273a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final byte f2274b = 0;

    static {
        f2273a = Byte.parseByte("01110000", 2);
        f2274b = Byte.parseByte("00001111", 2);
    }

    public static String a() {
        UUID r02 = UUID.randomUUID();
        ByteBuffer r12 = ByteBuffer.wrap(new byte[17]);
        r12.putLong(r02.getMostSignificantBits());
        r12.putLong(r02.getLeastSignificantBits());
        byte[] r03 = r12.array();
        byte r22 = r03[0];
        r03[16] = r22;
        r03[0] = (byte) ((r22 & f2274b) | f2273a);
        return new String(Base64.encode(r03, 11), Charset.defaultCharset()).substring(0, 22);
    }
}
