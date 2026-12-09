package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes.dex */
public final class uu implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ uu(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        byte b2 = 0;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var2 = null;
        Object obj = this.t;
        switch (b) {
            case 0:
                Object objV = zr4.v(ombVar, new tu((vu) obj, ja3Var2, b2), ja3Var);
                return objV == jc3Var ? objV : woiVar;
            case 1:
                Object objV2 = zr4.v(ombVar, new xm1((c3a) obj, ja3Var2, b2), ja3Var);
                return objV2 == jc3Var ? objV2 : woiVar;
            default:
                Object objQ = bv3.q(ja3Var, new nq6((byte) 4, ja3Var2, (Object) ombVar, obj));
                return objQ == jc3Var ? objQ : woiVar;
        }
    }
}
