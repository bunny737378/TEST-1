package defpackage;

import android.graphics.Path;
import android.os.Build;
import android.text.Spanned;
import android.view.Window;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class v7h implements yp4, i13 {
    public static final pi2 a = new pi2(null);
    public static final xw b = new xw(5);
    public static final jy1 c = new jy1((byte) 29);
    public static final Object d = new Object();

    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[LOOP:0: B:4:0x000d->B:34:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0066 A[EDGE_INSN: B:42:0x0066->B:35:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:34:0x0063], SYNTHETIC] */
    public static final d8e F(ci7 ci7Var, boolean z) {
        rr9 rr9Var = (rr9) ci7Var.Y.g;
        pz3 pz3Var = null;
        if ((rr9Var.v & 8) != 0) {
            loop0: while (rr9Var != null) {
                if ((rr9Var.u & 8) == 0) {
                    if ((rr9Var.v & 8) != 0) {
                        break;
                        break;
                    }
                    rr9Var = rr9Var.x;
                } else {
                    rr9 rr9VarK = rr9Var;
                    h4a h4aVar = null;
                    while (rr9VarK != null) {
                        if (rr9VarK instanceof b8e) {
                            pz3Var = rr9VarK;
                            break loop0;
                        }
                        if ((rr9VarK.u & 8) != 0 && (rr9VarK instanceof sz3)) {
                            int i = 0;
                            for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                if ((rr9Var2.u & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        rr9VarK = rr9Var2;
                                    } else {
                                        if (h4aVar == null) {
                                            h4aVar = new h4a(0, new rr9[16]);
                                        }
                                        if (rr9VarK != null) {
                                            h4aVar.b(rr9VarK);
                                            rr9VarK = null;
                                        }
                                        h4aVar.b(rr9Var2);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        rr9VarK = rn3.K(h4aVar);
                    }
                    if ((rr9Var.v & 8) != 0) {
                        break;
                    }
                    rr9Var = rr9Var.x;
                }
            }
        }
        pz3Var.getClass();
        rr9 rr9Var3 = ((rr9) ((b8e) pz3Var)).q;
        w7e w7eVarX = ci7Var.x();
        if (w7eVarX == null) {
            w7eVarX = new w7e();
        }
        return new d8e(rr9Var3, z, ci7Var, w7eVarX);
    }

    public static final void G(final sr9 sr9Var, final ut5 ut5Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        uu5Var.k0(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 32 : 16;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                sr9Var = pr9.q;
            }
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new wdg(xe8.U);
                uu5Var.t0(objT);
            }
            H((wdg) objT, sr9Var, ut5Var, uu5Var, (i3 << 3) & 1008);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: sdg
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    v7h.G(sr9Var, ut5Var, (uu5) obj, iK, i2 ? 1 : 0);
                    return woi.a;
                }
            };
        }
    }

    public static final void H(wdg wdgVar, sr9 sr9Var, ut5 ut5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-511989831);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(wdgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(ut5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            int iHashCode = Long.hashCode(uu5Var.U);
            su5 su5VarB0 = ayc.b0(uu5Var);
            sr9 sr9VarF0 = f0(uu5Var, sr9Var);
            scb scbVarM = uu5Var.m();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(wdgVar.c, uu5Var, wdgVar);
            tl8.P(wdgVar.d, uu5Var, su5VarB0);
            tl8.P(wdgVar.e, uu5Var, ut5Var);
            u03.d.getClass();
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            uu5Var.r(true);
            if (uu5Var.G()) {
                uu5Var.i0(-1259187287);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1259245908);
                boolean zI = uu5Var.i(wdgVar);
                Object objT = uu5Var.T();
                if (zI || objT == a13.a) {
                    objT = new qs7(wdgVar, (byte) 27);
                    uu5Var.t0(objT);
                }
                jn4.p((et5) objT, uu5Var);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xy2((Object) wdgVar, (Object) sr9Var, (Object) ut5Var, i, (byte) 7);
        }
    }

    public static final long I(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static final nu5 J(nu5 nu5Var) {
        if (!(nu5Var instanceof nu5)) {
            nu5Var = null;
        }
        if (nu5Var != null) {
            return nu5Var;
        }
        throw tb2.f("Inconsistent composition");
    }

    public static final Object K(nfl nflVar, la3 la3Var) {
        if (!nflVar.i()) {
            fy1 fy1Var = new fy1(1, ayc.J(la3Var));
            fy1Var.w();
            nflVar.b.c(new x1l(y74.t, new p26((Object) fy1Var, (byte) 28)));
            nflVar.p();
            return fy1Var.t();
        }
        Exception excG = nflVar.g();
        if (excG != null) {
            throw excG;
        }
        if (!nflVar.d) {
            return nflVar.h();
        }
        throw new CancellationException("Task " + nflVar + " was cancelled normally.");
    }

    public static final long L(Date date, Date date2) {
        xw2 xw2Var = uk4.t;
        date.getClass();
        return bki.e0(date2.getTime() - date.getTime(), yk4.MILLISECONDS);
    }

    public static sr9 M(sr9 sr9Var) {
        return sr9Var.K(new ca2(new n3((byte) 25)));
    }

    public static final void N(yuf yufVar, ArrayList arrayList, int i) {
        boolean zL = yufVar.l(i);
        int[] iArr = yufVar.b;
        if (zL) {
            arrayList.add(yufVar.n(i));
            return;
        }
        int i2 = iArr[(i * 5) + 3] + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            N(yufVar, arrayList, i3);
        }
    }

    public static sr9 O(sr9 sr9Var, vt5 vt5Var) {
        return sr9Var.K(new z03(vt5Var));
    }

    public static final j30 P(j30 j30Var) {
        j30 j30VarC = j30Var.c();
        int iB = j30VarC.b();
        for (int i = 0; i < iB; i++) {
            j30VarC.e(i, j30Var.a(i));
        }
        return j30VarC;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:81:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x008d A[SYNTHETIC] */
    public static final void Q(cvf cvfVar, hta htaVar) {
        int i;
        int i2;
        int i3;
        int i4 = cvfVar.t;
        int iG = cvfVar.G(cvfVar.b, i4);
        int iP = cvfVar.p();
        int iU = cvfVar.u(i4) + i4;
        int i5 = i4;
        z2a z2aVar = null;
        b3a b3aVar = null;
        while (i5 < iU) {
            int i6 = i5 + 1;
            int iG2 = cvfVar.g(i6);
            for (int iG3 = cvfVar.g(i5); iG3 < iG2; iG3++) {
                Object obj = cvfVar.c[cvfVar.i(iG3)];
                boolean z = obj instanceof x2d;
                if (z) {
                    x2d x2dVar = (x2d) obj;
                    yu5 yu5Var = x2dVar instanceof yu5 ? (yu5) x2dVar : null;
                    if (yu5Var == null) {
                        throw tb2.f("Inconsistent composition");
                    }
                    int i7 = yu5Var.b;
                    if (i7 >= 0) {
                        int iE = cvfVar.e(i5, i7);
                        if (b3aVar == null) {
                            int[] iArr = z47.a;
                            b3aVar = new b3a();
                        }
                        if (z2aVar == null) {
                            z2aVar = new z2a();
                        }
                        b3aVar.a(iE);
                        z2aVar.a(iE);
                        z2aVar.a(iG3);
                    } else if (obj instanceof g03) {
                        htaVar.b((g03) obj);
                    } else if (obj instanceof wcd) {
                        if (z) {
                            l0(cvfVar, iG3, obj);
                            htaVar.f((x2d) obj);
                        } else if (obj instanceof f0d) {
                            l0(cvfVar, iG3, obj);
                            ((f0d) obj).d();
                        }
                    }
                } else if (obj instanceof g03) {
                    htaVar.b((g03) obj);
                } else if (obj instanceof wcd) {
                    if (z) {
                        l0(cvfVar, iG3, obj);
                        htaVar.f((x2d) obj);
                    } else if (obj instanceof f0d) {
                        l0(cvfVar, iG3, obj);
                        ((f0d) obj).d();
                    }
                }
            }
            int iG4 = i6 < iP ? cvfVar.G(cvfVar.b, i6) : -1;
            if (iG4 != i5) {
                while (true) {
                    if (z2aVar == null || b3aVar == null || !b3aVar.f(i5)) {
                        i = iP;
                        i2 = iU;
                    } else {
                        int i8 = z2aVar.b;
                        int i9 = i8 / 2;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < i9) {
                            int i12 = i10 << 1;
                            int i13 = iP;
                            int iC = z2aVar.c(i12);
                            if (iC == i5) {
                                int iC2 = z2aVar.c(i12 + 1);
                                Object obj2 = cvfVar.c[cvfVar.i(iC2)];
                                i3 = iU;
                                if (obj2 instanceof g03) {
                                    htaVar.b((g03) obj2);
                                } else if (!(obj2 instanceof wcd)) {
                                    if (obj2 instanceof x2d) {
                                        l0(cvfVar, iC2, obj2);
                                        htaVar.f((x2d) obj2);
                                    } else if (obj2 instanceof f0d) {
                                        l0(cvfVar, iC2, obj2);
                                        ((f0d) obj2).d();
                                    }
                                }
                            } else {
                                i3 = iU;
                                if (i12 != i11) {
                                    int i14 = i11 + 1;
                                    z2aVar.g(i11, iC);
                                    i11 += 2;
                                    z2aVar.g(i14, z2aVar.c(i12 + 1));
                                } else {
                                    i11 += 2;
                                }
                            }
                            i10++;
                            iP = i13;
                            iU = i3;
                        }
                        i = iP;
                        i2 = iU;
                        if (i11 != i8) {
                            z2aVar.f(i11, i8);
                        }
                    }
                    if (i5 == i4 || iG == iG4) {
                        break;
                    }
                    i5 = iG;
                    iG = cvfVar.G(cvfVar.b, iG);
                    iP = i;
                    iU = i2;
                }
            } else {
                i = iP;
                i2 = iU;
            }
            iG = iG4;
            i5 = i6;
            iP = i;
            iU = i2;
        }
    }

    public static final void R(ew ewVar, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z, boolean z2) {
        double d9;
        double d10;
        double d11 = d6;
        double d12 = (d8 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d12);
        double dSin = Math.sin(d12);
        double d13 = ((d3 * dSin) + (d2 * dCos)) / d11;
        double d14 = ((d3 * dCos) + ((-d2) * dSin)) / d7;
        double d15 = ((d5 * dSin) + (d4 * dCos)) / d11;
        double d16 = ((d5 * dCos) + ((-d4) * dSin)) / d7;
        double d17 = d13 - d15;
        double d18 = d14 - d16;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d14 + d16) / 2.0d;
        double d21 = (d18 * d18) + (d17 * d17);
        if (d21 != 0.0d) {
            double d22 = (1.0d / d21) - 0.25d;
            if (d22 < 0.0d) {
                double dSqrt = (float) (Math.sqrt(d21) / 1.99999d);
                R(ewVar, d2, d3, d4, d5, d11 * dSqrt, d7 * dSqrt, d8, z, z2);
                return;
            }
            double dSqrt2 = Math.sqrt(d22);
            double d23 = d17 * dSqrt2;
            double d24 = dSqrt2 * d18;
            if (z == z2) {
                d9 = d19 - d24;
                d10 = d20 + d23;
            } else {
                d9 = d19 + d24;
                d10 = d20 - d23;
            }
            double dAtan2 = Math.atan2(d14 - d10, d13 - d9);
            double dAtan3 = Math.atan2(d16 - d10, d15 - d9) - dAtan2;
            if (z2 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d25 = d9 * d11;
            double d26 = d10 * d7;
            double d27 = (d25 * dCos) - (d26 * dSin);
            double d28 = (d26 * dCos) + (d25 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(d12);
            double dSin2 = Math.sin(d12);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d29 = -d11;
            double d30 = d29 * dCos2;
            double d31 = d7 * dSin2;
            double d32 = (d30 * dSin3) - (d31 * dCos3);
            double d33 = d29 * dSin2;
            double d34 = d7 * dCos2;
            double d35 = (dCos3 * d34) + (dSin3 * d33);
            double d36 = dAtan3 / ((double) iCeil);
            double d37 = dAtan2;
            double d38 = d32;
            int i = 0;
            double d39 = d35;
            double d40 = d3;
            while (i < iCeil) {
                double d41 = d37 + d36;
                double dSin4 = Math.sin(d41);
                double dCos4 = Math.cos(d41);
                int i2 = iCeil;
                double d42 = (((d11 * dCos2) * dCos4) + d27) - (d31 * dSin4);
                double d43 = (d34 * dSin4) + (d11 * dSin2 * dCos4) + d28;
                double d44 = (d30 * dSin4) - (d31 * dCos4);
                double d45 = (dCos4 * d34) + (dSin4 * d33);
                double d46 = d41 - d37;
                double dTan = Math.tan(d46 / 2.0d);
                double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
                ewVar.g((float) ((d38 * dSqrt3) + d2), (float) ((d39 * dSqrt3) + d40), (float) (d42 - (dSqrt3 * d44)), (float) (d43 - (dSqrt3 * d45)), (float) d42, (float) d43);
                d36 = d36;
                d2 = d42;
                i++;
                d33 = d33;
                dSin2 = dSin2;
                d27 = d27;
                d37 = d41;
                d39 = d45;
                d38 = d44;
                iCeil = i2;
                d40 = d43;
                d11 = d6;
            }
        }
    }

    public static final int U(lm7 lm7Var, Object obj, int i) {
        int iE;
        return (obj == null || lm7Var.b() == 0 || (i < lm7Var.b() && obj.equals(lm7Var.a(i))) || (iE = lm7Var.e(obj)) == -1) ? i : iE;
    }

    public static final int V(int i, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iS = e77.s(((t87) arrayList.get(i3)).b, i);
            if (iS < 0) {
                i2 = i3 + 1;
            } else {
                if (iS <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final yb3 W(tgd tgdVar, ja3 ja3Var) {
        nfi nfiVar = (nfi) ja3Var.s().R(nfi.t);
        yb3 yb3Var = nfiVar != null ? nfiVar.q : null;
        da3 da3Var = tgdVar.a;
        if (da3Var == null) {
            e77.X("coroutineScope");
            throw null;
        }
        yb3 yb3VarE = da3Var.q.E(akd.H);
        if (yb3Var == null) {
            yb3Var = ip4.q;
        }
        return yb3VarE.O(yb3Var);
    }

    public static final Object X(Object obj, Object obj2, Object obj3) {
        fa7 fa7Var = obj instanceof fa7 ? (fa7) obj : null;
        if (fa7Var == null) {
            return null;
        }
        Object obj4 = fa7Var.b;
        Object obj5 = fa7Var.a;
        if (e77.i(obj5, obj2) && e77.i(obj4, obj3)) {
            return obj;
        }
        Object objX = X(obj5, obj2, obj3);
        return objX == null ? X(obj4, obj2, obj3) : objX;
    }

    public static final String Y(String str, JSONObject jSONObject) {
        if (jSONObject.isNull(str)) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public static ojc Z() {
        ojc ojcVar = ojc.b;
        if (ojcVar != null) {
            return ojcVar;
        }
        throw new at3("There is no singleton instance. Make sure you configure Purchases before trying to get the default instance. More info here: https://errors.rev.cat/configuring-sdk", (byte) 8);
    }

    public static final boolean a0(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static boolean b0(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static boolean c0(byte b2) {
        return b2 > -65;
    }

    public static final boolean d0(ff8 ff8Var) {
        ff8Var.getClass();
        return ff8Var.e();
    }

    public static final sr9 e0(uu5 uu5Var, sr9 sr9Var) {
        if (sr9Var.f(new xd2((byte) 8))) {
            return sr9Var;
        }
        uu5Var.j0(1219399079);
        sr9 sr9Var2 = (sr9) sr9Var.a(new m0(uu5Var, (byte) 5), pr9.q);
        uu5Var.r(false);
        return sr9Var2;
    }

    public static final sr9 f0(uu5 uu5Var, sr9 sr9Var) {
        uu5Var.i0(439770924);
        sr9 sr9VarE0 = e0(uu5Var, sr9Var);
        uu5Var.r(false);
        return sr9VarE0;
    }

    public static int g0(wv0 wv0Var) {
        wv0Var.getClass();
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return 500;
        }
        if (iOrdinal == 1) {
            return 140;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return 2000;
            }
            qp3.c();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    public static final xa9 h0(rhd rhdVar, int i, int i2, int i3, int i4, int i5, ab9 ab9Var, List list, lib[] libVarArr, int i6, int i7, int[] iArr, int i8) {
        int i9;
        int i10;
        float f;
        boolean z;
        int iMax;
        int i11;
        List list2 = list;
        long j = i5;
        int i12 = i7 - i6;
        int[] iArr2 = new int[i12];
        int i13 = i6;
        int iMax2 = 0;
        int i14 = 0;
        boolean z2 = false;
        int i15 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (true) {
            if (i13 >= i7) {
                break;
            }
            sa9 sa9Var = (sa9) list2.get(i13);
            long j2 = j;
            shd shdVarS0 = leg.s0(sa9Var);
            float fT0 = leg.t0(shdVarS0);
            if (z2) {
                z2 = true;
            } else {
                sy1 sy1Var = shdVarS0 != null ? shdVarS0.c : null;
                if (sy1Var != null ? sy1Var.U() : false) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (fT0 > 0.0f) {
                f2 += fT0;
                i14++;
                i13 = i13;
            } else {
                int i16 = i3 - i15;
                lib libVarI = libVarArr[i13];
                if (libVarI == null) {
                    libVarI = sa9Var.I(rhdVar.g(0, i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i16 < 0 ? 0 : i16, i4, false));
                }
                int iJ = rhdVar.j(libVarI);
                int i17 = rhdVar.i(libVarI);
                iArr2[i13 - i6] = iJ;
                int i18 = i16 - iJ;
                if (i18 < 0) {
                    i18 = 0;
                }
                iMin = Math.min(i5, i18);
                i15 += iJ + iMin;
                iMax2 = Math.max(iMax2, i17);
                libVarArr[i13] = libVarI;
                i14 = i14;
            }
            i13++;
            j = j2;
        }
        long j3 = j;
        int i19 = i14;
        boolean z3 = true;
        if (i19 == 0) {
            i15 -= iMin;
            i9 = 0;
        } else {
            long j4 = ((long) (i19 - 1)) * j3;
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i15)) - j4;
            if (jRound < 0) {
                jRound = 0;
            }
            float f3 = jRound / f2;
            int i20 = i6;
            while (i20 < i7) {
                jRound -= (long) Math.round(leg.t0(leg.s0((sa9) list2.get(i20))) * f3);
                i20++;
                j4 = j4;
            }
            long j5 = j4;
            int i21 = i6;
            int i22 = 0;
            while (i21 < i7) {
                if (libVarArr[i21] == null) {
                    sa9 sa9Var2 = (sa9) list2.get(i21);
                    shd shdVarS1 = leg.s0(sa9Var2);
                    float fT1 = leg.t0(shdVarS1);
                    if (fT1 <= 0.0f) {
                        h17.b("All weights <= 0 should have placeables");
                    }
                    i10 = i21;
                    int iSignum = Long.signum(jRound);
                    f = f3;
                    jRound -= (long) iSignum;
                    int iMax3 = Math.max(0, Math.round(f * fT1) + iSignum);
                    z = z3;
                    lib libVarI2 = sa9Var2.I(rhdVar.g((!(shdVarS1 != null ? shdVarS1.b : z3) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3, iMax3, i4, z));
                    int iJ2 = rhdVar.j(libVarI2);
                    int i23 = rhdVar.i(libVarI2);
                    iArr2[i10 - i6] = iJ2;
                    i22 += iJ2;
                    int iMax4 = Math.max(iMax2, i23);
                    libVarArr[i10] = libVarI2;
                    iMax2 = iMax4;
                } else {
                    i10 = i21;
                    f = f3;
                    z = z3;
                }
                list2 = list;
                z3 = z;
                i21 = i10 + 1;
                f3 = f;
            }
            i9 = (int) (((long) i22) + j5);
            int i24 = i3 - i15;
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i24) {
                i9 = i24;
            }
        }
        if (z2) {
            int iMax5 = 0;
            iMax = 0;
            for (int i25 = i6; i25 < i7; i25++) {
                lib libVar = libVarArr[i25];
                libVar.getClass();
                Object objO = libVar.O();
                shd shdVar = objO instanceof shd ? (shd) objO : null;
                sy1 sy1Var2 = shdVar != null ? shdVar.c : null;
                Integer numA = sy1Var2 != null ? sy1Var2.A(libVar) : null;
                if (numA != null) {
                    int iIntValue = numA.intValue();
                    int i26 = rhdVar.i(libVar);
                    iMax5 = Math.max(iMax5, iIntValue != Integer.MIN_VALUE ? numA.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = i26;
                    }
                    iMax = Math.max(iMax, i26 - iIntValue);
                }
            }
            i11 = iMax5;
        } else {
            iMax = 0;
            i11 = 0;
        }
        int i27 = i15 + i9;
        int iMax6 = Math.max(i27 < 0 ? 0 : i27, i);
        int iMax7 = Math.max(iMax2, Math.max(i2, iMax + i11));
        int[] iArr3 = new int[i12];
        rhdVar.f(iMax6, iArr2, iArr3, ab9Var);
        return rhdVar.h(libVarArr, ab9Var, i11, iArr3, iMax6, iMax7, iArr, i8, i6, i7);
    }

    public static final Date i0(String str, JSONObject jSONObject) {
        if (jSONObject.isNull(str)) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        Date dateD = b97.d(jSONObject.getString(str));
        dateD.getClass();
        return dateD;
    }

    public static final String j0(String str, JSONObject jSONObject) {
        if (!jSONObject.has(str)) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            return Y(str, jSONObject);
        }
        return null;
    }

    public static sr9 k0(sr9 sr9Var, h3b h3bVar, rg1 rg1Var, u73 u73Var, float f, dm2 dm2Var, int i) {
        if ((i & 4) != 0) {
            rg1Var = xe8.y;
        }
        rg1 rg1Var2 = rg1Var;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        return sr9Var.K(new i3b(h3bVar, rg1Var2, u73Var, f, dm2Var));
    }

    public static final void l0(cvf cvfVar, int i, Object obj) {
        int i2 = cvfVar.i(i);
        Object[] objArr = cvfVar.c;
        Object obj2 = objArr[i2];
        objArr[i2] = a13.a;
        if (obj == obj2) {
            return;
        }
        g13.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ")");
    }

    public static final void m0(ArrayList arrayList, int i, int i2) {
        int iV = V(i, arrayList);
        if (iV < 0) {
            iV = -(iV + 1);
        }
        while (iV < arrayList.size() && ((t87) arrayList.get(iV)).b < i2) {
        }
    }

    public static final LinkedHashMap n0(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                value = n0((Map) value);
            } else if (value instanceof List) {
                value = dq4.C((List) value);
            } else if (e77.i(value, JSONObject.NULL)) {
                value = null;
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object o0(File file, gt5 gt5Var, la3 la3Var) throws IOException {
        jb5 jb5Var;
        if (la3Var instanceof jb5) {
            jb5Var = (jb5) la3Var;
            int i = jb5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jb5Var.x = i - Integer.MIN_VALUE;
            } else {
                jb5Var = new jb5(la3Var);
            }
        } else {
            jb5Var = new jb5(la3Var);
        }
        Object obj = jb5Var.w;
        int i2 = jb5Var.x;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                File file2 = jb5Var.v;
                d26.N(obj);
                return obj;
            }
            d26.N(obj);
            jb5Var.v = file;
            jb5Var.x = 1;
            Object objJ = gt5Var.j(jb5Var);
            Object obj2 = jc3.q;
            return objJ == obj2 ? obj2 : objJ;
        } catch (IOException e) {
            if (!(e instanceof rc3)) {
                throw as4.z(file, e);
            }
            throw new rc3("Corruption in file " + file, e);
        }
    }

    public static void p0(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            w4.d(window, z);
        } else if (i >= 30) {
            qg.g(window, z);
        } else {
            rqh.G(window, z);
        }
    }

    public static final Map q0(JSONObject jSONObject, boolean z) {
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        return jk8.a0(new hgi(d9e.O(itKeys), new h97(z, (Object) jSONObject, (byte) 0)));
    }

    public static final ew r0(List list, ew ewVar) {
        Path path;
        l7b l7bVar;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        List list2 = list;
        ew ewVar2 = ewVar;
        Path path2 = ewVar2.a;
        Path path3 = ewVar2.a;
        int i = path2.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
        ewVar2.m();
        ewVar2.n(i);
        l7b l7bVar2 = list2.isEmpty() ? t6b.c : (l7b) list2.get(0);
        int size = list2.size();
        float f10 = 0.0f;
        int i2 = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (i2 < size) {
            l7b l7bVar3 = (l7b) list2.get(i2);
            if (l7bVar3 instanceof t6b) {
                ewVar2.f();
                path = path3;
                size = size;
                f10 = f10;
                i2 = i2;
                l7bVar = l7bVar3;
                f11 = f15;
                f13 = f11;
                f12 = f16;
                f14 = f12;
            } else {
                if (l7bVar3 instanceof f7b) {
                    f7b f7bVar = (f7b) l7bVar3;
                    float f17 = f7bVar.c;
                    f13 += f17;
                    float f18 = f7bVar.d;
                    f14 += f18;
                    path3.rMoveTo(f17, f18);
                    path = path3;
                    f15 = f13;
                    f16 = f14;
                } else if (l7bVar3 instanceof x6b) {
                    x6b x6bVar = (x6b) l7bVar3;
                    float f19 = x6bVar.c;
                    float f20 = x6bVar.d;
                    ewVar2.j(f19, f20);
                    f14 = f20;
                    f16 = f14;
                    path = path3;
                    f13 = f19;
                    f15 = f13;
                } else {
                    if (l7bVar3 instanceof e7b) {
                        e7b e7bVar = (e7b) l7bVar3;
                        float f21 = e7bVar.d;
                        float f22 = e7bVar.c;
                        path3.rLineTo(f22, f21);
                        f13 += f22;
                        f14 += f21;
                    } else if (l7bVar3 instanceof w6b) {
                        w6b w6bVar = (w6b) l7bVar3;
                        float f23 = w6bVar.d;
                        float f24 = w6bVar.c;
                        ewVar2.i(f24, f23);
                        f13 = f24;
                        path = path3;
                        f14 = f23;
                    } else if (l7bVar3 instanceof d7b) {
                        float f25 = ((d7b) l7bVar3).c;
                        path3.rLineTo(f25, f10);
                        f13 += f25;
                    } else if (l7bVar3 instanceof v6b) {
                        float f26 = ((v6b) l7bVar3).c;
                        ewVar2.i(f26, f14);
                        f13 = f26;
                    } else if (l7bVar3 instanceof j7b) {
                        float f27 = ((j7b) l7bVar3).c;
                        path3.rLineTo(f10, f27);
                        f14 += f27;
                    } else if (l7bVar3 instanceof k7b) {
                        float f28 = ((k7b) l7bVar3).c;
                        ewVar2.i(f13, f28);
                        f14 = f28;
                    } else if (l7bVar3 instanceof c7b) {
                        c7b c7bVar = (c7b) l7bVar3;
                        path3.rCubicTo(c7bVar.c, c7bVar.d, c7bVar.e, c7bVar.f, c7bVar.g, c7bVar.h);
                        Path path4 = path3;
                        float f29 = c7bVar.e + f13;
                        float f30 = c7bVar.f + f14;
                        f13 += c7bVar.g;
                        f14 += c7bVar.h;
                        f12 = f30;
                        path = path4;
                        size = size;
                        f10 = f10;
                        i2 = i2;
                        l7bVar = l7bVar3;
                        f11 = f29;
                    } else {
                        Path path5 = path3;
                        if (l7bVar3 instanceof u6b) {
                            u6b u6bVar = (u6b) l7bVar3;
                            ewVar2.g(u6bVar.c, u6bVar.d, u6bVar.e, u6bVar.f, u6bVar.g, u6bVar.h);
                            f4 = u6bVar.e;
                            f5 = u6bVar.f;
                            f6 = u6bVar.g;
                            f7 = u6bVar.h;
                        } else {
                            if (l7bVar3 instanceof h7b) {
                                if (l7bVar2.a) {
                                    f8 = f13 - f11;
                                    f9 = f14 - f12;
                                } else {
                                    f8 = f10;
                                    f9 = f8;
                                }
                                h7b h7bVar = (h7b) l7bVar3;
                                path5.rCubicTo(f8, f9, h7bVar.c, h7bVar.d, h7bVar.e, h7bVar.f);
                                path5 = path5;
                                float f31 = h7bVar.c + f13;
                                float f32 = h7bVar.d + f14;
                                f13 += h7bVar.e;
                                f14 += h7bVar.f;
                                f11 = f31;
                                f12 = f32;
                            } else if (l7bVar3 instanceof z6b) {
                                if (l7bVar2.a) {
                                    f13 = (f13 * 2.0f) - f11;
                                    f14 = (2.0f * f14) - f12;
                                }
                                z6b z6bVar = (z6b) l7bVar3;
                                ewVar.g(f13, f14, z6bVar.c, z6bVar.d, z6bVar.e, z6bVar.f);
                                f4 = z6bVar.c;
                                f5 = z6bVar.d;
                                f6 = z6bVar.e;
                                f7 = z6bVar.f;
                            } else {
                                if (l7bVar3 instanceof g7b) {
                                    g7b g7bVar = (g7b) l7bVar3;
                                    float f33 = g7bVar.f;
                                    float f34 = g7bVar.e;
                                    float f35 = g7bVar.d;
                                    float f36 = g7bVar.c;
                                    path5.rQuadTo(f36, f35, f34, f33);
                                    f4 = f36 + f13;
                                    f3 = f35 + f14;
                                    f13 += f34;
                                    f14 += f33;
                                } else if (l7bVar3 instanceof y6b) {
                                    y6b y6bVar = (y6b) l7bVar3;
                                    float f37 = y6bVar.f;
                                    float f38 = y6bVar.e;
                                    f3 = y6bVar.d;
                                    f4 = y6bVar.c;
                                    path5.quadTo(f4, f3, f38, f37);
                                    f14 = f37;
                                    f13 = f38;
                                } else if (l7bVar3 instanceof i7b) {
                                    if (l7bVar2.b) {
                                        f = f13 - f11;
                                        f2 = f14 - f12;
                                    } else {
                                        f = f10;
                                        f2 = f;
                                    }
                                    i7b i7bVar = (i7b) l7bVar3;
                                    float f39 = i7bVar.d;
                                    float f40 = i7bVar.c;
                                    path5.rQuadTo(f, f2, f40, f39);
                                    float f41 = f + f13;
                                    float f42 = f2 + f14;
                                    f13 += f40;
                                    f14 += f39;
                                    f11 = f41;
                                    f12 = f42;
                                } else if (l7bVar3 instanceof a7b) {
                                    if (l7bVar2.b) {
                                        f13 = (f13 * 2.0f) - f11;
                                        f14 = (2.0f * f14) - f12;
                                    }
                                    a7b a7bVar = (a7b) l7bVar3;
                                    float f43 = a7bVar.d;
                                    float f44 = a7bVar.c;
                                    path5.quadTo(f13, f14, f44, f43);
                                    path = path5;
                                    size = size;
                                    f10 = f10;
                                    i2 = i2;
                                    f11 = f13;
                                    f12 = f14;
                                    l7bVar = l7bVar3;
                                    f13 = f44;
                                    f14 = f43;
                                } else if (l7bVar3 instanceof b7b) {
                                    b7b b7bVar = (b7b) l7bVar3;
                                    float f45 = b7bVar.h + f13;
                                    float f46 = b7bVar.i + f14;
                                    size = size;
                                    i2 = i2;
                                    path = path5;
                                    f10 = 0.0f;
                                    R(ewVar, f13, f14, f45, f46, b7bVar.c, b7bVar.d, b7bVar.e, b7bVar.f, b7bVar.g);
                                    f11 = f45;
                                    f13 = f11;
                                    f12 = f46;
                                    f14 = f12;
                                    l7bVar = l7bVar3;
                                } else {
                                    path = path5;
                                    size = size;
                                    f10 = f10;
                                    i2 = i2;
                                    if (!(l7bVar3 instanceof s6b)) {
                                        qp3.c();
                                        return null;
                                    }
                                    s6b s6bVar = (s6b) l7bVar3;
                                    float f47 = s6bVar.i;
                                    float f48 = s6bVar.h;
                                    l7bVar = l7bVar3;
                                    R(ewVar, f13, f14, f48, f47, s6bVar.c, s6bVar.d, s6bVar.e, s6bVar.f, s6bVar.g);
                                    f12 = f47;
                                    f14 = f12;
                                    f11 = f48;
                                    f13 = f11;
                                }
                                f12 = f3;
                                path = path5;
                                size = size;
                                f10 = f10;
                                i2 = i2;
                                l7bVar = l7bVar3;
                                f11 = f4;
                            }
                            path = path5;
                        }
                        f12 = f5;
                        f13 = f6;
                        f14 = f7;
                        path = path5;
                        size = size;
                        f10 = f10;
                        i2 = i2;
                        l7bVar = l7bVar3;
                        f11 = f4;
                    }
                    path = path3;
                }
                l7bVar = l7bVar3;
            }
            i2++;
            list2 = list;
            ewVar2 = ewVar;
            path3 = path;
            size = size;
            l7bVar2 = l7bVar;
            f10 = f10;
        }
        return ewVar;
    }

    public static void s0(ArrayList arrayList, StringBuilder sb) {
        s47 s47VarY = zsk.Y(zsk.b0(0, arrayList.size()), 2);
        int i = s47VarY.q;
        int i2 = s47VarY.t;
        int i3 = s47VarY.u;
        if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
            return;
        }
        while (true) {
            String str = (String) arrayList.get(i);
            String str2 = (String) arrayList.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i == i2) {
                return;
            } else {
                i += i3;
            }
        }
    }

    public static final int t0(int i, float[] fArr, float f) {
        float f2 = f >= 0.0f ? f : 0.0f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (Math.abs(f2 - f) > 1.05E-6f) {
            f2 = Float.NaN;
        }
        fArr[i] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
    }

    public static int u0(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    @Override // defpackage.yp4
    public void A(long j) {
        T(Long.valueOf(j));
    }

    @Override // defpackage.i13
    public final yp4 C(xqb xqbVar, int i) {
        S(xqbVar, i);
        return m(xqbVar.j(i));
    }

    @Override // defpackage.yp4
    public void D(String str) {
        str.getClass();
        T(str);
    }

    @Override // defpackage.i13
    public final void E(i9e i9eVar, int i, float f) {
        i9eVar.getClass();
        S(i9eVar, i);
        p(f);
    }

    public void S(i9e i9eVar, int i) {
        i9eVar.getClass();
    }

    public final void T(Object obj) {
        throw new o9e("Non-serializable " + r1d.a(obj.getClass()) + " is not supported by " + r1d.a(getClass()) + " encoder");
    }

    @Override // defpackage.i13
    public void a(i9e i9eVar) {
        i9eVar.getClass();
    }

    @Override // defpackage.yp4
    public i13 c(i9e i9eVar) {
        i9eVar.getClass();
        return this;
    }

    @Override // defpackage.yp4
    public void e() {
        throw new o9e("'null' is not supported by default");
    }

    @Override // defpackage.yp4
    public void h(double d2) {
        T(Double.valueOf(d2));
    }

    @Override // defpackage.yp4
    public void i(short s) {
        T(Short.valueOf(s));
    }

    @Override // defpackage.i13
    public final void j(i9e i9eVar, int i, long j) {
        i9eVar.getClass();
        S(i9eVar, i);
        A(j);
    }

    @Override // defpackage.yp4
    public void k(byte b2) {
        T(Byte.valueOf(b2));
    }

    @Override // defpackage.yp4
    public void l(boolean z) {
        T(Boolean.valueOf(z));
    }

    @Override // defpackage.yp4
    public yp4 m(i9e i9eVar) {
        i9eVar.getClass();
        return this;
    }

    @Override // defpackage.i13
    public final void n(i9e i9eVar, int i, boolean z) {
        i9eVar.getClass();
        S(i9eVar, i);
        l(z);
    }

    @Override // defpackage.i13
    public final void o(i9e i9eVar, int i, id7 id7Var, Object obj) {
        i9eVar.getClass();
        id7Var.getClass();
        S(i9eVar, i);
        g(id7Var, obj);
    }

    @Override // defpackage.yp4
    public void p(float f) {
        T(Float.valueOf(f));
    }

    @Override // defpackage.i13
    public final void q(i9e i9eVar, int i, double d2) {
        i9eVar.getClass();
        S(i9eVar, i);
        h(d2);
    }

    @Override // defpackage.i13
    public final void r(xqb xqbVar, int i, byte b2) {
        S(xqbVar, i);
        k(b2);
    }

    @Override // defpackage.yp4
    public void s(char c2) {
        T(Character.valueOf(c2));
    }

    @Override // defpackage.yp4
    public void t(i9e i9eVar, int i) {
        i9eVar.getClass();
        T(Integer.valueOf(i));
    }

    @Override // defpackage.i13
    public final void u(xqb xqbVar, int i, short s) {
        S(xqbVar, i);
        i(s);
    }

    @Override // defpackage.i13
    public final void v(int i, int i2, i9e i9eVar) {
        i9eVar.getClass();
        S(i9eVar, i);
        y(i2);
    }

    @Override // defpackage.i13
    public final void w(i9e i9eVar, int i, String str) {
        i9eVar.getClass();
        str.getClass();
        S(i9eVar, i);
        D(str);
    }

    @Override // defpackage.i13
    public final void x(xqb xqbVar, int i, char c2) {
        S(xqbVar, i);
        s(c2);
    }

    @Override // defpackage.yp4
    public void y(int i) {
        T(Integer.valueOf(i));
    }

    @Override // defpackage.i13
    public void z(i9e i9eVar, int i, id7 id7Var, Object obj) {
        i9eVar.getClass();
        id7Var.getClass();
        S(i9eVar, i);
        if (id7Var.e().c()) {
            g(id7Var, obj);
        } else if (obj == null) {
            e();
        } else {
            g(id7Var, obj);
        }
    }
}
