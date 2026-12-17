package G2;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2717a = 0;

    static {
        Pattern.compile("\\$\\{(.*?)\\}");
    }

    public static String a(String r12) {
        if (TextUtils.isEmpty(r12) == false) goto L6;
        return null;
    L6:
        return r12;
    }
}
