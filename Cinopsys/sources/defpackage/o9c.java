package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o9c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ lcc u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ o9c(List list, lcc lccVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = lccVar;
        this.v = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        y0e y0eVar = y0e.B;
        y0e y0eVar2 = y0e.v;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        gt5 gt5Var = this.v;
        lcc lccVar = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    String strE0 = ual.e0(R.string.section_dropped_seasons, new Object[]{Integer.valueOf(list.size())}, uu5Var);
                    Boolean boolValueOf = Boolean.valueOf(!lccVar.k1.contains(y0eVar));
                    boolean zG = uu5Var.g(gt5Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new t9c(gt5Var, (byte) 12);
                        uu5Var.t0(objT);
                    }
                    x0e.b(strE0, null, null, null, null, null, null, boolValueOf, (et5) objT, 0.0f, uu5Var, 0, 6, 254);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String strE1 = ual.e0(R.string.section_in_progress_count, new Object[]{Integer.valueOf(list.size())}, uu5Var2);
                    Boolean boolValueOf2 = Boolean.valueOf(!lccVar.k1.contains(y0eVar2));
                    boolean zG2 = uu5Var2.g(gt5Var);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new t9c(gt5Var, (byte) 11);
                        uu5Var2.t0(objT2);
                    }
                    x0e.b(strE1, null, null, null, null, null, null, boolValueOf2, (et5) objT2, 0.0f, uu5Var2, 0, 6, 254);
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    String strE2 = ual.e0(R.string.section_dropped_seasons, new Object[]{Integer.valueOf(list.size())}, uu5Var3);
                    Boolean boolValueOf3 = Boolean.valueOf(!lccVar.k1.contains(y0eVar));
                    boolean zG3 = uu5Var3.g(gt5Var);
                    Object objT3 = uu5Var3.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new t9c(gt5Var, (byte) 14);
                        uu5Var3.t0(objT3);
                    }
                    x0e.b(strE2, null, null, null, null, null, null, boolValueOf3, (et5) objT3, 0.0f, uu5Var3, 0, 0, 1278);
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    uu5Var4.b0();
                } else {
                    String strE3 = ual.e0(R.string.section_in_progress_count, new Object[]{Integer.valueOf(list.size())}, uu5Var4);
                    Boolean boolValueOf4 = Boolean.valueOf(!lccVar.k1.contains(y0eVar2));
                    boolean zG4 = uu5Var4.g(gt5Var);
                    Object objT4 = uu5Var4.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new py9(gt5Var, (byte) 29);
                        uu5Var4.t0(objT4);
                    }
                    x0e.b(strE3, null, null, null, null, null, null, boolValueOf4, (et5) objT4, 0.0f, uu5Var4, 0, 0, 1278);
                }
                break;
        }
        return woiVar;
    }
}
