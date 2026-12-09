package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class iu2 implements wt5 {
    public final /* synthetic */ List q;
    public final /* synthetic */ nu2 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ boolean v;

    public iu2(List list, nu2 nu2Var, gt5 gt5Var, boolean z) {
        this.q = list;
        this.t = nu2Var;
        this.u = gt5Var;
        this.v = z;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        boolean z;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            wq2 wq2Var = (wq2) this.q.get(iIntValue);
            uu5Var.i0(-2032912832);
            wq2Var.getClass();
            switch (wq2Var.ordinal()) {
                case 0:
                    i2 = R.string.comment_sort_newest;
                    break;
                case 1:
                    i2 = R.string.comment_sort_oldest;
                    break;
                case 2:
                    i2 = R.string.comment_sort_most_liked;
                    break;
                case 3:
                    i2 = R.string.comment_sort_most_replies;
                    break;
                case 4:
                    i2 = R.string.comment_sort_highest_rated;
                    break;
                case 5:
                    i2 = R.string.comment_sort_lowest_rated;
                    break;
                case 6:
                    i2 = R.string.comment_sort_most_plays;
                    break;
                default:
                    qp3.c();
                    return null;
            }
            String strD0 = ual.d0(i2, uu5Var);
            boolean z2 = this.t.e == wq2Var;
            gt5 gt5Var = this.u;
            boolean zG = uu5Var.g(gt5Var) | uu5Var.e(wq2Var.ordinal());
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new zh(gt5Var, wq2Var, (byte) 10);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            if (this.v) {
                uu5Var.i0(-2032701754);
                as4.e(strD0, z2, et5Var, null, false, null, uu5Var, 0, 56);
                uu5Var.r(false);
                z = false;
            } else {
                uu5Var.i0(-2032542848);
                cz2 cz2VarN = ul8.N(-2057859223, new gu2(strD0, (byte) 0), uu5Var);
                s1b s1bVar = lc5.a;
                zk4 zk4Var = p6h.g;
                z = false;
                ra2.e(z2, et5Var, cz2VarN, null, false, null, null, lc5.b(0L, 0L, 0L, 0L, ((hc2) uu5Var.k(zk4Var)).j, ((hc2) uu5Var.k(zk4Var)).k, uu5Var, 3455), null, null, null, null, uu5Var, 384, 16120);
                uu5Var.r(false);
            }
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
