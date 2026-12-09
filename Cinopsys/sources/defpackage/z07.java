package defpackage;

import android.net.Uri;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z07 {
    public static final Set a = ze0.f1(new Integer[]{Integer.valueOf(R.string.info_original_title), Integer.valueOf(R.string.info_created_by), Integer.valueOf(R.string.info_website)});

    public static final void a(w07 w07Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        Object acdVar;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-787003168);
        int i2 = (uu5Var2.g(w07Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarQ = et5Var != null ? ayc.q(ttf.j(sr9Var, 48.0f, 0.0f, 2), false, null, null, et5Var, 15) : sr9Var;
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarQ);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            String upperCase = ual.d0(w07Var.a(), uu5Var2).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            zk4 zk4Var = sl8.a;
            r4h.b(upperCase, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 1572864, 0, 131002);
            pr9 pr9Var = pr9.q;
            ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
            String strD0 = null;
            if (w07Var instanceof v07) {
                uu5Var.i0(1584818642);
                v07 v07Var = (v07) w07Var;
                Integer num = v07Var.c;
                if (num == null) {
                    uu5Var.i0(1584855345);
                } else {
                    uu5Var.i0(1584855346);
                    strD0 = ual.d0(num.intValue(), uu5Var);
                }
                uu5Var.r(false);
                if (strD0 == null) {
                    strD0 = v07Var.b;
                }
                r4h.b(strD0, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                z = true;
            } else {
                if (!(w07Var instanceof u07)) {
                    throw q8k.g(-2027087656, uu5Var, false);
                }
                uu5Var.i0(1585087784);
                xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 48);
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
                String str = ((u07) w07Var).a;
                try {
                    String host = Uri.parse(str).getHost();
                    acdVar = host != null ? xcg.f1(host, "www.") : null;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (acdVar instanceof acd) {
                    acdVar = null;
                }
                String str2 = (String) acdVar;
                if (str2 != null) {
                    strD0 = xcg.X0(str2) ? null : str2;
                    if (strD0 != null) {
                        str = strD0;
                    }
                }
                t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.k;
                zk4 zk4Var2 = p6h.g;
                r4h.b(str, null, ((hc2) uu5Var.k(zk4Var2)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                jw6 jw6VarB = ck7.e;
                if (jw6VarB == null) {
                    iw6 iw6Var = new iw6("Filled.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar = new h1g(-72057594037927936L);
                    q6b q6bVar = new q6b();
                    q6bVar.j(19.0f, 19.0f);
                    q6bVar.f(5.0f);
                    q6bVar.n(5.0f);
                    q6bVar.g(7.0f);
                    q6bVar.n(3.0f);
                    q6bVar.f(5.0f);
                    q6bVar.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    q6bVar.o(14.0f);
                    q6bVar.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                    q6bVar.g(14.0f);
                    q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    q6bVar.o(-7.0f);
                    q6bVar.g(-2.0f);
                    q6bVar.o(7.0f);
                    q6bVar.c();
                    q6bVar.j(14.0f, 3.0f);
                    q6bVar.o(2.0f);
                    q6bVar.g(3.59f);
                    q6bVar.i(-9.83f, 9.83f);
                    q6bVar.i(1.41f, 1.41f);
                    q6bVar.h(19.0f, 6.41f);
                    q6bVar.n(10.0f);
                    q6bVar.g(2.0f);
                    q6bVar.n(3.0f);
                    q6bVar.g(-7.0f);
                    q6bVar.c();
                    iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                    jw6VarB = iw6Var.b();
                    ck7.e = jw6VarB;
                }
                rs6.a(jw6VarB, null, ttf.p(pr9Var, 18.0f), ((hc2) uu5Var2.k(zk4Var2)).i, uu5Var2, 48, 0);
                z = true;
                uu5Var2.r(true);
                uu5Var2.r(false);
            }
            uu5Var2.r(z);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new y07(w07Var, et5Var, sr9Var, i, (byte) 0);
        }
    }

    public static final void b(final t07 t07Var, final gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        uu5Var2.k0(-1719251362);
        int i2 = i | (uu5Var2.g(t07Var) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | 384;
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            final pr9 pr9Var = pr9.q;
            if (t07Var == null || t07Var.a.isEmpty()) {
                f0dVarW = uu5Var2.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b = 0;
                ut5Var = new ut5(t07Var, gt5Var, pr9Var, i, b) { // from class: x07
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ t07 t;
                    public final /* synthetic */ gt5 u;
                    public final /* synthetic */ sr9 v;

                    {
                        this.q = b;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b2 = this.q;
                        woi woiVar = woi.a;
                        sr9 sr9Var3 = this.v;
                        gt5 gt5Var2 = this.u;
                        t07 t07Var2 = this.t;
                        uu5 uu5Var3 = (uu5) obj;
                        ((Integer) obj2).getClass();
                        switch (b2) {
                            case 0:
                                z07.b(t07Var2, gt5Var2, sr9Var3, uu5Var3, nal.K(1));
                                break;
                            default:
                                z07.b(t07Var2, gt5Var2, sr9Var3, uu5Var3, nal.K(1));
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 12.0f);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
                tl8.P(akd.y, uu5Var2, bo2VarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                String strD0 = ual.d0(R.string.section_information, uu5Var2);
                zk4 zk4Var = sl8.a;
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.g;
                r4h.b(strD0, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 8.0f, 7), ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
                uu5Var2 = uu5Var;
                gjg.a(ttf.f(pr9Var, 1.0f), new z3g(12.0f, 12.0f, 12.0f, 12.0f), qf2.g(wl2.c(0.5f, ((pl8) uu5Var2.k(zk4Var)).a.r), uu5Var2), 0L, 0.0f, 0.0f, null, ul8.N(-2008405139, new kj4((Object) t07Var, (Object) gt5Var, (byte) 10), uu5Var2), uu5Var2, 12582918, 120);
                uu5Var2.r(true);
                sr9Var2 = pr9Var;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var2.b0();
        sr9Var2 = sr9Var;
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final byte b2 = 1;
            ut5Var = new ut5(t07Var, gt5Var, sr9Var2, i, b2) { // from class: x07
                public final /* synthetic */ byte q;
                public final /* synthetic */ t07 t;
                public final /* synthetic */ gt5 u;
                public final /* synthetic */ sr9 v;

                {
                    this.q = b2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = this.q;
                    woi woiVar = woi.a;
                    sr9 sr9Var3 = this.v;
                    gt5 gt5Var2 = this.u;
                    t07 t07Var2 = this.t;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            z07.b(t07Var2, gt5Var2, sr9Var3, uu5Var3, nal.K(1));
                            break;
                        default:
                            z07.b(t07Var2, gt5Var2, sr9Var3, uu5Var3, nal.K(1));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final String c(String str) {
        Object acdVar;
        try {
            String displayCountry = new Locale.Builder().setRegion(str).build().getDisplayCountry();
            boolean zX0 = xcg.X0(displayCountry);
            acdVar = displayCountry;
            if (zX0) {
                acdVar = str;
            }
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Object obj = str;
        if (!(acdVar instanceof acd)) {
            obj = acdVar;
        }
        return (String) obj;
    }

    public static final String d(String str) {
        Object acdVar;
        if (str != null) {
            boolean zX0 = xcg.X0(str);
            String str2 = str;
            if (zX0) {
                str2 = null;
            }
            if (str2 != null) {
                try {
                    String displayLanguage = new Locale.Builder().setLanguage(str2).build().getDisplayLanguage();
                    boolean zX1 = xcg.X0(displayLanguage);
                    acdVar = displayLanguage;
                    if (zX1) {
                        acdVar = str2;
                    }
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Object obj = str2;
                if (!(acdVar instanceof acd)) {
                    obj = acdVar;
                }
                return (String) obj;
            }
        }
        return null;
    }

    public static final String e(long j) {
        k3b k3bVar;
        if (j <= 0) {
            return "$0";
        }
        if (j >= 1000000000) {
            k3bVar = new k3b(Double.valueOf(j / 1.0E9d), "B");
        } else if (j >= 1000000) {
            k3bVar = new k3b(Double.valueOf(j / 1000000.0d), "M");
        } else {
            if (j < 1000) {
                return tb2.m("$", j);
            }
            k3bVar = new k3b(Double.valueOf(j / 1000.0d), "K");
        }
        return lra.p("$", xcg.A1(xcg.A1(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((Number) k3bVar.q).doubleValue())}, 1)), '0'), '.'), (String) k3bVar.t);
    }

    public static final boolean f(w07 w07Var) {
        if (w07Var instanceof u07) {
            return true;
        }
        return a.contains(Integer.valueOf(w07Var.a()));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    public static final String g(List list) {
        List list2;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pnh pnhVar = (pnh) it.next();
                String strD = d(pnhVar.a);
                if (strD == null && ((strD = pnhVar.b) == null || xcg.X0(strD))) {
                    strD = null;
                }
                if (strD != null) {
                    arrayList.add(strD);
                }
            }
            List listY1 = ql2.y1(ql2.C1(arrayList));
            if (listY1.isEmpty()) {
                list2 = null;
            } else {
                list2 = listY1;
            }
        } else {
            list2 = null;
        }
        if (list2 != null) {
            return ql2.R0(list2, ", ", null, null, null, 62);
        }
        return null;
    }
}
