package okhttp3;

import Y5.j;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class WebSocketListener {
    public WebSocketListener() {
    }

    public void onClosed(WebSocket r12, int r22, String r32) {
    }

    public void onClosing(WebSocket r12, int r22, String r32) {
        l.g(r12, "webSocket");
        l.g(r32, "reason");
    }

    public void onFailure(WebSocket r12, Throwable r22, Response r32) {
    }

    public void onMessage(WebSocket r12, j r22) {
        l.g(r22, "bytes");
    }

    public void onOpen(WebSocket r12, Response r22) {
    }

    public void onMessage(WebSocket r12, String r22) {
    }
}
