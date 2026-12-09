package defpackage;

import android.graphics.RenderEffect;
import android.os.Trace;
import java.io.File;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x06 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;

    public /* synthetic */ x06(uid uidVar, et5 et5Var) {
        this.q = (byte) 5;
        this.t = et5Var;
    }

    @Override // defpackage.et5
    public final Object b() throws Throwable {
        Object acdVar;
        byte b = this.q;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                try {
                    acdVar = et5Var.b();
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null && !(thA instanceof RuntimeException)) {
                    throw thA;
                }
                if (acdVar instanceof acd) {
                    return null;
                }
                return acdVar;
            case 1:
                try {
                    return (List) et5Var.b();
                } catch (SSLPeerUnverifiedException unused) {
                    return mp4.q;
                }
            case 2:
                et5Var.b();
                return woi.a;
            case 3:
                lra.z(et5Var.b());
                return null;
            case 4:
                File file = (File) et5Var.b();
                file.getClass();
                String name = file.getName();
                name.getClass();
                if (!xcg.s1('.', name, "").equals("preferences_pb")) {
                    fn2.e(file, " does not match required extension for Preferences file: preferences_pb", "File extension for file: ");
                    return null;
                }
                File absoluteFile = file.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            default:
                Trace.beginSection("HazeGlass.createRenderEffect");
                try {
                    return zid.b((sjb) et5Var.b(), new String[]{"content"}, new RenderEffect[]{null});
                } finally {
                    Trace.endSection();
                }
        }
    }

    public /* synthetic */ x06(et5 et5Var, byte b) {
        this.q = b;
        this.t = et5Var;
    }
}
