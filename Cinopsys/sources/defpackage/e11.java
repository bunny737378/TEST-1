package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e11 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;

    public /* synthetic */ e11(long j, byte b) {
        this.q = b;
        this.t = j;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0180  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        long j = this.t;
        woi woiVar = woi.a;
        boolean z = false;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                rpe.x(j, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    rs6.a(cz1.f0(), ual.d0(R.string.list_sheet_clear_search, uu5Var), ttf.p(pr9Var, 18.0f), this.t, uu5Var, 0, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    rs6.a(ez1.x(), null, null, this.t, uu5Var2, 48, 4);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 3:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    r4h.b(ual.d0(R.string.delete_list, uu5Var3), null, this.t, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var3, 0, 0, 262138);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 4:
                long jLongValue = ((Long) obj2).longValue();
                ((String) obj).getClass();
                if (jLongValue < j) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                uu5 uu5Var4 = (uu5) obj;
                ((Integer) obj2).getClass();
                uu5Var4.i0(-806300757);
                fv7 fv7Var = new fv7(bn1.O(new wl2(wl2.c(0.3f, j)), new wl2(wl2.c(0.15f, j)), new wl2(0L), new wl2(0L)), null, 0L, 1148846080L);
                uu5Var4.r(false);
                return fv7Var;
            case 6:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    rs6.a(cz1.f0(), ual.d0(R.string.close_search, uu5Var5), ttf.p(pr9Var, 18.0f), this.t, uu5Var5, 0, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 7:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    rs6.a(q7b.Q(), ual.d0(R.string.search, uu5Var6), null, this.t, uu5Var6, 0, 4);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 8:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    rs6.a(hoe.H(), ual.d0(R.string.back, uu5Var7), null, this.t, uu5Var7, 0, 4);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 9:
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    rs6.a(cz1.f0(), ual.d0(R.string.clear, uu5Var8), null, this.t, uu5Var8, 0, 4);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 10:
                ((Integer) obj2).getClass();
                fbg.b(j, (uu5) obj, nal.K(1));
                return woiVar;
            case 11:
                ((Integer) obj2).getClass();
                h7e.l(j, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                long jLongValue2 = ((Long) obj2).longValue();
                ((String) obj).getClass();
                if (jLongValue2 < j) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ e11(long j, int i, byte b) {
        this.q = b;
        this.t = j;
    }
}
