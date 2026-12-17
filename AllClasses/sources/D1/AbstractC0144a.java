package D1;

import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/* renamed from: D1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0144a {
    public static boolean a(File r42, File r52) {
        Files.move(r42.toPath(), r52.toPath(), new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});     // Catch: IOException -> L5
        return true;
    L5:
        return false;
    }
}
