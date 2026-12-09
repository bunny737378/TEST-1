package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kxe implements vt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ kxe(ybh ybhVar, gt5 gt5Var, et5 et5Var, float f, bch bchVar, boolean z, wch wchVar) {
        this.v = ybhVar;
        this.w = gt5Var;
        this.x = et5Var;
        this.t = f;
        this.y = bchVar;
        this.u = z;
        this.z = wchVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean z;
        String str;
        int i;
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        Object obj4 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.v;
        switch (b) {
            case 0:
                osh oshVar = (osh) obj8;
                do7 do7Var = (do7) obj7;
                String str2 = (String) obj6;
                ea6 ea6Var = (ea6) obj5;
                ai9 ai9Var = (ai9) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Context context = (Context) uu5Var.k(st.b);
                    w04 w04Var = (w04) uu5Var.k(x13.e);
                    float f = this.t;
                    float fY0 = w04Var.y0(f);
                    Object objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = gzf.a(new kd9(do7Var, fY0, (byte) 7));
                        uu5Var.t0(objT);
                    }
                    d5g d5gVar = (d5g) objT;
                    String strA = oshVar.a();
                    if (strA != null) {
                        uu5Var.i0(311508452);
                        boolean zG = uu5Var.g(oshVar);
                        Object objT2 = uu5Var.T();
                        if (zG || objT2 == jy1Var) {
                            objT2 = new jy9(oshVar, (byte) 3);
                            uu5Var.t0(objT2);
                        }
                        et5 et5Var = (et5) objT2;
                        boolean zG2 = uu5Var.g(oshVar);
                        Object objT3 = uu5Var.T();
                        if (zG2 || objT3 == jy1Var) {
                            objT3 = new jy9(oshVar, (byte) 4);
                            uu5Var.t0(objT3);
                        }
                        gq4.v(strA, f, et5Var, (et5) objT3, null, uu5Var, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(311806951);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, wa9VarC);
                        tl8.P(akd.x, uu5Var, scbVarM);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF0);
                        sr9 sr9VarH = dtk.h(pr9Var);
                        Object objT4 = uu5Var.T();
                        if (objT4 == jy1Var) {
                            objT4 = new va(d5gVar, (byte) 7);
                            uu5Var.t0(objT4);
                        }
                        sy1.h(f, 0, 0, uu5Var, n86.l(ick.Z(sr9VarH, (gt5) objT4), ea6Var, -1.0f, uu5Var), str2);
                        String str3 = ai9Var != null ? ai9Var.a : null;
                        if (str3 == null) {
                            uu5Var.i0(-2133713696);
                            z = false;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-2133713695);
                            boolean z2 = str2 == null || str2.length() == 0;
                            ick.c(n86.d.a(!z2 ? n86.m(ea6Var, uu5Var) : null), ul8.N(2118501563, new az9(str3, this.u, oshVar, context, !z2, (byte) 1), uu5Var), uu5Var, 56);
                            z = false;
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        uu5Var.r(z);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                ybh ybhVar = (ybh) obj8;
                g85 g85Var = ybhVar.a;
                gt5 gt5Var = (gt5) obj7;
                et5 et5VarB = (et5) obj6;
                bch bchVar = (bch) obj5;
                wch wchVar = (wch) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                    return woiVar;
                }
                c85 c85Var = ybhVar.f;
                d85 d85VarI = bs.i(g85Var);
                Context context2 = (Context) uu5Var2.k(st.b);
                boolean zG3 = uu5Var2.g(ybhVar);
                Object objT5 = uu5Var2.T();
                if (zG3 || objT5 == jy1Var) {
                    objT5 = Boolean.valueOf(!this.u && wchVar.c.add(g85Var));
                    uu5Var2.t0(objT5);
                }
                boolean zBooleanValue = ((Boolean) objT5).booleanValue();
                boolean zG4 = uu5Var2.g(ybhVar) | uu5Var2.g(context2) | uu5Var2.g(gt5Var) | uu5Var2.g(et5VarB);
                Object objT6 = uu5Var2.T();
                if (zG4 || objT6 == jy1Var) {
                    if (et5VarB == null) {
                        et5VarB = bs.B(c85Var, context2, gt5Var);
                    }
                    objT6 = et5VarB != null ? new etd((Object) ybhVar, (Object) bchVar, et5VarB, (byte) 21) : null;
                    uu5Var2.t0(objT6);
                }
                et5 et5Var2 = (et5) objT6;
                jw6 jw6Var = (jw6) d85VarI.u;
                String strD0 = ual.d0(d85VarI.q, uu5Var2);
                String strD1 = ual.d0(d85VarI.t, uu5Var2);
                sr9 sr9VarG0 = leg.G0(pr9Var, this.t, 10.0f);
                boolean zI = uu5Var2.i(bchVar) | uu5Var2.i(ybhVar);
                Object objT7 = uu5Var2.T();
                if (zI || objT7 == jy1Var) {
                    objT7 = new uch(bchVar, ybhVar, (byte) 0);
                    uu5Var2.t0(objT7);
                }
                et5 et5Var3 = (et5) objT7;
                if (et5Var2 != null) {
                    uu5Var2.i0(1117761874);
                    c85Var.getClass();
                    switch (c85Var.ordinal()) {
                        case 0:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            i = R.string.tips_try_it;
                            break;
                        case 1:
                        case 3:
                            i = R.string.tips_action_set_it_up;
                            break;
                        case 2:
                            i = R.string.tips_action_show_me;
                            break;
                        case 4:
                            i = R.string.tips_action_see_stats;
                            break;
                        case 7:
                            i = R.string.tips_action_choose_services;
                            break;
                        case 12:
                            i = R.string.tips_action_add_widget;
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                    String strD2 = ual.d0(i, uu5Var2);
                    uu5Var2.r(false);
                    str = strD2;
                } else {
                    uu5Var2.i0(290921360);
                    uu5Var2.r(false);
                    str = null;
                }
                g06.a(jw6Var, strD0, strD1, sr9VarG0, et5Var3, str, et5Var2, null, null, false, true, zBooleanValue, uu5Var2, 805306368, 6, 384);
                return woiVar;
        }
    }

    public /* synthetic */ kxe(osh oshVar, float f, do7 do7Var, String str, ea6 ea6Var, ai9 ai9Var, boolean z) {
        this.v = oshVar;
        this.t = f;
        this.w = do7Var;
        this.x = str;
        this.y = ea6Var;
        this.z = ai9Var;
        this.u = z;
    }
}
