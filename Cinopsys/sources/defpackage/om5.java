package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class om5 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ om5(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    private final Object a(Object obj, Object obj2) {
        z3e z3eVar = (z3e) this.t;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            boolean zI = uu5Var.i(z3eVar);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new r1e(z3eVar, (byte) 22);
                uu5Var.t0(objT);
            }
            ick.g((et5) objT, null, false, null, null, null, ihk.F, uu5Var, 1572864, 62);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:215:0x0b5b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0b5d A[Catch: all -> 0x0b7f, LOOP:0: B:206:0x0b28->B:216:0x0b5d, LOOP_END, TryCatch #0 {, blocks: (B:203:0x0b12, B:206:0x0b28, B:208:0x0b38, B:210:0x0b44, B:212:0x0b4d, B:213:0x0b55, B:216:0x0b5d, B:217:0x0b60, B:219:0x0b66, B:221:0x0b6d), top: B:279:0x0b12 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0b60 A[SYNTHETIC] */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String strL;
        jw6 jw6VarG;
        int i;
        byte b = 2;
        switch (this.q) {
            case 0:
                mx6 mx6Var = (mx6) this.t;
                ((Integer) obj2).getClass();
                gq4.k(nal.K(1), (uu5) obj, mx6Var);
                return woi.a;
            case 1:
                qj3 qj3Var = (qj3) this.t;
                eq6 eq6Var = (eq6) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                eq6Var.getClass();
                return Long.valueOf(Math.max(((Number) qj3Var.p(eq6Var, num)).longValue(), 0L));
            case 2:
                ((Integer) obj2).getClass();
                ((o07) this.t).a(nal.K(1), (uu5) obj);
                return woi.a;
            case 3:
                vt5 vt5Var = (vt5) this.t;
                uu5 uu5Var = (uu5) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && uu5Var.G()) {
                    uu5Var.b0();
                } else {
                    vt5Var.g(new sn7(), uu5Var, 0);
                }
                return woi.a;
            case 4:
                nu7 nu7Var = (nu7) this.t;
                jmb jmbVar = (jmb) obj;
                ((Float) obj2).getClass();
                jmbVar.getClass();
                nu7Var.j(Float.valueOf(Float.intBitsToFloat((int) (jmbVar.c >> 32))));
                return woi.a;
            case 5:
                ((d28) this.t).q(new dy7(((Double) obj2).doubleValue(), ((Integer) obj).intValue()));
                return woi.a;
            case 6:
                ((o0h) this.t).e(((rma) obj2).a);
                return woi.a;
            case 7:
                ynh ynhVar = (ynh) this.t;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String str = ynhVar.a;
                    String strConcat = str != null ? "https://image.tmdb.org/t/p/w154".concat(str) : null;
                    if (strConcat == null) {
                        uu5Var2.i0(1367267659);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1367267660);
                        hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                        hv6Var.c = strConcat;
                        qgl.a(hv6Var.a(), ynhVar.c, ttf.d(pr9.q, 1.0f), s73.a, uu5Var2, 1573248, 1976);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woi.a;
            case 8:
                ej9 ej9Var = (ej9) this.t;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    xg7.e(0, uu5Var3, ej9Var.d);
                } else {
                    uu5Var3.b0();
                }
                return woi.a;
            case 9:
                ((Integer) obj2).getClass();
                ((bq9) this.t).a(nal.K(1), (uu5) obj);
                return woi.a;
            case 10:
                b2a b2aVar = (b2a) this.t;
                Set set = (Set) obj;
                o1d o1dVar = new o1d();
                synchronized (b2aVar.q) {
                    y3a y3aVar = b2aVar.t;
                    sm4 sm4Var = new sm4((Object) set, (Object) b2aVar, (Object) o1dVar, (byte) 19);
                    bki.h(1, sm4Var);
                    Object[] objArr = y3aVar.b;
                    long[] jArr = y3aVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((255 & j) < 128) {
                                        sm4Var.j(objArr[(i2 << 3) + i4]);
                                    }
                                    j >>= 8;
                                }
                                if (i3 == 8) {
                                    if (i2 != length) {
                                        i2++;
                                    }
                                }
                            } else if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                    List list = (List) o1dVar.q;
                    if (list != null) {
                        int size = list.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            ((u8e) list.get(i5)).j(woi.a);
                        }
                    }
                }
                return woi.a;
            case 11:
                fsf fsfVar = (fsf) this.t;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    fsfVar.e.p(uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woi.a;
            case 12:
                ((Integer) obj2).getClass();
                xg7.h((yk0) this.t, (uu5) obj, nal.K(1));
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                fta ftaVar = (fta) this.t;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    p7b.v(ftaVar.P, null, uu5Var5, 0);
                } else {
                    uu5Var5.b0();
                }
                return woi.a;
            case 14:
                qhb qhbVar = (qhb) this.t;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    r4h.b(ual.d0(vbb.q0(qhbVar), uu5Var6), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var6, 0, 0, 262142);
                } else {
                    uu5Var6.b0();
                }
                return woi.a;
            case 15:
                ad5 ad5Var = (ad5) this.t;
                jmb jmbVar2 = (jmb) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                jmbVar2.getClass();
                jmbVar2.a();
                if (!ad5Var.d) {
                    i53.A(ad5Var.a, null, null, new o03(ad5Var, fFloatValue, null), 3);
                }
                return woi.a;
            case 16:
                ((Integer) obj2).getClass();
                ((nnb) this.t).a(nal.K(1), (uu5) obj);
                return woi.a;
            case 17:
                gvb gvbVar = (gvb) this.t;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var7.b0();
                } else if (gvbVar.d > 0) {
                    uu5Var7.i0(-1614945125);
                    ayc.k(uu5Var7, ttf.t(pr9.q, 6.0f));
                    q6e.d(gvbVar.d, gvbVar.h, null, uu5Var7, 0);
                    uu5Var7.r(false);
                } else {
                    uu5Var7.i0(-1614767340);
                    uu5Var7.r(false);
                }
                return woi.a;
            case 18:
                b5g b5gVar = (b5g) this.t;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    sr9 sr9VarG0 = leg.G0(pr9.q, 10.0f, 8.0f);
                    bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var8, 6);
                    int iHashCode = Long.hashCode(uu5Var8.U);
                    scb scbVarM = uu5Var8.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var8, sr9VarG0);
                    u03.d.getClass();
                    za7 za7Var = ci7.l0;
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(akd.y, uu5Var8, bo2VarA);
                    tl8.P(akd.x, uu5Var8, scbVarM);
                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var8);
                    tl8.P(akd.w, uu5Var8, sr9VarF0);
                    String str2 = b5gVar.a;
                    zk4 zk4Var = sl8.a;
                    r4h.b(str2, null, ((pl8) uu5Var8.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var8.k(zk4Var)).b.o, uu5Var8, 0, 24960, 110586);
                    r4h.b(b5gVar.b, null, ((pl8) uu5Var8.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 2, 0, null, ((pl8) uu5Var8.k(zk4Var)).b.i, uu5Var8, 1572864, 24576, 114618);
                    uu5Var8.r(true);
                } else {
                    uu5Var8.b0();
                }
                return woi.a;
            case 19:
                ((yec) this.t).B(new i1c(((Double) obj2).doubleValue(), ((Integer) obj).intValue()));
                return woi.a;
            case 20:
                qc3 qc3Var = (qc3) this.t;
                ujc ujcVar = (ujc) obj;
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                ujcVar.getClass();
                qc3Var.p(jn4.h0(ujcVar), bool);
                return woi.a;
            case 21:
                qc3 qc3Var2 = (qc3) this.t;
                wag wagVar = (wag) obj;
                pl3 pl3Var = (pl3) obj2;
                pl3Var.getClass();
                wagVar.getClass();
                wagVar.t.getClass();
                ul8.Z(pl3Var);
                qc3Var2.t.f(new okb((byte) 17));
                return woi.a;
            case 22:
                Double d = (Double) this.t;
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var9.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarG1 = leg.G0(pr9Var, 10.0f, 6.0f);
                    xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var9, 54);
                    int iHashCode2 = Long.hashCode(uu5Var9.U);
                    scb scbVarM2 = uu5Var9.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var9, sr9VarG1);
                    u03.d.getClass();
                    za7 za7Var2 = ci7.l0;
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var2);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(akd.y, uu5Var9, xhdVarA);
                    tl8.P(akd.x, uu5Var9, scbVarM2);
                    tl8.P(akd.z, uu5Var9, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var9);
                    tl8.P(akd.w, uu5Var9, sr9VarF1);
                    rs6.a(d != null ? a7e.T0() : h7e.T(), null, ttf.p(pr9Var, 16.0f), 0L, uu5Var9, 432, 8);
                    if (d != null) {
                        double dDoubleValue = d.doubleValue();
                        strL = dDoubleValue % 1.0d == 0.0d ? String.valueOf((int) dDoubleValue) : String.valueOf(dDoubleValue);
                    } else {
                        strL = null;
                    }
                    if (strL == null) {
                        strL = cg5.l(uu5Var9, -1331429592, R.string.rate, uu5Var9, false);
                    } else {
                        uu5Var9.i0(-1331430801);
                        uu5Var9.r(false);
                    }
                    r4h.b(strL, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var9.k(sl8.a)).b.m, uu5Var9, 1572864, 0, 131006);
                    uu5Var9.r(true);
                } else {
                    uu5Var9.b0();
                }
                return woi.a;
            case 23:
                ((Integer) obj2).getClass();
                fcb.p((q2d) this.t, (uu5) obj, nal.K(1));
                return woi.a;
            case 24:
                mui muiVar = (mui) this.t;
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (uu5Var10.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    vbb.l(muiVar, null, uu5Var10, 0);
                } else {
                    uu5Var10.b0();
                }
                return woi.a;
            case 25:
                cyb cybVar = (cyb) this.t;
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (uu5Var11.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    rg1 rg1Var = xe8.y;
                    pr9 pr9Var2 = pr9.q;
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode3 = Long.hashCode(uu5Var11.U);
                    scb scbVarM3 = uu5Var11.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var11, pr9Var2);
                    u03.d.getClass();
                    za7 za7Var3 = ci7.l0;
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var3);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(akd.y, uu5Var11, wa9VarC);
                    tl8.P(akd.x, uu5Var11, scbVarM3);
                    tl8.P(akd.z, uu5Var11, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var11);
                    tl8.P(akd.w, uu5Var11, sr9VarF2);
                    switch (cybVar.ordinal()) {
                        case 0:
                            jw6VarG = wj7.G();
                            break;
                        case 1:
                            jw6VarG = rpe.M();
                            break;
                        case 2:
                            jw6VarG = wj7.E();
                            break;
                        case 3:
                            jw6VarG = dbb.I();
                            break;
                        case 4:
                            jw6VarG = qqh.d;
                            if (jw6VarG == null) {
                                iw6 iw6Var = new iw6("Filled.ViewCarousel", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                h1g h1gVar = new h1g(-72057594037927936L);
                                q6b q6bVar = new q6b();
                                q6bVar.j(2.0f, 7.0f);
                                q6bVar.g(4.0f);
                                q6bVar.o(10.0f);
                                q6bVar.f(2.0f);
                                q6bVar.n(7.0f);
                                q6bVar.c();
                                q6bVar.j(7.0f, 19.0f);
                                q6bVar.g(10.0f);
                                q6bVar.n(5.0f);
                                q6bVar.f(7.0f);
                                q6bVar.n(19.0f);
                                q6bVar.c();
                                cg5.B(q6bVar, 18.0f, 7.0f, 4.0f, 10.0f);
                                q6bVar.g(-4.0f);
                                q6bVar.n(7.0f);
                                q6bVar.c();
                                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                                jw6VarG = iw6Var.b();
                                qqh.d = jw6VarG;
                            }
                            break;
                        case 5:
                            jw6VarG = dr4.J();
                            break;
                        case 6:
                            jw6VarG = zr4.c;
                            if (jw6VarG == null) {
                                iw6 iw6Var2 = new iw6("Filled.Groups", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                h1g h1gVar2 = new h1g(-72057594037927936L);
                                q6b q6bVarI = tb2.i(12.0f, 12.75f);
                                q6bVarI.e(1.63f, 0.0f, 3.07f, 0.39f, 4.24f, 0.9f);
                                q6bVarI.e(1.08f, 0.48f, 1.76f, 1.56f, 1.76f, 2.73f);
                                q6bVarI.h(18.0f, 18.0f);
                                q6bVarI.f(6.0f);
                                q6bVarI.i(0.0f, -1.61f);
                                q6bVarI.e(0.0f, -1.18f, 0.68f, -2.26f, 1.76f, -2.73f);
                                q6bVarI.d(8.93f, 13.14f, 10.37f, 12.75f, 12.0f, 12.75f);
                                q6bVarI.c();
                                q6bVarI.j(4.0f, 13.0f);
                                q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                                q6bVarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                                q6bVarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
                                q6bVarI.d(2.0f, 12.1f, 2.9f, 13.0f, 4.0f, 13.0f);
                                q6bVarI.c();
                                q6bVarI.j(5.13f, 14.1f);
                                q6bVarI.d(4.76f, 14.04f, 4.39f, 14.0f, 4.0f, 14.0f);
                                q6bVarI.e(-0.99f, 0.0f, -1.93f, 0.21f, -2.78f, 0.58f);
                                q6bVarI.d(0.48f, 14.9f, 0.0f, 15.62f, 0.0f, 16.43f);
                                q6bVarI.n(18.0f);
                                q6bVarI.i(4.5f, 0.0f);
                                q6bVarI.o(-1.61f);
                                q6bVarI.d(4.5f, 15.56f, 4.73f, 14.78f, 5.13f, 14.1f);
                                q6bVarI.c();
                                q6bVarI.j(20.0f, 13.0f);
                                q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                                q6bVarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                                q6bVarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
                                q6bVarI.d(18.0f, 12.1f, 18.9f, 13.0f, 20.0f, 13.0f);
                                q6bVarI.c();
                                q6bVarI.j(24.0f, 16.43f);
                                q6bVarI.e(0.0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f);
                                q6bVarI.d(21.93f, 14.21f, 20.99f, 14.0f, 20.0f, 14.0f);
                                q6bVarI.e(-0.39f, 0.0f, -0.76f, 0.04f, -1.13f, 0.1f);
                                q6bVarI.e(0.4f, 0.68f, 0.63f, 1.46f, 0.63f, 2.29f);
                                q6bVarI.n(18.0f);
                                q6bVarI.i(4.5f, 0.0f);
                                q6bVarI.n(16.43f);
                                q6bVarI.c();
                                q6bVarI.j(12.0f, 6.0f);
                                q6bVarI.e(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
                                q6bVarI.e(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
                                q6bVarI.m(-3.0f, -1.34f, -3.0f, -3.0f);
                                q6bVarI.d(9.0f, 7.34f, 10.34f, 6.0f, 12.0f, 6.0f);
                                q6bVarI.c();
                                iw6.a(iw6Var2, q6bVarI.a, 0, h1gVar2);
                                jw6VarG = iw6Var2.b();
                                zr4.c = jw6VarG;
                            }
                            break;
                        case 7:
                            jw6VarG = rqh.z();
                            break;
                        case 8:
                            jw6VarG = nal.o();
                            break;
                        case 9:
                            jw6VarG = rqh.b;
                            if (jw6VarG == null) {
                                iw6 iw6Var3 = new iw6("Filled.VideoLibrary", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                h1g h1gVar3 = new h1g(-72057594037927936L);
                                q6b q6bVar2 = new q6b();
                                q6bVar2.j(4.0f, 6.0f);
                                q6bVar2.h(2.0f, 6.0f);
                                q6bVar2.o(14.0f);
                                q6bVar2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                q6bVar2.g(14.0f);
                                q6bVar2.o(-2.0f);
                                q6bVar2.h(4.0f, 20.0f);
                                tb2.y(q6bVar2, 4.0f, 6.0f, 20.0f, 2.0f);
                                q6bVar2.h(8.0f, 2.0f);
                                q6bVar2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                                q6bVar2.o(12.0f);
                                q6bVar2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                q6bVar2.g(12.0f);
                                q6bVar2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                                q6bVar2.h(22.0f, 4.0f);
                                q6bVar2.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                                q6bVar2.c();
                                q6bVar2.j(12.0f, 14.5f);
                                q6bVar2.o(-9.0f);
                                tb2.B(q6bVar2, 6.0f, 4.5f, -6.0f, 4.5f);
                                iw6.a(iw6Var3, q6bVar2.a, 0, h1gVar3);
                                jw6VarG = iw6Var3.b();
                                rqh.b = jw6VarG;
                            }
                            break;
                        case 10:
                            jw6VarG = a7e.T0();
                            break;
                        case 11:
                            jw6VarG = gq4.S();
                            break;
                        case 12:
                            jw6VarG = rqh.A();
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            jw6VarG = k2a.E();
                            break;
                        case 14:
                            jw6VarG = gq4.S();
                            break;
                        case 15:
                            jw6VarG = ez1.A();
                            break;
                        case 16:
                            jw6VarG = yy1.e0();
                            break;
                        case 17:
                            jw6VarG = wj7.f;
                            if (jw6VarG == null) {
                                iw6 iw6Var4 = new iw6("Filled.NotificationsActive", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                h1g h1gVar4 = new h1g(-72057594037927936L);
                                q6b q6bVarE = cg5.e(7.58f, 4.08f, 6.15f, 2.65f);
                                q6bVarE.d(3.75f, 4.48f, 2.17f, 7.3f, 2.03f, 10.5f);
                                q6bVarE.g(2.0f);
                                q6bVarE.e(0.15f, -2.65f, 1.51f, -4.97f, 3.55f, -6.42f);
                                q6bVarE.c();
                                q6bVarE.j(19.97f, 10.5f);
                                q6bVarE.g(2.0f);
                                q6bVarE.e(-0.15f, -3.2f, -1.73f, -6.02f, -4.12f, -7.85f);
                                q6bVarE.i(-1.42f, 1.43f);
                                q6bVarE.e(2.02f, 1.45f, 3.39f, 3.77f, 3.54f, 6.42f);
                                q6bVarE.c();
                                q6bVarE.j(18.0f, 11.0f);
                                q6bVarE.e(0.0f, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
                                q6bVarE.h(13.5f, 4.0f);
                                q6bVarE.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                                q6bVarE.m(-1.5f, 0.67f, -1.5f, 1.5f);
                                q6bVarE.o(0.68f);
                                q6bVarE.d(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
                                q6bVarE.o(5.0f);
                                q6bVarE.i(-2.0f, 2.0f);
                                q6bVarE.o(1.0f);
                                q6bVarE.g(16.0f);
                                q6bVarE.o(-1.0f);
                                q6bVarE.i(-2.0f, -2.0f);
                                q6bVarE.o(-5.0f);
                                q6bVarE.c();
                                q6bVarE.j(12.0f, 22.0f);
                                q6bVarE.e(0.14f, 0.0f, 0.27f, -0.01f, 0.4f, -0.04f);
                                q6bVarE.e(0.65f, -0.14f, 1.18f, -0.58f, 1.44f, -1.18f);
                                q6bVarE.e(0.1f, -0.24f, 0.15f, -0.5f, 0.15f, -0.78f);
                                q6bVarE.g(-4.0f);
                                q6bVarE.e(0.01f, 1.1f, 0.9f, 2.0f, 2.01f, 2.0f);
                                q6bVarE.c();
                                iw6.a(iw6Var4, q6bVarE.a, 0, h1gVar4);
                                jw6VarG = iw6Var4.b();
                                wj7.f = jw6VarG;
                            }
                            break;
                        default:
                            qp3.c();
                            return null;
                    }
                    rs6.a(jw6VarG, null, ttf.p(pr9Var2, 20.0f), ((pl8) uu5Var11.k(sl8.a)).a.s, uu5Var11, 432, 0);
                    uu5Var11.r(true);
                } else {
                    uu5Var11.b0();
                }
                return woi.a;
            case 26:
                eed eedVar = (eed) this.t;
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (uu5Var12.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    int iOrdinal = eedVar.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.filter_all;
                    } else if (iOrdinal == 1) {
                        i = R.string.stats_movies;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.stats_shows;
                    }
                    r4h.b(ual.d0(i, uu5Var12), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var12.k(sl8.a)).b.n, uu5Var12, 0, 0, 131070);
                } else {
                    uu5Var12.b0();
                }
                return woi.a;
            case 27:
                lsd lsdVar = (lsd) this.t;
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (uu5Var13.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    vbb.L(k2g.w(wj7.Z(k2g.t(a7e.L0(tx5.a), new cx(lsdVar.a.a(100))), 14.0f, 12.0f), xuh.y((Context) uu5Var13.k(v13.b), "cinopsys://search")), 1, ul8.N(-41991592, new old(lsdVar, b), uu5Var13), uu5Var13, 3072, 2);
                } else {
                    uu5Var13.b0();
                }
                return woi.a;
            case 28:
                return a(obj, obj2);
            default:
                ((Integer) obj2).getClass();
                ((x5e) this.t).a(nal.K(7), (uu5) obj);
                return woi.a;
        }
    }

    public /* synthetic */ om5(Object obj, int i, byte b) {
        this.q = b;
        this.t = obj;
    }
}
