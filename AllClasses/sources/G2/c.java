package G2;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f2716a = null;

    static {
        Pattern.compile("\\\\.");
        f2716a = Pattern.compile("[\\\\\"/\b\f\n\r\t]");
    }

    public static String a(String r42) {
        if (TextUtils.isEmpty(r42) == true) goto L57;
        Matcher r02 = f2716a.matcher(r42);
        StringBuffer r12 = null;
    L6:
        if (r02.find() == false) goto L29;
        if (r12 != null) goto L9;
        r12 = new StringBuffer();
    L9:
        char r22 = r02.group().charAt(0);
        if (r22 != '\f') goto L12;
        r02.appendReplacement(r12, "\\\\f");
        goto L6
    L12:
        if (r22 != '\r') goto L14;
        r02.appendReplacement(r12, "\\\\r");
        goto L6
    L14:
        if (r22 != '\"') goto L16;
        r02.appendReplacement(r12, "\\\\\\\"");
        goto L6
    L16:
        if (r22 != '/') goto L18;
        r02.appendReplacement(r12, "\\\\/");
        goto L6
    L18:
        if (r22 != '\\') goto L19;
        r02.appendReplacement(r12, "\\\\\\\\");
        goto L6
    L19:
        switch(r22) {
            case 8: goto L23;
            case 9: goto L22;
            case 10: goto L21;
            default: goto L6;
        };
    L21:
        r02.appendReplacement(r12, "\\\\n");
        goto L6
    L22:
        r02.appendReplacement(r12, "\\\\t");
        goto L6
    L23:
        r02.appendReplacement(r12, "\\\\b");
        goto L6
    L29:
        if (r12 == null) goto L58;
        r02.appendTail(r12);
        return r12.toString();
    L58:
        return r42;
    L57:
        return r42;
    }
}
