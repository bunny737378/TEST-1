package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hf2 implements vt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ boolean u;

    public /* synthetic */ hf2(cz2 cz2Var, boolean z) {
        this.t = cz2Var;
        this.u = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        l76 l76Var;
        String strA;
        float f;
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.u;
        cz2 cz2Var = this.t;
        switch (b) {
            case 0:
                do2 do2Var = (do2) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                do2Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(do2Var) ? 4 : 2;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var.b0();
                } else {
                    ggc ggcVarA = m26.b.a(null);
                    ggc ggcVarA2 = m26.a.a(Boolean.FALSE);
                    ggc ggcVarA3 = n86.d.a(null);
                    l6g l6gVar = x13.h;
                    if (z) {
                        uu5Var.i0(1935297335);
                        uu5Var.r(false);
                        l76Var = uba.a;
                    } else {
                        uu5Var.i0(1935298732);
                        l76 l76Var2 = (l76) uu5Var.k(l6gVar);
                        uu5Var.r(false);
                        l76Var = l76Var2;
                    }
                    ick.d(new ggc[]{ggcVarA, ggcVarA2, ggcVarA3, l6gVar.a(l76Var)}, ul8.N(-1005248059, new bd2((Object) cz2Var, (Object) do2Var, (byte) 14), uu5Var), uu5Var, 48);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    cz2Var.p(uu5Var2, 0);
                    float f2 = qr1.n;
                    pr9 pr9Var = pr9.q;
                    ayc.k(uu5Var2, ttf.p(pr9Var, f2));
                    jw6 jw6VarB = lt4.n;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new x6b(7.0f, 10.0f));
                        arrayList.add(new e7b(5.0f, 5.0f));
                        arrayList.add(new e7b(5.0f, -5.0f));
                        arrayList.add(t6b.c);
                        iw6.a(iw6Var, arrayList, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        lt4.n = jw6VarB;
                    }
                    jw6 jw6Var = jw6VarB;
                    if (z) {
                        uu5Var2.i0(1509384391);
                        strA = bv3.A(R.string.m3c_date_picker_switch_to_day_selection, uu5Var2);
                        uu5Var2.r(false);
                        f = 180.0f;
                    } else {
                        uu5Var2.i0(1509478662);
                        strA = bv3.A(R.string.m3c_date_picker_switch_to_year_selection, uu5Var2);
                        uu5Var2.r(false);
                        f = 0.0f;
                    }
                    rs6.a(jw6Var, strA, aab.n0(pr9Var, f), 0L, uu5Var2, 0, 8);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ hf2(boolean z, cz2 cz2Var) {
        this.u = z;
        this.t = cz2Var;
    }
}
