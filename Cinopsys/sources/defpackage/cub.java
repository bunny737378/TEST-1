package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class cub implements PointerInputEventHandler {
    public final /* synthetic */ eu0 q;
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ float v;
    public final /* synthetic */ l76 w;
    public final /* synthetic */ e4a x;

    public cub(eu0 eu0Var, hc3 hc3Var, e4a e4aVar, float f, l76 l76Var, e4a e4aVar2) {
        this.q = eu0Var;
        this.t = hc3Var;
        this.u = e4aVar;
        this.v = f;
        this.w = l76Var;
        this.x = e4aVar2;
    }

    public static final void a(j1d j1dVar, o1d o1dVar, hc3 hc3Var, e4a e4aVar, n1d n1dVar, eu0 eu0Var, float f, long j) {
        if (j1dVar.q) {
            j1dVar.q = false;
            if (e77.i(o1dVar.q, Boolean.TRUE)) {
                ((gt5) e4aVar.getValue()).j(Float.valueOf(Float.intBitsToFloat((int) (j >> 32))));
            } else {
                i53.A(hc3Var, null, null, new bub(n1dVar, j, eu0Var, f, null), 3);
            }
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        final txi txiVar = new txi();
        final n1d n1dVar = new n1d();
        n1dVar.q = 0L;
        j1d j1dVar = new j1d();
        final j1d j1dVar2 = new j1d();
        final o1d o1dVar = new o1d();
        final eu0 eu0Var = this.q;
        t9 t9Var = new t9((Object) j1dVar2, (Object) eu0Var, (Object) txiVar, (Object) n1dVar, (Object) j1dVar, (Object) o1dVar, (byte) 12);
        final hc3 hc3Var = this.t;
        final e4a e4aVar = this.u;
        final float f = this.v;
        Object objS = yy1.S(ombVar, t9Var, new et5() { // from class: ztb
            @Override // defpackage.et5
            public final Object b() {
                long jB = txiVar.b();
                float fD = qxi.d(jB);
                float fE = qxi.e(jB);
                cub.a(j1dVar2, o1dVar, hc3Var, e4aVar, n1dVar, eu0Var, f, (((long) Float.floatToRawIntBits(fD)) << 32) | (((long) Float.floatToRawIntBits(fE)) & 4294967295L));
                return woi.a;
            }
        }, new et5() { // from class: aub
            @Override // defpackage.et5
            public final Object b() {
                cub.a(j1dVar2, o1dVar, hc3Var, e4aVar, n1dVar, eu0Var, f, 0L);
                return woi.a;
            }
        }, new gd0(j1dVar2, txiVar, o1dVar, n1dVar, eu0Var, j1dVar, this.w, hc3Var, this.x), ja3Var);
        return objS == jc3.q ? objS : woi.a;
    }
}
