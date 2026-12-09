package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.icu.text.SimpleDateFormat;
import android.icu.util.TimeZone;
import android.media.Image;
import android.net.Uri;
import android.os.Build;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xg7 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;

    /* JADX WARN: Code duplicated, block: B:105:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:108:0x0311  */
    /* JADX WARN: Code duplicated, block: B:111:0x0323  */
    /* JADX WARN: Code duplicated, block: B:113:0x0336  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r35v0 */
    /* JADX WARN: Type inference failed for: r35v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [et5] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v31, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v10, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    public static final void A(et5 et5Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, ut5 ut5Var, xt5 xt5Var, ut5 ut5Var2, ut5 ut5Var3, ut5 ut5Var4, l0a l0aVar, uu5 uu5Var, int i) {
        ?? r8;
        qnc qncVar;
        Boolean bool;
        nv9 nv9Var;
        cyf cyfVar;
        e4a e4aVar;
        jy1 jy1Var;
        Object obj;
        jy1 jy1Var2;
        Object obj2;
        boolean zI;
        Object obj3;
        ?? r5;
        boolean z;
        jy1 jy1Var3;
        boolean zI2;
        Object obj4;
        uu5 uu5Var2;
        qnc qncVar2;
        Object obj5;
        fj3 fj3Var;
        jy1 jy1Var4;
        ?? r15;
        ?? r9;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(-1029617233);
        int i2 = i | (uu5Var3.i(et5Var) ? 4 : 2) | (uu5Var3.i(gt5Var) ? 32 : 16) | (uu5Var3.i(gt5Var2) ? 256 : 128) | (uu5Var3.i(gt5Var3) ? 2048 : 1024) | (uu5Var3.i(gt5Var4) ? 16384 : 8192) | (uu5Var3.i(ut5Var) ? 131072 : 65536) | (uu5Var3.i(xt5Var) ? 1048576 : 524288) | (uu5Var3.i(ut5Var2) ? 8388608 : 4194304) | (uu5Var3.i(ut5Var3) ? 67108864 : 33554432) | (uu5Var3.i(ut5Var4) ? 536870912 : 268435456);
        if (uu5Var3.Y(i2 & 1, ((i2 & 306783379) == 306783378 && ((uu5Var3.i(l0aVar) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            uu5Var3.d0();
            if ((i & 1) != 0 && !uu5Var3.D()) {
                uu5Var3.b0();
            }
            uu5Var3.s();
            wzi wziVarA = zl9.a(uu5Var3);
            zk4 zk4Var = zl9.a;
            qnc qncVar3 = (qnc) d26.R(r1d.a(qnc.class), wziVarA, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA), uu5Var3);
            wzi wziVarA2 = zl9.a(uu5Var3);
            fj3 fj3Var2 = (fj3) d26.R(r1d.a(fj3.class), wziVarA2, null, (szi) uu5Var3.k(zk4Var), v76.I(wziVarA2), uu5Var3);
            Object objT = uu5Var3.T();
            jy1 jy1Var5 = a13.a;
            Object obj6 = objT;
            if (objT == jy1Var5) {
                f4b f4bVarB = tl8.B(null);
                uu5Var3.t0(f4bVarB);
                obj6 = f4bVarB;
            }
            e4a e4aVar2 = (e4a) obj6;
            e4a e4aVarB = zsk.B(l0aVar.L, uu5Var3);
            l6g l6gVar = st.b;
            Context context = (Context) uu5Var3.k(l6gVar);
            Boolean boolValueOf = Boolean.valueOf(((nz9) e4aVarB.getValue()).a);
            boolean zG = uu5Var3.g(e4aVarB) | uu5Var3.i(context) | uu5Var3.i(l0aVar);
            Object objT2 = uu5Var3.T();
            if (zG || objT2 == jy1Var5) {
                qncVar = qncVar3;
                bool = boolValueOf;
                iw1 iw1Var = new iw1(context, l0aVar, e4aVarB, null, (byte) 20);
                nv9Var = null;
                uu5Var3.t0(iw1Var);
                objT2 = iw1Var;
            } else {
                qncVar = qncVar3;
                bool = boolValueOf;
                nv9Var = null;
            }
            jn4.h((ut5) objT2, uu5Var3, bool);
            e4a e4aVarB2 = zsk.B(l0aVar.x.g, uu5Var3);
            Object objT3 = uu5Var3.T();
            Object objF = objT3;
            if (objT3 == jy1Var5) {
                objF = cg5.f(uu5Var3);
            }
            cyf cyfVar2 = (cyf) objF;
            Context context2 = (Context) uu5Var3.k(l6gVar);
            ut5 ut5VarJ0 = h7e.j0(uu5Var3);
            String strD0 = ual.d0(R.string.error_occurred, uu5Var3);
            String strD1 = ual.d0(R.string.retry, uu5Var3);
            yd9 yd9Var = ((nz9) e4aVarB.getValue()).c;
            nz9 nz9Var = (nz9) e4aVarB.getValue();
            Boolean boolValueOf2 = Boolean.valueOf((nz9Var.b || nz9Var.d == null) ? false : true);
            boolean zG2 = uu5Var3.g(e4aVarB) | uu5Var3.g(strD0) | uu5Var3.g(strD1) | uu5Var3.i(l0aVar);
            Object objT4 = uu5Var3.T();
            if (zG2 || objT4 == jy1Var5) {
                cyfVar = cyfVar2;
                e4aVar = e4aVarB2;
                jy1Var = jy1Var5;
                ha haVar = new ha(cyfVar, strD0, strD1, l0aVar, e4aVarB, null, (byte) 15);
                e4aVarB = e4aVarB;
                uu5Var3.t0(haVar);
                obj = haVar;
            } else {
                cyfVar = cyfVar2;
                e4aVar = e4aVarB2;
                jy1Var = jy1Var5;
                obj = objT4;
            }
            jn4.i(yd9Var, boolValueOf2, (ut5) obj, uu5Var3);
            Object objT5 = uu5Var3.T();
            Object obj7 = objT5;
            if (objT5 == jy1Var) {
                f4b f4bVarB2 = tl8.B(nv9Var);
                uu5Var3.t0(f4bVarB2);
                obj7 = f4bVarB2;
            }
            e4a e4aVar3 = (e4a) obj7;
            e4a e4aVar4 = e4aVarB;
            jy1 jy1Var6 = jy1Var;
            uu5 uu5Var4 = uu5Var;
            ick.d(new ggc[]{qb8.a.a(((nz9) e4aVarB.getValue()).t), m20.c.a(((nz9) e4aVarB.getValue()).M)}, ul8.N(1558740591, new uy9(cyfVar, e4aVar4, l0aVar, et5Var, gt5Var, gt5Var2, context2, fj3Var2, gt5Var3, ut5Var, xt5Var, ut5Var2, ut5Var3, ut5Var4, ut5VarJ0, e4aVar, e4aVar3, e4aVar2), uu5Var4), uu5Var4, 48);
            nv9 nv9Var2 = ((nz9) e4aVar4.getValue()).d;
            if (nv9Var2 == null || !((nz9) e4aVar4.getValue()).P) {
                nv9Var2 = nv9Var;
            }
            if (nv9Var2 == null) {
                uu5Var4.i0(1341696355);
                uu5Var4.r(false);
                jy1Var3 = jy1Var6;
                z = false;
                uu5Var2 = uu5Var4;
            } else {
                byte b2 = 0;
                uu5Var4.i0(1341696356);
                String strE0 = ual.e0(R.string.rate_item, new Object[]{nv9Var2.b}, uu5Var4);
                Integer num = ((nz9) e4aVar4.getValue()).L;
                Double d2 = ((nz9) e4aVar4.getValue()).M;
                Object objValueOf = d2;
                if (d2 == null) {
                    objValueOf = num != null ? Double.valueOf(num.intValue()) : nv9Var;
                }
                boolean zI3 = uu5Var4.i(l0aVar);
                Object objT6 = uu5Var4.T();
                if (zI3) {
                    jy1Var2 = jy1Var6;
                } else {
                    jy1Var2 = jy1Var6;
                    obj2 = objT6;
                    if (objT6 == jy1Var2) {
                    }
                    et5 et5Var2 = (et5) obj2;
                    zI = uu5Var4.i(l0aVar);
                    Object objT7 = uu5Var4.T();
                    obj3 = objT7;
                    if (zI || objT7 == jy1Var2) {
                        ux9 ux9Var = new ux9(l0aVar, b2);
                        uu5Var4.t0(ux9Var);
                        obj3 = ux9Var;
                    }
                    gt5 gt5Var5 = (gt5) obj3;
                    if (((nz9) e4aVar4.getValue()).L != null) {
                        uu5Var4.i0(646056193);
                        zI2 = uu5Var4.i(l0aVar);
                        Object objT8 = uu5Var4.T();
                        obj4 = objT8;
                        if (zI2 || objT8 == jy1Var2) {
                            gy9 gy9Var = new gy9(l0aVar, b2);
                            uu5Var4.t0(gy9Var);
                            obj4 = gy9Var;
                        }
                        uu5Var4.r(false);
                        r5 = (et5) obj4;
                    } else {
                        uu5Var4.i0(646145907);
                        uu5Var4.r(false);
                        r5 = nv9Var;
                    }
                    z = false;
                    jy1Var3 = jy1Var2;
                    ktc.c(strE0, null, objValueOf, et5Var2, gt5Var5, r5, 0L, 0L, uu5Var, 0, 194);
                    uu5 uu5Var5 = uu5Var;
                    uu5Var5.r(false);
                    uu5Var2 = uu5Var5;
                }
                gy9 gy9Var2 = new gy9(l0aVar, (byte) 2);
                uu5Var4.t0(gy9Var2);
                obj2 = gy9Var2;
                et5 et5Var3 = (et5) obj2;
                zI = uu5Var4.i(l0aVar);
                Object objT9 = uu5Var4.T();
                obj3 = objT9;
                if (zI) {
                    ux9 ux9Var2 = new ux9(l0aVar, b2);
                    uu5Var4.t0(ux9Var2);
                    obj3 = ux9Var2;
                } else {
                    ux9 ux9Var3 = new ux9(l0aVar, b2);
                    uu5Var4.t0(ux9Var3);
                    obj3 = ux9Var3;
                }
                gt5 gt5Var6 = (gt5) obj3;
                if (((nz9) e4aVar4.getValue()).L != null) {
                    uu5Var4.i0(646056193);
                    zI2 = uu5Var4.i(l0aVar);
                    Object objT10 = uu5Var4.T();
                    obj4 = objT10;
                    if (zI2) {
                        gy9 gy9Var3 = new gy9(l0aVar, b2);
                        uu5Var4.t0(gy9Var3);
                        obj4 = gy9Var3;
                    } else {
                        gy9 gy9Var4 = new gy9(l0aVar, b2);
                        uu5Var4.t0(gy9Var4);
                        obj4 = gy9Var4;
                    }
                    uu5Var4.r(false);
                    r5 = (et5) obj4;
                } else {
                    uu5Var4.i0(646145907);
                    uu5Var4.r(false);
                    r5 = nv9Var;
                }
                z = false;
                jy1Var3 = jy1Var2;
                ktc.c(strE0, null, objValueOf, et5Var3, gt5Var6, r5, 0L, 0L, uu5Var, 0, 194);
                uu5 uu5Var6 = uu5Var;
                uu5Var6.r(false);
                uu5Var2 = uu5Var6;
            }
            v82 v82Var = (v82) e4aVar.getValue();
            nv9 nv9Var3 = ((nz9) e4aVar4.getValue()).d;
            boolean zI4 = uu5Var2.i(l0aVar);
            Object objT11 = uu5Var2.T();
            if (zI4 || objT11 == jy1Var3) {
                wc9 wc9Var = new wc9(1, l0aVar, l0a.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/movie/MovieDetailAction;)V", 0, (byte) 2);
                uu5Var2.t0(wc9Var);
                objT11 = wc9Var;
            }
            x(v82Var, nv9Var3, (gt5) ((fu5) objT11), uu5Var2, z ? 1 : 0);
            qh9 qh9Var = (qh9) r17.getValue();
            if (qh9Var == null) {
                uu5Var2.i0(1342386818);
                uu5Var2.r(z);
                jy1Var4 = jy1Var3;
                fj3Var = fj3Var2;
                r9 = uu5Var2;
                r15 = z;
            } else {
                Map map = qh9Var.j;
                uu5Var2.i0(1342386819);
                boolean zG3 = uu5Var2.g(qh9Var);
                Object objT12 = uu5Var2.T();
                if (zG3 || objT12 == jy1Var3) {
                    qncVar2 = qncVar;
                    snc sncVarH = qncVar2.h(qh9Var);
                    uu5Var2.t0(sncVarH);
                    obj5 = sncVarH;
                } else {
                    qncVar2 = qncVar;
                    obj5 = objT12;
                }
                snc sncVar = (snc) obj5;
                Object objT13 = uu5Var2.T();
                Object obj8 = objT13;
                if (objT13 == jy1Var3) {
                    ss5 ss5Var = new ss5(e4aVar3, (byte) 28);
                    uu5Var2.t0(ss5Var);
                    obj8 = ss5Var;
                }
                et5 et5Var4 = (et5) obj8;
                String str = qh9Var.a;
                String str2 = qh9Var.c;
                Integer num2 = qh9Var.d;
                String str3 = qh9Var.f;
                String str4 = qh9Var.e;
                Double d3 = qh9Var.h;
                String str5 = qh9Var.m;
                String str6 = (String) map.get(zs6.u);
                String str7 = (String) map.get(zs6.v);
                ?? G0 = str7 != null ? edg.G0(10, str7) : nv9Var;
                String str8 = (String) map.get(zs6.z);
                str.getClass();
                str2.getClass();
                nj3 nj3Var = new nj3(r48.q, str, str2, num2 != null ? String.valueOf(num2.intValue()) : nv9Var, str3, str4, d3, str5, str6, G0, str8, null, null, null, null, null, null, null, 260096);
                fj3Var = r14;
                jy1Var4 = jy1Var3;
                roc.a(sncVar, qncVar2, et5Var4, null, null, null, fj3Var, nj3Var, null, null, null, null, null, uu5Var, 384, 0, 7992);
                uu5 uu5Var7 = uu5Var;
                r15 = 0;
                uu5Var7.r(false);
                r9 = uu5Var7;
            }
            pgb pgbVar = (pgb) r18.getValue();
            if (pgbVar == null) {
                r9.i0(1343323359);
                r9.r(r15);
            } else {
                r9.i0(1343323360);
                Object objT14 = r9.T();
                Object obj9 = objT14;
                if (objT14 == jy1Var4) {
                    my9 my9Var = new my9(e4aVar2, (byte) 1);
                    r9.t0(my9Var);
                    obj9 = my9Var;
                }
                fj3 fj3Var3 = fj3Var;
                q7b.f(pgbVar, (et5) obj9, fj3Var3, gt5Var4, null, r9, ((i2 >> 3) & 7168) | 48);
                fj3Var = fj3Var3;
                r9.r(r15);
            }
            tl8.b(fj3Var, r9, r15);
            r8 = r9;
        } else {
            uu5Var3.b0();
            r8 = uu5Var3;
        }
        f0d f0dVarW = r8.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rq3(et5Var, gt5Var, gt5Var2, gt5Var3, gt5Var4, ut5Var, xt5Var, ut5Var2, ut5Var3, ut5Var4, l0aVar, i);
        }
    }

    public static final boolean A0(lk5 lk5Var, sm4 sm4Var) {
        Object[] objArr = new lk5[16];
        if (!lk5Var.q.F) {
            j17.c("visitChildren called on an unattached node");
        }
        h4a h4aVar = new h4a(0, new rr9[16]);
        rr9 rr9Var = lk5Var.q;
        rr9 rr9Var2 = rr9Var.x;
        if (rr9Var2 == null) {
            rn3.p(h4aVar, rr9Var);
        } else {
            h4aVar.b(rr9Var2);
        }
        int i = 0;
        while (true) {
            int i2 = h4aVar.u;
            if (i2 == 0) {
                break;
            }
            rr9 rr9VarK = (rr9) h4aVar.m(i2 - 1);
            if ((rr9VarK.v & 1024) == 0) {
                rn3.p(h4aVar, rr9VarK);
            } else {
                while (rr9VarK != null) {
                    if ((rr9VarK.u & 1024) != 0) {
                        h4a h4aVar2 = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof lk5) {
                                lk5 lk5Var2 = (lk5) rr9VarK;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length << 1)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = lk5Var2;
                                i = i3;
                            } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                int i4 = 0;
                                for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                    if ((rr9Var3.u & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            rr9VarK = rr9Var3;
                                        } else {
                                            if (h4aVar2 == null) {
                                                h4aVar2 = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar2.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar2.b(rr9Var3);
                                        }
                                    }
                                }
                                if (i4 != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar2);
                        }
                        break;
                    }
                    rr9VarK = rr9VarK.x;
                }
            }
        }
        Arrays.sort(objArr, 0, i, pk5.t);
        int i5 = i - 1;
        if (i5 < objArr.length) {
            while (i5 >= 0) {
                lk5 lk5Var3 = (lk5) objArr[i5];
                if (gq4.b0(lk5Var3) && Z(lk5Var3, sm4Var)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    public static final void B(final nv9 nv9Var, final boolean z, final boolean z2, final et5 et5Var, sr9 sr9Var, uu5 uu5Var, final int i) {
        int i2;
        final et5 et5Var2;
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        String strE0;
        boolean z3;
        qg1 qg1Var = xe8.E;
        uu5Var.k0(-8899707);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(nv9Var) ? 4 : 2) | i;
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
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 2048 : 1024;
        } else {
            et5Var2 = et5Var;
        }
        int i3 = i2 | 24576;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            Integer num = nv9Var.i;
            String strValueOf = null;
            if (num == null || num.intValue() <= 0) {
                num = null;
            }
            if (num == null) {
                uu5Var.i0(1157129251);
                uu5Var.r(false);
                strE0 = null;
            } else {
                uu5Var.i0(1157129252);
                int iIntValue = num.intValue();
                int i4 = iIntValue / 60;
                int i5 = iIntValue % 60;
                if (i4 > 0) {
                    uu5Var.i0(92260077);
                    strE0 = ual.e0(R.string.duration_hours_minutes, new Object[]{Integer.valueOf(i4), Integer.valueOf(i5)}, uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(92351930);
                    strE0 = ual.e0(R.string.duration_minutes, new Object[]{Integer.valueOf(i5)}, uu5Var);
                    uu5Var.r(false);
                }
                uu5Var.r(false);
            }
            ea8 ea8Var = nv9Var.j;
            if (ea8Var != null) {
                gu3 gu3Var = gu3.a;
                if (ea8Var.compareTo(gu3.N()) > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (ea8Var != null) {
                uu5Var.i0(1157559098);
                gu3 gu3Var2 = gu3.a;
                strValueOf = gu3.h(ea8Var, gu3.v());
                if (z3) {
                    uu5Var.i0(37343385);
                    strValueOf = ual.e0(R.string.detail_coming_on, new Object[]{strValueOf}, uu5Var);
                } else {
                    uu5Var.i0(37345198);
                }
                uu5Var.r(false);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1157743827);
                uu5Var.r(false);
                Integer num2 = nv9Var.c;
                if (num2 != null) {
                    strValueOf = String.valueOf(num2.intValue());
                }
            }
            final pr9 pr9Var = pr9.q;
            if (strE0 == null && strValueOf == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5() { // from class: yx9
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        int i6 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i6 | 1);
                                xg7.B(nv9Var, z, z2, et5Var2, pr9Var, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i6 | 1);
                                xg7.B(nv9Var, z, z2, et5Var2, pr9Var, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                cz2 cz2VarN = ul8.N(1136504662, new zx9(strE0, z2, strValueOf, z, et5Var), uu5Var);
                if (z2) {
                    uu5Var.i0(1158687343);
                    sr9 sr9VarR = zr4.R(uu5Var, ttf.f(pr9Var, 1.0f));
                    xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var, 48);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarR);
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
                    bjb.v(6, cz2VarN, uu5Var, true, false);
                } else {
                    uu5Var.i0(1158869282);
                    dq4.a(ttf.f(pr9Var, 1.0f), new ee0(0.0f, true, new ds()), new ee0(2.0f, true, new ds()), qg1Var, 0, 0, ul8.N(-911998587, new i20(cz2VarN, (byte) 5), uu5Var), uu5Var, 1576368, 48);
                    uu5Var.r(false);
                }
                sr9Var2 = pr9Var;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5() { // from class: yx9
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i6 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i6 | 1);
                            xg7.B(nv9Var, z, z2, et5Var, sr9Var2, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i6 | 1);
                            xg7.B(nv9Var, z, z2, et5Var, sr9Var2, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final boolean B0(lk5 lk5Var, sm4 sm4Var) {
        Object[] objArr = new lk5[16];
        if (!lk5Var.q.F) {
            j17.c("visitChildren called on an unattached node");
        }
        h4a h4aVar = new h4a(0, new rr9[16]);
        rr9 rr9Var = lk5Var.q;
        rr9 rr9Var2 = rr9Var.x;
        if (rr9Var2 == null) {
            rn3.p(h4aVar, rr9Var);
        } else {
            h4aVar.b(rr9Var2);
        }
        int i = 0;
        while (true) {
            int i2 = h4aVar.u;
            if (i2 == 0) {
                break;
            }
            rr9 rr9VarK = (rr9) h4aVar.m(i2 - 1);
            if ((rr9VarK.v & 1024) == 0) {
                rn3.p(h4aVar, rr9VarK);
            } else {
                while (rr9VarK != null) {
                    if ((rr9VarK.u & 1024) != 0) {
                        h4a h4aVar2 = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof lk5) {
                                lk5 lk5Var2 = (lk5) rr9VarK;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length << 1)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = lk5Var2;
                                i = i3;
                            } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                int i4 = 0;
                                for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                    if ((rr9Var3.u & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            rr9VarK = rr9Var3;
                                        } else {
                                            if (h4aVar2 == null) {
                                                h4aVar2 = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar2.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar2.b(rr9Var3);
                                        }
                                    }
                                }
                                if (i4 != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar2);
                        }
                        break;
                    }
                    rr9VarK = rr9VarK.x;
                }
            }
        }
        Arrays.sort(objArr, 0, i, pk5.t);
        for (int i5 = 0; i5 < i; i5++) {
            lk5 lk5Var3 = (lk5) objArr[i5];
            if (gq4.b0(lk5Var3) && m0(lk5Var3, sm4Var)) {
                return true;
            }
        }
        return false;
    }

    public static final void C(final osh oshVar, final String str, final float f, final d5g d5gVar, final v2 v2Var, final ea6 ea6Var, uu5 uu5Var, final int i) {
        d5g d5gVar2;
        f0d f0dVarW;
        ut5 ut5Var;
        Object next;
        uu5Var.k0(162933534);
        int i2 = i | (uu5Var.g(oshVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128) | (uu5Var.g(d5gVar) ? 2048 : 1024) | (uu5Var.i(v2Var) ? 16384 : 8192) | (uu5Var.g(ea6Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Context context = (Context) uu5Var.k(st.b);
            boolean zBooleanValue = ((Boolean) uu5Var.k(gy6.a)).booleanValue();
            String strA = oshVar.a();
            jy1 jy1Var = a13.a;
            if (strA != null) {
                uu5Var.i0(640252866);
                int i3 = i2 & 14;
                boolean z = i3 == 4;
                Object objT = uu5Var.T();
                if (z || objT == jy1Var) {
                    objT = new jy9(oshVar, (byte) 1);
                    uu5Var.t0(objT);
                }
                et5 et5Var = (et5) objT;
                boolean z2 = i3 == 4;
                Object objT2 = uu5Var.T();
                if (z2 || objT2 == jy1Var) {
                    objT2 = new jy9(oshVar, (byte) 2);
                    uu5Var.t0(objT2);
                }
                gq4.v(strA, f, et5Var, (et5) objT2, null, uu5Var, (i2 >> 3) & 112);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(oshVar, str, f, d5gVar, v2Var, ea6Var, i, b2) { // from class: zy9
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ osh t;
                    public final /* synthetic */ String u;
                    public final /* synthetic */ float v;
                    public final /* synthetic */ d5g w;
                    public final /* synthetic */ v2 x;
                    public final /* synthetic */ ea6 y;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                xg7.C(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                xg7.C(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                d5gVar2 = d5gVar;
                uu5Var.i0(640470052);
                uu5Var.r(false);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                pr9 pr9Var = pr9.q;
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
                boolean z3 = (i2 & 7168) == 2048;
                Object objT3 = uu5Var.T();
                if (z3 || objT3 == jy1Var) {
                    objT3 = new va(d5gVar2, (byte) 6);
                    uu5Var.t0(objT3);
                }
                sy1.h(f, (i2 >> 3) & 126, 0, uu5Var, n86.l(ick.Z(sr9VarH, (gt5) objT3), ea6Var, -1.0f, uu5Var), str);
                Iterator<E> it = v2Var.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((ai9) next).b != myi.q);
                ai9 ai9Var = (ai9) next;
                String str2 = ai9Var != null ? ai9Var.a : null;
                if (str2 == null) {
                    uu5Var.i0(-2004750283);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-2004750282);
                    boolean z4 = str == null || str.length() == 0;
                    ick.c(n86.d.a(z4 ? null : n86.m(ea6Var, uu5Var)), ul8.N(169376486, new az9(str2, zBooleanValue, oshVar, context, !z4, (byte) 0), uu5Var), uu5Var, 56);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        d5gVar2 = d5gVar;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            final d5g d5gVar3 = d5gVar2;
            ut5Var = new ut5(oshVar, str, f, d5gVar3, v2Var, ea6Var, i, b3) { // from class: zy9
                public final /* synthetic */ byte q;
                public final /* synthetic */ osh t;
                public final /* synthetic */ String u;
                public final /* synthetic */ float v;
                public final /* synthetic */ d5g w;
                public final /* synthetic */ v2 x;
                public final /* synthetic */ ea6 y;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            xg7.C(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            xg7.C(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final String C0(ne6 ne6Var, v30 v30Var, uu5 uu5Var) {
        ne6Var.getClass();
        v30Var.getClass();
        if (e77.i(ne6Var.d, "movie")) {
            uu5Var.i0(-73618711);
            String strL = ne6Var.g;
            if (strL == null) {
                strL = cg5.l(uu5Var, -1942036858, R.string.unknown_title, uu5Var, false);
            } else {
                uu5Var.i0(-1942037447);
                uu5Var.r(false);
            }
            uu5Var.r(false);
            return strL;
        }
        uu5Var.i0(-73548341);
        String strL2 = ne6Var.k;
        if (strL2 == null) {
            strL2 = cg5.l(uu5Var, -1942033498, R.string.unknown_title, uu5Var, false);
        } else {
            uu5Var.i0(-1942034056);
            uu5Var.r(false);
        }
        String strR = q6e.R(v30Var, strL2, ne6Var.l);
        uu5Var.r(false);
        return strR;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01da  */
    /* JADX WARN: Code duplicated, block: B:79:0x0160  */
    public static final void D(vjh vjhVar, v2 v2Var, boolean z, id9 id9Var, boolean z2, et5 et5Var, uu5 uu5Var, int i) {
        ArrayList arrayList;
        uu5Var.k0(-990346815);
        int i2 = i | (uu5Var.i(vjhVar) ? 4 : 2) | (uu5Var.i(v2Var) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(id9Var) ? 2048 : 1024) | (uu5Var.h(z2) ? 16384 : 8192);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Context context = (Context) uu5Var.k(st.b);
            boolean zG = uu5Var.g(vjhVar) | uu5Var.g(v2Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                Object t07Var = null;
                if (vjhVar != null) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : v2Var) {
                        if (hashSet.add(((if9) obj2).a)) {
                            arrayList2.add(obj2);
                        }
                    }
                    String strR0 = ql2.R0(arrayList2, ", ", null, null, new md9((byte) 19), 30);
                    if (xcg.X0(strR0)) {
                        strR0 = null;
                    }
                    Set set = z07.a;
                    pw7 pw7VarW = bn1.w();
                    String str = vjhVar.d;
                    if (str != null) {
                        if (xcg.X0(str)) {
                            str = null;
                        }
                        if (str != null) {
                            pw7VarW.add(new v07(R.string.info_original_title, str, null));
                        }
                    }
                    if (strR0 != null) {
                        if (xcg.X0(strR0)) {
                            strR0 = null;
                        }
                        if (strR0 != null) {
                            pw7VarW.add(new v07(R.string.detail_directed_by, strR0, null));
                        }
                    }
                    String str2 = vjhVar.n;
                    if (str2 != null) {
                        if (xcg.X0(str2)) {
                            str2 = null;
                        }
                        if (str2 != null) {
                            pw7VarW.add(new v07(R.string.info_status, str2, bf3.K(str2)));
                        }
                    }
                    Integer num = vjhVar.f;
                    if (num != null) {
                        int iIntValue = num.intValue();
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        if (iIntValue <= 0) {
                            numValueOf = null;
                        }
                        String strB = numValueOf != null ? nxb.b(numValueOf.intValue(), true) : null;
                        if (strB != null) {
                            pw7VarW.add(new v07(R.string.info_runtime, strB, null));
                        }
                    }
                    Long l = vjhVar.z;
                    if (l != null) {
                        if (l.longValue() <= 0) {
                            l = null;
                        }
                        if (l != null) {
                            pw7VarW.add(new v07(R.string.info_budget, z07.e(l.longValue()), null));
                        }
                    }
                    Long l2 = vjhVar.A;
                    if (l2 != null) {
                        if (l2.longValue() <= 0) {
                            l2 = null;
                        }
                        if (l2 != null) {
                            pw7VarW.add(new v07(R.string.info_revenue, z07.e(l2.longValue()), null));
                        }
                    }
                    String strD = z07.d(vjhVar.u);
                    if (strD != null) {
                        pw7VarW.add(new v07(R.string.info_original_language, strD, null));
                    }
                    String strG = z07.g(vjhVar.x);
                    if (strG != null) {
                        pw7VarW.add(new v07(R.string.info_spoken_languages, strG, null));
                    }
                    List list = vjhVar.w;
                    if (list != null) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str3 = ((nlh) it.next()).b;
                            if (xcg.X0(str3)) {
                                str3 = null;
                            }
                            if (str3 != null) {
                                arrayList3.add(str3);
                            }
                        }
                        if (arrayList3.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = arrayList3;
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        pw7VarW.add(new v07(R.string.info_production_countries, ql2.R0(arrayList, ", ", null, null, null, 62), null));
                    }
                    Iterable iterable = vjhVar.v;
                    if (iterable == null) {
                        iterable = mp4.q;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : iterable) {
                        if (!xcg.X0((String) obj3)) {
                            arrayList4.add(obj3);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        pw7VarW.add(new v07(R.string.info_origin_country, ql2.R0(arrayList4, ", ", null, null, new et6((byte) 8), 30), null));
                    }
                    String str4 = vjhVar.y;
                    if (str4 != null) {
                        if (xcg.X0(str4)) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            pw7VarW.add(new u07(str4));
                        }
                    }
                    pw7 pw7VarN = bn1.n(pw7VarW);
                    if (!pw7VarN.isEmpty()) {
                        t07Var = new t07(ayc.k0(pw7VarN));
                    }
                }
                objT = t07Var;
                uu5Var.t0(objT);
            }
            t07 t07Var2 = (t07) objT;
            mf9 mf9Var = (mf9) uu5Var.k(qb8.a);
            boolean zI = uu5Var.i(context);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new r31(context, b2);
                uu5Var.t0(objT2);
            }
            yy1.q(z, id9Var, z2, mf9Var, t07Var2, (gt5) objT2, et5Var, uu5Var, ((i2 >> 6) & 1022) | 1572864);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(vjhVar, v2Var, z, id9Var, z2, et5Var, i);
        }
    }

    public static final void D0(ne6 ne6Var, a6a a6aVar, li9 li9Var) {
        ne6Var.getClass();
        boolean z = ne6Var.t;
        a6aVar.getClass();
        li9Var.getClass();
        ut5 ut5Var = li9Var.b;
        if (e77.i(ne6Var.d, "movie")) {
            String str = ne6Var.e;
            wh9 wh9Var = wh9.t;
            String str2 = ne6Var.g;
            rh9.a(a6aVar, str, wh9Var, str2 == null ? "" : str2, ne6Var.t, ne6Var.h, ne6Var.q, ne6Var.r, null, ne6Var.s, ne6Var.o, null, null, null, null, null, ne6Var.f, null, null, true, 228480);
            ut5Var.p(ne6Var.e, Boolean.valueOf(z));
            return;
        }
        boolean zA = ne6Var.a();
        String str3 = ne6Var.i;
        if (zA) {
            if (str3 != null) {
                wh9 wh9Var2 = wh9.t;
                String str4 = ne6Var.k;
                rh9.a(a6aVar, str3, wh9Var2, str4 == null ? "" : str4, ne6Var.t, null, ne6Var.q, ne6Var.r, null, ne6Var.s, ne6Var.o, null, null, null, null, null, ne6Var.j, null, null, true, 228496);
                ut5Var.p(str3, Boolean.valueOf(z));
                return;
            }
            return;
        }
        Integer num = ne6Var.m;
        Integer num2 = ne6Var.n;
        if (str3 == null || num == null || num2 == null) {
            hi9.g(ne6Var, a6aVar, li9Var.c);
        } else {
            li9Var.d.n(str3, num, num2, ne6Var.j);
        }
    }

    public static final void E(nv9 nv9Var, boolean z, boolean z2, boolean z3, wt5 wt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        boolean z4;
        sr9 sr9Var2;
        uu5Var.k0(1207107762);
        int i2 = (uu5Var.i(nv9Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            z4 = z;
            i2 |= uu5Var.h(z4) ? 32 : 16;
        } else {
            z4 = z;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? uu5Var.g(wt5Var) : uu5Var.i(wt5Var) ? 16384 : 8192;
        }
        int i3 = i2 | 1572864;
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            ypa ypaVarI = wpa.i(nv9Var);
            wt5 wt5Var2 = (wt5Var == null || !z3) ? null : wt5Var;
            pr9 pr9Var = pr9.q;
            k2a.l(ypaVarI, z4, z2, wt5Var2, pr9Var, 12.0f, uu5Var, (i3 & 1008) | 221184, 0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ey9(nv9Var, z, z2, z3, wt5Var, sr9Var2, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    public static final mv0 E0(pxa pxaVar) {
        rvb rvbVar;
        Object next;
        Object next2;
        String str;
        boolean z = pxaVar.b;
        mx6 mx6Var = pxaVar.x;
        if (!z) {
            int iOrdinal = pxaVar.B0.c.ordinal();
            if (iOrdinal == 0) {
                rvbVar = null;
            } else if (iOrdinal == 1) {
                Iterator<E> it = mx6Var.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!r0((rvb) next));
                rvbVar = (rvb) next;
            } else if (iOrdinal == 2) {
                Iterator<E> it2 = pxaVar.y.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!r0((rvb) next2));
                rvbVar = (rvb) next2;
            } else if (iOrdinal == 3) {
                rvbVar = pxaVar.B;
                if (rvbVar == null || !r0(rvbVar)) {
                    rvbVar = null;
                }
            } else {
                if (iOrdinal != 4) {
                    qp3.c();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : mx6Var) {
                    if (r0((rvb) obj)) {
                        arrayList.add(obj);
                    }
                }
                nui nuiVar = pxaVar.o;
                if (nuiVar != null) {
                    str = nuiVar.a;
                    str = str == null ? nuiVar.d : null;
                    gu3 gu3Var = gu3.a;
                    rvbVar = (rvb) ql2.N0((int) (gub.c(str + ":" + gu3.N().q.toEpochDay()) % ((long) Math.max(arrayList.size(), 1))), arrayList);
                }
                if (str == null) {
                    str = "me";
                }
                gu3 gu3Var2 = gu3.a;
                rvbVar = (rvb) ql2.N0((int) (gub.c(str + ":" + gu3.N().q.toEpochDay()) % ((long) Math.max(arrayList.size(), 1))), arrayList);
            }
            if (rvbVar != null) {
                String strJ0 = J0(rvbVar);
                String str2 = rvbVar.e;
                str2.getClass();
                return new mv0(rvbVar.i, strJ0, str2);
            }
        }
        return null;
    }

    public static final void F(final nv9 nv9Var, final boolean z, final boolean z2, final boolean z3, final Integer num, final boolean z4, final String str, final boolean z5, final boolean z6, final int i, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final boolean z15, final boolean z16, final boolean z17, final boolean z18, final boolean z19, final boolean z20, final List list, final boolean z21, final boolean z22, final boolean z23, final wt5 wt5Var, final gt5 gt5Var, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final et5 et5Var5, uu5 uu5Var, final int i2) {
        et5 et5Var6;
        int i3;
        et5 et5Var7;
        et5 et5Var8;
        et5 et5Var9;
        boolean z24;
        et5 et5Var10;
        uu5Var.k0(-695316239);
        int i4 = i2 | (uu5Var.i(nv9Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.g(num) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.g(str) ? 1048576 : 524288) | (uu5Var.h(z5) ? 8388608 : 4194304) | (uu5Var.h(z6) ? 67108864 : 33554432) | (uu5Var.e(i) ? 536870912 : 268435456);
        int i5 = (uu5Var.h(z7) ? (char) 4 : (char) 2) | (uu5Var.h(z8) ? ' ' : (char) 16) | (uu5Var.h(z9) ? 256 : 128) | (uu5Var.h(z10) ? 2048 : 1024) | (uu5Var.h(z11) ? 16384 : 8192) | (uu5Var.h(z12) ? 131072 : 65536) | (uu5Var.h(z13) ? 1048576 : 524288) | (uu5Var.h(z14) ? 8388608 : 4194304) | (uu5Var.h(z15) ? 67108864 : 33554432) | (uu5Var.h(z16) ? 536870912 : 268435456);
        int i6 = (uu5Var.h(z17) ? (char) 4 : (char) 2) | (uu5Var.h(z18) ? ' ' : (char) 16) | (uu5Var.h(z19) ? 256 : 128) | (uu5Var.h(z20) ? 2048 : 1024) | (uu5Var.g(list) ? (char) 16384 : (char) 8192) | (uu5Var.h(z21) ? (char) 0 : (char) 0) | (uu5Var.h(z22) ? (char) 0 : (char) 0) | (uu5Var.h(z23) ? (char) 0 : (char) 0) | (uu5Var.g(wt5Var) ? (char) 0 : (char) 0) | (uu5Var.i(gt5Var) ? (char) 0 : (char) 0);
        int i7 = 24576 | (uu5Var.i(et5Var) ? (char) 4 : (char) 2) | (uu5Var.i(et5Var2) ? ' ' : (char) 16) | (uu5Var.i(et5Var3) ? (char) 256 : (char) 128) | (uu5Var.i(et5Var4) ? (char) 2048 : (char) 1024);
        if (uu5Var.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (i7 & 9363) == 9362) ? false : true)) {
            et5 et5Var11 = z13 ? et5Var : null;
            jy1 jy1Var = a13.a;
            if (z12) {
                uu5Var.i0(463446912);
                boolean z25 = (i7 & 896) == 256;
                Object objT = uu5Var.T();
                if (z25 || objT == jy1Var) {
                    objT = new ga(et5Var3, (byte) 20);
                    uu5Var.t0(objT);
                }
                et5Var6 = (et5) objT;
                uu5Var.r(false);
            } else {
                uu5Var.i0(463500821);
                uu5Var.r(false);
                et5Var6 = null;
            }
            if (z14) {
                i3 = 1879048192;
                uu5Var.i0(463571377);
                boolean z26 = ((i6 & 1879048192) == 536870912) | ((29360128 & i4) == 8388608);
                Object objT2 = uu5Var.T();
                if (z26 || objT2 == jy1Var) {
                    objT2 = new sk((byte) 3, gt5Var, z5);
                    uu5Var.t0(objT2);
                }
                et5Var7 = (et5) objT2;
                uu5Var.r(false);
            } else {
                i3 = 1879048192;
                uu5Var.i0(463639701);
                uu5Var.r(false);
                et5Var7 = null;
            }
            if (z15) {
                uu5Var.i0(463710412);
                boolean z27 = (i6 & i3) == 536870912;
                Object objT3 = uu5Var.T();
                if (z27 || objT3 == jy1Var) {
                    objT3 = new hu2(gt5Var, (byte) 11);
                    uu5Var.t0(objT3);
                }
                et5Var8 = (et5) objT3;
                uu5Var.r(false);
            } else {
                uu5Var.i0(463783541);
                uu5Var.r(false);
                et5Var8 = null;
            }
            if (z18) {
                uu5Var.i0(464327281);
                boolean z28 = ((i6 & i3) == 536870912) | ((i5 & 896) == 256);
                Object objT4 = uu5Var.T();
                if (z28 || objT4 == jy1Var) {
                    objT4 = new sk((byte) 4, gt5Var, z9);
                    uu5Var.t0(objT4);
                }
                uu5Var.r(false);
                et5Var9 = (et5) objT4;
            } else {
                uu5Var.i0(464395605);
                uu5Var.r(false);
                et5Var9 = null;
            }
            if (z19) {
                uu5Var.i0(464510863);
                boolean z29 = ((i6 & i3) == 536870912) | ((i5 & 7168) == 2048);
                Object objT5 = uu5Var.T();
                if (z29 || objT5 == jy1Var) {
                    objT5 = new sk((byte) 5, gt5Var, z10);
                    uu5Var.t0(objT5);
                }
                z24 = false;
                uu5Var.r(false);
                et5Var10 = (et5) objT5;
            } else {
                z24 = false;
                uu5Var.i0(464581109);
                uu5Var.r(false);
                et5Var10 = null;
            }
            et5 et5Var12 = z20 ? et5Var2 : null;
            int i8 = i6 & i3;
            boolean z30 = i8 == 536870912 ? true : z24;
            Object objT6 = uu5Var.T();
            if (z30 || objT6 == jy1Var) {
                objT6 = new hu2(gt5Var, (byte) 12);
                uu5Var.t0(objT6);
            }
            et5 et5Var13 = (et5) objT6;
            boolean z31 = i8 == 536870912;
            Object objT7 = uu5Var.T();
            if (z31 || objT7 == jy1Var) {
                objT7 = new hu2(gt5Var, (byte) 13);
                uu5Var.t0(objT7);
            }
            et5 et5Var14 = (et5) objT7;
            boolean z32 = i8 == 536870912;
            Object objT8 = uu5Var.T();
            if (z32 || objT8 == jy1Var) {
                objT8 = new hu2(gt5Var, (byte) 14);
                uu5Var.t0(objT8);
            }
            et5 et5Var15 = (et5) objT8;
            boolean z33 = i8 == 536870912;
            Object objT9 = uu5Var.T();
            if (z33 || objT9 == jy1Var) {
                objT9 = new hu2(gt5Var, (byte) 15);
                uu5Var.t0(objT9);
            }
            et5 et5Var16 = (et5) objT9;
            boolean z34 = i8 == 536870912;
            Object objT10 = uu5Var.T();
            if (z34 || objT10 == jy1Var) {
                objT10 = new hu2(gt5Var, (byte) 17);
                uu5Var.t0(objT10);
            }
            et5 et5Var17 = (et5) objT10;
            boolean z35 = (i8 == 536870912) | ((i4 & 7168) == 2048);
            Object objT11 = uu5Var.T();
            if (z35 || objT11 == jy1Var) {
                objT11 = new sk((byte) 6, gt5Var, z3);
                uu5Var.t0(objT11);
            }
            et5 et5Var18 = (et5) objT11;
            boolean z36 = i8 == 536870912;
            Object objT12 = uu5Var.T();
            if (z36 || objT12 == jy1Var) {
                objT12 = new py9(gt5Var, (byte) 9);
                uu5Var.t0(objT12);
            }
            et5 et5Var19 = (et5) objT12;
            boolean z37 = i8 == 536870912;
            Object objT13 = uu5Var.T();
            byte b2 = 10;
            if (z37 || objT13 == jy1Var) {
                objT13 = new py9(gt5Var, b2);
                uu5Var.t0(objT13);
            }
            et5 et5Var20 = (et5) objT13;
            boolean z38 = i8 == 536870912;
            Object objT14 = uu5Var.T();
            if (z38 || objT14 == jy1Var) {
                objT14 = new hu2(gt5Var, b2);
                uu5Var.t0(objT14);
            }
            U(nv9Var, z, z2, z3, num, z4, str, z5, et5Var13, et5Var14, et5Var15, et5Var16, et5Var17, et5Var18, et5Var19, et5Var11, et5Var5, et5Var6, et5Var12, et5Var7, et5Var8, z6, i, z7, et5Var20, z16, z17, et5Var4, (et5) objT14, z8, z9, et5Var9, z10, et5Var10, z11, list, z21, z22, z23, wt5Var, uu5Var, i4 & 33554430);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, z2, z3, num, z4, str, z5, z6, i, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, list, z21, z22, z23, wt5Var, gt5Var, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, i2) { // from class: vx9
                public final /* synthetic */ boolean A;
                public final /* synthetic */ int B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ boolean D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ boolean F;
                public final /* synthetic */ boolean G;
                public final /* synthetic */ boolean H;
                public final /* synthetic */ boolean I;
                public final /* synthetic */ boolean J;
                public final /* synthetic */ boolean K;
                public final /* synthetic */ boolean L;
                public final /* synthetic */ boolean M;
                public final /* synthetic */ boolean N;
                public final /* synthetic */ boolean O;
                public final /* synthetic */ boolean P;
                public final /* synthetic */ List Q;
                public final /* synthetic */ boolean R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ boolean T;
                public final /* synthetic */ wt5 U;
                public final /* synthetic */ gt5 V;
                public final /* synthetic */ et5 W;
                public final /* synthetic */ et5 X;
                public final /* synthetic */ et5 Y;
                public final /* synthetic */ et5 Z;
                public final /* synthetic */ et5 a0;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ Integer w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ String y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    xg7.F(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0198  */
    /* JADX WARN: Code duplicated, block: B:153:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x011b  */
    /* JADX WARN: Code duplicated, block: B:87:0x012a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0136 A[ADDED_TO_REGION, LOOP:6: B:89:0x0136->B:116:0x0182, LOOP_START, PHI: r13
      0x0136: PHI (r13v13 rr9) = (r13v7 rr9), (r13v14 rr9) binds: [B:88:0x0134, B:116:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:90:0x0138  */
    /* JADX WARN: Code duplicated, block: B:92:0x013e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0148  */
    public static final boolean F0(lk5 lk5Var, lk5 lk5Var2, int i, sm4 sm4Var) {
        rr9 rr9Var;
        rr9 rr9Var2;
        ci7 ci7VarS;
        aca acaVar;
        rr9 rr9VarK;
        h4a h4aVar;
        if (lk5Var.y1() != gk5.t) {
            ds.r("This function should only be used within a parent that has focus.");
            return false;
        }
        Object[] objArr = new lk5[16];
        if (!lk5Var.q.F) {
            j17.c("visitChildren called on an unattached node");
        }
        h4a h4aVar2 = new h4a(0, new rr9[16]);
        rr9 rr9Var3 = lk5Var.q;
        rr9 rr9Var4 = rr9Var3.x;
        if (rr9Var4 == null) {
            rn3.p(h4aVar2, rr9Var3);
        } else {
            h4aVar2.b(rr9Var4);
        }
        int i2 = 0;
        while (true) {
            int i3 = h4aVar2.u;
            rr9Var = null;
            if (i3 == 0) {
                break;
            }
            rr9 rr9VarK2 = (rr9) h4aVar2.m(i3 - 1);
            if ((rr9VarK2.v & 1024) == 0) {
                rn3.p(h4aVar2, rr9VarK2);
            } else {
                while (rr9VarK2 != null) {
                    if ((rr9VarK2.u & 1024) != 0) {
                        h4a h4aVar3 = null;
                        while (rr9VarK2 != null) {
                            if (rr9VarK2 instanceof lk5) {
                                lk5 lk5Var3 = (lk5) rr9VarK2;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length << 1)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = lk5Var3;
                                i2 = i4;
                            } else if ((rr9VarK2.u & 1024) != 0 && (rr9VarK2 instanceof sz3)) {
                                int i5 = 0;
                                for (rr9 rr9Var5 = ((sz3) rr9VarK2).H; rr9Var5 != null; rr9Var5 = rr9Var5.x) {
                                    if ((rr9Var5.u & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            rr9VarK2 = rr9Var5;
                                        } else {
                                            if (h4aVar3 == null) {
                                                h4aVar3 = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK2 != null) {
                                                h4aVar3.b(rr9VarK2);
                                                rr9VarK2 = null;
                                            }
                                            h4aVar3.b(rr9Var5);
                                        }
                                    }
                                }
                                if (i5 != 1) {
                                }
                            }
                            rr9VarK2 = rn3.K(h4aVar3);
                        }
                        break;
                    }
                    rr9VarK2 = rr9VarK2.x;
                }
            }
        }
        Arrays.sort(objArr, 0, i2, pk5.t);
        if (i != 1) {
            if (i != 2) {
                ds.r("This function should only be used for 1-D focus search");
                return false;
            }
            u47 u47VarB0 = zsk.b0(0, i2);
            int i6 = u47VarB0.q;
            int i7 = u47VarB0.t;
            if (i6 <= i7) {
                boolean z = false;
                while (true) {
                    if (z) {
                        lk5 lk5Var4 = (lk5) objArr[i7];
                        if (gq4.b0(lk5Var4) && Z(lk5Var4, sm4Var)) {
                            return true;
                        }
                    }
                    if (e77.i(objArr[i7], lk5Var2)) {
                        z = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7--;
                }
            }
            if (i != 1) {
                if (!lk5Var.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9Var2 = lk5Var.q.w;
                ci7VarS = rn3.S(lk5Var);
                loop5: while (ci7VarS != null) {
                    if ((((rr9) ci7VarS.Y.g).v & 1024) != 0) {
                        while (rr9Var2 != null) {
                            if ((rr9Var2.u & 1024) != 0) {
                                rr9VarK = rr9Var2;
                                h4aVar = null;
                                while (rr9VarK != null) {
                                    if (rr9VarK instanceof lk5) {
                                        rr9Var = rr9VarK;
                                        break loop5;
                                    }
                                    if ((rr9VarK.u & 1024) == 0) {
                                    }
                                    rr9VarK = rn3.K(h4aVar);
                                }
                            }
                            rr9Var2 = rr9Var2.w;
                        }
                    }
                    ci7VarS = ci7VarS.v();
                    if (ci7VarS != null) {
                    }
                }
                if (rr9Var != null) {
                    return ((Boolean) sm4Var.j(lk5Var)).booleanValue();
                }
            }
            return false;
        }
        u47 u47VarB1 = zsk.b0(0, i2);
        int i8 = u47VarB1.q;
        int i9 = u47VarB1.t;
        if (i8 <= i9) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    lk5 lk5Var5 = (lk5) objArr[i8];
                    if (gq4.b0(lk5Var5) && m0(lk5Var5, sm4Var)) {
                        return true;
                    }
                }
                if (e77.i(objArr[i8], lk5Var2)) {
                    z2 = true;
                }
                if (i8 == i9) {
                    break;
                }
                i8++;
            }
        }
        if (i != 1 && lk5Var.v1().a) {
            if (!lk5Var.q.F) {
                j17.c("visitAncestors called on an unattached node");
            }
            rr9Var2 = lk5Var.q.w;
            ci7VarS = rn3.S(lk5Var);
            loop5: while (ci7VarS != null) {
                if ((((rr9) ci7VarS.Y.g).v & 1024) != 0) {
                    while (rr9Var2 != null) {
                        if ((rr9Var2.u & 1024) != 0) {
                            rr9VarK = rr9Var2;
                            h4aVar = null;
                            while (rr9VarK != null) {
                                if (rr9VarK instanceof lk5) {
                                    rr9Var = rr9VarK;
                                    break loop5;
                                }
                                if ((rr9VarK.u & 1024) == 0 && (rr9VarK instanceof sz3)) {
                                    int i10 = 0;
                                    for (rr9 rr9Var6 = ((sz3) rr9VarK).H; rr9Var6 != null; rr9Var6 = rr9Var6.x) {
                                        if ((rr9Var6.u & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                rr9VarK = rr9Var6;
                                            } else {
                                                if (h4aVar == null) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (rr9VarK != null) {
                                                    h4aVar.b(rr9VarK);
                                                    rr9VarK = null;
                                                }
                                                h4aVar.b(rr9Var6);
                                            }
                                        }
                                    }
                                    if (i10 != 1) {
                                    }
                                }
                                rr9VarK = rn3.K(h4aVar);
                            }
                        }
                        rr9Var2 = rr9Var2.w;
                    }
                }
                ci7VarS = ci7VarS.v();
                rr9Var2 = (ci7VarS != null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
            }
            if (rr9Var != null) {
                return ((Boolean) sm4Var.j(lk5Var)).booleanValue();
            }
        }
        return false;
    }

    public static final void G(String str, String str2, String str3, et5 et5Var, uu5 uu5Var, int i, int i2) {
        String str4;
        int i3;
        et5 et5Var2;
        int i4;
        String str5;
        et5 et5Var3;
        et5 et5Var4;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        str2.getClass();
        uu5Var2.k0(-432078782);
        byte b2 = 4;
        int i5 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            str4 = str3;
        } else {
            str4 = str3;
            i3 = i5 | (uu5Var2.g(str4) ? 256 : 128);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i4 = i3 | 3072;
            et5Var2 = et5Var;
        } else {
            et5Var2 = et5Var;
            i4 = i3 | (uu5Var2.i(et5Var2) ? 2048 : 1024);
        }
        if (uu5Var2.Y(i4 & 1, (i4 & 1171) != 1170)) {
            String str6 = i6 != 0 ? null : str4;
            if (i7 != 0) {
                Object objT = uu5Var2.T();
                if (objT == a13.a) {
                    objT = new gq9(b2);
                    uu5Var2.t0(objT);
                }
                et5Var4 = (et5) objT;
            } else {
                et5Var4 = et5Var2;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarI0 = leg.I0(18.0f, 18.0f, 8.0f, 4.0f, ttf.f(pr9Var, 1.0f));
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarI0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            sr9 sr9VarJ0 = leg.J0(bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            int i8 = i4;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, qt.D(16), null, po5.A, qt.C(-0.2d), null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, (i4 & 14) | 1597440, 0, 261802);
            ayc.k(uu5Var2, ttf.h(pr9Var, 3.0f));
            r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, qt.C(12.5d), null, null, 0L, null, null, qt.D(18), 0, false, 0, 0, null, null, uu5Var2, ((i8 >> 3) & 14) | 24576, 48, 260074);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
            if (str6 != null) {
                uu5Var2.i0(-1250293780);
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.i;
                String str7 = str6;
                r4h.b(str7, leg.G0(ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, null, null, et5Var4, 15), 10.0f, 6.0f), ((hc2) uu5Var2.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, ((i8 >> 6) & 14) | 1572864, 0, 131000);
                str5 = str7;
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                str5 = str6;
                uu5Var2.i0(-1249922524);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            et5Var3 = et5Var4;
        } else {
            uu5Var2.b0();
            str5 = str4;
            et5Var3 = et5Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cj9(str, str2, str5, et5Var3, i, i2);
        }
    }

    public static final String G0(String[] strArr, uu5 uu5Var) {
        String strD0 = ual.d0(R.string.stats_list_separator, uu5Var);
        List listM0 = ze0.M0(strArr);
        boolean zG = uu5Var.g(strD0);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new bj9(strD0, (byte) 0);
            uu5Var.t0(objT);
        }
        return ql2.R0(listM0, strD0, null, null, (gt5) objT, 30);
    }

    public static final void H(yk0 yk0Var, qfg qfgVar, wv0 wv0Var, long j, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, et5 et5Var5, et5 et5Var6, sr9 sr9Var, uu5 uu5Var, int i) {
        yk0 yk0Var2;
        sr9 sr9Var2;
        aid aidVar;
        pr9 pr9Var;
        int i2;
        uu5 uu5Var2 = uu5Var;
        yk0Var.getClass();
        boolean z = yk0Var.p;
        un9 un9Var = yk0Var.g;
        wv0Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        et5Var4.getClass();
        et5Var5.getClass();
        et5Var6.getClass();
        uu5Var2.k0(-1530455844);
        int i3 = i | (uu5Var2.i(yk0Var) ? 4 : 2) | (uu5Var2.g(qfgVar) ? 32 : 16) | (uu5Var2.e(wv0Var.ordinal()) ? 256 : 128) | (uu5Var2.f(j) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 16384 : 8192) | (uu5Var2.i(et5Var2) ? 131072 : 65536) | (uu5Var2.i(et5Var3) ? 1048576 : 524288) | (uu5Var2.i(et5Var4) ? 8388608 : 4194304) | (uu5Var2.i(et5Var5) ? 67108864 : 33554432) | (uu5Var2.i(et5Var6) ? 536870912 : 268435456);
        if (uu5Var2.Y(i3 & 1, (306783379 & i3) != 306783378)) {
            String strD0 = ual.d0(R.string.needs_attention_dont_save, uu5Var2);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarF, ((pl8) uu5Var2.k(zk4Var)).a.n, qt.e);
            un9 un9Var2 = un9.u;
            sr9 sr9VarQ = ayc.q(sr9VarW, un9Var == un9Var2 && !z, null, null, et5Var, 14);
            boolean zG = uu5Var2.g(strD0) | ((1879048192 & i3) == 536870912);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new qb((byte) 3, et5Var6, strD0);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(a8e.b(sr9VarQ, false, (gt5) objT), 16.0f, 10.0f);
            xhd xhdVarA = uhd.a(new ee0(14.0f, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            fcb.i(yk0Var.f, yk0Var.d, null, 64.0f, 0.0f, 0L, 0L, null, yk0Var.c ? wh9.t : wh9.u, Integer.valueOf(yk0Var.b), null, uu5Var2, 3072, 2516);
            uu5 uu5Var3 = uu5Var2;
            aid aidVar2 = aid.a;
            sr9 sr9VarB = aidVar2.b(1.0f, pr9Var2, true);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var3, 6);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarB);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, bo2VarA);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF1);
            qg1 qg1Var = xe8.E;
            xhd xhdVarA2 = uhd.a(jn4.a, qg1Var, uu5Var3, 48);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, pr9Var2);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, xhdVarA2);
            tl8.P(e00Var2, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF2);
            if (xcg.X0(yk0Var.d)) {
                uu5Var3.i0(-1185892241);
                tn1.a(0, uu5Var3, ere.g(uu5Var3, b3.h(6.0f, 6.0f, 6.0f, 6.0f, leg.J0(ttf.h(aidVar2.b(1.0f, pr9Var2, true), 18.0f), 0.0f, 0.0f, 48.0f, 0.0f, 11))));
                uu5Var3.r(false);
                aidVar = aidVar2;
                pr9Var = pr9Var2;
            } else {
                uu5Var3.i0(-1185614357);
                aidVar = aidVar2;
                pr9Var = pr9Var2;
                r4h.b(yk0Var.d, aidVar.b(1.0f, pr9Var2, true), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.h, uu5Var3, 1572864, 24960, 110524);
                uu5Var3 = uu5Var3;
                uu5Var3.r(false);
            }
            gu3 gu3Var = gu3.a;
            uu5 uu5Var4 = uu5Var3;
            r4h.b(gu3.l(j - yk0Var.m), leg.J0(pr9Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((pl8) uu5Var3.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.n, uu5Var4, 48, 0, 131064);
            uu5Var4.r(true);
            T(yk0Var, null, uu5Var4, i3 & 14, 2);
            xhd xhdVarA3 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var4, 54);
            int iHashCode4 = Long.hashCode(uu5Var4.U);
            scb scbVarM4 = uu5Var4.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var4, pr9Var);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var, uu5Var4, xhdVarA3);
            tl8.P(e00Var2, uu5Var4, scbVarM4);
            tb2.x(iHashCode4, uu5Var4, e00Var3, uu5Var4);
            tl8.P(e00Var4, uu5Var4, sr9VarF3);
            int i4 = i3 >> 12;
            V(yk0Var, qfgVar, wv0Var, et5Var, et5Var5, aidVar.b(1.0f, pr9Var, true), uu5Var4, (i3 & 1022) | ((i3 >> 3) & 7168) | (57344 & i4));
            uu5Var2 = uu5Var4;
            yk0Var2 = yk0Var;
            if (z) {
                uu5Var2.i0(1213146805);
                uu5Var2.r(false);
            } else if (un9Var == un9Var2 && v0(yk0Var, qfgVar)) {
                uu5Var2.i0(1213150627);
                mx6 mx6Var = yk0Var2.i;
                if (mx6Var.isEmpty()) {
                    i2 = R.string.needs_attention_match_action;
                } else {
                    if (!mx6Var.isEmpty()) {
                        Iterator<E> it = mx6Var.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!((xk0) it.next()).b) {
                                    i2 = R.string.needs_attention_match_action;
                                }
                            }
                        }
                    }
                    i2 = R.string.remove;
                }
                Q(i4 & 112, 4, et5Var2, uu5Var2, ual.d0(i2, uu5Var2), false);
                uu5Var2.r(false);
            } else if (un9Var == un9.v) {
                uu5Var2.i0(1213156245);
                Q((i3 >> 15) & 112, 4, et5Var3, uu5Var2, ual.d0(R.string.needs_attention_try_now, uu5Var2), false);
                uu5Var2.r(false);
            } else if (un9Var == un9.w) {
                uu5Var2.i0(1213160390);
                Q(((i3 >> 18) & 112) | 384, 0, et5Var4, uu5Var2, ual.d0(R.string.needs_attention_leave_it, uu5Var2), false);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1046634031);
                uu5Var2.r(false);
            }
            lra.x(uu5Var2, true, true, true);
            sr9Var2 = pr9Var;
        } else {
            yk0Var2 = yk0Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hs3(yk0Var2, qfgVar, wv0Var, j, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, sr9Var2, i);
        }
    }

    public static final long I(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static final boolean I0(Context context, Uri uri) {
        context.getClass();
        uri.getClass();
        try {
            context.getContentResolver().takePersistableUriPermission(uri, 3);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void J(final String str, final long j, po5 po5Var, boolean z, int i, uu5 uu5Var, final int i2, final int i3) {
        po5 po5Var2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        final po5 po5Var3;
        final boolean z4;
        final int i9;
        f0d f0dVarW;
        int i10;
        po5 po5Var4;
        boolean z5;
        int i11;
        uu5Var.k0(1425882635);
        int i12 = (uu5Var.g(str) ? 32 : 16) | i2 | (uu5Var.f(j) ? 256 : 128);
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 3072) == 0) {
                po5Var2 = po5Var;
                i12 |= uu5Var.g(po5Var2) ? 2048 : 1024;
            }
            i4 = i3 & 8;
            if (i4 != 0) {
                if ((i2 & 24576) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i12 |= i5;
                }
                i6 = i3 & 16;
                if (i6 != 0) {
                    if ((196608 & i2) == 0) {
                        i7 = i;
                        if (uu5Var.e(i7)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i12 |= i8;
                    }
                    if ((74899 & i12) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i12 & 1, z3)) {
                        if (i13 != 0) {
                            po5Var4 = po5.x;
                            i10 = i4;
                        } else {
                            i10 = i4;
                            po5Var4 = po5Var2;
                        }
                        if (i10 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            i11 = 1;
                        } else {
                            i11 = i7;
                        }
                        t5h t5hVarA = t5h.a(((pl8) uu5Var.k(sl8.a)).b.l, 0L, qt.D(13), null, null, 0L, null, 0L, null, null, 0, 16777213);
                        if (1.0f <= 0.0d) {
                            h17.a("invalid weight; must be greater than zero");
                        }
                        int i14 = i12 >> 3;
                        boolean z6 = z5;
                        r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z5), j, null, 0L, null, po5Var4, 0L, null, null, 0L, 2, false, i11, 0, null, t5hVarA, uu5Var, (i14 & 14) | (i12 & 896) | ((i12 << 9) & 3670016), (i14 & 57344) | 384, 110520);
                        po5Var3 = po5Var4;
                        i9 = i11;
                        z4 = z6;
                    } else {
                        uu5Var.b0();
                        po5Var3 = po5Var2;
                        z4 = z2;
                        i9 = i7;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: dda
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                xg7.J(str, j, po5Var3, z4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i12 |= 196608;
                i7 = i;
                if ((74899 & i12) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i12 & 1, z3)) {
                    if (i13 != 0) {
                        po5Var4 = po5.x;
                        i10 = i4;
                    } else {
                        i10 = i4;
                        po5Var4 = po5Var2;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i7;
                    }
                    t5h t5hVarA2 = t5h.a(((pl8) uu5Var.k(sl8.a)).b.l, 0L, qt.D(13), null, null, 0L, null, 0L, null, null, 0, 16777213);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    int i15 = i12 >> 3;
                    boolean z7 = z5;
                    r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z5), j, null, 0L, null, po5Var4, 0L, null, null, 0L, 2, false, i11, 0, null, t5hVarA2, uu5Var, (i15 & 14) | (i12 & 896) | ((i12 << 9) & 3670016), (i15 & 57344) | 384, 110520);
                    po5Var3 = po5Var4;
                    i9 = i11;
                    z4 = z7;
                } else {
                    uu5Var.b0();
                    po5Var3 = po5Var2;
                    z4 = z2;
                    i9 = i7;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: dda
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            xg7.J(str, j, po5Var3, z4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i12 |= 24576;
            z2 = z;
            i6 = i3 & 16;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    i7 = i;
                    if (uu5Var.e(i7)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i12 |= i8;
                }
                if ((74899 & i12) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i12 & 1, z3)) {
                    if (i13 != 0) {
                        po5Var4 = po5.x;
                        i10 = i4;
                    } else {
                        i10 = i4;
                        po5Var4 = po5Var2;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i7;
                    }
                    t5h t5hVarA3 = t5h.a(((pl8) uu5Var.k(sl8.a)).b.l, 0L, qt.D(13), null, null, 0L, null, 0L, null, null, 0, 16777213);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    int i16 = i12 >> 3;
                    boolean z8 = z5;
                    r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z5), j, null, 0L, null, po5Var4, 0L, null, null, 0L, 2, false, i11, 0, null, t5hVarA3, uu5Var, (i16 & 14) | (i12 & 896) | ((i12 << 9) & 3670016), (i16 & 57344) | 384, 110520);
                    po5Var3 = po5Var4;
                    i9 = i11;
                    z4 = z8;
                } else {
                    uu5Var.b0();
                    po5Var3 = po5Var2;
                    z4 = z2;
                    i9 = i7;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: dda
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            xg7.J(str, j, po5Var3, z4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i12 |= 196608;
            i7 = i;
            if ((74899 & i12) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i12 & 1, z3)) {
                if (i13 != 0) {
                    po5Var4 = po5.x;
                    i10 = i4;
                } else {
                    i10 = i4;
                    po5Var4 = po5Var2;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    i11 = 1;
                } else {
                    i11 = i7;
                }
                t5h t5hVarA4 = t5h.a(((pl8) uu5Var.k(sl8.a)).b.l, 0L, qt.D(13), null, null, 0L, null, 0L, null, null, 0, 16777213);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                int i17 = i12 >> 3;
                boolean z9 = z5;
                r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z5), j, null, 0L, null, po5Var4, 0L, null, null, 0L, 2, false, i11, 0, null, t5hVarA4, uu5Var, (i17 & 14) | (i12 & 896) | ((i12 << 9) & 3670016), (i17 & 57344) | 384, 110520);
                po5Var3 = po5Var4;
                i9 = i11;
                z4 = z9;
            } else {
                uu5Var.b0();
                po5Var3 = po5Var2;
                z4 = z2;
                i9 = i7;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dda
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        xg7.J(str, j, po5Var3, z4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i12 |= 3072;
        po5Var2 = po5Var;
        i4 = i3 & 8;
        if (i4 != 0) {
            if ((i2 & 24576) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i12 |= i5;
            }
            i6 = i3 & 16;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    i7 = i;
                    if (uu5Var.e(i7)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i12 |= i8;
                }
                if ((74899 & i12) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i12 & 1, z3)) {
                    if (i13 != 0) {
                        po5Var4 = po5.x;
                        i10 = i4;
                    } else {
                        i10 = i4;
                        po5Var4 = po5Var2;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        i11 = 1;
                    } else {
                        i11 = i7;
                    }
                    t5h t5hVarA5 = t5h.a(((pl8) uu5Var.k(sl8.a)).b.l, 0L, qt.D(13), null, null, 0L, null, 0L, null, null, 0, 16777213);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    int i18 = i12 >> 3;
                    boolean z10 = z5;
                    r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z5), j, null, 0L, null, po5Var4, 0L, null, null, 0L, 2, false, i11, 0, null, t5hVarA5, uu5Var, (i18 & 14) | (i12 & 896) | ((i12 << 9) & 3670016), (i18 & 57344) | 384, 110520);
                    po5Var3 = po5Var4;
                    i9 = i11;
                    z4 = z10;
                } else {
                    uu5Var.b0();
                    po5Var3 = po5Var2;
                    z4 = z2;
                    i9 = i7;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: dda
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            xg7.J(str, j, po5Var3, z4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i12 |= 196608;
            i7 = i;
            if ((74899 & i12) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i12 & 1, z3)) {
                if (i13 != 0) {
                    po5Var4 = po5.x;
                    i10 = i4;
                } else {
                    i10 = i4;
                    po5Var4 = po5Var2;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    i11 = 1;
                } else {
                    i11 = i7;
                }
                t5h t5hVarA6 = t5h.a(((pl8) uu5Var.k(sl8.a)).b.l, 0L, qt.D(13), null, null, 0L, null, 0L, null, null, 0, 16777213);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                int i19 = i12 >> 3;
                boolean z11 = z5;
                r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z5), j, null, 0L, null, po5Var4, 0L, null, null, 0L, 2, false, i11, 0, null, t5hVarA6, uu5Var, (i19 & 14) | (i12 & 896) | ((i12 << 9) & 3670016), (i19 & 57344) | 384, 110520);
                po5Var3 = po5Var4;
                i9 = i11;
                z4 = z11;
            } else {
                uu5Var.b0();
                po5Var3 = po5Var2;
                z4 = z2;
                i9 = i7;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dda
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        xg7.J(str, j, po5Var3, z4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i12 |= 24576;
        z2 = z;
        i6 = i3 & 16;
        if (i6 != 0) {
            if ((196608 & i2) == 0) {
                i7 = i;
                if (uu5Var.e(i7)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i12 |= i8;
            }
            if ((74899 & i12) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i12 & 1, z3)) {
                if (i13 != 0) {
                    po5Var4 = po5.x;
                    i10 = i4;
                } else {
                    i10 = i4;
                    po5Var4 = po5Var2;
                }
                if (i10 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    i11 = 1;
                } else {
                    i11 = i7;
                }
                t5h t5hVarA7 = t5h.a(((pl8) uu5Var.k(sl8.a)).b.l, 0L, qt.D(13), null, null, 0L, null, 0L, null, null, 0, 16777213);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                int i110 = i12 >> 3;
                boolean z12 = z5;
                r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z5), j, null, 0L, null, po5Var4, 0L, null, null, 0L, 2, false, i11, 0, null, t5hVarA7, uu5Var, (i110 & 14) | (i12 & 896) | ((i12 << 9) & 3670016), (i110 & 57344) | 384, 110520);
                po5Var3 = po5Var4;
                i9 = i11;
                z4 = z12;
            } else {
                uu5Var.b0();
                po5Var3 = po5Var2;
                z4 = z2;
                i9 = i7;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dda
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        xg7.J(str, j, po5Var3, z4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i12 |= 196608;
        i7 = i;
        if ((74899 & i12) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i12 & 1, z3)) {
            if (i13 != 0) {
                po5Var4 = po5.x;
                i10 = i4;
            } else {
                i10 = i4;
                po5Var4 = po5Var2;
            }
            if (i10 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i6 != 0) {
                i11 = 1;
            } else {
                i11 = i7;
            }
            t5h t5hVarA8 = t5h.a(((pl8) uu5Var.k(sl8.a)).b.l, 0L, qt.D(13), null, null, 0L, null, 0L, null, null, 0, 16777213);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            int i111 = i12 >> 3;
            boolean z13 = z5;
            r4h.b(str, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z5), j, null, 0L, null, po5Var4, 0L, null, null, 0L, 2, false, i11, 0, null, t5hVarA8, uu5Var, (i111 & 14) | (i12 & 896) | ((i12 << 9) & 3670016), (i111 & 57344) | 384, 110520);
            po5Var3 = po5Var4;
            i9 = i11;
            z4 = z13;
        } else {
            uu5Var.b0();
            po5Var3 = po5Var2;
            z4 = z2;
            i9 = i7;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: dda
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    xg7.J(str, j, po5Var3, z4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final String J0(rvb rvbVar) {
        String str = rvbVar.l ? "show" : "movie";
        Object obj = rvbVar.i;
        if (obj == null) {
            obj = rvbVar.a;
        }
        return str + ":" + obj;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void K(ne6 ne6Var, boolean z, ej9 ej9Var, li9 li9Var, uu5 uu5Var, int i) {
        String strR0;
        String strJ;
        String strT;
        of9 of9Var;
        Double dValueOf;
        boolean z2;
        String str;
        boolean z3;
        String strL;
        String str2;
        String str3;
        boolean z4;
        o37 o37VarE;
        uu5Var.k0(1552785880);
        int i2 = i | (uu5Var.i(ne6Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(ej9Var) ? 256 : 128) | (uu5Var.g(li9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            String strC0 = C0(ne6Var, ej9Var.e, uu5Var);
            et5 et5Var = null;
            if (e77.i(ne6Var.d, "movie") || ne6Var.a()) {
                uu5Var.i0(-2048313646);
                String strD0 = ual.d0(R.string.media_type_movie, uu5Var);
                Integer num = ne6Var.h;
                strR0 = ql2.R0(ze0.M0(new String[]{strD0, num != null ? String.valueOf(num.intValue()) : null}), " · ", null, null, null, 62);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2048191351);
                strR0 = k0(ne6Var, uu5Var);
                uu5Var.r(false);
            }
            Integer num2 = ne6Var.o;
            if (num2 == null || num2.intValue() <= 0) {
                num2 = null;
            }
            String str4 = ne6Var.b;
            str4.getClass();
            gu3 gu3Var = gu3.a;
            if (gu3.s(str4) || gu3.p(str4) || (o37VarE = gu3.E(str4)) == null) {
                strJ = null;
            } else {
                strJ = gu3.j(o37VarE, gu3.c ? "HH:mm" : gu3.u("h:mm a", "hmm"));
            }
            if (num2 == null) {
                uu5Var.i0(-2047997106);
                uu5Var.r(false);
                strT = null;
            } else {
                uu5Var.i0(-2047997105);
                strT = lyb.t(num2.intValue(), 2, 0, uu5Var, true);
                uu5Var.r(false);
            }
            String strR1 = ql2.R0(ze0.M0(new String[]{strT, strJ}), " · ", null, null, null, 62);
            if (strR1.length() == 0) {
                strR1 = null;
            }
            uu5Var.i0(1205122962);
            if (((Boolean) uu5Var.k(e37.a)).booleanValue()) {
                uu5Var.i0(186699467);
                uu5Var.r(false);
                of9Var = null;
            } else {
                uu5Var.i0(-1517997063);
                of9Var = (of9) uu5Var.k(pf9.a);
                uu5Var.r(false);
            }
            if (!e77.i(ne6Var.d, "movie")) {
                boolean zA = ne6Var.a();
                String str5 = ne6Var.i;
                if (!zA) {
                    if (str5 != null) {
                        if (of9Var != null) {
                            Integer num3 = ne6Var.m;
                            if (num3 != null) {
                                int iIntValue = num3.intValue();
                                Integer num4 = ne6Var.n;
                                if (num4 != null) {
                                    dValueOf = (Double) of9Var.t.get(qgl.j0(iIntValue, num4.intValue(), str5));
                                }
                            }
                        } else {
                            z2 = false;
                            dValueOf = null;
                            uu5Var.r(z2);
                        }
                    }
                    uu5Var.r(false);
                    dValueOf = null;
                } else if (str5 == null || of9Var == null) {
                    dValueOf = null;
                } else {
                    Integer num5 = (Integer) of9Var.q.get(str5);
                    dValueOf = (Double) of9Var.s.get(str5);
                    if (dValueOf == null) {
                        if (num5 != null) {
                            dValueOf = Double.valueOf(num5.intValue());
                        } else {
                            dValueOf = null;
                        }
                    }
                }
                z2 = false;
                uu5Var.r(z2);
            } else if (of9Var != null) {
                String str6 = ne6Var.e;
                str6.getClass();
                Integer num6 = (Integer) of9Var.p.get(str6);
                dValueOf = (Double) of9Var.r.get(str6);
                if (dValueOf == null) {
                    if (num6 != null) {
                        dValueOf = Double.valueOf(num6.intValue());
                    } else {
                        dValueOf = null;
                    }
                }
                z2 = false;
                uu5Var.r(z2);
            } else {
                z2 = false;
                dValueOf = null;
                uu5Var.r(z2);
            }
            if (dValueOf == null || dValueOf.doubleValue() <= 0.0d) {
                dValueOf = null;
            }
            if (dValueOf == null) {
                uu5Var.i0(-2047794490);
                z3 = false;
                uu5Var.r(false);
                str = null;
            } else {
                uu5Var.i0(-2047794489);
                double dDoubleValue = dValueOf.doubleValue();
                str = ual.d0(R.string.rated, uu5Var) + " " + x7g.i(dDoubleValue);
                z3 = false;
                uu5Var.r(false);
            }
            if (z) {
                strL = cg5.l(uu5Var, 1873608058, R.string.favourite, uu5Var, z3);
            } else {
                uu5Var.i0(-2047653595);
                uu5Var.r(z3);
                strL = null;
            }
            if (num2 == null) {
                uu5Var.i0(-2047475748);
                uu5Var.r(z3);
                str2 = null;
                str3 = strL;
            } else {
                uu5Var.i0(-2047475747);
                String str7 = strL;
                String strT2 = lyb.t(num2.intValue(), 2, 4, uu5Var, z3);
                uu5Var.r(z3);
                str2 = strT2;
                str3 = str7;
            }
            String strG0 = G0(new String[]{strC0, strR0, str2, strJ, str, str3}, uu5Var);
            if (e77.i(ne6Var.d, "movie") || ne6Var.i != null) {
                uu5Var.i0(-2047318484);
                boolean zI = uu5Var.i(ne6Var) | uu5Var.i(a6aVar) | ((i2 & 7168) == 2048);
                Object objT = uu5Var.T();
                if (zI || objT == a13.a) {
                    z4 = false;
                    objT = new zi9(ne6Var, a6aVar, li9Var, 0 == true ? 1 : 0);
                    uu5Var.t0(objT);
                } else {
                    z4 = false;
                }
                et5Var = (et5) objT;
                uu5Var.r(z4);
            } else {
                uu5Var.i0(-2047252082);
                uu5Var.r(false);
            }
            r(strC0, strR0, strR1, strG0, et5Var, null, ul8.N(-1591913472, new kd0(dValueOf, z, ne6Var), uu5Var), uu5Var, 1572864, 32);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) ne6Var, z, (Object) ej9Var, (Object) li9Var, i, (byte) 17);
        }
    }

    public static final Integer K0(y99 y99Var) {
        Object acdVar;
        wa7 wa7Var;
        Object acdVar2;
        String strD;
        String strD2;
        Integer numG0;
        y99Var.getClass();
        wa7 wa7Var2 = y99Var.b;
        if (wa7Var2 != null) {
            try {
                acdVar = xa7.h(wa7Var2);
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            zb7 zb7Var = (zb7) acdVar;
            if (zb7Var != null && (strD2 = zb7Var.d()) != null && (numG0 = edg.G0(10, strD2)) != null) {
                return Integer.valueOf(numG0.intValue());
            }
            pb7 pb7Var = wa7Var2 instanceof pb7 ? (pb7) wa7Var2 : null;
            if (pb7Var != null && (wa7Var = (wa7) pb7Var.get("tmdb")) != null) {
                try {
                    acdVar2 = xa7.h(wa7Var);
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                if (acdVar2 instanceof acd) {
                    acdVar2 = null;
                }
                zb7 zb7Var2 = (zb7) acdVar2;
                if (zb7Var2 != null && (strD = zb7Var2.d()) != null) {
                    return edg.G0(10, strD);
                }
            }
        }
        return null;
    }

    public static final void L(qj9 qj9Var, v30 v30Var, et5 et5Var, uu5 uu5Var, int i) {
        v30 v30Var2;
        uu5Var.k0(1102750346);
        int i2 = i | (uu5Var.g(qj9Var) ? 4 : 2) | (uu5Var.e(v30Var.ordinal()) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            String str = qj9Var.a;
            int i3 = qj9Var.c;
            v30Var2 = v30Var;
            String strR = q6e.R(v30Var2, str, qj9Var.b);
            String strD0 = ual.d0(R.string.rated, uu5Var);
            Double dValueOf = qj9Var.d;
            if (dValueOf == null) {
                dValueOf = Double.valueOf(i3);
            }
            String strI = x7g.i(dValueOf.doubleValue());
            wh9 wh9Var = qj9Var.k;
            Integer num = qj9Var.j;
            String str2 = qj9Var.i;
            if (str2 == null) {
                str2 = qj9Var.h;
            }
            r(strR, cg5.m(strD0, " ★ ", strI), null, G0(new String[]{strR, cg5.m(strD0, " ", strI)}, uu5Var), et5Var, null, ul8.N(-1516957342, new kj4((Object) qj9Var, (Object) e77.P(wh9Var, num, str2, qj9Var.e, uu5Var, 0), (byte) 25), uu5Var), uu5Var, ((i2 << 6) & 57344) | 1573248, 32);
        } else {
            v30Var2 = v30Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((byte) 2, i, (qt5) et5Var, (Object) qj9Var, (Object) v30Var2);
        }
    }

    public static final Bitmap L0(Image image) {
        Image.Plane[] planes = image.getPlanes();
        planes.getClass();
        Image.Plane plane = planes[0];
        int height = image.getHeight() * image.getWidth();
        int[] iArr = new int[height];
        plane.getBuffer().asIntBuffer().get(iArr);
        for (int i = 0; i < height; i++) {
            int i2 = iArr[i];
            iArr[i] = rn3.Y(rn3.f(i2 & 255, (i2 >> 8) & 255, (i2 >> 16) & 255, (i2 >> 24) & 255));
        }
        return Bitmap.createBitmap(iArr, image.getWidth(), image.getHeight(), Bitmap.Config.ARGB_8888);
    }

    /* JADX WARN: Failed to calculate best type for var: r2v33 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v33 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r51v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r51v0 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r51v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r51v0 ??, new type: uu5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v6 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void M(defpackage.nv9 r37, boolean r38, java.lang.Double r39, java.lang.Integer r40, defpackage.tdb r41, java.lang.Double r42, java.lang.Integer r43, defpackage.tdb r44, java.lang.Double r45, java.lang.Integer r46, java.lang.Integer r47, boolean r48, java.lang.Integer r49, defpackage.wv0 r50, defpackage.uu5 r51, int r52) {
        /*
            Method dump skipped, instruction units count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg7.M(nv9, boolean, java.lang.Double, java.lang.Integer, tdb, java.lang.Double, java.lang.Integer, tdb, java.lang.Double, java.lang.Integer, java.lang.Integer, boolean, java.lang.Integer, wv0, uu5, int):void");
    }

    public static final long M0(long j) {
        return h63.a(g63.j(j), g63.h(j), g63.i(j), g63.g(j));
    }

    public static final void N(int i, uu5 uu5Var) {
        uu5Var.k0(668925060);
        if (uu5Var.Y(i & 1, i != 0)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 120.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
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
            tn1.a(0, uu5Var, v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(0.667f, ttf.f(pr9Var, 1.0f), false)), wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), qt.e));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dp7(i, (byte) 16);
        }
    }

    public static final int N0(wn7 wn7Var) {
        List list = wn7Var.n;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((xn7) list.get(i2)).p;
        }
        return (i / list.size()) + wn7Var.t;
    }

    public static final void O(qh9 qh9Var, et5 et5Var, et5 et5Var2, String str, boolean z, uu5 uu5Var, int i, int i2) {
        String str2;
        int i3;
        boolean z2;
        int i4;
        String str3;
        boolean z3;
        qh9 qh9Var2 = qh9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2057704296);
        int i5 = i | (uu5Var2.i(qh9Var2) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            str2 = str;
        } else {
            str2 = str;
            i3 = i5 | (uu5Var2.g(str2) ? 2048 : 1024);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i4 = i3 | 24576;
            z2 = z;
        } else {
            z2 = z;
            i4 = i3 | (uu5Var2.h(z2) ? 16384 : 8192);
        }
        int i8 = i4;
        if (uu5Var2.Y(i8 & 1, (i8 & 9363) != 9362)) {
            String str4 = i6 != 0 ? null : str2;
            boolean z4 = i7 != 0 ? true : z2;
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var = (sr9) k3bVarD0.t;
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.g(uu5Var2);
            }
            ea6 ea6Var = (ea6) objT;
            kpe kpeVarA = fpe.a(qh9Var2.a, null, uu5Var2, 0, 2);
            wh9 wh9Var = z4 ? wh9.t : wh9.u;
            String str5 = (String) qh9Var2.j.get(zs6.v);
            String strR = e77.R(wh9Var, str5 != null ? edg.G0(10, str5) : null, qh9Var2.f, qh9Var2.a, uu5Var2, 0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = ttf.t(pr9Var, 120.0f).K(sr9Var);
            tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
            boolean zI = uu5Var2.i(l76Var) | ((i8 & 896) == 256);
            Object objT2 = uu5Var2.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new vg0(l76Var, et5Var2, (byte) 11);
                uu5Var2.t0(objT2);
            }
            et5 et5Var3 = (et5) objT2;
            boolean zI2 = uu5Var2.i(kpeVarA) | ((i8 & 112) == 32);
            Object objT3 = uu5Var2.T();
            if (zI2 || objT3 == jy1Var) {
                objT3 = new mk4(kpeVarA, et5Var, (byte) 5);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarR = ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var3, (et5) objT3, 444);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarR);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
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
            sr9 sr9VarK2 = d26.f(0.667f, ttf.f(pr9Var, 1.0f), false).K(kpeVarA.a);
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            long j = ((pl8) uu5Var2.k(sl8.a)).a.r;
            str3 = str4;
            cy9 cy9Var = new cy9(strR, qh9Var2, ea6Var, str3, (byte) 0);
            qh9Var2 = qh9Var2;
            gjg.a(sr9VarK2, z3gVar, j, 0L, 0.0f, 0.0f, null, ul8.N(1881495599, cy9Var, uu5Var2), uu5Var, 12582912, 120);
            boolean z6 = z4;
            r9g.d(qh9Var2.a, z6, tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var, (i8 >> 9) & 112, 24);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
            z3 = z6;
        } else {
            uu5Var2.b0();
            str3 = str2;
            z3 = z2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dy9(qh9Var2, et5Var, et5Var2, str3, z3, i, i2, (byte) 0);
        }
    }

    public static final void P(List list, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, int i) {
        f0d f0dVarW;
        fz9 fz9Var;
        uu5Var.k0(1754232014);
        int i2 = (uu5Var.g(list) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(gt5Var2) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            if (list.isEmpty()) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    fz9Var = new fz9(list, gt5Var, gt5Var2, i, (byte) 0);
                }
            } else {
                jz1.e("relations", ual.d0(R.string.related_titles, uu5Var), null, Integer.valueOf(list.size()), null, ul8.N(785094609, new gz9(list, gt5Var, gt5Var2, b2), uu5Var), uu5Var, 196614, 20);
            }
            f0dVarW.d = fz9Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            fz9Var = new fz9(list, gt5Var, gt5Var2, i, (byte) 1);
            f0dVarW.d = fz9Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:39:0x0103  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public static final void Q(int i, int i2, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        boolean z2;
        byte b2;
        boolean z3;
        f0d f0dVarW;
        boolean z4;
        long j;
        ll1 ll1VarC;
        long j2;
        uu5Var.k0(1085754236);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= uu5Var.h(z2) ? 256 : 128;
            }
            b2 = 0;
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                if (i4 != 0) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                if (z4) {
                    uu5Var.i0(-267225174);
                    zk4 zk4Var = p6h.g;
                    j2 = ((hc2) uu5Var.k(zk4Var)).j;
                    uu5Var.r(false);
                    uu5Var.i0(-267222132);
                    j = ((hc2) uu5Var.k(zk4Var)).k;
                    uu5Var.r(false);
                    uu5Var.i0(306135425);
                    uu5Var.r(false);
                    ll1VarC = null;
                } else {
                    uu5Var.i0(-267224345);
                    uu5Var.r(false);
                    uu5Var.i0(-267220603);
                    zk4 zk4Var2 = sl8.a;
                    j = ((pl8) uu5Var.k(zk4Var2)).a.q;
                    uu5Var.r(false);
                    uu5Var.i0(-267218959);
                    ll1VarC = h8e.c(1.0f, ((pl8) uu5Var.k(zk4Var2)).a.A);
                    uu5Var.r(false);
                    j2 = 0;
                }
                gjg.c(et5Var, ttf.j(pr9.q, 40.0f, 0.0f, 2), false, z3gVar, j2, j, 0.0f, 0.0f, ll1VarC, null, ul8.N(495929425, new bda(str, b2), uu5Var), uu5Var, ((i3 >> 3) & 14) | 48, 708);
                z2 = z4;
            } else {
                uu5Var.b0();
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new cda(i, i2, et5Var, str, z2);
            }
        }
        i3 |= 384;
        z2 = z;
        b2 = 0;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i3 & 1, z3)) {
            if (i4 != 0) {
                z4 = true;
            } else {
                z4 = z2;
            }
            z3g z3gVar2 = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
            if (z4) {
                uu5Var.i0(-267225174);
                zk4 zk4Var3 = p6h.g;
                j2 = ((hc2) uu5Var.k(zk4Var3)).j;
                uu5Var.r(false);
                uu5Var.i0(-267222132);
                j = ((hc2) uu5Var.k(zk4Var3)).k;
                uu5Var.r(false);
                uu5Var.i0(306135425);
                uu5Var.r(false);
                ll1VarC = null;
            } else {
                uu5Var.i0(-267224345);
                uu5Var.r(false);
                uu5Var.i0(-267220603);
                zk4 zk4Var4 = sl8.a;
                j = ((pl8) uu5Var.k(zk4Var4)).a.q;
                uu5Var.r(false);
                uu5Var.i0(-267218959);
                ll1VarC = h8e.c(1.0f, ((pl8) uu5Var.k(zk4Var4)).a.A);
                uu5Var.r(false);
                j2 = 0;
            }
            gjg.c(et5Var, ttf.j(pr9.q, 40.0f, 0.0f, 2), false, z3gVar2, j2, j, 0.0f, 0.0f, ll1VarC, null, ul8.N(495929425, new bda(str, b2), uu5Var), uu5Var, ((i3 >> 3) & 14) | 48, 708);
            z2 = z4;
        } else {
            uu5Var.b0();
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cda(i, i2, et5Var, str, z2);
        }
    }

    public static final void R(List list, Integer num, gt5 gt5Var, uu5 uu5Var, int i) {
        list.getClass();
        gt5Var.getClass();
        uu5Var.k0(-420960451);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.g(num) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            s1b s1bVar = new s1b(20.0f, 8.0f, 20.0f, 8.0f);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new sm4((byte) 21, gt5Var, (Object) list, (Object) num);
                uu5Var.t0(objT);
            }
            gk7.d(null, null, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24960, 0, 1003);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) list, (Object) num, (Object) gt5Var, i, (byte) 10);
        }
    }

    public static final void S(String str, et5 et5Var, String str2, et5 et5Var2, boolean z, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        str.getClass();
        et5Var.getClass();
        str2.getClass();
        et5Var2.getClass();
        uu5Var.k0(399356070);
        byte b2 = 2;
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.h(z) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 12.0f, 0.0f, 16.0f, 5);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
            ll1 ll1VarC = h8e.c(1.0f, ((pl8) uu5Var.k(sl8.a)).a.A);
            if (0.4f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            gjg.c(et5Var, ttf.j(new xj7(0.4f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.4f, true), 44.0f, 0.0f, 2), false, z3gVar, 0L, 0L, 0.0f, 0.0f, ll1VarC, null, ul8.N(36453783, new bda(str, b2), uu5Var), uu5Var, ((i2 >> 3) & 14) | 24576, 740);
            z3g z3gVar2 = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
            zk4 zk4Var = p6h.g;
            long jC = wl2.c(z ? 1.0f : 0.4f, ((hc2) uu5Var.k(zk4Var)).j);
            long j = ((hc2) uu5Var.k(zk4Var)).k;
            if (0.6f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            gjg.c(et5Var2, ttf.j(new xj7(0.6f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.6f, true), 44.0f, 0.0f, 2), z, z3gVar2, jC, j, 0.0f, 0.0f, null, null, ul8.N(-918477376, new bda(str2, (byte) 3), uu5Var), uu5Var, ((i2 >> 9) & 14) | ((i2 >> 6) & 896), 960);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob(str, et5Var, str2, et5Var2, z, i);
        }
    }

    public static final void T(yk0 yk0Var, String str, uu5 uu5Var, int i, int i2) {
        String str2;
        int i3;
        String strV;
        String strD0;
        uu5 uu5Var2 = uu5Var;
        yk0Var.getClass();
        wv0 wv0Var = yk0Var.h;
        uu5Var2.k0(-1240427693);
        int i4 = i | (uu5Var2.i(yk0Var) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            str2 = str;
        } else {
            str2 = str;
            i3 = i4 | (uu5Var2.g(str2) ? 32 : 16);
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            String strD1 = null;
            String str3 = i5 != 0 ? null : str2;
            fw0 fw0VarO = e77.o(wv0Var);
            xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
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
            rs6.b(ck7.O(fw0VarO.a, 0, uu5Var2), e77.n(wv0Var, uu5Var2), ttf.p(pr9Var, 14.0f), e77.G(fw0VarO, uu5Var2), uu5Var2, 392);
            int i6 = yk0Var.l;
            uu5Var2.i0(1780170102);
            mx6<xk0> mx6Var = yk0Var.i;
            ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
            for (xk0 xk0Var : mx6Var) {
                wk0 wk0Var = xk0Var.a;
                boolean z = xk0Var.b;
                switch (wk0Var.ordinal()) {
                    case 0:
                        uu5Var2.i0(1688885608);
                        strD0 = ual.d0(z ? R.string.needs_attention_did_unwatched : R.string.needs_attention_did_watched, uu5Var2);
                        uu5Var2.r(false);
                        break;
                    case 1:
                        uu5Var2.i0(815996648);
                        Double d2 = xk0Var.c;
                        if (d2 == null || z) {
                            d2 = null;
                        }
                        if (d2 == null) {
                            uu5Var2.i0(816046433);
                            uu5Var2.r(false);
                            strD0 = null;
                        } else {
                            uu5Var2.i0(816046434);
                            double dDoubleValue = d2.doubleValue();
                            strD0 = ual.e0(R.string.needs_attention_did_rated, new Object[]{dDoubleValue % 1.0d == 0.0d ? String.valueOf((int) dDoubleValue) : String.valueOf(dDoubleValue)}, uu5Var2);
                            uu5Var2.r(false);
                        }
                        if (strD0 == null) {
                            strD0 = cg5.l(uu5Var2, 1688894953, R.string.needs_attention_did_unrated, uu5Var2, false);
                        } else {
                            uu5Var2.i0(1688890458);
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(false);
                        break;
                    case 2:
                        uu5Var2.i0(1688897868);
                        strD0 = ual.d0(z ? R.string.needs_attention_did_unwatchlist : R.string.needs_attention_did_watchlist, uu5Var2);
                        uu5Var2.r(false);
                        break;
                    case 3:
                        uu5Var2.i0(1688902892);
                        strD0 = ual.d0(z ? R.string.needs_attention_did_uncollected : R.string.needs_attention_did_collected, uu5Var2);
                        uu5Var2.r(false);
                        break;
                    case 4:
                        uu5Var2.i0(1688907884);
                        strD0 = ual.d0(z ? R.string.needs_attention_did_unfavourite : R.string.needs_attention_did_favourite, uu5Var2);
                        uu5Var2.r(false);
                        break;
                    case 5:
                        uu5Var2.i0(1688912706);
                        strD0 = ual.d0(z ? R.string.needs_attention_did_unnote : R.string.needs_attention_did_note, uu5Var2);
                        uu5Var2.r(false);
                        break;
                    case 6:
                        uu5Var2.i0(1688917300);
                        strD0 = ual.d0(z ? R.string.needs_attention_did_undropped : R.string.dropped, uu5Var2);
                        uu5Var2.r(false);
                        break;
                    case 7:
                        uu5Var2.i0(1688921361);
                        strD0 = ual.d0(z ? R.string.needs_attention_did_unhold : R.string.on_hold, uu5Var2);
                        uu5Var2.r(false);
                        break;
                    default:
                        throw q8k.g(1688885004, uu5Var2, false);
                }
                arrayList.add(strD0);
            }
            uu5Var2.r(false);
            List listY1 = ql2.y1(ql2.C1(arrayList));
            List list = !listY1.isEmpty() ? listY1 : null;
            String strR0 = list != null ? ql2.R0(list, " · ", null, null, null, 62) : null;
            Integer num = yk0Var.j;
            Integer num2 = yk0Var.k;
            if (num != null) {
                if (num2 != null) {
                    uu5Var2.i0(307927243);
                    uu5Var2.r(false);
                    strV = lt4.x(num.intValue(), num2.intValue());
                } else {
                    uu5Var2.i0(307929036);
                    strV = ual.e0(R.string.needs_attention_scope_season, new Object[]{num}, uu5Var2);
                    uu5Var2.r(false);
                }
            } else if (i6 > 1) {
                uu5Var2.i0(307932081);
                strV = ual.V(R.plurals.needs_attention_scope_episodes, i6, new Object[]{Integer.valueOf(i6)}, uu5Var2);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(956071086);
                uu5Var2.r(false);
                strV = null;
            }
            if (strV == null) {
                uu5Var2.i0(307937191);
                strD1 = ual.d0(yk0Var.c ? R.string.media_type_movie : R.string.media_type_show, uu5Var2);
            } else {
                uu5Var2.i0(956208974);
            }
            uu5Var2.r(false);
            String strR1 = ql2.R0(ze0.M0(new String[]{str3, ql2.R0(ze0.M0(new String[]{strD1, strR0, strV}), " · ", null, null, null, 62)}), " · ", null, null, null, 62);
            zk4 zk4Var = sl8.a;
            r4h.b(strR1, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            str2 = str3;
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new eda(yk0Var, str2, i, i2);
        }
    }

    public static final void U(nv9 nv9Var, final boolean z, final boolean z2, final boolean z3, final Integer num, final boolean z4, final String str, final boolean z5, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final et5 et5Var4, final et5 et5Var5, final et5 et5Var6, final et5 et5Var7, final et5 et5Var8, final et5 et5Var9, final et5 et5Var10, final et5 et5Var11, final et5 et5Var12, final et5 et5Var13, final boolean z6, final int i, final boolean z7, final et5 et5Var14, final boolean z8, final boolean z9, final et5 et5Var15, final et5 et5Var16, final boolean z10, final boolean z11, final et5 et5Var17, final boolean z12, final et5 et5Var18, final boolean z13, final List list, final boolean z14, final boolean z15, final boolean z16, final wt5 wt5Var, uu5 uu5Var, final int i2) {
        uu5 uu5Var2;
        nv9 nv9Var2;
        ish gshVar;
        uu5Var.k0(2042376608);
        int i3 = i2 | (uu5Var.i(nv9Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.h(z3) ? 2048 : 1024) | (uu5Var.g(num) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.g(str) ? 1048576 : 524288) | (uu5Var.h(z5) ? 8388608 : 4194304) | (uu5Var.i(et5Var) ? 67108864 : 33554432) | (uu5Var.i(et5Var2) ? 536870912 : 268435456);
        int i4 = 1572864 | (uu5Var.i(et5Var3) ? 4 : 2) | (uu5Var.i(et5Var4) ? 32 : 16) | (uu5Var.i(et5Var5) ? 256 : 128) | (uu5Var.i(et5Var6) ? 2048 : 1024) | (uu5Var.i(et5Var7) ? 16384 : 8192) | (uu5Var.i(et5Var8) ? 131072 : 65536) | (uu5Var.i(et5Var10) ? 8388608 : 4194304) | (uu5Var.i(et5Var11) ? 67108864 : 33554432) | (uu5Var.i(et5Var12) ? 536870912 : 268435456);
        int i5 = (uu5Var.i(et5Var13) ? 4 : 2) | (uu5Var.h(z6) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.h(z7) ? 2048 : 1024) | (uu5Var.i(et5Var14) ? 16384 : 8192) | (uu5Var.h(z8) ? 131072 : 65536) | (uu5Var.h(z9) ? 1048576 : 524288) | (uu5Var.i(et5Var15) ? 8388608 : 4194304) | (uu5Var.i(et5Var16) ? 67108864 : 33554432) | (uu5Var.h(z10) ? 536870912 : 268435456);
        int i6 = (uu5Var.h(z11) ? 4 : 2) | (uu5Var.i(et5Var17) ? 32 : 16) | (uu5Var.h(z12) ? 256 : 128) | (uu5Var.i(et5Var18) ? 2048 : 1024) | (uu5Var.h(z13) ? 16384 : 8192) | (uu5Var.g(list) ? 131072 : 65536) | (uu5Var.h(z14) ? 1048576 : 524288) | (uu5Var.h(z15) ? 8388608 : 4194304) | (uu5Var.h(z16) ? 67108864 : 33554432) | (uu5Var.g(wt5Var) ? 536870912 : 268435456);
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.J0(ttf.d(pr9Var, 1.0f), 16.0f, 0.0f, 16.0f, 16.0f, 2), 0.0f, z ? 16.0f : 0.0f, 0.0f, 0.0f, 13);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            if (!z2) {
                gshVar = fsh.a;
            } else if (z4) {
                gshVar = new gsh(str, i);
            } else {
                gshVar = z3 ? dsh.a : csh.a;
            }
            int i7 = i4 << 6;
            int i8 = 8 | (i7 & 896) | (i7 & 7168);
            int i9 = i3 >> 9;
            m20.c(gshVar, m20.x(2, uu5Var, str), et5Var3, et5Var4, null, et5Var, et5Var2, et5Var5, et5Var14, z7, z8, z9, et5Var15, false, et5Var6, null, null, false, null, uu5Var, i8 | (i9 & 458752) | (i9 & 3670016) | ((i4 << 15) & 29360128) | ((i5 << 12) & 234881024) | ((i5 << 18) & 1879048192), ((i5 >> 15) & 1022) | ((i4 << 3) & 57344), 499728);
            int i10 = i6 >> 15;
            E(nv9Var, z14, z15, z16, wt5Var, null, uu5Var, (i3 & 14) | 196608 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 57344));
            uu5Var2 = uu5Var;
            nv9Var2 = nv9Var;
            ayc.k(uu5Var2, ttf.h(pr9Var, 16.0f));
            int i11 = i5 >> 18;
            int i12 = ((i3 >> 12) & 14) | (i5 & 112) | (i11 & 896) | (i11 & 7168);
            int i13 = i6 << 12;
            int i14 = i4 >> 12;
            boolean z17 = true;
            m20.d(num, z6, et5Var16, z10, z11, et5Var17, z12, et5Var18, et5Var7, et5Var13, et5Var11, et5Var8, et5Var9, et5Var10, et5Var12, z5, z13, nv9Var2.B, null, list, uu5Var2, i12 | (i13 & 57344) | (i13 & 458752) | (i13 & 3670016) | (i13 & 29360128) | ((i4 << 12) & 234881024) | ((i5 << 27) & 1879048192), ((i4 >> 24) & 14) | (i14 & 112) | 384 | (i14 & 7168) | ((i4 >> 15) & 57344) | ((i3 >> 6) & 458752) | ((i6 << 6) & 3670016) | (i13 & 1879048192), 262144);
            String str2 = nv9Var2.d;
            if (str2 == null || xcg.X0(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                uu5Var2.i0(-1716267173);
                uu5Var2.r(false);
            } else {
                bvc.p(20.0f, -1716267172, uu5Var2, uu5Var2, pr9Var);
                String strD0 = ual.d0(R.string.synopsis, uu5Var2);
                zk4 zk4Var = sl8.a;
                r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var2, 1572864, 0, 131002);
                ayc.k(uu5Var2, ttf.h(pr9Var, 12.0f));
                dr4.e(str2, null, 0, uu5Var2, 0, 6);
                uu5Var2.r(false);
                z17 = true;
            }
            uu5Var2.r(z17);
        } else {
            uu5Var2 = uu5Var;
            nv9Var2 = nv9Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final nv9 nv9Var3 = nv9Var2;
            f0dVarW.d = new ut5(z, z2, z3, num, z4, str, z5, et5Var, et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, et5Var7, et5Var8, et5Var9, et5Var10, et5Var11, et5Var12, et5Var13, z6, i, z7, et5Var14, z8, z9, et5Var15, et5Var16, z10, z11, et5Var17, z12, et5Var18, z13, list, z14, z15, z16, wt5Var, i2) { // from class: ay9
                public final /* synthetic */ et5 A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ et5 E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ et5 H;
                public final /* synthetic */ et5 I;
                public final /* synthetic */ et5 J;
                public final /* synthetic */ et5 K;
                public final /* synthetic */ et5 L;
                public final /* synthetic */ et5 M;
                public final /* synthetic */ boolean N;
                public final /* synthetic */ int O;
                public final /* synthetic */ boolean P;
                public final /* synthetic */ et5 Q;
                public final /* synthetic */ boolean R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ et5 T;
                public final /* synthetic */ et5 U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ et5 X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ et5 Z;
                public final /* synthetic */ boolean a0;
                public final /* synthetic */ List b0;
                public final /* synthetic */ boolean c0;
                public final /* synthetic */ boolean d0;
                public final /* synthetic */ boolean e0;
                public final /* synthetic */ wt5 f0;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ Integer w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ String y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    xg7.U(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void V(yk0 yk0Var, qfg qfgVar, wv0 wv0Var, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(-489801604);
        int i2 = i | (uu5Var.i(yk0Var) ? 4 : 2) | (uu5Var.g(qfgVar) ? 32 : 16) | (uu5Var.e(wv0Var.ordinal()) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192) | (uu5Var.g(sr9Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            fw0 fw0VarO = e77.o(wv0Var);
            boolean z = yk0Var.g == un9.u && e77.i(qfgVar, nfg.a) && yk0Var.q == null;
            et5 et5Var3 = z ? et5Var2 : et5Var;
            sr9 sr9VarJ = ttf.j(sr9Var, 40.0f, 0.0f, 2);
            et5 et5Var4 = et5Var3;
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            zk4 zk4Var = sl8.a;
            gjg.c(et5Var4, sr9VarJ, false, z3gVar, wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.r), 0L, 0.0f, 0.0f, h8e.c(0.1f, wl2.c(0.25f, ((pl8) uu5Var.k(zk4Var)).a.s)), null, ul8.N(1547701447, new ob((Object) fw0VarO, (Object) wv0Var, (Object) yk0Var, (Object) qfgVar, z, (byte) 18), uu5Var), uu5Var, 0, 740);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) yk0Var, (Object) qfgVar, (Object) wv0Var, (Object) et5Var, (Object) et5Var2, (Object) sr9Var, i, (byte) 10);
        }
    }

    public static final void W(int i, int i2, uu5 uu5Var, String str) {
        e00 e00Var;
        e00 e00Var2;
        yn1 yn1Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1113201455);
        int i3 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16);
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.h(ttf.t(pr9Var, 104.0f), 58.5f));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.r, qt.e);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var3 = akd.y;
            tl8.P(e00Var3, uu5Var2, wa9VarC);
            e00 e00Var4 = akd.x;
            tl8.P(e00Var4, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var5 = akd.z;
            tl8.P(e00Var5, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var6 = akd.w;
            tl8.P(e00Var6, uu5Var2, sr9VarF0);
            yn1 yn1Var2 = yn1.a;
            if (str != null) {
                uu5Var2.i0(74146396);
                e00Var = e00Var4;
                e00Var2 = e00Var6;
                yn1Var = yn1Var2;
                qgl.a(str, null, yn1Var2.b(pr9Var), s73.a, uu5Var2, (i3 & 14) | 1572912, 1976);
                uu5Var2.r(false);
            } else {
                e00Var = e00Var4;
                e00Var2 = e00Var6;
                yn1Var = yn1Var2;
                uu5Var2.i0(74274519);
                uu5Var2.r(false);
            }
            sr9 sr9VarG0 = leg.G0(v76.w(leg.F0(yn1Var.a(pr9Var, xe8.C), 4.0f), wl2.c(0.7f, -72057594037927936L), khd.a), 5.0f, 1.0f);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var3, uu5Var2, wa9VarC2);
            tl8.P(e00Var, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var5, uu5Var2);
            tl8.P(e00Var2, uu5Var2, sr9VarF1);
            r4h.b(String.valueOf(i), null, -4294967296L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 1573248, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ada(i, i2, str);
        }
    }

    public static final Locale X(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (e77.i(localeForLanguageTag.toLanguageTag(), "und")) {
            System.err.println("The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
        }
        return localeForLanguageTag;
    }

    public static final q3a Y(q3a q3aVar) {
        int i = q3aVar.g;
        if (i == 0) {
            q3a q3aVar2 = bsa.a;
            q3aVar2.getClass();
            return q3aVar2;
        }
        q3a q3aVar3 = new q3a(i);
        Object[] objArr = q3aVar.b;
        long[] jArr = q3aVar.c;
        int i2 = q3aVar.e;
        while (i2 != Integer.MAX_VALUE) {
            int i3 = (int) ((jArr[i2] >> 31) & 2147483647L);
            q3aVar3.g(objArr[i2]);
            i2 = i3;
        }
        return q3aVar3;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0075 A[RETURN] */
    public static final boolean Z(lk5 lk5Var, sm4 sm4Var) {
        int iOrdinal = lk5Var.y1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                lk5 lk5VarP = gq4.P(lk5Var);
                if (lk5VarP == null) {
                    ds.r("ActiveParent must have a focusedChild");
                    return false;
                }
                int iOrdinal2 = lk5VarP.y1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (Z(lk5VarP, sm4Var) || o0(lk5Var, lk5VarP, 2, sm4Var) || (lk5VarP.v1().a && ((Boolean) sm4Var.j(lk5VarP)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            qp3.c();
                            return false;
                        }
                        ds.r("ActiveParent must have a focusedChild");
                        return false;
                    }
                }
                return o0(lk5Var, lk5VarP, 2, sm4Var);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    qp3.c();
                    return false;
                }
                if (!A0(lk5Var, sm4Var)) {
                    if (!(lk5Var.v1().a ? ((Boolean) sm4Var.j(lk5Var)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return A0(lk5Var, sm4Var);
    }

    public static final void a(int i, uu5 uu5Var, String str) {
        uu5Var.k0(-34843791);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            r4h.b(str, null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.k, uu5Var, (i2 & 14) | 1572864, 27648, 106426);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0105  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    public static final mv0 a0(pxa pxaVar) {
        String str;
        String str2 = null;
        if (pxaVar.c() != null || pxaVar.b) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        mx6 mx6Var = pxaVar.D;
        ArrayList arrayList = new ArrayList();
        for (Object obj : mx6Var) {
            if (obj instanceof s45) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(new k3b(nv0.q, ((s45) obj2).a));
        }
        mx6 mx6Var2 = pxaVar.x;
        ArrayList arrayList3 = new ArrayList(rl2.t0(mx6Var2, 10));
        Iterator<E> it = mx6Var2.iterator();
        while (it.hasNext()) {
            arrayList3.add(new k3b(nv0.u, (rvb) it.next()));
        }
        ArrayList arrayListF1 = ql2.f1(arrayList2, arrayList3);
        mx6 mx6Var3 = pxaVar.y;
        ArrayList arrayList4 = new ArrayList(rl2.t0(mx6Var3, 10));
        Iterator<E> it2 = mx6Var3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(new k3b(nv0.w, (rvb) it2.next()));
        }
        ArrayList arrayListF2 = ql2.f1(arrayListF1, arrayList4);
        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayListF2, 10));
        int size2 = arrayListF2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayListF2.get(i2);
            i2++;
            k3b k3bVar = (k3b) obj3;
            nv0 nv0Var = (nv0) k3bVar.q;
            rvb rvbVar = (rvb) k3bVar.t;
            Object obj4 = linkedHashMap.get(nv0Var);
            if (obj4 == null) {
                obj4 = 0;
            }
            int iIntValue = ((Number) obj4).intValue();
            linkedHashMap.put(nv0Var, Integer.valueOf(iIntValue + 1));
            arrayList5.add(new lv0(J0(rvbVar), rvbVar.e, nv0Var, iIntValue, null, rvbVar.i));
        }
        nui nuiVar = pxaVar.o;
        if (nuiVar != null) {
            str = nuiVar.a;
            if (str == null) {
                str2 = nuiVar.d;
                if (str2 == null) {
                    str = "me";
                } else {
                    str = str2;
                }
            }
        } else if (str2 == null) {
            str = "me";
        } else {
            str = str2;
        }
        return gub.d(str, arrayList5);
    }

    public static final void b(kke kkeVar, fz1 fz1Var, nz1 nz1Var, long j, d17 d17Var, uu5 uu5Var, int i) {
        sr9 sr9VarW;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        String str = kkeVar.a;
        uu5Var2.k0(-1610581546);
        int i2 = i | (uu5Var2.g(kkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.e(nz1Var.ordinal()) ? 256 : 128) | (uu5Var2.f(j) ? 2048 : 1024) | (uu5Var2.g(d17Var) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            jhd jhdVarB = khd.b(18.0f);
            long j2 = nz1Var == nz1.q ? 1297036692682702848L : 1513209470501519360L;
            String str2 = kkeVar.c;
            rt6 rt6Var = str2 != null ? (rt6) fz1Var.h.get(str2) : null;
            boolean z2 = kkeVar.b;
            boolean z3 = kkeVar.d;
            pr9 pr9Var = pr9.q;
            if (z3) {
                sr9VarW = ual.d(pr9Var, 3.0f, j2, jhdVarB);
            } else if (rt6Var != null) {
                sr9VarW = dtk.g(pr9Var, jhdVarB);
            } else {
                sr9VarW = z2 ? v76.w(pr9Var, wl2.c(0.5f, j), jhdVarB) : v76.w(pr9Var, j2, jhdVarB);
            }
            sr9 sr9VarK = ttf.d(pr9Var, 1.0f).K(sr9VarW);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarK);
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
            if (rt6Var == null) {
                uu5Var2.i0(-1095206625);
                uu5Var2.r(false);
                z = false;
            } else {
                uu5Var2.i0(-1095206624);
                z = false;
                dq4.e(rt6Var, ttf.d(pr9Var, 1.0f), xe8.v, s73.a, null, uu5Var2, 28080, 224);
                uu5Var2.r(false);
            }
            Set set = fke.a;
            t5h t5hVarO = fke.o(new t5h(0L, 0L, null, null, cki.a, 0L, 0L, 3, 0, 0L, null, null, 0, 16744415), 32.0f, 46.0f, po5.A);
            if (rt6Var != null) {
                uu5Var2.i0(-1094903506);
                leg.I(str, leg.H0(v76.w(ttf.v(ttf.j(leg.F0(pr9Var, 8.0f), 46.0f, 0.0f, 2), 46.0f, 0.0f, 2), wl2.c(0.62f, -72057594037927936L), khd.a), 10.0f, 0.0f, 2), t5h.a(t5hVarO, -4294967296L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), null, 0, false, 1, 0, null, uu5Var, 1572864, 952);
                uu5Var2 = uu5Var;
                uu5Var2.r(z);
            } else {
                uu5Var2.i0(-1094527910);
                leg.I(str, leg.H0(leg.F0(pr9Var, 8.0f), 10.0f, 0.0f, 2), t5h.a(t5hVarO, z2 ? -4294967296L : d17Var.b, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), null, 0, false, 1, 0, null, uu5Var, 1572912, 952);
                uu5Var2 = uu5Var;
                uu5Var2.r(z);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new y10(kkeVar, fz1Var, nz1Var, j, d17Var, i);
        }
    }

    public static ix3 b0(ml7 ml7Var, uu5 uu5Var, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && uu5Var.g(ml7Var)) || (i & 6) == 4;
        Object objT = uu5Var.T();
        if (z || objT == a13.a) {
            objT = new ix3(new cc(ml7Var, (byte) 8));
            uu5Var.t0(objT);
        }
        return (ix3) objT;
    }

    public static final void c(kj9 kj9Var, uu5 uu5Var, int i) {
        String strT;
        uu5 uu5Var2 = uu5Var;
        gj9 gj9Var = kj9Var.a;
        uu5Var2.k0(1236722042);
        int i2 = i | (uu5Var2.g(kj9Var) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var2.k(zk4Var)).a;
            String strA = x7g.a(x0(gj9Var.a, gj9Var.g, uu5Var2));
            String strA2 = x7g.a(y0(gj9Var.b, "EEEE, MMM d, yyyy", "yMMMEEEEd"));
            int i3 = kj9Var.d;
            Integer numValueOf = Integer.valueOf(i3);
            String strT2 = null;
            if (i3 <= 0 || kj9Var.e <= 1) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                uu5Var2.i0(957226252);
                uu5Var2.r(false);
                strT = null;
            } else {
                uu5Var2.i0(957226253);
                strT = lyb.t(numValueOf.intValue(), 2, 0, uu5Var2, true);
                uu5Var2.r(false);
            }
            String strR0 = ql2.R0(ze0.M0(new String[]{strA2, strT}), " · ", null, null, null, 62);
            if (numValueOf == null) {
                uu5Var2.i0(957355770);
            } else {
                uu5Var2.i0(957355771);
                strT2 = lyb.t(numValueOf.intValue(), 2, 4, uu5Var2, false);
            }
            uu5Var2.r(false);
            String strG0 = G0(new String[]{strA2, strT2}, uu5Var2);
            sr9 sr9VarH0 = leg.H0(pr9.q, 16.0f, 0.0f, 2);
            boolean zG = uu5Var2.g(strA) | uu5Var2.g(strG0);
            Object objT = uu5Var2.T();
            if (zG || objT == a13.a) {
                objT = new sq3(strA, strG0, (byte) 6);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarH0, (gt5) objT);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            r4h.b(strA, null, cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, w8g.b(uu5Var2).h, uu5Var, 0, 0, 131066);
            r4h.b(strR0, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pi9(kj9Var, i);
        }
    }

    public static long c0(long j, qi7 qi7Var) {
        int i;
        int iG;
        int iJ;
        int iH;
        if (qi7Var == qi7.q) {
            i = g63.j(j);
            iG = g63.h(j);
            iJ = g63.i(j);
            iH = g63.g(j);
        } else {
            i = g63.i(j);
            iG = g63.g(j);
            iJ = g63.j(j);
            iH = g63.h(j);
        }
        return h63.a(i, iG, iJ, iH);
    }

    public static final void d(final jke jkeVar, final fz1 fz1Var, final nz1 nz1Var, final long j, final d17 d17Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        uu5Var.k0(-71770904);
        int i2 = i | (uu5Var.g(jkeVar) ? 4 : 2) | (uu5Var.g(fz1Var) ? 32 : 16) | (uu5Var.e(nz1Var.ordinal()) ? 256 : 128) | (uu5Var.f(j) ? 2048 : 1024) | (uu5Var.g(d17Var) ? 16384 : 8192) | (uu5Var.g(sr9Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            final int iB = ((((k0) jkeVar.f).b() + jkeVar.e) + 6) / 7;
            qt.a(sr9Var, null, ul8.N(518011986, new vt5() { // from class: is9
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    boolean z;
                    e00 e00Var = akd.w;
                    e00 e00Var2 = akd.z;
                    e00 e00Var3 = akd.x;
                    e00 e00Var4 = akd.y;
                    ao1 ao1Var = (ao1) obj;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ao1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.g(ao1Var) ? 4 : 2;
                    }
                    boolean z2 = true;
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fC = (ao1Var.c() - 72.0f) / 7.0f;
                        float fB = ao1Var.b();
                        int i3 = iB;
                        float fMin = Math.min((fB - ((i3 - 1) * 12)) / i3, fC * 1.5f);
                        bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var2, 6);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z3 = uu5Var2.T;
                        za7 za7Var = ci7.l0;
                        if (z3) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var4, uu5Var2, bo2VarA);
                        tl8.P(e00Var3, uu5Var2, scbVarM);
                        tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
                        tl8.P(e00Var, uu5Var2, sr9VarF0);
                        uu5Var2.i0(-1013169359);
                        int i4 = 0;
                        while (i4 < i3) {
                            sr9 sr9VarH = ttf.h(pr9Var, 0.0f + fMin);
                            xhd xhdVarA = uhd.a(new ee0(12.0f, z2, new ds()), xe8.D, uu5Var2, 6);
                            int i5 = i4;
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH);
                            u03.d.getClass();
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var4, uu5Var2, xhdVarA);
                            tl8.P(e00Var3, uu5Var2, scbVarM2);
                            tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
                            tl8.P(e00Var, uu5Var2, sr9VarF1);
                            uu5Var2.i0(-825057996);
                            int i6 = 0;
                            while (i6 < 7) {
                                jke jkeVar2 = jkeVar;
                                kke kkeVar = (kke) ql2.N0(((i5 * 7) + i6) - jkeVar2.e, jkeVar2.f);
                                sr9 sr9VarC = ttf.c(new xj7(1.0f, z2), 1.0f);
                                wa9 wa9VarC = tn1.c(xe8.u, false);
                                float f = fMin;
                                int iHashCode3 = Long.hashCode(uu5Var2.U);
                                scb scbVarM3 = uu5Var2.m();
                                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarC);
                                u03.d.getClass();
                                uu5Var2.m0();
                                if (uu5Var2.T) {
                                    uu5Var2.l(za7Var);
                                } else {
                                    uu5Var2.w0();
                                }
                                tl8.P(e00Var4, uu5Var2, wa9VarC);
                                tl8.P(e00Var3, uu5Var2, scbVarM3);
                                tb2.x(iHashCode3, uu5Var2, e00Var2, uu5Var2);
                                tl8.P(e00Var, uu5Var2, sr9VarF2);
                                if (kkeVar != null) {
                                    uu5Var2.i0(-43109058);
                                    xg7.b(kkeVar, fz1Var, nz1Var, j, d17Var, uu5Var2, 0);
                                    z = false;
                                } else {
                                    z = false;
                                    uu5Var2.i0(-1336346200);
                                }
                                uu5Var2.r(z);
                                uu5Var2.r(true);
                                i6++;
                                i3 = i3;
                                za7Var = za7Var;
                                fMin = f;
                                pr9Var = pr9Var;
                                z2 = true;
                            }
                            boolean z4 = z2;
                            uu5Var2.r(false);
                            uu5Var2.r(z4);
                            i4 = i5 + 1;
                            fMin = fMin;
                            z2 = z4;
                        }
                        uu5Var2.r(false);
                        uu5Var2.r(z2);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i2 >> 15) & 14) | 3072, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(fz1Var, nz1Var, j, d17Var, sr9Var, i) { // from class: js9
                public final /* synthetic */ fz1 t;
                public final /* synthetic */ nz1 u;
                public final /* synthetic */ long v;
                public final /* synthetic */ d17 w;
                public final /* synthetic */ sr9 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    xg7.d(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final boolean d0(b1d b1dVar, float f, float f2) {
        float f3 = b1dVar.a;
        if (f > b1dVar.c || f3 > f) {
            return false;
        }
        return f2 <= b1dVar.d && b1dVar.b <= f2;
    }

    public static final void e(int i, uu5 uu5Var, boolean z) {
        uu5 uu5Var2;
        uu5Var.k0(1832795527);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            uu5Var2 = uu5Var;
            h9g.g(null, null, null, ul8.N(1363054406, new u10((byte) 12, z), uu5Var), uu5Var2, 24576, 15);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x10((byte) 11, i, z);
        }
    }

    public static long e0(int i, long j) {
        return h63.a(0, g63.h(j), (i & 4) != 0 ? g63.i(j) : 0, g63.g(j));
    }

    public static final void f(yd9 yd9Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(-2035224474);
        int i2 = (uu5Var.g(yd9Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var2 = uu5Var;
            h9g.g(null, null, null, ul8.N(-738874105, new k08((Object) yd9Var, (Object) et5Var, (byte) 7), uu5Var), uu5Var2, 24576, 15);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wi9(yd9Var, et5Var, i);
        }
    }

    public static final void g(String str, boolean z, uu5 uu5Var, int i) {
        long j;
        str.getClass();
        uu5Var.k0(-337754419);
        int i2 = i | (uu5Var.g(str) ? 4 : 2);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.n;
            po5 po5Var = po5.z;
            if (z) {
                float f = r9g.a;
                j = -56138606992949248L;
            } else {
                float f2 = r9g.a;
                j = -7236878159839232L;
            }
            r4h.b(str, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i2 & 14) | 1572864, 0, 131002);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c11((byte) 8, i, str, z);
        }
    }

    public static final long g0(u2b u2bVar) {
        return ul8.S(((b4b) u2bVar.e.v).h() * u2bVar.o()) + (((long) ((c4b) u2bVar.e.u).h()) * ((long) u2bVar.o()));
    }

    public static final void h(yk0 yk0Var, uu5 uu5Var, int i) {
        yk0 yk0Var2 = yk0Var;
        uu5 uu5Var2 = uu5Var;
        yk0Var2.getClass();
        uu5Var2.k0(1967220380);
        int i2 = i | (uu5Var2.i(yk0Var2) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 14.0f, 7);
            xhd xhdVarA = uhd.a(new ee0(14.0f, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            fcb.i(yk0Var2.f, yk0Var2.d, null, 56.0f, 0.0f, 0L, 0L, null, null, Integer.valueOf(yk0Var2.b), null, uu5Var2, 3072, 3028);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(3.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            yk0Var2 = yk0Var;
            r4h.b(yk0Var2.d, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.g, uu5Var, 1572864, 24960, 110526);
            uu5Var2 = uu5Var;
            Integer num = yk0Var2.e;
            T(yk0Var2, num != null ? String.valueOf(num.intValue()) : null, uu5Var2, i2 & 14, 0);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new om5(yk0Var2, i, (byte) 12);
        }
    }

    public static final float h0(long j, b1d b1dVar) {
        float f = b1dVar.d;
        float f2 = b1dVar.c;
        if (q6e.w(j, b1dVar)) {
            return 0.0f;
        }
        float fE = rma.e(rma.h(b1dVar.g(), j));
        if (fE >= Float.MAX_VALUE) {
            fE = Float.MAX_VALUE;
        }
        float fE2 = rma.e(rma.h((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(b1dVar.b)) & 4294967295L), j));
        if (fE2 < fE) {
            fE = fE2;
        }
        float fE3 = rma.e(rma.h((((long) Float.floatToRawIntBits(b1dVar.a)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), j));
        if (fE3 < fE) {
            fE = fE3;
        }
        float fE4 = rma.e(rma.h((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), j));
        return fE4 < fE ? fE4 : fE;
    }

    public static final void i(int i, uu5 uu5Var) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(781460483);
        if (uu5Var2.Y(i & 1, i != 0)) {
            String strD0 = ual.d0(R.string.memories_on_this_day, uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                gu3 gu3Var = gu3.a;
                objT = x7g.a(y0(gu3.N(), "EEEE, MMMM d", "MMMMEEEEd"));
                uu5Var2.t0(objT);
            }
            String str = (String) objT;
            boolean zG = uu5Var2.g(strD0);
            Object objT2 = uu5Var2.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new sq3(strD0, str, (byte) 5);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(pr9.q, (gt5) objT2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.h, 0L, 0L, po5.z, null, 0L, new wie(wl2.c(0.6f, -72057594037927936L), 1065353216L, 4.0f), 0L, null, null, 0, 16769019), uu5Var, 0, 24960, 110590);
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 6, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dp7(i, (byte) 12);
        }
    }

    public static final eub i0(pxa pxaVar) {
        pxaVar.getClass();
        dub dubVar = pxaVar.B0;
        return (dubVar.a == eub.u && pxaVar.c() == null) ? eub.q : dubVar.a;
    }

    public static final void j(String str, h38 h38Var, et5 et5Var, gt5 gt5Var, et5 et5Var2, uu5 uu5Var, int i) {
        List list = h38Var.e;
        et5Var.getClass();
        gt5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(913664119);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(h38Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = tl8.B("");
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean zG = uu5Var.g(list) | uu5Var.g((String) e4aVar.getValue());
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                String string = xcg.y1((String) e4aVar.getValue()).toString();
                if (string.length() != 0) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (xcg.K0(((i85) obj2).b, string, true)) {
                            arrayList.add(obj2);
                        }
                    }
                    list = arrayList;
                }
                uu5Var.t0(list);
                objT2 = list;
            }
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(1873621904, new tx1(et5Var, gt5Var, h38Var, e4aVar, str, (List) objT2, !(str == null || xcg.X0(str))), uu5Var), uu5Var, ((i2 >> 12) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(str, h38Var, et5Var, gt5Var, et5Var2, i);
        }
    }

    public static final String j0(ne6 ne6Var, uu5 uu5Var) {
        ne6Var.getClass();
        uu5Var.i0(-1702178694);
        Integer num = ne6Var.m;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = ne6Var.n;
            if (num2 != null) {
                String strX = lt4.x(iIntValue, num2.intValue());
                uu5Var.r(false);
                return strX;
            }
        }
        uu5Var.r(false);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v51 */
    public static final void k(n58 n58Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        Integer num;
        ja3 ja3Var;
        n58 n58Var2;
        boolean z;
        String strE0;
        Object obj;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        n58Var.getClass();
        int i2 = n58Var.a;
        int i3 = n58Var.b;
        et5Var.getClass();
        uu5Var2.k0(-1328878677);
        int i4 = i | (uu5Var2.g(n58Var) ? 4 : 2);
        byte b2 = 1;
        if (uu5Var2.Y(i4 & 1, (i4 & 147) != 146)) {
            boolean zF = g06.f(uu5Var2);
            zk4 zk4Var = p6h.g;
            long j = ((hc2) uu5Var2.k(zk4Var)).i;
            boolean z3 = i3 > 0 && i2 == i3;
            ja3 ja3Var2 = null;
            b30 b30VarD0 = zF ? ayc.d0() : ayc.o0(600, 0, null, 6);
            zz zzVarA = lsf.a(z3 ? -58617778080317440L : j, b30VarD0, "fillStart", uu5Var2, 384, 8);
            zz zzVarA2 = lsf.a(z3 ? -37470608950296576L : rn3.G(j, -4294967296L, 0.38f), b30VarD0, "fillEnd", uu5Var, 384, 8);
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = tl8.B(Boolean.valueOf(zF));
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj2) {
                objT2 = new va2(e4aVar, ja3Var2, b2);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            zz zzVarB = b00.b((!((Boolean) e4aVar.getValue()).booleanValue() || i3 == 0) ? 0.0f : i2 / i3, zF ? ayc.d0() : ayc.e0(0.9f, 200.0f, null, 4), "fill", null, uu5Var, 3072, 20);
            float fT = zsk.t(((Number) zzVarB.getValue()).floatValue(), 0.0f, 1.0f);
            int iU = ((Boolean) e4aVar.getValue()).booleanValue() ? zsk.u((int) Math.rint(i3 * fT), 0, i3) : 0;
            int iU2 = zsk.u((int) (fT * 100.0f), 0, i3 == 0 ? 0 : (i2 * 100) / i3);
            Object objT3 = uu5Var.T();
            if (objT3 == obj2) {
                objT3 = bf3.a(1.0f);
                uu5Var.t0(objT3);
            }
            yz yzVar = (yz) objT3;
            Integer numValueOf = Integer.valueOf(i2);
            Integer numValueOf2 = Integer.valueOf(i3);
            boolean zH = uu5Var.h(zF) | ((i4 & 14) == 4) | uu5Var.i(yzVar);
            Object objT4 = uu5Var.T();
            if (zH || objT4 == obj2) {
                num = numValueOf;
                ja3Var = null;
                lb1 lb1Var = new lb1(zF, (Object) n58Var, (Object) yzVar, ja3Var, (byte) 5);
                n58Var2 = n58Var;
                uu5Var.t0(lb1Var);
                objT4 = lb1Var;
            } else {
                ja3Var = null;
                num = numValueOf;
                n58Var2 = n58Var;
            }
            jn4.i(num, numValueOf2, (ut5) objT4, uu5Var);
            if (z3) {
                uu5Var.i0(-1909401496);
                strE0 = ual.e0(R.string.list_progress_complete, new Object[]{Integer.valueOf(i3)}, uu5Var);
                z = false;
                uu5Var.r(false);
            } else {
                z = false;
                uu5Var.i0(-1909316339);
                strE0 = ual.e0(R.string.list_progress_summary, new Object[]{Integer.valueOf(iU), Integer.valueOf(i3), Integer.valueOf(iU2)}, uu5Var);
                uu5Var.r(false);
            }
            String str = strE0;
            Integer num2 = n58Var2.c;
            ?? r0 = num2;
            if (num2 == null || z3) {
                r0 = ja3Var;
            }
            if (r0 == 0) {
                uu5Var.i0(-1909147731);
                uu5Var.r(z);
                obj = ja3Var;
            } else {
                uu5Var.i0(-1909147730);
                String strE1 = ual.e0(n58Var2.d ? R.string.list_progress_time_left_movies : R.string.list_progress_time_left, new Object[]{nxb.b(r0.intValue(), true)}, uu5Var);
                uu5Var.r(false);
                obj = strE1;
            }
            zk4 zk4Var2 = sl8.a;
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(zk4Var2)).b.n, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151);
            sr9 sr9VarH0 = leg.H0(ayc.q(dtk.g(ttf.f(sr9Var, 1.0f), khd.b(10.0f)), false, ual.d0(R.string.smart_list_filter_title, uu5Var), null, et5Var, 13), 0.0f, 8.0f, 1);
            Object objT5 = uu5Var.T();
            if (objT5 == obj2) {
                objT5 = new rw7((byte) 18);
                uu5Var.t0(objT5);
            }
            sr9 sr9VarB = a8e.b(sr9VarH0, true, (gt5) objT5);
            bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
            u03.d.getClass();
            uu5Var.m0();
            boolean z4 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf3 = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf3);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 6.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarW = v76.w(dtk.g(sr9VarH, jhdVar), wl2.c(0.1f, ((pl8) uu5Var.k(zk4Var2)).a.q), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW);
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
            sr9 sr9VarG = dtk.g(ttf.f(ttf.c(pr9Var, 1.0f), zsk.t(((Number) zzVarB.getValue()).floatValue(), 0.0f, 1.0f)), jhdVar);
            wl2 wl2Var = (wl2) zzVarA.getValue();
            long j2 = wl2Var.a;
            wl2 wl2Var2 = (wl2) zzVarA2.getValue();
            long j3 = wl2Var2.a;
            sr9 sr9VarV = v76.v(sr9VarG, new fv7(bn1.O(wl2Var, wl2Var2), null, 0L, 9187343239835811840L), null, 6);
            boolean zI = uu5Var.i(yzVar);
            Object objT6 = uu5Var.T();
            if (zI || objT6 == obj2) {
                objT6 = new gb0(yzVar, (byte) 8);
                uu5Var.t0(objT6);
            }
            tn1.a(0, uu5Var, bv3.t(sr9VarV, (gt5) objT6));
            uu5Var.r(true);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.D, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            ul8.e(z3, null, zF ? qr4.f(ayc.d0(), 0.0f, 2) : qr4.h(ayc.e0(0.5f, 1500.0f, null, 4), 0.0f, 6).a(qr4.f(null, 0.0f, 3)), null, null, f81.H, uu5Var, 1572870, 26);
            r4h.b(str, null, ((hc2) uu5Var.k(zk4Var)).g, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            if (obj != null) {
                uu5Var2.i0(-2130272951);
                r4h.b(obj, null, ((hc2) uu5Var2.k(zk4Var)).g, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                z2 = false;
            } else {
                z2 = false;
                uu5Var2.i0(-2130203759);
            }
            uu5Var2.r(z2);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(n58Var, et5Var, sr9Var, false, i, (byte) 26);
        }
    }

    public static final String k0(ne6 ne6Var, uu5 uu5Var) {
        ne6Var.getClass();
        String strJ0 = j0(ne6Var, uu5Var);
        String str = ne6Var.g;
        if (str == null || xcg.X0(str)) {
            str = null;
        }
        if (strJ0 == null || str == null) {
            uu5Var.i0(-202834429);
            uu5Var.r(false);
            return strJ0 == null ? str : strJ0;
        }
        uu5Var.i0(-202923709);
        String strE0 = ual.e0(R.string.episode_code_with_title, new Object[]{strJ0, str}, uu5Var);
        uu5Var.r(false);
        return strE0;
    }

    public static final void l(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(1231079170);
        if (uu5Var.Y(i & 1, i != 0)) {
            uu5Var2 = uu5Var;
            h9g.g(null, null, null, d77.T, uu5Var2, 24576, 15);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dp7(i, (byte) 14);
        }
    }

    public static final ArrayList l0(List list, zd9 zd9Var) {
        ArrayList arrayList;
        list.getClass();
        zd9Var.getClass();
        int iOrdinal = zd9Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(wu3.a((wu3) it.next(), 11));
                }
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(wu3.a((wu3) it2.next(), 21));
                }
            }
            list = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            wu3 wu3Var = (wu3) obj;
            if (wu3Var.c() > 0 || wu3Var.b() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final void m(ej9 ej9Var, et5 et5Var, li9 li9Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        ej9Var.getClass();
        et5Var.getClass();
        li9Var.getClass();
        uu5Var.k0(223571818);
        int i2 = (uu5Var.g(ej9Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.g(li9Var) ? 256 : 128) | 3072;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            w8g.a(null, ul8.N(-1624504133, new yi9(ej9Var, pr9Var, li9Var, et5Var), uu5Var), uu5Var, 48, 1);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yi9(ej9Var, et5Var, li9Var, sr9Var2, i);
        }
    }

    public static final boolean m0(lk5 lk5Var, sm4 sm4Var) {
        int iOrdinal = lk5Var.y1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                lk5 lk5VarP = gq4.P(lk5Var);
                if (lk5VarP != null) {
                    return m0(lk5VarP, sm4Var) || o0(lk5Var, lk5VarP, 1, sm4Var);
                }
                ds.r("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return lk5Var.v1().a ? ((Boolean) sm4Var.j(lk5Var)).booleanValue() : B0(lk5Var, sm4Var);
                }
                qp3.c();
                return false;
            }
        }
        return B0(lk5Var, sm4Var);
    }

    public static final void n(int i, uu5 uu5Var) {
        uu5Var.k0(1210784824);
        if (uu5Var.Y(i & 1, i != 0)) {
            String strD0 = ual.d0(R.string.memories_footer, uu5Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), 0.0f, 20.0f, 0.0f, 0.0f, 13), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 130040);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new dp7(i, (byte) 13);
        }
    }

    public static jm9 n0(jm9 jm9Var, eh7 eh7Var, t5h t5hVar, w04 w04Var, fn5 fn5Var, pd8 pd8Var) {
        return (jm9Var != null && eh7Var == jm9Var.a && qgl.h0(t5hVar, eh7Var).equals(jm9Var.b) && w04Var.b() == jm9Var.c.q && fn5Var == jm9Var.d && e77.i(pd8Var, jm9Var.e)) ? jm9Var : new jm9(eh7Var, qgl.h0(t5hVar, eh7Var), new z04(w04Var.b(), w04Var.r0()), fn5Var, pd8Var);
    }

    public static final void o(ea6 ea6Var, do7 do7Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5Var.k0(-567134787);
        int i2 = i | (uu5Var.g(ea6Var) ? 4 : 2) | (uu5Var.g(do7Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = (i2 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = gzf.a(new i52(do7Var, (byte) 9));
                uu5Var.t0(objT);
            }
            zz zzVarB = b00.b(((Boolean) ((d5g) objT).getValue()).booleanValue() ? 1.0f : 0.0f, ayc.o0(300, 0, null, 6), "memoriesBand", null, uu5Var, 3072, 20);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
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
            if (((Number) zzVarB.getValue()).floatValue() > 0.0f) {
                uu5Var.i0(-601641666);
                c44.b(ea6Var, ((Number) zzVarB.getValue()).floatValue(), uu5Var, 6 | ((i2 << 3) & 112));
            } else {
                uu5Var.i0(-1470996513);
            }
            uu5Var.r(false);
            m26.h(ea6Var, false, ul8.N(-1493630462, new kj4(et5Var, do7Var), uu5Var), uu5Var, (i2 & 14) | 384, 2);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 9, i, (Object) ea6Var, (Object) do7Var, (Object) et5Var, (Object) sr9Var);
        }
    }

    public static final boolean o0(final lk5 lk5Var, final lk5 lk5Var2, final int i, final sm4 sm4Var) {
        if (F0(lk5Var, lk5Var2, i, sm4Var)) {
            return true;
        }
        final lk5 lk5VarG = ((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).g();
        Boolean bool = (Boolean) rpe.d0(lk5Var, i, new gt5() { // from class: ipa
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                mg1 mg1Var = (mg1) obj;
                lk5 lk5Var3 = lk5Var;
                if (lk5VarG != ((uj5) ((gt) rn3.T(lk5Var3)).getFocusOwner()).g()) {
                    return Boolean.TRUE;
                }
                boolean zF0 = xg7.F0(lk5Var3, lk5Var2, i, sm4Var);
                Boolean boolValueOf = Boolean.valueOf(zF0);
                if (zF0 || !mg1Var.a()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final void p(et5 et5Var, ut5 ut5Var, ut5 ut5Var2, wt5 wt5Var, fj9 fj9Var, uu5 uu5Var, int i) {
        fj9 fj9Var2;
        fj9 fj9Var3;
        int i2;
        fj9 fj9Var4;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        ut5Var.getClass();
        ut5Var2.getClass();
        wt5Var.getClass();
        uu5Var2.k0(548319238);
        int i3 = i | (uu5Var2.i(et5Var) ? 4 : 2) | (uu5Var2.i(ut5Var) ? 32 : 16) | (uu5Var2.i(ut5Var2) ? 256 : 128) | (uu5Var2.i(wt5Var) ? 2048 : 1024) | 8192;
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                pzi pziVarR = d26.R(r1d.a(fj9.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var);
                uu5Var2 = uu5Var;
                fj9Var3 = (fj9) pziVarR;
                i2 = i3 & (-57345);
            } else {
                uu5Var2.b0();
                i2 = i3 & (-57345);
                fj9Var3 = fj9Var;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(fj9Var3.d, uu5Var2);
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new li9(et5Var, ut5Var, ut5Var2, wt5Var);
                uu5Var2.t0(objT);
            }
            li9 li9Var = (li9) objT;
            ej9 ej9Var = (ej9) e4aVarB.getValue();
            boolean zI = uu5Var2.i(fj9Var3);
            Object objT2 = uu5Var2.T();
            if (zI || objT2 == jy1Var) {
                fj9Var4 = fj9Var3;
                objT2 = new ut7(0, fj9Var4, fj9.class, "retry", "retry()V", 0, (byte) 4);
                uu5Var2.t0(objT2);
            } else {
                fj9Var4 = fj9Var3;
            }
            m(ej9Var, (et5) ((fu5) objT2), li9Var, null, uu5Var2, 0);
            fj9Var2 = fj9Var4;
        } else {
            uu5Var.b0();
            fj9Var2 = fj9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(et5Var, ut5Var, ut5Var2, wt5Var, (Object) fj9Var2, i, (byte) 21);
        }
    }

    public static final ArrayList p0(w67 w67Var) {
        w67Var.getClass();
        ci7 ci7VarK0 = ((og8) w67Var).K0();
        boolean zU0 = u0(ci7VarK0);
        g4a g4aVar = (g4a) ci7VarK0.p();
        h4a h4aVar = g4aVar.q;
        ArrayList arrayList = new ArrayList(h4aVar.u);
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var = (ci7) g4aVar.get(i2);
            arrayList.add(zU0 ? ci7Var.m() : ci7Var.n());
        }
        return arrayList;
    }

    public static final void q(kj9 kj9Var, ej9 ej9Var, li9 li9Var, uu5 uu5Var, int i) {
        uu5Var.k0(-247823071);
        int i2 = (uu5Var.g(kj9Var) ? 4 : 2) | i | (uu5Var.g(ej9Var) ? 32 : 16) | (uu5Var.g(li9Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            h9g.g(null, null, null, ul8.N(-923520510, new vh((Object) kj9Var, (Object) ej9Var, (Object) li9Var, uu5Var.k(rh9.a), (byte) 21), uu5Var), uu5Var, 24576, 15);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xi9(kj9Var, ej9Var, li9Var, i);
        }
    }

    public static final qg8 q0(qg8 qg8Var) {
        ci7 ci7VarV = qg8Var.M.M;
        while (true) {
            ci7 ci7VarV2 = ci7VarV.v();
            if ((ci7VarV2 != null ? ci7VarV2.A : null) == null) {
                qg8 qg8VarO1 = ((gca) ci7VarV.Y.e).o1();
                qg8VarO1.getClass();
                return qg8VarO1;
            }
            ci7 ci7VarV3 = ci7VarV.v();
            ci7 ci7Var = ci7VarV3 != null ? ci7VarV3.A : null;
            ci7Var.getClass();
            if (ci7Var.z) {
                ci7VarV = ci7VarV.v();
                ci7VarV.getClass();
            } else {
                ci7 ci7VarV4 = ci7VarV.v();
                ci7VarV4.getClass();
                ci7VarV = ci7VarV4.A;
                ci7VarV.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:105:0x0322  */
    /* JADX WARN: Code duplicated, block: B:107:0x032e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0387  */
    /* JADX WARN: Code duplicated, block: B:111:0x0391  */
    /* JADX WARN: Code duplicated, block: B:113:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x0135  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:70:0x015c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0179  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:84:0x01de  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:88:0x0211  */
    /* JADX WARN: Code duplicated, block: B:89:0x0215  */
    /* JADX WARN: Code duplicated, block: B:92:0x023b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0244  */
    /* JADX WARN: Code duplicated, block: B:98:0x0267  */
    /* JADX WARN: Code duplicated, block: B:99:0x026b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(final String str, final String str2, final String str3, final String str4, final et5 et5Var, cz2 cz2Var, final cz2 cz2Var2, uu5 uu5Var, final int i, final int i2) {
        cz2 cz2Var3;
        int i3;
        boolean z;
        final cz2 cz2Var4;
        uu5 uu5Var2;
        f0d f0dVarW;
        cn2 cn2Var;
        int i4;
        t5h t5hVar;
        Object objT;
        Object obj;
        Object objH;
        c3a c3aVar;
        et5 et5VarA;
        pr9 pr9Var;
        boolean z2;
        et5 et5Var2;
        e00 e00Var;
        float f;
        boolean zG;
        Object obj2;
        et5 et5Var3;
        int i5;
        e00 e00Var2;
        sr9 sr9Var;
        int i6;
        Object obj3;
        float f2;
        boolean z3;
        int i7;
        uu5 uu5Var3;
        t5h t5hVar2;
        boolean z4;
        uu5 uu5Var4;
        boolean z5;
        uu5 uu5Var5;
        cz2 cz2Var5;
        uu5 uu5Var6 = uu5Var;
        str.getClass();
        uu5Var6.k0(-328165423);
        int i8 = (uu5Var6.g(str) ? 4 : 2) | i | (uu5Var6.g(str2) ? 32 : 16);
        if ((i & 384) == 0) {
            i8 |= uu5Var6.g(str3) ? 256 : 128;
        }
        int i9 = i8 | (uu5Var6.g(str4) ? 2048 : 1024) | (uu5Var6.i(et5Var) ? 16384 : 8192);
        int i10 = i2 & 32;
        if (i10 == 0) {
            if ((196608 & i) == 0) {
                cz2Var3 = cz2Var;
                i9 |= uu5Var6.i(cz2Var3) ? 131072 : 65536;
            }
            i3 = i9;
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var6.Y(i3 & 1, z)) {
                if (i10 != 0) {
                    cz2Var3 = null;
                }
                egc egcVar = sl8.a;
                cn2Var = ((pl8) uu5Var6.k(egcVar)).a;
                if (h9g.n(uu5Var6)) {
                    i4 = Integer.MAX_VALUE;
                } else {
                    i4 = 1;
                }
                t5hVar = ((pl8) uu5Var6.k(egcVar)).b.l;
                objT = uu5Var6.T();
                obj = a13.a;
                objH = objT;
                if (objT == obj) {
                    objH = tb2.h(uu5Var6);
                }
                c3aVar = (c3a) objH;
                et5VarA = ki9.a(c3aVar, uu5Var6);
                pr9Var = pr9.q;
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                qg1 qg1Var = xe8.E;
                xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var6, 48);
                int iHashCode = Long.hashCode(uu5Var6.U);
                scb scbVarM = uu5Var6.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var6, sr9VarF);
                u03.d.getClass();
                uu5Var6.m0();
                z2 = uu5Var6.T;
                et5Var2 = ci7.l0;
                if (z2) {
                    uu5Var6.l(et5Var2);
                } else {
                    uu5Var6.w0();
                }
                e00 e00Var3 = akd.y;
                tl8.P(e00Var3, uu5Var6, xhdVarA);
                e00 e00Var4 = akd.x;
                tl8.P(e00Var4, uu5Var6, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00Var = akd.z;
                tl8.P(e00Var, uu5Var6, numValueOf);
                tl8.K(uu5Var6);
                e00 e00Var5 = akd.w;
                tl8.P(e00Var5, uu5Var6, sr9VarF0);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f = Float.MAX_VALUE;
                } else {
                    f = 1.0f;
                }
                xj7 xj7Var = new xj7(f, true);
                zG = uu5Var6.g(et5VarA);
                Object objT2 = uu5Var6.T();
                obj2 = objT2;
                if (zG || objT2 == obj) {
                    Object qfVar = new qf(et5VarA, (byte) 26);
                    uu5Var6.t0(qfVar);
                    obj2 = qfVar;
                }
                sr9 sr9VarZ = ick.Z(xj7Var, (gt5) obj2);
                if (et5Var == null) {
                    uu5Var6.i0(991650690);
                    uu5Var6.r(false);
                    i5 = 0;
                    e00Var2 = e00Var;
                    et5Var3 = et5Var2;
                    sr9Var = null;
                } else {
                    uu5Var6.i0(991650691);
                    et5Var3 = et5Var2;
                    i5 = 0;
                    e00Var2 = e00Var;
                    sr9 sr9VarP = ayc.p(pr9Var, c3aVar, (tz6) uu5Var6.k(pz6.a), false, null, null, et5Var, 28);
                    uu5Var6.r(false);
                    sr9Var = sr9VarP;
                }
                if (sr9Var == null) {
                    sr9Var = pr9Var;
                }
                sr9 sr9VarK = sr9VarZ.K(sr9Var);
                if ((i3 & 7168) == 2048) {
                    i6 = 1;
                } else {
                    i6 = i5;
                }
                Object objT3 = uu5Var6.T();
                obj3 = objT3;
                if (i6 == 0 || objT3 == obj) {
                    Object bf6Var = new bf6(str4, (byte) 29);
                    uu5Var6.t0(bf6Var);
                    obj3 = bf6Var;
                }
                sr9 sr9VarA = a8e.a(sr9VarK, (gt5) obj3);
                if (cz2Var3 == 0) {
                    f2 = 16.0f;
                } else {
                    f2 = 0.0f;
                }
                sr9 sr9VarI0 = leg.I0(16.0f, 6.0f, f2, 6.0f, sr9VarA);
                xhd xhdVarA2 = uhd.a(new ee0(12.0f, true, new ds()), qg1Var, uu5Var6, 48);
                int iHashCode2 = Long.hashCode(uu5Var6.U);
                scb scbVarM2 = uu5Var6.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarI0);
                uu5Var6.m0();
                if (uu5Var6.T) {
                    uu5Var6.l(et5Var3);
                } else {
                    uu5Var6.w0();
                }
                tl8.P(e00Var3, uu5Var6, xhdVarA2);
                tl8.P(e00Var4, uu5Var6, scbVarM2);
                e00 e00Var6 = e00Var2;
                tb2.x(iHashCode2, uu5Var6, e00Var6, uu5Var6);
                tl8.P(e00Var5, uu5Var6, sr9VarF1);
                cz2Var2.p(uu5Var6, 6);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                xj7 xj7Var2 = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var6, i5);
                int iHashCode3 = Long.hashCode(uu5Var6.U);
                scb scbVarM3 = uu5Var6.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var6, xj7Var2);
                uu5Var6.m0();
                if (uu5Var6.T) {
                    uu5Var6.l(et5Var3);
                } else {
                    uu5Var6.w0();
                }
                tl8.P(e00Var3, uu5Var6, bo2VarA);
                tl8.P(e00Var4, uu5Var6, scbVarM3);
                tb2.x(iHashCode3, uu5Var6, e00Var6, uu5Var6);
                tl8.P(e00Var5, uu5Var6, sr9VarF2);
                z3 = i5;
                i7 = i4;
                r4h.b(str, null, cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, i7, 0, null, t5h.a(((pl8) uu5Var6.k(egcVar)).b.k, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var, i3 & 14, 384, 110586);
                uu5Var3 = uu5Var;
                if (str2 == null) {
                    uu5Var3.i0(1300897377);
                    uu5Var3.r(z3);
                    z4 = z3 ? 1 : 0;
                    t5hVar2 = t5hVar;
                    uu5Var4 = uu5Var3;
                } else {
                    uu5Var3.i0(1300897378);
                    r4h.b(str2, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, i7, 0, null, r23, uu5Var, 0, 384, 110586);
                    t5hVar2 = r23;
                    uu5 uu5Var7 = uu5Var;
                    z4 = false;
                    uu5Var7.r(false);
                    uu5Var4 = uu5Var7;
                }
                if (str3 == null) {
                    uu5Var4.i0(1301223838);
                    uu5Var4.r(z4);
                    z5 = z4;
                    uu5Var5 = uu5Var4;
                } else {
                    uu5Var4.i0(1301223839);
                    r4h.b(str3, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, i7, 0, null, t5h.a(t5hVar2, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 384, 110586);
                    uu5 uu5Var8 = uu5Var;
                    z5 = false;
                    uu5Var8.r(false);
                    uu5Var5 = uu5Var8;
                }
                uu5Var5.r(true);
                uu5Var5.r(true);
                cz2Var5 = cz2Var3;
                if (cz2Var5 == null) {
                    uu5Var5.i0(993380676);
                    uu5Var5.r(z5);
                } else {
                    uu5Var5.i0(-937786787);
                    fk2.t((i3 >> 15) & 14, cz2Var5, uu5Var5, z5);
                }
                uu5Var5.r(true);
                cz2Var4 = cz2Var5;
                uu5Var2 = uu5Var5;
            } else {
                uu5Var6.b0();
                cz2Var4 = cz2Var3;
                uu5Var2 = uu5Var6;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: aj9
                    @Override // defpackage.ut5
                    public final Object p(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        xg7.r(str, str2, str3, str4, et5Var, cz2Var4, cz2Var2, (uu5) obj4, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i9 |= 196608;
        cz2Var3 = cz2Var;
        i3 = i9;
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var6.Y(i3 & 1, z)) {
            if (i10 != 0) {
                cz2Var3 = null;
            }
            egc egcVar2 = sl8.a;
            cn2Var = ((pl8) uu5Var6.k(egcVar2)).a;
            if (h9g.n(uu5Var6)) {
                i4 = Integer.MAX_VALUE;
            } else {
                i4 = 1;
            }
            t5hVar = ((pl8) uu5Var6.k(egcVar2)).b.l;
            objT = uu5Var6.T();
            obj = a13.a;
            objH = objT;
            if (objT == obj) {
                objH = tb2.h(uu5Var6);
            }
            c3aVar = (c3a) objH;
            et5VarA = ki9.a(c3aVar, uu5Var6);
            pr9Var = pr9.q;
            sr9 sr9VarF3 = ttf.f(pr9Var, 1.0f);
            qg1 qg1Var2 = xe8.E;
            xhd xhdVarA3 = uhd.a(jn4.a, qg1Var2, uu5Var6, 48);
            int iHashCode4 = Long.hashCode(uu5Var6.U);
            scb scbVarM4 = uu5Var6.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var6, sr9VarF3);
            u03.d.getClass();
            uu5Var6.m0();
            z2 = uu5Var6.T;
            et5Var2 = ci7.l0;
            if (z2) {
                uu5Var6.l(et5Var2);
            } else {
                uu5Var6.w0();
            }
            e00 e00Var7 = akd.y;
            tl8.P(e00Var7, uu5Var6, xhdVarA3);
            e00 e00Var8 = akd.x;
            tl8.P(e00Var8, uu5Var6, scbVarM4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            e00Var = akd.z;
            tl8.P(e00Var, uu5Var6, numValueOf2);
            tl8.K(uu5Var6);
            e00 e00Var9 = akd.w;
            tl8.P(e00Var9, uu5Var6, sr9VarF4);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f = Float.MAX_VALUE;
            } else {
                f = 1.0f;
            }
            xj7 xj7Var3 = new xj7(f, true);
            zG = uu5Var6.g(et5VarA);
            Object objT4 = uu5Var6.T();
            obj2 = objT4;
            if (zG) {
                Object qfVar2 = new qf(et5VarA, (byte) 26);
                uu5Var6.t0(qfVar2);
                obj2 = qfVar2;
            } else {
                Object qfVar3 = new qf(et5VarA, (byte) 26);
                uu5Var6.t0(qfVar3);
                obj2 = qfVar3;
            }
            sr9 sr9VarZ2 = ick.Z(xj7Var3, (gt5) obj2);
            if (et5Var == null) {
                uu5Var6.i0(991650690);
                uu5Var6.r(false);
                i5 = 0;
                e00Var2 = e00Var;
                et5Var3 = et5Var2;
                sr9Var = null;
            } else {
                uu5Var6.i0(991650691);
                et5Var3 = et5Var2;
                i5 = 0;
                e00Var2 = e00Var;
                sr9 sr9VarP2 = ayc.p(pr9Var, c3aVar, (tz6) uu5Var6.k(pz6.a), false, null, null, et5Var, 28);
                uu5Var6.r(false);
                sr9Var = sr9VarP2;
            }
            if (sr9Var == null) {
                sr9Var = pr9Var;
            }
            sr9 sr9VarK2 = sr9VarZ2.K(sr9Var);
            if ((i3 & 7168) == 2048) {
                i6 = 1;
            } else {
                i6 = i5;
            }
            Object objT5 = uu5Var6.T();
            obj3 = objT5;
            if (i6 == 0) {
                Object bf6Var2 = new bf6(str4, (byte) 29);
                uu5Var6.t0(bf6Var2);
                obj3 = bf6Var2;
            } else {
                Object bf6Var3 = new bf6(str4, (byte) 29);
                uu5Var6.t0(bf6Var3);
                obj3 = bf6Var3;
            }
            sr9 sr9VarA2 = a8e.a(sr9VarK2, (gt5) obj3);
            if (cz2Var3 == 0) {
                f2 = 16.0f;
            } else {
                f2 = 0.0f;
            }
            sr9 sr9VarI1 = leg.I0(16.0f, 6.0f, f2, 6.0f, sr9VarA2);
            xhd xhdVarA4 = uhd.a(new ee0(12.0f, true, new ds()), qg1Var2, uu5Var6, 48);
            int iHashCode5 = Long.hashCode(uu5Var6.U);
            scb scbVarM5 = uu5Var6.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var6, sr9VarI1);
            uu5Var6.m0();
            if (uu5Var6.T) {
                uu5Var6.l(et5Var3);
            } else {
                uu5Var6.w0();
            }
            tl8.P(e00Var7, uu5Var6, xhdVarA4);
            tl8.P(e00Var8, uu5Var6, scbVarM5);
            e00 e00Var10 = e00Var2;
            tb2.x(iHashCode5, uu5Var6, e00Var10, uu5Var6);
            tl8.P(e00Var9, uu5Var6, sr9VarF5);
            cz2Var2.p(uu5Var6, 6);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var4 = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var6, i5);
            int iHashCode6 = Long.hashCode(uu5Var6.U);
            scb scbVarM6 = uu5Var6.m();
            sr9 sr9VarF6 = v7h.f0(uu5Var6, xj7Var4);
            uu5Var6.m0();
            if (uu5Var6.T) {
                uu5Var6.l(et5Var3);
            } else {
                uu5Var6.w0();
            }
            tl8.P(e00Var7, uu5Var6, bo2VarA2);
            tl8.P(e00Var8, uu5Var6, scbVarM6);
            tb2.x(iHashCode6, uu5Var6, e00Var10, uu5Var6);
            tl8.P(e00Var9, uu5Var6, sr9VarF6);
            z3 = i5;
            i7 = i4;
            r4h.b(str, null, cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, i7, 0, null, t5h.a(((pl8) uu5Var6.k(egcVar2)).b.k, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var, i3 & 14, 384, 110586);
            uu5Var3 = uu5Var;
            if (str2 == null) {
                uu5Var3.i0(1300897377);
                uu5Var3.r(z3);
                z4 = z3 ? 1 : 0;
                t5hVar2 = t5hVar;
                uu5Var4 = uu5Var3;
            } else {
                uu5Var3.i0(1300897378);
                r4h.b(str2, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, i7, 0, null, r23, uu5Var, 0, 384, 110586);
                t5hVar2 = r23;
                uu5 uu5Var9 = uu5Var;
                z4 = false;
                uu5Var9.r(false);
                uu5Var4 = uu5Var9;
            }
            if (str3 == null) {
                uu5Var4.i0(1301223838);
                uu5Var4.r(z4);
                z5 = z4;
                uu5Var5 = uu5Var4;
            } else {
                uu5Var4.i0(1301223839);
                r4h.b(str3, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, i7, 0, null, t5h.a(t5hVar2, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 384, 110586);
                uu5 uu5Var10 = uu5Var;
                z5 = false;
                uu5Var10.r(false);
                uu5Var5 = uu5Var10;
            }
            uu5Var5.r(true);
            uu5Var5.r(true);
            cz2Var5 = cz2Var3;
            if (cz2Var5 == null) {
                uu5Var5.i0(993380676);
                uu5Var5.r(z5);
            } else {
                uu5Var5.i0(-937786787);
                fk2.t((i3 >> 15) & 14, cz2Var5, uu5Var5, z5);
            }
            uu5Var5.r(true);
            cz2Var4 = cz2Var5;
            uu5Var2 = uu5Var5;
        } else {
            uu5Var6.b0();
            cz2Var4 = cz2Var3;
            uu5Var2 = uu5Var6;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: aj9
                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    xg7.r(str, str2, str3, str4, et5Var, cz2Var4, cz2Var2, (uu5) obj4, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final boolean r0(rvb rvbVar) {
        String str = rvbVar.e;
        return !(str == null || xcg.X0(str));
    }

    public static final void s(int i, int i2, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, sr9 sr9Var, String str) {
        int i3;
        cz2 cz2Var3;
        int i4;
        String str2;
        int i5;
        cz2 cz2Var4;
        String str3;
        boolean z;
        boolean z2;
        uu5Var.k0(-758453457);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
        } else {
            i3 = i | (uu5Var.g(sr9Var) ? 4 : 2);
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i4 = i3 | 48;
            cz2Var3 = cz2Var;
        } else {
            cz2Var3 = cz2Var;
            i4 = i3 | (uu5Var.i(cz2Var3) ? 32 : 16);
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i5 = i4 | 384;
            str2 = str;
        } else {
            str2 = str;
            i5 = i4 | (uu5Var.g(str2) ? 256 : 128);
        }
        if (uu5Var.Y(i5 & 1, (i5 & 1171) != 1170)) {
            sr9 sr9VarT = pr9.q;
            sr9Var = i6 != 0 ? sr9VarT : sr9Var;
            if (i7 != 0) {
                cz2Var3 = null;
            }
            String str4 = i8 == 0 ? str2 : null;
            sr9 sr9VarQ = ttf.q(sr9Var, 112.0f, 63.0f);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z3) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            yn1 yn1Var = yn1.a;
            sr9 sr9VarW = v76.w(b3.h(10.0f, 10.0f, 10.0f, 10.0f, yn1Var.b(sr9VarT)), ((t8g) uu5Var.k(w8g.a)).c, qt.e);
            if (str4 != null) {
                uu5Var.i0(-616842616);
                zk4 zk4Var = ki9.a;
                uu5Var.i0(98189888);
                String strConcat = "develop_".concat(str4);
                Object objT = uu5Var.T();
                Object obj = a13.a;
                if (objT == obj) {
                    objT = new d79((byte) 21);
                    uu5Var.t0(objT);
                }
                yz yzVarB = ki9.b(strConcat, (et5) objT, uu5Var, 384, 2);
                if (yzVarB != null) {
                    boolean zI = uu5Var.i(yzVarB);
                    Object objT2 = uu5Var.T();
                    if (zI || objT2 == obj) {
                        objT2 = new gb0(yzVarB, (byte) 10);
                        uu5Var.t0(objT2);
                    }
                    sr9 sr9VarZ = ick.Z(sr9VarT, (gt5) objT2);
                    boolean zI2 = uu5Var.i(yzVarB);
                    Object objT3 = uu5Var.T();
                    if (zI2 || objT3 == obj) {
                        objT3 = new gb0(yzVarB, (byte) 11);
                        uu5Var.t0(objT3);
                    }
                    sr9VarT = bv3.t(sr9VarZ, (gt5) objT3);
                }
                z = false;
                uu5Var.r(false);
            } else {
                sr9Var = sr9Var;
                z = false;
                uu5Var.i0(-616841827);
            }
            uu5Var.r(z);
            sr9 sr9VarK = sr9VarW.K(sr9VarT);
            wa9 wa9VarC2 = tn1.c(rg1Var, z);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarK);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            cz2Var4 = cz2Var2;
            cz2Var4.g(yn1Var, uu5Var, 54);
            uu5Var.r(true);
            if (cz2Var3 == null) {
                uu5Var.i0(-1942160864);
                z2 = false;
            } else {
                z2 = false;
                uu5Var.i0(-616839679);
                cz2Var3.g(yn1Var, uu5Var, Integer.valueOf(6 | (i5 & 112)));
            }
            uu5Var.r(z2);
            uu5Var.r(true);
            str3 = str4;
        } else {
            cz2Var4 = cz2Var2;
            uu5Var.b0();
            str3 = str2;
        }
        sr9 sr9Var2 = sr9Var;
        cz2 cz2Var5 = cz2Var3;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cj9(i, i2, cz2Var5, cz2Var4, sr9Var2, str3);
        }
    }

    public static final k3b s0(un9 un9Var, String str, uu5 uu5Var) {
        un9Var.getClass();
        str.getClass();
        int iOrdinal = un9Var.ordinal();
        if (iOrdinal == 2) {
            uu5Var.i0(-829691257);
            k3b k3bVar = new k3b(ual.d0(R.string.needs_attention_head_not_found, uu5Var), ual.e0(R.string.needs_attention_sub_not_found, new Object[]{str}, uu5Var));
            uu5Var.r(false);
            return k3bVar;
        }
        if (iOrdinal != 3) {
            uu5Var.i0(-829681667);
            k3b k3bVar2 = new k3b(ual.d0(R.string.needs_attention_head_held, uu5Var), ual.e0(R.string.needs_attention_sub_held, new Object[]{str}, uu5Var));
            uu5Var.r(false);
            return k3bVar2;
        }
        uu5Var.i0(-829686317);
        k3b k3bVar3 = new k3b(ual.e0(R.string.needs_attention_head_unreachable, new Object[]{str}, uu5Var), ual.e0(R.string.needs_attention_sub_unreachable, new Object[]{str}, uu5Var));
        uu5Var.r(false);
        return k3bVar3;
    }

    public static final void t(final nv9 nv9Var, sr9 sr9Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        String str;
        uu5Var.k0(834486069);
        int i2 = (uu5Var.i(nv9Var) ? 4 : 2) | i | 48;
        final byte b2 = 1;
        final byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String str2 = nv9Var.n;
            String strD0 = null;
            if (str2 == null || str2.length() <= 0) {
                str2 = null;
            }
            String str3 = nv9Var.k;
            String str4 = (str3 == null || str3.length() <= 0 || str3.equalsIgnoreCase("released")) ? null : str3;
            sr9Var2 = pr9.q;
            if (str2 == null && str4 == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    ut5Var = new ut5(nv9Var, sr9Var2, i, b3) { // from class: by9
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ nv9 t;
                        public final /* synthetic */ sr9 u;

                        {
                            this.q = b3;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            sr9 sr9Var3 = this.u;
                            nv9 nv9Var2 = this.t;
                            uu5 uu5Var2 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    xg7.t(nv9Var2, sr9Var3, uu5Var2, nal.K(1));
                                    break;
                                default:
                                    xg7.t(nv9Var2, sr9Var3, uu5Var2, nal.K(1));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
            } else {
                sr9 sr9VarR = zr4.R(uu5Var, sr9Var2);
                xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var, 54);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarR);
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
                if (str2 == null) {
                    uu5Var.i0(2086887664);
                } else {
                    uu5Var.i0(2086887665);
                    sy1.o(str2, null, null, uu5Var, 0, 6);
                }
                uu5Var.r(false);
                if (str4 == null) {
                    uu5Var.i0(2086942968);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(2086942969);
                    Integer numK = bf3.K(str4);
                    if (numK == null) {
                        uu5Var.i0(-911967065);
                    } else {
                        uu5Var.i0(-911967064);
                        strD0 = ual.d0(numK.intValue(), uu5Var);
                    }
                    uu5Var.r(false);
                    if (strD0 != null) {
                        str = strD0;
                    } else if (str4.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        String strValueOf = String.valueOf(str4.charAt(0));
                        strValueOf.getClass();
                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        sb.append((Object) upperCase);
                        sb.append(str4.substring(1));
                        strD0 = sb.toString();
                        str = strD0;
                    } else {
                        str = str4;
                    }
                    sy1.o(str, null, new wl2(bf3.J(str4)), uu5Var, 0, 2);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            ut5Var = new ut5(nv9Var, sr9Var2, i, b2) { // from class: by9
                public final /* synthetic */ byte q;
                public final /* synthetic */ nv9 t;
                public final /* synthetic */ sr9 u;

                {
                    this.q = b2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    sr9 sr9Var3 = this.u;
                    nv9 nv9Var2 = this.t;
                    uu5 uu5Var2 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            xg7.t(nv9Var2, sr9Var3, uu5Var2, nal.K(1));
                            break;
                        default:
                            xg7.t(nv9Var2, sr9Var3, uu5Var2, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final String t0(pxa pxaVar) {
        pxaVar.getClass();
        dub dubVar = pxaVar.B0;
        int iOrdinal = i0(pxaVar).ordinal();
        if (iOrdinal == 0) {
            tdb tdbVar = pxaVar.C0;
            if (dubVar.c == qub.q || !pxaVar.b) {
                mv0 mv0VarE0 = E0(pxaVar);
                if (mv0VarE0 != null) {
                    return gub.b(tdbVar, mv0VarE0);
                }
                String strC = pxaVar.c();
                if (strC != null) {
                    return strC;
                }
                mv0 mv0VarA0 = a0(pxaVar);
                if (mv0VarA0 != null) {
                    return gub.b(tdbVar, mv0VarA0);
                }
            }
        } else {
            if (iOrdinal == 1) {
                return cz1.n0(dubVar.b);
            }
            if (iOrdinal == 2) {
                return pxaVar.c();
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    qp3.c();
                    return null;
                }
                String str = dubVar.b;
                if (str != null) {
                    return ck7.I(str);
                }
            }
        }
        return null;
    }

    public static final void u(lke lkeVar, fz1 fz1Var, jke jkeVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        nz1 nz1Var = lkeVar.b;
        jkeVar.getClass();
        String str = jkeVar.a;
        uu5Var.k0(-1139235686);
        int i2 = i | (uu5Var.g(lkeVar) ? 4 : 2) | (uu5Var.g(fz1Var) ? 32 : 16) | (uu5Var.g(jkeVar) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            d17 d17VarW = dq4.w(nz1Var);
            vub vubVarP = fke.p(lkeVar, fz1Var);
            int i3 = vubVarP.a;
            kn5 kn5Var = cki.a;
            long j = lkeVar.C << 32;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), g9h.n(nz1Var), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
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
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            int i4 = i2 & 14;
            int i5 = i2 & 112;
            fke.f(lkeVar, fz1Var, vubVarP, 0L, uu5Var, i2 & 126, 8);
            sr9 sr9VarH = ttf.h(ttf.f(leg.H0(tl8.G(pr9Var, 0.0f, i3, 1), 72.0f, 0.0f, 2), 1.0f), vubVarP.b - i3);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            ce0 ce0Var = jn4.a;
            qg1 qg1Var = xe8.D;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA2 = zn2.a(new ee0(12.0f, true, new ds()), pg1Var, uu5Var, 6);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            g9h.k(lkeVar, fz1Var, d17VarW, null, false, null, uu5Var, i4 | 3072 | i5, 48);
            z30 z30Var = new z30();
            z30Var.d(str);
            z30Var.q.append(' ');
            int i6 = z30Var.i(new f2g(j, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65534));
            try {
                z30Var.d(jkeVar.b);
                z30Var.g(i6);
                leg.H(z30Var.j(), leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), fke.o(new t5h(d17VarW.a, 0L, null, null, kn5Var, fke.r(str, -0.03d), 0L, 0, 0, 0L, null, null, 0, 16777054), 96.0f, 103.68001f, po5.A), null, 0, false, 1, 0, null, new io0(qt.M(60.0f, 4294967296L), qt.M(96.0f, 4294967296L), qt.D(4)), uu5Var, 1572912, 0, 952);
                leg.I(jkeVar.c, null, fke.o(new t5h(d17VarW.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y), null, 0, false, 2, 0, null, uu5Var, 1572864, 954);
                uu5 uu5Var3 = uu5Var;
                uu5Var3.r(true);
                cz2 cz2VarO = g9h.o(lkeVar);
                if (cz2VarO == null) {
                    uu5Var3.i0(-624818396);
                    uu5Var3.r(false);
                } else {
                    b3.r(24.0f, -624818395, uu5Var3, uu5Var3, pr9Var);
                    fk2.t(0, cz2VarO, uu5Var3, false);
                }
                uu5Var3.r(true);
                ayc.k(uu5Var3, ttf.h(pr9Var, 48.0f));
                xhd xhdVarA2 = uhd.a(new ee0(12.0f, true, new ds()), qg1Var, uu5Var3, 6);
                int iHashCode5 = Long.hashCode(uu5Var3.U);
                scb scbVarM5 = uu5Var3.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var3, pr9Var);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, xhdVarA2);
                tl8.P(e00Var2, uu5Var3, scbVarM5);
                tb2.x(iHashCode5, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF4);
                uu5Var3.i0(-1848694722);
                for (String str2 : jkeVar.d) {
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    uu5 uu5Var4 = uu5Var3;
                    leg.I(str2, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), fke.o(new t5h(d17VarW.b, 0L, null, null, kn5Var, 0L, 0L, 3, 0, 0L, null, null, 0, 16744414), 32.0f, 40.0f, po5.A), null, 0, false, 1, 0, null, uu5Var4, 1572864, 952);
                    uu5Var3 = uu5Var4;
                }
                uu5 uu5Var5 = uu5Var3;
                uu5Var5.r(false);
                uu5Var5.r(true);
                ayc.k(uu5Var5, ttf.h(pr9Var, 12.0f));
                d(jkeVar, fz1Var, nz1Var, j, d17VarW, ttf.f(new xj7(1.0f, true), 1.0f), uu5Var5, ((i2 >> 6) & 14) | i5);
                uu5Var5.r(true);
                fke.d(lkeVar, vubVarP.c, d17VarW.b, null, uu5Var5, i4, 8);
                uu5Var2 = uu5Var5;
                uu5Var2.r(true);
            } catch (Throwable th) {
                z30Var.g(i6);
                throw th;
            }
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) lkeVar, (Object) fz1Var, (Object) jkeVar, i, (byte) 4);
        }
    }

    public static final boolean u0(ci7 ci7Var) {
        int iOrdinal = ci7Var.Z.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            qp3.c();
                            return false;
                        }
                        ci7 ci7VarV = ci7Var.v();
                        if (ci7VarV != null) {
                            return u0(ci7VarV);
                        }
                        ds.i("no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final void v(v2 v2Var, boolean z, gt5 gt5Var, gt5 gt5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(-1261047476);
        int i2 = (uu5Var.i(v2Var) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(gt5Var2) ? 2048 : 1024);
        if (!uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.b0();
        } else {
            if (!z && v2Var.isEmpty()) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ez9(v2Var, z, gt5Var, gt5Var2, i, (byte) 0);
                    return;
                }
                return;
            }
            jz1.e("more_like_this", ual.d0(R.string.more_like_this, uu5Var), null, Integer.valueOf(v2Var.b()), null, ul8.N(1211031081, new vy9(z, v2Var, gt5Var, gt5Var2, (byte) 1), uu5Var), uu5Var, 196614, 20);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ez9(v2Var, z, gt5Var, gt5Var2, i, (byte) 1);
        }
    }

    public static final boolean v0(yk0 yk0Var, qfg qfgVar) {
        yk0Var.getClass();
        return (qfgVar instanceof mfg) && yk0Var.q == null && !yk0Var.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2, types: [uu5] */
    /* JADX WARN: Type inference failed for: r11v6, types: [uu5] */
    /* JADX WARN: Type inference failed for: r11v7, types: [uu5] */
    /* JADX WARN: Type inference failed for: r11v8, types: [uu5] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v12, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v4, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v5, types: [uu5] */
    /* JADX WARN: Type inference failed for: r6v8, types: [uu5] */
    public static final void w(final nv9 nv9Var, final wv0 wv0Var, final Integer num, final boolean z, final boolean z2, final String str, final boolean z3, final boolean z4, final int i, final boolean z5, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final v2 v2Var, final boolean z14, final String str2, gt5 gt5Var, uu5 uu5Var, final int i2, final int i3, final int i4) {
        int i5;
        gt5 gt5Var2;
        ?? r11;
        uu5 uu5Var2;
        wv0 wv0Var2;
        jy1 jy1Var;
        ?? r0;
        ?? r6;
        ?? r7;
        wv0 wv0Var3;
        boolean z15;
        ?? r12;
        byte b2;
        boolean z16;
        et5 et5Var;
        uu5Var.k0(-49529287);
        int i6 = i2 | (uu5Var.i(nv9Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i6 |= uu5Var.e(wv0Var.ordinal()) ? 32 : 16;
        }
        int i7 = i6 | (uu5Var.g(num) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i7 |= uu5Var.h(z2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i7 |= uu5Var.g(str) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i7 |= uu5Var.h(z3) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i7 |= uu5Var.h(z4) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i7 |= uu5Var.e(i) ? 67108864 : 33554432;
        }
        int i8 = i7 | (uu5Var.h(z5) ? 536870912 : 268435456);
        int i9 = i3 | (uu5Var.h(z6) ? 4 : 2) | (uu5Var.h(z7) ? 32 : 16);
        if ((i3 & 384) == 0) {
            i9 |= uu5Var.h(z8) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i9 |= uu5Var.h(z9) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i9 |= uu5Var.h(z10) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i9 |= uu5Var.h(z11) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i9 |= uu5Var.h(z12) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i9 |= uu5Var.h(z13) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i9 |= uu5Var.i(v2Var) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i9 |= uu5Var.h(z14) ? 536870912 : 268435456;
        }
        int i10 = i9;
        if ((i4 & 6) == 0) {
            i5 = i4 | (uu5Var.g(str2) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        int i11 = i5;
        if (uu5Var.Y(i8 & 1, ((i8 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i11 & 19) == 18) ? false : true)) {
            jy1 jy1Var2 = a13.a;
            if (z2) {
                uu5Var.i0(1942545109);
                String strD0 = ual.d0(R.string.my_note, uu5Var);
                String str3 = nv9Var.b;
                int i12 = i11 & 112;
                boolean z17 = i12 == 32;
                Object objT = uu5Var.T();
                if (z17 || objT == jy1Var2) {
                    objT = new hu2(gt5Var, (byte) 21);
                    uu5Var.t0(objT);
                }
                et5 et5Var2 = (et5) objT;
                boolean z18 = i12 == 32;
                Object objT2 = uu5Var.T();
                if (z18 || objT2 == jy1Var2) {
                    objT2 = new u65(gt5Var, (byte) 6);
                    uu5Var.t0(objT2);
                }
                gt5 gt5Var3 = (gt5) objT2;
                if (z) {
                    uu5Var.i0(1942989215);
                    boolean z19 = i12 == 32;
                    Object objT3 = uu5Var.T();
                    if (z19 || objT3 == jy1Var2) {
                        objT3 = new hu2(gt5Var, (byte) 29);
                        uu5Var.t0(objT3);
                    }
                    z16 = false;
                    uu5Var.r(false);
                    et5Var = (et5) objT3;
                } else {
                    z16 = false;
                    uu5Var.i0(1943067397);
                    uu5Var.r(false);
                    et5Var = null;
                }
                yg7.k(strD0, str3, str, z3, z4, i, et5Var2, gt5Var3, et5Var, uu5Var, (i8 >> 9) & 524160, 0);
                uu5 uu5Var3 = uu5Var;
                uu5Var3.r(z16);
                uu5Var2 = uu5Var3;
            } else {
                uu5 uu5Var4 = uu5Var;
                uu5Var4.i0(1943117865);
                uu5Var4.r(false);
                uu5Var2 = uu5Var4;
            }
            if (z5) {
                uu5Var2.i0(1943152182);
                int i13 = i11 & 112;
                boolean z20 = i13 == 32;
                Object objT4 = uu5Var2.T();
                if (z20 || objT4 == jy1Var2) {
                    b2 = 0;
                    objT4 = new py9(gt5Var, b2);
                    uu5Var2.t0(objT4);
                } else {
                    b2 = 0;
                }
                et5 et5Var3 = (et5) objT4;
                byte b3 = i13 == 32 ? (byte) 1 : b2;
                Object objT5 = uu5Var2.T();
                if (b3 != 0 || objT5 == jy1Var2) {
                    objT5 = new py9(gt5Var, (byte) 1);
                    uu5Var2.t0(objT5);
                }
                jy1Var = jy1Var2;
                r0 = 0;
                f5d.b(et5Var3, (et5) objT5, wv0Var, null, null, null, false, null, null, uu5Var, (i8 << 3) & 896, 504);
                uu5 uu5Var5 = uu5Var;
                wv0Var2 = wv0Var;
                uu5Var5.r(false);
                r6 = uu5Var5;
            } else {
                wv0Var2 = wv0Var;
                jy1Var = jy1Var2;
                r0 = 0;
                uu5Var2.i0(1943385705);
                uu5Var2.r(false);
                r6 = uu5Var2;
            }
            if (z6) {
                r6.i0(1943433631);
                ea8 ea8Var = nv9Var.j;
                String string = ea8Var != null ? ea8Var.toString() : null;
                int i14 = i11 & 112;
                ?? r5 = i14 == 32 ? 1 : r0;
                Object objT6 = r6.T();
                if (r5 != 0 || objT6 == jy1Var) {
                    objT6 = new py9(gt5Var, (byte) 2);
                    r6.t0(objT6);
                }
                et5 et5Var4 = (et5) objT6;
                int i15 = ((i10 & 29360128) == 8388608 ? 1 : r0) | (i14 == 32 ? 1 : r0);
                Object objT7 = r6.T();
                if (i15 != 0 || objT7 == jy1Var) {
                    objT7 = new qy9(r0, gt5Var2, z13);
                    r6.t0(objT7);
                }
                c2i.i(string, et5Var4, (vt5) objT7, null, false, null, uu5Var, 0, 56);
                ?? r8 = uu5Var;
                r8.r(r0);
                r7 = r8;
            } else {
                r6.i0(1943996777);
                r6.r(r0);
                r7 = r6;
            }
            byte b4 = 3;
            if (z7) {
                r7.i0(1944059397);
                e5d e5dVarA = we6.a(wv0Var2, num != null ? 1 : r0, true, !z8);
                int i16 = i11 & 112;
                ?? r9 = i16 == 32 ? 1 : r0;
                Object objT8 = r7.T();
                if (r9 != 0 || objT8 == jy1Var) {
                    objT8 = new py9(gt5Var2, b4);
                    r7.t0(objT8);
                }
                et5 et5Var5 = (et5) objT8;
                ?? r10 = i16 == 32 ? 1 : r0;
                Object objT9 = r7.T();
                if (r10 != 0 || objT9 == jy1Var) {
                    objT9 = new py9(gt5Var2, (byte) 4);
                    r7.t0(objT9);
                }
                et5 et5Var6 = (et5) objT9;
                ?? r13 = i16 == 32 ? 1 : r0;
                Object objT10 = r7.T();
                if (r13 != 0 || objT10 == jy1Var) {
                    objT10 = new py9(gt5Var2, (byte) 5);
                    r7.t0(objT10);
                }
                z15 = true;
                wv0Var3 = wv0Var2;
                ?? r14 = uu5Var;
                f5d.b(et5Var5, et5Var6, wv0Var3, null, null, null, false, e5dVarA, (et5) objT10, r14, (i8 << 3) & 896, 120);
                r14.r(r0);
                r12 = r14;
            } else {
                wv0Var3 = wv0Var2;
                z15 = true;
                ?? r15 = r7;
                r15.i0(1944653481);
                r15.r(r0);
                r12 = r15;
            }
            if (z9) {
                r12.i0(1944712784);
                String strE0 = ual.e0(R.string.unhide_from_backend_title, new Object[]{e77.n(wv0Var3, r12)}, r12);
                String strE1 = ual.e0(R.string.unhide_from_backend_question, new Object[]{e77.n(wv0Var3, r12)}, r12);
                String strD1 = ual.d0(R.string.action_restore, r12);
                int i17 = i11 & 112;
                ?? r3 = i17 == 32 ? z15 : r0;
                Object objT11 = r12.T();
                if (r3 != 0 || objT11 == jy1Var) {
                    objT11 = new hu2(gt5Var2, (byte) 22);
                    r12.t0(objT11);
                }
                et5 et5Var7 = (et5) objT11;
                ?? r2 = i17 == 32 ? z15 : r0;
                Object objT12 = r12.T();
                if (r2 != 0 || objT12 == jy1Var) {
                    objT12 = new hu2(gt5Var2, (byte) 23);
                    r12.t0(objT12);
                }
                f5d.b(et5Var7, (et5) objT12, wv0Var3, strE0, strE1, strD1, false, null, null, r12, (i8 << 3) & 896, 448);
                r12.r(r0);
            } else {
                r12.i0(1945204041);
                r12.r(r0);
            }
            if (z10) {
                r12.i0(1945245364);
                ?? r16 = (i11 & 112) == 32 ? z15 : r0;
                Object objT13 = r12.T();
                byte b5 = 24;
                if (r16 != 0 || objT13 == jy1Var) {
                    objT13 = new hu2(gt5Var2, b5);
                    r12.t0(objT13);
                }
                fcb.q(v2Var, z14, str2, (et5) objT13, r12, ((i10 >> 24) & 126) | ((i11 << 6) & 896));
                r12.r(r0);
            } else {
                r12.i0(1945511561);
                r12.r(r0);
            }
            if (z11) {
                r12.i0(1945556325);
                int i18 = i11 & 112;
                ?? r17 = i18 == 32 ? z15 : r0;
                Object objT14 = r12.T();
                if (r17 != 0 || objT14 == jy1Var) {
                    objT14 = new hu2(gt5Var2, (byte) 25);
                    r12.t0(objT14);
                }
                et5 et5Var8 = (et5) objT14;
                ?? r18 = i18 == 32 ? z15 : r0;
                Object objT15 = r12.T();
                if (r18 != 0 || objT15 == jy1Var) {
                    objT15 = new hu2(gt5Var2, (byte) 26);
                    r12.t0(objT15);
                }
                f5d.b(et5Var8, (et5) objT15, wv0Var, null, null, null, false, null, null, r12, (i8 << 3) & 896, 504);
                r12.r(r0);
            } else {
                r12.i0(1945806185);
                r12.r(r0);
            }
            if (z12) {
                r12.i0(1945849988);
                int i19 = i11 & 112;
                ?? r19 = i19 == 32 ? z15 : r0;
                Object objT16 = r12.T();
                if (r19 != 0 || objT16 == jy1Var) {
                    objT16 = new hu2(gt5Var2, (byte) 27);
                    r12.t0(objT16);
                }
                et5 et5Var9 = (et5) objT16;
                ?? r20 = i19 == 32 ? z15 : r0;
                Object objT17 = r12.T();
                if (r20 != 0 || objT17 == jy1Var) {
                    objT17 = new hu2(gt5Var2, (byte) 28);
                    r12.t0(objT17);
                }
                f5d.b(et5Var9, (et5) objT17, wv0Var, null, null, null, false, null, null, r12, (i8 << 3) & 896, 504);
                r12.r(r0);
                r11 = r12;
            } else {
                r12.i0(1946100809);
                r12.r(r0);
                r11 = r12;
            }
        } else {
            gt5Var2 = gt5Var;
            uu5 uu5Var6 = uu5Var;
            uu5Var6.b0();
            r11 = uu5Var6;
        }
        f0d f0dVarW = r11.w();
        if (f0dVarW != null) {
            final gt5 gt5Var4 = gt5Var2;
            f0dVarW.d = new ut5() { // from class: oy9
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    int iK3 = nal.K(i4);
                    xg7.w(nv9Var, wv0Var, num, z, z2, str, z3, z4, i, z5, z6, z7, z8, z9, z10, z11, z12, z13, v2Var, z14, str2, gt5Var4, (uu5) obj, iK, iK2, iK3);
                    return woi.a;
                }
            };
        }
    }

    public static final long w0(long j, long j2, float f) {
        float fW = tl8.w(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fW2 = tl8.w(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return (((long) Float.floatToRawIntBits(fW)) << 32) | (((long) Float.floatToRawIntBits(fW2)) & 4294967295L);
    }

    public static final void x(v82 v82Var, nv9 nv9Var, gt5 gt5Var, uu5 uu5Var, int i) {
        nv9 nv9Var2;
        gt5 gt5Var2;
        String str;
        int i2;
        boolean z;
        jy1 jy1Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1783656841);
        int i3 = i | (uu5Var2.g(v82Var) ? 4 : 2) | (uu5Var2.i(nv9Var) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            yd9 yd9Var = v82Var.m;
            if (yd9Var == null) {
                uu5Var2.i0(414611032);
                uu5Var2.r(false);
                str = null;
            } else {
                uu5Var2.i0(-402267447);
                String strT = ck7.T(yd9Var, uu5Var2);
                uu5Var2.r(false);
                str = strT;
            }
            boolean z2 = v82Var.d;
            jy1 jy1Var2 = a13.a;
            if (!z2 || nv9Var == null) {
                i2 = 256;
                z = false;
                uu5Var2.i0(415368363);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(414716619);
                String str2 = nv9Var.b;
                String str3 = nv9Var.e;
                Integer num = nv9Var.c;
                String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
                Integer num2 = nv9Var.i;
                String str4 = v82Var.h;
                boolean z3 = v82Var.g;
                wh9 wh9Var = wh9.t;
                Integer numB = gk7.B(nv9Var);
                String str5 = nv9Var.a;
                int i4 = i3 & 896;
                boolean z4 = i4 == 256;
                Object objT = uu5Var2.T();
                byte b2 = 7;
                if (z4 || objT == jy1Var2) {
                    objT = new u65(gt5Var, b2);
                    uu5Var2.t0(objT);
                }
                gt5 gt5Var3 = (gt5) objT;
                boolean z5 = i4 == 256;
                Object objT2 = uu5Var2.T();
                if (z5 || objT2 == jy1Var2) {
                    objT2 = new py9(gt5Var, (byte) 7);
                    uu5Var2.t0(objT2);
                }
                et5 et5Var = (et5) objT2;
                boolean z6 = i4 == 256;
                Object objT3 = uu5Var2.T();
                if (z6 || objT3 == jy1Var2) {
                    objT3 = new py9(gt5Var, (byte) 11);
                    uu5Var2.t0(objT3);
                }
                z = false;
                i2 = 256;
                jz1.b(str2, str3, strValueOf, num2, str4, gt5Var3, z3, et5Var, (et5) objT3, wh9Var, numB, str5, str, uu5Var2, 805306368);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
            if (v82Var.e) {
                uu5Var2.i0(415423791);
                String str6 = v82Var.j;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = v82Var.k;
                String str8 = str7 != null ? str7 : "";
                boolean z7 = v82Var.g;
                int i5 = i3 & 896;
                boolean z8 = i5 == i2 ? true : z;
                Object objT4 = uu5Var2.T();
                jy1Var = jy1Var2;
                if (z8 || objT4 == jy1Var) {
                    gt5Var2 = gt5Var;
                    objT4 = new hu2(gt5Var2, (byte) 16);
                    uu5Var2.t0(objT4);
                } else {
                    gt5Var2 = gt5Var;
                }
                et5 et5Var2 = (et5) objT4;
                boolean z9 = i5 == i2 ? true : z;
                Object objT5 = uu5Var2.T();
                if (z9 || objT5 == jy1Var) {
                    objT5 = new hu2(gt5Var2, (byte) 18);
                    uu5Var2.t0(objT5);
                }
                uu5 uu5Var3 = uu5Var2;
                ry1.c(str6, str8, z7, et5Var2, (et5) objT5, str, uu5Var3, 0);
                uu5Var2 = uu5Var3;
                uu5Var2.r(z);
            } else {
                gt5Var2 = gt5Var;
                jy1Var = jy1Var2;
                uu5Var2.i0(415850475);
                uu5Var2.r(z);
            }
            if (!v82Var.f || nv9Var == null) {
                nv9Var2 = nv9Var;
                uu5Var2.i0(416241323);
                uu5Var2.r(z);
            } else {
                uu5Var2.i0(415917466);
                nv9Var2 = nv9Var;
                String str9 = nv9Var2.b;
                int i6 = i3 & 896;
                boolean z10 = i6 == i2 ? true : z;
                Object objT6 = uu5Var2.T();
                if (z10 || objT6 == jy1Var) {
                    objT6 = new hu2(gt5Var2, (byte) 19);
                    uu5Var2.t0(objT6);
                }
                et5 et5Var3 = (et5) objT6;
                boolean z11 = i6 != i2 ? z : true;
                Object objT7 = uu5Var2.T();
                if (z11 || objT7 == jy1Var) {
                    objT7 = new hu2(gt5Var2, (byte) 20);
                    uu5Var2.t0(objT7);
                }
                k2g.l(str9, et5Var3, (et5) objT7, str, v82Var.g, uu5Var2, 0, 0);
                uu5Var2.r(z);
            }
        } else {
            nv9Var2 = nv9Var;
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) v82Var, (Object) nv9Var2, (Object) gt5Var2, i, (byte) 5);
        }
    }

    public static final String x0(int i, int i2, uu5 uu5Var) {
        if (i > 0) {
            uu5Var.i0(1354437727);
            String strV = ual.V(R.plurals.memories_years_ago, i, new Object[]{Integer.valueOf(i)}, uu5Var);
            uu5Var.r(false);
            return strV;
        }
        uu5Var.i0(1354529084);
        String strV2 = ual.V(R.plurals.memories_months_ago, i2, new Object[]{Integer.valueOf(i2)}, uu5Var);
        uu5Var.r(false);
        return strV2;
    }

    /* JADX WARN: Failed to calculate best type for var: r11v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v25 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v26 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v27 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v124 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v124 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v124 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v124 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v125 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v125 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v128 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v128 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v124 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void y(defpackage.nv9 r110, defpackage.v2 r111, defpackage.v2 r112, defpackage.v2 r113, boolean r114, defpackage.v2 r115, defpackage.v2 r116, java.lang.String r117, boolean r118, java.lang.Double r119, java.lang.Integer r120, defpackage.tdb r121, java.lang.Double r122, java.lang.Integer r123, defpackage.tdb r124, java.lang.Double r125, java.lang.Integer r126, java.lang.Integer r127, boolean r128, defpackage.v2 r129, defpackage.v2 r130, boolean r131, defpackage.v2 r132, boolean r133, defpackage.vjh r134, boolean r135, defpackage.id9 r136, boolean r137, defpackage.v2 r138, boolean r139, defpackage.v2 r140, boolean r141, boolean r142, boolean r143, java.lang.Integer r144, boolean r145, boolean r146, java.lang.String r147, boolean r148, boolean r149, boolean r150, boolean r151, boolean r152, boolean r153, java.lang.String r154, boolean r155, boolean r156, boolean r157, int r158, int r159, boolean r160, defpackage.ze r161, boolean r162, boolean r163, boolean r164, boolean r165, boolean r166, boolean r167, boolean r168, boolean r169, boolean r170, boolean r171, boolean r172, boolean r173, boolean r174, boolean r175, boolean r176, defpackage.wt5 r177, boolean r178, boolean r179, defpackage.v2 r180, boolean r181, boolean r182, java.lang.String r183, boolean r184, java.util.List r185, defpackage.wv0 r186, defpackage.et5 r187, defpackage.gt5 r188, defpackage.gt5 r189, defpackage.et5 r190, defpackage.et5 r191, defpackage.gt5 r192, defpackage.gt5 r193, defpackage.et5 r194, defpackage.gt5 r195, defpackage.vt5 r196, defpackage.et5 r197, defpackage.et5 r198, defpackage.ut5 r199, defpackage.ut5 r200, defpackage.uu5 r201, int r202) {
        /*
            Method dump skipped, instruction units count: 4120
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg7.y(nv9, v2, v2, v2, boolean, v2, v2, java.lang.String, boolean, java.lang.Double, java.lang.Integer, tdb, java.lang.Double, java.lang.Integer, tdb, java.lang.Double, java.lang.Integer, java.lang.Integer, boolean, v2, v2, boolean, v2, boolean, vjh, boolean, id9, boolean, v2, boolean, v2, boolean, boolean, boolean, java.lang.Integer, boolean, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, boolean, java.lang.String, boolean, boolean, boolean, int, int, boolean, ze, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, boolean, wt5, boolean, boolean, v2, boolean, boolean, java.lang.String, boolean, java.util.List, wv0, et5, gt5, gt5, et5, et5, gt5, gt5, et5, gt5, vt5, et5, et5, ut5, ut5, uu5, int):void");
    }

    public static final String y0(ea8 ea8Var, String str, String str2) {
        ea8Var.getClass();
        gu3 gu3Var = gu3.a;
        String strB = gu3.b(str2, str);
        Locale.Builder builder = new Locale.Builder();
        hu huVar = hu.a;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strB, builder.setLocale(hu.b).setUnicodeLocaleKeyword("nu", "latn").setUnicodeLocaleKeyword("ca", "gregory").build());
        simpleDateFormat.setTimeZone(TimeZone.GMT_ZONE);
        String str3 = simpleDateFormat.format(new Date(ea8Var.q.toEpochDay() * 86400000));
        return str3 == null ? gu3.h(ea8Var, strB) : str3;
    }

    public static final void z(mn7 mn7Var, nv9 nv9Var, Double d2, Integer num, tdb tdbVar, Double d3, Integer num2, tdb tdbVar2, Double d4, Integer num3, Integer num4, boolean z, Integer num5, wv0 wv0Var, v2 v2Var, String str, boolean z2, k24 k24Var, boolean z3) {
        int iOrdinal = k24Var.ordinal();
        if (iOrdinal == 0) {
            mn7Var.s0("ratings", "ratings", new cz2(-170441811, true, new cz9(nv9Var, z3, d2, num, tdbVar, d3, num2, tdbVar2, d4, num3, num4, z, num5, wv0Var)));
        } else {
            if (iOrdinal != 1) {
                return;
            }
            mn7Var.s0("watch_providers", "watch_providers", new cz2(-1327350826, true, new dz9(z3, v2Var, str, z2)));
        }
    }

    public static final boolean z0() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public abstract void H0();

    public abstract l1a f0(String[] strArr);
}
