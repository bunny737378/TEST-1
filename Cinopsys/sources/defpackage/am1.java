package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class am1 implements PointerInputEventHandler {
    public final /* synthetic */ sh9 q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ v2 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ int x;
    public final /* synthetic */ et5 y;

    public am1(sh9 sh9Var, gt5 gt5Var, e4a e4aVar, v2 v2Var, boolean z, int i, et5 et5Var) {
        this.q = sh9Var;
        this.t = gt5Var;
        this.u = e4aVar;
        this.v = v2Var;
        this.w = z;
        this.x = i;
        this.y = et5Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        Object objV = zr4.v(ombVar, new zl1(this.q, this.t, this.u, this.v, this.w, this.x, this.y, null), ja3Var);
        return objV == jc3.q ? objV : woi.a;
    }
}
