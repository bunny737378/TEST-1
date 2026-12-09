package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class itc implements PointerInputEventHandler {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ hc3 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ yz w;
    public final /* synthetic */ yz x;

    public itc(boolean z, boolean z2, hc3 hc3Var, gt5 gt5Var, yz yzVar, yz yzVar2) {
        this.q = z;
        this.t = z2;
        this.u = hc3Var;
        this.v = gt5Var;
        this.w = yzVar;
        this.x = yzVar2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        h97 h97Var = new h97(this.q, ombVar, (byte) 3);
        ok5 ok5Var = new ok5(ombVar, (byte) 24);
        Object objV = zr4.v(ombVar, new htc(h97Var, new h97(ok5Var, this.t, (byte) 4), this.u, this.v, this.w, this.x, ok5Var, null), ja3Var);
        return objV == jc3.q ? objV : woi.a;
    }
}
