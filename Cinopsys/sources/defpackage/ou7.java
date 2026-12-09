package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class ou7 implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mu7 t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ ou7(mu7 mu7Var, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = mu7Var;
        this.u = e4aVar;
        this.v = e4aVar2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                Object objD = ayg.d(ombVar, null, null, new nu7(this.t, ombVar, this.u, this.v, (byte) 0), ja3Var, 7);
                return objD == jc3Var ? objD : woiVar;
            default:
                nu7 nu7Var = new nu7(this.t, ombVar, this.u, this.v, (byte) 1);
                Object objT = yy1.T(ombVar, new or4(nu7Var, (byte) 25), null, null, new om5(nu7Var, (byte) 4), ja3Var, 6);
                return objT == jc3Var ? objT : woiVar;
        }
    }
}
