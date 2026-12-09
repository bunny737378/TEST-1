package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sl3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ qt5 v;

    public /* synthetic */ sl3(Object obj, Object obj2, qt5 qt5Var, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = qt5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Object[] objArr = 0;
        byte b = 1;
        switch (this.q) {
            case 0:
                am3 am3Var = (am3) this.t;
                String str = (String) this.u;
                gt5 gt5Var = (gt5) this.v;
                ujc ujcVar = (ujc) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ujcVar.getClass();
                Log.e("[Purchases] - ERROR", String.format("Error fetching customer data: %s.", Arrays.copyOf(new Object[]{ujcVar}, 1)));
                u54 u54Var = am3Var.a;
                synchronized (u54Var) {
                    str.getClass();
                    SharedPreferences.Editor editorEdit = u54Var.a.edit();
                    editorEdit.getClass();
                    editorEdit.remove(u54Var.g(str));
                    editorEdit.apply();
                }
                lb5 lb5Var = am3Var.c;
                if (zBooleanValue && lb5Var.e() && ((u54) lb5Var.v).l(str) == null) {
                    am3Var.c.a(new f5((byte) 24, gt5Var, (Object) am3Var, (Object) str), new f5((Object) am3Var, (Object) gt5Var, (Object) ujcVar, (byte) 25), str);
                } else {
                    am3Var.a(new ul3(gt5Var, ujcVar, (byte) 0));
                }
                return woi.a;
            case 1:
                cn2 cn2Var = (cn2) this.t;
                j7a j7aVar = (j7a) this.u;
                cz2 cz2Var = (cz2) this.v;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    sl8.a(cn2Var, ht9.a, null, cki.b, ul8.N(1299375407, new o6h(j7aVar, cz2Var), uu5Var), uu5Var, 24576, 4);
                } else {
                    uu5Var.b0();
                }
                return woi.a;
            default:
                qfk qfkVar = (qfk) this.t;
                x03 x03Var = (x03) this.u;
                cz2 cz2Var2 = (cz2) this.v;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                jy1 jy1Var = a13.a;
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gt gtVar = qfkVar.q;
                    boolean zI = uu5Var2.i(qfkVar);
                    Object objT = uu5Var2.T();
                    ja3 ja3Var = null;
                    if (zI || objT == jy1Var) {
                        objT = new pfk(qfkVar, ja3Var, objArr == true ? 1 : 0);
                        uu5Var2.t0(objT);
                    }
                    Class cls = gt.c1;
                    jn4.h((ut5) objT, uu5Var2, gtVar);
                    boolean zI2 = uu5Var2.i(qfkVar);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new pfk(qfkVar, ja3Var, b);
                        uu5Var2.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var2, gtVar);
                    x03Var.a(gtVar, cz2Var2, uu5Var2, 520);
                } else {
                    uu5Var2.b0();
                }
                return woi.a;
        }
    }
}
