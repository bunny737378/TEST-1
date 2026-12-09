package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class eb5 implements qi2 {
    public final File a;
    public final q9e b;
    public final AtomicBoolean c;

    public eb5(File file, q9e q9eVar) {
        q9eVar.getClass();
        this.a = file;
        this.b = q9eVar;
        this.c = new AtomicBoolean(false);
    }

    @Override // defpackage.qi2
    public final void close() {
        this.c.set(true);
    }
}
