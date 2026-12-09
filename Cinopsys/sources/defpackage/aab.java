package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.util.Log;
import android.widget.PopupWindow;
import android.widget.Toast;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import j$.util.Collection;
import java.io.Serializable;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class aab {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;

    public static final void A(do2 do2Var, boolean z, omd omdVar, xld xldVar, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        xld xldVar2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Double d2;
        Double d3;
        xld xldVar3;
        Double d4;
        uu5Var.k0(938641419);
        if ((i & 48) == 0) {
            i2 = (uu5Var.h(z) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(omdVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(xldVar) ? 2048 : 1024;
        }
        byte b2 = 1;
        byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 1169) != 1168)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                gu3 gu3Var = gu3.a;
                objT = Integer.valueOf(gu3.e());
                uu5Var.t0(objT);
            }
            int iIntValue = ((Number) objT).intValue();
            if (z) {
                uu5Var.i0(-1465309800);
                String strD0 = ual.d0(R.string.calendar_filter_year, uu5Var);
                int i3 = iIntValue + 5;
                Integer num7 = omdVar.e;
                Integer num8 = omdVar.f;
                boolean zI = uu5Var.i(xldVar);
                Object objT2 = uu5Var.T();
                if (zI || objT2 == jy1Var) {
                    num = num8;
                    num2 = num7;
                    eb1 eb1Var = new eb1(2, xldVar, xld.class, "setYears", "setYears(Ljava/lang/Integer;Ljava/lang/Integer;)V", 0, (byte) 15);
                    uu5Var.t0(eb1Var);
                    objT2 = eb1Var;
                } else {
                    num2 = num7;
                    num = num8;
                }
                gq4.x(strD0, 1930, i3, num2, num, (ut5) ((fu5) objT2), uu5Var, 432);
                uu5Var2 = uu5Var;
                String strD1 = ual.d0(R.string.calendar_filter_runtime, uu5Var2);
                Integer num9 = omdVar.g;
                Integer num10 = omdVar.h;
                boolean zI2 = uu5Var2.i(xldVar);
                Object objT3 = uu5Var2.T();
                if (zI2 || objT3 == jy1Var) {
                    num3 = num10;
                    num4 = num9;
                    eb1 eb1Var2 = new eb1(2, xldVar, xld.class, "setRuntimes", "setRuntimes(Ljava/lang/Integer;Ljava/lang/Integer;)V", 0, (byte) 17);
                    uu5Var2.t0(eb1Var2);
                    objT3 = eb1Var2;
                } else {
                    num4 = num9;
                    num3 = num10;
                }
                gq4.x(strD1, 0, 360, num4, num3, (ut5) ((fu5) objT3), uu5Var2, 432);
                String strD2 = ual.d0(R.string.trakt_rating, uu5Var2);
                Integer num11 = omdVar.i;
                Integer num12 = omdVar.j;
                boolean zI3 = uu5Var2.i(xldVar);
                Object objT4 = uu5Var2.T();
                if (zI3 || objT4 == jy1Var) {
                    num5 = num12;
                    num6 = num11;
                    eb1 eb1Var3 = new eb1(2, xldVar, xld.class, "setTraktRating", "setTraktRating(Ljava/lang/Integer;Ljava/lang/Integer;)V", 0, (byte) 18);
                    uu5Var2.t0(eb1Var3);
                    objT4 = eb1Var3;
                } else {
                    num6 = num11;
                    num5 = num12;
                }
                gq4.x(strD2, 0, 100, num6, num5, (ut5) ((fu5) objT4), uu5Var2, 432);
                String strD3 = ual.d0(R.string.smart_list_imdb_rating, uu5Var2);
                Double d5 = omdVar.k;
                Double d6 = omdVar.l;
                boolean zI4 = uu5Var2.i(xldVar);
                Object objT5 = uu5Var2.T();
                if (zI4 || objT5 == jy1Var) {
                    d2 = d6;
                    d3 = d5;
                    eb1 eb1Var4 = new eb1(2, xldVar, xld.class, "setImdbRating", "setImdbRating(Ljava/lang/Double;Ljava/lang/Double;)V", 0, (byte) 19);
                    xldVar3 = xldVar;
                    uu5Var2.t0(eb1Var4);
                    objT5 = eb1Var4;
                } else {
                    xldVar3 = xldVar;
                    d3 = d5;
                    d2 = d6;
                }
                gq4.c(strD3, d3, d2, (ut5) ((fu5) objT5), uu5Var2, 0);
                String strD4 = ual.d0(R.string.saved_filter_tmdb_rating, uu5Var2);
                Double d7 = omdVar.m;
                Double d8 = omdVar.n;
                boolean zI5 = uu5Var2.i(xldVar3);
                Object objT6 = uu5Var2.T();
                if (zI5 || objT6 == jy1Var) {
                    d4 = d8;
                    eb1 eb1Var5 = new eb1(2, xldVar, xld.class, "setTmdbRating", "setTmdbRating(Ljava/lang/Double;Ljava/lang/Double;)V", 0, (byte) 20);
                    xldVar2 = xldVar;
                    uu5Var2.t0(eb1Var5);
                    objT6 = eb1Var5;
                } else {
                    d4 = d8;
                    xldVar2 = xldVar3;
                }
                gq4.c(strD4, d7, d4, (ut5) ((fu5) objT6), uu5Var2, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var;
                xldVar2 = xldVar;
                uu5Var2.i0(-1464071381);
                in4.e(null, ul8.N(-1652296560, new d40((Object) omdVar, iIntValue, (Object) xldVar2, (byte) 20), uu5Var2), ul8.N(-1408759697, new mld(omdVar, xldVar2, b3), uu5Var2), uu5Var2, 432, 1);
                in4.e(null, ul8.N(-1751964217, new mld(omdVar, xldVar2, b2), uu5Var2), ul8.N(358727142, new mld(omdVar, xldVar2, (byte) 2), uu5Var2), uu5Var2, 432, 1);
                in4.e(null, ul8.N(-952389688, new mld(omdVar, xldVar2, (byte) 3), uu5Var2), null, uu5Var2, 48, 5);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2 = uu5Var;
            xldVar2 = xldVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2((Object) do2Var, z, (Object) omdVar, (Object) xldVar2, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0208  */
    /* JADX WARN: Code duplicated, block: B:78:0x0216  */
    /* JADX WARN: Code duplicated, block: B:81:0x022d  */
    /* JADX WARN: Code duplicated, block: B:83:0x023e  */
    public static final void B(et5 et5Var, ut5 ut5Var, ut5 ut5Var2, vt5 vt5Var, wt5 wt5Var, sr9 sr9Var, msc mscVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        msc mscVar2;
        sr9 sr9Var2;
        jy1 jy1Var;
        Double dB;
        jy1 jy1Var2;
        boolean zI;
        Object objT;
        boolean zI2;
        Object objT2;
        et5Var.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        vt5Var.getClass();
        wt5Var.getClass();
        uu5Var.k0(427713205);
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(ut5Var) ? 32 : 16) | (uu5Var.i(ut5Var2) ? 256 : 128) | (uu5Var.i(vt5Var) ? 2048 : 1024) | (uu5Var.i(wt5Var) ? 16384 : 8192) | 196608 | (uu5Var.i(mscVar) ? 1048576 : 524288);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9Var2 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(mscVar.l, uu5Var);
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            ws4 ws4Var = lrc.z;
            lrc lrcVar = ((csc) e4aVarB.getValue()).b;
            boolean zI3 = uu5Var.i(mscVar);
            Object objT3 = uu5Var.T();
            jy1 jy1Var3 = a13.a;
            if (zI3 || objT3 == jy1Var3) {
                objT3 = new wrc(mscVar, b2);
                uu5Var.t0(objT3);
            }
            qx3 qx3VarH = mbc.h(ws4Var, lrcVar, (gt5) objT3, uu5Var);
            uu5Var.i0(-1284441900);
            ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
            g2 g2Var = new g2(ws4Var);
            while (g2Var.hasNext()) {
                arrayList.add(fo7.a(0, 3, uu5Var));
            }
            uu5Var.r(false);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            ea6 ea6VarQ = n86.q(uu5Var);
            cz2 cz2VarN = ul8.N(-1750369969, new nd9((Object) mscVar, (Object) qx3VarH, (Object) e4aVarB, (byte) 22), uu5Var);
            cz2 cz2VarN2 = ul8.N(-1814232719, new zr3(ea6VarQ, arrayList, qx3VarH, zBooleanValue, cz2VarN, et5Var, mscVar, e4aVarB), uu5Var);
            cz2 cz2VarN3 = ul8.N(-838591930, new zrc(zBooleanValue, cz2VarN, qx3VarH, ea6VarQ, ws4Var, arrayList, e4aVarB, mscVar, a6aVar, ut5Var, ut5Var2, vt5Var, wt5Var), uu5Var);
            sr9 sr9Var3 = sr9Var2;
            p7b.s(sr9Var3, cz2VarN2, null, null, null, 0, 0L, 0L, null, cz2VarN3, uu5Var, 805306422, 508);
            uu5Var2 = uu5Var;
            src srcVar = ((csc) e4aVarB.getValue()).q;
            if (srcVar == null) {
                uu5Var2.i0(-1151820928);
                uu5Var2.r(false);
                jy1Var = jy1Var3;
                sr9Var = sr9Var3;
                mscVar2 = mscVar;
            } else {
                uu5Var2.i0(-1151820927);
                if (((csc) e4aVarB.getValue()).p) {
                    uu5Var2.i0(-159387206);
                    if (((csc) e4aVarB.getValue()).a) {
                        int iD = srcVar.d();
                        dB = srcVar.e();
                        if (dB == null) {
                            dB = Double.valueOf(iD);
                        }
                    } else {
                        dB = srcVar.b();
                    }
                    String strM = cg5.m(ual.d0(R.string.rate, uu5Var2), " ", srcVar.g());
                    et5 et5Var2 = null;
                    nrc nrcVar = srcVar instanceof nrc ? (nrc) srcVar : null;
                    String str = nrcVar != null ? nrcVar.p : null;
                    mscVar2 = mscVar;
                    boolean zI4 = uu5Var2.i(mscVar2);
                    Object objT4 = uu5Var2.T();
                    if (zI4) {
                        jy1Var2 = jy1Var3;
                    } else {
                        jy1Var2 = jy1Var3;
                        if (objT4 == jy1Var2) {
                        }
                        et5 et5Var3 = (et5) objT4;
                        zI = uu5Var2.i(mscVar2) | uu5Var2.g(srcVar);
                        objT = uu5Var2.T();
                        if (zI || objT == jy1Var2) {
                            objT = new xva(mscVar2, srcVar, (byte) 21);
                            uu5Var2.t0(objT);
                        }
                        gt5 gt5Var = (gt5) objT;
                        if (dB != null) {
                            uu5Var2.i0(-158611090);
                            zI2 = uu5Var2.i(mscVar2) | uu5Var2.g(srcVar);
                            objT2 = uu5Var2.T();
                            if (zI2 || objT2 == jy1Var2) {
                                objT2 = new d8c(mscVar2, srcVar, (byte) 15);
                                uu5Var2.t0(objT2);
                            }
                            et5Var2 = (et5) objT2;
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-158508635);
                            uu5Var2.r(false);
                        }
                        sr9Var = sr9Var3;
                        jy1Var = jy1Var2;
                        ktc.c(strM, str, dB, et5Var3, gt5Var, et5Var2, 0L, 0L, uu5Var2, 0, 192);
                        uu5Var2.r(false);
                    }
                    objT4 = new yrc(mscVar2, (byte) 1);
                    uu5Var2.t0(objT4);
                    et5 et5Var4 = (et5) objT4;
                    zI = uu5Var2.i(mscVar2) | uu5Var2.g(srcVar);
                    objT = uu5Var2.T();
                    if (zI) {
                        objT = new xva(mscVar2, srcVar, (byte) 21);
                        uu5Var2.t0(objT);
                    } else {
                        objT = new xva(mscVar2, srcVar, (byte) 21);
                        uu5Var2.t0(objT);
                    }
                    gt5 gt5Var2 = (gt5) objT;
                    if (dB != null) {
                        uu5Var2.i0(-158611090);
                        zI2 = uu5Var2.i(mscVar2) | uu5Var2.g(srcVar);
                        objT2 = uu5Var2.T();
                        if (zI2) {
                            objT2 = new d8c(mscVar2, srcVar, (byte) 15);
                            uu5Var2.t0(objT2);
                        } else {
                            objT2 = new d8c(mscVar2, srcVar, (byte) 15);
                            uu5Var2.t0(objT2);
                        }
                        et5Var2 = (et5) objT2;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-158508635);
                        uu5Var2.r(false);
                    }
                    sr9Var = sr9Var3;
                    jy1Var = jy1Var2;
                    ktc.c(strM, str, dB, et5Var4, gt5Var2, et5Var2, 0L, 0L, uu5Var2, 0, 192);
                    uu5Var2.r(false);
                } else {
                    jy1Var = jy1Var3;
                    sr9Var = sr9Var3;
                    mscVar2 = mscVar;
                    uu5Var2.i0(-158442543);
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            }
            if (((csc) e4aVarB.getValue()).j) {
                uu5Var2.i0(-1150776723);
                deb debVar = ((csc) e4aVarB.getValue()).i;
                boolean zI5 = uu5Var2.i(mscVar2);
                Object objT5 = uu5Var2.T();
                if (zI5 || objT5 == jy1Var) {
                    objT5 = new yrc(mscVar2, (byte) 2);
                    uu5Var2.t0(objT5);
                }
                et5 et5Var5 = (et5) objT5;
                boolean zI6 = uu5Var2.i(mscVar2);
                Object objT6 = uu5Var2.T();
                if (zI6 || objT6 == jy1Var) {
                    objT6 = new wrc(mscVar2, (byte) 2);
                    uu5Var2.t0(objT6);
                }
                n7b.y(debVar, et5Var5, (gt5) objT6, uu5Var2, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1150469203);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2 = uu5Var;
            mscVar2 = mscVar;
            uu5Var2.b0();
        }
        sr9 sr9Var4 = sr9Var;
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(et5Var, ut5Var, ut5Var2, vt5Var, wt5Var, sr9Var4, mscVar2, i);
        }
    }

    public static final void C(deb debVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        long j;
        String strV;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1209957482);
        int i2 = i | (uu5Var2.g(debVar) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zIsEmpty = debVar.isEmpty();
            boolean z = !zIsEmpty;
            if (zIsEmpty) {
                uu5Var2.i0(-1816906587);
                j = ((pl8) uu5Var2.k(sl8.a)).a.q;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1816965053);
                j = ((hc2) uu5Var2.k(p6h.g)).k;
                uu5Var2.r(false);
            }
            if (debVar.isEmpty()) {
                strV = cg5.l(uu5Var2, -1166985008, R.string.filter_rating, uu5Var2, false);
            } else if (debVar.size() == 1) {
                uu5Var2.i0(-1166982543);
                strV = ual.d0(R.string.filter_rating, uu5Var2) + ": " + ql2.J0(debVar);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1166979702);
                strV = ual.V(R.plurals.rating_filter_plural, debVar.size(), new Object[]{Integer.valueOf(debVar.size())}, uu5Var2);
                uu5Var2.r(false);
            }
            String str = strV;
            sr9 sr9VarG0 = leg.G0(m26.m(sr9Var, et5Var, z, false, uu5Var2, 4), 12.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            long j2 = j;
            rs6.a(a7e.T0(), null, ttf.p(pr9.q, 16.0f), j2, uu5Var, 432, 0);
            r4h.b(str, null, j2, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 0, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) debVar, (Object) et5Var, (Object) sr9Var, i, (byte) 23);
        }
    }

    public static final void D(evc evcVar, mx6 mx6Var, Integer num, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        gt5 gt5Var2;
        Integer num2;
        mx6 mx6Var2;
        evc evcVar2;
        uu5Var.k0(1529175454);
        int i2 = (uu5Var.g(evcVar) ? 4 : 2) | i | (uu5Var.g(mx6Var) ? 32 : 16) | (uu5Var.g(num) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            vh vhVar = new vh((Object) mx6Var, (Object) evcVar, (Object) num, (Object) gt5Var, (byte) 29);
            mx6Var2 = mx6Var;
            evcVar2 = evcVar;
            num2 = num;
            uu5Var2 = uu5Var;
            gt5Var2 = gt5Var;
            qt.a(sr9VarF, null, ul8.N(-1671559800, vhVar, uu5Var2), uu5Var2, 3078, 6);
        } else {
            uu5Var2 = uu5Var;
            gt5Var2 = gt5Var;
            num2 = num;
            mx6Var2 = mx6Var;
            evcVar2 = evcVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ivc(evcVar2, mx6Var2, num2, gt5Var2, i);
        }
    }

    public static final void E(final evc evcVar, final mx6 mx6Var, final Integer num, gt5 gt5Var, gt5 gt5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        t5h t5hVar;
        Object obj;
        byte b2;
        Object obj2;
        uu5 uu5Var3;
        uu5 uu5Var4 = uu5Var;
        uu5Var4.k0(-813418998);
        int i2 = i | (uu5Var4.g(evcVar) ? 4 : 2) | (uu5Var4.g(mx6Var) ? 32 : 16) | (uu5Var4.g(num) ? 256 : 128) | (uu5Var4.i(gt5Var) ? 2048 : 1024) | (uu5Var4.i(gt5Var2) ? 16384 : 8192) | (uu5Var4.g(sr9Var) ? 131072 : 65536);
        if (uu5Var4.Y(i2 & 1, (74899 & i2) != 74898)) {
            final long jC = wl2.c(0.5f, akd.n(uu5Var4).s);
            final long jC2 = wl2.c(0.08f, akd.n(uu5Var4).q);
            final long jC3 = wl2.c(0.04f, akd.n(uu5Var4).q);
            final long jC4 = wl2.c(0.75f, akd.n(uu5Var4).j);
            final long j = akd.n(uu5Var4).a;
            final long jC5 = wl2.c(0.25f, akd.n(uu5Var4).q);
            c5h c5hVarS = zsk.S(0, 1, uu5Var4);
            t5h t5hVarA = t5h.a(akd.o(uu5Var4).o, akd.n(uu5Var4).s, qt.D(10), null, null, 0L, null, 0L, null, null, 0, 16777212);
            int i3 = evcVar.b;
            int i4 = evcVar.c;
            mx6 mx6Var2 = evcVar.a;
            final boolean z = i3 != i4;
            String strE0 = ual.e0(R.string.chart_marker_label_generic, new Object[]{((gvc) mx6Var2.get(i4)).a, String.valueOf(((double) ul8.Q(((gvc) mx6Var2.get(i4)).b * 10.0d)) / 10.0d)}, uu5Var4);
            String strE1 = ual.e0(R.string.chart_marker_label_generic, new Object[]{((gvc) mx6Var2.get(i3)).a, String.valueOf(((double) ul8.Q(((gvc) mx6Var2.get(i3)).b * 10.0d)) / 10.0d)}, uu5Var4);
            boolean zG = uu5Var4.g(strE0) | uu5Var4.g(t5hVarA);
            Object objT = uu5Var4.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                u4h u4hVarB = c5h.b(c5hVarS, new b40(strE0), t5hVarA, 0, false, 0, 0L, null, null, null, null, 4092);
                t5hVar = t5hVarA;
                uu5Var4.t0(u4hVarB);
                obj = u4hVarB;
            } else {
                t5hVar = t5hVarA;
                obj = objT;
            }
            final u4h u4hVar = (u4h) obj;
            boolean zG2 = uu5Var4.g(strE1) | uu5Var4.g(t5hVar);
            Object objT2 = uu5Var4.T();
            Object obj3 = objT2;
            if (zG2 || objT2 == jy1Var) {
                u4h u4hVarB2 = c5h.b(c5hVarS, new b40(strE1), t5hVar, 0, false, 0, 0L, null, null, null, null, 4092);
                uu5Var4.t0(u4hVarB2);
                obj3 = u4hVarB2;
            }
            final u4h u4hVar2 = (u4h) obj3;
            int i5 = i2 & 112;
            boolean zG3 = (i5 == 32) | uu5Var4.g(t5hVar);
            Object objT3 = uu5Var4.T();
            Object obj4 = objT3;
            if (zG3 || objT3 == jy1Var) {
                ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
                Iterator<E> it = mx6Var.iterator();
                while (it.hasNext()) {
                    t5h t5hVar2 = t5hVar;
                    arrayList.add(c5h.b(c5hVarS, new b40(((dvc) it.next()).a), t5hVar2, 0, false, 0, 0L, null, null, null, null, 4092));
                    t5hVar = t5hVar2;
                }
                uu5Var4.t0(arrayList);
                obj4 = arrayList;
            }
            final List list = (List) obj4;
            int i6 = i2 & 14;
            boolean z2 = ((i2 & 7168) == 2048) | (i6 == 4);
            Object objT4 = uu5Var4.T();
            Object obj5 = objT4;
            if (z2 || objT4 == jy1Var) {
                mvc mvcVar = new mvc(gt5Var, evcVar, (byte) 0);
                uu5Var4.t0(mvcVar);
                obj5 = mvcVar;
            }
            sr9 sr9VarB = rjg.b(sr9Var, evcVar, (PointerInputEventHandler) obj5);
            boolean z3 = ((i2 & 57344) == 16384) | (i6 == 4);
            Object objT5 = uu5Var4.T();
            if (z3 || objT5 == jy1Var) {
                b2 = 1;
                mvc mvcVar2 = new mvc(gt5Var2, evcVar, b2);
                uu5Var4.t0(mvcVar2);
                obj2 = mvcVar2;
            } else {
                b2 = 1;
                obj2 = objT5;
            }
            sr9 sr9VarB2 = rjg.b(sr9VarB, evcVar, (PointerInputEventHandler) obj2);
            boolean z4 = (((((((((((((i6 != 4 ? (byte) 0 : b2) | (i5 == 32 ? b2 : (byte) 0)) | (uu5Var4.f(jC3) ? 1 : 0)) == true ? 1 : 0) | (uu5Var4.f(jC2) ? 1 : 0)) | (uu5Var4.i(list) ? 1 : 0) ? 1 : 0) | ((i2 & 896) == 256 ? (char) 1 : (char) 0)) | (uu5Var4.f(jC5) ? 1 : 0)) == true ? 1 : 0) | (uu5Var4.f(jC) ? 1 : 0)) | (uu5Var4.f(jC4) ? 1 : 0) ? 1 : 0) | (uu5Var4.h(z) ? 1 : 0)) | (uu5Var4.i(u4hVar) ? 1 : 0) ? 1 : 0) | (uu5Var4.i(u4hVar2) ? 1 : 0) | (uu5Var4.f(j) ? 1 : 0);
            Object objT6 = uu5Var4.T();
            if (z4 || objT6 == jy1Var) {
                gt5 gt5Var3 = new gt5() { // from class: kvc
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r10v16 */
                    /* JADX WARN: Type inference failed for: r10v17, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r10v21, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r10v43 */
                    @Override // defpackage.gt5
                    public final Object j(Object obj6) {
                        Integer num2;
                        int i7;
                        float f;
                        evc evcVar2;
                        double d2;
                        long j2;
                        ?? r10;
                        int i8;
                        int i9;
                        int i10;
                        int i11;
                        float f2;
                        float f3;
                        ew ewVar;
                        evc evcVar3;
                        double d3;
                        int i12;
                        float f4;
                        dvc dvcVar;
                        long j3;
                        float f5;
                        int i13;
                        float f6;
                        float f7;
                        ph4 ph4Var = (ph4) obj6;
                        ph4Var.getClass();
                        evc evcVar4 = evcVar;
                        Iterable iterable = evcVar4.a;
                        int i14 = evcVar4.c;
                        int i15 = evcVar4.b;
                        int iB = ((k0) iterable).b();
                        float fY0 = ph4Var.y0(8.0f);
                        float fT = aab.T(ph4Var);
                        float fY1 = ph4Var.y0(16.0f) + fY0;
                        Collection collection = mx6Var;
                        float fY2 = fY1 + (((k0) collection).isEmpty() ? 0.0f : ph4Var.y0(16.0f));
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - (fT * 2.0f);
                        float f8 = 1.0f;
                        if (fIntBitsToFloat < 1.0f) {
                            fIntBitsToFloat = 1.0f;
                        }
                        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - fY2) - fY1;
                        float f9 = fIntBitsToFloat2 < 1.0f ? 1.0f : fIntBitsToFloat2;
                        float f10 = 2.0f;
                        double d4 = evcVar4.e - evcVar4.d;
                        double d5 = d4 < 0.1d ? 0.1d : d4;
                        boolean zIsEmpty = collection.isEmpty();
                        long j4 = jC2;
                        int i16 = 0;
                        int i17 = i15;
                        if (!zIsEmpty) {
                            int i18 = 0;
                            int i19 = 0;
                            for (Object obj7 : collection) {
                                int i20 = i18 + 1;
                                if (i18 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                dvc dvcVar2 = (dvc) obj7;
                                float f11 = f10;
                                int i21 = dvcVar2.b + i19;
                                int i22 = i21 - 1;
                                float F = i19 == 0 ? 0.0f : (aab.F(fT, fIntBitsToFloat, iB, i19 - 1) + aab.F(fT, fIntBitsToFloat, iB, i19)) / f11;
                                float fIntBitsToFloat3 = i22 >= iB + (-1) ? Float.intBitsToFloat((int) (ph4Var.i() >> 32)) : (aab.F(fT, fIntBitsToFloat, iB, i21) + aab.F(fT, fIntBitsToFloat, iB, i22)) / f11;
                                if (i18 % 2 == 1) {
                                    long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(F)) << 32;
                                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat3 - F)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)))) & 4294967295L);
                                    j3 = j4;
                                    f4 = fT;
                                    ph4Var = ph4Var;
                                    i12 = iB;
                                    dvcVar = dvcVar2;
                                    f5 = 1.0f;
                                    ph4.H0(ph4Var, jC3, jFloatToRawIntBits, jFloatToRawIntBits2, 0.0f, null, 0, 120);
                                } else {
                                    i12 = iB;
                                    f4 = fT;
                                    dvcVar = dvcVar2;
                                    j3 = j4;
                                    f5 = 1.0f;
                                }
                                if (i19 > 0) {
                                    i13 = i17;
                                    f6 = f5;
                                    ph4.x(ph4Var, j3, ((long) Float.floatToRawIntBits(F)) << 32, (((long) Float.floatToRawIntBits(F)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)))) & 4294967295L), ph4Var.y0(f5), 0, null, 0.0f, 496);
                                } else {
                                    i13 = i17;
                                    f6 = f5;
                                }
                                u4h u4hVar3 = (u4h) list.get(i18);
                                float f12 = fIntBitsToFloat3 - F;
                                if (((int) (u4hVar3.c >> 32)) <= f12 - ph4Var.y0(4.0f)) {
                                    f7 = 2.0f;
                                    nal.k(ph4Var, u4hVar3, 0L, (((long) Float.floatToRawIntBits(((f12 - ((int) (u4hVar3.c >> 32))) / 2.0f) + F)) << 32) | (((long) Float.floatToRawIntBits(ph4Var.y0(2.0f))) & 4294967295L), 0.0f, null, 250);
                                } else {
                                    f7 = 2.0f;
                                }
                                i19 += dvcVar.b;
                                i17 = i13;
                                evcVar4 = evcVar4;
                                f10 = f7;
                                f8 = f6;
                                i18 = i20;
                                iterable = iterable;
                                j4 = j3;
                                iB = i12;
                                fT = f4;
                                fIntBitsToFloat = fIntBitsToFloat;
                            }
                        }
                        int i23 = i17;
                        evc evcVar5 = evcVar4;
                        int i24 = i23;
                        int i25 = iB;
                        float f13 = fT;
                        float f14 = fIntBitsToFloat;
                        long j5 = j4;
                        Iterable iterable2 = iterable;
                        float f15 = 4.0f;
                        float f16 = f8;
                        int i26 = 0;
                        while (i26 < 5) {
                            float f17 = ((i26 * f9) / f15) + fY2;
                            ph4.x(ph4Var, j5, ((long) Float.floatToRawIntBits(f17)) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L), ph4Var.y0(f16), 0, null, 0.0f, 496);
                            i26++;
                            f15 = f15;
                            f16 = 1.0f;
                        }
                        float f18 = f15;
                        Integer num3 = num;
                        if (num3 != null) {
                            float F2 = aab.F(f13, f14, i25, num3.intValue());
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fY2 - ph4Var.y0(f18))) & 4294967295L) | (((long) Float.floatToRawIntBits(F2)) << 32);
                            long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(F2)) << 32) | (((long) Float.floatToRawIntBits(ph4Var.y0(f18) + fY2 + f9)) & 4294967295L);
                            float fY3 = ph4Var.y0(1.0f);
                            fw fwVarX = u6e.x(new float[]{ph4Var.y0(f18), ph4Var.y0(3.0f)});
                            num2 = num3;
                            i7 = i25;
                            f = f13;
                            ph4Var = ph4Var;
                            ph4.x(ph4Var, jC5, jFloatToRawIntBits3, jFloatToRawIntBits4, fY3, 0, fwVarX, 0.0f, 464);
                        } else {
                            num2 = num3;
                            i7 = i25;
                            f = f13;
                        }
                        ew ewVarA = hw.a();
                        Iterator it2 = iterable2.iterator();
                        int i27 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i28 = i27 + 1;
                            if (i27 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            float F3 = aab.F(f, f14, i7, i27);
                            double d6 = ((gvc) next).b;
                            Iterator it3 = it2;
                            float f19 = fY2;
                            float f20 = f9;
                            double d7 = d5;
                            evc evcVar6 = evcVar5;
                            float fG = aab.G(f19, evcVar6, d7, f20, d6);
                            if (i27 == 0) {
                                ewVarA.j(F3, fG);
                            } else {
                                ewVarA.i(F3, fG);
                            }
                            it2 = it3;
                            evcVar5 = evcVar6;
                            i27 = i28;
                            d5 = d7;
                            f9 = f20;
                            fY2 = f19;
                        }
                        float f21 = fY2;
                        float f22 = f9;
                        double d8 = d5;
                        float f23 = 2.0f;
                        gdg gdgVar = new gdg(ph4Var.y0(2.0f), 0.0f, 1, 1, null, 18);
                        long j6 = jC;
                        evc evcVar7 = evcVar5;
                        ph4.d1(ph4Var, ewVarA, j6, 0.0f, gdgVar, 52);
                        boolean z5 = evcVar7.f;
                        long j7 = jC4;
                        if (z5) {
                            fw fwVarX2 = u6e.x(new float[]{ph4Var.y0(6.0f), ph4Var.y0(5.0f)});
                            ew ewVarA2 = hw.a();
                            int i29 = 0;
                            boolean z6 = false;
                            for (Object obj8 : iterable2) {
                                int i30 = i29 + 1;
                                if (i29 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                Double d9 = ((gvc) obj8).d;
                                if (d9 == null) {
                                    evcVar3 = evcVar7;
                                    d3 = d8;
                                    z6 = false;
                                    ewVar = ewVarA2;
                                } else {
                                    float F4 = aab.F(f, f14, i7, i29);
                                    double d10 = d8;
                                    evc evcVar8 = evcVar7;
                                    ewVar = ewVarA2;
                                    float f24 = f21;
                                    float fG2 = aab.G(f24, evcVar8, d10, f22, d9.doubleValue());
                                    f21 = f24;
                                    evcVar3 = evcVar8;
                                    d3 = d10;
                                    if (z6) {
                                        ewVar.i(F4, fG2);
                                    } else {
                                        ewVar.j(F4, fG2);
                                    }
                                    z6 = true;
                                }
                                ewVarA2 = ewVar;
                                j7 = j7;
                                i29 = i30;
                                d8 = d3;
                                evcVar7 = evcVar3;
                            }
                            evcVar2 = evcVar7;
                            d2 = d8;
                            j2 = j7;
                            ph4.d1(ph4Var, ewVarA2, j7, 0.0f, new gdg(ph4Var.y0(1.5f), 0.0f, 1, 1, fwVarX2, 2), 52);
                            int i31 = 0;
                            for (Object obj9 : iterable2) {
                                int i32 = i31 + 1;
                                if (i31 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                Double d11 = ((gvc) obj9).d;
                                if (d11 != null) {
                                    double dDoubleValue = d11.doubleValue();
                                    float fY4 = ph4Var.y0(2.5f);
                                    float F5 = aab.F(f, f14, i7, i31);
                                    float f25 = f21;
                                    float f26 = f22;
                                    f3 = f25;
                                    f2 = f26;
                                    ph4.X0(ph4Var, j2, fY4, (((long) Float.floatToRawIntBits(F5)) << 32) | (((long) Float.floatToRawIntBits(aab.G(f25, evcVar2, d2, f26, dDoubleValue))) & 4294967295L), 0.0f, null, 0, 120);
                                } else {
                                    f2 = f22;
                                    f3 = f21;
                                }
                                f21 = f3;
                                i31 = i32;
                                f22 = f2;
                            }
                        } else {
                            evcVar2 = evcVar7;
                            d2 = d8;
                            j2 = j7;
                        }
                        float f27 = f22;
                        float f28 = f21;
                        boolean z7 = z;
                        if (i7 <= 60) {
                            Iterator it4 = iterable2.iterator();
                            while (true) {
                                int i33 = i16;
                                if (!it4.hasNext()) {
                                    break;
                                }
                                Object next2 = it4.next();
                                i16 = i33 + 1;
                                if (i33 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                gvc gvcVar = (gvc) next2;
                                if (z7) {
                                    i9 = i24;
                                    if (i33 != i9) {
                                        i8 = i14;
                                        if (i33 == i8) {
                                            i10 = i8;
                                        }
                                        i24 = i11;
                                        i14 = i10;
                                        z7 = z7;
                                        f23 = f23;
                                    } else {
                                        i10 = i14;
                                    }
                                    i11 = i9;
                                    i24 = i11;
                                    i14 = i10;
                                    z7 = z7;
                                    f23 = f23;
                                } else {
                                    i8 = i14;
                                    i9 = i24;
                                }
                                i10 = i8;
                                f23 = f23;
                                i11 = i9;
                                z7 = z7;
                                ph4.X0(ph4Var, j6, ph4Var.y0(3.0f), (((long) Float.floatToRawIntBits(aab.F(f, f14, i7, i33))) << 32) | (((long) Float.floatToRawIntBits(aab.G(f28, evcVar2, d2, f27, gvcVar.b))) & 4294967295L), 0.0f, null, 0, 120);
                                i24 = i11;
                                i14 = i10;
                                z7 = z7;
                                f23 = f23;
                            }
                        }
                        float f29 = f23;
                        int i34 = i14;
                        int i35 = i24;
                        if (z7) {
                            ?? r11 = iterable2;
                            double d12 = d2;
                            evc evcVar9 = evcVar2;
                            long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(aab.F(f, f14, i7, i34))) << 32) | (((long) Float.floatToRawIntBits(aab.G(f28, evcVar9, d12, f27, ((gvc) r11.get(i34)).b))) & 4294967295L);
                            long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(aab.F(f, f14, i7, i35))) << 32) | (((long) Float.floatToRawIntBits(aab.G(f28, evcVar9, d12, f27, ((gvc) r11.get(i35)).b))) & 4294967295L);
                            ph4Var = ph4Var;
                            aab.Y(ph4Var, jFloatToRawIntBits5, -53022543795191808L, true);
                            aab.Y(ph4Var, jFloatToRawIntBits6, -7536924575137792L, false);
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits5 >> 32));
                            u4h u4hVar4 = u4hVar;
                            long j8 = u4hVar4.c;
                            float f30 = (int) (j8 >> 32);
                            float f31 = fIntBitsToFloat4 - (f30 / f29);
                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - f30;
                            if (fIntBitsToFloat5 < 0.0f) {
                                fIntBitsToFloat5 = 0.0f;
                            }
                            nal.k(ph4Var, u4hVar4, 0L, (((long) Float.floatToRawIntBits(zsk.t(f31, 0.0f, fIntBitsToFloat5))) << 32) | (((long) Float.floatToRawIntBits(((Float.intBitsToFloat((int) (jFloatToRawIntBits5 & 4294967295L)) - fY0) - ((int) (j8 & 4294967295L))) - ph4Var.y0(f29))) & 4294967295L), 0.0f, null, 250);
                            float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jFloatToRawIntBits6 >> 32));
                            u4h u4hVar5 = u4hVar2;
                            float f32 = fIntBitsToFloat6 - (((int) (u4hVar5.c >> 32)) / 2.0f);
                            float fIntBitsToFloat7 = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - ((int) (u4hVar5.c >> 32));
                            if (fIntBitsToFloat7 < 0.0f) {
                                fIntBitsToFloat7 = 0.0f;
                            }
                            nal.k(ph4Var, u4hVar5, 0L, (((long) Float.floatToRawIntBits(ph4Var.y0(2.0f) + Float.intBitsToFloat((int) (jFloatToRawIntBits6 & 4294967295L)) + fY0)) & 4294967295L) | (((long) Float.floatToRawIntBits(zsk.t(f32, 0.0f, fIntBitsToFloat7))) << 32), 0.0f, null, 250);
                            r10 = r11;
                        } else {
                            r10 = iterable2;
                        }
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            gvc gvcVar2 = (gvc) r10.get(iIntValue);
                            long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(aab.G(f28, evcVar2, d2, f27, gvcVar2.b))) & 4294967295L) | (((long) Float.floatToRawIntBits(aab.F(f, f14, i7, iIntValue))) << 32);
                            float fY5 = ph4Var.y0(3.0f);
                            long j9 = j;
                            ph4 ph4Var2 = ph4Var;
                            ph4.X0(ph4Var2, j9, fY5, jFloatToRawIntBits7, 0.0f, null, 0, 120);
                            ph4.X0(ph4Var2, j9, ph4Var2.y0(6.0f), jFloatToRawIntBits7, 0.0f, new gdg(ph4Var2.y0(1.5f), 0.0f, 0, 0, null, 30), 0, 104);
                            Double d13 = gvcVar2.d;
                            if (d13 != null) {
                                ph4.X0(ph4Var2, j2, ph4Var2.y0(5.0f), (((long) Float.floatToRawIntBits(aab.F(f, f14, i7, iIntValue))) << 32) | (((long) Float.floatToRawIntBits(aab.G(f28, evcVar2, d2, f27, d13.doubleValue()))) & 4294967295L), 0.0f, new gdg(ph4Var2.y0(1.5f), 0.0f, 0, 0, null, 30), 0, 104);
                            }
                        }
                        return woi.a;
                    }
                };
                uu5 uu5Var5 = uu5Var;
                uu5Var5.t0(gt5Var3);
                objT6 = gt5Var3;
                uu5Var3 = uu5Var5;
            } else {
                uu5Var3 = uu5Var4;
            }
            bn1.a(sr9VarB2, (gt5) objT6, uu5Var3, 0);
            uu5Var2 = uu5Var3;
        } else {
            uu5Var4.b0();
            uu5Var2 = uu5Var4;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) evcVar, mx6Var, (Object) num, (Object) gt5Var, (Object) gt5Var2, (Object) sr9Var, i, (byte) 17);
        }
    }

    public static final float F(float f, float f2, int i, int i2) {
        return ((f2 * i2) / (i - 1)) + f;
    }

    public static final float G(float f, evc evcVar, double d2, float f2, double d3) {
        return (((float) ((evcVar.e - d3) / d2)) * f2) + f;
    }

    public static final void H(et5 et5Var, u6d u6dVar, uu5 uu5Var, int i) {
        u6d u6dVar2;
        uu5 uu5Var2;
        u6d u6dVar3;
        et5Var.getClass();
        uu5Var.k0(155783321);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i | 16;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                uu5Var2 = uu5Var;
                u6dVar3 = (u6d) d26.R(r1d.a(u6d.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var.b0();
                u6dVar3 = u6dVar;
                uu5Var2 = uu5Var;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(u6dVar3.d, uu5Var2);
            do7 do7VarA = fo7.a(0, 3, uu5Var2);
            boolean zBooleanValue = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
            pr9 pr9Var = pr9.q;
            u6dVar2 = u6dVar3;
            m26.b(n86.q(uu5Var2), do7VarA, ul8.N(1245607947, new ob(u6dVar3, zBooleanValue, zBooleanValue ? leg.J0(pr9Var, 8.0f, 0.0f, 0.0f, 0.0f, 14) : pr9Var, et5Var, e4aVarB), uu5Var2), v76.w(ttf.d(pr9Var, 1.0f), ((pl8) uu5Var2.k(sl8.a)).a.n, qt.e), ul8.N(-1660113115, new vb((byte) 11, e4aVarB, (Object) do7VarA, (Object) u6dVar2), uu5Var2), uu5Var2, 24960);
        } else {
            uu5Var.b0();
            u6dVar2 = u6dVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(et5Var, u6dVar2, i, (byte) 17);
        }
    }

    public static final void I(int i, uu5 uu5Var, sr9 sr9Var, boolean z) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1896482626);
        int i2 = i | (uu5Var2.h(z) ? 4 : 2) | (uu5Var.g(sr9Var) ? 32 : 16);
        if (!uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var2.b0();
        } else if (z) {
            uu5Var2.i0(-2114016562);
            m26.d(ual.d0(R.string.reorder_detail_sections_title, uu5Var2), sr9Var, t5h.a(((pl8) uu5Var2.k(sl8.a)).b.g, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), null, uu5Var2, i2 & 112, 8);
            uu5Var2.r(false);
        } else {
            uu5Var2.i0(-2113757309);
            r4h.b(ual.d0(R.string.reorder_detail_sections_title, uu5Var2), sr9Var, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.g, uu5Var, (i2 & 112) | 1572864, 0, 131004);
            uu5Var2 = uu5Var;
            uu5Var2.r(false);
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gu(z, sr9Var, i, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0171  */
    /* JADX WARN: Code duplicated, block: B:107:0x017e  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:88:0x0113  */
    /* JADX WARN: Code duplicated, block: B:90:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0119  */
    /* JADX WARN: Code duplicated, block: B:96:0x012f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0137  */
    public static final void J(final jw6 jw6Var, final String str, final et5 et5Var, sr9 sr9Var, long j, int i, String str2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        long j2;
        int i5;
        int i6;
        int i7;
        int i8;
        String str3;
        int i9;
        int i10;
        boolean z;
        final long j3;
        final int i11;
        final sr9 sr9Var3;
        final String str4;
        f0d f0dVarW;
        sr9 sr9Var4;
        long j4;
        int i12;
        sr9 sr9Var5;
        boolean z2;
        Object objT;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(1123689480);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(jw6Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        int i13 = i3 & 8;
        if (i13 == 0) {
            if ((i2 & 3072) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    j2 = j;
                    int i14 = uu5Var.f(j2) ? 16384 : 8192;
                    i4 |= i14;
                } else {
                    j2 = j;
                }
                i4 |= i14;
            } else {
                j2 = j;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    i6 = i;
                    if (uu5Var.e(i6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i4 |= i7;
                }
                i8 = i3 & 64;
                if (i8 != 0) {
                    if ((i2 & 1572864) == 0) {
                        str3 = str2;
                        if (uu5Var.g(str3)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i4 |= i9;
                    }
                    i10 = i4;
                    if ((i4 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (uu5Var.Y(i10 & 1, z)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0 || uu5Var.D()) {
                            if (i13 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if ((i3 & 16) != 0) {
                                j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                                i10 &= -57345;
                            } else {
                                j4 = j2;
                            }
                            if (i5 != 0) {
                                i6 = 0;
                            }
                            if (i8 != 0) {
                                str3 = null;
                            }
                            j2 = j4;
                            i12 = i6;
                            sr9Var5 = sr9Var4;
                        } else {
                            uu5Var.b0();
                            if ((i3 & 16) != 0) {
                                int i15 = i10 & (-57345);
                                int i16 = i6;
                                sr9Var5 = sr9Var2;
                                i12 = i16;
                                i10 = i15;
                            } else {
                                int i17 = i6;
                                sr9Var5 = sr9Var2;
                                i12 = i17;
                            }
                        }
                        uu5Var.s();
                        sr9 sr9VarP = ttf.p(sr9Var5, 40.0f);
                        z2 = (i10 & 3670016) == 1048576;
                        objT = uu5Var.T();
                        if (z2 || objT == a13.a) {
                            objT = new bj9(str3, (byte) 9);
                            uu5Var.t0(objT);
                        }
                        ick.g(et5Var, a8e.b(sr9VarP, false, (gt5) objT), false, null, null, null, ul8.N(217600934, new dr3(i12, j2, jw6Var, str), uu5Var), uu5Var, ((i10 >> 6) & 14) | 1572864, 60);
                        sr9Var3 = sr9Var5;
                        j3 = j2;
                        i11 = i12;
                    } else {
                        uu5Var.b0();
                        j3 = j2;
                        i11 = i6;
                        sr9Var3 = sr9Var2;
                    }
                    str4 = str3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: m3c
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                aab.J(jw6Var, str, et5Var, sr9Var3, j3, i11, str4, (uu5) obj, nal.K(i2 | 1), i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                str3 = str2;
                i10 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i10 & 1, z)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if ((i3 & 16) != 0) {
                            j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                            i10 &= -57345;
                        } else {
                            j4 = j2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        j2 = j4;
                        i12 = i6;
                        sr9Var5 = sr9Var4;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if ((i3 & 16) != 0) {
                            j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                            i10 &= -57345;
                        } else {
                            j4 = j2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        j2 = j4;
                        i12 = i6;
                        sr9Var5 = sr9Var4;
                    }
                    uu5Var.s();
                    sr9 sr9VarP2 = ttf.p(sr9Var5, 40.0f);
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objT = uu5Var.T();
                    if (z2) {
                        objT = new bj9(str3, (byte) 9);
                        uu5Var.t0(objT);
                    } else {
                        objT = new bj9(str3, (byte) 9);
                        uu5Var.t0(objT);
                    }
                    ick.g(et5Var, a8e.b(sr9VarP2, false, (gt5) objT), false, null, null, null, ul8.N(217600934, new dr3(i12, j2, jw6Var, str), uu5Var), uu5Var, ((i10 >> 6) & 14) | 1572864, 60);
                    sr9Var3 = sr9Var5;
                    j3 = j2;
                    i11 = i12;
                } else {
                    uu5Var.b0();
                    j3 = j2;
                    i11 = i6;
                    sr9Var3 = sr9Var2;
                }
                str4 = str3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: m3c
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            aab.J(jw6Var, str, et5Var, sr9Var3, j3, i11, str4, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            i6 = i;
            i8 = i3 & 64;
            if (i8 != 0) {
                if ((i2 & 1572864) == 0) {
                    str3 = str2;
                    if (uu5Var.g(str3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                }
                i10 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i10 & 1, z)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if ((i3 & 16) != 0) {
                            j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                            i10 &= -57345;
                        } else {
                            j4 = j2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        j2 = j4;
                        i12 = i6;
                        sr9Var5 = sr9Var4;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if ((i3 & 16) != 0) {
                            j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                            i10 &= -57345;
                        } else {
                            j4 = j2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        j2 = j4;
                        i12 = i6;
                        sr9Var5 = sr9Var4;
                    }
                    uu5Var.s();
                    sr9 sr9VarP3 = ttf.p(sr9Var5, 40.0f);
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objT = uu5Var.T();
                    if (z2) {
                        objT = new bj9(str3, (byte) 9);
                        uu5Var.t0(objT);
                    } else {
                        objT = new bj9(str3, (byte) 9);
                        uu5Var.t0(objT);
                    }
                    ick.g(et5Var, a8e.b(sr9VarP3, false, (gt5) objT), false, null, null, null, ul8.N(217600934, new dr3(i12, j2, jw6Var, str), uu5Var), uu5Var, ((i10 >> 6) & 14) | 1572864, 60);
                    sr9Var3 = sr9Var5;
                    j3 = j2;
                    i11 = i12;
                } else {
                    uu5Var.b0();
                    j3 = j2;
                    i11 = i6;
                    sr9Var3 = sr9Var2;
                }
                str4 = str3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: m3c
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            aab.J(jw6Var, str, et5Var, sr9Var3, j3, i11, str4, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            str3 = str2;
            i10 = i4;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i10 & 1, z)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 16) != 0) {
                        j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                        i10 &= -57345;
                    } else {
                        j4 = j2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    j2 = j4;
                    i12 = i6;
                    sr9Var5 = sr9Var4;
                } else {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 16) != 0) {
                        j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                        i10 &= -57345;
                    } else {
                        j4 = j2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    j2 = j4;
                    i12 = i6;
                    sr9Var5 = sr9Var4;
                }
                uu5Var.s();
                sr9 sr9VarP4 = ttf.p(sr9Var5, 40.0f);
                if ((i10 & 3670016) == 1048576) {
                }
                objT = uu5Var.T();
                if (z2) {
                    objT = new bj9(str3, (byte) 9);
                    uu5Var.t0(objT);
                } else {
                    objT = new bj9(str3, (byte) 9);
                    uu5Var.t0(objT);
                }
                ick.g(et5Var, a8e.b(sr9VarP4, false, (gt5) objT), false, null, null, null, ul8.N(217600934, new dr3(i12, j2, jw6Var, str), uu5Var), uu5Var, ((i10 >> 6) & 14) | 1572864, 60);
                sr9Var3 = sr9Var5;
                j3 = j2;
                i11 = i12;
            } else {
                uu5Var.b0();
                j3 = j2;
                i11 = i6;
                sr9Var3 = sr9Var2;
            }
            str4 = str3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: m3c
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        aab.J(jw6Var, str, et5Var, sr9Var3, j3, i11, str4, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 3072;
        sr9Var2 = sr9Var;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                j2 = j;
                if (uu5Var.f(j2)) {
                }
                i4 |= i14;
            } else {
                j2 = j;
            }
            i4 |= i14;
        } else {
            j2 = j;
        }
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                i6 = i;
                if (uu5Var.e(i6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            i8 = i3 & 64;
            if (i8 != 0) {
                if ((i2 & 1572864) == 0) {
                    str3 = str2;
                    if (uu5Var.g(str3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                }
                i10 = i4;
                if ((i4 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i10 & 1, z)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if ((i3 & 16) != 0) {
                            j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                            i10 &= -57345;
                        } else {
                            j4 = j2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        j2 = j4;
                        i12 = i6;
                        sr9Var5 = sr9Var4;
                    } else {
                        if (i13 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if ((i3 & 16) != 0) {
                            j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                            i10 &= -57345;
                        } else {
                            j4 = j2;
                        }
                        if (i5 != 0) {
                            i6 = 0;
                        }
                        if (i8 != 0) {
                            str3 = null;
                        }
                        j2 = j4;
                        i12 = i6;
                        sr9Var5 = sr9Var4;
                    }
                    uu5Var.s();
                    sr9 sr9VarP5 = ttf.p(sr9Var5, 40.0f);
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objT = uu5Var.T();
                    if (z2) {
                        objT = new bj9(str3, (byte) 9);
                        uu5Var.t0(objT);
                    } else {
                        objT = new bj9(str3, (byte) 9);
                        uu5Var.t0(objT);
                    }
                    ick.g(et5Var, a8e.b(sr9VarP5, false, (gt5) objT), false, null, null, null, ul8.N(217600934, new dr3(i12, j2, jw6Var, str), uu5Var), uu5Var, ((i10 >> 6) & 14) | 1572864, 60);
                    sr9Var3 = sr9Var5;
                    j3 = j2;
                    i11 = i12;
                } else {
                    uu5Var.b0();
                    j3 = j2;
                    i11 = i6;
                    sr9Var3 = sr9Var2;
                }
                str4 = str3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: m3c
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            aab.J(jw6Var, str, et5Var, sr9Var3, j3, i11, str4, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            str3 = str2;
            i10 = i4;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i10 & 1, z)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 16) != 0) {
                        j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                        i10 &= -57345;
                    } else {
                        j4 = j2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    j2 = j4;
                    i12 = i6;
                    sr9Var5 = sr9Var4;
                } else {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 16) != 0) {
                        j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                        i10 &= -57345;
                    } else {
                        j4 = j2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    j2 = j4;
                    i12 = i6;
                    sr9Var5 = sr9Var4;
                }
                uu5Var.s();
                sr9 sr9VarP6 = ttf.p(sr9Var5, 40.0f);
                if ((i10 & 3670016) == 1048576) {
                }
                objT = uu5Var.T();
                if (z2) {
                    objT = new bj9(str3, (byte) 9);
                    uu5Var.t0(objT);
                } else {
                    objT = new bj9(str3, (byte) 9);
                    uu5Var.t0(objT);
                }
                ick.g(et5Var, a8e.b(sr9VarP6, false, (gt5) objT), false, null, null, null, ul8.N(217600934, new dr3(i12, j2, jw6Var, str), uu5Var), uu5Var, ((i10 >> 6) & 14) | 1572864, 60);
                sr9Var3 = sr9Var5;
                j3 = j2;
                i11 = i12;
            } else {
                uu5Var.b0();
                j3 = j2;
                i11 = i6;
                sr9Var3 = sr9Var2;
            }
            str4 = str3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: m3c
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        aab.J(jw6Var, str, et5Var, sr9Var3, j3, i11, str4, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 196608;
        i6 = i;
        i8 = i3 & 64;
        if (i8 != 0) {
            if ((i2 & 1572864) == 0) {
                str3 = str2;
                if (uu5Var.g(str3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            i10 = i4;
            if ((i4 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i10 & 1, z)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 16) != 0) {
                        j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                        i10 &= -57345;
                    } else {
                        j4 = j2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    j2 = j4;
                    i12 = i6;
                    sr9Var5 = sr9Var4;
                } else {
                    if (i13 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 16) != 0) {
                        j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                        i10 &= -57345;
                    } else {
                        j4 = j2;
                    }
                    if (i5 != 0) {
                        i6 = 0;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    }
                    j2 = j4;
                    i12 = i6;
                    sr9Var5 = sr9Var4;
                }
                uu5Var.s();
                sr9 sr9VarP7 = ttf.p(sr9Var5, 40.0f);
                if ((i10 & 3670016) == 1048576) {
                }
                objT = uu5Var.T();
                if (z2) {
                    objT = new bj9(str3, (byte) 9);
                    uu5Var.t0(objT);
                } else {
                    objT = new bj9(str3, (byte) 9);
                    uu5Var.t0(objT);
                }
                ick.g(et5Var, a8e.b(sr9VarP7, false, (gt5) objT), false, null, null, null, ul8.N(217600934, new dr3(i12, j2, jw6Var, str), uu5Var), uu5Var, ((i10 >> 6) & 14) | 1572864, 60);
                sr9Var3 = sr9Var5;
                j3 = j2;
                i11 = i12;
            } else {
                uu5Var.b0();
                j3 = j2;
                i11 = i6;
                sr9Var3 = sr9Var2;
            }
            str4 = str3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: m3c
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        aab.J(jw6Var, str, et5Var, sr9Var3, j3, i11, str4, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        str3 = str2;
        i10 = i4;
        if ((i4 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i10 & 1, z)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i13 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i3 & 16) != 0) {
                    j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                    i10 &= -57345;
                } else {
                    j4 = j2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if (i8 != 0) {
                    str3 = null;
                }
                j2 = j4;
                i12 = i6;
                sr9Var5 = sr9Var4;
            } else {
                if (i13 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i3 & 16) != 0) {
                    j4 = ((pl8) uu5Var.k(sl8.a)).a.s;
                    i10 &= -57345;
                } else {
                    j4 = j2;
                }
                if (i5 != 0) {
                    i6 = 0;
                }
                if (i8 != 0) {
                    str3 = null;
                }
                j2 = j4;
                i12 = i6;
                sr9Var5 = sr9Var4;
            }
            uu5Var.s();
            sr9 sr9VarP8 = ttf.p(sr9Var5, 40.0f);
            if ((i10 & 3670016) == 1048576) {
            }
            objT = uu5Var.T();
            if (z2) {
                objT = new bj9(str3, (byte) 9);
                uu5Var.t0(objT);
            } else {
                objT = new bj9(str3, (byte) 9);
                uu5Var.t0(objT);
            }
            ick.g(et5Var, a8e.b(sr9VarP8, false, (gt5) objT), false, null, null, null, ul8.N(217600934, new dr3(i12, j2, jw6Var, str), uu5Var), uu5Var, ((i10 >> 6) & 14) | 1572864, 60);
            sr9Var3 = sr9Var5;
            j3 = j2;
            i11 = i12;
        } else {
            uu5Var.b0();
            j3 = j2;
            i11 = i6;
            sr9Var3 = sr9Var2;
        }
        str4 = str3;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: m3c
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    aab.J(jw6Var, str, et5Var, sr9Var3, j3, i11, str4, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    public static final void K(String str, String str2, et5 et5Var, uu5 uu5Var, int i) {
        Object obj;
        et5Var.getClass();
        uu5Var.k0(1991000542);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            wzi wziVarA = zl9.a(uu5Var);
            xld xldVar = (xld) d26.R(r1d.a(xld.class), wziVarA, str2, new qld((gc0) uu5Var.k(zl9.a), str, b2), wziVarA instanceof q76 ? ((q76) wziVarA).c() : ug3.b, uu5Var);
            e4a e4aVarB = zsk.B(xldVar.g, uu5Var);
            omd omdVar = ((rld) e4aVarB.getValue()).c;
            boolean z = ((rld) e4aVarB.getValue()).i == ym4.t;
            int i3 = (uu5Var.g(e4aVarB) ? 1 : 0) | ((i2 & 896) == 256 ? (byte) 1 : (byte) 0);
            Object objT = uu5Var.T();
            if (i3 == 0) {
                obj = objT;
                if (objT == a13.a) {
                    Object pa0Var = new pa0(et5Var, e4aVarB, (byte) 23);
                    uu5Var.t0(pa0Var);
                    obj = pa0Var;
                }
            } else {
                Object pa0Var2 = new pa0(et5Var, e4aVarB, (byte) 23);
                uu5Var.t0(pa0Var2);
                obj = pa0Var2;
            }
            in4.f((et5) obj, ul8.N(437674296, new jja(xldVar, e4aVarB, (byte) 22), uu5Var), ul8.N(610088377, new hed(xldVar, et5Var, e4aVarB), uu5Var), null, null, ul8.N(-792126772, new w52((Object) xldVar, (Object) omdVar, z, (Object) e4aVarB, (byte) 5), uu5Var), uu5Var, 197040, 24);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kja(str, str2, et5Var, i, (byte) 1);
        }
    }

    public static final void L(String str, sr9 sr9Var, et5 et5Var, et5 et5Var2, long j, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        sr9 sr9Var3;
        uu5Var.k0(-2078815310);
        byte b2 = 4;
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | 48 | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.f(j) ? 16384 : 8192);
        byte b3 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var.d0();
            int i3 = i & 1;
            sr9 sr9VarB = pr9.q;
            if (i3 == 0 || uu5Var.D()) {
                sr9Var3 = sr9VarB;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            if (j != 16) {
                uu5Var.i0(-853219337);
                jy1 jy1Var = a13.a;
                if (et5Var != null) {
                    uu5Var.i0(-853120974);
                    int i4 = i2 & 896;
                    boolean z = i4 == 256;
                    Object objT = uu5Var.T();
                    if (z || objT == jy1Var) {
                        objT = new aa(et5Var, b2);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarB2 = rjg.b(sr9VarB, et5Var, (PointerInputEventHandler) objT);
                    boolean z2 = ((i2 & 14) == 4) | (i4 == 256);
                    Object objT2 = uu5Var.T();
                    if (z2 || objT2 == jy1Var) {
                        objT2 = new qb((byte) 5, et5Var, str);
                        uu5Var.t0(objT2);
                    }
                    sr9VarB = a8e.b(sr9VarB2, true, (gt5) objT2);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-852623672);
                    uu5Var.r(false);
                }
                sr9 sr9VarK = ttf.d(sr9Var3, 1.0f).K(sr9VarB);
                boolean z3 = ((((57344 & i2) ^ 24576) > 16384 && uu5Var.f(j)) || (i2 & 24576) == 16384) | ((i2 & 7168) == 2048);
                Object objT3 = uu5Var.T();
                if (z3 || objT3 == jy1Var) {
                    objT3 = new lf2(j, et5Var2, b3);
                    uu5Var.t0(objT3);
                }
                bn1.a(sr9VarK, (gt5) objT3, uu5Var, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-852426512);
                uu5Var.r(false);
            }
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new y10(str, sr9Var2, et5Var, et5Var2, j, i);
        }
    }

    public static final void M(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        et5Var.getClass();
        uu5Var.k0(-195264910);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            sr9Var2 = pr9.q;
            J(q7b.Q(), ual.d0(R.string.search, uu5Var), et5Var, sr9Var2, 0L, 0, null, uu5Var, (i3 << 6) & 8064, 112);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oj3(et5Var, sr9Var2, i, b2);
        }
    }

    public static final void N(final String str, final jw6 jw6Var, final et5 et5Var, final sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, final int i, final int i2) {
        cz2 cz2Var2;
        int i3;
        final cz2 cz2Var3;
        byte b2;
        str.getClass();
        jw6Var.getClass();
        et5Var.getClass();
        uu5Var.k0(23121171);
        int i4 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(jw6Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 = i4 | 24576;
            cz2Var2 = cz2Var;
        } else {
            cz2Var2 = cz2Var;
            i3 = i4 | (uu5Var.i(cz2Var2) ? 16384 : 8192);
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            cz2 cz2Var4 = i5 != 0 ? null : cz2Var2;
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            sr9 sr9VarH0 = leg.H0(ttf.h(sr9Var, 56.0f), 4.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            m26.g((i3 >> 6) & 14, 6, et5Var, uu5Var, null, null);
            cz2 cz2VarN = ul8.N(-2007236773, new hk0(jw6Var, str, (byte) 3), uu5Var);
            sr9 sr9VarJ0 = leg.J0(new xj7(1.0f, true), zBooleanValue ? 12.0f : 4.0f, 0.0f, 0.0f, 0.0f, 14);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            if (zBooleanValue) {
                uu5Var.i0(-1206815503);
                b2 = 3;
                m26.c(null, null, cz2VarN, uu5Var, 384, 3);
            } else {
                b2 = 3;
                bvc.r(uu5Var, -1206814057, 6, cz2VarN, uu5Var);
            }
            uu5Var.r(false);
            uu5Var.r(true);
            if (cz2Var4 != null) {
                uu5Var.i0(-1108107852);
                sr9 sr9VarJ1 = pr9.q;
                if (zBooleanValue) {
                    sr9VarJ1 = leg.J0(sr9VarJ1, 0.0f, 0.0f, m26.e, 0.0f, 11);
                }
                m26.f(sr9VarJ1, ul8.N(61002114, new xua(cz2Var4, b2), uu5Var), uu5Var, 48, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1107985805);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            cz2Var3 = cz2Var4;
        } else {
            uu5Var.b0();
            cz2Var3 = cz2Var2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, jw6Var, et5Var, sr9Var, cz2Var3, i, i2) { // from class: f1e
                public final /* synthetic */ String q;
                public final /* synthetic */ jw6 t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ sr9 v;
                public final /* synthetic */ cz2 w;
                public final /* synthetic */ byte x;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.x = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    aab.N(this.q, this.t, this.u, this.v, this.w, (uu5) obj, iK, this.x);
                    return woi.a;
                }
            };
        }
    }

    public static final void O(String str, Boolean bool, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(-448466037);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(bool) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            sr9 sr9Var3 = i4 != 0 ? pr9.q : sr9Var;
            uu5Var.i0(1391690796);
            String strD0 = ual.d0(bool.booleanValue() ? R.string.ascending : R.string.descending, uu5Var);
            uu5Var.r(false);
            J(z6e.X(), ual.d0(R.string.sort_by, uu5Var), et5Var, sr9Var3, 0L, 0, strD0 != null ? lra.p(str, ", ", strD0) : str, uu5Var, i3 & 8064, 48);
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qw(str, bool, et5Var, sr9Var2, i, i2);
        }
    }

    public static final void P(String str, Boolean bool, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var2;
        sr9 sr9Var2;
        String strD0;
        pr9 pr9Var;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var2.k0(-1468863459);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(bool) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var2.i(et5Var2) ? 256 : 128;
        } else {
            et5Var2 = et5Var;
        }
        int i3 = i2 | 3072;
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            if (bool == null) {
                uu5Var2.i0(-1784360167);
                uu5Var2.r(false);
                strD0 = null;
            } else {
                uu5Var2.i0(-1784360166);
                strD0 = ual.d0(bool.booleanValue() ? R.string.ascending : R.string.descending, uu5Var2);
                uu5Var2.r(false);
            }
            String strD1 = ual.d0(R.string.sort_by, uu5Var2);
            String strP = strD0 != null ? lra.p(str, ", ", strD0) : str;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarM = m26.m(ttf.h(pr9Var2, 40.0f), et5Var2, false, false, uu5Var, 6);
            boolean zG = uu5Var.g(strD1) | uu5Var.g(strP);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new sq3(strD1, strP, (byte) 8);
                uu5Var.t0(objT);
            }
            sr9 sr9VarH0 = leg.H0(a8e.b(sr9VarM, false, (gt5) objT), 12.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            jw6 jw6VarX = z6e.X();
            sr9 sr9VarP = ttf.p(pr9Var2, 16.0f);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarX, null, sr9VarP, ((pl8) uu5Var.k(zk4Var)).a.q, uu5Var, 432, 0);
            ayc.k(uu5Var, ttf.t(pr9Var2, 6.0f));
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
            long j = ((pl8) uu5Var.k(zk4Var)).a.q;
            xj7 xj7Var = new xj7(1.0f, false);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new nwb((byte) 19);
                uu5Var.t0(objT2);
            }
            r4h.b(str, a8e.a(xj7Var, (gt5) objT2), j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, i3 & 14, 24960, 110584);
            uu5Var2 = uu5Var;
            if (bool != null) {
                pr9Var = pr9Var2;
                b3.r(4.0f, -598941086, uu5Var2, uu5Var2, pr9Var);
                rs6.a(bool.booleanValue() ? hoe.I() : k2g.E(), null, ttf.p(pr9Var, 14.0f), ((pl8) uu5Var2.k(zk4Var)).a.q, uu5Var2, 432, 0);
                uu5Var2.r(false);
            } else {
                pr9Var = pr9Var2;
                uu5Var2.i0(-598603775);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((Object) str, (Object) bool, et5Var, sr9Var2, i, (byte) 10);
        }
    }

    public static final void Q(omd omdVar, xld xldVar, uu5 uu5Var, int i) {
        uu5Var.k0(695855759);
        int i2 = (uu5Var.i(omdVar) ? 4 : 2) | i | (uu5Var.i(xldVar) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            in4.c(384, ul8.N(-1721150481, new mld(omdVar, xldVar, (byte) 6), uu5Var), uu5Var, null, ual.d0(R.string.smart_list_target, uu5Var));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mld(omdVar, xldVar, i);
        }
    }

    public static final void R(final ut5 ut5Var, final et5 et5Var, ut5 ut5Var2, uu5 uu5Var, final int i, final int i2) {
        int i3;
        final ut5 ut5Var3;
        f0d f0dVarW;
        ut5 ut5Var4;
        uu5Var.k0(1932756131);
        int i4 = (uu5Var.i(ut5Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (uu5Var.i(ut5Var2) ? 256 : 128);
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            ut5Var3 = i5 != 0 ? null : ut5Var2;
            if (ut5Var == null && ut5Var3 == null) {
                uu5Var.i0(406535155);
                M(et5Var, null, uu5Var, (i3 >> 3) & 14);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var4 = new ut5(ut5Var, et5Var, ut5Var3, i, i2, b2) { // from class: r3c
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ ut5 t;
                    public final /* synthetic */ et5 u;
                    public final /* synthetic */ ut5 v;
                    public final /* synthetic */ byte w;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.q = b2;
                        this.w = i2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                aab.R(this.t, this.u, this.v, (uu5) obj, iK, this.w);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                aab.R(this.t, this.u, this.v, (uu5) obj, iK2, this.w);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var.i0(406608191);
                uu5Var.r(false);
                m26.f(null, ul8.N(559513201, new qa0(ut5Var3, ut5Var, et5Var), uu5Var), uu5Var, 48, 1);
            }
            f0dVarW.d = ut5Var4;
        }
        uu5Var.b0();
        ut5Var3 = ut5Var2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var4 = new ut5(ut5Var, et5Var, ut5Var3, i, i2, b3) { // from class: r3c
                public final /* synthetic */ byte q;
                public final /* synthetic */ ut5 t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ ut5 v;
                public final /* synthetic */ byte w;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.q = b3;
                    this.w = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            aab.R(this.t, this.u, this.v, (uu5) obj, iK, this.w);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            aab.R(this.t, this.u, this.v, (uu5) obj, iK2, this.w);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var4;
        }
    }

    public static final int S(float f) {
        return (int) Math.ceil(f);
    }

    public static final float T(w04 w04Var) {
        return w04Var.y0(1.0f) + w04Var.y0(8.0f);
    }

    public static final int U(omb ombVar, float f, int i) {
        return zsk.u(ul8.R((f - T(ombVar)) / V(ombVar, i)), 0, i - 1);
    }

    public static final float V(omb ombVar, int i) {
        float fT = ((int) (((vjg) ombVar).Q >> 32)) - (T(ombVar) * 2.0f);
        if (fT < 1.0f) {
            fT = 1.0f;
        }
        return fT / (i - 1);
    }

    public static final int W(wt7 wt7Var, boolean z, boolean z2) {
        wt7Var.getClass();
        int iOrdinal = wt7Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.sort_title;
        }
        if (iOrdinal == 1) {
            if (z2) {
                return R.string.sort_updated_at;
            }
            return z ? R.string.sort_followed_at : R.string.sort_liked_at;
        }
        if (iOrdinal == 2) {
            return R.string.sort_updated_at;
        }
        if (iOrdinal == 3) {
            return R.string.sort_item_count;
        }
        qp3.c();
        return 0;
    }

    public static final int X(m9c m9cVar, th9 th9Var) {
        m9cVar.getClass();
        th9Var.getClass();
        if (m9cVar == m9c.v) {
            return th9Var == th9.q ? R.string.sort_release_date : R.string.sort_recently_aired;
        }
        switch (m9cVar.ordinal()) {
            case 0:
                return R.string.sort_title;
            case 1:
                return R.string.sort_top_rated;
            case 2:
                return R.string.sort_my_rating;
            case 3:
                return R.string.sort_newest;
            case 4:
                return R.string.sort_last_watched;
            case 5:
                return R.string.sort_recently_added;
            case 6:
                return R.string.sort_runtime;
            case 7:
                return R.string.sort_episodes_left;
            case 8:
                return R.string.sort_play_count;
            case 9:
                return R.string.sort_random;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final void Y(ph4 ph4Var, long j, long j2, boolean z) {
        ph4.X0(ph4Var, -4294967296L, ph4Var.y0(8.0f), j, 0.0f, null, 0, 120);
        ph4.X0(ph4Var, j2, ph4Var.y0(6.5f), j, 0.0f, null, 0, 120);
        float fY0 = ph4Var.y0(3.0f);
        float fY1 = ph4Var.y0(1.8f);
        ph4.x(ph4Var, -4294967296L, rma.h(j, ((long) Float.floatToRawIntBits(fY0)) << 32), rma.i(j, ((long) Float.floatToRawIntBits(fY0)) << 32), fY1, 1, null, 0.0f, 480);
        if (z) {
            ph4.x(ph4Var, -4294967296L, rma.h(j, ((long) Float.floatToRawIntBits(fY0)) & 4294967295L), rma.i(j, ((long) Float.floatToRawIntBits(fY0)) & 4294967295L), fY1, 1, null, 0.0f, 480);
        }
    }

    public static int Z(CharSequence charSequence, int i) {
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        i = -1;
        int i4 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt != ',') {
                if (cCharAt == '[') {
                    i2++;
                } else {
                    if (cCharAt != ']') {
                        if (cCharAt != '`') {
                            if (cCharAt == '{') {
                                i3++;
                            } else if (cCharAt == '}') {
                                i3--;
                                if (i3 >= 0) {
                                }
                            } else if (cCharAt != 8239 && cCharAt != 8287 && cCharAt != 12288) {
                                if (cCharAt == '.') {
                                    continue;
                                } else if (cCharAt != '/') {
                                    if (cCharAt != '>') {
                                        if (cCharAt == '?') {
                                            continue;
                                        } else if (cCharAt != 8232 && cCharAt != 8233) {
                                            switch (cCharAt) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case '\b':
                                                case '\t':
                                                case '\n':
                                                case 11:
                                                case '\f':
                                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                                case 14:
                                                case 15:
                                                case 16:
                                                case 17:
                                                case 18:
                                                case 19:
                                                case 20:
                                                case 21:
                                                case 22:
                                                case 23:
                                                case 24:
                                                case 25:
                                                case 26:
                                                case 27:
                                                case 28:
                                                case 29:
                                                case 30:
                                                case 31:
                                                case ' ':
                                                case '\"':
                                                    break;
                                                case '!':
                                                    continue;
                                                default:
                                                    switch (cCharAt) {
                                                        case '\'':
                                                            boolean z2 = !z;
                                                            if (z) {
                                                                i = i;
                                                            }
                                                            z = z2;
                                                            continue;
                                                        case '(':
                                                            i4++;
                                                            continue;
                                                        case ')':
                                                            i4--;
                                                            if (i4 < 0) {
                                                            }
                                                            break;
                                                        default:
                                                            switch (cCharAt) {
                                                                case ':':
                                                                case ';':
                                                                    continue;
                                                                case '<':
                                                                    break;
                                                                default:
                                                                    switch (cCharAt) {
                                                                        case 127:
                                                                        case 128:
                                                                        case 129:
                                                                        case 130:
                                                                        case 131:
                                                                        case 132:
                                                                        case 133:
                                                                        case 134:
                                                                        case 135:
                                                                        case 136:
                                                                        case 137:
                                                                        case 138:
                                                                        case 139:
                                                                        case 140:
                                                                        case 141:
                                                                        case 142:
                                                                        case 143:
                                                                        case 144:
                                                                        case 145:
                                                                        case 146:
                                                                        case 147:
                                                                        case 148:
                                                                        case 149:
                                                                        case 150:
                                                                        case 151:
                                                                        case 152:
                                                                        case 153:
                                                                        case 154:
                                                                        case 155:
                                                                        case 156:
                                                                        case 157:
                                                                        case 158:
                                                                        case 159:
                                                                        case 160:
                                                                            break;
                                                                        default:
                                                                            switch (cCharAt) {
                                                                                case 8192:
                                                                                case 8193:
                                                                                case 8194:
                                                                                case 8195:
                                                                                case 8196:
                                                                                case 8197:
                                                                                case 8198:
                                                                                case 8199:
                                                                                case 8200:
                                                                                case 8201:
                                                                                case 8202:
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }
                                } else if (i == i - 1) {
                                }
                            }
                        }
                        return i;
                    }
                    i2--;
                    if (i2 < 0) {
                        return i;
                    }
                }
            }
            i++;
        }
        return i;
    }

    public static final void a(lv1 lv1Var, boolean z, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        int i2;
        uu5Var.k0(1296066871);
        int i3 = (uu5Var.e(lv1Var.ordinal()) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | 3072;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            lv1Var.getClass();
            int iOrdinal = lv1Var.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.released;
            } else if (iOrdinal == 1) {
                i2 = R.string.upcoming;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                i2 = R.string.premieres;
            }
            pr9 pr9Var = pr9.q;
            as4.e(ual.d0(i2, uu5Var), z, et5Var, pr9Var, false, null, uu5Var, i3 & 8176, 48);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) lv1Var, z, (Object) et5Var, (Object) sr9Var2, i, (byte) 19);
        }
    }

    public static ltb a0(JSONObject jSONObject, boolean z) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("product_entitlement_mapping");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
            String string = jSONObject3.getString("product_identifier");
            String strJ0 = v7h.j0("base_plan_id", jSONObject3);
            JSONArray jSONArray = jSONObject3.getJSONArray("entitlements");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string2 = jSONArray.getString(i);
                string2.getClass();
                arrayList.add(string2);
            }
            string.getClass();
            linkedHashMap.put(next, new ktb(string, strJ0, arrayList));
        }
        return new ltb(linkedHashMap, null, z);
    }

    public static final void b(final lv1 lv1Var, final List list, final gt5 gt5Var, final String str, final boolean z, final et5 et5Var, final gt5 gt5Var2, final et5 et5Var2, final sr9 sr9Var, final cz2 cz2Var, et5 et5Var3, boolean z2, uu5 uu5Var, final int i, final int i2, final int i3) {
        et5 et5Var4;
        int i4;
        boolean z3;
        int i5;
        final boolean z4;
        final et5 et5Var5;
        final et5 et5Var6;
        boolean z5;
        lv1Var.getClass();
        list.getClass();
        gt5Var.getClass();
        str.getClass();
        et5Var.getClass();
        gt5Var2.getClass();
        et5Var2.getClass();
        uu5Var.k0(897198089);
        int i6 = i | (uu5Var.e(lv1Var.ordinal()) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024) | (uu5Var.h(z) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536) | (uu5Var.i(gt5Var2) ? 1048576 : 524288) | (uu5Var.i(et5Var2) ? 8388608 : 4194304);
        int i7 = i3 & 1024;
        if (i7 != 0) {
            et5Var4 = et5Var3;
            i4 = 6;
        } else {
            et5Var4 = et5Var3;
            if ((i2 & 6) == 0) {
                i4 = i2 | (uu5Var.i(et5Var4) ? 4 : 2);
            } else {
                i4 = i2;
            }
        }
        int i8 = i3 & 2048;
        if (i8 != 0) {
            i5 = i4 | 48;
            z3 = z2;
        } else {
            z3 = z2;
            i5 = i4 | (uu5Var.h(z3) ? 32 : 16);
        }
        if (uu5Var.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            ja3 ja3Var = null;
            if (i7 != 0) {
                z5 = false;
                et5Var6 = null;
            } else {
                et5Var6 = et5Var4;
                z5 = false;
            }
            final boolean z6 = i8 != 0 ? z5 : z3;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var);
            }
            final ck5 ck5Var = (ck5) objT;
            final e1g e1gVar = (e1g) uu5Var.k(x13.m);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z7 = (57344 & i6) == 16384;
            Object objT2 = uu5Var.T();
            if (z7 || objT2 == jy1Var) {
                objT2 = new o12(z, ck5Var, ja3Var, (byte) 4);
                uu5Var.t0(objT2);
            }
            int i9 = (i6 >> 12) & 14;
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(sr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new nwb((byte) 16);
                uu5Var.t0(objT3);
            }
            rn3.b(boolValueOf2, sr9VarF, (gt5) objT3, null, "calendarSearchTransition", null, ul8.N(-1037380606, new wt5() { // from class: n3c
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    cz2 cz2VarN;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((m00) obj).getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= uu5Var2.h(zBooleanValue) ? 32 : 16;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                        pr9 pr9Var = pr9.q;
                        et5 et5Var7 = et5Var;
                        jy1 jy1Var2 = a13.a;
                        if (zBooleanValue) {
                            uu5Var2.i0(1979090765);
                            e1g e1gVar2 = e1gVar;
                            boolean zG = uu5Var2.g(e1gVar2);
                            et5 et5Var8 = et5Var2;
                            boolean zG2 = zG | uu5Var2.g(et5Var8) | uu5Var2.g(et5Var7);
                            Object objT4 = uu5Var2.T();
                            if (zG2 || objT4 == jy1Var2) {
                                objT4 = new y4a(e1gVar2, et5Var8, et5Var7, (byte) 3);
                                uu5Var2.t0(objT4);
                            }
                            n7b.G(str, gt5Var2, (et5) objT4, ck5Var, ual.d0(R.string.search_titles_placeholder, uu5Var2), 40.0f, ttf.f(pr9Var, 1.0f), uu5Var2, 1772544);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(1979712811);
                            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                            qg1 qg1Var = xe8.E;
                            xhd xhdVarA2 = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF2);
                            u03.d.getClass();
                            uu5Var2.m0();
                            boolean z8 = uu5Var2.T;
                            za7 za7Var = ci7.l0;
                            if (z8) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            e00 e00Var = akd.y;
                            tl8.P(e00Var, uu5Var2, xhdVarA2);
                            e00 e00Var2 = akd.x;
                            tl8.P(e00Var2, uu5Var2, scbVarM2);
                            Integer numValueOf = Integer.valueOf(iHashCode2);
                            e00 e00Var3 = akd.z;
                            tl8.P(e00Var3, uu5Var2, numValueOf);
                            tl8.K(uu5Var2);
                            e00 e00Var4 = akd.w;
                            sr9 sr9VarJ0 = leg.J0(zr4.F(bvc.h(uu5Var2, sr9VarF1, e00Var4, 1.0f, true), uu5Var2), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                            xhd xhdVarA3 = uhd.a(new ee0(12.0f, true, new ds()), qg1Var, uu5Var2, 54);
                            int iHashCode3 = Long.hashCode(uu5Var2.U);
                            scb scbVarM3 = uu5Var2.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarJ0);
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var, uu5Var2, xhdVarA3);
                            tl8.P(e00Var2, uu5Var2, scbVarM3);
                            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                            Iterator itP = b3.p(uu5Var2, sr9VarF3, e00Var4, -167885944, list);
                            while (itP.hasNext()) {
                                lv1 lv1Var2 = (lv1) itP.next();
                                boolean z9 = lv1Var2 == lv1Var;
                                gt5 gt5Var3 = gt5Var;
                                boolean zG3 = uu5Var2.g(gt5Var3) | uu5Var2.e(lv1Var2.ordinal());
                                Object objT5 = uu5Var2.T();
                                if (zG3 || objT5 == jy1Var2) {
                                    objT5 = new ly9(gt5Var3, lv1Var2, (byte) 25);
                                    uu5Var2.t0(objT5);
                                }
                                et5 et5Var9 = (et5) objT5;
                                uu5 uu5Var3 = uu5Var2;
                                aab.a(lv1Var2, z9, et5Var9, null, uu5Var3, 0);
                                uu5Var2 = uu5Var3;
                            }
                            uu5Var2.r(false);
                            uu5Var2.r(true);
                            et5 et5Var10 = et5Var6;
                            if (et5Var10 == null) {
                                uu5Var2.i0(-455605444);
                                uu5Var2.r(false);
                                cz2VarN = null;
                            } else {
                                uu5Var2.i0(-455537275);
                                cz2VarN = ul8.N(721516346, new o21((byte) 8, et5Var10, z6), uu5Var2);
                                uu5Var2.r(false);
                            }
                            aab.R(cz2Var, et5Var7, cz2VarN, uu5Var2, 0, 0);
                            uu5Var2.r(true);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, i9 | 1597872, 40);
            uu5Var.r(true);
            et5Var5 = et5Var6;
            z4 = z6;
        } else {
            uu5Var.b0();
            z4 = z3;
            et5Var5 = et5Var4;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(list, gt5Var, str, z, et5Var, gt5Var2, et5Var2, sr9Var, cz2Var, et5Var5, z4, i, i2, i3) { // from class: o3c
                public final /* synthetic */ sr9 A;
                public final /* synthetic */ cz2 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ byte E;
                public final /* synthetic */ short F;
                public final /* synthetic */ List t;
                public final /* synthetic */ gt5 u;
                public final /* synthetic */ String v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ gt5 y;
                public final /* synthetic */ et5 z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.E = i2;
                    this.F = i3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(905969665);
                    int iK2 = nal.K(this.E);
                    aab.b(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, (uu5) obj, iK, iK2, this.F);
                    return woi.a;
                }
            };
        }
    }

    public static rvb b0(n0a n0aVar) {
        return new rvb(n0aVar.b, n0aVar.f, n0aVar.g, null, null, null, n0aVar.o, n0aVar.p, n0aVar.c, n0aVar.d, null, false, false, false, n0aVar.q, null, 46096);
    }

    public static final void c(evc evcVar, Integer num, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        evc evcVar2;
        boolean z;
        pr9 pr9Var = pr9.q;
        uu5Var.k0(-927468465);
        int i2 = i | (uu5Var.g(evcVar) ? 4 : 2) | (uu5Var.g(num) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            gvc gvcVar = num != null ? (gvc) ql2.N0(num.intValue(), evcVar.a) : null;
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                hu huVar = hu.a;
                objT = NumberFormat.getIntegerInstance(hu.b);
                uu5Var.t0(objT);
            }
            NumberFormat numberFormat = (NumberFormat) objT;
            sr9 sr9VarJ = ttf.j(sr9Var, 18.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ);
            u03.d.getClass();
            za7 za7Var = ci7.l0;
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            if (gvcVar != null) {
                uu5Var.i0(-233797290);
                StringBuilder sb = new StringBuilder();
                sb.append(ual.e0(R.string.chart_marker_label_generic, new Object[]{gvcVar.a, String.valueOf(((double) ul8.Q(gvcVar.b * 10.0d)) / 10.0d)}, uu5Var));
                Integer num2 = gvcVar.c;
                if (num2 != null) {
                    Integer num3 = num2.intValue() > 0 ? num2 : null;
                    if (num3 != null) {
                        int iIntValue = num3.intValue();
                        sb.append(" (");
                        sb.append(numberFormat.format(iIntValue));
                        sb.append(")");
                    }
                }
                String string = sb.toString();
                zk4 zk4Var = sl8.a;
                r4h.b(string, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                Double d2 = gvcVar.d;
                if (d2 == null) {
                    uu5Var2.i0(-232984719);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-232984718);
                    double dDoubleValue = d2.doubleValue();
                    ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
                    r4h.b(ual.e0(R.string.chart_your_rating, new Object[]{x7g.i(dDoubleValue)}, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.j, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var2, 1572864, 0, 131002);
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
                z = true;
                evcVar2 = evcVar;
            } else {
                uu5Var2 = uu5Var;
                evcVar2 = evcVar;
                if (evcVar2.f) {
                    uu5Var2.i0(-232473435);
                    q(wl2.c(0.5f, akd.n(uu5Var2).s), false, uu5Var2, 48);
                    ayc.k(uu5Var2, ttf.t(pr9Var, 4.0f));
                    r4h.b(ual.d0(R.string.chart_legend_community, uu5Var2), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 0, 131066);
                    ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
                    q(wl2.c(0.75f, akd.n(uu5Var).j), true, uu5Var, 48);
                    ayc.k(uu5Var, ttf.t(pr9Var, 4.0f));
                    z = true;
                    r4h.b(ual.d0(R.string.chart_legend_you, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    z = true;
                    uu5Var2.i0(-231592849);
                    uu5Var2.r(false);
                }
            }
            uu5Var2.r(z);
        } else {
            uu5Var2 = uu5Var;
            evcVar2 = evcVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) evcVar2, (Object) num, (Object) sr9Var, i, (byte) 26);
        }
    }

    public static rvb c0(cze czeVar) {
        String str = czeVar.b;
        String str2 = czeVar.g;
        Integer num = czeVar.i;
        Integer num2 = czeVar.A;
        Double d2 = czeVar.B;
        Integer num3 = czeVar.c;
        String str3 = czeVar.d;
        Integer num4 = czeVar.r;
        return new rvb(str, str2, num, null, null, null, num2, d2, num3, str3, num4, true, czeVar.o, o7g.j0(num4, czeVar.E), czeVar.j, null, 32784);
    }

    public static final void d(int i, uu5 uu5Var, String str) {
        int i2;
        String str2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-962177453);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String strD0 = ual.d0(R.string.community_ratings, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, leg.H0(pr9Var, 0.0f, 8.0f, 1), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var, 1572912, 0, 131004);
            uu5Var2 = uu5Var;
            if (str != null) {
                uu5Var2.i0(-1511607532);
                r4h.b(str, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var2, i2 & 14, 0, 131066);
                str2 = str;
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                str2 = str;
                uu5Var2.i0(-1511414061);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            str2 = str;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ada(str2, i);
        }
    }

    public static final int d0(z78 z78Var) {
        z78Var.getClass();
        int iOrdinal = z78Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.sort_title;
        }
        if (iOrdinal == 1) {
            return R.string.sort_updated_at;
        }
        if (iOrdinal == 2) {
            return R.string.sort_created_at;
        }
        if (iOrdinal == 3) {
            return R.string.sort_item_count;
        }
        if (iOrdinal == 4) {
            return R.string.sort_watch_progress;
        }
        qp3.c();
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0112  */
    /* JADX WARN: Code duplicated, block: B:101:0x0115  */
    /* JADX WARN: Code duplicated, block: B:104:0x011d  */
    /* JADX WARN: Code duplicated, block: B:105:0x011f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0128  */
    /* JADX WARN: Code duplicated, block: B:109:0x012b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0134  */
    /* JADX WARN: Code duplicated, block: B:113:0x0137  */
    /* JADX WARN: Code duplicated, block: B:116:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x014f  */
    /* JADX WARN: Code duplicated, block: B:120:0x015a  */
    /* JADX WARN: Code duplicated, block: B:121:0x016c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0183 A[LOOP:6: B:122:0x017d->B:124:0x0183, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:133:0x0202  */
    /* JADX WARN: Code duplicated, block: B:135:0x0214 A[LOOP:8: B:134:0x0212->B:135:0x0214, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x024e A[LOOP:9: B:137:0x0248->B:139:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x026c  */
    /* JADX WARN: Code duplicated, block: B:145:0x028a A[LOOP:10: B:143:0x0284->B:145:0x028a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x02ad A[LOOP:11: B:147:0x02a7->B:149:0x02ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:153:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:156:0x02de  */
    /* JADX WARN: Code duplicated, block: B:159:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:165:0x031c  */
    /* JADX WARN: Code duplicated, block: B:172:0x034e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x0355  */
    /* JADX WARN: Code duplicated, block: B:176:0x035f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0366  */
    /* JADX WARN: Code duplicated, block: B:180:0x037b A[LOOP:2: B:178:0x0375->B:180:0x037b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x039a  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03be  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d3 A[LOOP:5: B:191:0x03cd->B:193:0x03d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:197:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:200:0x040a  */
    /* JADX WARN: Code duplicated, block: B:201:0x040f  */
    /* JADX WARN: Code duplicated, block: B:204:0x0423 A[LOOP:4: B:202:0x041d->B:204:0x0423, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x043c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0441  */
    /* JADX WARN: Code duplicated, block: B:211:0x0455  */
    /* JADX WARN: Code duplicated, block: B:214:0x0478  */
    /* JADX WARN: Code duplicated, block: B:215:0x047b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0484  */
    /* JADX WARN: Code duplicated, block: B:219:0x0487  */
    /* JADX WARN: Code duplicated, block: B:224:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:226:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:228:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:230:0x04d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:231:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:234:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:235:0x04eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:239:0x0508  */
    /* JADX WARN: Code duplicated, block: B:241:0x0518  */
    /* JADX WARN: Code duplicated, block: B:252:0x053b  */
    /* JADX WARN: Code duplicated, block: B:256:0x0549  */
    /* JADX WARN: Code duplicated, block: B:257:0x054c  */
    /* JADX WARN: Code duplicated, block: B:260:0x055e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:261:0x0560  */
    /* JADX WARN: Code duplicated, block: B:264:0x0579 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:265:0x057b  */
    /* JADX WARN: Code duplicated, block: B:267:0x0585  */
    /* JADX WARN: Code duplicated, block: B:270:0x0590 A[LOOP:0: B:268:0x058a->B:270:0x0590, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:273:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:275:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:279:0x05df  */
    /* JADX WARN: Code duplicated, block: B:280:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:283:0x0605  */
    /* JADX WARN: Code duplicated, block: B:285:0x0617  */
    /* JADX WARN: Code duplicated, block: B:288:0x0651  */
    /* JADX WARN: Code duplicated, block: B:291:0x0663  */
    /* JADX WARN: Code duplicated, block: B:295:0x052f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x0528 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x01fa A[EDGE_INSN: B:310:0x01fa->B:131:0x01fa BREAK  A[LOOP:7: B:126:0x01da->B:311:0x01da], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x031a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x0103  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:97:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x010e  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(final v2 v2Var, final String str, sr9 sr9Var, mx6 mx6Var, boolean z, boolean z2, k3b k3bVar, gt5 gt5Var, uu5 uu5Var, final int i, final int i2) {
        mx6<dvc> mx6Var2;
        int i3;
        boolean z3;
        int i4;
        int i5;
        int i6;
        int i7;
        k3b k3bVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z4;
        final sr9 sr9Var2;
        final boolean z5;
        final gt5 gt5Var2;
        final k3b k3bVar3;
        final boolean z6;
        final mx6 mx6Var3;
        f0d f0dVarW;
        sr9 sr9Var3;
        dvf dvfVar;
        boolean z7;
        k3b k3bVar4;
        gt5 gt5Var3;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objT;
        v2 v2Var2;
        ArrayList arrayList;
        int i13;
        Iterator<E> it;
        boolean z11;
        k3b k3bVar5;
        ArrayList arrayList2;
        Iterator it2;
        t47 t47Var;
        sr9 sr9Var4;
        List listM1;
        ArrayList arrayList3;
        Iterator it3;
        v2 v2VarK0;
        Iterator<E> it4;
        int i14;
        ArrayList arrayList4;
        int i15;
        int i16;
        Collection collection;
        ArrayList arrayList5;
        int size;
        int i17;
        Object obj;
        int i18;
        ArrayList arrayList6;
        int size2;
        int i19;
        ArrayList arrayList7;
        Iterator it5;
        Object next;
        mx6 mx6Var4;
        Collection collection2;
        boolean zG;
        Object objT2;
        ArrayList arrayList8;
        Iterator it6;
        ArrayList arrayList9;
        Iterator it7;
        Iterator it8;
        double dDoubleValue;
        gt5 gt5Var4;
        Double dValueOf;
        double dDoubleValue2;
        Iterator it9;
        double dDoubleValue3;
        Double dValueOf2;
        double dDoubleValue4;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        Double d7;
        evc evcVar;
        gt5 gt5Var5;
        k3b k3bVar6;
        boolean z12;
        boolean zG2;
        Object objT3;
        e4a e4aVar;
        boolean z13;
        k3b k3bVar7;
        Integer numValueOf;
        Iterator it10;
        int i20;
        Integer num;
        Integer num2;
        boolean z14;
        boolean zG3;
        Object objT4;
        byte b2;
        boolean zG4;
        Object objT5;
        Iterator it11;
        int i21;
        boolean z15;
        f0d f0dVarW2;
        v2Var.getClass();
        uu5Var.k0(-813347771);
        int i22 = (i & 6) == 0 ? (uu5Var.g(v2Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i22 |= uu5Var.g(str) ? 32 : 16;
        }
        int i23 = i2 & 4;
        if (i23 != 0) {
            i22 |= 384;
        } else if ((i & 384) == 0) {
            i22 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i24 = i2 & 8;
        if (i24 == 0) {
            if ((i & 3072) == 0) {
                mx6Var2 = mx6Var;
                i22 |= uu5Var.g(mx6Var2) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z;
                    if (uu5Var.h(z3)) {
                        i4 = 16384;
                    } else {
                        i4 = 8192;
                    }
                    i22 |= i4;
                }
                i5 = i2 & 32;
                if (i5 != 0) {
                    i22 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (uu5Var.h(z2)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i22 |= i6;
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                    i22 |= 1572864;
                    k3bVar2 = k3bVar;
                } else {
                    k3bVar2 = k3bVar;
                    if ((i & 1572864) == 0) {
                        if (uu5Var.g(k3bVar2)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i22 |= i8;
                    }
                }
                i9 = i2 & 128;
                i10 = i22;
                if (i9 != 0) {
                    i10 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (uu5Var.i(gt5Var)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i10 |= i11;
                }
                i12 = i10;
                if ((i12 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i12 & 1, z4)) {
                    if (i23 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    dvfVar = dvf.t;
                    if (i24 != 0) {
                        mx6Var2 = dvfVar;
                    } else {
                        mx6Var2 = mx6Var2;
                    }
                    if (i3 != 0) {
                        z3 = false;
                    }
                    if (i5 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if (i7 != 0) {
                        k3bVar4 = null;
                    } else {
                        k3bVar4 = k3bVar2;
                    }
                    if (i9 != 0) {
                        gt5Var3 = null;
                    } else {
                        gt5Var3 = gt5Var;
                    }
                    if ((i12 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if ((i12 & 7168) == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z8 | z9;
                    objT = uu5Var.T();
                    Object obj2 = a13.a;
                    if (!z10 || objT == obj2) {
                        v2Var2 = v2Var;
                        if (v2Var2.b() <= 150) {
                            i13 = i12;
                            collection = dvfVar;
                            sr9Var4 = sr9Var3;
                            z11 = z7;
                            k3bVar5 = k3bVar4;
                            objT = new k3b(v2Var, mx6Var2);
                        } else {
                            i13 = i12;
                            arrayList = new ArrayList(rl2.t0(v2Var, 10));
                            it = v2Var.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Double.valueOf(((gvc) it.next()).b));
                                k3bVar4 = k3bVar4;
                                z7 = z7;
                            }
                            z11 = z7;
                            k3bVar5 = k3bVar4;
                            Set setC1 = ql2.C1(h0(arrayList));
                            setC1.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.a1(arrayList)))));
                            setC1.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.W0(arrayList)))));
                            u47 u47VarE = bn1.E(v2Var);
                            arrayList2 = new ArrayList();
                            it2 = u47VarE.iterator();
                            while (true) {
                                t47Var = (t47) it2;
                                if (!t47Var.u) {
                                    break;
                                }
                                next = t47Var.next();
                                if (((gvc) v2Var.get(((Number) next).intValue())).d != null) {
                                    arrayList2.add(next);
                                }
                            }
                            if (arrayList2.size() > 150) {
                                arrayList6 = new ArrayList(rl2.t0(arrayList2, 10));
                                size2 = arrayList2.size();
                                i19 = 0;
                                while (i19 < size2) {
                                    Object obj3 = arrayList2.get(i19);
                                    i19++;
                                    sr9 sr9Var5 = sr9Var3;
                                    Double d8 = ((gvc) v2Var.get(((Number) obj3).intValue())).d;
                                    d8.getClass();
                                    arrayList6.add(d8);
                                    sr9Var3 = sr9Var5;
                                }
                                sr9Var4 = sr9Var3;
                                List listH0 = h0(arrayList6);
                                arrayList7 = new ArrayList(rl2.t0(listH0, 10));
                                it5 = listH0.iterator();
                                while (it5.hasNext()) {
                                    arrayList7.add(Integer.valueOf(((Number) arrayList2.get(((Number) it5.next()).intValue())).intValue()));
                                }
                                arrayList2 = arrayList7;
                            } else {
                                sr9Var4 = sr9Var3;
                            }
                            vl2.x0(setC1, arrayList2);
                            listM1 = ql2.m1(setC1);
                            arrayList3 = new ArrayList(rl2.t0(listM1, 10));
                            it3 = listM1.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add((gvc) v2Var.get(((Number) it3.next()).intValue()));
                            }
                            v2VarK0 = ayc.k0(arrayList3);
                            it4 = mx6Var2.iterator();
                            i14 = 0;
                            while (it4.hasNext()) {
                                i14 += ((dvc) it4.next()).b;
                            }
                            if (i14 != v2Var2.b()) {
                                objT = new k3b(v2VarK0, dvfVar);
                                collection = dvfVar;
                            } else {
                                arrayList4 = new ArrayList(rl2.t0(mx6Var2, 10));
                                i15 = 0;
                                i16 = 0;
                                for (dvc dvcVar : mx6Var2) {
                                    i15 += dvcVar.b;
                                    dvf dvfVar2 = dvfVar;
                                    i18 = 0;
                                    while (i16 < listM1.size() && ((Number) listM1.get(i16)).intValue() < i15) {
                                        i18++;
                                        i16++;
                                    }
                                    arrayList4.add(new dvc(dvcVar.a, i18));
                                    dvfVar = dvfVar2;
                                }
                                collection = dvfVar;
                                arrayList5 = new ArrayList();
                                size = arrayList4.size();
                                i17 = 0;
                                while (i17 < size) {
                                    obj = arrayList4.get(i17);
                                    i17++;
                                    if (((dvc) obj).b > 0) {
                                        arrayList5.add(obj);
                                    }
                                }
                                objT = new k3b(v2VarK0, ayc.k0(arrayList5));
                            }
                        }
                        uu5Var.t0(objT);
                    } else {
                        i13 = i12;
                        collection = dvfVar;
                        sr9Var4 = sr9Var3;
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                    }
                    k3b k3bVar8 = (k3b) objT;
                    mx6Var4 = (mx6) k3bVar8.q;
                    collection2 = (mx6) k3bVar8.t;
                    zG = uu5Var.g(mx6Var4);
                    objT2 = uu5Var.T();
                    if (!zG || objT2 == obj2) {
                        if (((k0) mx6Var4).b() < 2) {
                            objT2 = null;
                            mx6Var2 = mx6Var2;
                            gt5Var4 = gt5Var3;
                        } else {
                            arrayList8 = new ArrayList(rl2.t0(mx6Var4, 10));
                            it6 = mx6Var4.iterator();
                            while (it6.hasNext()) {
                                arrayList8.add(Double.valueOf(((gvc) it6.next()).b));
                            }
                            arrayList9 = new ArrayList();
                            it7 = mx6Var4.iterator();
                            while (it7.hasNext()) {
                                d7 = ((gvc) it7.next()).d;
                                if (d7 != null) {
                                    arrayList9.add(d7);
                                }
                            }
                            double dA1 = ql2.a1(arrayList8);
                            it8 = arrayList9.iterator();
                            if (it8.hasNext()) {
                                dDoubleValue = ((Number) it8.next()).doubleValue();
                                while (it8.hasNext()) {
                                    dDoubleValue = Math.min(dDoubleValue, ((Number) it8.next()).doubleValue());
                                    gt5Var3 = gt5Var3;
                                }
                                gt5Var4 = gt5Var3;
                                dValueOf = Double.valueOf(dDoubleValue);
                            } else {
                                gt5Var4 = gt5Var3;
                                dValueOf = null;
                            }
                            if (dValueOf != null) {
                                dDoubleValue2 = dValueOf.doubleValue();
                            } else {
                                dDoubleValue2 = Double.MAX_VALUE;
                            }
                            double dMin = Math.min(dA1, dDoubleValue2);
                            double dW0 = ql2.W0(arrayList8);
                            it9 = arrayList9.iterator();
                            if (it9.hasNext()) {
                                dDoubleValue3 = ((Number) it9.next()).doubleValue();
                                while (it9.hasNext()) {
                                    dDoubleValue3 = Math.max(dDoubleValue3, ((Number) it9.next()).doubleValue());
                                    it9 = it9;
                                }
                                dValueOf2 = Double.valueOf(dDoubleValue3);
                            } else {
                                dValueOf2 = null;
                            }
                            if (dValueOf2 != null) {
                                dDoubleValue4 = dValueOf2.doubleValue();
                            } else {
                                dDoubleValue4 = Double.MIN_VALUE;
                            }
                            double dMax = Math.max(dW0, dDoubleValue4);
                            d2 = (dMax - dMin) * 0.25d;
                            if (d2 < 0.4d) {
                                d2 = 0.4d;
                            }
                            int iIndexOf = arrayList8.indexOf(Double.valueOf(ql2.a1(arrayList8)));
                            int iIndexOf2 = arrayList8.indexOf(Double.valueOf(ql2.W0(arrayList8)));
                            d3 = dMin - d2;
                            if (d3 < 0.0d) {
                                d4 = 0.0d;
                            } else {
                                d4 = d3;
                            }
                            d5 = dMax + d2;
                            if (d5 > 10.0d) {
                                d6 = 10.0d;
                            } else {
                                d6 = d5;
                            }
                            objT2 = new evc(mx6Var4, iIndexOf, iIndexOf2, d4, d6, !arrayList9.isEmpty());
                        }
                        uu5Var.t0(objT2);
                    } else {
                        mx6Var2 = mx6Var2;
                        gt5Var4 = gt5Var3;
                    }
                    evcVar = (evc) objT2;
                    if (evcVar == null) {
                        f0dVarW2 = uu5Var.w();
                        if (f0dVarW2 != null) {
                            final byte b3 = 0;
                            final gt5 gt5Var6 = gt5Var4;
                            final k3b k3bVar9 = k3bVar5;
                            final mx6 mx6Var5 = mx6Var2;
                            final boolean z16 = z3;
                            final boolean z17 = z11;
                            final sr9 sr9Var6 = sr9Var4;
                            f0dVarW2.d = new ut5() { // from class: hvc
                                @Override // defpackage.ut5
                                public final Object p(Object obj4, Object obj5) {
                                    byte b4 = b3;
                                    woi woiVar = woi.a;
                                    int i25 = i;
                                    switch (b4) {
                                        case 0:
                                            ((Integer) obj5).getClass();
                                            int iK = nal.K(i25 | 1);
                                            aab.e(v2Var, str, sr9Var6, mx6Var5, z16, z17, k3bVar9, gt5Var6, (uu5) obj4, iK, i2);
                                            break;
                                        default:
                                            ((Integer) obj5).getClass();
                                            int iK2 = nal.K(i25 | 1);
                                            aab.e(v2Var, str, sr9Var6, mx6Var5, z16, z17, k3bVar9, gt5Var6, (uu5) obj4, iK2, i2);
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    gt5Var5 = gt5Var4;
                    k3bVar6 = k3bVar5;
                    z12 = z3;
                    sr9 sr9Var7 = sr9Var4;
                    zG2 = uu5Var.g(mx6Var4);
                    objT3 = uu5Var.T();
                    if (zG2 || objT3 == obj2) {
                        objT3 = tl8.B(null);
                        uu5Var.t0(objT3);
                    }
                    e4aVar = (e4a) objT3;
                    if (gt5Var5 == null) {
                        numValueOf = (Integer) e4aVar.getValue();
                        z13 = z12;
                        k3bVar7 = k3bVar6;
                    } else {
                        if (k3bVar6 != null) {
                            int iIntValue = ((Number) k3bVar6.q).intValue();
                            int iIntValue2 = ((Number) k3bVar6.t).intValue();
                            it10 = mx6Var4.iterator();
                            i20 = 0;
                            while (true) {
                                if (it10.hasNext()) {
                                    z13 = z12;
                                    k3bVar7 = k3bVar6;
                                    i20 = -1;
                                    break;
                                }
                                z13 = z12;
                                gvc gvcVar = (gvc) it10.next();
                                k3bVar7 = k3bVar6;
                                num = gvcVar.e;
                                if (num == null && num.intValue() == iIntValue && (num2 = gvcVar.f) != null && num2.intValue() == iIntValue2) {
                                    break;
                                }
                                i20++;
                                z12 = z13;
                                k3bVar6 = k3bVar7;
                            }
                            numValueOf = Integer.valueOf(i20);
                            if (i20 < 0) {
                            }
                        } else {
                            z13 = z12;
                            k3bVar7 = k3bVar6;
                        }
                        numValueOf = null;
                    }
                    if ((i13 & 29360128) == 8388608) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    zG3 = z14 | uu5Var.g(e4aVar) | uu5Var.g(mx6Var4);
                    objT4 = uu5Var.T();
                    b2 = 6;
                    if (zG3 || objT4 == obj2) {
                        objT4 = new qxb(gt5Var5, e4aVar, mx6Var4, b2);
                        uu5Var.t0(objT4);
                    }
                    gt5 gt5Var7 = (gt5) objT4;
                    zG4 = uu5Var.g(collection2) | uu5Var.g(mx6Var4);
                    objT5 = uu5Var.T();
                    if (zG4 || objT5 == obj2) {
                        if (((k0) collection2).b() >= 2) {
                            it11 = collection2.iterator();
                            i21 = 0;
                            while (it11.hasNext()) {
                                i21 += ((dvc) it11.next()).b;
                            }
                            if (i21 != ((k0) mx6Var4).b()) {
                                collection2 = null;
                            }
                        } else {
                            collection2 = null;
                        }
                        if (collection2 == null) {
                            collection2 = collection;
                        }
                        uu5Var.t0(collection2);
                        objT5 = collection2;
                    }
                    mx6 mx6Var6 = (mx6) objT5;
                    sr9 sr9VarH0 = leg.H0(ttf.f(sr9Var7, 1.0f), 16.0f, 0.0f, 2);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
                    if (z11) {
                        uu5Var.i0(1851046235);
                        d((i13 >> 3) & 14, uu5Var, str);
                        z15 = false;
                    } else {
                        z15 = false;
                        uu5Var.i0(1547889191);
                    }
                    uu5Var.r(z15);
                    boolean z18 = z13;
                    s6e.l(z18, null, v2Var, false, ul8.N(-151995432, new ivc(evcVar, mx6Var6, numValueOf, gt5Var7), uu5Var), uu5Var, ((i13 >> 12) & 14) | 24576 | ((i13 << 6) & 896), 10);
                    uu5Var.r(true);
                    k3bVar3 = k3bVar7;
                    z6 = z18;
                    sr9Var2 = sr9Var7;
                    gt5Var2 = gt5Var5;
                    z5 = z11;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    z5 = z2;
                    gt5Var2 = gt5Var;
                    k3bVar3 = k3bVar2;
                    z6 = z3;
                }
                mx6Var3 = mx6Var2;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    final byte b4 = 1;
                    f0dVarW.d = new ut5() { // from class: hvc
                        @Override // defpackage.ut5
                        public final Object p(Object obj4, Object obj5) {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            int i25 = i;
                            switch (b5) {
                                case 0:
                                    ((Integer) obj5).getClass();
                                    int iK = nal.K(i25 | 1);
                                    aab.e(v2Var, str, sr9Var2, mx6Var3, z6, z5, k3bVar3, gt5Var2, (uu5) obj4, iK, i2);
                                    break;
                                default:
                                    ((Integer) obj5).getClass();
                                    int iK2 = nal.K(i25 | 1);
                                    aab.e(v2Var, str, sr9Var2, mx6Var3, z6, z5, k3bVar3, gt5Var2, (uu5) obj4, iK2, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
            }
            i22 |= 24576;
            z3 = z;
            i5 = i2 & 32;
            if (i5 != 0) {
                i22 |= 196608;
            } else if ((i & 196608) == 0) {
                if (uu5Var.h(z2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i22 |= i6;
            }
            i7 = i2 & 64;
            if (i7 != 0) {
                i22 |= 1572864;
                k3bVar2 = k3bVar;
            } else {
                k3bVar2 = k3bVar;
                if ((i & 1572864) == 0) {
                    if (uu5Var.g(k3bVar2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i22 |= i8;
                }
            }
            i9 = i2 & 128;
            i10 = i22;
            if (i9 != 0) {
                i10 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i10 |= i11;
            }
            i12 = i10;
            if ((i12 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i12 & 1, z4)) {
                if (i23 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var;
                }
                dvfVar = dvf.t;
                if (i24 != 0) {
                    mx6Var2 = dvfVar;
                } else {
                    mx6Var2 = mx6Var2;
                }
                if (i3 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z7 = true;
                } else {
                    z7 = z2;
                }
                if (i7 != 0) {
                    k3bVar4 = null;
                } else {
                    k3bVar4 = k3bVar2;
                }
                if (i9 != 0) {
                    gt5Var3 = null;
                } else {
                    gt5Var3 = gt5Var;
                }
                if ((i12 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if ((i12 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z8 | z9;
                objT = uu5Var.T();
                Object obj4 = a13.a;
                if (z10) {
                    v2Var2 = v2Var;
                    if (v2Var2.b() <= 150) {
                        i13 = i12;
                        collection = dvfVar;
                        sr9Var4 = sr9Var3;
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                        objT = new k3b(v2Var, mx6Var2);
                    } else {
                        i13 = i12;
                        arrayList = new ArrayList(rl2.t0(v2Var, 10));
                        it = v2Var.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Double.valueOf(((gvc) it.next()).b));
                            k3bVar4 = k3bVar4;
                            z7 = z7;
                        }
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                        Set setC2 = ql2.C1(h0(arrayList));
                        setC2.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.a1(arrayList)))));
                        setC2.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.W0(arrayList)))));
                        u47 u47VarE2 = bn1.E(v2Var);
                        arrayList2 = new ArrayList();
                        it2 = u47VarE2.iterator();
                        while (true) {
                            t47Var = (t47) it2;
                            if (!t47Var.u) {
                                break;
                                break;
                            } else {
                                next = t47Var.next();
                                if (((gvc) v2Var.get(((Number) next).intValue())).d != null) {
                                    arrayList2.add(next);
                                }
                            }
                        }
                        if (arrayList2.size() > 150) {
                            arrayList6 = new ArrayList(rl2.t0(arrayList2, 10));
                            size2 = arrayList2.size();
                            i19 = 0;
                            while (i19 < size2) {
                                Object obj5 = arrayList2.get(i19);
                                i19++;
                                sr9 sr9Var8 = sr9Var3;
                                Double d9 = ((gvc) v2Var.get(((Number) obj5).intValue())).d;
                                d9.getClass();
                                arrayList6.add(d9);
                                sr9Var3 = sr9Var8;
                            }
                            sr9Var4 = sr9Var3;
                            List listH1 = h0(arrayList6);
                            arrayList7 = new ArrayList(rl2.t0(listH1, 10));
                            it5 = listH1.iterator();
                            while (it5.hasNext()) {
                                arrayList7.add(Integer.valueOf(((Number) arrayList2.get(((Number) it5.next()).intValue())).intValue()));
                            }
                            arrayList2 = arrayList7;
                        } else {
                            sr9Var4 = sr9Var3;
                        }
                        vl2.x0(setC2, arrayList2);
                        listM1 = ql2.m1(setC2);
                        arrayList3 = new ArrayList(rl2.t0(listM1, 10));
                        it3 = listM1.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add((gvc) v2Var.get(((Number) it3.next()).intValue()));
                        }
                        v2VarK0 = ayc.k0(arrayList3);
                        it4 = mx6Var2.iterator();
                        i14 = 0;
                        while (it4.hasNext()) {
                            i14 += ((dvc) it4.next()).b;
                        }
                        if (i14 != v2Var2.b()) {
                            objT = new k3b(v2VarK0, dvfVar);
                            collection = dvfVar;
                        } else {
                            arrayList4 = new ArrayList(rl2.t0(mx6Var2, 10));
                            i15 = 0;
                            i16 = 0;
                            while (r7.hasNext()) {
                                i15 += dvcVar.b;
                                dvf dvfVar3 = dvfVar;
                                i18 = 0;
                                while (i16 < listM1.size()) {
                                    i18++;
                                    i16++;
                                }
                                arrayList4.add(new dvc(dvcVar.a, i18));
                                dvfVar = dvfVar3;
                            }
                            collection = dvfVar;
                            arrayList5 = new ArrayList();
                            size = arrayList4.size();
                            i17 = 0;
                            while (i17 < size) {
                                obj = arrayList4.get(i17);
                                i17++;
                                if (((dvc) obj).b > 0) {
                                    arrayList5.add(obj);
                                }
                            }
                            objT = new k3b(v2VarK0, ayc.k0(arrayList5));
                        }
                    }
                    uu5Var.t0(objT);
                } else {
                    v2Var2 = v2Var;
                    if (v2Var2.b() <= 150) {
                        i13 = i12;
                        collection = dvfVar;
                        sr9Var4 = sr9Var3;
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                        objT = new k3b(v2Var, mx6Var2);
                    } else {
                        i13 = i12;
                        arrayList = new ArrayList(rl2.t0(v2Var, 10));
                        it = v2Var.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Double.valueOf(((gvc) it.next()).b));
                            k3bVar4 = k3bVar4;
                            z7 = z7;
                        }
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                        Set setC3 = ql2.C1(h0(arrayList));
                        setC3.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.a1(arrayList)))));
                        setC3.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.W0(arrayList)))));
                        u47 u47VarE3 = bn1.E(v2Var);
                        arrayList2 = new ArrayList();
                        it2 = u47VarE3.iterator();
                        while (true) {
                            t47Var = (t47) it2;
                            if (!t47Var.u) {
                                break;
                                break;
                            } else {
                                next = t47Var.next();
                                if (((gvc) v2Var.get(((Number) next).intValue())).d != null) {
                                    arrayList2.add(next);
                                }
                            }
                        }
                        if (arrayList2.size() > 150) {
                            arrayList6 = new ArrayList(rl2.t0(arrayList2, 10));
                            size2 = arrayList2.size();
                            i19 = 0;
                            while (i19 < size2) {
                                Object obj6 = arrayList2.get(i19);
                                i19++;
                                sr9 sr9Var9 = sr9Var3;
                                Double d10 = ((gvc) v2Var.get(((Number) obj6).intValue())).d;
                                d10.getClass();
                                arrayList6.add(d10);
                                sr9Var3 = sr9Var9;
                            }
                            sr9Var4 = sr9Var3;
                            List listH2 = h0(arrayList6);
                            arrayList7 = new ArrayList(rl2.t0(listH2, 10));
                            it5 = listH2.iterator();
                            while (it5.hasNext()) {
                                arrayList7.add(Integer.valueOf(((Number) arrayList2.get(((Number) it5.next()).intValue())).intValue()));
                            }
                            arrayList2 = arrayList7;
                        } else {
                            sr9Var4 = sr9Var3;
                        }
                        vl2.x0(setC3, arrayList2);
                        listM1 = ql2.m1(setC3);
                        arrayList3 = new ArrayList(rl2.t0(listM1, 10));
                        it3 = listM1.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add((gvc) v2Var.get(((Number) it3.next()).intValue()));
                        }
                        v2VarK0 = ayc.k0(arrayList3);
                        it4 = mx6Var2.iterator();
                        i14 = 0;
                        while (it4.hasNext()) {
                            i14 += ((dvc) it4.next()).b;
                        }
                        if (i14 != v2Var2.b()) {
                            objT = new k3b(v2VarK0, dvfVar);
                            collection = dvfVar;
                        } else {
                            arrayList4 = new ArrayList(rl2.t0(mx6Var2, 10));
                            i15 = 0;
                            i16 = 0;
                            while (r7.hasNext()) {
                                i15 += dvcVar.b;
                                dvf dvfVar4 = dvfVar;
                                i18 = 0;
                                while (i16 < listM1.size()) {
                                    i18++;
                                    i16++;
                                }
                                arrayList4.add(new dvc(dvcVar.a, i18));
                                dvfVar = dvfVar4;
                            }
                            collection = dvfVar;
                            arrayList5 = new ArrayList();
                            size = arrayList4.size();
                            i17 = 0;
                            while (i17 < size) {
                                obj = arrayList4.get(i17);
                                i17++;
                                if (((dvc) obj).b > 0) {
                                    arrayList5.add(obj);
                                }
                            }
                            objT = new k3b(v2VarK0, ayc.k0(arrayList5));
                        }
                    }
                    uu5Var.t0(objT);
                }
                k3b k3bVar10 = (k3b) objT;
                mx6Var4 = (mx6) k3bVar10.q;
                collection2 = (mx6) k3bVar10.t;
                zG = uu5Var.g(mx6Var4);
                objT2 = uu5Var.T();
                if (zG) {
                    if (((k0) mx6Var4).b() < 2) {
                        objT2 = null;
                        mx6Var2 = mx6Var2;
                        gt5Var4 = gt5Var3;
                    } else {
                        arrayList8 = new ArrayList(rl2.t0(mx6Var4, 10));
                        it6 = mx6Var4.iterator();
                        while (it6.hasNext()) {
                            arrayList8.add(Double.valueOf(((gvc) it6.next()).b));
                        }
                        arrayList9 = new ArrayList();
                        it7 = mx6Var4.iterator();
                        while (it7.hasNext()) {
                            d7 = ((gvc) it7.next()).d;
                            if (d7 != null) {
                                arrayList9.add(d7);
                            }
                        }
                        double dA2 = ql2.a1(arrayList8);
                        it8 = arrayList9.iterator();
                        if (it8.hasNext()) {
                            gt5Var4 = gt5Var3;
                            dValueOf = null;
                        } else {
                            dDoubleValue = ((Number) it8.next()).doubleValue();
                            while (it8.hasNext()) {
                                dDoubleValue = Math.min(dDoubleValue, ((Number) it8.next()).doubleValue());
                                gt5Var3 = gt5Var3;
                            }
                            gt5Var4 = gt5Var3;
                            dValueOf = Double.valueOf(dDoubleValue);
                        }
                        if (dValueOf != null) {
                            dDoubleValue2 = dValueOf.doubleValue();
                        } else {
                            dDoubleValue2 = Double.MAX_VALUE;
                        }
                        double dMin2 = Math.min(dA2, dDoubleValue2);
                        double dW1 = ql2.W0(arrayList8);
                        it9 = arrayList9.iterator();
                        if (it9.hasNext()) {
                            dValueOf2 = null;
                        } else {
                            dDoubleValue3 = ((Number) it9.next()).doubleValue();
                            while (it9.hasNext()) {
                                dDoubleValue3 = Math.max(dDoubleValue3, ((Number) it9.next()).doubleValue());
                                it9 = it9;
                            }
                            dValueOf2 = Double.valueOf(dDoubleValue3);
                        }
                        if (dValueOf2 != null) {
                            dDoubleValue4 = dValueOf2.doubleValue();
                        } else {
                            dDoubleValue4 = Double.MIN_VALUE;
                        }
                        double dMax2 = Math.max(dW1, dDoubleValue4);
                        d2 = (dMax2 - dMin2) * 0.25d;
                        if (d2 < 0.4d) {
                            d2 = 0.4d;
                        }
                        int iIndexOf3 = arrayList8.indexOf(Double.valueOf(ql2.a1(arrayList8)));
                        int iIndexOf4 = arrayList8.indexOf(Double.valueOf(ql2.W0(arrayList8)));
                        d3 = dMin2 - d2;
                        if (d3 < 0.0d) {
                            d4 = 0.0d;
                        } else {
                            d4 = d3;
                        }
                        d5 = dMax2 + d2;
                        if (d5 > 10.0d) {
                            d6 = 10.0d;
                        } else {
                            d6 = d5;
                        }
                        objT2 = new evc(mx6Var4, iIndexOf3, iIndexOf4, d4, d6, !arrayList9.isEmpty());
                    }
                    uu5Var.t0(objT2);
                } else {
                    if (((k0) mx6Var4).b() < 2) {
                        objT2 = null;
                        mx6Var2 = mx6Var2;
                        gt5Var4 = gt5Var3;
                    } else {
                        arrayList8 = new ArrayList(rl2.t0(mx6Var4, 10));
                        it6 = mx6Var4.iterator();
                        while (it6.hasNext()) {
                            arrayList8.add(Double.valueOf(((gvc) it6.next()).b));
                        }
                        arrayList9 = new ArrayList();
                        it7 = mx6Var4.iterator();
                        while (it7.hasNext()) {
                            d7 = ((gvc) it7.next()).d;
                            if (d7 != null) {
                                arrayList9.add(d7);
                            }
                        }
                        double dA3 = ql2.a1(arrayList8);
                        it8 = arrayList9.iterator();
                        if (it8.hasNext()) {
                            gt5Var4 = gt5Var3;
                            dValueOf = null;
                        } else {
                            dDoubleValue = ((Number) it8.next()).doubleValue();
                            while (it8.hasNext()) {
                                dDoubleValue = Math.min(dDoubleValue, ((Number) it8.next()).doubleValue());
                                gt5Var3 = gt5Var3;
                            }
                            gt5Var4 = gt5Var3;
                            dValueOf = Double.valueOf(dDoubleValue);
                        }
                        if (dValueOf != null) {
                            dDoubleValue2 = dValueOf.doubleValue();
                        } else {
                            dDoubleValue2 = Double.MAX_VALUE;
                        }
                        double dMin3 = Math.min(dA3, dDoubleValue2);
                        double dW2 = ql2.W0(arrayList8);
                        it9 = arrayList9.iterator();
                        if (it9.hasNext()) {
                            dValueOf2 = null;
                        } else {
                            dDoubleValue3 = ((Number) it9.next()).doubleValue();
                            while (it9.hasNext()) {
                                dDoubleValue3 = Math.max(dDoubleValue3, ((Number) it9.next()).doubleValue());
                                it9 = it9;
                            }
                            dValueOf2 = Double.valueOf(dDoubleValue3);
                        }
                        if (dValueOf2 != null) {
                            dDoubleValue4 = dValueOf2.doubleValue();
                        } else {
                            dDoubleValue4 = Double.MIN_VALUE;
                        }
                        double dMax3 = Math.max(dW2, dDoubleValue4);
                        d2 = (dMax3 - dMin3) * 0.25d;
                        if (d2 < 0.4d) {
                            d2 = 0.4d;
                        }
                        int iIndexOf5 = arrayList8.indexOf(Double.valueOf(ql2.a1(arrayList8)));
                        int iIndexOf6 = arrayList8.indexOf(Double.valueOf(ql2.W0(arrayList8)));
                        d3 = dMin3 - d2;
                        if (d3 < 0.0d) {
                            d4 = 0.0d;
                        } else {
                            d4 = d3;
                        }
                        d5 = dMax3 + d2;
                        if (d5 > 10.0d) {
                            d6 = 10.0d;
                        } else {
                            d6 = d5;
                        }
                        objT2 = new evc(mx6Var4, iIndexOf5, iIndexOf6, d4, d6, !arrayList9.isEmpty());
                    }
                    uu5Var.t0(objT2);
                }
                evcVar = (evc) objT2;
                if (evcVar == null) {
                    f0dVarW2 = uu5Var.w();
                    if (f0dVarW2 != null) {
                        final byte b5 = 0;
                        final gt5 gt5Var8 = gt5Var4;
                        final k3b k3bVar11 = k3bVar5;
                        final mx6 mx6Var7 = mx6Var2;
                        final boolean z19 = z3;
                        final boolean z110 = z11;
                        final sr9 sr9Var10 = sr9Var4;
                        f0dVarW2.d = new ut5() { // from class: hvc
                            @Override // defpackage.ut5
                            public final Object p(Object obj7, Object obj8) {
                                byte b6 = b5;
                                woi woiVar = woi.a;
                                int i25 = i;
                                switch (b6) {
                                    case 0:
                                        ((Integer) obj8).getClass();
                                        int iK = nal.K(i25 | 1);
                                        aab.e(v2Var, str, sr9Var10, mx6Var7, z19, z110, k3bVar11, gt5Var8, (uu5) obj7, iK, i2);
                                        break;
                                    default:
                                        ((Integer) obj8).getClass();
                                        int iK2 = nal.K(i25 | 1);
                                        aab.e(v2Var, str, sr9Var10, mx6Var7, z19, z110, k3bVar11, gt5Var8, (uu5) obj7, iK2, i2);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        return;
                    }
                    return;
                }
                gt5Var5 = gt5Var4;
                k3bVar6 = k3bVar5;
                z12 = z3;
                sr9 sr9Var11 = sr9Var4;
                zG2 = uu5Var.g(mx6Var4);
                objT3 = uu5Var.T();
                if (zG2) {
                    objT3 = tl8.B(null);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = tl8.B(null);
                    uu5Var.t0(objT3);
                }
                e4aVar = (e4a) objT3;
                if (gt5Var5 == null) {
                    numValueOf = (Integer) e4aVar.getValue();
                    z13 = z12;
                    k3bVar7 = k3bVar6;
                } else {
                    if (k3bVar6 != null) {
                        int iIntValue3 = ((Number) k3bVar6.q).intValue();
                        int iIntValue4 = ((Number) k3bVar6.t).intValue();
                        it10 = mx6Var4.iterator();
                        i20 = 0;
                        while (true) {
                            if (it10.hasNext()) {
                                z13 = z12;
                                k3bVar7 = k3bVar6;
                                i20 = -1;
                                break;
                            }
                            z13 = z12;
                            gvc gvcVar2 = (gvc) it10.next();
                            k3bVar7 = k3bVar6;
                            num = gvcVar2.e;
                            if (num == null) {
                            }
                            i20++;
                            z12 = z13;
                            k3bVar6 = k3bVar7;
                        }
                        numValueOf = Integer.valueOf(i20);
                        if (i20 < 0) {
                        }
                    } else {
                        z13 = z12;
                        k3bVar7 = k3bVar6;
                    }
                    numValueOf = null;
                }
                if ((i13 & 29360128) == 8388608) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zG3 = z14 | uu5Var.g(e4aVar) | uu5Var.g(mx6Var4);
                objT4 = uu5Var.T();
                b2 = 6;
                if (zG3) {
                    objT4 = new qxb(gt5Var5, e4aVar, mx6Var4, b2);
                    uu5Var.t0(objT4);
                } else {
                    objT4 = new qxb(gt5Var5, e4aVar, mx6Var4, b2);
                    uu5Var.t0(objT4);
                }
                gt5 gt5Var9 = (gt5) objT4;
                zG4 = uu5Var.g(collection2) | uu5Var.g(mx6Var4);
                objT5 = uu5Var.T();
                if (zG4) {
                    if (((k0) collection2).b() >= 2) {
                        it11 = collection2.iterator();
                        i21 = 0;
                        while (it11.hasNext()) {
                            i21 += ((dvc) it11.next()).b;
                        }
                        if (i21 != ((k0) mx6Var4).b()) {
                            collection2 = null;
                        }
                    } else {
                        collection2 = null;
                    }
                    if (collection2 == null) {
                        collection2 = collection;
                    }
                    uu5Var.t0(collection2);
                    objT5 = collection2;
                } else {
                    if (((k0) collection2).b() >= 2) {
                        it11 = collection2.iterator();
                        i21 = 0;
                        while (it11.hasNext()) {
                            i21 += ((dvc) it11.next()).b;
                        }
                        if (i21 != ((k0) mx6Var4).b()) {
                            collection2 = null;
                        }
                    } else {
                        collection2 = null;
                    }
                    if (collection2 == null) {
                        collection2 = collection;
                    }
                    uu5Var.t0(collection2);
                    objT5 = collection2;
                }
                mx6 mx6Var8 = (mx6) objT5;
                sr9 sr9VarH1 = leg.H0(ttf.f(sr9Var11, 1.0f), 16.0f, 0.0f, 2);
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH1);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, bo2VarA2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                if (z11) {
                    uu5Var.i0(1851046235);
                    d((i13 >> 3) & 14, uu5Var, str);
                    z15 = false;
                } else {
                    z15 = false;
                    uu5Var.i0(1547889191);
                }
                uu5Var.r(z15);
                boolean z111 = z13;
                s6e.l(z111, null, v2Var, false, ul8.N(-151995432, new ivc(evcVar, mx6Var8, numValueOf, gt5Var9), uu5Var), uu5Var, ((i13 >> 12) & 14) | 24576 | ((i13 << 6) & 896), 10);
                uu5Var.r(true);
                k3bVar3 = k3bVar7;
                z6 = z111;
                sr9Var2 = sr9Var11;
                gt5Var2 = gt5Var5;
                z5 = z11;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z5 = z2;
                gt5Var2 = gt5Var;
                k3bVar3 = k3bVar2;
                z6 = z3;
            }
            mx6Var3 = mx6Var2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b6 = 1;
                f0dVarW.d = new ut5() { // from class: hvc
                    @Override // defpackage.ut5
                    public final Object p(Object obj7, Object obj8) {
                        byte b7 = b6;
                        woi woiVar = woi.a;
                        int i25 = i;
                        switch (b7) {
                            case 0:
                                ((Integer) obj8).getClass();
                                int iK = nal.K(i25 | 1);
                                aab.e(v2Var, str, sr9Var2, mx6Var3, z6, z5, k3bVar3, gt5Var2, (uu5) obj7, iK, i2);
                                break;
                            default:
                                ((Integer) obj8).getClass();
                                int iK2 = nal.K(i25 | 1);
                                aab.e(v2Var, str, sr9Var2, mx6Var3, z6, z5, k3bVar3, gt5Var2, (uu5) obj7, iK2, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
        }
        i22 |= 3072;
        mx6Var2 = mx6Var;
        i3 = i2 & 16;
        if (i3 != 0) {
            if ((i & 24576) == 0) {
                z3 = z;
                if (uu5Var.h(z3)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i22 |= i4;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                i22 |= 196608;
            } else if ((i & 196608) == 0) {
                if (uu5Var.h(z2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i22 |= i6;
            }
            i7 = i2 & 64;
            if (i7 != 0) {
                i22 |= 1572864;
                k3bVar2 = k3bVar;
            } else {
                k3bVar2 = k3bVar;
                if ((i & 1572864) == 0) {
                    if (uu5Var.g(k3bVar2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i22 |= i8;
                }
            }
            i9 = i2 & 128;
            i10 = i22;
            if (i9 != 0) {
                i10 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i10 |= i11;
            }
            i12 = i10;
            if ((i12 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i12 & 1, z4)) {
                if (i23 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var;
                }
                dvfVar = dvf.t;
                if (i24 != 0) {
                    mx6Var2 = dvfVar;
                } else {
                    mx6Var2 = mx6Var2;
                }
                if (i3 != 0) {
                    z3 = false;
                }
                if (i5 != 0) {
                    z7 = true;
                } else {
                    z7 = z2;
                }
                if (i7 != 0) {
                    k3bVar4 = null;
                } else {
                    k3bVar4 = k3bVar2;
                }
                if (i9 != 0) {
                    gt5Var3 = null;
                } else {
                    gt5Var3 = gt5Var;
                }
                if ((i12 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if ((i12 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z8 | z9;
                objT = uu5Var.T();
                Object obj7 = a13.a;
                if (z10) {
                    v2Var2 = v2Var;
                    if (v2Var2.b() <= 150) {
                        i13 = i12;
                        collection = dvfVar;
                        sr9Var4 = sr9Var3;
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                        objT = new k3b(v2Var, mx6Var2);
                    } else {
                        i13 = i12;
                        arrayList = new ArrayList(rl2.t0(v2Var, 10));
                        it = v2Var.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Double.valueOf(((gvc) it.next()).b));
                            k3bVar4 = k3bVar4;
                            z7 = z7;
                        }
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                        Set setC4 = ql2.C1(h0(arrayList));
                        setC4.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.a1(arrayList)))));
                        setC4.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.W0(arrayList)))));
                        u47 u47VarE4 = bn1.E(v2Var);
                        arrayList2 = new ArrayList();
                        it2 = u47VarE4.iterator();
                        while (true) {
                            t47Var = (t47) it2;
                            if (!t47Var.u) {
                                break;
                                break;
                            } else {
                                next = t47Var.next();
                                if (((gvc) v2Var.get(((Number) next).intValue())).d != null) {
                                    arrayList2.add(next);
                                }
                            }
                        }
                        if (arrayList2.size() > 150) {
                            arrayList6 = new ArrayList(rl2.t0(arrayList2, 10));
                            size2 = arrayList2.size();
                            i19 = 0;
                            while (i19 < size2) {
                                Object obj8 = arrayList2.get(i19);
                                i19++;
                                sr9 sr9Var12 = sr9Var3;
                                Double d11 = ((gvc) v2Var.get(((Number) obj8).intValue())).d;
                                d11.getClass();
                                arrayList6.add(d11);
                                sr9Var3 = sr9Var12;
                            }
                            sr9Var4 = sr9Var3;
                            List listH3 = h0(arrayList6);
                            arrayList7 = new ArrayList(rl2.t0(listH3, 10));
                            it5 = listH3.iterator();
                            while (it5.hasNext()) {
                                arrayList7.add(Integer.valueOf(((Number) arrayList2.get(((Number) it5.next()).intValue())).intValue()));
                            }
                            arrayList2 = arrayList7;
                        } else {
                            sr9Var4 = sr9Var3;
                        }
                        vl2.x0(setC4, arrayList2);
                        listM1 = ql2.m1(setC4);
                        arrayList3 = new ArrayList(rl2.t0(listM1, 10));
                        it3 = listM1.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add((gvc) v2Var.get(((Number) it3.next()).intValue()));
                        }
                        v2VarK0 = ayc.k0(arrayList3);
                        it4 = mx6Var2.iterator();
                        i14 = 0;
                        while (it4.hasNext()) {
                            i14 += ((dvc) it4.next()).b;
                        }
                        if (i14 != v2Var2.b()) {
                            objT = new k3b(v2VarK0, dvfVar);
                            collection = dvfVar;
                        } else {
                            arrayList4 = new ArrayList(rl2.t0(mx6Var2, 10));
                            i15 = 0;
                            i16 = 0;
                            while (r7.hasNext()) {
                                i15 += dvcVar.b;
                                dvf dvfVar5 = dvfVar;
                                i18 = 0;
                                while (i16 < listM1.size()) {
                                    i18++;
                                    i16++;
                                }
                                arrayList4.add(new dvc(dvcVar.a, i18));
                                dvfVar = dvfVar5;
                            }
                            collection = dvfVar;
                            arrayList5 = new ArrayList();
                            size = arrayList4.size();
                            i17 = 0;
                            while (i17 < size) {
                                obj = arrayList4.get(i17);
                                i17++;
                                if (((dvc) obj).b > 0) {
                                    arrayList5.add(obj);
                                }
                            }
                            objT = new k3b(v2VarK0, ayc.k0(arrayList5));
                        }
                    }
                    uu5Var.t0(objT);
                } else {
                    v2Var2 = v2Var;
                    if (v2Var2.b() <= 150) {
                        i13 = i12;
                        collection = dvfVar;
                        sr9Var4 = sr9Var3;
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                        objT = new k3b(v2Var, mx6Var2);
                    } else {
                        i13 = i12;
                        arrayList = new ArrayList(rl2.t0(v2Var, 10));
                        it = v2Var.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Double.valueOf(((gvc) it.next()).b));
                            k3bVar4 = k3bVar4;
                            z7 = z7;
                        }
                        z11 = z7;
                        k3bVar5 = k3bVar4;
                        Set setC5 = ql2.C1(h0(arrayList));
                        setC5.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.a1(arrayList)))));
                        setC5.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.W0(arrayList)))));
                        u47 u47VarE5 = bn1.E(v2Var);
                        arrayList2 = new ArrayList();
                        it2 = u47VarE5.iterator();
                        while (true) {
                            t47Var = (t47) it2;
                            if (!t47Var.u) {
                                break;
                                break;
                            } else {
                                next = t47Var.next();
                                if (((gvc) v2Var.get(((Number) next).intValue())).d != null) {
                                    arrayList2.add(next);
                                }
                            }
                        }
                        if (arrayList2.size() > 150) {
                            arrayList6 = new ArrayList(rl2.t0(arrayList2, 10));
                            size2 = arrayList2.size();
                            i19 = 0;
                            while (i19 < size2) {
                                Object obj9 = arrayList2.get(i19);
                                i19++;
                                sr9 sr9Var13 = sr9Var3;
                                Double d12 = ((gvc) v2Var.get(((Number) obj9).intValue())).d;
                                d12.getClass();
                                arrayList6.add(d12);
                                sr9Var3 = sr9Var13;
                            }
                            sr9Var4 = sr9Var3;
                            List listH4 = h0(arrayList6);
                            arrayList7 = new ArrayList(rl2.t0(listH4, 10));
                            it5 = listH4.iterator();
                            while (it5.hasNext()) {
                                arrayList7.add(Integer.valueOf(((Number) arrayList2.get(((Number) it5.next()).intValue())).intValue()));
                            }
                            arrayList2 = arrayList7;
                        } else {
                            sr9Var4 = sr9Var3;
                        }
                        vl2.x0(setC5, arrayList2);
                        listM1 = ql2.m1(setC5);
                        arrayList3 = new ArrayList(rl2.t0(listM1, 10));
                        it3 = listM1.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add((gvc) v2Var.get(((Number) it3.next()).intValue()));
                        }
                        v2VarK0 = ayc.k0(arrayList3);
                        it4 = mx6Var2.iterator();
                        i14 = 0;
                        while (it4.hasNext()) {
                            i14 += ((dvc) it4.next()).b;
                        }
                        if (i14 != v2Var2.b()) {
                            objT = new k3b(v2VarK0, dvfVar);
                            collection = dvfVar;
                        } else {
                            arrayList4 = new ArrayList(rl2.t0(mx6Var2, 10));
                            i15 = 0;
                            i16 = 0;
                            while (r7.hasNext()) {
                                i15 += dvcVar.b;
                                dvf dvfVar6 = dvfVar;
                                i18 = 0;
                                while (i16 < listM1.size()) {
                                    i18++;
                                    i16++;
                                }
                                arrayList4.add(new dvc(dvcVar.a, i18));
                                dvfVar = dvfVar6;
                            }
                            collection = dvfVar;
                            arrayList5 = new ArrayList();
                            size = arrayList4.size();
                            i17 = 0;
                            while (i17 < size) {
                                obj = arrayList4.get(i17);
                                i17++;
                                if (((dvc) obj).b > 0) {
                                    arrayList5.add(obj);
                                }
                            }
                            objT = new k3b(v2VarK0, ayc.k0(arrayList5));
                        }
                    }
                    uu5Var.t0(objT);
                }
                k3b k3bVar12 = (k3b) objT;
                mx6Var4 = (mx6) k3bVar12.q;
                collection2 = (mx6) k3bVar12.t;
                zG = uu5Var.g(mx6Var4);
                objT2 = uu5Var.T();
                if (zG) {
                    if (((k0) mx6Var4).b() < 2) {
                        objT2 = null;
                        mx6Var2 = mx6Var2;
                        gt5Var4 = gt5Var3;
                    } else {
                        arrayList8 = new ArrayList(rl2.t0(mx6Var4, 10));
                        it6 = mx6Var4.iterator();
                        while (it6.hasNext()) {
                            arrayList8.add(Double.valueOf(((gvc) it6.next()).b));
                        }
                        arrayList9 = new ArrayList();
                        it7 = mx6Var4.iterator();
                        while (it7.hasNext()) {
                            d7 = ((gvc) it7.next()).d;
                            if (d7 != null) {
                                arrayList9.add(d7);
                            }
                        }
                        double dA4 = ql2.a1(arrayList8);
                        it8 = arrayList9.iterator();
                        if (it8.hasNext()) {
                            gt5Var4 = gt5Var3;
                            dValueOf = null;
                        } else {
                            dDoubleValue = ((Number) it8.next()).doubleValue();
                            while (it8.hasNext()) {
                                dDoubleValue = Math.min(dDoubleValue, ((Number) it8.next()).doubleValue());
                                gt5Var3 = gt5Var3;
                            }
                            gt5Var4 = gt5Var3;
                            dValueOf = Double.valueOf(dDoubleValue);
                        }
                        if (dValueOf != null) {
                            dDoubleValue2 = dValueOf.doubleValue();
                        } else {
                            dDoubleValue2 = Double.MAX_VALUE;
                        }
                        double dMin4 = Math.min(dA4, dDoubleValue2);
                        double dW3 = ql2.W0(arrayList8);
                        it9 = arrayList9.iterator();
                        if (it9.hasNext()) {
                            dValueOf2 = null;
                        } else {
                            dDoubleValue3 = ((Number) it9.next()).doubleValue();
                            while (it9.hasNext()) {
                                dDoubleValue3 = Math.max(dDoubleValue3, ((Number) it9.next()).doubleValue());
                                it9 = it9;
                            }
                            dValueOf2 = Double.valueOf(dDoubleValue3);
                        }
                        if (dValueOf2 != null) {
                            dDoubleValue4 = dValueOf2.doubleValue();
                        } else {
                            dDoubleValue4 = Double.MIN_VALUE;
                        }
                        double dMax4 = Math.max(dW3, dDoubleValue4);
                        d2 = (dMax4 - dMin4) * 0.25d;
                        if (d2 < 0.4d) {
                            d2 = 0.4d;
                        }
                        int iIndexOf7 = arrayList8.indexOf(Double.valueOf(ql2.a1(arrayList8)));
                        int iIndexOf8 = arrayList8.indexOf(Double.valueOf(ql2.W0(arrayList8)));
                        d3 = dMin4 - d2;
                        if (d3 < 0.0d) {
                            d4 = 0.0d;
                        } else {
                            d4 = d3;
                        }
                        d5 = dMax4 + d2;
                        if (d5 > 10.0d) {
                            d6 = 10.0d;
                        } else {
                            d6 = d5;
                        }
                        objT2 = new evc(mx6Var4, iIndexOf7, iIndexOf8, d4, d6, !arrayList9.isEmpty());
                    }
                    uu5Var.t0(objT2);
                } else {
                    if (((k0) mx6Var4).b() < 2) {
                        objT2 = null;
                        mx6Var2 = mx6Var2;
                        gt5Var4 = gt5Var3;
                    } else {
                        arrayList8 = new ArrayList(rl2.t0(mx6Var4, 10));
                        it6 = mx6Var4.iterator();
                        while (it6.hasNext()) {
                            arrayList8.add(Double.valueOf(((gvc) it6.next()).b));
                        }
                        arrayList9 = new ArrayList();
                        it7 = mx6Var4.iterator();
                        while (it7.hasNext()) {
                            d7 = ((gvc) it7.next()).d;
                            if (d7 != null) {
                                arrayList9.add(d7);
                            }
                        }
                        double dA5 = ql2.a1(arrayList8);
                        it8 = arrayList9.iterator();
                        if (it8.hasNext()) {
                            gt5Var4 = gt5Var3;
                            dValueOf = null;
                        } else {
                            dDoubleValue = ((Number) it8.next()).doubleValue();
                            while (it8.hasNext()) {
                                dDoubleValue = Math.min(dDoubleValue, ((Number) it8.next()).doubleValue());
                                gt5Var3 = gt5Var3;
                            }
                            gt5Var4 = gt5Var3;
                            dValueOf = Double.valueOf(dDoubleValue);
                        }
                        if (dValueOf != null) {
                            dDoubleValue2 = dValueOf.doubleValue();
                        } else {
                            dDoubleValue2 = Double.MAX_VALUE;
                        }
                        double dMin5 = Math.min(dA5, dDoubleValue2);
                        double dW4 = ql2.W0(arrayList8);
                        it9 = arrayList9.iterator();
                        if (it9.hasNext()) {
                            dValueOf2 = null;
                        } else {
                            dDoubleValue3 = ((Number) it9.next()).doubleValue();
                            while (it9.hasNext()) {
                                dDoubleValue3 = Math.max(dDoubleValue3, ((Number) it9.next()).doubleValue());
                                it9 = it9;
                            }
                            dValueOf2 = Double.valueOf(dDoubleValue3);
                        }
                        if (dValueOf2 != null) {
                            dDoubleValue4 = dValueOf2.doubleValue();
                        } else {
                            dDoubleValue4 = Double.MIN_VALUE;
                        }
                        double dMax5 = Math.max(dW4, dDoubleValue4);
                        d2 = (dMax5 - dMin5) * 0.25d;
                        if (d2 < 0.4d) {
                            d2 = 0.4d;
                        }
                        int iIndexOf9 = arrayList8.indexOf(Double.valueOf(ql2.a1(arrayList8)));
                        int iIndexOf10 = arrayList8.indexOf(Double.valueOf(ql2.W0(arrayList8)));
                        d3 = dMin5 - d2;
                        if (d3 < 0.0d) {
                            d4 = 0.0d;
                        } else {
                            d4 = d3;
                        }
                        d5 = dMax5 + d2;
                        if (d5 > 10.0d) {
                            d6 = 10.0d;
                        } else {
                            d6 = d5;
                        }
                        objT2 = new evc(mx6Var4, iIndexOf9, iIndexOf10, d4, d6, !arrayList9.isEmpty());
                    }
                    uu5Var.t0(objT2);
                }
                evcVar = (evc) objT2;
                if (evcVar == null) {
                    f0dVarW2 = uu5Var.w();
                    if (f0dVarW2 != null) {
                        final byte b7 = 0;
                        final gt5 gt5Var10 = gt5Var4;
                        final k3b k3bVar13 = k3bVar5;
                        final mx6 mx6Var9 = mx6Var2;
                        final boolean z112 = z3;
                        final boolean z113 = z11;
                        final sr9 sr9Var14 = sr9Var4;
                        f0dVarW2.d = new ut5() { // from class: hvc
                            @Override // defpackage.ut5
                            public final Object p(Object obj10, Object obj11) {
                                byte b8 = b7;
                                woi woiVar = woi.a;
                                int i25 = i;
                                switch (b8) {
                                    case 0:
                                        ((Integer) obj11).getClass();
                                        int iK = nal.K(i25 | 1);
                                        aab.e(v2Var, str, sr9Var14, mx6Var9, z112, z113, k3bVar13, gt5Var10, (uu5) obj10, iK, i2);
                                        break;
                                    default:
                                        ((Integer) obj11).getClass();
                                        int iK2 = nal.K(i25 | 1);
                                        aab.e(v2Var, str, sr9Var14, mx6Var9, z112, z113, k3bVar13, gt5Var10, (uu5) obj10, iK2, i2);
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        return;
                    }
                    return;
                }
                gt5Var5 = gt5Var4;
                k3bVar6 = k3bVar5;
                z12 = z3;
                sr9 sr9Var15 = sr9Var4;
                zG2 = uu5Var.g(mx6Var4);
                objT3 = uu5Var.T();
                if (zG2) {
                    objT3 = tl8.B(null);
                    uu5Var.t0(objT3);
                } else {
                    objT3 = tl8.B(null);
                    uu5Var.t0(objT3);
                }
                e4aVar = (e4a) objT3;
                if (gt5Var5 == null) {
                    numValueOf = (Integer) e4aVar.getValue();
                    z13 = z12;
                    k3bVar7 = k3bVar6;
                } else {
                    if (k3bVar6 != null) {
                        int iIntValue5 = ((Number) k3bVar6.q).intValue();
                        int iIntValue6 = ((Number) k3bVar6.t).intValue();
                        it10 = mx6Var4.iterator();
                        i20 = 0;
                        while (true) {
                            if (it10.hasNext()) {
                                z13 = z12;
                                k3bVar7 = k3bVar6;
                                i20 = -1;
                                break;
                            }
                            z13 = z12;
                            gvc gvcVar3 = (gvc) it10.next();
                            k3bVar7 = k3bVar6;
                            num = gvcVar3.e;
                            if (num == null) {
                            }
                            i20++;
                            z12 = z13;
                            k3bVar6 = k3bVar7;
                        }
                        numValueOf = Integer.valueOf(i20);
                        if (i20 < 0) {
                        }
                    } else {
                        z13 = z12;
                        k3bVar7 = k3bVar6;
                    }
                    numValueOf = null;
                }
                if ((i13 & 29360128) == 8388608) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zG3 = z14 | uu5Var.g(e4aVar) | uu5Var.g(mx6Var4);
                objT4 = uu5Var.T();
                b2 = 6;
                if (zG3) {
                    objT4 = new qxb(gt5Var5, e4aVar, mx6Var4, b2);
                    uu5Var.t0(objT4);
                } else {
                    objT4 = new qxb(gt5Var5, e4aVar, mx6Var4, b2);
                    uu5Var.t0(objT4);
                }
                gt5 gt5Var11 = (gt5) objT4;
                zG4 = uu5Var.g(collection2) | uu5Var.g(mx6Var4);
                objT5 = uu5Var.T();
                if (zG4) {
                    if (((k0) collection2).b() >= 2) {
                        it11 = collection2.iterator();
                        i21 = 0;
                        while (it11.hasNext()) {
                            i21 += ((dvc) it11.next()).b;
                        }
                        if (i21 != ((k0) mx6Var4).b()) {
                            collection2 = null;
                        }
                    } else {
                        collection2 = null;
                    }
                    if (collection2 == null) {
                        collection2 = collection;
                    }
                    uu5Var.t0(collection2);
                    objT5 = collection2;
                } else {
                    if (((k0) collection2).b() >= 2) {
                        it11 = collection2.iterator();
                        i21 = 0;
                        while (it11.hasNext()) {
                            i21 += ((dvc) it11.next()).b;
                        }
                        if (i21 != ((k0) mx6Var4).b()) {
                            collection2 = null;
                        }
                    } else {
                        collection2 = null;
                    }
                    if (collection2 == null) {
                        collection2 = collection;
                    }
                    uu5Var.t0(collection2);
                    objT5 = collection2;
                }
                mx6 mx6Var10 = (mx6) objT5;
                sr9 sr9VarH2 = leg.H0(ttf.f(sr9Var15, 1.0f), 16.0f, 0.0f, 2);
                bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, bo2VarA3);
                tl8.P(akd.x, uu5Var, scbVarM3);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF2);
                if (z11) {
                    uu5Var.i0(1851046235);
                    d((i13 >> 3) & 14, uu5Var, str);
                    z15 = false;
                } else {
                    z15 = false;
                    uu5Var.i0(1547889191);
                }
                uu5Var.r(z15);
                boolean z114 = z13;
                s6e.l(z114, null, v2Var, false, ul8.N(-151995432, new ivc(evcVar, mx6Var10, numValueOf, gt5Var11), uu5Var), uu5Var, ((i13 >> 12) & 14) | 24576 | ((i13 << 6) & 896), 10);
                uu5Var.r(true);
                k3bVar3 = k3bVar7;
                z6 = z114;
                sr9Var2 = sr9Var15;
                gt5Var2 = gt5Var5;
                z5 = z11;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z5 = z2;
                gt5Var2 = gt5Var;
                k3bVar3 = k3bVar2;
                z6 = z3;
            }
            mx6Var3 = mx6Var2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final byte b8 = 1;
                f0dVarW.d = new ut5() { // from class: hvc
                    @Override // defpackage.ut5
                    public final Object p(Object obj10, Object obj11) {
                        byte b9 = b8;
                        woi woiVar = woi.a;
                        int i25 = i;
                        switch (b9) {
                            case 0:
                                ((Integer) obj11).getClass();
                                int iK = nal.K(i25 | 1);
                                aab.e(v2Var, str, sr9Var2, mx6Var3, z6, z5, k3bVar3, gt5Var2, (uu5) obj10, iK, i2);
                                break;
                            default:
                                ((Integer) obj11).getClass();
                                int iK2 = nal.K(i25 | 1);
                                aab.e(v2Var, str, sr9Var2, mx6Var3, z6, z5, k3bVar3, gt5Var2, (uu5) obj10, iK2, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
        }
        i22 |= 24576;
        z3 = z;
        i5 = i2 & 32;
        if (i5 != 0) {
            i22 |= 196608;
        } else if ((i & 196608) == 0) {
            if (uu5Var.h(z2)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i22 |= i6;
        }
        i7 = i2 & 64;
        if (i7 != 0) {
            i22 |= 1572864;
            k3bVar2 = k3bVar;
        } else {
            k3bVar2 = k3bVar;
            if ((i & 1572864) == 0) {
                if (uu5Var.g(k3bVar2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i22 |= i8;
            }
        }
        i9 = i2 & 128;
        i10 = i22;
        if (i9 != 0) {
            i10 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (uu5Var.i(gt5Var)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i10 |= i11;
        }
        i12 = i10;
        if ((i12 & 4793491) != 4793490) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i12 & 1, z4)) {
            if (i23 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var;
            }
            dvfVar = dvf.t;
            if (i24 != 0) {
                mx6Var2 = dvfVar;
            } else {
                mx6Var2 = mx6Var2;
            }
            if (i3 != 0) {
                z3 = false;
            }
            if (i5 != 0) {
                z7 = true;
            } else {
                z7 = z2;
            }
            if (i7 != 0) {
                k3bVar4 = null;
            } else {
                k3bVar4 = k3bVar2;
            }
            if (i9 != 0) {
                gt5Var3 = null;
            } else {
                gt5Var3 = gt5Var;
            }
            if ((i12 & 14) == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            if ((i12 & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z8 | z9;
            objT = uu5Var.T();
            Object obj10 = a13.a;
            if (z10) {
                v2Var2 = v2Var;
                if (v2Var2.b() <= 150) {
                    i13 = i12;
                    collection = dvfVar;
                    sr9Var4 = sr9Var3;
                    z11 = z7;
                    k3bVar5 = k3bVar4;
                    objT = new k3b(v2Var, mx6Var2);
                } else {
                    i13 = i12;
                    arrayList = new ArrayList(rl2.t0(v2Var, 10));
                    it = v2Var.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Double.valueOf(((gvc) it.next()).b));
                        k3bVar4 = k3bVar4;
                        z7 = z7;
                    }
                    z11 = z7;
                    k3bVar5 = k3bVar4;
                    Set setC6 = ql2.C1(h0(arrayList));
                    setC6.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.a1(arrayList)))));
                    setC6.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.W0(arrayList)))));
                    u47 u47VarE6 = bn1.E(v2Var);
                    arrayList2 = new ArrayList();
                    it2 = u47VarE6.iterator();
                    while (true) {
                        t47Var = (t47) it2;
                        if (!t47Var.u) {
                            break;
                            break;
                        } else {
                            next = t47Var.next();
                            if (((gvc) v2Var.get(((Number) next).intValue())).d != null) {
                                arrayList2.add(next);
                            }
                        }
                    }
                    if (arrayList2.size() > 150) {
                        arrayList6 = new ArrayList(rl2.t0(arrayList2, 10));
                        size2 = arrayList2.size();
                        i19 = 0;
                        while (i19 < size2) {
                            Object obj11 = arrayList2.get(i19);
                            i19++;
                            sr9 sr9Var16 = sr9Var3;
                            Double d13 = ((gvc) v2Var.get(((Number) obj11).intValue())).d;
                            d13.getClass();
                            arrayList6.add(d13);
                            sr9Var3 = sr9Var16;
                        }
                        sr9Var4 = sr9Var3;
                        List listH5 = h0(arrayList6);
                        arrayList7 = new ArrayList(rl2.t0(listH5, 10));
                        it5 = listH5.iterator();
                        while (it5.hasNext()) {
                            arrayList7.add(Integer.valueOf(((Number) arrayList2.get(((Number) it5.next()).intValue())).intValue()));
                        }
                        arrayList2 = arrayList7;
                    } else {
                        sr9Var4 = sr9Var3;
                    }
                    vl2.x0(setC6, arrayList2);
                    listM1 = ql2.m1(setC6);
                    arrayList3 = new ArrayList(rl2.t0(listM1, 10));
                    it3 = listM1.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add((gvc) v2Var.get(((Number) it3.next()).intValue()));
                    }
                    v2VarK0 = ayc.k0(arrayList3);
                    it4 = mx6Var2.iterator();
                    i14 = 0;
                    while (it4.hasNext()) {
                        i14 += ((dvc) it4.next()).b;
                    }
                    if (i14 != v2Var2.b()) {
                        objT = new k3b(v2VarK0, dvfVar);
                        collection = dvfVar;
                    } else {
                        arrayList4 = new ArrayList(rl2.t0(mx6Var2, 10));
                        i15 = 0;
                        i16 = 0;
                        while (r7.hasNext()) {
                            i15 += dvcVar.b;
                            dvf dvfVar7 = dvfVar;
                            i18 = 0;
                            while (i16 < listM1.size()) {
                                i18++;
                                i16++;
                            }
                            arrayList4.add(new dvc(dvcVar.a, i18));
                            dvfVar = dvfVar7;
                        }
                        collection = dvfVar;
                        arrayList5 = new ArrayList();
                        size = arrayList4.size();
                        i17 = 0;
                        while (i17 < size) {
                            obj = arrayList4.get(i17);
                            i17++;
                            if (((dvc) obj).b > 0) {
                                arrayList5.add(obj);
                            }
                        }
                        objT = new k3b(v2VarK0, ayc.k0(arrayList5));
                    }
                }
                uu5Var.t0(objT);
            } else {
                v2Var2 = v2Var;
                if (v2Var2.b() <= 150) {
                    i13 = i12;
                    collection = dvfVar;
                    sr9Var4 = sr9Var3;
                    z11 = z7;
                    k3bVar5 = k3bVar4;
                    objT = new k3b(v2Var, mx6Var2);
                } else {
                    i13 = i12;
                    arrayList = new ArrayList(rl2.t0(v2Var, 10));
                    it = v2Var.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Double.valueOf(((gvc) it.next()).b));
                        k3bVar4 = k3bVar4;
                        z7 = z7;
                    }
                    z11 = z7;
                    k3bVar5 = k3bVar4;
                    Set setC7 = ql2.C1(h0(arrayList));
                    setC7.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.a1(arrayList)))));
                    setC7.add(Integer.valueOf(arrayList.indexOf(Double.valueOf(ql2.W0(arrayList)))));
                    u47 u47VarE7 = bn1.E(v2Var);
                    arrayList2 = new ArrayList();
                    it2 = u47VarE7.iterator();
                    while (true) {
                        t47Var = (t47) it2;
                        if (!t47Var.u) {
                            break;
                            break;
                        } else {
                            next = t47Var.next();
                            if (((gvc) v2Var.get(((Number) next).intValue())).d != null) {
                                arrayList2.add(next);
                            }
                        }
                    }
                    if (arrayList2.size() > 150) {
                        arrayList6 = new ArrayList(rl2.t0(arrayList2, 10));
                        size2 = arrayList2.size();
                        i19 = 0;
                        while (i19 < size2) {
                            Object obj12 = arrayList2.get(i19);
                            i19++;
                            sr9 sr9Var17 = sr9Var3;
                            Double d14 = ((gvc) v2Var.get(((Number) obj12).intValue())).d;
                            d14.getClass();
                            arrayList6.add(d14);
                            sr9Var3 = sr9Var17;
                        }
                        sr9Var4 = sr9Var3;
                        List listH6 = h0(arrayList6);
                        arrayList7 = new ArrayList(rl2.t0(listH6, 10));
                        it5 = listH6.iterator();
                        while (it5.hasNext()) {
                            arrayList7.add(Integer.valueOf(((Number) arrayList2.get(((Number) it5.next()).intValue())).intValue()));
                        }
                        arrayList2 = arrayList7;
                    } else {
                        sr9Var4 = sr9Var3;
                    }
                    vl2.x0(setC7, arrayList2);
                    listM1 = ql2.m1(setC7);
                    arrayList3 = new ArrayList(rl2.t0(listM1, 10));
                    it3 = listM1.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add((gvc) v2Var.get(((Number) it3.next()).intValue()));
                    }
                    v2VarK0 = ayc.k0(arrayList3);
                    it4 = mx6Var2.iterator();
                    i14 = 0;
                    while (it4.hasNext()) {
                        i14 += ((dvc) it4.next()).b;
                    }
                    if (i14 != v2Var2.b()) {
                        objT = new k3b(v2VarK0, dvfVar);
                        collection = dvfVar;
                    } else {
                        arrayList4 = new ArrayList(rl2.t0(mx6Var2, 10));
                        i15 = 0;
                        i16 = 0;
                        while (r7.hasNext()) {
                            i15 += dvcVar.b;
                            dvf dvfVar8 = dvfVar;
                            i18 = 0;
                            while (i16 < listM1.size()) {
                                i18++;
                                i16++;
                            }
                            arrayList4.add(new dvc(dvcVar.a, i18));
                            dvfVar = dvfVar8;
                        }
                        collection = dvfVar;
                        arrayList5 = new ArrayList();
                        size = arrayList4.size();
                        i17 = 0;
                        while (i17 < size) {
                            obj = arrayList4.get(i17);
                            i17++;
                            if (((dvc) obj).b > 0) {
                                arrayList5.add(obj);
                            }
                        }
                        objT = new k3b(v2VarK0, ayc.k0(arrayList5));
                    }
                }
                uu5Var.t0(objT);
            }
            k3b k3bVar14 = (k3b) objT;
            mx6Var4 = (mx6) k3bVar14.q;
            collection2 = (mx6) k3bVar14.t;
            zG = uu5Var.g(mx6Var4);
            objT2 = uu5Var.T();
            if (zG) {
                if (((k0) mx6Var4).b() < 2) {
                    objT2 = null;
                    mx6Var2 = mx6Var2;
                    gt5Var4 = gt5Var3;
                } else {
                    arrayList8 = new ArrayList(rl2.t0(mx6Var4, 10));
                    it6 = mx6Var4.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(Double.valueOf(((gvc) it6.next()).b));
                    }
                    arrayList9 = new ArrayList();
                    it7 = mx6Var4.iterator();
                    while (it7.hasNext()) {
                        d7 = ((gvc) it7.next()).d;
                        if (d7 != null) {
                            arrayList9.add(d7);
                        }
                    }
                    double dA6 = ql2.a1(arrayList8);
                    it8 = arrayList9.iterator();
                    if (it8.hasNext()) {
                        gt5Var4 = gt5Var3;
                        dValueOf = null;
                    } else {
                        dDoubleValue = ((Number) it8.next()).doubleValue();
                        while (it8.hasNext()) {
                            dDoubleValue = Math.min(dDoubleValue, ((Number) it8.next()).doubleValue());
                            gt5Var3 = gt5Var3;
                        }
                        gt5Var4 = gt5Var3;
                        dValueOf = Double.valueOf(dDoubleValue);
                    }
                    if (dValueOf != null) {
                        dDoubleValue2 = dValueOf.doubleValue();
                    } else {
                        dDoubleValue2 = Double.MAX_VALUE;
                    }
                    double dMin6 = Math.min(dA6, dDoubleValue2);
                    double dW5 = ql2.W0(arrayList8);
                    it9 = arrayList9.iterator();
                    if (it9.hasNext()) {
                        dValueOf2 = null;
                    } else {
                        dDoubleValue3 = ((Number) it9.next()).doubleValue();
                        while (it9.hasNext()) {
                            dDoubleValue3 = Math.max(dDoubleValue3, ((Number) it9.next()).doubleValue());
                            it9 = it9;
                        }
                        dValueOf2 = Double.valueOf(dDoubleValue3);
                    }
                    if (dValueOf2 != null) {
                        dDoubleValue4 = dValueOf2.doubleValue();
                    } else {
                        dDoubleValue4 = Double.MIN_VALUE;
                    }
                    double dMax6 = Math.max(dW5, dDoubleValue4);
                    d2 = (dMax6 - dMin6) * 0.25d;
                    if (d2 < 0.4d) {
                        d2 = 0.4d;
                    }
                    int iIndexOf11 = arrayList8.indexOf(Double.valueOf(ql2.a1(arrayList8)));
                    int iIndexOf12 = arrayList8.indexOf(Double.valueOf(ql2.W0(arrayList8)));
                    d3 = dMin6 - d2;
                    if (d3 < 0.0d) {
                        d4 = 0.0d;
                    } else {
                        d4 = d3;
                    }
                    d5 = dMax6 + d2;
                    if (d5 > 10.0d) {
                        d6 = 10.0d;
                    } else {
                        d6 = d5;
                    }
                    objT2 = new evc(mx6Var4, iIndexOf11, iIndexOf12, d4, d6, !arrayList9.isEmpty());
                }
                uu5Var.t0(objT2);
            } else {
                if (((k0) mx6Var4).b() < 2) {
                    objT2 = null;
                    mx6Var2 = mx6Var2;
                    gt5Var4 = gt5Var3;
                } else {
                    arrayList8 = new ArrayList(rl2.t0(mx6Var4, 10));
                    it6 = mx6Var4.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(Double.valueOf(((gvc) it6.next()).b));
                    }
                    arrayList9 = new ArrayList();
                    it7 = mx6Var4.iterator();
                    while (it7.hasNext()) {
                        d7 = ((gvc) it7.next()).d;
                        if (d7 != null) {
                            arrayList9.add(d7);
                        }
                    }
                    double dA7 = ql2.a1(arrayList8);
                    it8 = arrayList9.iterator();
                    if (it8.hasNext()) {
                        gt5Var4 = gt5Var3;
                        dValueOf = null;
                    } else {
                        dDoubleValue = ((Number) it8.next()).doubleValue();
                        while (it8.hasNext()) {
                            dDoubleValue = Math.min(dDoubleValue, ((Number) it8.next()).doubleValue());
                            gt5Var3 = gt5Var3;
                        }
                        gt5Var4 = gt5Var3;
                        dValueOf = Double.valueOf(dDoubleValue);
                    }
                    if (dValueOf != null) {
                        dDoubleValue2 = dValueOf.doubleValue();
                    } else {
                        dDoubleValue2 = Double.MAX_VALUE;
                    }
                    double dMin7 = Math.min(dA7, dDoubleValue2);
                    double dW6 = ql2.W0(arrayList8);
                    it9 = arrayList9.iterator();
                    if (it9.hasNext()) {
                        dValueOf2 = null;
                    } else {
                        dDoubleValue3 = ((Number) it9.next()).doubleValue();
                        while (it9.hasNext()) {
                            dDoubleValue3 = Math.max(dDoubleValue3, ((Number) it9.next()).doubleValue());
                            it9 = it9;
                        }
                        dValueOf2 = Double.valueOf(dDoubleValue3);
                    }
                    if (dValueOf2 != null) {
                        dDoubleValue4 = dValueOf2.doubleValue();
                    } else {
                        dDoubleValue4 = Double.MIN_VALUE;
                    }
                    double dMax7 = Math.max(dW6, dDoubleValue4);
                    d2 = (dMax7 - dMin7) * 0.25d;
                    if (d2 < 0.4d) {
                        d2 = 0.4d;
                    }
                    int iIndexOf13 = arrayList8.indexOf(Double.valueOf(ql2.a1(arrayList8)));
                    int iIndexOf14 = arrayList8.indexOf(Double.valueOf(ql2.W0(arrayList8)));
                    d3 = dMin7 - d2;
                    if (d3 < 0.0d) {
                        d4 = 0.0d;
                    } else {
                        d4 = d3;
                    }
                    d5 = dMax7 + d2;
                    if (d5 > 10.0d) {
                        d6 = 10.0d;
                    } else {
                        d6 = d5;
                    }
                    objT2 = new evc(mx6Var4, iIndexOf13, iIndexOf14, d4, d6, !arrayList9.isEmpty());
                }
                uu5Var.t0(objT2);
            }
            evcVar = (evc) objT2;
            if (evcVar == null) {
                f0dVarW2 = uu5Var.w();
                if (f0dVarW2 != null) {
                    final byte b9 = 0;
                    final gt5 gt5Var12 = gt5Var4;
                    final k3b k3bVar15 = k3bVar5;
                    final mx6 mx6Var11 = mx6Var2;
                    final boolean z115 = z3;
                    final boolean z116 = z11;
                    final sr9 sr9Var18 = sr9Var4;
                    f0dVarW2.d = new ut5() { // from class: hvc
                        @Override // defpackage.ut5
                        public final Object p(Object obj13, Object obj14) {
                            byte b10 = b9;
                            woi woiVar = woi.a;
                            int i25 = i;
                            switch (b10) {
                                case 0:
                                    ((Integer) obj14).getClass();
                                    int iK = nal.K(i25 | 1);
                                    aab.e(v2Var, str, sr9Var18, mx6Var11, z115, z116, k3bVar15, gt5Var12, (uu5) obj13, iK, i2);
                                    break;
                                default:
                                    ((Integer) obj14).getClass();
                                    int iK2 = nal.K(i25 | 1);
                                    aab.e(v2Var, str, sr9Var18, mx6Var11, z115, z116, k3bVar15, gt5Var12, (uu5) obj13, iK2, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            gt5Var5 = gt5Var4;
            k3bVar6 = k3bVar5;
            z12 = z3;
            sr9 sr9Var19 = sr9Var4;
            zG2 = uu5Var.g(mx6Var4);
            objT3 = uu5Var.T();
            if (zG2) {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            } else {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            }
            e4aVar = (e4a) objT3;
            if (gt5Var5 == null) {
                numValueOf = (Integer) e4aVar.getValue();
                z13 = z12;
                k3bVar7 = k3bVar6;
            } else {
                if (k3bVar6 != null) {
                    int iIntValue7 = ((Number) k3bVar6.q).intValue();
                    int iIntValue8 = ((Number) k3bVar6.t).intValue();
                    it10 = mx6Var4.iterator();
                    i20 = 0;
                    while (true) {
                        if (it10.hasNext()) {
                            z13 = z12;
                            k3bVar7 = k3bVar6;
                            i20 = -1;
                            break;
                        }
                        z13 = z12;
                        gvc gvcVar4 = (gvc) it10.next();
                        k3bVar7 = k3bVar6;
                        num = gvcVar4.e;
                        if (num == null) {
                        }
                        i20++;
                        z12 = z13;
                        k3bVar6 = k3bVar7;
                    }
                    numValueOf = Integer.valueOf(i20);
                    if (i20 < 0) {
                    }
                } else {
                    z13 = z12;
                    k3bVar7 = k3bVar6;
                }
                numValueOf = null;
            }
            if ((i13 & 29360128) == 8388608) {
                z14 = true;
            } else {
                z14 = false;
            }
            zG3 = z14 | uu5Var.g(e4aVar) | uu5Var.g(mx6Var4);
            objT4 = uu5Var.T();
            b2 = 6;
            if (zG3) {
                objT4 = new qxb(gt5Var5, e4aVar, mx6Var4, b2);
                uu5Var.t0(objT4);
            } else {
                objT4 = new qxb(gt5Var5, e4aVar, mx6Var4, b2);
                uu5Var.t0(objT4);
            }
            gt5 gt5Var13 = (gt5) objT4;
            zG4 = uu5Var.g(collection2) | uu5Var.g(mx6Var4);
            objT5 = uu5Var.T();
            if (zG4) {
                if (((k0) collection2).b() >= 2) {
                    it11 = collection2.iterator();
                    i21 = 0;
                    while (it11.hasNext()) {
                        i21 += ((dvc) it11.next()).b;
                    }
                    if (i21 != ((k0) mx6Var4).b()) {
                        collection2 = null;
                    }
                } else {
                    collection2 = null;
                }
                if (collection2 == null) {
                    collection2 = collection;
                }
                uu5Var.t0(collection2);
                objT5 = collection2;
            } else {
                if (((k0) collection2).b() >= 2) {
                    it11 = collection2.iterator();
                    i21 = 0;
                    while (it11.hasNext()) {
                        i21 += ((dvc) it11.next()).b;
                    }
                    if (i21 != ((k0) mx6Var4).b()) {
                        collection2 = null;
                    }
                } else {
                    collection2 = null;
                }
                if (collection2 == null) {
                    collection2 = collection;
                }
                uu5Var.t0(collection2);
                objT5 = collection2;
            }
            mx6 mx6Var12 = (mx6) objT5;
            sr9 sr9VarH3 = leg.H0(ttf.f(sr9Var19, 1.0f), 16.0f, 0.0f, 2);
            bo2 bo2VarA4 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarH3);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA4);
            tl8.P(akd.x, uu5Var, scbVarM4);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF3);
            if (z11) {
                uu5Var.i0(1851046235);
                d((i13 >> 3) & 14, uu5Var, str);
                z15 = false;
            } else {
                z15 = false;
                uu5Var.i0(1547889191);
            }
            uu5Var.r(z15);
            boolean z117 = z13;
            s6e.l(z117, null, v2Var, false, ul8.N(-151995432, new ivc(evcVar, mx6Var12, numValueOf, gt5Var13), uu5Var), uu5Var, ((i13 >> 12) & 14) | 24576 | ((i13 << 6) & 896), 10);
            uu5Var.r(true);
            k3bVar3 = k3bVar7;
            z6 = z117;
            sr9Var2 = sr9Var19;
            gt5Var2 = gt5Var5;
            z5 = z11;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z5 = z2;
            gt5Var2 = gt5Var;
            k3bVar3 = k3bVar2;
            z6 = z3;
        }
        mx6Var3 = mx6Var2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b10 = 1;
            f0dVarW.d = new ut5() { // from class: hvc
                @Override // defpackage.ut5
                public final Object p(Object obj13, Object obj14) {
                    byte b11 = b10;
                    woi woiVar = woi.a;
                    int i25 = i;
                    switch (b11) {
                        case 0:
                            ((Integer) obj14).getClass();
                            int iK = nal.K(i25 | 1);
                            aab.e(v2Var, str, sr9Var2, mx6Var3, z6, z5, k3bVar3, gt5Var2, (uu5) obj13, iK, i2);
                            break;
                        default:
                            ((Integer) obj14).getClass();
                            int iK2 = nal.K(i25 | 1);
                            aab.e(v2Var, str, sr9Var2, mx6Var3, z6, z5, k3bVar3, gt5Var2, (uu5) obj13, iK2, i2);
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final jw6 e0() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.PlayCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(10.0f, 16.5f, 6.0f, -4.5f);
        q6bVarJ.i(-6.0f, -4.5f);
        q6bVarJ.c();
        q6bVarJ.j(12.0f, 2.0f);
        q6bVarJ.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        q6bVarJ.m(4.48f, 10.0f, 10.0f, 10.0f);
        q6bVarJ.m(10.0f, -4.48f, 10.0f, -10.0f);
        q6bVarJ.l(17.52f, 2.0f, 12.0f, 2.0f);
        q6bVarJ.c();
        q6bVarJ.j(12.0f, 20.0f);
        q6bVarJ.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        q6bVarJ.m(3.59f, -8.0f, 8.0f, -8.0f);
        q6bVarJ.m(8.0f, 3.59f, 8.0f, 8.0f);
        q6bVarJ.m(-3.59f, 8.0f, -8.0f, 8.0f);
        q6bVarJ.c();
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final void f(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(306081515);
        int i2 = i | (uu5Var2.i(et5Var) ? 4 : 2) | 48;
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(m26.m(pr9Var, et5Var, false, false, uu5Var2, 6), 12.0f, 8.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            jw6 jw6VarC = h8e.C();
            sr9 sr9VarP = ttf.p(pr9Var, 16.0f);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarC, null, sr9VarP, ((pl8) uu5Var2.k(zk4Var)).a.q, uu5Var, 432, 0);
            ayc.k(uu5Var, ttf.t(pr9Var, 6.0f));
            r4h.b(ual.d0(R.string.create_list, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.m, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xf(et5Var, sr9Var2, i, (byte) 8);
        }
    }

    public static final jw6 f0() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Outlined.Reply", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(10.0f, 9.0f));
        arrayList.add(new k7b(5.0f));
        arrayList.add(new e7b(-7.0f, 7.0f));
        arrayList.add(new e7b(7.0f, 7.0f));
        arrayList.add(new j7b(-4.1f));
        arrayList.add(new c7b(5.0f, 0.0f, 8.5f, 1.6f, 11.0f, 5.1f));
        arrayList.add(new c7b(-1.0f, -5.0f, -4.0f, -10.0f, -11.0f, -11.0f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final void g(final boolean z, k24 k24Var, int i, boolean z2, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, final int i2) {
        int i3;
        sr9 sr9Var2;
        final gt5 gt5Var2;
        final boolean z3;
        final int i4;
        final k24 k24Var2;
        uu5Var.k0(1015843480);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.e(k24Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.h(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            sr9Var2 = sr9Var;
            q6d q6dVar = new q6d(k24Var, i, z2, gt5Var, sr9Var2);
            k24Var2 = k24Var;
            i4 = i;
            z3 = z2;
            gt5Var2 = gt5Var;
            f8d.a(z, sr9VarF, ul8.N(-1898592553, q6dVar, uu5Var), uu5Var, (i3 & 14) | 432);
        } else {
            sr9Var2 = sr9Var;
            gt5Var2 = gt5Var;
            z3 = z2;
            i4 = i;
            k24Var2 = k24Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final sr9 sr9Var3 = sr9Var2;
            f0dVarW.d = new ut5() { // from class: p6d
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    aab.g(z, k24Var2, i4, z3, gt5Var2, sr9Var3, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void g0(ual ualVar, Context context, Serializable serializable) {
        ualVar.getClass();
        context.getClass();
        try {
            ualVar.P(serializable, null);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, R.string.file_picker_unavailable, 1).show();
        }
    }

    public static final void h(k24 k24Var, int i, boolean z, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        int i3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-561410335);
        int i4 = i2 | (uu5Var2.e(k24Var.ordinal()) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192);
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            float f = z ? 1.0f : 0.45f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 8.0f, 1);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarP = ttf.p(sr9Var, 48.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarP);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            jw6 jw6VarH0 = cz1.h0();
            String strD0 = ual.d0(R.string.cd_reorder, uu5Var2);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarH0, strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 0, 4);
            uu5Var2.r(true);
            switch (k24Var.ordinal()) {
                case 0:
                    i3 = R.string.ratings;
                    break;
                case 1:
                    i3 = R.string.where_to_watch;
                    break;
                case 2:
                    i3 = R.string.next_episode;
                    break;
                case 3:
                    i3 = R.string.community_ratings;
                    break;
                case 4:
                    i3 = R.string.cast_and_crew;
                    break;
                case 5:
                    i3 = R.string.seasons;
                    break;
                case 6:
                    i3 = R.string.related_titles;
                    break;
                case 7:
                    i3 = R.string.more_like_this;
                    break;
                case 8:
                    i3 = R.string.videos;
                    break;
                case 9:
                    i3 = R.string.images;
                    break;
                case 10:
                    i3 = R.string.detail_in_lists;
                    break;
                default:
                    qp3.c();
                    return;
            }
            String strD1 = ual.d0(i3, uu5Var2);
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.j;
            r4h.b(strD1, h8e.k(leg.J0(new xj7(1.0f, true), 12.0f, 0.0f, 0.0f, 0.0f, 14), f), ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
            r4h.b(bjb.C(i, "#"), h8e.k(leg.J0(pr9Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), f), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 0, 0, 131064);
            lt4.g(z, gt5Var, null, false, uu5Var, (i4 >> 6) & 126, 12);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q6d(k24Var, i, z, gt5Var, sr9Var, i2);
        }
    }

    public static final List h0(ArrayList arrayList) {
        int i;
        double d2;
        double dDoubleValue;
        int size = arrayList.size();
        if (150 >= size) {
            return ql2.y1(bn1.E(arrayList));
        }
        double d3 = ((double) (size - 2)) / 148.0d;
        ArrayList arrayList2 = new ArrayList(150);
        int i2 = 0;
        arrayList2.add(0);
        int i3 = 0;
        while (i2 < 148) {
            int i4 = ((int) (((double) i2) * d3)) + 1;
            int i5 = i2 + 1;
            int i6 = ((int) (((double) i5) * d3)) + 1;
            int i7 = size - 1;
            if (i6 > i7) {
                i6 = i7;
            }
            int i8 = ((int) (((double) (i2 + 2)) * d3)) + 1;
            if (i8 > size) {
                i8 = size;
            }
            int i9 = i8 - i6;
            if (i9 > 0) {
                double d4 = 0.0d;
                int i10 = i6;
                double dDoubleValue2 = 0.0d;
                while (true) {
                    i = size;
                    if (i10 >= i8) {
                        break;
                    }
                    d4 += (double) i10;
                    dDoubleValue2 += ((Number) arrayList.get(i10)).doubleValue();
                    i10++;
                    size = i;
                    i8 = i8;
                }
                double d5 = i9;
                d2 = d4 / d5;
                dDoubleValue = dDoubleValue2 / d5;
            } else {
                i = size;
                d2 = i7;
                dDoubleValue = ((Number) arrayList.get(i7)).doubleValue();
            }
            double dAbs = -1.0d;
            for (int i11 = i4; i11 < i6; i11++) {
                double d6 = dAbs;
                dAbs = Math.abs(((((Number) arrayList.get(i11)).doubleValue() - ((Number) arrayList.get(i3)).doubleValue()) * (((double) i3) - d2)) - ((dDoubleValue - ((Number) arrayList.get(i3)).doubleValue()) * ((double) (i3 - i11))));
                if (dAbs > d6) {
                    i4 = i11;
                } else {
                    dAbs = d6;
                }
            }
            arrayList2.add(Integer.valueOf(i4));
            i3 = i4;
            i2 = i5;
            size = i;
        }
        arrayList2.add(Integer.valueOf(size - 1));
        return arrayList2;
    }

    public static final void i(String str, Double d2, Double d3, ut5 ut5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-773649256);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.g(d2) ? 32 : 16) | (uu5Var.g(d3) ? 256 : 128) | (uu5Var.i(ut5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            List list = zwf.c;
            uu5Var.i0(-447584928);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new fqc(null, null, gq4.g0(q6e.E(((jvf) it.next()).a), null, uu5Var, 48)));
            }
            uu5Var.r(false);
            in4.c((i2 & 14) | 384, ul8.N(-352201224, new czb((Object) arrayList, (Object) d2, (Object) d3, (Object) list, (Object) ut5Var, (byte) 10), uu5Var), uu5Var, null, str);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uc5(str, d2, d3, ut5Var, i, (byte) 1);
        }
    }

    public static sr9 i0(sr9 sr9Var, mw mwVar) {
        return sr9Var.K(new emb(mwVar));
    }

    public static final void j(ik4 ik4Var, boolean z, et5 et5Var, et5 et5Var2, gt5 gt5Var, et5 et5Var3, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var4;
        gt5 gt5Var2;
        et5 et5Var5;
        ik4Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        gt5Var.getClass();
        et5Var3.getClass();
        uu5Var.k0(-683341728);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(ik4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            et5Var4 = et5Var;
            i2 |= uu5Var.i(et5Var4) ? 256 : 128;
        } else {
            et5Var4 = et5Var;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            gt5Var2 = gt5Var;
            i2 |= uu5Var.i(gt5Var2) ? 16384 : 8192;
        } else {
            gt5Var2 = gt5Var;
        }
        if ((196608 & i) == 0) {
            et5Var5 = et5Var3;
            i2 |= uu5Var.i(et5Var5) ? 131072 : 65536;
        } else {
            et5Var5 = et5Var3;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var);
            }
            ck5 ck5Var = (ck5) objT;
            e1g e1gVar = (e1g) uu5Var.k(x13.m);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z2 = (i2 & 112) == 32;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new o12(z, ck5Var, null, (byte) 5);
                uu5Var.t0(objT2);
            }
            int i3 = (i2 >> 3) & 14;
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(sr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new nwb((byte) 15);
                uu5Var.t0(objT3);
            }
            rn3.b(boolValueOf2, sr9VarF, (gt5) objT3, null, "droppedSearchTransition", null, ul8.N(-1002550265, new w31((Object) ik4Var, gt5Var2, e1gVar, et5Var5, et5Var2, ck5Var, (Object) cz2Var, (qt5) et5Var4, (byte) 5), uu5Var), uu5Var, i3 | 1597872, 40);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ek9(ik4Var, z, et5Var, et5Var2, gt5Var, et5Var3, sr9Var, cz2Var, i);
        }
    }

    public static final Long j0(Long l, ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayListF1 = ql2.f1(ql2.f1(bn1.P(l), arrayList), arrayList2);
        ArrayList arrayList3 = new ArrayList();
        int size = arrayListF1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListF1.get(i);
            i++;
            if (((Number) obj).longValue() > 0) {
                arrayList3.add(obj);
            }
        }
        return (Long) ql2.Z0(arrayList3);
    }

    public static final void k(ik4 ik4Var, boolean z, et5 et5Var, et5 et5Var2, gt5 gt5Var, et5 et5Var3, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        ik4Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        gt5Var.getClass();
        et5Var3.getClass();
        uu5Var.k0(1310695747);
        int i2 = i | (uu5Var.g(ik4Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(et5Var3) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            j(ik4Var, z, et5Var, et5Var2, gt5Var, et5Var3, sr9Var, cz2Var, uu5Var, i2 & 33554430);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zr3(ik4Var, z, et5Var, et5Var2, gt5Var, et5Var3, sr9Var, cz2Var, i);
        }
    }

    public static final syb k0(v2 v2Var, wv0 wv0Var) {
        boolean z;
        v2Var.getClass();
        wv0Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : v2Var) {
            if (((hw0) obj).b()) {
                arrayList.add(obj);
            }
        }
        List listN1 = ql2.n1(arrayList, new s7(new s7(wv0Var, (byte) 21), (byte) 22));
        ArrayList arrayList2 = new ArrayList(rl2.t0(listN1, 10));
        Iterator it = listN1.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            hw0 hw0Var = (hw0) it.next();
            wv0 wv0Var2 = hw0Var.a;
            String str = hw0Var.h;
            if (wv0Var2 != wv0Var) {
                z = false;
            }
            arrayList2.add(new pyb(wv0Var2, str, z, yg7.I(str)));
        }
        mx6 mx6VarH0 = ayc.h0(arrayList2);
        if (v2Var.isEmpty()) {
            z = false;
        } else {
            Iterator<E> it2 = v2Var.iterator();
            while (it2.hasNext()) {
                if (!((hw0) it2.next()).b()) {
                }
            }
            z = false;
        }
        return new syb(mx6VarH0, z);
    }

    public static final void l(int i, et5 et5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        sr9 sr9Var2;
        uu5Var.k0(-2108610337);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | 384;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9Var2 = pr9.q;
            ick.g(et5Var, ttf.p(sr9Var2, 40.0f), false, null, null, null, ul8.N(-1872702595, new x10((byte) 14, z), uu5Var), uu5Var, ((i2 >> 3) & 14) | 1572864, 60);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e24(z, et5Var, sr9Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    public static final oj8 l0(pl3 pl3Var) {
        beg begVar;
        String str;
        pl3Var.getClass();
        JSONObject jSONObjectOptJSONObject = pl3Var.B.optJSONObject("subscriber");
        if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.isNull("subscriber_attributes")) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("subscriber_attributes");
            if (jSONObjectOptJSONObject2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next);
                    if (jSONObjectOptJSONObject3 != null) {
                        next.getClass();
                        Object objOpt = jSONObjectOptJSONObject3.opt("value");
                        if (objOpt == null || objOpt.equals(JSONObject.NULL)) {
                            str = null;
                        } else if (objOpt instanceof String) {
                            str = (String) objOpt;
                        } else {
                            begVar = null;
                        }
                        Object objOpt2 = jSONObjectOptJSONObject3.opt("updated_at_ms");
                        Number number = objOpt2 instanceof Number ? (Number) objOpt2 : null;
                        if (number != null) {
                            begVar = new beg(q6e.G(next), str, new Date(number.longValue()), true);
                        } else {
                            begVar = null;
                        }
                    } else {
                        begVar = null;
                    }
                    if (begVar != null) {
                        linkedHashMap.put(next, begVar);
                    } else {
                        linkedHashSet.add(next);
                    }
                }
                if (!linkedHashSet.isEmpty()) {
                    se8 se8Var = se8.WARN;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.w(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), String.format("Some subscriber attributes in CustomerInfo couldn't be read, so their cached values were left as they are: %s", Arrays.copyOf(new Object[]{ql2.m1(linkedHashSet)}, 1)));
                    }
                }
                return new oj8(linkedHashMap, linkedHashSet, (byte) 24);
            }
            se8 se8Var2 = se8.WARN;
            if (m23.a.compareTo(se8Var2) <= 0) {
                Log.w("[Purchases] - " + se8Var2.name(), "The subscriber attributes in CustomerInfo couldn't be read, so the cached ones were left as they are.");
            }
        }
        return null;
    }

    public static final void m(rld rldVar, xld xldVar, uu5 uu5Var, int i) {
        xld xldVar2;
        uu5 uu5Var2;
        uu5Var.k0(264586164);
        int i2 = (uu5Var.i(rldVar) ? 4 : 2) | i | (uu5Var.i(xldVar) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            omd omdVar = rldVar.c;
            String strD0 = ual.d0(R.string.filter_all, uu5Var);
            boolean z = omdVar.a == nmd.v;
            uu5Var.i0(864244680);
            List<k3b> list = z ? mc5.i : mc5.h;
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            for (k3b k3bVar : list) {
                lra.A((String) k3bVar.q, ual.d0(((Number) k3bVar.t).intValue(), uu5Var), arrayList);
            }
            uu5Var.r(false);
            mx6<ha4> mx6Var = rldVar.d;
            ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var, 10));
            for (ha4 ha4Var : mx6Var) {
                lra.A(ha4Var.a, ha4Var.b, arrayList2);
            }
            uu5Var.i0(864250472);
            List<k3b> list2 = mc5.f;
            ArrayList arrayList3 = new ArrayList(rl2.t0(list2, 10));
            for (k3b k3bVar2 : list2) {
                lra.A((String) k3bVar2.q, ual.d0(((Number) k3bVar2.t).intValue(), uu5Var), arrayList3);
            }
            uu5Var.r(false);
            uu5Var.i0(864253800);
            List<k3b> list3 = mc5.g;
            ArrayList arrayList4 = new ArrayList(rl2.t0(list3, 10));
            for (k3b k3bVar3 : list3) {
                lra.A((String) k3bVar3.q, ual.d0(((Number) k3bVar3.t).intValue(), uu5Var), arrayList4);
            }
            uu5Var.r(false);
            uu5Var.i0(864257224);
            List<k3b> list4 = mc5.j;
            ArrayList arrayList5 = new ArrayList(rl2.t0(list4, 10));
            for (k3b k3bVar4 : list4) {
                lra.A((String) k3bVar4.q, ual.d0(((Number) k3bVar4.t).intValue(), uu5Var), arrayList5);
            }
            uu5Var.r(false);
            mx6<oa4> mx6Var2 = rldVar.e;
            ArrayList arrayList6 = new ArrayList(rl2.t0(mx6Var2, 10));
            for (oa4 oa4Var : mx6Var2) {
                lra.A(String.valueOf(oa4Var.a), oa4Var.b, arrayList6);
            }
            in4.e(null, ul8.N(566791829, new nld(arrayList2, omdVar, xldVar, strD0, (byte) 0), uu5Var), ul8.N(869679220, new nld(arrayList, omdVar, xldVar, strD0, (byte) 1), uu5Var), uu5Var, 432, 1);
            in4.e(null, ul8.N(506924492, new nld(arrayList4, omdVar, xldVar, strD0, (byte) 2), uu5Var), ul8.N(-476068885, new nld(arrayList3, omdVar, xldVar, strD0, (byte) 3), uu5Var), uu5Var, 432, 1);
            if (z) {
                uu5Var.i0(1023251016);
                xldVar2 = xldVar;
                uu5Var2 = uu5Var;
                in4.e(null, ul8.N(908863472, new nld(arrayList6, omdVar, xldVar, strD0, (byte) 4), uu5Var), ul8.N(-1362604273, new nld(arrayList5, omdVar, xldVar, strD0, (byte) 5), uu5Var), uu5Var2, 432, 1);
                uu5Var2.r(false);
            } else {
                xldVar2 = xldVar;
                uu5Var2 = uu5Var;
                uu5Var2.i0(1023902574);
                uu5Var2.r(false);
            }
        } else {
            xldVar2 = xldVar;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(rldVar, xldVar2, i, (byte) 23);
        }
    }

    public static final sr9 m0(sr9 sr9Var, String str, et5 et5Var, uu5 uu5Var) {
        sr9Var.getClass();
        str.getClass();
        et5Var.getClass();
        e4a e4aVarN = tl8.N(et5Var, uu5Var);
        boolean zG = uu5Var.g(e4aVarN);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (zG || objT == jy1Var) {
            objT = new aa(e4aVarN, (byte) 3);
            uu5Var.t0(objT);
        }
        sr9 sr9VarB = rjg.b(sr9Var, woi.a, (PointerInputEventHandler) objT);
        boolean zG2 = uu5Var.g(str) | uu5Var.g(e4aVarN);
        Object objT2 = uu5Var.T();
        if (zG2 || objT2 == jy1Var) {
            objT2 = new xva(str, e4aVarN, (byte) 24);
            uu5Var.t0(objT2);
        }
        return a8e.b(sr9VarB, false, (gt5) objT2);
    }

    public static final void n(et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-358922313);
        int i2 = i | (uu5Var2.i(et5Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            r4h.b(ual.d0(R.string.smart_list_filters_header, uu5Var2), new xj7(1.0f, true), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.h, uu5Var, 1572864, 0, 131004);
            uu5Var2 = uu5Var;
            rpe.y(et5Var, null, false, null, null, null, f81.T, uu5Var2, (i2 & 14) | 805306368, 510);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a6(et5Var, i, (byte) 27);
        }
    }

    public static final sr9 n0(sr9 sr9Var, float f) {
        return f == 0.0f ? sr9Var : ick.a0(sr9Var, 0.0f, 0.0f, 0.0f, 0.0f, f, null, false, 1048319);
    }

    public static final void o(int i, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        long j;
        et5Var.getClass();
        uu5Var.k0(-1360847604);
        int i3 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | 384;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            jw6 jw6VarO = dq4.o();
            String strD0 = ual.d0(R.string.calendar_filters, uu5Var);
            if (i > 0) {
                uu5Var.i0(-2104478981);
                j = ((hc2) uu5Var.k(p6h.g)).i;
            } else {
                uu5Var.i0(-2104477476);
                j = ((pl8) uu5Var.k(sl8.a)).a.s;
            }
            uu5Var.r(false);
            Integer numValueOf = Integer.valueOf(i);
            if (i <= 0) {
                numValueOf = null;
            }
            String strValueOf = numValueOf != null ? String.valueOf(numValueOf.intValue()) : null;
            sr9Var2 = pr9.q;
            J(jw6VarO, strD0, et5Var, sr9Var2, j, i, strValueOf, uu5Var, ((i3 << 3) & 8064) | ((i3 << 15) & 458752), 0);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oj3(i, et5Var, sr9Var2, i2, (byte) 2);
        }
    }

    public static final fv7 o0(uu5 uu5Var) {
        zk4 zk4Var = sl8.a;
        long j = ((pl8) uu5Var.k(zk4Var)).a.p;
        long j2 = ((pl8) uu5Var.k(zk4Var)).a.a;
        return new fv7(bn1.O(new wl2(wl2.c(0.15f, j2)), new wl2(wl2.c(0.08f, j2)), new wl2(j), new wl2(j)), null, 0L, ((long) Float.floatToRawIntBits(1200.0f)) & 4294967295L);
    }

    public static final void p(s4c s4cVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        jw6 jw6VarI;
        int i2;
        s4cVar.getClass();
        et5Var.getClass();
        uu5Var.k0(179859550);
        byte b2 = 4;
        int i3 = (uu5Var.e(s4cVar.ordinal()) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | 384;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            int iOrdinal = s4cVar.ordinal();
            if (iOrdinal == 0) {
                jw6VarI = nsh.i();
            } else {
                if (iOrdinal != 1 && iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                jw6VarI = lt4.F();
            }
            int iOrdinal2 = s4cVar.ordinal();
            if (iOrdinal2 != 0) {
                i2 = R.string.grid_view;
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    qp3.c();
                    return;
                }
            } else {
                i2 = R.string.list_view;
            }
            pr9 pr9Var = pr9.q;
            ick.g(et5Var, ttf.p(pr9Var, 40.0f), false, null, null, null, ul8.N(-58577284, new xk(jw6VarI, i2, b2), uu5Var), uu5Var, ((i3 >> 3) & 14) | 1572864, 60);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) s4cVar, (Object) et5Var, (Object) sr9Var2, i, (byte) 20);
        }
    }

    public static void p0(PopupWindow popupWindow) {
        popupWindow.setWindowLayoutType(2);
    }

    public static final void q(long j, boolean z, uu5 uu5Var, int i) {
        uu5Var.k0(-1865577706);
        int i2 = (uu5Var.f(j) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarQ = ttf.q(pr9.q, 16.0f, 8.0f);
            boolean z2 = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new c86((byte) 3, j, z);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarQ, (gt5) objT, uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gb6(j, z, i, (byte) 6);
        }
    }

    public static void q0(int i, int i2, Boolean[][] boolArr) {
        int i3;
        int length = boolArr.length;
        int i4 = -1;
        while (true) {
            int i5 = -1;
            while (true) {
                int i6 = i4 + i;
                if (i6 >= 0 && i6 < length && (i3 = i5 + i2) >= 0 && i3 < length) {
                    boolArr[i6][i3] = Boolean.valueOf((i5 >= 0 && i5 < 7 && (i4 == 0 || i4 == 6)) || (i4 >= 0 && i4 < 7 && (i5 == 0 || i5 == 6)) || (2 <= i4 && i4 < 5 && 2 <= i5 && i5 <= 4));
                }
                if (i5 == 7) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i4 == 7) {
                return;
            } else {
                i4++;
            }
        }
    }

    public static final void r(final qt7 qt7Var, final boolean z, final boolean z2, boolean z3, et5 et5Var, final et5 et5Var2, final gt5 gt5Var, final et5 et5Var3, sr9 sr9Var, final cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var4;
        qt7Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        gt5Var.getClass();
        et5Var3.getClass();
        uu5Var.k0(-1117335492);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(qt7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            et5Var4 = et5Var;
            i2 |= uu5Var.i(et5Var4) ? 16384 : 8192;
        } else {
            et5Var4 = et5Var;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.i(et5Var3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 536870912 : 268435456;
        }
        if (uu5Var.Y(i2 & 1, (306783379 & i2) != 306783378)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var);
            }
            final ck5 ck5Var = (ck5) objT;
            final e1g e1gVar = (e1g) uu5Var.k(x13.m);
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i3 = i2;
            boolean z4 = (i2 & 7168) == 2048;
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = new o12(z3, ck5Var, null, (byte) 6);
                uu5Var.t0(objT2);
            }
            int i4 = (i3 >> 9) & 14;
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(sr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            Boolean boolValueOf2 = Boolean.valueOf(z3);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new nwb((byte) 18);
                uu5Var.t0(objT3);
            }
            final et5 et5Var5 = et5Var4;
            rn3.b(boolValueOf2, sr9VarF, (gt5) objT3, null, "likedListsSearchTransition", null, ul8.N(454479011, new wt5() { // from class: q3c
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((m00) obj).getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= uu5Var2.h(zBooleanValue) ? 32 : 16;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                        pr9 pr9Var = pr9.q;
                        qt7 qt7Var2 = qt7Var;
                        et5 et5Var6 = et5Var2;
                        if (zBooleanValue) {
                            uu5Var2.i0(1647362176);
                            String str = qt7Var2.c;
                            e1g e1gVar2 = e1gVar;
                            boolean zG = uu5Var2.g(e1gVar2);
                            et5 et5Var7 = et5Var3;
                            boolean zG2 = zG | uu5Var2.g(et5Var7) | uu5Var2.g(et5Var6);
                            Object objT4 = uu5Var2.T();
                            if (zG2 || objT4 == a13.a) {
                                objT4 = new y4a(e1gVar2, et5Var7, et5Var6, (byte) 4);
                                uu5Var2.t0(objT4);
                            }
                            n7b.G(str, gt5Var, (et5) objT4, ck5Var, ual.d0(R.string.search_titles_placeholder, uu5Var2), 40.0f, ttf.f(pr9Var, 1.0f), uu5Var2, 1772544);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(1647974581);
                            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                            qg1 qg1Var = xe8.E;
                            ce0 ce0Var = jn4.a;
                            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF2);
                            u03.d.getClass();
                            uu5Var2.m0();
                            boolean z5 = uu5Var2.T;
                            za7 za7Var = ci7.l0;
                            if (z5) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            e00 e00Var = akd.y;
                            tl8.P(e00Var, uu5Var2, xhdVarA2);
                            e00 e00Var2 = akd.x;
                            tl8.P(e00Var2, uu5Var2, scbVarM2);
                            Integer numValueOf = Integer.valueOf(iHashCode2);
                            e00 e00Var3 = akd.z;
                            tl8.P(e00Var3, uu5Var2, numValueOf);
                            tl8.K(uu5Var2);
                            e00 e00Var4 = akd.w;
                            sr9 sr9VarJ0 = leg.J0(bvc.h(uu5Var2, sr9VarF1, e00Var4, 1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                            xhd xhdVarA3 = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
                            int iHashCode3 = Long.hashCode(uu5Var2.U);
                            scb scbVarM3 = uu5Var2.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarJ0);
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var, uu5Var2, xhdVarA3);
                            tl8.P(e00Var2, uu5Var2, scbVarM3);
                            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                            tl8.P(e00Var4, uu5Var2, sr9VarF3);
                            aab.P(ual.d0(aab.W(qt7Var2.a, z, z2), uu5Var2), Boolean.valueOf(qt7Var2.b == i1g.q), et5Var5, null, uu5Var2, 0);
                            uu5Var2.r(true);
                            aab.R(cz2Var, et5Var6, null, uu5Var2, 0, 4);
                            uu5Var2.r(true);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, i4 | 1597872, 40);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new n10(qt7Var, z, z2, z3, et5Var, et5Var2, gt5Var, et5Var3, sr9Var, cz2Var, i);
        }
    }

    public static final hy0 r0(j8b j8bVar) {
        return j8bVar == null ? new hy0(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null) : new hy0(m8b.Companion.serializer().e().g(j8bVar.a.ordinal()), j8bVar.b, j8bVar.c, j8bVar.d, j8bVar.e, j8bVar.f, j8bVar.g, j8bVar.h, j8bVar.i, j8bVar.j, j8bVar.k, j8bVar.l, j8bVar.m, j8bVar.n, j8bVar.o, j8bVar.p, j8bVar.q, j8bVar.r, j8bVar.s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void s(y78 y78Var, et5 et5Var, et5 et5Var2, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        boolean z;
        ?? r6;
        et5Var.getClass();
        uu5Var.k0(765000523);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(y78Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(sr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2);
            qg1 qg1Var = xe8.E;
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            int i3 = i2;
            sr9 sr9VarJ0 = leg.J0(new xj7(1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            P(ual.d0(d0(y78Var.a), uu5Var), Boolean.valueOf(y78Var.b == i1g.q), et5Var, null, uu5Var, (i3 << 3) & 896);
            byte b2 = 1;
            uu5Var.r(true);
            if (cz2Var == null) {
                uu5Var.i0(-1616890735);
                z = false;
            } else {
                z = false;
                uu5Var.i0(-1616890734);
                m26.f(null, ul8.N(-251828281, new xua(cz2Var, b2), uu5Var), uu5Var, 48, 1);
            }
            uu5Var.r(z);
            if (et5Var2 == null) {
                uu5Var.i0(-1616825077);
                uu5Var.r(z);
            } else {
                uu5Var.i0(-1616825076);
                if (((Boolean) uu5Var.k(n86.a)).booleanValue()) {
                    b3.r(8.0f, 1416328160, uu5Var, uu5Var, pr9.q);
                    r6 = 0;
                } else {
                    r6 = 0;
                    uu5Var.i0(956537481);
                }
                uu5Var.r(r6);
                f(et5Var2, null, uu5Var, r6);
                uu5Var.r(r6);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mz0(y78Var, et5Var, et5Var2, sr9Var, cz2Var, i);
        }
    }

    public static final pgb s0(if9 if9Var) {
        String strValueOf;
        if9Var.getClass();
        String str = if9Var.b;
        String str2 = if9Var.d;
        String str3 = if9Var.a;
        Integer numH0 = edg.H0(str3);
        if (numH0 != null && (strValueOf = String.valueOf(numH0.intValue())) != null) {
            str3 = strValueOf;
        }
        return new pgb(str, str2, str3, if9Var.f);
    }

    public static final void t(int i, uu5 uu5Var) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1206159295);
        if (uu5Var2.Y(i & 1, i != 0)) {
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9.q, 1.0f), 0.0f, 32.0f, 1);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String strD0 = ual.d0(R.string.saved_filter_cant_edit, uu5Var2);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 130042);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new adb(i, (byte) 25);
        }
    }

    public static final void u(int i, uu5 uu5Var, ArrayList arrayList) {
        uu5Var.k0(-688932307);
        int i2 = (uu5Var.g(arrayList) ? 4 : 2) | i;
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            in4.c(384, ul8.N(-1433664627, new lld(arrayList), uu5Var), uu5Var, null, ual.d0(R.string.smart_list_passthrough_header, uu5Var));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lld(arrayList, i, b2);
        }
    }

    public static final void v(t3c t3cVar, th9 th9Var, boolean z, et5 et5Var, gt5 gt5Var, et5 et5Var2, et5 et5Var3, sr9 sr9Var, int i, et5 et5Var4, cz2 cz2Var, uu5 uu5Var, int i2) {
        t3cVar.getClass();
        th9Var.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var.k0(1683410770);
        int i3 = i2 | (uu5Var.g(t3cVar) ? 4 : 2) | (uu5Var.e(th9Var.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536) | (uu5Var.i(et5Var3) ? 1048576 : 524288) | (uu5Var.e(i) ? 67108864 : 33554432) | (uu5Var.i(et5Var4) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, (306783379 & i3) != 306783378)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var);
            }
            ck5 ck5Var = (ck5) objT;
            e1g e1gVar = (e1g) uu5Var.k(x13.m);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z2 = (i3 & 896) == 256;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new o12(z, ck5Var, null, (byte) 7);
                uu5Var.t0(objT2);
            }
            int i4 = (i3 >> 6) & 14;
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(sr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new nwb((byte) 17);
                uu5Var.t0(objT3);
            }
            rn3.b(boolValueOf2, sr9VarF, (gt5) objT3, null, "searchTransition", null, ul8.N(-419158645, new p3c(t3cVar, gt5Var, e1gVar, et5Var2, et5Var, ck5Var, cz2Var, et5Var4, th9Var, et5Var3, i), uu5Var), uu5Var, i4 | 1597872, 40);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xa3(t3cVar, th9Var, z, et5Var, gt5Var, et5Var2, et5Var3, sr9Var, i, et5Var4, cz2Var, i2);
        }
    }

    public static final void w(List list, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        list.getClass();
        uu5Var2.k0(-1940017500);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var2.g(list) : uu5Var2.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 32 : 16;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            byte b2 = 3;
            if (!list.isEmpty()) {
                List listQ1 = ql2.q1(list, 3);
                int size = list.size() - 3;
                xhd xhdVarA = uhd.a(new ee0(-7.0f, true, new ds()), xe8.D, uu5Var2, 6);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
                u03.d.getClass();
                uu5Var2.m0();
                boolean z2 = uu5Var2.T;
                za7 za7Var = ci7.l0;
                if (z2) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, xhdVarA);
                tl8.P(e00Var3, uu5Var2, scbVarM);
                tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
                Iterator itP = b3.p(uu5Var2, sr9VarF0, e00Var, 581203907, listQ1);
                int i3 = 0;
                while (true) {
                    boolean zHasNext = itP.hasNext();
                    pr9 pr9Var = pr9.q;
                    if (!zHasNext) {
                        int i4 = size;
                        uu5Var2.r(false);
                        if (i4 > 0) {
                            uu5Var2.i0(837940185);
                            rg1 rg1Var = xe8.y;
                            sr9 sr9VarP = ttf.p(pr9Var, 22.0f);
                            jhd jhdVar = khd.a;
                            sr9 sr9VarD = ual.d(v76.w(dtk.g(sr9VarP, jhdVar), wl2.c(0.65f, -72057594037927936L), qt.e), 1.0f, wl2.c(0.85f, -4294967296L), jhdVar);
                            wa9 wa9VarC = tn1.c(rg1Var, false);
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarD);
                            u03.d.getClass();
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var4, uu5Var2, wa9VarC);
                            tl8.P(e00Var3, uu5Var2, scbVarM2);
                            tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
                            tl8.P(e00Var, uu5Var2, sr9VarF1);
                            r4h.b("\u200e+" + i4, null, -4294967296L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var2.k(sl8.a)).b.o, 0L, qt.D(9), null, null, 0L, null, 0L, null, null, 0, 16777213), uu5Var, 384, 0, 131066);
                            uu5Var2 = uu5Var;
                            z = true;
                            uu5Var2.r(true);
                            uu5Var2.r(false);
                        } else {
                            z = true;
                            uu5Var2.i0(838481538);
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(z);
                        break;
                    }
                    Object next = itP.next();
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    sr9 sr9VarP2 = ttf.p(bn1.o0(pr9Var, listQ1.size() - i3), 22.0f);
                    jhd jhdVar2 = khd.a;
                    qgl.a((String) next, null, ual.d(dtk.g(sr9VarP2, jhdVar2), 1.0f, wl2.c(0.85f, -4294967296L), jhdVar2), s73.a, uu5Var2, 1572912, 1976);
                    size = size;
                    listQ1 = listQ1;
                    i3 = i5;
                }
            } else {
                f0d f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new pd(list, sr9Var, i, b2);
                    return;
                }
                return;
            }
        } else {
            i = i;
            uu5Var2.b0();
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new pd(list, sr9Var, i, (byte) 4);
        }
    }

    public static final void x(List list, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        f0d f0dVarW;
        pd pdVar;
        pr9 pr9Var;
        uu5 uu5Var2 = uu5Var;
        list.getClass();
        uu5Var2.k0(-1521333228);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var2.g(list) : uu5Var2.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            boolean zIsEmpty = list.isEmpty();
            pr9 pr9Var2 = pr9.q;
            if (zIsEmpty) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    pdVar = new pd(list, pr9Var2, i, (byte) 5);
                }
            } else {
                z3g z3gVar = new z3g(4.0f, 4.0f, 4.0f, 4.0f);
                xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var2);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                uu5Var2.i0(-790135930);
                Iterator it = ql2.q1(list, 3).iterator();
                while (it.hasNext()) {
                    qgl.a((String) it.next(), null, ual.d(dtk.g(ttf.p(pr9Var2, 18.0f), z3gVar), 0.5f, ((pl8) uu5Var2.k(sl8.a)).a.B, z3gVar), s73.a, uu5Var2, 1572912, 1976);
                }
                uu5Var2.r(false);
                int size = list.size() - 3;
                if (size > 0) {
                    uu5Var2.i0(1276045772);
                    zk4 zk4Var = sl8.a;
                    pr9Var = pr9Var2;
                    r4h.b("\u200e+" + size, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 0, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    pr9Var = pr9Var2;
                    uu5Var2.i0(1276338226);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                sr9Var2 = pr9Var;
            }
            f0dVarW.d = pdVar;
        }
        uu5Var2.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            pdVar = new pd(list, sr9Var2, i, (byte) 6);
            f0dVarW.d = pdVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:74:0x011c  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public static final void y(boolean z, et5 et5Var, sr9 sr9Var, boolean z2, ypc ypcVar, uu5 uu5Var, int i, int i2) {
        et5 et5Var2;
        sr9 sr9Var2;
        ypc ypcVar2;
        int i3;
        boolean z3;
        sr9 sr9Var3;
        boolean z4;
        f0d f0dVarW;
        sr9 sr9Var4;
        ypc ypcVar3;
        boolean z5;
        cn2 cn2Var;
        ypc ypcVar4;
        int i4;
        long j;
        float f;
        uu5Var.k0(408580840);
        int i5 = (uu5Var.h(z) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            et5Var2 = et5Var;
            i5 |= uu5Var.i(et5Var2) ? 32 : 16;
        } else {
            et5Var2 = et5Var;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i5 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            int i7 = i5 | 3072;
            if ((i2 & 16) == 0) {
                ypcVar2 = ypcVar;
                int i8 = uu5Var.g(ypcVar2) ? 16384 : 8192;
                i3 = i7 | i8 | 196608;
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i3 & 1, z3)) {
                    uu5Var.d0();
                    if ((i & 1) != 0 || uu5Var.D()) {
                        if (i6 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if ((i2 & 16) != 0) {
                            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                            ypcVar4 = cn2Var.m0;
                            if (ypcVar4 == null) {
                                i4 = -57345;
                                ypcVar3 = new ypc(dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                                cn2Var.m0 = ypcVar3;
                            } else {
                                i4 = -57345;
                                ypcVar3 = ypcVar4;
                            }
                            i3 &= i4;
                        } else {
                            ypcVar3 = ypcVar2;
                        }
                        sr9Var2 = sr9Var4;
                        z5 = true;
                    } else {
                        uu5Var.b0();
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        z5 = z2;
                        ypcVar3 = ypcVar2;
                    }
                    uu5Var.s();
                    ypcVar3.getClass();
                    if (z5) {
                        if (z) {
                            j = ypcVar3.a;
                        } else if (z) {
                            j = ypcVar3.d;
                        } else {
                            j = ypcVar3.b;
                        }
                    } else if (z) {
                        j = ypcVar3.c;
                    } else {
                        j = ypcVar3.d;
                    }
                    if (z) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    int i9 = (i3 & 8190) | 1572864;
                    et5 et5Var3 = et5Var2;
                    sr9 sr9Var5 = sr9Var2;
                    z(z, et5Var3, sr9Var5, z5, j, f, uu5Var, i9);
                    z4 = z5;
                    ypcVar2 = ypcVar3;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    z4 = z2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ff(z, et5Var, sr9Var3, z4, ypcVar2, i, i2);
                }
            }
            ypcVar2 = ypcVar;
            i3 = i7 | i8 | 196608;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i2 & 16) != 0) {
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        ypcVar4 = cn2Var.m0;
                        if (ypcVar4 == null) {
                            i4 = -57345;
                            ypcVar3 = new ypc(dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.m0 = ypcVar3;
                        } else {
                            i4 = -57345;
                            ypcVar3 = ypcVar4;
                        }
                        i3 &= i4;
                    } else {
                        ypcVar3 = ypcVar2;
                    }
                    sr9Var2 = sr9Var4;
                    z5 = true;
                } else {
                    if (i6 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i2 & 16) != 0) {
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        ypcVar4 = cn2Var.m0;
                        if (ypcVar4 == null) {
                            i4 = -57345;
                            ypcVar3 = new ypc(dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.m0 = ypcVar3;
                        } else {
                            i4 = -57345;
                            ypcVar3 = ypcVar4;
                        }
                        i3 &= i4;
                    } else {
                        ypcVar3 = ypcVar2;
                    }
                    sr9Var2 = sr9Var4;
                    z5 = true;
                }
                uu5Var.s();
                ypcVar3.getClass();
                if (z5) {
                    if (z) {
                        j = ypcVar3.a;
                    } else if (z) {
                        j = ypcVar3.b;
                    } else {
                        j = ypcVar3.d;
                    }
                } else if (z) {
                    j = ypcVar3.c;
                } else {
                    j = ypcVar3.d;
                }
                if (z) {
                    f = 6.0f;
                } else {
                    f = 0.0f;
                }
                int i10 = (i3 & 8190) | 1572864;
                et5 et5Var4 = et5Var2;
                sr9 sr9Var6 = sr9Var2;
                z(z, et5Var4, sr9Var6, z5, j, f, uu5Var, i10);
                z4 = z5;
                ypcVar2 = ypcVar3;
                sr9Var3 = sr9Var6;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ff(z, et5Var, sr9Var3, z4, ypcVar2, i, i2);
            }
        }
        i5 |= 384;
        sr9Var2 = sr9Var;
        int i11 = i5 | 3072;
        if ((i2 & 16) == 0) {
            ypcVar2 = ypcVar;
            if (uu5Var.g(ypcVar2)) {
            }
            i3 = i11 | i8 | 196608;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i2 & 16) != 0) {
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        ypcVar4 = cn2Var.m0;
                        if (ypcVar4 == null) {
                            i4 = -57345;
                            ypcVar3 = new ypc(dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.m0 = ypcVar3;
                        } else {
                            i4 = -57345;
                            ypcVar3 = ypcVar4;
                        }
                        i3 &= i4;
                    } else {
                        ypcVar3 = ypcVar2;
                    }
                    sr9Var2 = sr9Var4;
                    z5 = true;
                } else {
                    if (i6 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i2 & 16) != 0) {
                        cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                        ypcVar4 = cn2Var.m0;
                        if (ypcVar4 == null) {
                            i4 = -57345;
                            ypcVar3 = new ypc(dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                            cn2Var.m0 = ypcVar3;
                        } else {
                            i4 = -57345;
                            ypcVar3 = ypcVar4;
                        }
                        i3 &= i4;
                    } else {
                        ypcVar3 = ypcVar2;
                    }
                    sr9Var2 = sr9Var4;
                    z5 = true;
                }
                uu5Var.s();
                ypcVar3.getClass();
                if (z5) {
                    if (z) {
                        j = ypcVar3.a;
                    } else if (z) {
                        j = ypcVar3.b;
                    } else {
                        j = ypcVar3.d;
                    }
                } else if (z) {
                    j = ypcVar3.c;
                } else {
                    j = ypcVar3.d;
                }
                if (z) {
                    f = 6.0f;
                } else {
                    f = 0.0f;
                }
                int i12 = (i3 & 8190) | 1572864;
                et5 et5Var5 = et5Var2;
                sr9 sr9Var7 = sr9Var2;
                z(z, et5Var5, sr9Var7, z5, j, f, uu5Var, i12);
                z4 = z5;
                ypcVar2 = ypcVar3;
                sr9Var3 = sr9Var7;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ff(z, et5Var, sr9Var3, z4, ypcVar2, i, i2);
            }
        }
        ypcVar2 = ypcVar;
        i3 = i11 | i8 | 196608;
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i3 & 1, z3)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i2 & 16) != 0) {
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    ypcVar4 = cn2Var.m0;
                    if (ypcVar4 == null) {
                        i4 = -57345;
                        ypcVar3 = new ypc(dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.m0 = ypcVar3;
                    } else {
                        i4 = -57345;
                        ypcVar3 = ypcVar4;
                    }
                    i3 &= i4;
                } else {
                    ypcVar3 = ypcVar2;
                }
                sr9Var2 = sr9Var4;
                z5 = true;
            } else {
                if (i6 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i2 & 16) != 0) {
                    cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                    ypcVar4 = cn2Var.m0;
                    if (ypcVar4 == null) {
                        i4 = -57345;
                        ypcVar3 = new ypc(dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                        cn2Var.m0 = ypcVar3;
                    } else {
                        i4 = -57345;
                        ypcVar3 = ypcVar4;
                    }
                    i3 &= i4;
                } else {
                    ypcVar3 = ypcVar2;
                }
                sr9Var2 = sr9Var4;
                z5 = true;
            }
            uu5Var.s();
            ypcVar3.getClass();
            if (z5) {
                if (z) {
                    j = ypcVar3.a;
                } else if (z) {
                    j = ypcVar3.b;
                } else {
                    j = ypcVar3.d;
                }
            } else if (z) {
                j = ypcVar3.c;
            } else {
                j = ypcVar3.d;
            }
            if (z) {
                f = 6.0f;
            } else {
                f = 0.0f;
            }
            int i13 = (i3 & 8190) | 1572864;
            et5 et5Var6 = et5Var2;
            sr9 sr9Var8 = sr9Var2;
            z(z, et5Var6, sr9Var8, z5, j, f, uu5Var, i13);
            z4 = z5;
            ypcVar2 = ypcVar3;
            sr9Var3 = sr9Var8;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            z4 = z2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ff(z, et5Var, sr9Var3, z4, ypcVar2, i, i2);
        }
    }

    public static final void z(final boolean z, final et5 et5Var, final sr9 sr9Var, final boolean z2, final long j, final float f, uu5 uu5Var, final int i) {
        boolean z3;
        int i2;
        int i3;
        Object objN;
        sr9 sr9VarG0;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1062082816);
        if ((i & 6) == 0) {
            z3 = z;
            i2 = (uu5Var2.h(z3) ? 4 : 2) | i;
        } else {
            z3 = z;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.f(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var2.d(f) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var2.g(null) ? 1048576 : 524288;
        }
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            zz zzVarA = b00.a(f, jn4.i0(1, uu5Var2), null, uu5Var, (i2 >> 15) & 14, 12);
            uu5Var2 = uu5Var;
            if (z2) {
                uu5Var2.i0(515408562);
                int i4 = (i2 >> 12) & 14;
                i3 = 3;
                objN = lsf.a(j, jn4.i0(3, uu5Var2), null, uu5Var2, i4, 12);
                uu5Var2.r(false);
            } else {
                i3 = 3;
                uu5Var2.i0(515589447);
                objN = tl8.N(new wl2(j), uu5Var2);
                uu5Var2.r(false);
            }
            if (et5Var != null) {
                yk6 yk6Var = x57.a;
                sr9VarG0 = u6e.g0(lm9.q, z3, null, sfd.a(false, 20.0f, 0L, khd.a, 244), z2, new hgd(i3), et5Var);
            } else {
                sr9VarG0 = pr9.q;
            }
            sr9 sr9VarL = ttf.l(leg.F0(ttf.z(sr9Var.K(sr9VarG0), 2), 2.0f), 20.0f);
            boolean zG = uu5Var2.g(objN) | uu5Var2.g(zzVarA);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new xva(objN, zzVarA, (byte) 20);
                uu5Var2.t0(objT);
            }
            bn1.a(sr9VarL, (gt5) objT, uu5Var2, 0);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: zpc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    aab.z(z, et5Var, sr9Var, z2, j, f, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }
}
