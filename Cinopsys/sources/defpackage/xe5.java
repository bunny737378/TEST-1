package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: classes.dex */
public final class xe5 {
    public static mp3 a(q9e q9eVar, vgl vglVar, da3 da3Var, et5 et5Var) {
        try {
            System.loadLibrary("datastore_shared_counter");
            fb5 fb5Var = new fb5(q9eVar, new pn6(da3Var, (byte) 11), et5Var);
            yb3 yb3VarH = zsk.H(da3Var);
            yb3VarH.getClass();
            mp4 mp4Var = mp4.q;
            return new mp3(fb5Var, bn1.N(new vt(ql2.f1(mp4Var, mp4Var), null, (byte) 4)), vglVar, yb3VarH);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return cz1.U(q9eVar, vglVar, da3Var, et5Var);
        }
    }

    public static void b(File file) {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            if (parentFile.exists() && !parentFile.isDirectory() && e77.i(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                vbd.t("Failed to delete conflicting file: ", parentFile);
                return;
            }
            if (parentFile.isDirectory()) {
                return;
            }
            if (Build.VERSION.SDK_INT < 26) {
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                vbd.t("Failed to create directory: ", parentFile);
                return;
            }
            try {
                Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
            } catch (Exception e) {
                throw new IOException("Failed to create directory: " + parentFile, e);
            }
        }
    }
}
