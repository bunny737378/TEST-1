package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z6 {
    public static final long a = wl2.c(0.42f, rn3.f(255, 248, 230, 255));
    public static final long b = wl2.c(0.5f, rn3.f(20, 10, 0, 255));
    public static final /* synthetic */ int c = 0;

    public static final void a(final qb1 qb1Var, final float f, sr9 sr9Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        final sr9 sr9Var2;
        qb1Var.getClass();
        uu5Var.k0(1362700192);
        int i4 = (uu5Var.g(qb1Var) ? 4 : 2) | i | (uu5Var.d(f) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (uu5Var.g(sr9Var) ? 256 : 128);
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            sr9 sr9Var3 = i5 != 0 ? pr9.q : sr9Var;
            String strD = d(qb1Var, n(uu5Var));
            w81 w81VarB = x71.b(w81.q, qb1Var);
            float[] fArrH = h(qb1Var);
            boolean zG = uu5Var.g(strD);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new u6(strD, (byte) 0);
                uu5Var.t0(objT);
            }
            b(w81VarB, fArrH, f, a8e.b(sr9Var3, false, (gt5) objT), uu5Var, (i3 << 3) & 896, 0);
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(f, sr9Var2, i, i2) { // from class: v6
                public final /* synthetic */ float t;
                public final /* synthetic */ sr9 u;
                public final /* synthetic */ byte v;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.v = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    z6.a(this.q, this.t, this.u, (uu5) obj, iK, this.v);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109  */
    /* JADX WARN: Code duplicated, block: B:61:0x010c  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0135  */
    /* JADX WARN: Code duplicated, block: B:70:0x0141  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void b(w81 w81Var, float[] fArr, float f, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        boolean z;
        uu5 uu5Var2;
        float f2;
        sr9 sr9Var3;
        f0d f0dVarW;
        sr9 sr9Var4;
        boolean z2;
        int iF;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objT;
        int i6;
        e4a e4aVarQ;
        boolean z6;
        boolean zG;
        Object objT2;
        w81Var.getClass();
        uu5Var.k0(547663143);
        if ((i & 6) == 0) {
            i3 = (uu5Var.e(w81Var.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(fArr) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.d(f) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i4 & 1, z)) {
                if (i7 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                z2 = !((hc2) uu5Var.k(p6h.g)).l;
                iF = f(f, ((w04) uu5Var.k(x13.e)).b());
                s81 s81Var = t81.a;
                rt6 rt6VarA = t81.a(w81Var, iF, z2, false);
                Integer numValueOf = Integer.valueOf(iF);
                Boolean boolValueOf = Boolean.valueOf(z2);
                i5 = i4 & 14;
                if (i5 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zE = z3 | uu5Var.e(iF) | uu5Var.h(z2);
                if ((i4 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zE | z4;
                objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (!z5 || objT == jy1Var) {
                    i6 = i5;
                    x6 x6Var = new x6(w81Var, iF, z2, f, null, (byte) 0);
                    uu5Var.t0(x6Var);
                    objT = x6Var;
                } else {
                    i6 = i5;
                }
                int i8 = (i4 << 3) & 112;
                f2 = f;
                uu5Var2 = uu5Var;
                e4aVarQ = v76.Q(rt6VarA, w81Var, numValueOf, boolValueOf, (ut5) objT, uu5Var2, i8);
                sr9 sr9VarP = ttf.p(sr9Var4, f2);
                boolean zI = uu5Var2.i(fArr) | uu5Var2.e(iF);
                if (i6 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zG = zI | z6 | uu5Var2.g(e4aVarQ);
                objT2 = uu5Var2.T();
                if (zG || objT2 == jy1Var) {
                    w6 w6Var = new w6((Object) fArr, iF, (Object) w81Var, (Object) e4aVarQ, (byte) 0);
                    uu5Var2.t0(w6Var);
                    objT2 = w6Var;
                }
                ayc.k(uu5Var2, bv3.s(sr9VarP, (gt5) objT2));
                sr9Var3 = sr9Var4;
            } else {
                uu5Var2 = uu5Var;
                f2 = f;
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new g24(w81Var, fArr, f2, sr9Var3, i, i2);
            }
        }
        i3 |= 3072;
        sr9Var2 = sr9Var;
        i4 = i3;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i4 & 1, z)) {
            if (i7 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            z2 = !((hc2) uu5Var.k(p6h.g)).l;
            iF = f(f, ((w04) uu5Var.k(x13.e)).b());
            s81 s81Var2 = t81.a;
            rt6 rt6VarA2 = t81.a(w81Var, iF, z2, false);
            Integer numValueOf2 = Integer.valueOf(iF);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            i5 = i4 & 14;
            if (i5 == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zE2 = z3 | uu5Var.e(iF) | uu5Var.h(z2);
            if ((i4 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zE2 | z4;
            objT = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (z5) {
                i6 = i5;
                x6 x6Var2 = new x6(w81Var, iF, z2, f, null, (byte) 0);
                uu5Var.t0(x6Var2);
                objT = x6Var2;
            } else {
                i6 = i5;
                x6 x6Var3 = new x6(w81Var, iF, z2, f, null, (byte) 0);
                uu5Var.t0(x6Var3);
                objT = x6Var3;
            }
            int i9 = (i4 << 3) & 112;
            f2 = f;
            uu5Var2 = uu5Var;
            e4aVarQ = v76.Q(rt6VarA2, w81Var, numValueOf2, boolValueOf2, (ut5) objT, uu5Var2, i9);
            sr9 sr9VarP2 = ttf.p(sr9Var4, f2);
            boolean zI2 = uu5Var2.i(fArr) | uu5Var2.e(iF);
            if (i6 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            zG = zI2 | z6 | uu5Var2.g(e4aVarQ);
            objT2 = uu5Var2.T();
            if (zG) {
                w6 w6Var2 = new w6((Object) fArr, iF, (Object) w81Var, (Object) e4aVarQ, (byte) 0);
                uu5Var2.t0(w6Var2);
                objT2 = w6Var2;
            } else {
                w6 w6Var3 = new w6((Object) fArr, iF, (Object) w81Var, (Object) e4aVarQ, (byte) 0);
                uu5Var2.t0(w6Var3);
                objT2 = w6Var3;
            }
            ayc.k(uu5Var2, bv3.s(sr9VarP2, (gt5) objT2));
            sr9Var3 = sr9Var4;
        } else {
            uu5Var2 = uu5Var;
            f2 = f;
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g24(w81Var, fArr, f2, sr9Var3, i, i2);
        }
    }

    public static final String c(int i, int i2, Integer num, sbk sbkVar) {
        sbkVar.getClass();
        String strD = x7g.d(i2);
        if (num != null) {
            strD = (String) sbkVar.b.g(num, Integer.valueOf(i2), new String[]{strD});
        }
        return (String) sbkVar.a.p(Integer.valueOf(R.string.achievement_progress), new String[]{x7g.d(i), strD});
    }

    public static final String d(qb1 qb1Var, sbk sbkVar) {
        String strI;
        qb1Var.getClass();
        int i = qb1Var.b;
        s6 s6Var = qb1Var.a;
        sbkVar.getClass();
        f6 f6Var = sbkVar.a;
        z8h z8hVar = qb1Var.c;
        if (z8hVar == z8h.u) {
            return (String) f6Var.p(Integer.valueOf(R.string.achievement_hidden_description), new Object[0]);
        }
        String strO = o(sbkVar);
        if (z8hVar == z8h.q && s6Var.q.size() != 1) {
            int size = s6Var.q.size();
            Object objP = f6Var.p(Integer.valueOf(j(x71.b(w81.q, qb1Var))), new Object[0]);
            String quantityString = ((Resources) sbkVar.b.t).getQuantityString(R.plurals.achievement_level_of, size, Arrays.copyOf(new Integer[]{Integer.valueOf(i), Integer.valueOf(size)}, 2));
            quantityString.getClass();
            strI = objP + strO + ((Object) quantityString);
        } else if (z8hVar == z8h.t) {
            strI = (String) f6Var.p(Integer.valueOf(R.string.achievement_locked), new Object[0]);
        } else if (s6Var.q.size() == 1) {
            strI = (String) f6Var.p(Integer.valueOf(R.string.achievement_earned), new Object[0]);
        } else {
            strI = i >= s6Var.q.size() ? (String) f6Var.p(Integer.valueOf(R.string.achievement_top_level), new Object[0]) : i(qb1Var, sbkVar);
        }
        return f6Var.p(Integer.valueOf(k(s6Var)), new Object[0]) + strO + strI;
    }

    public static final void e(ph4 ph4Var, e17 e17Var) {
        ph4 ph4Var2;
        e17Var.getClass();
        ew ewVar = e17Var.a;
        float f = e17Var.b;
        float f2 = -f;
        float f3 = e17Var.c;
        float f4 = -f3;
        ((p26) ph4Var.E0().t).E(f2, f4);
        try {
            ph4Var2 = ph4Var;
            try {
                ph4.d1(ph4Var2, ewVar, a, e17Var.e, null, 56);
                ((p26) ph4Var2.E0().t).E(-f2, -f4);
                float f5 = f * 0.8f;
                float f6 = f3 * 0.8f;
                ((p26) ph4Var2.E0().t).E(f5, f6);
                try {
                    ph4.d1(ph4Var2, ewVar, b, e17Var.e, null, 56);
                    ((p26) ph4Var2.E0().t).E(-f5, -f6);
                    ph4.d1(ph4Var2, ewVar, e17Var.d, e17Var.e, null, 56);
                } catch (Throwable th) {
                    ((p26) ph4Var2.E0().t).E(-f5, -f6);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                ((p26) ph4Var2.E0().t).E(-f2, -f4);
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            ph4Var2 = ph4Var;
        }
    }

    public static final int f(float f, float f2) {
        return (int) Math.ceil(f * f2);
    }

    public static final int g(s6 s6Var) {
        switch (s6Var.ordinal()) {
            case 0:
                return R.plurals.achievement_fact_final_credits;
            case 1:
                return R.plurals.achievement_fact_long_haul;
            case 2:
                return R.plurals.achievement_fact_season_finale;
            case 3:
                return R.plurals.achievement_fact_pilot_episode;
            case 4:
                return R.plurals.achievement_fact_archive_reel;
            case 5:
                return R.plurals.achievement_fact_full_palette;
            case 6:
                return R.plurals.achievement_fact_atlas;
            case 7:
                return R.plurals.achievement_fact_directors_cut;
            case 8:
                return R.plurals.achievement_fact_familiar_face;
            case 9:
                return R.plurals.achievement_fact_month_by_month;
            case 10:
                return R.plurals.achievement_fact_double_feature;
            case 11:
                return R.plurals.achievement_fact_day_one;
            case 12:
                return R.string.achievement_fact_time_warp;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return R.string.achievement_fact_full_circle;
            case 14:
                return R.plurals.achievement_fact_ticket_stubs;
            case 15:
                return R.plurals.achievement_fact_remote_control;
            case 16:
                return R.plurals.achievement_fact_running_time;
            case 17:
                return R.plurals.achievement_fact_scorecard;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final float[] h(qb1 qb1Var) {
        qb1Var.getClass();
        if (qb1Var.c == z8h.u) {
            return (float[]) v8.s.getValue();
        }
        cvg cvgVar = v8.a;
        s6 s6Var = qb1Var.a;
        s6Var.getClass();
        switch (s6Var.ordinal()) {
            case 0:
                return (float[]) v8.d.getValue();
            case 1:
                return (float[]) v8.e.getValue();
            case 2:
                return (float[]) v8.f.getValue();
            case 3:
                return (float[]) v8.g.getValue();
            case 4:
                return (float[]) v8.j.getValue();
            case 5:
                return (float[]) v8.k.getValue();
            case 6:
                return (float[]) v8.l.getValue();
            case 7:
                return (float[]) v8.m.getValue();
            case 8:
                return (float[]) v8.n.getValue();
            case 9:
                return (float[]) v8.p.getValue();
            case 10:
                return (float[]) v8.h.getValue();
            case 11:
                return (float[]) v8.i.getValue();
            case 12:
                return (float[]) v8.q.getValue();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return (float[]) v8.r.getValue();
            case 14:
                return (float[]) v8.a.getValue();
            case 15:
                return (float[]) v8.b.getValue();
            case 16:
                return (float[]) v8.c.getValue();
            case 17:
                return (float[]) v8.o.getValue();
            default:
                qp3.c();
                return null;
        }
    }

    public static final String i(qb1 qb1Var, sbk sbkVar) {
        qb1Var.getClass();
        sbkVar.getClass();
        int size = qb1Var.a.q.size();
        String str = (String) sbkVar.a.p(Integer.valueOf(j(x71.b(w81.q, qb1Var))), new Object[0]);
        String quantityString = ((Resources) sbkVar.b.t).getQuantityString(R.plurals.achievement_level_line, size, Arrays.copyOf(new Object[]{str, Integer.valueOf(qb1Var.b), Integer.valueOf(size)}, 3));
        quantityString.getClass();
        return quantityString;
    }

    public static final int j(w81 w81Var) {
        w81Var.getClass();
        switch (w81Var.ordinal()) {
            case 0:
                return R.string.achievement_level_bronze;
            case 1:
                return R.string.achievement_level_silver;
            case 2:
                return R.string.achievement_level_gold;
            case 3:
                return R.string.achievement_level_platinum;
            case 4:
                return R.string.achievement_level_sapphire;
            case 5:
                return R.string.achievement_level_ruby;
            case 6:
                return R.string.achievement_level_emerald;
            case 7:
                return R.string.achievement_level_diamond;
            case 8:
                return R.string.achievement_locked;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final int k(s6 s6Var) {
        s6Var.getClass();
        switch (s6Var.ordinal()) {
            case 0:
                return R.string.achievement_final_credits;
            case 1:
                return R.string.achievement_long_haul;
            case 2:
                return R.string.achievement_season_finale;
            case 3:
                return R.string.achievement_pilot_episode;
            case 4:
                return R.string.achievement_archive_reel;
            case 5:
                return R.string.achievement_full_palette;
            case 6:
                return R.string.achievement_atlas;
            case 7:
                return R.string.achievement_directors_cut;
            case 8:
                return R.string.achievement_familiar_face;
            case 9:
                return R.string.achievement_month_by_month;
            case 10:
                return R.string.achievement_double_feature;
            case 11:
                return R.string.achievement_day_one;
            case 12:
                return R.string.achievement_time_warp;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return R.string.achievement_full_circle;
            case 14:
                return R.string.achievement_ticket_stubs;
            case 15:
                return R.string.achievement_remote_control;
            case 16:
                return R.string.achievement_running_time;
            case 17:
                return R.string.achievement_scorecard;
            default:
                qp3.c();
                return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00df  */
    /* JADX WARN: Code duplicated, block: B:28:0x010c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0116  */
    /* JADX WARN: Code duplicated, block: B:34:0x0132  */
    /* JADX WARN: Code duplicated, block: B:39:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x016a  */
    /* JADX WARN: Code duplicated, block: B:43:0x016d  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:1: B:32:0x012c->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0107, code lost:
    
        if (defpackage.t81.b(r13, r12, r2, r12 / r16, r11) != r3) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0107 -> B:27:0x0109). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(defpackage.cqc r17, float r18, boolean r19, int r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z6.l(cqc, float, boolean, int, la3):java.lang.Object");
    }

    public static final k3b m(qb1 qb1Var) {
        Integer num;
        qb1Var.getClass();
        if (qb1Var.a.q.size() != 1) {
            nba nbaVar = f81.b(qb1Var, mp4.q, null).c;
            kba kbaVar = nbaVar instanceof kba ? (kba) nbaVar : null;
            if (kbaVar != null && (num = kbaVar.b) != null) {
                return new k3b(Integer.valueOf(num.intValue()), Integer.valueOf(kbaVar.c));
            }
        }
        return null;
    }

    public static final sbk n(uu5 uu5Var) {
        Resources resources = (Resources) uu5Var.k(st.c);
        boolean zG = uu5Var.g(resources);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new sbk(new f6(resources, (byte) 1), new t6((Object) resources, (byte) 0), new k5((byte) 3));
            uu5Var.t0(objT);
        }
        return (sbk) objT;
    }

    public static final String o(sbk sbkVar) {
        sbkVar.getClass();
        return (String) sbkVar.a.p(Integer.valueOf(R.string.achievement_a11y_separator), new Object[0]);
    }

    public static final int p(epi epiVar) {
        int iOrdinal = epiVar.ordinal();
        if (iOrdinal == 0) {
            return R.string.achievement_unlock_earned;
        }
        if (iOrdinal == 1) {
            return R.string.achievement_unlock_new_level;
        }
        if (iOrdinal == 2) {
            return R.string.achievement_top_level;
        }
        if (iOrdinal == 3) {
            return R.string.achievement_unlock_secret;
        }
        qp3.c();
        return 0;
    }

    public static final String q(m9 m9Var, sbk sbkVar) {
        String quantityString;
        s6 s6Var = m9Var.a;
        sbkVar.getClass();
        String strP = nsh.p(m9Var);
        if (strP == null) {
            strP = "";
        }
        if (s6Var.v) {
            quantityString = (String) sbkVar.a.p(Integer.valueOf(g(s6Var)), new String[]{strP});
        } else {
            int iV = f81.v(s6Var, m9Var.d);
            quantityString = ((Resources) sbkVar.b.t).getQuantityString(g(s6Var), iV, Arrays.copyOf(new String[]{x7g.d(iV), strP}, 2));
            quantityString.getClass();
        }
        return nsh.p(m9Var) != null ? quantityString : xcg.z1(xcg.A1(xcg.y1(quantityString).toString(), ':', 65306)).toString();
    }
}
