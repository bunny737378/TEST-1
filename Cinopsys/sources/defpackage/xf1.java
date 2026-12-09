package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class xf1 implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lqh t;

    public /* synthetic */ xf1(lqh lqhVar, byte b) {
        this.q = b;
        this.t = lqhVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        lqh lqhVar = this.t;
        switch (b) {
            case 0:
                Object objQ = bv3.q(ja3Var, new wf1(ombVar, lqhVar, null, (byte) 0));
                return objQ == jc3Var ? objQ : woiVar;
            default:
                Object objQ2 = bv3.q(ja3Var, new wf1(ombVar, lqhVar, null, (byte) 1));
                return objQ2 == jc3Var ? objQ2 : woiVar;
        }
    }
}
