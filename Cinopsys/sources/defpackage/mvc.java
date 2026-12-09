package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class mvc implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ evc u;

    public /* synthetic */ mvc(gt5 gt5Var, evc evcVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = evcVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        final evc evcVar = this.u;
        final gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                final byte b2 = 0;
                Object objD = ayg.d(ombVar, null, null, new gt5() { // from class: lvc
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        byte b3 = b2;
                        woi woiVar2 = woi.a;
                        evc evcVar2 = evcVar;
                        omb ombVar2 = ombVar;
                        gt5 gt5Var2 = gt5Var;
                        rma rmaVar = (rma) obj;
                        switch (b3) {
                            case 0:
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (rmaVar.a >> 32));
                                int iB = ((k0) evcVar2.a).b();
                                int iU = aab.U(ombVar2, fIntBitsToFloat, iB);
                                float fV = aab.V(ombVar2, iB);
                                float fMax = Math.max(((vjg) ombVar2).b() * 24.0f, fV / 2.0f);
                                Integer numValueOf = Integer.valueOf(iU);
                                if (Math.abs(((fV * iU) + aab.T(ombVar2)) - fIntBitsToFloat) > fMax) {
                                    numValueOf = null;
                                }
                                gt5Var2.j(numValueOf);
                                break;
                            default:
                                gt5Var2.j(Integer.valueOf(aab.U(ombVar2, Float.intBitsToFloat((int) (rmaVar.a >> 32)), ((k0) evcVar2.a).b())));
                                break;
                        }
                        return woiVar2;
                    }
                }, ja3Var, 7);
                return objD == jc3Var ? objD : woiVar;
            default:
                final byte b3 = 1;
                Object objT = yy1.T(ombVar, new gt5() { // from class: lvc
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        byte b4 = b3;
                        woi woiVar2 = woi.a;
                        evc evcVar2 = evcVar;
                        omb ombVar2 = ombVar;
                        gt5 gt5Var2 = gt5Var;
                        rma rmaVar = (rma) obj;
                        switch (b4) {
                            case 0:
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (rmaVar.a >> 32));
                                int iB = ((k0) evcVar2.a).b();
                                int iU = aab.U(ombVar2, fIntBitsToFloat, iB);
                                float fV = aab.V(ombVar2, iB);
                                float fMax = Math.max(((vjg) ombVar2).b() * 24.0f, fV / 2.0f);
                                Integer numValueOf = Integer.valueOf(iU);
                                if (Math.abs(((fV * iU) + aab.T(ombVar2)) - fIntBitsToFloat) > fMax) {
                                    numValueOf = null;
                                }
                                gt5Var2.j(numValueOf);
                                break;
                            default:
                                gt5Var2.j(Integer.valueOf(aab.U(ombVar2, Float.intBitsToFloat((int) (rmaVar.a >> 32)), ((k0) evcVar2.a).b())));
                                break;
                        }
                        return woiVar2;
                    }
                }, null, null, new nd9((Object) gt5Var, (Object) ombVar, (Object) evcVar, (byte) 27), ja3Var, 6);
                return objT == jc3Var ? objT : woiVar;
        }
    }
}
