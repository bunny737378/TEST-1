package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class jtc implements PointerInputEventHandler {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ int u;

    public jtc(boolean z, gt5 gt5Var, int i) {
        this.q = z;
        this.t = gt5Var;
        this.u = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        Object objD = ayg.d(ombVar, null, null, new uw6(ombVar, this.q, this.t, this.u), ja3Var, 7);
        return objD == jc3.q ? objD : woi.a;
    }
}
