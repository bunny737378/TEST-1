package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z1 implements yn6 {
    public String a;
    public boolean b = true;

    public z1(String str) {
        e(str);
    }

    @Override // defpackage.yn6
    public final String a() {
        return this.a;
    }

    @Override // defpackage.tbg
    public final void b(OutputStream outputStream) throws IOException {
        zr4.A(d(), outputStream, this.b);
        outputStream.flush();
    }

    public abstract InputStream d();

    public void e(String str) {
        this.a = str;
    }
}
