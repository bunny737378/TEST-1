package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class mf8 implements tbg {
    public final tbg a;
    public final short b;
    public final Logger c;

    /* JADX WARN: Multi-variable type inference failed */
    public mf8(tbg tbgVar, Logger logger, int i) {
        Level level = Level.CONFIG;
        this.a = tbgVar;
        this.c = logger;
        this.b = i;
    }

    @Override // defpackage.tbg
    public final void b(OutputStream outputStream) throws IOException {
        Level level = Level.CONFIG;
        lf8 lf8Var = new lf8(outputStream, this.c, this.b);
        jf8 jf8Var = lf8Var.q;
        try {
            this.a.b(lf8Var);
            jf8Var.close();
            outputStream.flush();
        } catch (Throwable th) {
            jf8Var.close();
            throw th;
        }
    }
}
