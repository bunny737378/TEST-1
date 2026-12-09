package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class li2 implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ni2 t;

    public /* synthetic */ li2(ni2 ni2Var, byte b) {
        this.q = b;
        this.t = ni2Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        ni2 ni2Var = this.t;
        switch (b) {
            case 0:
                Object objS = yy1.S(ombVar, new d24((byte) 20), new qi(ni2Var, (byte) 18), new ee4((byte) 3), new f6(ni2Var, (byte) 11), ja3Var);
                return objS == jc3Var ? objS : woiVar;
            default:
                Object objD = ayg.d(ombVar, null, new mi2(ni2Var, null), new j0(ni2Var, (byte) 18), ja3Var, 3);
                return objD == jc3Var ? objD : woiVar;
        }
    }
}
