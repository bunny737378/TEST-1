package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class kk0 implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ Object v;

    public kk0(e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.q = (byte) 0;
        this.t = e4aVar;
        this.u = e4aVar2;
        this.v = e4aVar3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        e4a e4aVar = this.u;
        e4a e4aVar2 = this.t;
        Object obj = this.v;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                Object objV = zr4.v(ombVar, new xfi(new vb(e4aVar2, e4aVar, (e4a) obj), null), ja3Var);
                if (objV != jc3Var) {
                    objV = woiVar;
                }
                return objV == jc3Var ? objV : woiVar;
            case 1:
                Object objD = ayg.d(ombVar, null, null, new sm4((db6) obj, e4aVar2, e4aVar, (byte) 8), ja3Var, 7);
                return objD == jc3Var ? objD : woiVar;
            default:
                Object objV2 = zr4.v(ombVar, new tu(new nd9((b4b) obj, e4aVar2, e4aVar, (byte) 17), null, (byte) 1), ja3Var);
                if (objV2 != jc3Var) {
                    objV2 = woiVar;
                }
                return objV2 == jc3Var ? objV2 : woiVar;
        }
    }

    public /* synthetic */ kk0(Object obj, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.v = obj;
        this.t = e4aVar;
        this.u = e4aVar2;
    }
}
