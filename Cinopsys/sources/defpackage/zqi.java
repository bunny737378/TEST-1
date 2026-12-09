package defpackage;

import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.feature.widget.MarkWatchedAction;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zqi implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yqi t;
    public final /* synthetic */ wqi u;

    public /* synthetic */ zqi(yqi yqiVar, wqi wqiVar, byte b) {
        this.q = b;
        this.t = yqiVar;
        this.u = wqiVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        tx5 tx5Var = tx5.a;
        wqi wqiVar = this.u;
        yqi yqiVar = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    if (yqiVar.c != null) {
                        uu5Var.i0(674911201);
                        lt4.i(new ui1(yqiVar.c), yqiVar.b, a7e.K0(tx5Var), 0, null, uu5Var, 0, 16);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(675039975);
                        uu5Var.r(false);
                    }
                    k2g.k(a7e.c1(wj7.Y(tx5Var, 4.0f), 38.0f), tm.e, ul8.N(-1033834119, new zqi(yqiVar, wqiVar, b2), uu5Var), uu5Var, 384, 0);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    lt4.i(new cx(R.drawable.bg_widget_tile_check), null, a7e.c1(tx5Var, 30.0f), 0, null, uu5Var2, 48, 24);
                    if (!yqiVar.h) {
                        uu5Var2.i0(258547978);
                        lt4.i(new cx(R.drawable.ic_widget_check_solid), wqiVar.e, k2g.w(wj7.Y(a7e.c1(tx5Var, 30.0f), 4.0f), new mid(MarkWatchedAction.class, dbg.h0((oe[]) Arrays.copyOf(new oe[]{new oe(MarkWatchedAction.b, yqiVar.a), new oe(MarkWatchedAction.c, Integer.valueOf(yqiVar.e)), new oe(MarkWatchedAction.d, Integer.valueOf(yqiVar.f))}, 3)))), 0, new cm2(new vmb(new mf5(-4294967296L), (byte) 9)), uu5Var2, 32768, 8);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(258391304);
                        jz1.d(a7e.c1(tx5Var, 18.0f), new mf5(-4294967296L), uu5Var2, 0);
                        uu5Var2.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }
}
