package okhttp3;

import java.io.IOException;

/* loaded from: classes.dex */
public interface Callback {
    void onFailure(Call r12, IOException r22);

    void onResponse(Call r12, Response r22);
}
