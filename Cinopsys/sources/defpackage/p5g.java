package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class p5g extends s3 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.s3
    public final boolean a(r3 r3Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(o5g.a);
        return true;
    }

    @Override // defpackage.s3
    public final ja3[] b(r3 r3Var) {
        this.a.set(null);
        return s06.b;
    }
}
