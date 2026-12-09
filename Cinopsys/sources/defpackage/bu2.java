package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bu2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ t5h t;

    public /* synthetic */ bu2(t5h t5hVar, byte b) {
        this.q = b;
        this.t = t5hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        t5h t5hVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var.i0(1212839332);
                uu5Var.r(false);
                return t5hVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var2.i0(1562362633);
                uu5Var2.r(false);
                return t5hVar;
            default:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String strD0 = ual.d0(R.string.stats_detailed_statistics, uu5Var3);
                    long j = c44.a;
                    t5h t5hVar2 = this.t;
                    r4h.b(strD0, null, 0L, new io0(j, t5hVar2.a.c, qt.C(0.25d)), 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar2, uu5Var3, 0, 24960, 110582);
                } else {
                    uu5Var3.b0();
                }
                return woi.a;
        }
    }
}
