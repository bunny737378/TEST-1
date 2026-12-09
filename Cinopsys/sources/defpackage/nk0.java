package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class nk0 implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public nk0(uj0 uj0Var, v2 v2Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.q = (byte) 0;
        this.v = uj0Var;
        this.w = v2Var;
        this.t = e4aVar;
        this.u = e4aVar2;
        this.x = e4aVar3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj = this.x;
        Object obj2 = this.w;
        Object obj3 = this.v;
        switch (b) {
            case 0:
                Object objD = ayg.d(ombVar, null, null, new t9((Object) ombVar, obj3, obj2, (Object) this.t, (Object) this.u, obj, (byte) 4), ja3Var, 7);
                return objD == jc3Var ? objD : woiVar;
            case 1:
                Object objD2 = ayg.d(ombVar, new p9(obj3, obj2, obj, this.t, this.u, (byte) 9), null, null, ja3Var, 14);
                return objD2 == jc3Var ? objD2 : woiVar;
            default:
                hqc hqcVar = (hqc) obj3;
                Object objQ = bv3.q(ja3Var, new y53((Object) ombVar, (Object) hqcVar, (Object) new w1((Object) hqcVar, obj2, obj, (byte) 21), (Object) this.t, (Object) this.u, (ja3) null, (byte) 8));
                return objQ == jc3Var ? objQ : woiVar;
        }
    }

    public /* synthetic */ nk0(Object obj, Object obj2, Object obj3, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
        this.t = e4aVar;
        this.u = e4aVar2;
    }
}
