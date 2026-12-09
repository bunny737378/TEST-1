package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class mk0 implements PointerInputEventHandler {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public mk0(hc3 hc3Var, e4a e4aVar, c3a c3aVar, e4a e4aVar2) {
        this.v = hc3Var;
        this.t = e4aVar;
        this.w = c3aVar;
        this.u = e4aVar2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        Object obj = this.w;
        Object obj2 = this.v;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                e4a e4aVar = (e4a) obj2;
                e4a e4aVar2 = this.t;
                e4a e4aVar3 = this.u;
                Object objD = ayg.d(ombVar, new lk0(e4aVar2, e4aVar3, e4aVar, (byte) 0), null, new p9(ombVar, (uj0) obj, e4aVar, e4aVar2, e4aVar3), ja3Var, 6);
                return objD == jc3Var ? objD : woiVar;
            default:
                o2h o2hVar = new o2h((hc3) obj2, this.t, (c3a) obj, null);
                axe axeVar = new axe(this.u, (byte) 19);
                ah4 ah4Var = ayg.a;
                Object objQ = bv3.q(ja3Var, new ha(ombVar, o2hVar, axeVar, new mqb(ombVar), null, (byte) 23));
                if (objQ != jc3Var) {
                    objQ = woiVar;
                }
                return objQ == jc3Var ? objQ : woiVar;
        }
    }

    public mk0(e4a e4aVar, e4a e4aVar2, e4a e4aVar3, uj0 uj0Var) {
        this.t = e4aVar;
        this.u = e4aVar2;
        this.v = e4aVar3;
        this.w = uj0Var;
    }
}
