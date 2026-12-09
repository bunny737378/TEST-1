package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class oca extends r0 implements u97 {
    public static final oca t = new oca(akd.H);

    @Override // defpackage.u97
    public final md4 M(boolean z, gt5 gt5Var, boolean z2) {
        return qca.q;
    }

    @Override // defpackage.u97
    public final md4 W(gt5 gt5Var) {
        return qca.q;
    }

    @Override // defpackage.u97
    public final boolean c() {
        return true;
    }

    @Override // defpackage.u97
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.u97
    public final b9e p() {
        return sp4.a;
    }

    @Override // defpackage.u97
    public final z92 r(da7 da7Var) {
        return qca.q;
    }

    @Override // defpackage.u97
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.u97
    public final Object v(ja3 ja3Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.u97
    public final CancellationException z() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.u97
    public final void l(CancellationException cancellationException) {
    }
}
