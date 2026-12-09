package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wwa implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qza t;

    public /* synthetic */ wwa(qza qzaVar, byte b) {
        this.q = b;
        this.t = qzaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bu0 bu0Var = (bu0) obj;
                Bitmap bitmap = (Bitmap) obj2;
                bu0Var.getClass();
                bitmap.getClass();
                qza qzaVar = this.t;
                qzaVar.getClass();
                if (!bu0Var.c(((pxa) qzaVar.L.getValue()).x0)) {
                    i53.A(e9e.r(qzaVar), null, null, new ii(qzaVar, bitmap, bu0Var, null, (byte) 16), 3);
                }
                break;
            default:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    qza qzaVar2 = this.t;
                    boolean zI = uu5Var.i(qzaVar2);
                    Object objT = uu5Var.T();
                    if (zI || objT == a13.a) {
                        ut7 ut7Var = new ut7(0, qzaVar2, qza.class, "onEditProfileClick", "onEditProfileClick()V", 0, (byte) 19);
                        uu5Var.t0(ut7Var);
                        objT = ut7Var;
                    }
                    p7b.d((et5) ((fu5) objT), null, uu5Var, 0);
                }
                break;
        }
        return woiVar;
    }
}
