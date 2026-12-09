package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nel implements cu5 {
    public static final /* synthetic */ nel b = new nel(0);
    public static final /* synthetic */ nel c = new nel(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ nel(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.cu5
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                xbl xblVar = (xbl) obj;
                pel pelVarA = qel.A();
                if (xblVar == null) {
                    return (qel) pelVarA.e();
                }
                for (bcl bclVar : xblVar.x()) {
                    rel relVarZ = sel.z();
                    String strT = bclVar.t();
                    relVarZ.c();
                    ((sel) relVarZ.t).A(strT);
                    int iH = bclVar.H();
                    int i = iH - 1;
                    if (iH == 0) {
                        throw null;
                    }
                    if (i == 0) {
                        long jU = bclVar.u();
                        relVarZ.c();
                        ((sel) relVarZ.t).B(jU);
                    } else if (i == 1) {
                        boolean zV = bclVar.v();
                        relVarZ.c();
                        ((sel) relVarZ.t).C(zV);
                    } else if (i == 2) {
                        double dW = bclVar.w();
                        relVarZ.c();
                        ((sel) relVarZ.t).D(dW);
                    } else if (i == 3) {
                        String strX = bclVar.x();
                        relVarZ.c();
                        ((sel) relVarZ.t).E(strX);
                    } else {
                        if (i != 4) {
                            ds.r("No known flag type");
                            return null;
                        }
                        onk onkVarY = bclVar.y();
                        relVarZ.c();
                        ((sel) relVarZ.t).F(onkVarY);
                    }
                    sel selVar = (sel) relVarZ.e();
                    pelVarA.c();
                    ((qel) pelVarA.t).G(selVar);
                }
                String strW = xblVar.w();
                pelVarA.c();
                ((qel) pelVarA.t).E(strW);
                String strT2 = xblVar.t();
                pelVarA.c();
                ((qel) pelVarA.t).C(strT2);
                long jY = xblVar.y();
                pelVarA.c();
                ((qel) pelVarA.t).F(jY);
                if (xblVar.u()) {
                    onk onkVarV = xblVar.v();
                    pelVarA.c();
                    ((qel) pelVarA.t).D(onkVarV);
                }
                return (qel) pelVarA.e();
            default:
                dcl dclVar = (dcl) obj;
                if (dclVar.q != 29514) {
                    throw dclVar;
                }
                xcl xclVarW = ycl.w();
                tcl tclVarI = ucl.I();
                long jCurrentTimeMillis = System.currentTimeMillis();
                tclVarI.c();
                ((ucl) tclVarI.t).K(jCurrentTimeMillis);
                xclVarW.c();
                ((ycl) xclVarW.t).x((ucl) tclVarI.e());
                return (ycl) xclVarW.e();
        }
    }
}
