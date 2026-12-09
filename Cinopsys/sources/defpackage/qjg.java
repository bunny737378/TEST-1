package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qjg implements PointerInputEventHandler, du5 {
    public final /* synthetic */ ut5 q;

    public qjg(ut5 ut5Var) {
        this.q = ut5Var;
    }

    @Override // defpackage.du5
    public final qt5 c() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PointerInputEventHandler) || !(obj instanceof du5)) {
            return false;
        }
        return e77.i(this.q, ((du5) obj).c());
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final /* synthetic */ Object invoke(omb ombVar, ja3 ja3Var) {
        return this.q.p(ombVar, ja3Var);
    }
}
