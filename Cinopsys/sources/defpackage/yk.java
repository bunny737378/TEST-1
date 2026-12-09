package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yk implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;

    public /* synthetic */ yk(String str, byte b) {
        this.q = b;
        this.t = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        uu5 uu5Var;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        String string = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dbg.n(nal.K(1), (uu5) obj, string);
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                d81.e(nal.K(1), (uu5) obj, string);
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                rpe.o(nal.K(1), (uu5) obj, string);
                return woiVar;
            case 3:
                ((Integer) obj2).getClass();
                cz1.I(nal.K(1), (uu5) obj, string);
                return woiVar;
            case 4:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    String strD0 = ual.d0(R.string.cast_and_crew, uu5Var2);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.g, uu5Var2, 1572864, 24960, 110522);
                    String str = this.t;
                    if (str.length() > 0) {
                        uu5Var2.i0(-162219568);
                        r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var2, 0, 24960, 110586);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-161933717);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 5:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    r4h.b(this.t, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var3, 0, 0, 262142);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 6:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    r4h.b(ual.e0(R.string.comment_block, new Object[]{string}, uu5Var4), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var4, 0, 0, 262142);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 7:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    if (string.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        char cCharAt = string.charAt(0);
                        Locale locale = Locale.ROOT;
                        locale.getClass();
                        sb.append((Object) jn4.g0(cCharAt, locale));
                        sb.append(string.substring(1));
                        string = sb.toString();
                    }
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(string, leg.G0(pr9Var, 6.0f, 1.0f), wl2.c(0.6f, ((pl8) uu5Var5.k(zk4Var2)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var2)).b.o, uu5Var5, 48, 0, 131064);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 8:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    r4h.b(this.t, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var6, 0, 0, 262142);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 9:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    r4h.b(this.t, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var7, 0, 0, 262142);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 10:
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    r4h.b(this.t, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var8, 0, 0, 262142);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 11:
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var9.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    Object objT = uu5Var9.T();
                    if (objT == a13.a) {
                        objT = new v52((byte) 27);
                        uu5Var9.t0(objT);
                    }
                    r4h.b(this.t, a8e.a(pr9Var, (gt5) objT), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var9, 0, 0, 262140);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 12:
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (uu5Var10.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    String str2 = this.t;
                    if (xcg.X0(str2)) {
                        uu5Var = uu5Var10;
                        uu5Var.i0(-1548962544);
                    } else {
                        uu5Var10.i0(-327061663);
                        r4h.b(str2, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var10, 0, 0, 262142);
                        uu5Var = uu5Var10;
                    }
                    uu5Var.r(false);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (uu5Var11.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    r4h.b(this.t, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var11, 0, 0, 262142);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 14:
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (uu5Var12.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var12, 0);
                    int iHashCode2 = Long.hashCode(uu5Var12.U);
                    scb scbVarM2 = uu5Var12.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var12, sr9VarD);
                    u03.d.getClass();
                    uu5Var12.m0();
                    if (uu5Var12.T) {
                        uu5Var12.l(za7Var);
                    } else {
                        uu5Var12.w0();
                    }
                    tl8.P(akd.y, uu5Var12, bo2VarA2);
                    tl8.P(akd.x, uu5Var12, scbVarM2);
                    tl8.P(akd.z, uu5Var12, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var12);
                    tl8.P(akd.w, uu5Var12, sr9VarF1);
                    sy1.h(sy1.c0(uu5Var12), 6, 4, uu5Var12, null, null);
                    sy1.g("", null, null, null, null, this.t, null, true, d77.y, uu5Var12, 113249718, 80);
                    ere.b(0, 0, 2, uu5Var12, leg.J0(leg.H0(pr9Var, 16.0f, 0.0f, 2), 0.0f, 16.0f, 0.0f, 0.0f, 13));
                    uu5Var12.r(true);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 15:
                ((Integer) obj2).getClass();
                sy1.i(nal.K(1), (uu5) obj, string);
                return woiVar;
            case 16:
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (uu5Var13.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 10.0f, 8.0f);
                    xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var13, 54);
                    int iHashCode3 = Long.hashCode(uu5Var13.U);
                    scb scbVarM3 = uu5Var13.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var13, sr9VarG0);
                    u03.d.getClass();
                    uu5Var13.m0();
                    if (uu5Var13.T) {
                        uu5Var13.l(za7Var);
                    } else {
                        uu5Var13.w0();
                    }
                    tl8.P(akd.y, uu5Var13, xhdVarA);
                    tl8.P(akd.x, uu5Var13, scbVarM3);
                    tl8.P(akd.z, uu5Var13, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var13);
                    tl8.P(akd.w, uu5Var13, sr9VarF2);
                    zk4 zk4Var3 = sl8.a;
                    r4h.b(this.t, null, ((hc2) uu5Var13.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var13.k(zk4Var3)).b.k, uu5Var13, 1572864, 0, 131002);
                    rs6.a(cs4.K(), null, ttf.p(pr9Var, 18.0f), wl2.c(0.5f, ((pl8) uu5Var13.k(zk4Var3)).a.s), uu5Var13, 48, 0);
                    uu5Var13.r(true);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 17:
                uu5 uu5Var14 = (uu5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (uu5Var14.Y(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    r4h.b(this.t, null, ((pl8) uu5Var14.k(sl8.a)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var14, 0, 0, 262138);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 18:
                uu5 uu5Var15 = (uu5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (uu5Var15.Y(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    r4h.b(this.t, null, wl2.c(0.6f, ((pl8) uu5Var15.k(sl8.a)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var15, 0, 0, 262138);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 19:
                uu5 uu5Var16 = (uu5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if (uu5Var16.Y(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    rs6.a(hoe.H(), this.t, null, 0L, uu5Var16, 0, 12);
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
            case 20:
                uu5 uu5Var17 = (uu5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                if (uu5Var17.Y(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    r4h.b(this.t, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var17.k(sl8.a)).b.n, uu5Var17, 0, 0, 131070);
                } else {
                    uu5Var17.b0();
                }
                return woiVar;
            case 21:
                ((Integer) obj2).getClass();
                as4.q(nal.K(1), (uu5) obj, string);
                return woiVar;
            case 22:
                ((Integer) obj2).getClass();
                uh7.e(nal.K(1), (uu5) obj, string);
                return woiVar;
            case 23:
                uu5 uu5Var18 = (uu5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                if (uu5Var18.Y(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    sr9 sr9VarG1 = leg.G0(pr9Var, 12.0f, 6.0f);
                    xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var18, 48);
                    int iHashCode4 = Long.hashCode(uu5Var18.U);
                    scb scbVarM4 = uu5Var18.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var18, sr9VarG1);
                    u03.d.getClass();
                    uu5Var18.m0();
                    if (uu5Var18.T) {
                        uu5Var18.l(za7Var);
                    } else {
                        uu5Var18.w0();
                    }
                    tl8.P(akd.y, uu5Var18, xhdVarA2);
                    tl8.P(akd.x, uu5Var18, scbVarM4);
                    tl8.P(akd.z, uu5Var18, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var18);
                    tl8.P(akd.w, uu5Var18, sr9VarF3);
                    zk4 zk4Var4 = sl8.a;
                    r4h.b("💬", null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var18.k(zk4Var4)).b.n, uu5Var18, 0, 0, 131070);
                    ayc.k(uu5Var18, ttf.t(pr9Var, 4.0f));
                    r4h.b(this.t, null, ((pl8) uu5Var18.k(zk4Var4)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var18.k(zk4Var4)).b.n, uu5Var18, 0, 0, 131066);
                    uu5Var18.r(true);
                } else {
                    uu5Var18.b0();
                }
                return woiVar;
            case 24:
                ((Integer) obj2).getClass();
                a18.B(nal.K(7), (uu5) obj, string);
                return woiVar;
            case 25:
                ((Integer) obj2).getClass();
                yg7.i(nal.K(49), (uu5) obj, string);
                return woiVar;
            case 26:
                uu5 uu5Var19 = (uu5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                if (uu5Var19.Y(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    hv6 hv6Var = new hv6((Context) uu5Var19.k(st.b));
                    hv6Var.c = string;
                    qgl.a(hv6Var.a(), null, ttf.d(pr9Var, 1.0f), s73.a, uu5Var19, 1573296, 1976);
                } else {
                    uu5Var19.b0();
                }
                return woiVar;
            case 27:
                return k2a.X((vjh) obj, (String) obj2, string);
            case 28:
                vjh vjhVar = (vjh) obj;
                String str3 = (String) obj2;
                vjhVar.getClass();
                str3.getClass();
                string.getClass();
                rb9 rb9VarX = k2a.X(vjhVar, str3, string);
                vh9 vh9Var = wh9.Companion;
                return rb9.a(rb9.a(rb9VarX, vjhVar.g, 1046495), null, 1048511);
            default:
                ((Integer) obj2).getClass();
                ck7.g(nal.K(7), (uu5) obj, string);
                return woiVar;
        }
    }

    public /* synthetic */ yk(String str, int i, byte b) {
        this.q = b;
        this.t = str;
    }
}
