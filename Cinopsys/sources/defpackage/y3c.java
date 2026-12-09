package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ v2 t;
    public final /* synthetic */ deb u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ y3c(v2 v2Var, deb debVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = v2Var;
        this.u = debVar;
        this.v = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        String strD0;
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        deb debVar = this.u;
        v2<String> v2Var = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    dbb.o(0, uu5Var, ual.d0(R.string.filter_status, uu5Var));
                    p7e.a(null, ul8.N(711467846, new y3c(v2Var, debVar, gt5Var, b2), uu5Var), uu5Var, 48, 1);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (String str2 : v2Var) {
                        Integer numK = bf3.K(str2);
                        if (numK == null) {
                            uu5Var2.i0(1850468817);
                            uu5Var2.r(false);
                            strD0 = null;
                        } else {
                            uu5Var2.i0(1850468818);
                            strD0 = ual.d0(numK.intValue(), uu5Var2);
                            uu5Var2.r(false);
                        }
                        if (strD0 != null) {
                            str = strD0;
                        } else if (str2.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String strValueOf = String.valueOf(str2.charAt(0));
                            strValueOf.getClass();
                            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            sb.append((Object) upperCase);
                            sb.append(str2.substring(1));
                            strD0 = sb.toString();
                            str = strD0;
                        } else {
                            str = str2;
                        }
                        boolean z = !debVar.contains(str2);
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.g(str2);
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new hn4((byte) 6, gt5Var, str2);
                            uu5Var2.t0(objT);
                        }
                        p7e.c(str, z, (et5) objT, null, ul8.N(1870206155, new bda(str2, (byte) 13), uu5Var2), uu5Var2, 24576, 8);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
