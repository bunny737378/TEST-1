package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import com.cinopsys.movieshows.R;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q6e {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;

    public static String A(st1 st1Var) {
        byte[] bArr;
        int size = st1Var.size();
        if (size == 0) {
            bArr = m67.a;
        } else {
            byte[] bArr2 = new byte[size];
            st1Var.e(size, bArr2);
            bArr = bArr2;
        }
        return B(bArr);
    }

    public static String B(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b2 : bArr) {
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final long C(w4h w4hVar, long j) {
        rma rmaVar;
        dh7 dh7VarF = w4hVar.f();
        if (dh7VarF != null) {
            dh7 dh7VarC = w4hVar.c();
            if (dh7VarC != null) {
                rmaVar = new rma((dh7VarF.w() && dh7VarC.w()) ? dh7VarF.S(dh7VarC, j) : j);
            } else {
                rmaVar = null;
            }
            if (rmaVar != null) {
                return rmaVar.a;
            }
        }
        return j;
    }

    public static int D(Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }

    public static final int E(jqb jqbVar) {
        jqbVar.getClass();
        switch (jqbVar.ordinal()) {
            case 0:
                return R.string.filter_preset_any;
            case 1:
                return R.string.filter_runtime_lt_90_min;
            case 2:
                return R.string.filter_runtime_90_120_min;
            case 3:
                return R.string.filter_runtime_2_3_hrs;
            case 4:
                return R.string.filter_runtime_3_plus_hrs;
            case 5:
                return R.string.filter_rating_5_plus;
            case 6:
                return R.string.filter_rating_6_plus;
            case 7:
                return R.string.filter_rating_7_plus;
            case 8:
                return R.string.filter_rating_8_plus;
            case 9:
                return R.string.filter_rating_9_plus;
            case 10:
                return R.string.filter_year_plus;
            case 11:
                return R.string.filter_year_decade;
            case 12:
                return R.string.older;
            default:
                qp3.c();
                return 0;
        }
    }

    public static final jw6 F() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Filled.StarHalf", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(22.0f, 9.24f, -7.19f, -0.62f);
        q6bVarJ.h(12.0f, 2.0f);
        q6bVarJ.h(9.19f, 8.63f);
        q6bVarJ.h(2.0f, 9.24f);
        q6bVarJ.i(5.46f, 4.73f);
        q6bVarJ.h(5.82f, 21.0f);
        q6bVarJ.h(12.0f, 17.27f);
        q6bVarJ.h(18.18f, 21.0f);
        bvc.t(q6bVarJ, -1.63f, -7.03f, 22.0f, 9.24f);
        q6bVarJ.j(12.0f, 15.4f);
        q6bVarJ.n(6.1f);
        q6bVarJ.i(1.71f, 4.04f);
        q6bVarJ.i(4.38f, 0.38f);
        q6bVarJ.i(-3.32f, 2.88f);
        bvc.t(q6bVarJ, 1.0f, 4.28f, 12.0f, 15.4f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final ieg G(String str) {
        if (str.equals(mad.EMAIL.a())) {
            return feg.b;
        }
        if (str.equals(mad.DISPLAY_NAME.a())) {
            return eeg.b;
        }
        if (str.equals(mad.PHONE_NUMBER.a())) {
            return heg.b;
        }
        return str.equals(mad.FCM_TOKENS.a()) ? geg.b : new deg(str);
    }

    public static final jw6 H() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Sync", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(12.0f, 4.0f, 12.0f, 1.0f);
        q6bVarE.h(8.0f, 5.0f);
        q6bVarE.i(4.0f, 4.0f);
        q6bVarE.h(12.0f, 6.0f);
        q6bVarE.e(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        q6bVarE.e(0.0f, 1.01f, -0.25f, 1.97f, -0.7f, 2.8f);
        q6bVarE.i(1.46f, 1.46f);
        q6bVarE.d(19.54f, 15.03f, 20.0f, 13.57f, 20.0f, 12.0f);
        q6bVarE.e(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        q6bVarE.c();
        q6bVarE.j(12.0f, 18.0f);
        q6bVarE.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        q6bVarE.e(0.0f, -1.01f, 0.25f, -1.97f, 0.7f, -2.8f);
        q6bVarE.h(5.24f, 7.74f);
        q6bVarE.d(4.46f, 8.97f, 4.0f, 10.43f, 4.0f, 12.0f);
        q6bVarE.e(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        q6bVarE.o(3.0f);
        q6bVarE.i(4.0f, -4.0f);
        q6bVarE.i(-4.0f, -4.0f);
        q6bVarE.o(3.0f);
        q6bVarE.c();
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x004e  */
    public static final boolean I(Set set, jsh jshVar, boolean z, boolean z2) {
        boolean z3;
        set.getClass();
        Set set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            int iOrdinal = ((v9g) it.next()).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            z3 = z;
                        } else {
                            if (iOrdinal != 4) {
                                qp3.c();
                                return false;
                            }
                            z3 = z2;
                        }
                    } else if (jshVar == jsh.t) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else if (jshVar == jsh.u) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else if (jshVar == jsh.v) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    public static final wh9 J(f8f f8fVar) {
        f8fVar.getClass();
        String str = f8fVar.c;
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 3714) {
            if (iHashCode != 92962932) {
                if (iHashCode == 104087344 && str.equals("movie")) {
                    return wh9.t;
                }
                return null;
            }
            if (!str.equals("anime")) {
                return null;
            }
        } else if (!str.equals("tv")) {
            return null;
        }
        return wh9.u;
    }

    public static final void K(q0h q0hVar) {
        l42 l42Var = q0hVar.u;
        int length = l42Var.length();
        int length2 = l42Var.length() + 1;
        if (length < 0 || length >= length2) {
            m17.a("Expected " + length + " to be in [0, " + length2 + ")");
        }
        q0hVar.y = ual.c(length, length);
    }

    public static final String L(f8f f8fVar) {
        f8fVar.getClass();
        String str = f8fVar.d;
        if (str == null || xcg.X0(str)) {
            return null;
        }
        StringBuilder sbT = tb2.t("https://wsrv.nl/?url=https://simkl.in/", "posters", "/", str, "_m");
        sbT.append(".webp&q=90");
        return sbT.toString();
    }

    public static Object M(bjd bjdVar, String str, la3 la3Var) {
        return vbb.D0(bjdVar, str, la3Var);
    }

    public static String N(ep1 ep1Var, Charset charset, int i) {
        if ((i & 1) != 0) {
            charset = g52.a;
        }
        ep1Var.getClass();
        charset.getClass();
        for (long j = 1; ep1Var.request(j); j <<= 1) {
        }
        return c6e.r0(ep1Var, ep1Var.u, charset);
    }

    public static final mge O(kie kieVar, lhe lheVar, qfe qfeVar, qge qgeVar, et5 et5Var, uu5 uu5Var) {
        et5 et5Var2;
        kieVar.getClass();
        lheVar.getClass();
        qgeVar.getClass();
        Context context = (Context) uu5Var.k(st.b);
        Object objD0 = ual.d0(R.string.feedback_email_subject, uu5Var);
        boolean zI = uu5Var.i(kieVar);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zI || objT == obj) {
            Object wfbVar = new wfb(1, kieVar, kie.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/settings/SettingsAction;)V", 0, (byte) 21);
            uu5Var.t0(wfbVar);
            objT = wfbVar;
        }
        gt5 gt5Var = (gt5) ((fu5) objT);
        String str = qfeVar.c;
        et5 et5Var3 = qgeVar.a;
        if (et5Var == null) {
            uu5Var.i0(-1418694062);
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new s1e((byte) 5);
                uu5Var.t0(objT2);
            }
            uu5Var.r(false);
            et5Var2 = (et5) objT2;
        } else {
            uu5Var.i0(646971158);
            uu5Var.r(false);
            et5Var2 = et5Var;
        }
        boolean zI2 = uu5Var.i(kieVar);
        Object objT3 = uu5Var.T();
        if (zI2 || objT3 == obj) {
            objT3 = new o31(kieVar, (byte) 8);
            uu5Var.t0(objT3);
        }
        et5 et5Var4 = (et5) objT3;
        boolean zI3 = uu5Var.i(context);
        Object objT4 = uu5Var.T();
        if (zI3 || objT4 == obj) {
            objT4 = new r31(context, (byte) 2);
            uu5Var.t0(objT4);
        }
        gt5 gt5Var2 = (gt5) objT4;
        boolean zI4 = uu5Var.i(kieVar) | uu5Var.g(objD0) | uu5Var.i(context);
        Object objT5 = uu5Var.T();
        if (zI4 || objT5 == obj) {
            objT5 = new etd((Object) kieVar, (Object) context, objD0, (byte) 1);
            uu5Var.t0(objT5);
        }
        return new mge(lheVar, gt5Var, qfeVar, str, et5Var3, et5Var2, qgeVar, et5Var4, gt5Var2, (et5) objT5);
    }

    public static final dr6 P(kie kieVar, gl glVar, lhe lheVar, zk zkVar, qfe qfeVar, qge qgeVar, et5 et5Var, qp7 qp7Var, uu5 uu5Var, int i, int i2) {
        kieVar.getClass();
        lheVar.getClass();
        zkVar.getClass();
        qgeVar.getClass();
        et5 et5Var2 = (i2 & 64) != 0 ? null : et5Var;
        qp7 qp7Var2 = (i2 & 128) != 0 ? null : qp7Var;
        mge mgeVarO = O(kieVar, lheVar, qfeVar, qgeVar, et5Var2, uu5Var);
        boolean zI = uu5Var.i(glVar);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (zI || objT == jy1Var) {
            wfb wfbVar = new wfb(1, glVar, gl.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/settings/advanced/AdvancedSettingsAction;)V", 0, (byte) 22);
            uu5Var.t0(wfbVar);
            objT = wfbVar;
        }
        gt5 gt5Var = (gt5) ((fu5) objT);
        String str = qfeVar.c;
        boolean z = qfeVar.h;
        boolean z2 = qp7Var2 != null ? qp7Var2.a : false;
        dj djVar = new dj(qgeVar.f, qgeVar.g, qgeVar.h, qgeVar.i, qgeVar.j, qgeVar.k);
        gt5 gt5Var2 = qp7Var2 != null ? qp7Var2.b : null;
        if (gt5Var2 == null) {
            uu5Var.i0(-652610565);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new kge((byte) 21);
                uu5Var.t0(objT2);
            }
            gt5Var2 = (gt5) objT2;
        } else {
            uu5Var.i0(810231419);
        }
        uu5Var.r(false);
        gt5 gt5Var3 = gt5Var2;
        et5 et5Var3 = qp7Var2 != null ? qp7Var2.c : null;
        if (et5Var3 == null) {
            uu5Var.i0(-652474661);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new s1e((byte) 6);
                uu5Var.t0(objT3);
            }
            et5Var3 = (et5) objT3;
        } else {
            uu5Var.i0(810235183);
        }
        uu5Var.r(false);
        return new dr6(mgeVarO, new ak(zkVar, gt5Var, str, z, z2, djVar, gt5Var3, et5Var3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    public static final qfe Q(lhe lheVar, rkg rkgVar, zk zkVar, uu5 uu5Var) {
        ?? r13;
        lheVar.getClass();
        rkgVar.getClass();
        zkVar.getClass();
        boolean z = ((ih) uu5Var.k(v8k.e)).a;
        wv0 wv0Var = lheVar.d0;
        String strN = e77.n(wv0Var, uu5Var);
        wv0 wv0Var2 = rkgVar.a;
        wv0Var2.getClass();
        boolean zB = rkgVar.a(wv0Var2).b();
        boolean z2 = lheVar.c0;
        boolean z3 = true;
        boolean z4 = false;
        if (lheVar.g != v4c.u) {
            z3 = false;
        }
        if (z2 && lheVar.l0 != null) {
            z4 = true;
        }
        boolean z5 = (!zB || lheVar.i0 == null) ? z4 : z3;
        Set set = gw0.b;
        boolean z6 = wv0Var == wv0.w ? z3 : z4;
        String str = lheVar.v0;
        boolean z7 = !((str == null || xcg.X0(str)) ? z3 : false);
        v2 v2Var = rkgVar.b;
        if (v2Var == null || !v2Var.isEmpty()) {
            Iterator it = v2Var.iterator();
            r13 = z4;
            while (it.hasNext()) {
                if (((hw0) it.next()).b() && (r13 = r13 + 1) < 0) {
                    bn1.a0();
                    throw null;
                }
            }
        } else {
            r13 = z4;
        }
        return new qfe(z2, z, strN, z3, z4, z5, z6, zB, z7, true, r13 >= 2 ? z3 : z4);
    }

    public static final String R(v30 v30Var, String str, String str2) {
        v30Var.getClass();
        str.getClass();
        return (v30Var != v30.v || str2 == null || xcg.X0(str2)) ? str : str2;
    }

    public static final void S(q0h q0hVar, int i, int i2) {
        q0hVar.g(ual.c(zsk.u(i, 0, q0hVar.u.length()), zsk.u(i2, 0, q0hVar.u.length())));
    }

    public static sr9 T(sr9 sr9Var, float f, fje fjeVar, long j, long j2, int i) {
        boolean z = cf4.b(f, 0.0f) > 0;
        return (cf4.b(f, 0.0f) > 0 || z) ? sr9Var.K(new xie(f, fjeVar, z, (i & 8) != 0 ? -72057594037927936L : j, (i & 16) == 0 ? j2 : -72057594037927936L)) : sr9Var;
    }

    public static final deb U(swf swfVar) {
        swfVar.getClass();
        deb debVarD = deb.v;
        if (swfVar.a) {
            debVarD = debVarD.d(v9g.q);
        }
        if (swfVar.b) {
            debVarD = debVarD.d(v9g.t);
        }
        if (swfVar.c) {
            debVarD = debVarD.d(v9g.u);
        }
        if (swfVar.d) {
            debVarD = debVarD.d(v9g.v);
        }
        return swfVar.e ? debVarD.d(v9g.w) : debVarD;
    }

    public static ece V(gce gceVar, tge tgeVar, int i, int i2, jw6 jw6Var, Integer num, kge kgeVar, gt5 gt5Var, ut5 ut5Var, int i3) {
        kge kgeVar2 = (i3 & 64) != 0 ? null : kgeVar;
        gceVar.getClass();
        jw6Var.getClass();
        return new ece(gceVar, tgeVar, i, Integer.valueOf(i2), num, kgeVar2, (gt5) null, new cz2(-131528090, true, new op5(jw6Var, i, i2, gt5Var, ut5Var)));
    }

    public static final b1d W(dh7 dh7Var) {
        b1d b1dVarE = i53.e(dh7Var, true);
        long jK = dh7Var.K(b1dVarE.g());
        float f = b1dVarE.c;
        float f2 = b1dVarE.d;
        return qgl.e(jK, dh7Var.K((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L)));
    }

    public static final nui X(nui nuiVar, rui ruiVar) {
        String str;
        nuiVar.getClass();
        if (ruiVar == null) {
            return nuiVar;
        }
        String str2 = nuiVar.e;
        String str3 = (str2 == null && ((str2 = ruiVar.b) == null || xcg.X0(str2))) ? null : str2;
        String str4 = nuiVar.f;
        String str5 = (str4 == null && ((str4 = ruiVar.p) == null || xcg.X0(str4))) ? null : str4;
        String string = nuiVar.g;
        String str6 = (string == null && ((str = ruiVar.i) == null || (string = xcg.y1(str).toString()) == null || string.length() <= 0)) ? null : string;
        String strN0 = nuiVar.h;
        if (strN0 == null) {
            strN0 = cz1.n0(ruiVar.h);
        }
        return new nui(nuiVar.a, nuiVar.b, nuiVar.c, nuiVar.d, str3, str5, str6, strN0, nuiVar.i || ruiVar.f);
    }

    public static final void a(final vke vkeVar, final dz1 dz1Var, final float f, final float f2, final ut5 ut5Var, final gt5 gt5Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        uu5Var.k0(313730743);
        int i2 = i | (uu5Var.g(vkeVar) ? 4 : 2) | (uu5Var.g(dz1Var) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128) | (uu5Var.d(f2) ? 2048 : 1024) | (uu5Var.i(ut5Var) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.g(sr9Var) ? 1048576 : 524288);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            sr9 sr9VarW = v76.w(dtk.g(ttf.q(sr9Var, f, f2), khd.b(8.0f)), ((pl8) uu5Var.k(sl8.a)).a.r, qt.e);
            boolean z = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new njc(vkeVar, (byte) 23);
                uu5Var.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarW, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarA);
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
            v76.d(Boolean.valueOf(dz1Var.a(vkeVar)), ttf.d(pr9.q, 1.0f), ayc.o0(g06.f(uu5Var) ? 0 : 180, 0, null, 6), "card-ready", ul8.N(1858745170, new qf0(vkeVar, dz1Var, f, ut5Var, gt5Var), uu5Var), uu5Var, 27696, 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(dz1Var, f, f2, ut5Var, gt5Var, sr9Var, i) { // from class: vme
                public final /* synthetic */ dz1 t;
                public final /* synthetic */ float u;
                public final /* synthetic */ float v;
                public final /* synthetic */ ut5 w;
                public final /* synthetic */ gt5 x;
                public final /* synthetic */ sr9 y;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    q6e.a(this.q, this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(int i, dz1 dz1Var, gt5 gt5Var, ut5 ut5Var, uu5 uu5Var, sr9 sr9Var, ome omeVar, Map map) {
        int i2;
        uu5Var.k0(-242001387);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(omeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(dz1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var.g(map) : uu5Var.i(map) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(ut5Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            qt.a(sr9Var, null, ul8.N(2018351999, new mi9((Object) omeVar, (Object) omeVar.c, gt5Var, (Object) dz1Var, (Object) map, (Object) ut5Var, (byte) 8), uu5Var), uu5Var, ((i2 >> 9) & 14) | 3072, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new az2((Object) omeVar, (Object) dz1Var, (Object) map, (Object) sr9Var, (Object) gt5Var, (Object) ut5Var, i, (byte) 2);
        }
    }

    public static final void c(vke vkeVar, dz1 dz1Var, float f, ut5 ut5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        fz1 fz1Var;
        uu5Var.k0(2000525091);
        byte b2 = 2;
        int i2 = i | (uu5Var.g(vkeVar) ? 4 : 2) | (uu5Var.g(dz1Var) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128) | (uu5Var.i(ut5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            f56 f56Var = (f56) uu5Var.k(x13.d);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new g56(f56Var);
                uu5Var.t0(objT);
            }
            j56 j56Var = ((g56) objT).t;
            boolean zI = ((i2 & 7168) == 2048) | uu5Var.i(j56Var);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new hyd((Object) ut5Var, (Object) j56Var, (byte) 5);
                uu5Var.t0(objT2);
            }
            sg7 sg7Var = j56.C;
            jn4.c(j56Var, (gt5) objT2, uu5Var);
            float fY0 = ((w04) uu5Var.k(x13.e)).y0(f) / 1080.0f;
            sr9 sr9VarY = ttf.y(pr9.q, f81.a, true);
            boolean zD = uu5Var.d(fY0);
            Object objT3 = uu5Var.T();
            if (zD || objT3 == obj) {
                objT3 = new x22(fY0, (byte) 20);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarZ = ick.Z(sr9VarY, (gt5) objT3);
            boolean zI2 = uu5Var.i(j56Var);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == obj) {
                objT4 = new p5d(j56Var, b2);
                uu5Var.t0(objT4);
            }
            sr9 sr9VarT = bv3.t(sr9VarZ, (gt5) objT4);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            mzf mzfVar = dz1Var.c;
            if (vkeVar instanceof rke) {
                rke rkeVar = (rke) vkeVar;
                String str = rkeVar.r;
                rt6 rt6Var = str != null ? (rt6) mzfVar.get(str) : null;
                String str2 = rkeVar.s;
                rt6 rt6Var2 = str2 != null ? (rt6) mzfVar.get(str2) : null;
                String str3 = rkeVar.t;
                rt6 rt6Var3 = str3 != null ? (rt6) mzfVar.get(str3) : null;
                String str4 = rkeVar.y;
                fz1Var = new fz1(rt6Var, rt6Var2, rt6Var3, str4 != null ? (rt6) mzfVar.get(str4) : null, null, null, null, null, 240);
            } else {
                if (!(vkeVar instanceof lke)) {
                    qp3.c();
                    return;
                }
                lke lkeVar = (lke) vkeVar;
                String str5 = lkeVar.i;
                rt6 rt6Var4 = str5 != null ? (rt6) mzfVar.get(str5) : null;
                String str6 = lkeVar.j;
                rt6 rt6Var5 = str6 != null ? (rt6) mzfVar.get(str6) : null;
                List listG = lkeVar.g();
                ArrayList arrayList = new ArrayList();
                Iterator it = listG.iterator();
                while (it.hasNext()) {
                    rt6 rt6Var6 = (rt6) mzfVar.get((String) it.next());
                    if (rt6Var6 != null) {
                        arrayList.add(rt6Var6);
                    }
                }
                mx6 mx6VarH0 = ayc.h0(arrayList);
                mx6 mx6Var = lkeVar.z;
                ArrayList arrayList2 = new ArrayList(rl2.t0(mx6Var, 10));
                Iterator<E> it2 = mx6Var.iterator();
                while (it2.hasNext()) {
                    String str7 = ((ske) it2.next()).b;
                    arrayList2.add(str7 != null ? (rt6) mzfVar.get(str7) : null);
                }
                mx6 mx6VarH1 = ayc.h0(arrayList2);
                jke jkeVar = lkeVar.B;
                Iterable<String> iterable = jkeVar != null ? jkeVar.g : null;
                if (iterable == null) {
                    iterable = mp4.q;
                }
                ArrayList arrayList3 = new ArrayList();
                for (String str8 : iterable) {
                    rt6 rt6Var7 = (rt6) mzfVar.get(str8);
                    k3b k3bVar = rt6Var7 != null ? new k3b(str8, rt6Var7) : null;
                    if (k3bVar != null) {
                        arrayList3.add(k3bVar);
                    }
                }
                fz1Var = new fz1(null, null, null, rt6Var4, rt6Var5, mx6VarH0, mx6VarH1, jk8.b0(arrayList3), 7);
            }
            fke.k(vkeVar, fz1Var, gt5Var, uu5Var, (i2 & 14) | ((i2 >> 6) & 896));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x17(vkeVar, dz1Var, f, ut5Var, gt5Var, i);
        }
    }

    public static final void d(int i, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        sr9 sr9Var2;
        et5Var.getClass();
        uu5Var.k0(-1670349858);
        int i3 = i2 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | 384;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            jhd jhdVar = khd.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(pr9Var, jhdVar);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(ayc.q(v76.w(sr9VarG, ((pl8) uu5Var.k(zk4Var)).a.a, qt.e), false, null, null, et5Var, 15), 6.0f, 2.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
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
            String strValueOf = i > 99 ? "99+" : String.valueOf(i);
            r4h.b(strValueOf, null, ((pl8) uu5Var.k(zk4Var)).a.b, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.o, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oj3(i, et5Var, sr9Var2, i2, (byte) 3);
        }
    }

    public static final void e(final String str, final boolean z, final et5 et5Var, boolean z2, String str2, uu5 uu5Var, final int i, final int i2) {
        boolean z3;
        int i3;
        String str3;
        int i4;
        final boolean z4;
        final String str4;
        long j;
        long jC;
        String str5;
        boolean z5;
        sr9 sr9VarB;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var2.k0(1939047532);
        int i5 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            z3 = z2;
        } else {
            z3 = z2;
            i3 = i5 | (uu5Var2.h(z3) ? 2048 : 1024);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i4 = i3 | 24576;
            str3 = str2;
        } else {
            str3 = str2;
            i4 = i3 | (uu5Var2.g(str3) ? 16384 : 8192);
        }
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            if (i6 != 0) {
                z3 = false;
            }
            if (i7 != 0) {
                str3 = null;
            }
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            boolean z6 = z || z3;
            zk4 zk4Var = sl8.a;
            boolean z7 = z6;
            long jG = qf2.g(((pl8) uu5Var2.k(zk4Var)).a.r, uu5Var2);
            boolean z8 = z3;
            String str6 = str3;
            int i8 = i4;
            zz zzVarB = b00.b(z7 ? 1.0f : 0.0f, pp6.z(), "chipSelected", null, uu5Var2, 3072, 20);
            if (z8) {
                uu5Var2.i0(-1144378095);
                uu5Var2.r(false);
                j = -7536924575137792L;
            } else if (z) {
                uu5Var2.i0(-1144318823);
                j = ((hc2) uu5Var2.k(p6h.g)).k;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1144252421);
                j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
            }
            zz zzVarA = lsf.a(j, pp6.z(), "chipContent", uu5Var2, 384, 8);
            zz zzVarA2 = lsf.a(qf2.f(z7, uu5Var2), pp6.z(), "chipBorder", uu5Var2, 384, 8);
            zz zzVarA3 = b00.a(z7 ? 0.0f : 1.0f, pp6.z(), "chipBorderWidth", uu5Var, 384, 8);
            if (z8) {
                uu5Var.i0(-1143746377);
                uu5Var.r(false);
                jC = wl2.c(0.16f, -7536924575137792L);
            } else {
                uu5Var.i0(-1143678301);
                jC = ((hc2) uu5Var.k(p6h.g)).j;
                uu5Var.r(false);
            }
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            c30 c30VarB0 = qgl.b0(c3aVar, 0.92f, uu5Var, 54, 0);
            vm1 vm1VarE0 = qgl.e0(z7, et5Var, uu5Var);
            float fFloatValue = ((Number) c30VarB0.t.getValue()).floatValue();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(q7b.i0(pr9Var, fFloatValue, fFloatValue), z3gVar);
            dl6 dl6Var = qt.e;
            sr9 sr9VarP = ayc.p(ual.d(v76.w(v76.w(sr9VarG, jG, dl6Var), wl2.c(((Number) zzVarB.getValue()).floatValue() * wl2.d(jC), jC), dl6Var), ((cf4) zzVarA3.getValue()).q, ((wl2) zzVarA2.getValue()).a, z3gVar), c3aVar, sfd.a(false, 0.0f, 0L, null, 255), false, null, null, vm1VarE0, 28);
            if (str6 != null) {
                uu5Var.i0(-1142975345);
                boolean z9 = (i8 & 57344) == 16384;
                Object objT2 = uu5Var.T();
                if (z9 || objT2 == jy1Var) {
                    str5 = str6;
                    objT2 = new bj9(str5, (byte) 18);
                    uu5Var.t0(objT2);
                } else {
                    str5 = str6;
                }
                z5 = false;
                sr9VarB = a8e.b(pr9Var, false, (gt5) objT2);
                uu5Var.r(false);
            } else {
                str5 = str6;
                z5 = false;
                uu5Var.i0(-1142868922);
                uu5Var.r(false);
                sr9VarB = pr9Var;
            }
            sr9 sr9VarG0 = leg.G0(sr9VarP.K(sr9VarB), 8.0f, 10.0f);
            wa9 wa9VarC = tn1.c(xe8.y, z5);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z10 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z10) {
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
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            String str7 = str5;
            ul8.e(z7, null, qr4.f(ayc.o0(150, 0, null, 6), 0.0f, 2).a(qr4.b(ayc.e0(1.0f, 1500.0f, null, 4), null, 14)), qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2).a(qr4.j(ayc.e0(1.0f, 1500.0f, null, 4), null, 14)), null, ul8.N(-279085010, new x65(z8, (Object) zzVarA, (byte) 3), uu5Var), uu5Var, 1572870, 18);
            r4h.b(str, null, ((wl2) zzVarA.getValue()).a, null, 0L, null, null, 0L, z8 ? j0h.d : null, new xyg(3), 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, i8 & 14, 24960, 109050);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
            z4 = z8;
            str4 = str7;
        } else {
            uu5Var2.b0();
            z4 = z3;
            str4 = str3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, z, et5Var, z4, str4, i, i2) { // from class: p6e
                public final /* synthetic */ String q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ String w;
                public final /* synthetic */ byte x;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.x = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    q6e.e(this.q, this.t, this.u, this.v, this.w, (uu5) obj, iK, this.x);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(final int i, final dz1 dz1Var, final gt5 gt5Var, final ut5 ut5Var, uu5 uu5Var, final sr9 sr9Var, final ome omeVar, final Map map) {
        f0d f0dVarW;
        ut5 ut5Var2;
        boolean z;
        omeVar.getClass();
        dz1Var.getClass();
        map.getClass();
        gt5Var.getClass();
        ut5Var.getClass();
        uu5Var.k0(1022443507);
        int i2 = i | (uu5Var.g(omeVar) ? 4 : 2) | (uu5Var.g(dz1Var) ? 32 : 16) | (uu5Var.g(map) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.g(sr9Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            if (((k0) omeVar.c).isEmpty()) {
                uu5Var.i0(-293266573);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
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
                if (omeVar.b) {
                    uu5Var.i0(418285717);
                    z = false;
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 63);
                    uu5Var.r(false);
                } else {
                    z = false;
                    uu5Var.i0(418351282);
                    h6e.d(0, uu5Var, null, ual.d0(R.string.share_card_screen_empty, uu5Var));
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                uu5Var.r(z);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var2 = new ut5(omeVar, dz1Var, map, gt5Var, ut5Var, sr9Var, i, b2) { // from class: wme
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ ome t;
                    public final /* synthetic */ dz1 u;
                    public final /* synthetic */ Map v;
                    public final /* synthetic */ gt5 w;
                    public final /* synthetic */ ut5 x;
                    public final /* synthetic */ sr9 y;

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
                                q6e.f(nal.K(24577), this.u, this.w, this.x, (uu5) obj, this.y, this.t, this.v);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                q6e.f(nal.K(24577), this.u, this.w, this.x, (uu5) obj, this.y, this.t, this.v);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var.i0(-292993649);
                uu5Var.r(false);
                b(196608 | (i2 & 1022) | ((i2 >> 6) & 7168) | ((i2 << 3) & 57344), dz1Var, gt5Var, ut5Var, uu5Var, sr9Var, omeVar, map);
            }
            f0dVarW.d = ut5Var2;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var2 = new ut5(omeVar, dz1Var, map, gt5Var, ut5Var, sr9Var, i, b3) { // from class: wme
                public final /* synthetic */ byte q;
                public final /* synthetic */ ome t;
                public final /* synthetic */ dz1 u;
                public final /* synthetic */ Map v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ ut5 x;
                public final /* synthetic */ sr9 y;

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
                            q6e.f(nal.K(24577), this.u, this.w, this.x, (uu5) obj, this.y, this.t, this.v);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            q6e.f(nal.K(24577), this.u, this.w, this.x, (uu5) obj, this.y, this.t, this.v);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var2;
        }
    }

    public static final void g(final int i, final List list, final gt5 gt5Var, final float f, final sr9 sr9Var, uu5 uu5Var, final int i2) {
        int i3;
        list.getClass();
        gt5Var.getClass();
        sr9Var.getClass();
        uu5Var.k0(-1130591255);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.d(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            boolean zI = uu5Var.i(list) | ((i3 & 14) == 4) | ((i3 & 7168) == 2048) | ((i3 & 896) == 256);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new e94(i, f, list, gt5Var);
                uu5Var.t0(objT);
            }
            v7h.G(sr9Var, (ut5) objT, uu5Var, (i3 >> 12) & 14, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: urf
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    q6e.g(i, list, gt5Var, f, sr9Var, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void h(zd9 zd9Var, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        long j;
        int i2;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        uu5Var2.k0(1537981214);
        int i3 = i | (uu5Var2.e(zd9Var.ordinal()) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | 384;
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            boolean z = zd9Var != zd9.q;
            if (z) {
                uu5Var2.i0(531205864);
                j = ((t8g) uu5Var2.k(w8g.a)).l;
            } else {
                uu5Var2.i0(531207207);
                j = ((pl8) uu5Var2.k(sl8.a)).a.q;
            }
            uu5Var2.r(false);
            int iOrdinal = zd9Var.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.filter_all;
            } else if (iOrdinal == 1) {
                i2 = R.string.movies;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                i2 = R.string.shows;
            }
            String strD0 = ual.d0(i2, uu5Var2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new fme(e4aVar, (byte) 29);
                uu5Var2.t0(objT2);
            }
            et5 et5Var = (et5) objT2;
            boolean zG = uu5Var2.g(strD0);
            Object objT3 = uu5Var2.T();
            if (zG || objT3 == jy1Var) {
                objT3 = new b5f(strD0, (byte) 7);
                uu5Var2.t0(objT3);
            }
            ick.g(et5Var, a8e.b(pr9Var, false, (gt5) objT3), false, null, null, null, ul8.N(1696253434, new gb6(j, z), uu5Var2), uu5Var, 1572870, 60);
            uu5Var2 = uu5Var;
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = new t7g(e4aVar, (byte) 0);
                uu5Var2.t0(objT4);
            }
            cz1.e(zBooleanValue, (et5) objT4, null, 0L, ul8.N(346934499, new dne(zd9Var, gt5Var, e4aVar, (byte) 4), uu5Var2), uu5Var2, 24624);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) zd9Var, (Object) gt5Var, (Object) sr9Var2, i, (byte) 25);
        }
    }

    public static final void i(et5 et5Var, final gt5 gt5Var, adh adhVar, uu5 uu5Var, int i) {
        adh adhVar2;
        final adh adhVar3;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(2022767550);
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | 128;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                adhVar3 = (adh) d26.R(r1d.a(adh.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                adhVar3 = adhVar;
            }
            r7.s();
            Object objT = r7.T();
            if (objT == a13.a) {
                boolean z = g86.a;
                boolean zM = dtk.m();
                List list = f85.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    e85 e85Var = (e85) obj;
                    e85Var.getClass();
                    int iOrdinal = e85Var.a.ordinal();
                    if (iOrdinal != 29 ? iOrdinal != 30 ? true : zM : z) {
                        arrayList.add(obj);
                    }
                }
                ws4 ws4Var = g66.z;
                ArrayList arrayList2 = new ArrayList(rl2.t0(ws4Var, 10));
                g2 g2Var = new g2(ws4Var);
                while (g2Var.hasNext()) {
                    g66 g66Var = (g66) g2Var.next();
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        if (((e85) obj2).b == g66Var) {
                            arrayList3.add(obj2);
                        }
                    }
                    arrayList2.add(new i66(g66Var, arrayList3));
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    if (!((i66) obj3).b.isEmpty()) {
                        arrayList4.add(obj3);
                    }
                }
                uu5Var.t0(arrayList4);
                objT = arrayList4;
            }
            final List list2 = (List) objT;
            final do7 do7VarA = fo7.a(0, 3, r7);
            final Context context = (Context) r7.k(st.b);
            final boolean zBooleanValue = ((Boolean) r7.k(n86.a)).booleanValue();
            m26.b(n86.q(r7), do7VarA, ul8.N(-554550772, new dhe(et5Var, (byte) 5), r7), v76.w(ttf.d(pr9.q, 1.0f), ((pl8) r7.k(sl8.a)).a.n, qt.e), ul8.N(-60832846, new wt5() { // from class: zch
                @Override // defpackage.wt5
                public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                    cf4 cf4Var = (cf4) obj5;
                    uu5 uu5Var2 = (uu5) obj6;
                    int iIntValue = ((Integer) obj7).intValue();
                    ((do2) obj4).getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= uu5Var2.d(cf4Var.q) ? 32 : 16;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                        boolean z2 = zBooleanValue;
                        sr9 sr9VarH0 = leg.H0(ttf.d(leg.J0(pr9.q, 0.0f, z2 ? 0.0f : 16.0f, 0.0f, 0.0f, 13), 1.0f), 16.0f, 0.0f, 2);
                        s1b s1bVarM = leg.M(0.0f, z2 ? cf4Var.q + 16.0f + 0.0f : 0.0f, 0.0f, 24.0f, 5);
                        ee0 ee0Var = new ee0(24.0f, true, new ds());
                        List list3 = list2;
                        boolean zI = uu5Var2.i(list3);
                        Context context2 = context;
                        boolean zI2 = zI | uu5Var2.i(context2);
                        gt5 gt5Var2 = gt5Var;
                        boolean zG = zI2 | uu5Var2.g(gt5Var2);
                        adh adhVar4 = adhVar3;
                        boolean zI3 = zG | uu5Var2.i(adhVar4);
                        Object objT2 = uu5Var2.T();
                        if (zI3 || objT2 == a13.a) {
                            gyb gybVar = new gyb((byte) 17, gt5Var2, (Object) list3, (Object) context2, (Object) adhVar4);
                            uu5Var2.t0(gybVar);
                            objT2 = gybVar;
                        }
                        gk7.b(sr9VarH0, do7VarA, s1bVarM, ee0Var, null, null, false, null, null, (gt5) objT2, uu5Var2, 24576, 0, 1000);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, r7), r7, 24960);
            adhVar2 = adhVar3;
        } else {
            uu5Var.b0();
            adhVar2 = adhVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) et5Var, (Object) gt5Var, (Object) adhVar2, i, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x011d  */
    /* JADX WARN: Code duplicated, block: B:84:0x012d  */
    public static final void j(final boolean z, final gt5 gt5Var, final sr9 sr9Var, float f, boolean z2, final joh johVar, final eoh eohVar, goh gohVar, final s1b s1bVar, final cz2 cz2Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        uu5 uu5Var2;
        final float f2;
        final boolean z3;
        final goh gohVar2;
        goh gohVar3;
        int i5;
        float f3;
        boolean z4;
        long j;
        long j2;
        goh gohVar4;
        boolean z5;
        c30 c30Var;
        fje fjeVarB0;
        boolean z6;
        ll1 ll1Var;
        float f4;
        float f5;
        boolean z7;
        t5h t5hVar;
        fje fjeVar = johVar.a;
        fje fjeVar2 = johVar.c;
        fje fjeVar3 = johVar.b;
        uu5Var.k0(465053648);
        if ((i & 6) == 0) {
            i3 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i6 = i3 | 224256;
        if ((1572864 & i) == 0) {
            i6 |= uu5Var.g(johVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i6 |= uu5Var.g(eohVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i6 |= 33554432;
        }
        int i7 = i6 | 805306368;
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(s1bVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i4 | 48;
        if ((i2 & 384) == 0) {
            i8 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i7 & 1, ((i7 & 306783379) == 306783378 && (i8 & 147) == 146) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                float f6 = foh.a;
                gohVar3 = new goh();
                i5 = i7 & (-234881025);
                f3 = f6;
                z4 = true;
            } else {
                uu5Var.b0();
                f3 = f;
                gohVar3 = gohVar;
                i5 = i7 & (-234881025);
                z4 = z2;
            }
            uu5Var.s();
            uu5Var.i0(-1150462613);
            Object objT = uu5Var.T();
            int i9 = i5;
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            uu5Var.r(false);
            id5 id5VarI0 = jn4.i0(1, uu5Var);
            e4a e4aVarL = d26.l(c3aVar, uu5Var, 0);
            if (!z4) {
                j = eohVar.c;
            } else if (z) {
                j = eohVar.e;
            } else if (z) {
                j = eohVar.c;
            } else {
                j = eohVar.a;
            }
            long j3 = j;
            if (!z4) {
                j2 = eohVar.d;
            } else if (z) {
                j2 = eohVar.f;
            } else if (z) {
                j2 = eohVar.d;
            } else {
                j2 = eohVar.b;
            }
            if (gohVar3 == null) {
                uu5Var.i0(-1150047834);
                uu5Var.r(false);
                gohVar4 = gohVar3;
                c3aVar = c3aVar;
                c30Var = null;
                z5 = z4;
            } else {
                uu5Var.i0(239996347);
                int i10 = i9 >> 12;
                Object objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new kzf();
                    uu5Var.t0(objT2);
                }
                kzf kzfVar = (kzf) objT2;
                boolean zG = uu5Var.g(c3aVar);
                Object objT3 = uu5Var.T();
                if (zG || objT3 == jy1Var) {
                    objT3 = new sr1(c3aVar, kzfVar, null, (byte) 4);
                    uu5Var.t0(objT3);
                }
                jn4.h((ut5) objT3, uu5Var, c3aVar);
                s57 s57Var = (s57) ql2.T0(kzfVar);
                float f7 = 0.0f;
                if (z4 && !(s57Var instanceof oqb) && (s57Var instanceof jl6)) {
                    f7 = 1.0f;
                }
                Object objT4 = uu5Var.T();
                if (objT4 == jy1Var) {
                    objT4 = new yz(new cf4(f7), ick.k, (Object) null, 12);
                    uu5Var.t0(objT4);
                }
                yz yzVar = (yz) objT4;
                cf4 cf4Var = new cf4(f7);
                boolean zI = uu5Var.i(yzVar) | uu5Var.d(f7) | (((i10 & 14) ^ 6) > 4 && uu5Var.h(z4)) | uu5Var.g(gohVar3) | uu5Var.i(s57Var);
                Object objT5 = uu5Var.T();
                if (zI || objT5 == jy1Var) {
                    boolean z8 = z4;
                    gohVar4 = gohVar3;
                    objT5 = new tr1(yzVar, f7, z8, gohVar4, s57Var, null, (byte) 2);
                    z5 = z8;
                    uu5Var.t0(objT5);
                } else {
                    z5 = z4;
                    gohVar4 = gohVar3;
                }
                jn4.h((ut5) objT5, uu5Var, cf4Var);
                c30Var = yzVar.d;
                uu5Var.r(false);
            }
            float f8 = c30Var != null ? ((cf4) c30Var.t.getValue()).q : 0.0f;
            boolean zBooleanValue = ((Boolean) e4aVarL.getValue()).booleanValue();
            uu5Var.i0(-585100128);
            if (zBooleanValue) {
                fjeVarB0 = fjeVar3;
            } else {
                fjeVarB0 = z ? fjeVar2 : fjeVar;
            }
            if ((fjeVar instanceof jhd) && (fjeVar3 instanceof jhd) && (fjeVar2 instanceof jhd)) {
                uu5Var.i0(-1740235478);
                uu5Var.f0(359505585, johVar);
                fjeVarB0.getClass();
                fjeVarB0 = rpe.b0((jhd) fjeVarB0, id5VarI0, uu5Var);
                z6 = false;
                uu5Var.r(false);
                uu5Var.r(false);
            } else {
                if ((fjeVar instanceof jhd) && (fjeVar3 instanceof jhd) && (fjeVar2 instanceof jhd)) {
                    uu5Var.i0(-1740097652);
                    uu5Var.f0(359510031, johVar);
                    fjeVarB0.getClass();
                    fjeVarB0 = rpe.b0((jhd) fjeVarB0, id5VarI0, uu5Var);
                    z6 = false;
                    uu5Var.r(false);
                } else {
                    z6 = false;
                    uu5Var.i0(-1740015006);
                }
                uu5Var.r(z6);
            }
            uu5Var.r(z6);
            fje fjeVar4 = fjeVarB0;
            uu5Var.i0(909402813);
            zz zzVarA = b00.a(0.0f, jn4.i0(1, uu5Var), null, uu5Var, 0, 12);
            final float f9 = f3;
            zz zzVarA2 = lsf.a(0L, jn4.i0(3, uu5Var), null, uu5Var, 0, 12);
            uu5Var2 = uu5Var;
            if (cf4.b(((cf4) zzVarA.getValue()).q, 0.0f) <= 0) {
                uu5Var2.r(false);
                ll1Var = null;
            } else {
                boolean zD = uu5Var2.d(((cf4) zzVarA.getValue()).q) | uu5Var2.f(((wl2) zzVarA2.getValue()).a) | uu5Var2.g(null);
                Object objT6 = uu5Var2.T();
                if (zD || objT6 == jy1Var) {
                    objT6 = new ll1(((cf4) zzVarA.getValue()).q, new h1g(((wl2) zzVarA2.getValue()).a));
                    uu5Var2.t0(objT6);
                }
                uu5Var2.r(false);
                ll1Var = (ll1) objT6;
            }
            float fI = qr1.i();
            float f10 = qr1.e;
            float f11 = qr1.f;
            float f12 = qr1.g;
            if (cf4.b(f9, fI) < 0) {
                f4 = qr1.i;
            } else if (cf4.b(f9, f10) < 0) {
                f4 = qr1.j;
            } else if (cf4.b(f9, f11) < 0) {
                f4 = qr1.k;
            } else {
                f4 = cf4.b(f9, f12) < 0 ? qr1.l : qr1.m;
            }
            if (cf4.b(f9, qr1.i()) < 0) {
                f5 = qr1.o;
            } else if (cf4.b(f9, f10) < 0) {
                f5 = qr1.n;
            } else if (cf4.b(f9, f11) < 0) {
                f5 = qr1.p;
            } else {
                f5 = cf4.b(f9, f12) < 0 ? qr1.q : qr1.r;
            }
            final float f13 = f5;
            if (cf4.b(f9, f10) < 0) {
                uu5Var2.i0(-623485538);
                t5hVar = ((pl8) uu5Var2.k(sl8.a)).b.m;
                z7 = false;
                uu5Var2.r(false);
            } else {
                z7 = false;
                if (cf4.b(f9, f11) < 0) {
                    uu5Var2.i0(-623483041);
                    t5hVar = ((pl8) uu5Var2.k(sl8.a)).b.h;
                    uu5Var2.r(false);
                } else if (cf4.b(f9, f12) < 0) {
                    uu5Var2.i0(-623480479);
                    t5hVar = ((pl8) uu5Var2.k(sl8.a)).b.f;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-623478591);
                    t5hVar = ((pl8) uu5Var2.k(sl8.a)).b.d;
                    uu5Var2.r(false);
                }
            }
            final t5h t5hVar2 = t5hVar;
            Object objT7 = uu5Var2.T();
            if (objT7 == jy1Var) {
                objT7 = new j4h((byte) 23);
                uu5Var2.t0(objT7);
            }
            sr9 sr9VarB = a8e.b(sr9Var, z7, (gt5) objT7);
            final long j4 = j2;
            final float f14 = f4;
            cz2 cz2VarN = ul8.N(-1060133766, new ut5() { // from class: hoh
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var3 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        fcb.m(j4, t5hVar2, ul8.N(2064547490, new hm(f9, s1bVar, f14, f13, cz2Var), uu5Var3), uu5Var3, 384);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2);
            zk4 zk4Var = gjg.a;
            if (c3aVar == null) {
                uu5Var2.i0(643383721);
                Object objT8 = uu5Var2.T();
                if (objT8 == jy1Var) {
                    objT8 = tb2.h(uu5Var2);
                }
                uu5Var2.r(false);
                c3aVar = (c3a) objT8;
            } else {
                uu5Var2.i0(-533435666);
                uu5Var2.r(false);
            }
            zk4 zk4Var2 = gjg.a;
            float f15 = ((cf4) uu5Var2.k(zk4Var2)).q + 0.0f;
            ick.d(new ggc[]{lra.j(j4, a73.a), zk4Var2.a(new cf4(f15))}, ul8.N(-1839065134, new cjg(sr9VarB, c3aVar, fjeVar4, j3, f15, ll1Var, z, z5, gt5Var, f8, cz2VarN, (byte) 1), uu5Var2), uu5Var2, 48);
            z3 = z5;
            f2 = f9;
            gohVar2 = gohVar4;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            f2 = f;
            z3 = z2;
            gohVar2 = gohVar;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ioh
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q6e.j(z, gt5Var, sr9Var, f2, z3, johVar, eohVar, gohVar2, s1bVar, cz2Var, (uu5) obj, nal.K(i | 1), nal.K(i2));
                    return woi.a;
                }
            };
        }
    }

    public static final void k(kie kieVar, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        kieVar.getClass();
        et5Var.getClass();
        uu5Var.k0(671292030);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(kieVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            cs4.t(et5Var, ul8.N(898199668, new nge(kieVar, et5Var, b2), uu5Var), null, ul8.N(-1992898442, new a6(et5Var, (byte) 28), uu5Var), lyb.J, lyb.K, null, null, uu5Var, ((i2 >> 3) & 14) | 1772592, 404);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) kieVar, (Object) et5Var, i, (byte) 22);
        }
    }

    public static final String l(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -977423767) {
                if (iHashCode != -314497661) {
                    if (iHashCode == -216005226 && str.equals("unlisted")) {
                        return "link";
                    }
                } else if (str.equals("private")) {
                    return "private";
                }
            } else if (str.equals("public")) {
                return "public";
            }
        }
        return str2;
    }

    public static final boolean m(z7f z7fVar) {
        return !e77.i(z7fVar.f, "regular");
    }

    public static final String n(fbf fbfVar) {
        String str = fbfVar.b;
        if (str != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        String str2 = fbfVar.a;
        if (str2 == null || xcg.X0(str2)) {
            return null;
        }
        return str2;
    }

    public static final String o(String str) {
        if (e77.i(str, "public")) {
            return "public";
        }
        return e77.i(str, "link") ? "unlisted" : "private";
    }

    public static final String p(z7f z7fVar, String str) {
        String str2 = z7fVar.c;
        long j = z7fVar.a;
        if (str2 != null) {
            StringBuilder sb = new StringBuilder("https://simkl.com/");
            sb.append(str);
            sb.append("/list/");
            sb.append(j);
            return tb2.q(sb, "/", str2);
        }
        return "https://simkl.com/" + str + "/list/" + j;
    }

    public static ece q(gce gceVar, int i, int i2, jw6 jw6Var, Integer num, gt5 gt5Var) {
        jw6Var.getClass();
        return new ece(gceVar, tge.q, i, Integer.valueOf(i2), num, (gt5) null, (gt5) null, new cz2(1177431954, true, new qp5(jw6Var, i, i2, gt5Var)));
    }

    public static final long r(int i, int i2, int i3, long j) {
        int i4;
        int iG = h5h.g(j);
        int iF = h5h.f(j);
        if (iF < i) {
            return j;
        }
        if (iG > i) {
            if (iF < i2) {
                i += i3;
                iG = i;
            }
            return ual.c(iG, i);
        }
        if (i2 <= iF) {
            i4 = i3 - (i2 - i);
            if (iG == iF) {
            }
            i = iF + i4;
            return ual.c(iG, i);
        }
        iG += i4;
        i = iF + i4;
        return ual.c(iG, i);
        if (iG >= i2) {
            i4 = i3 - (i2 - i);
            iG += i4;
            i = iF + i4;
        } else if (i < iG) {
            iG = i + i3;
            i = (i3 - (i2 - i)) + iF;
        }
        return ual.c(iG, i);
    }

    public static final long s(egi egiVar, s3h s3hVar, w4h w4hVar, long j) {
        long j2;
        long jO = s3hVar.o();
        if ((9223372034707292159L & jO) != 9205357640488583168L && egiVar.f().u.length() != 0) {
            long j3 = egiVar.f().v;
            y66 y66VarM = s3hVar.m();
            int i = y66VarM == null ? -1 : g2h.a[y66VarM.ordinal()];
            if (i != -1) {
                if (i == 1 || i == 2) {
                    int i2 = h5h.c;
                    j2 = j3 >> 32;
                } else {
                    if (i != 3) {
                        qp3.c();
                        return 0L;
                    }
                    int i3 = h5h.c;
                    j2 = j3 & 4294967295L;
                }
                int i4 = (int) j2;
                u4h u4hVarD = w4hVar.d();
                if (u4hVarD != null) {
                    q1a q1aVar = u4hVarD.b;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jO >> 32));
                    int iD = q1aVar.d(i4);
                    float fH = u4hVarD.h(iD);
                    float fI = u4hVarD.i(iD);
                    float fT = zsk.t(fIntBitsToFloat, Math.min(fH, fI), Math.max(fH, fI));
                    if (a57.b(j, 0L) || Math.abs(fIntBitsToFloat - fT) <= ((int) (j >> 32)) / 2) {
                        float f = q1aVar.f(iD);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fT)) << 32) | (((long) Float.floatToRawIntBits(((q1aVar.b(iD) - f) / 2.0f) + f)) & 4294967295L);
                        dh7 dh7VarF = w4hVar.f();
                        rma rmaVar = null;
                        if (dh7VarF != null) {
                            if (!dh7VarF.w()) {
                                dh7VarF = null;
                            }
                            if (dh7VarF != null) {
                                jFloatToRawIntBits = v(jFloatToRawIntBits, W(dh7VarF));
                            }
                        }
                        dh7 dh7VarF2 = w4hVar.f();
                        if (dh7VarF2 != null) {
                            if (!dh7VarF2.w()) {
                                dh7VarF2 = null;
                            }
                            if (dh7VarF2 != null) {
                                dh7 dh7Var = (dh7) w4hVar.d.getValue();
                                if (dh7Var != null) {
                                    if (!dh7Var.w()) {
                                        dh7Var = null;
                                    }
                                    if (dh7Var != null) {
                                        rmaVar = new rma(dh7Var.S(dh7VarF2, jFloatToRawIntBits));
                                    }
                                }
                                if (rmaVar != null) {
                                    return rmaVar.a;
                                }
                            }
                        }
                        return jFloatToRawIntBits;
                    }
                }
            }
        }
        return 9205357640488583168L;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Enum t(l7k l7kVar, int i, la3 la3Var) {
        u1f u1fVar;
        ae0 ae0Var;
        if (la3Var instanceof u1f) {
            u1fVar = (u1f) la3Var;
            int i2 = u1fVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u1fVar.x = i2 - Integer.MIN_VALUE;
            } else {
                u1fVar = new u1f(la3Var);
            }
        } else {
            u1fVar = new u1f(la3Var);
        }
        Object obj = u1fVar.w;
        int i3 = u1fVar.x;
        if (i3 == 0) {
            d26.N(obj);
            u7k u7kVar = (u7k) l7kVar.g.a.c0.getValue();
            ae0 ae0Var2 = uv1.t;
            u1fVar.v = ae0Var2;
            u1fVar.x = 1;
            Object objA = u7kVar.a(i, u1fVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            obj = objA;
            ae0Var = ae0Var2;
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ae0Var = u1fVar.v;
            d26.N(obj);
        }
        ae0Var.getClass();
        return ae0.i((String) obj);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
    
        if (defpackage.rn3.B(r7).K(r0, r6) != r5) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0063 -> B:22:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object u(defpackage.j56 r9, defpackage.la3 r10) {
        /*
            boolean r0 = r10 instanceof defpackage.yme
            if (r0 == 0) goto L13
            r0 = r10
            yme r0 = (defpackage.yme) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            yme r0 = new yme
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.y
            int r1 = r0.z
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L3a
            if (r1 == r4) goto L2f
            if (r1 != r3) goto L29
            defpackage.d26.N(r10)
            return r10
        L29:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r2
        L2f:
            int r9 = r0.x
            byte r1 = r0.w
            j56 r5 = r0.v
            defpackage.d26.N(r10)
            r10 = r5
            goto L65
        L3a:
            defpackage.d26.N(r10)
            r10 = 6
            r1 = 0
            r8 = r10
            r10 = r9
            r9 = r1
            r1 = r8
        L43:
            jc3 r5 = defpackage.jc3.q
            if (r9 >= r1) goto L67
            kge r6 = new kge
            r7 = 28
            r6.<init>(r7)
            r0.v = r10
            r0.w = r1
            r0.x = r9
            r0.z = r4
            yb3 r7 = r0.t
            r7.getClass()
            xr9 r7 = defpackage.rn3.B(r7)
            java.lang.Object r6 = r7.K(r0, r6)
            if (r6 == r5) goto L71
        L65:
            int r9 = r9 + r4
            goto L43
        L67:
            r0.v = r2
            r0.z = r3
            java.lang.Object r9 = defpackage.bs.V(r10, r0)
            if (r9 != r5) goto L72
        L71:
            return r5
        L72:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q6e.u(j56, la3):java.lang.Object");
    }

    public static final long v(long j, b1d b1dVar) {
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = b1dVar.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = b1dVar.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = b1dVar.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = b1dVar.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public static final boolean w(long j, b1d b1dVar) {
        float f = b1dVar.a;
        float f2 = b1dVar.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (f > fIntBitsToFloat || fIntBitsToFloat > f2) {
            return false;
        }
        float f3 = b1dVar.b;
        float f4 = b1dVar.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return f3 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f4;
    }

    public static final ece x(gce gceVar, tge tgeVar, int i, Integer num, Integer num2, gt5 gt5Var, gt5 gt5Var2, vt5 vt5Var) {
        gceVar.getClass();
        vt5Var.getClass();
        return new ece(gceVar, tgeVar, i, num, num2, gt5Var, gt5Var2, vt5Var);
    }

    public static /* synthetic */ ece y(gce gceVar, tge tgeVar, int i, Integer num, Integer num2, gt5 gt5Var, mh mhVar, vt5 vt5Var, int i2) {
        if ((i2 & 8) != 0) {
            num = null;
        }
        if ((i2 & 16) != 0) {
            num2 = null;
        }
        if ((i2 & 32) != 0) {
            gt5Var = null;
        }
        if ((i2 & 64) != 0) {
            mhVar = null;
        }
        return x(gceVar, tgeVar, i, num, num2, gt5Var, mhVar, vt5Var);
    }

    public static final int z(uu5 uu5Var) {
        Configuration configuration = (Configuration) uu5Var.k(st.a);
        return configuration.screenHeightDp < configuration.screenWidthDp ? 0 : 1;
    }
}
