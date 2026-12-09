package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class nu6 implements PointerInputEventHandler {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ yz q;
    public final /* synthetic */ yz t;
    public final /* synthetic */ hc3 u;
    public final /* synthetic */ l76 v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ e4a x;
    public final /* synthetic */ float y;
    public final /* synthetic */ ev3 z;

    public nu6(yz yzVar, yz yzVar2, hc3 hc3Var, l76 l76Var, e4a e4aVar, e4a e4aVar2, float f, ev3 ev3Var, e4a e4aVar3) {
        this.q = yzVar;
        this.t = yzVar2;
        this.u = hc3Var;
        this.v = l76Var;
        this.w = e4aVar;
        this.x = e4aVar2;
        this.y = f;
        this.z = ev3Var;
        this.A = e4aVar3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        Object objV = zr4.v(ombVar, new mu6(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, null), ja3Var);
        return objV == jc3.q ? objV : woi.a;
    }
}
