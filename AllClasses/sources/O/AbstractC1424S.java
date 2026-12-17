package o;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* renamed from: o.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1424S {
    public static TextClassifier a(TextView r12) {
        TextClassificationManager r13 = (TextClassificationManager) r12.getContext().getSystemService(TextClassificationManager.class);
        if (r13 == null) goto L7;
        return r13.getTextClassifier();
    L7:
        return TextClassifier.NO_OP;
    }
}
