package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class s53 implements b9e {
    public final AtomicReference a;

    public s53(b9e b9eVar) {
        this.a = new AtomicReference(b9eVar);
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        b9e b9eVar = (b9e) this.a.getAndSet(null);
        if (b9eVar != null) {
            return b9eVar.iterator();
        }
        ds.r("This sequence can be consumed only once.");
        return null;
    }
}
