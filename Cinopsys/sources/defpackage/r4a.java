package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class r4a {
    public final AtomicReference a = new AtomicReference(null);
    public final v4a b = new v4a();

    public final Object a(k4a k4aVar, gt5 gt5Var, la3 la3Var) {
        return bv3.q(la3Var, new pu2(k4aVar, this, gt5Var, (ja3) null));
    }

    public final void b(o4a o4aVar) {
        while (true) {
            AtomicReference atomicReference = this.a;
            o4a o4aVar2 = (o4a) atomicReference.get();
            if (o4aVar2 != null && o4aVar.a.compareTo(o4aVar2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            do {
                if (atomicReference.compareAndSet(o4aVar2, o4aVar)) {
                    if (o4aVar2 != null) {
                        o4aVar2.b.l(new eg5());
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == o4aVar2);
        }
    }
}
