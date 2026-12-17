package H1;

import java.util.Map;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class a extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2764a = null;

    static {
        f2764a = new a(1);
    }

    @Override // B5.c
    public final Object invoke(Object r8) {
        Map.Entry r82 = (Map.Entry) r8;
        l.g(r82, "entry");
        Object r02 = r82.getValue();
        if ((r02 instanceof byte[]) == false) goto L11;
        byte[] r03 = (byte[]) r02;
        l.g(r03, "<this>");
        StringBuilder r12 = new StringBuilder();
        r12.append("[");
        int r22 = r03.length;
        int r32 = 0;
        int r42 = 0;
    L5:
        if (r32 >= r22) goto L10;
        byte r52 = r03[r32];
        r42 = r42 + 1;
        if (r42 <= 1) goto L9;
        r12.append(", ");
    L9:
        r12.append(String.valueOf(r52));
        r32 = r32 + 1;
        goto L5
    L10:
        r12.append("]");
        String r04 = r12.toString();
    L13:
        return "  " + ((e) r82.getKey()).f2771a + " = " + r04;
    L11:
        r04 = String.valueOf(r82.getValue());
        goto L13
    }
}
