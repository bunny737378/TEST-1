package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class ea implements PointerInputEventHandler {
    public final /* synthetic */ boolean[] q;
    public final /* synthetic */ kb9 t;
    public final /* synthetic */ float u;

    public ea(boolean[] zArr, kb9 kb9Var, float f) {
        this.q = zArr;
        this.t = kb9Var;
        this.u = f;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        final txi txiVar = new txi();
        final j1d j1dVar = new j1d();
        f5 f5Var = new f5(j1dVar, this.q, txiVar, (byte) 1);
        final float f = this.u;
        final kb9 kb9Var = this.t;
        Object objV = zr4.v(ombVar, new gg4((Object) f5Var, (qt5) new da(f, kb9Var, j1dVar, txiVar), (qt5) new et5() { // from class: ca
            @Override // defpackage.et5
            public final Object b() {
                if (j1dVar.q) {
                    kb9Var.c(qxi.d(txiVar.b()) / f);
                }
                return woi.a;
            }
        }, (Object) new e5(j1dVar, kb9Var, (byte) 1), (ja3) null, (byte) 1), ja3Var);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objV != jc3Var) {
            objV = woiVar;
        }
        return objV == jc3Var ? objV : woiVar;
    }
}
