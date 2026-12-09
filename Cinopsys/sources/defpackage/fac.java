package defpackage;

import com.cinopsys.movieshows.R;
import j$.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fac implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lcc t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ fac(lcc lccVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = lccVar;
        this.u = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        y0e y0eVar = y0e.x;
        gt5 gt5Var = this.u;
        lcc lccVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    Collection collection = lccVar.e;
                    String strE0 = ual.e0(R.string.section_premieres_count, new Object[]{Integer.valueOf(collection != null ? ((k0) collection).b() : 0)}, uu5Var);
                    Boolean boolValueOf = Boolean.valueOf(!lccVar.k1.contains(y0eVar));
                    boolean zG = uu5Var.g(gt5Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new t9c(gt5Var, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    x0e.b(strE0, null, null, null, null, null, null, boolValueOf, (et5) objT, 0.0f, uu5Var, 0, 0, 1278);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    Collection collection2 = lccVar.e;
                    String strE1 = ual.e0(R.string.section_premieres_count, new Object[]{Integer.valueOf(collection2 != null ? ((k0) collection2).b() : 0)}, uu5Var2);
                    Boolean boolValueOf2 = Boolean.valueOf(!lccVar.k1.contains(y0eVar));
                    boolean zG2 = uu5Var2.g(gt5Var);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new t9c(gt5Var, (byte) 9);
                        uu5Var2.t0(objT2);
                    }
                    x0e.b(strE1, null, null, null, null, null, null, boolValueOf2, (et5) objT2, 0.0f, uu5Var2, 0, 6, 254);
                }
                break;
        }
        return woiVar;
    }
}
