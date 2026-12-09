package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q9c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ q9c(List list, boolean z, boolean z2, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = z;
        this.v = z2;
        this.w = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        et5 et5Var = null;
        gt5 gt5Var = this.w;
        boolean z = this.v;
        boolean z2 = this.u;
        List list = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    String strE0 = ual.e0(R.string.section_on_hold_count, new Object[]{Integer.valueOf(list.size())}, uu5Var);
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    if (z) {
                        uu5Var.i0(-732314212);
                    } else {
                        uu5Var.i0(-732191731);
                        boolean zG = uu5Var.g(gt5Var);
                        Object objT = uu5Var.T();
                        if (zG || objT == jy1Var) {
                            objT = new t9c(gt5Var, (byte) 4);
                            uu5Var.t0(objT);
                        }
                        et5Var = (et5) objT;
                    }
                    uu5Var.r(false);
                    x0e.b(strE0, null, null, null, null, null, null, boolValueOf, et5Var, 0.0f, uu5Var, 0, 6, 254);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String strE1 = ual.e0(R.string.section_on_hold_count, new Object[]{Integer.valueOf(list.size())}, uu5Var2);
                    Boolean boolValueOf2 = Boolean.valueOf(z2);
                    if (z) {
                        uu5Var2.i0(-2030732335);
                    } else {
                        uu5Var2.i0(-2030609854);
                        boolean zG2 = uu5Var2.g(gt5Var);
                        Object objT2 = uu5Var2.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new py9(gt5Var, (byte) 27);
                            uu5Var2.t0(objT2);
                        }
                        et5Var = (et5) objT2;
                    }
                    uu5Var2.r(false);
                    x0e.b(strE1, null, null, null, null, null, null, boolValueOf2, et5Var, 0.0f, uu5Var2, 0, 0, 1278);
                }
                break;
        }
        return woiVar;
    }
}
