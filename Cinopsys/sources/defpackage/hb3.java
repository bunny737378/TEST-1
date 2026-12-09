package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class hb3 implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ hb3(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                Object objQ = bv3.q(ja3Var, new xh((Object) ombVar, obj2, obj, (ja3) null, (byte) 3));
                return objQ == jc3Var ? objQ : woiVar;
            default:
                Object objD = ayg.d(ombVar, null, null, new qxb(ombVar, (kb9) obj2, (eu0) obj, (byte) 26), ja3Var, 7);
                return objD == jc3Var ? objD : woiVar;
        }
    }
}
