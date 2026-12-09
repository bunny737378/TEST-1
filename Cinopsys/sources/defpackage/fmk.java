package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class fmk extends jmk {
    public static final fmk b = new fmk(kmk.a);
    public final AtomicReference a;

    public fmk(kmk kmkVar) {
        this.a = new AtomicReference(kmkVar);
    }

    @Override // defpackage.jmk
    public final void a(String str, Level level, boolean z) {
        ((jmk) this.a.get()).a(str, level, z);
    }

    @Override // defpackage.jmk
    public final qmk b() {
        return ((jmk) this.a.get()).b();
    }

    @Override // defpackage.jmk
    public final rn3 c() {
        return ((jmk) this.a.get()).c();
    }
}
