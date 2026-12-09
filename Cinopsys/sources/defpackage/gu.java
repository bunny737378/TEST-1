package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gu implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ sr9 u;

    public /* synthetic */ gu(sr9 sr9Var, boolean z, int i) {
        this.q = (byte) 2;
        this.u = sr9Var;
        this.t = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        sr9 sr9Var = this.u;
        woi woiVar = woi.a;
        boolean z = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                u6e.h(nal.K(1), z ? 1 : 0, (uu5) obj, sr9Var);
                break;
            case 1:
                ((Integer) obj2).getClass();
                a18.h(nal.K(49), (uu5) obj, sr9Var, z);
                break;
            case 2:
                ((Integer) obj2).getClass();
                lyb.o(nal.K(49), (uu5) obj, sr9Var, z);
                break;
            case 3:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    aab.I(0, uu5Var, sr9Var, z);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                aab.I(nal.K(1), (uu5) obj, sr9Var, z);
                break;
            case 5:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    sr9 sr9Var2 = this.u;
                    if (!z) {
                        uu5Var2.i0(1295386645);
                        r4h.b(ual.d0(R.string.reorder_profile_sections_title, uu5Var2), sr9Var2, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.g, uu5Var2, 1572864, 0, 131004);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1295015792);
                        m26.d(ual.d0(R.string.reorder_profile_sections_title, uu5Var2), sr9Var2, t5h.a(((pl8) uu5Var2.k(sl8.a)).b.g, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), null, uu5Var2, 0, 8);
                        uu5Var2.r(false);
                    }
                }
                break;
            case 6:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    sr9 sr9Var3 = this.u;
                    if (!z) {
                        uu5Var3.i0(-611608504);
                        r4h.b(ual.d0(R.string.reorder_rating_sources_title, uu5Var3), sr9Var3, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(sl8.a)).b.g, uu5Var3, 1572864, 0, 131004);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-611977373);
                        m26.d(ual.d0(R.string.reorder_rating_sources_title, uu5Var3), sr9Var3, t5h.a(((pl8) uu5Var3.k(sl8.a)).b.g, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), null, uu5Var3, 0, 8);
                        uu5Var3.r(false);
                    }
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                syd.f(nal.K(1), z ? 1 : 0, (uu5) obj, sr9Var);
                break;
            case 8:
                ((Integer) obj2).getClass();
                h6e.f(nal.K(1), (uu5) obj, sr9Var, z);
                break;
            default:
                ((Integer) obj2).getClass();
                mhg.e(nal.K(1), (uu5) obj, sr9Var, z);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gu(byte b, int i, int i2, sr9 sr9Var) {
        this.q = b;
        this.u = sr9Var;
        this.t = i2;
    }

    public /* synthetic */ gu(boolean z, sr9 sr9Var, byte b) {
        this.q = b;
        this.t = z;
        this.u = sr9Var;
    }

    public /* synthetic */ gu(boolean z, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = z;
        this.u = sr9Var;
    }
}
