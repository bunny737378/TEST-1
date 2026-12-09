package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class pgg implements AutoCloseable {
    public final vgl q;

    public pgg(vgl vglVar) {
        this.q = vglVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        ((rgg) this.q.t).close();
    }
}
