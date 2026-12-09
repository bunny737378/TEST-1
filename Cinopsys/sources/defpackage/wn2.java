package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class wn2 implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ eh7 u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;

    public /* synthetic */ wn2(int i, eh7 eh7Var, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = i;
        this.u = eh7Var;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                Object objD = ayg.d(ombVar, null, null, new vn2(ombVar, this.t, this.u, this.v, this.w, (byte) 0), ja3Var, 7);
                return objD == jc3Var ? objD : woiVar;
            default:
                vn2 vn2Var = new vn2(ombVar, this.t, this.u, this.v, this.w, (byte) 1);
                Object objT = yy1.T(ombVar, new j0(vn2Var, (byte) 20), null, null, new f6(vn2Var, (byte) 12), ja3Var, 6);
                return objT == jc3Var ? objT : woiVar;
        }
    }
}
