package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ao6 implements tbg {
    public final tbg a;
    public final er4 b;

    public ao6(tbg tbgVar, er4 er4Var) {
        tbgVar.getClass();
        this.a = tbgVar;
        er4Var.getClass();
        this.b = er4Var;
    }

    @Override // defpackage.tbg
    public final void b(OutputStream outputStream) throws IOException {
        this.b.getClass();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new lu5(outputStream));
        this.a.b(gZIPOutputStream);
        gZIPOutputStream.close();
    }
}
