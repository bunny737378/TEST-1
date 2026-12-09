package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qa0 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ qa0(ut5 ut5Var, ut5 ut5Var2, et5 et5Var) {
        this.q = (byte) 22;
        this.t = ut5Var;
        this.v = ut5Var2;
        this.u = et5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r11v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v9 */
    private final Object a(Object obj, Object obj2, Object obj3) {
        float f;
        pr9 pr9Var;
        ?? r11;
        ?? r0;
        uu5 uu5Var;
        v2 v2Var;
        cx5 cx5Var = (cx5) this.u;
        e4a e4aVar = (e4a) this.v;
        gt5 gt5Var = (gt5) this.t;
        uu5 uu5Var2 = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH0 = leg.H0(hoe.N(ttf.c(ttf.f(pr9Var2, 1.0f), ((Boolean) uu5Var2.k(qf2.b)).booleanValue() ? 1.0f : 0.7f)), 20.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            qf2.d(0, 30, null, uu5Var2, null, ual.d0(R.string.gif_title, uu5Var2), null, false);
            uu5 uu5Var3 = uu5Var2;
            String str = ((zw5) e4aVar.getValue()).a;
            boolean zI = uu5Var3.i(cx5Var);
            Object objT = uu5Var3.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                f = 1.0f;
                pr9Var = pr9Var2;
                un unVar = new un(1, cx5Var, cx5.class, "onQueryChange", "onQueryChange(Ljava/lang/String;)V", 0, (byte) 21);
                uu5Var3.t0(unVar);
                objT = unVar;
            } else {
                pr9Var = pr9Var2;
                f = 1.0f;
            }
            String strD0 = ual.d0(R.string.gif_search_hint, uu5Var3);
            sr9 sr9VarF = ttf.f(pr9Var, f);
            gt5 gt5Var2 = (gt5) ((fu5) objT);
            boolean zI2 = uu5Var3.i(cx5Var);
            Object objT2 = uu5Var3.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new ok5((Object) cx5Var, (byte) 3);
                uu5Var3.t0(objT2);
            }
            as4.d(str, gt5Var2, strD0, sr9VarF, (et5) objT2, uu5Var3, 3072);
            ayc.k(uu5Var3, ttf.h(pr9Var, 12.0f));
            zw5 zw5Var = (zw5) e4aVar.getValue();
            if (!xcg.X0(zw5Var.a) || zw5Var.g.isEmpty()) {
                uu5Var3.i0(-2116920151);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(-2117100819);
                v2 v2Var2 = ((zw5) e4aVar.getValue()).g;
                boolean zI3 = uu5Var3.i(cx5Var);
                Object objT3 = uu5Var3.T();
                if (zI3 || objT3 == jy1Var) {
                    v2Var = v2Var2;
                    un unVar2 = new un(1, cx5Var, cx5.class, "onCategoryClick", "onCategoryClick(Lcom/cinopsys/movieshows/data/repository/GifCategory;)V", 0, (byte) 22);
                    uu5Var3.t0(unVar2);
                    objT3 = unVar2;
                } else {
                    v2Var = v2Var2;
                }
                gq4.p(v2Var, (gt5) ((fu5) objT3), uu5Var3, 0);
                bvc.s(pr9Var, 12.0f, uu5Var3, false);
            }
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarK = sr9VarF2.K(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarK);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF1);
            if (!((zw5) e4aVar.getValue()).b.isEmpty()) {
                uu5Var3.i0(2103416110);
                zw5 zw5Var2 = (zw5) e4aVar.getValue();
                boolean zI4 = uu5Var3.i(cx5Var);
                Object objT4 = uu5Var3.T();
                if (zI4 || objT4 == jy1Var) {
                    yh yhVar = new yh(0, cx5Var, cx5.class, "loadMore", "loadMore()V", 0, (byte) 25);
                    uu5Var3.t0(yhVar);
                    objT4 = yhVar;
                }
                et5 et5Var = (et5) ((fu5) objT4);
                boolean zI5 = uu5Var3.i(cx5Var);
                Object objT5 = uu5Var3.T();
                if (zI5 || objT5 == jy1Var) {
                    yh yhVar2 = new yh(0, cx5Var, cx5.class, "retry", "retry()V", 0, (byte) 26);
                    uu5Var3.t0(yhVar2);
                    objT5 = yhVar2;
                }
                gq4.q(zw5Var2, gt5Var, et5Var, (et5) ((fu5) objT5), uu5Var3, 0);
                uu5 uu5Var4 = uu5Var3;
                uu5Var4.r(false);
                r0 = 1;
                uu5Var = uu5Var4;
            } else if (((zw5) e4aVar.getValue()).c) {
                uu5Var3.i0(2103424206);
                r0 = 1;
                r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var3, 0, 63);
                uu5 uu5Var5 = uu5Var3;
                uu5Var5.r(false);
                uu5Var = uu5Var5;
            } else {
                boolean z2 = true;
                if (((zw5) e4aVar.getValue()).f) {
                    uu5Var3.i0(2103426340);
                    String strD1 = ual.d0(R.string.gif_error, uu5Var3);
                    boolean zI6 = uu5Var3.i(cx5Var);
                    Object objT6 = uu5Var3.T();
                    if (zI6 || objT6 == jy1Var) {
                        r11 = 0;
                        yh yhVar3 = new yh(0, cx5Var, cx5.class, "retry", "retry()V", 0, (byte) 27);
                        uu5Var3.t0(yhVar3);
                        objT6 = yhVar3;
                    } else {
                        r11 = 0;
                    }
                    gq4.r(strD1, (et5) ((fu5) objT6), uu5Var3, r11, r11);
                    uu5Var3.r(r11);
                    r0 = z2;
                    uu5Var = uu5Var3;
                } else {
                    uu5Var3.i0(2103429832);
                    gq4.r(ual.d0(R.string.gif_empty, uu5Var3), null, uu5Var3, 0, 2);
                    uu5Var3.r(false);
                    r0 = z2;
                    uu5Var = uu5Var3;
                }
            }
            uu5Var.r(r0);
            String strD2 = ual.d0(R.string.gif_powered_by, uu5Var);
            zk4 zk4Var = sl8.a;
            uu5 uu5Var6 = uu5Var;
            r4h.b(strD2, leg.H0(new tk6(xe8.H), 0.0f, 8.0f, r0), ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.o, uu5Var6, 0, 0, 131064);
            uu5Var6.r(r0);
        } else {
            uu5Var2.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        za7 za7Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        ArrayList arrayList = (ArrayList) this.t;
        List list = (List) this.u;
        Context context = (Context) this.v;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        pg1 pg1Var = xe8.G;
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var2 = ci7.l0;
            if (z) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            boolean z2 = false;
            r4h.b(ual.d0(R.string.links, uu5Var), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.g, uu5Var, 1572864, 0, 131006);
            ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
            uu5Var.i0(-1270604812);
            ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList.get(i);
                i++;
                arrayList2.add(ul8.N(982122021, new kj4(obj4, (Object) context, (byte) 15), uu5Var));
            }
            uu5Var.r(false);
            ArrayList arrayListF1 = ql2.f1(arrayList2, list);
            float f = 12.0f;
            boolean z3 = true;
            int i2 = 6;
            bo2 bo2VarA2 = zn2.a(new ee0(12.0f, true, new ds()), pg1Var, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var2;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA2);
            tl8.P(e00Var3, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF1);
            uu5Var.i0(-1301716565);
            ArrayList arrayListD0 = ql2.D0(arrayListF1, 2);
            int size2 = arrayListD0.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj5 = arrayListD0.get(i3);
                i3++;
                List list2 = (List) obj5;
                xhd xhdVarA = uhd.a(new ee0(f, z3, new ds()), xe8.D, uu5Var, i2);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                Iterator itP = b3.p(uu5Var, sr9VarF2, e00Var, 1196719780, list2);
                while (itP.hasNext()) {
                    ut5 ut5Var = (ut5) itP.next();
                    ArrayList arrayList3 = arrayListD0;
                    Iterator it = itP;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    scb scbVarM4 = uu5Var.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var, xj7Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, wa9VarC);
                    tl8.P(e00Var3, uu5Var, scbVarM4);
                    tb2.x(iHashCode4, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF3);
                    ut5Var.p(uu5Var, 0);
                    uu5Var.r(true);
                    arrayListD0 = arrayList3;
                    itP = it;
                }
                ArrayList arrayList4 = arrayListD0;
                uu5Var.r(false);
                if (list2.size() == 1) {
                    uu5Var.i0(1196725000);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    z3 = true;
                    ayc.k(uu5Var, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                    z2 = false;
                } else {
                    z3 = true;
                    z2 = false;
                    uu5Var.i0(-1556204715);
                }
                uu5Var.r(z2);
                uu5Var.r(z3);
                arrayListD0 = arrayList4;
                i2 = 6;
                f = 12.0f;
            }
            lra.x(uu5Var, z2, z3, z3);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        c30 c30Var = (c30) this.t;
        et5 et5Var = (et5) this.u;
        et5 et5Var2 = (et5) this.v;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
            pg1 pg1Var = xe8.H;
            be0 be0Var = jn4.c;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var), true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarC0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarW = v76.w(ttf.p(pr9Var, 72.0f), akd.n(uu5Var).c, khd.a);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarW);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            jw6 jw6VarC = ck7.C();
            sr9 sr9VarP = ttf.p(pr9Var, 32.0f);
            boolean zG = uu5Var.g(c30Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new b24(c30Var, (byte) 5);
                uu5Var.t0(objT);
            }
            rs6.a(jw6VarC, null, ick.Z(sr9VarP, (gt5) objT), ((hc2) uu5Var.k(p6h.g)).i, uu5Var, 48, 0);
            b3.t(uu5Var, true, pr9Var, 16.0f, uu5Var);
            r4h.b(ual.d0(R.string.notification_prompt_title, uu5Var), null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, akd.o(uu5Var).g, uu5Var, 1572864, 0, 129982);
            r4h.b(fk2.l(8.0f, R.string.notification_prompt_description, uu5Var, uu5Var, pr9Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 0, 0, 130042);
            b3.t(uu5Var, true, pr9Var, 20.0f, uu5Var);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarF);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarJ = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
            z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
            s1b s1bVar = qr1.a;
            rpe.j(et5Var, sr9VarJ, false, z3gVar, qr1.b(qf2.g(akd.n(uu5Var).r, uu5Var), akd.n(uu5Var).q, 0L, 0L, uu5Var, 12), null, null, null, null, d77.U, uu5Var, 805306368, 484);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            rpe.j(et5Var2, ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2), false, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(akd.n(uu5Var).a, akd.n(uu5Var).b, 0L, 0L, uu5Var, 12), null, null, null, null, d77.V, uu5Var, 805306368, 484);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        boolean z;
        fta ftaVar = (fta) this.v;
        et5 et5Var = (et5) this.u;
        gt5 gt5Var = (gt5) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean z2 = ftaVar.b;
            stc stcVar = ftaVar.F;
            if (z2) {
                uu5Var.i0(-169055900);
                lyb.r(0, uu5Var, null);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-168955553);
                pr9 pr9Var = pr9.q;
                ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
                vbb.A(ftaVar.k, null, ftaVar.P != wv0.w, null, uu5Var, 0, 10);
                if (stcVar.a == 0) {
                    uu5Var.i0(-168017338);
                    uu5Var.r(false);
                    z = false;
                } else {
                    bvc.p(12.0f, -168524746, uu5Var, uu5Var, pr9Var);
                    z = false;
                    lyb.p(stcVar, null, false, ftaVar.H, et5Var, gt5Var, uu5Var, 384);
                    uu5Var.r(false);
                }
                uu5Var.r(z);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        wch wchVar = (wch) this.u;
        pxa pxaVar = (pxa) this.v;
        gt5 gt5Var = (gt5) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            h6e.T(wchVar, null, 0.0f, null, uu5Var, 0, 14);
            h3j h3jVar = pxaVar.r;
            boolean zG = uu5Var.g(gt5Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new py9(gt5Var, (byte) 13);
                uu5Var.t0(objT);
            }
            vbb.A(h3jVar, null, false, (et5) objT, uu5Var, 0, 6);
            ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        pxa pxaVar = (pxa) this.t;
        e4a e4aVar = (e4a) this.u;
        e4a e4aVar2 = (e4a) this.v;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((u20) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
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
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            List listQ1 = ql2.q1(pxaVar.E, 6);
            tdb tdbVar = pxaVar.F;
            tdb tdbVar2 = pxaVar.G;
            boolean zG = uu5Var.g(e4aVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new vj3(e4aVar, (byte) 28);
                uu5Var.t0(objT);
            }
            gt5 gt5Var = (gt5) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new vj3(e4aVar2, (byte) 29);
                uu5Var.t0(objT2);
            }
            lyb.c(listQ1, tdbVar, tdbVar2, gt5Var, null, (gt5) objT2, uu5Var, 196608);
            bvc.s(pr9Var, 20.0f, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        gt5 gt5Var = (gt5) this.t;
        e4a e4aVar = (e4a) this.u;
        e4a e4aVar2 = (e4a) this.v;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((u20) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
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
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var = new ee0(16.0f, true, new ds());
            boolean zG = uu5Var.g(e4aVar) | uu5Var.g(gt5Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new ze1(e4aVar, gt5Var, e4aVar2);
                uu5Var.t0(objT);
            }
            gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24960, 0, 1003);
            bvc.s(pr9Var, 20.0f, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        boolean z;
        wib wibVar = (wib) this.t;
        l8a l8aVar = (l8a) this.u;
        String str = (String) this.v;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ = ttf.j(ttf.f(pr9Var, 1.0f), 420.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ);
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
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            Integer num = wibVar.e;
            uv4 uv4Var = num != null ? (uv4) ql2.N0(num.intValue(), wibVar.b) : null;
            if (wibVar.c) {
                uu5Var.i0(-157583429);
                sr9 sr9VarF1 = leg.F0(ttf.f(pr9Var, 1.0f), 48.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF1);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                z = true;
                r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 63);
                uu5Var.r(true);
                uu5Var.r(false);
            } else {
                z = true;
                if (uv4Var == null) {
                    uu5Var.i0(-589809869);
                    xg7.h(wibVar.a, uu5Var, 0);
                    vbb.H(wibVar, str, l8aVar, uu5Var, 6);
                    uu5Var.r(false);
                } else if (wibVar.l) {
                    uu5Var.i0(-157578259);
                    vbb.Y(uv4Var, l8aVar, uu5Var, 0);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-157576001);
                    vbb.x(wibVar, uv4Var, str, l8aVar, uu5Var, 6);
                    uu5Var.r(false);
                }
            }
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        ut5 ut5Var = (ut5) this.t;
        ut5 ut5Var2 = (ut5) this.v;
        et5 et5Var = (et5) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (ut5Var == null) {
                uu5Var.i0(-310282712);
            } else {
                uu5Var.i0(821274873);
                ut5Var.p(uu5Var, 0);
            }
            uu5Var.r(false);
            if (ut5Var2 == null) {
                uu5Var.i0(-310251960);
            } else {
                uu5Var.i0(821275865);
                ut5Var2.p(uu5Var, 0);
            }
            uu5Var.r(false);
            aab.M(et5Var, null, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        oke okeVar = (oke) this.t;
        c5h c5hVar = (c5h) this.u;
        t5h t5hVar = (t5h) this.v;
        ao1 ao1Var = (ao1) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ao1Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(ao1Var) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            String str = okeVar.a;
            String str2 = okeVar.g;
            List listO = bn1.O(str, okeVar.f, str2, okeVar.h);
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : listO) {
                if (((String) obj4).length() > 0) {
                    arrayList.add(obj4);
                }
            }
            String strR0 = ql2.R0(arrayList, " · ", null, null, null, 62);
            if (((int) (c5h.a(c5hVar, strR0, t5hVar, false, 0, 0L, null, null, 2044).c >> 32)) > g63.h(ao1Var.b)) {
                strR0 = ql2.R0(ql2.d1(arrayList, str2), " · ", null, null, null, 62);
            }
            leg.I(strR0, null, t5hVar, null, 2, false, 1, 0, null, uu5Var, 1597440, 938);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object u(Object obj, Object obj2, Object obj3) {
        List list = (List) this.u;
        String str = (String) this.v;
        gt5 gt5Var = (gt5) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, 0.0f, 16.0f, 7);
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
            r4h.b(ual.d0(R.string.settings_region, uu5Var), leg.G0(pr9Var, 20.0f, 8.0f), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.g, uu5Var, 1572912, 0, 131004);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            boolean zI = uu5Var.i(list) | uu5Var.g(str) | uu5Var.g(gt5Var);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new qxb((byte) 7, gt5Var, (Object) list, (Object) str);
                uu5Var.t0(objT);
            }
            gk7.b(sr9VarF, null, null, null, null, null, false, null, null, (gt5) objT, uu5Var, 6, 0, 1022);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object v(Object obj, Object obj2, Object obj3) {
        zk4 zk4Var;
        e00 e00Var;
        e00 e00Var2;
        uu5 uu5Var;
        e00 e00Var3;
        e00 e00Var4;
        boolean z;
        kld kldVar = (kld) this.t;
        et5 et5Var = (et5) this.u;
        et5 et5Var2 = (et5) this.v;
        uu5 uu5Var2 = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ce0 ce0Var = jn4.a;
        qg1 qg1Var = xe8.E;
        ((do2) obj).getClass();
        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var2), true), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, bo2VarA);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF0);
            String str = kldVar.b;
            zk4 zk4Var2 = sl8.a;
            r4h.b(str, leg.J0(pr9Var, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.h, uu5Var2, 1572912, 0, 131004);
            if (et5Var != null) {
                uu5Var2.i0(965568483);
                zk4Var = zk4Var2;
                e00Var2 = e00Var5;
                z = true;
                sr9 sr9VarH0 = leg.H0(ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var, 15), 0.0f, 16.0f, 1);
                xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var2, 48);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH0);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var2, uu5Var2, xhdVarA);
                tl8.P(e00Var6, uu5Var2, scbVarM2);
                e00Var3 = e00Var7;
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                e00Var4 = e00Var8;
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                e00Var = e00Var6;
                rs6.a(cz1.i0(), null, ttf.p(pr9Var, 24.0f), 0L, uu5Var2, 48, 8);
                ayc.k(uu5Var2, ttf.t(pr9Var, 16.0f));
                r4h.b(ual.d0(R.string.edit_saved_filter, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var2, 0, 0, 131070);
                uu5Var = uu5Var2;
                uu5Var.r(true);
                uu5Var.r(false);
            } else {
                zk4Var = zk4Var2;
                e00Var = e00Var6;
                e00Var2 = e00Var5;
                uu5Var = uu5Var2;
                e00Var3 = e00Var7;
                e00Var4 = e00Var8;
                z = true;
                uu5Var.i0(966265208);
                uu5Var.r(false);
            }
            e00 e00Var9 = e00Var4;
            boolean z3 = z;
            zk4 zk4Var3 = zk4Var;
            sr9 sr9VarH1 = leg.H0(ayc.q(ttf.f(pr9Var, 1.0f), false, null, null, et5Var2, 15), 0.0f, 16.0f, z3 ? 1 : 0);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH1);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var2, uu5Var, xhdVarA2);
            tl8.P(e00Var, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var9, uu5Var, sr9VarF2);
            uu5 uu5Var3 = uu5Var;
            rs6.a(hz1.b0(), null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var.k(zk4Var3)).a.w, uu5Var3, 48, 0);
            ayc.k(uu5Var3, ttf.t(pr9Var, 16.0f));
            r4h.b(ual.d0(R.string.delete_list, uu5Var3), null, ((pl8) uu5Var3.k(zk4Var3)).a.w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var3)).b.j, uu5Var3, 0, 0, 131066);
            uu5Var3.r(z3);
            uu5Var3.r(z3);
        } else {
            uu5Var2.b0();
        }
        return woi.a;
    }

    private final Object w(Object obj, Object obj2, Object obj3) {
        String str = (String) this.u;
        gt5 gt5Var = (gt5) this.t;
        f4a f4aVar = (f4a) this.v;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((u20) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zG = uu5Var.g(gt5Var) | uu5Var.g(str);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new hn4((byte) 7, gt5Var, str);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            boolean zI = uu5Var.i(f4aVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new bk0(f4aVar, (byte) 1);
                uu5Var.t0(objT2);
            }
            vbb.T(str, et5Var, (et5) objT2, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object x(Object obj, Object obj2, Object obj3) {
        e4a e4aVar = (e4a) this.v;
        et5 et5Var = (et5) this.u;
        gt5 gt5Var = (gt5) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 24.0f, 16.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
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
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            r4h.b(ual.d0(R.string.settings_drive_disconnect_title, uu5Var), null, akd.n(uu5Var).q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).h, uu5Var, 1572864, 0, 131002);
            r4h.b(fk2.l(8.0f, R.string.settings_drive_disconnect_message, uu5Var, uu5Var, pr9Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 0, 0, 131066);
            String strL = fk2.l(16.0f, R.string.settings_drive_disconnect_delete_backup, uu5Var, uu5Var, pr9Var);
            boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
            boolean zG = uu5Var.g(e4aVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new ixa(e4aVar, (byte) 26);
                uu5Var.t0(objT);
            }
            a7e.x(strL, zBooleanValue, (gt5) objT, ttf.f(pr9Var, 1.0f), uu5Var, 3072, 0);
            sr9 sr9VarD = cg5.d(pr9Var, 24.0f, uu5Var, pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarD);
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
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarJ = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
            z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
            s1b s1bVar = qr1.a;
            rpe.j(et5Var, sr9VarJ, false, z3gVar, qr1.b(qf2.g(akd.n(uu5Var).r, uu5Var), akd.n(uu5Var).q, 0L, 0L, uu5Var, 12), null, null, null, null, ihk.Q, uu5Var, 805306368, 484);
            boolean zG2 = uu5Var.g(gt5Var) | uu5Var.g(e4aVar);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = new fl3(gt5Var, e4aVar, (byte) 9);
                uu5Var.t0(objT2);
            }
            et5 et5Var2 = (et5) objT2;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            rpe.j(et5Var2, ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2), false, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(akd.n(uu5Var).a, akd.n(uu5Var).b, 0L, 0L, uu5Var, 12), null, null, null, null, ihk.R, uu5Var, 805306368, 484);
            b3.t(uu5Var, true, pr9Var, 16.0f, uu5Var);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        final e4a e4aVar;
        uu5 uu5Var;
        byte b = this.q;
        byte b2 = 3;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        byte b3 = 2;
        jy1 jy1Var = a13.a;
        Object obj4 = this.u;
        woi woiVar = woi.a;
        Object obj5 = this.t;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                gt5 gt5Var = (gt5) obj5;
                et5 et5Var = (et5) obj4;
                et5 et5Var2 = (et5) obj6;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarG0 = leg.G0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var2), true), 24.0f, 16.0f);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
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
                    k2g.a(ia0.b, 72.0f, ual.d(pr9Var, 1.0f, akd.n(uu5Var2).B, new z3g(20.16f, 20.16f, 20.16f, 20.16f)), uu5Var2, 48);
                    String strL = fk2.l(16.0f, R.string.app_icon_lapsed_title, uu5Var2, uu5Var2, pr9Var);
                    t5h t5hVar = akd.o(uu5Var2).h;
                    po5 po5Var = po5.A;
                    long j = akd.n(uu5Var2).q;
                    Object objT = uu5Var2.T();
                    if (objT == jy1Var) {
                        objT = new p60((byte) 1);
                        uu5Var2.t0(objT);
                    }
                    r4h.b(strL, a8e.b(pr9Var, false, (gt5) objT), j, null, 0L, null, po5Var, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 1572864, 0, 129976);
                    r4h.b(fk2.l(8.0f, R.string.app_icon_lapsed_body, uu5Var2, uu5Var2, pr9Var), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, akd.o(uu5Var2).k, uu5Var2, 0, 0, 130042);
                    sr9 sr9VarD = cg5.d(pr9Var, 24.0f, uu5Var2, pr9Var, 1.0f);
                    bo2 bo2VarA2 = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var2, 0);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarD);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, bo2VarA2);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    boolean zG = uu5Var2.g(gt5Var) | uu5Var2.g(et5Var);
                    Object objT2 = uu5Var2.T();
                    if (zG || objT2 == jy1Var) {
                        objT2 = new na0(gt5Var, et5Var, (byte) 1);
                        uu5Var2.t0(objT2);
                    }
                    sr9 sr9VarJ = ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2);
                    z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                    s1b s1bVar = qr1.a;
                    rpe.j((et5) objT2, sr9VarJ, false, z3gVar, qr1.b(akd.n(uu5Var2).a, akd.n(uu5Var2).b, 0L, 0L, uu5Var2, 12), null, null, null, null, lyb.c, uu5Var2, 805306368, 484);
                    boolean zG2 = uu5Var2.g(gt5Var) | uu5Var2.g(et5Var2);
                    Object objT3 = uu5Var2.T();
                    if (zG2 || objT3 == jy1Var) {
                        objT3 = new na0(gt5Var, et5Var2, (byte) 0);
                        uu5Var2.t0(objT3);
                    }
                    rpe.j((et5) objT3, ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2), false, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(qf2.g(akd.n(uu5Var2).r, uu5Var2), akd.n(uu5Var2).q, 0L, 0L, uu5Var2, 12), null, null, null, null, lyb.d, uu5Var2, 805306368, 484);
                    b3.t(uu5Var2, true, pr9Var, 16.0f, uu5Var2);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 1:
                bb0 bb0Var = (bb0) obj6;
                gt5 gt5Var2 = (gt5) obj5;
                et5 et5Var3 = (et5) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ArrayList arrayList = ia0.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj7 = arrayList.get(i);
                        i++;
                        ha0 ha0Var = (ha0) obj7;
                        List list = ia0.a;
                        boolean z = bb0Var.b;
                        ha0Var.getClass();
                        boolean z2 = ha0Var.b || z;
                        boolean zI = e77.i(bb0Var.a, ha0Var);
                        boolean z3 = !z2;
                        boolean zH = uu5Var3.h(z2) | uu5Var3.g(gt5Var2) | uu5Var3.i(ha0Var) | uu5Var3.g(et5Var3);
                        Object objT4 = uu5Var3.T();
                        if (zH || objT4 == jy1Var) {
                            objT4 = new r10(z2, gt5Var2, ha0Var, et5Var3);
                            uu5Var3.t0(objT4);
                        }
                        k2g.d(ha0Var, zI, z3, (et5) objT4, uu5Var3, 0);
                    }
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 2:
                hd0 hd0Var = (hd0) obj5;
                e4a e4aVar2 = (e4a) obj4;
                String str = (String) obj6;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    for (id0 id0Var : hd0Var.c) {
                        boolean zContains = ((Set) e4aVar2.getValue()).contains(id0Var.a.name());
                        boolean zG3 = uu5Var4.g(e4aVar2) | uu5Var4.g(id0Var);
                        Object objT5 = uu5Var4.T();
                        if (zG3 || objT5 == jy1Var) {
                            objT5 = new e5(id0Var, e4aVar2, (byte) 12);
                            uu5Var4.t0(objT5);
                        }
                        hoe.u(zContains, (et5) objT5, ul8.N(1894541701, new g5((Object) id0Var, (Object) hd0Var, (Object) str, (byte) 6), uu5Var4), uu5Var4, 384);
                    }
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 3:
                final Bitmap bitmap = (Bitmap) obj6;
                et5 et5Var4 = (et5) obj4;
                final gt5 gt5Var3 = (gt5) obj5;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var5.g(ao1Var) ? (byte) 4 : (byte) 2;
                }
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    w04 w04Var = (w04) uu5Var5.k(x13.e);
                    long j2 = ao1Var.b;
                    float fH = g63.h(j2);
                    float fG = g63.g(j2);
                    final float fMin = (Math.min(fH, fG) / 2.0f) - w04Var.y0(24.0f);
                    float f = fH / 2.0f;
                    float f2 = fG / 2.0f;
                    float fMin2 = (2.0f * fMin) / Math.min(bitmap.getWidth(), bitmap.getHeight());
                    boolean zG4 = uu5Var5.g(bitmap);
                    Object objT6 = uu5Var5.T();
                    if (zG4 || objT6 == jy1Var) {
                        objT6 = new b4b(fMin2);
                        uu5Var5.t0(objT6);
                    }
                    final b4b b4bVar = (b4b) objT6;
                    boolean zG5 = uu5Var5.g(bitmap);
                    Object objT7 = uu5Var5.T();
                    if (zG5 || objT7 == jy1Var) {
                        objT7 = tl8.B(new rma(0L));
                        uu5Var5.t0(objT7);
                    }
                    e4a e4aVar3 = (e4a) objT7;
                    sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                    boolean zG6 = uu5Var5.g(b4bVar) | uu5Var5.d(fMin2) | uu5Var5.g(e4aVar3) | uu5Var5.i(bitmap) | uu5Var5.d(fMin);
                    Object objT8 = uu5Var5.T();
                    if (zG6 || objT8 == jy1Var) {
                        objT8 = new ft0(fMin2, b4bVar, e4aVar3, bitmap, fMin);
                        e4aVar = e4aVar3;
                        uu5Var5.t0(objT8);
                    } else {
                        e4aVar = e4aVar3;
                    }
                    sr9 sr9VarB = rjg.b(sr9VarD2, bitmap, (PointerInputEventHandler) objT8);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode3 = Long.hashCode(uu5Var5.U);
                    scb scbVarM3 = uu5Var5.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var5, sr9VarB);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var5, wa9VarC);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var5, scbVarM3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var5, numValueOf2);
                    tl8.K(uu5Var5);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var5, sr9VarF2);
                    hv hvVar = new hv(bitmap);
                    sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                    boolean zG7 = uu5Var5.g(e4aVar) | uu5Var5.g(b4bVar);
                    Object objT9 = uu5Var5.T();
                    if (zG7 || objT9 == jy1Var) {
                        objT9 = new z(e4aVar, b4bVar, (byte) 19);
                        uu5Var5.t0(objT9);
                    }
                    dq4.e(hvVar, ick.Z(sr9VarD3, (gt5) objT9), xe8.y, s73.e, null, uu5Var5, 27696, 224);
                    sr9 sr9VarD4 = ttf.d(pr9Var, 1.0f);
                    boolean zD = uu5Var5.d(f) | uu5Var5.d(f2) | uu5Var5.d(fMin);
                    Object objT10 = uu5Var5.T();
                    if (zD || objT10 == jy1Var) {
                        objT10 = new p30(fMin, f, f2, (byte) 3);
                        uu5Var5.t0(objT10);
                    }
                    bn1.a(sr9VarD4, (gt5) objT10, uu5Var5, 6);
                    uu5Var5.r(true);
                    sr9 sr9VarF = ttf.f(ao1Var.a(pr9Var, xe8.v), 1.0f);
                    WeakHashMap weakHashMap = mak.w;
                    sr9 sr9VarF3 = leg.F0(h8e.A0(sr9VarF, e9e.j(uu5Var5).f), 8.0f);
                    xhd xhdVarA = uhd.a(jn4.g, xe8.D, uu5Var5, 6);
                    int iHashCode4 = Long.hashCode(uu5Var5.U);
                    scb scbVarM4 = uu5Var5.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarF3);
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var5, uu5Var5, xhdVarA);
                    tl8.P(e00Var6, uu5Var5, scbVarM4);
                    tb2.x(iHashCode4, uu5Var5, e00Var7, uu5Var5);
                    tl8.P(e00Var8, uu5Var5, sr9VarF4);
                    rpe.y(et5Var4, null, false, null, null, null, d77.k, uu5Var5, 805306368, 510);
                    boolean zG8 = uu5Var5.g(gt5Var3) | uu5Var5.i(bitmap) | uu5Var5.g(b4bVar) | uu5Var5.g(e4aVar) | uu5Var5.d(fMin);
                    Object objT11 = uu5Var5.T();
                    if (zG8 || objT11 == jy1Var) {
                        et5 et5Var5 = new et5() { // from class: dt0
                            @Override // defpackage.et5
                            public final Object b() {
                                float fH2 = b4bVar.h();
                                long j3 = ((rma) e4aVar.getValue()).a;
                                float f3 = (fMin * 2.0f) / fH2;
                                Bitmap bitmap2 = bitmap;
                                float fMin3 = Math.min(bitmap2.getWidth(), bitmap2.getHeight());
                                if (f3 > fMin3) {
                                    f3 = fMin3;
                                }
                                float width = (bitmap2.getWidth() / 2.0f) - (Float.intBitsToFloat((int) (j3 >> 32)) / fH2);
                                float height = (bitmap2.getHeight() / 2.0f) - (Float.intBitsToFloat((int) (j3 & 4294967295L)) / fH2);
                                float f4 = f3 / 2.0f;
                                int iT = (int) zsk.t(width - f4, 0.0f, Math.max(0.0f, bitmap2.getWidth() - f3));
                                int iT2 = (int) zsk.t(height - f4, 0.0f, Math.max(0.0f, bitmap2.getHeight() - f3));
                                int i2 = (int) f3;
                                int width2 = bitmap2.getWidth() - iT;
                                if (i2 <= width2) {
                                    width2 = i2;
                                }
                                if (width2 < 1) {
                                    width2 = 1;
                                }
                                int height2 = bitmap2.getHeight() - iT2;
                                if (i2 > height2) {
                                    i2 = height2;
                                }
                                if (i2 < 1) {
                                    i2 = 1;
                                }
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, iT, iT2, width2, i2);
                                bitmapCreateBitmap.getClass();
                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, 512, 512, true);
                                bitmapCreateScaledBitmap.getClass();
                                gt5Var3.j(bitmapCreateScaledBitmap);
                                return woi.a;
                            }
                        };
                        uu5Var5.t0(et5Var5);
                        objT11 = et5Var5;
                    }
                    rpe.y((et5) objT11, null, false, null, null, null, d77.l, uu5Var5, 805306368, 510);
                    uu5Var5.r(true);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 4:
                k6e k6eVar = (k6e) obj6;
                if (obj5 != tp1.l) {
                    wj7.u(null, obj5, k6eVar.q);
                }
                return woiVar;
            case 5:
                et5 et5Var6 = (et5) obj4;
                et5 et5Var7 = (et5) obj6;
                e4a e4aVar4 = (e4a) obj5;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    if (et5Var6 != null) {
                        uu5Var6.i0(-525179333);
                        cz2 cz2Var = f81.s;
                        boolean zG9 = uu5Var6.g(et5Var6);
                        Object objT12 = uu5Var6.T();
                        if (zG9 || objT12 == jy1Var) {
                            objT12 = new pa0(et5Var6, e4aVar4, (byte) 6);
                            uu5Var6.t0(objT12);
                        }
                        o7g.o(cz2Var, (et5) objT12, null, f81.t, null, false, null, null, uu5Var6, 3078, 500);
                        uu5Var = uu5Var6;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var6;
                        uu5Var.i0(-524819919);
                        uu5Var.r(false);
                    }
                    if (et5Var7 != null) {
                        uu5Var.i0(-524761174);
                        cz2 cz2Var2 = f81.u;
                        boolean zG10 = uu5Var.g(et5Var7);
                        Object objT13 = uu5Var.T();
                        if (zG10 || objT13 == jy1Var) {
                            objT13 = new pa0(et5Var7, e4aVar4, (byte) 7);
                            uu5Var.t0(objT13);
                        }
                        o7g.o(cz2Var2, (et5) objT13, null, f81.v, null, false, null, null, uu5Var, 3078, 500);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-524170159);
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                sm1 sm1Var = (sm1) obj4;
                gt5 gt5Var4 = (gt5) obj5;
                b7a b7aVar = (b7a) obj6;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    for (sm1 sm1Var2 : sm1.x) {
                        boolean z4 = sm1Var2 == sm1Var;
                        boolean zG11 = uu5Var7.g(gt5Var4) | uu5Var7.e(sm1Var2.ordinal());
                        Object objT14 = uu5Var7.T();
                        if (zG11 || objT14 == jy1Var) {
                            objT14 = new m12(gt5Var4, sm1Var2, b3);
                            uu5Var7.t0(objT14);
                        }
                        k2a.e(z4, (et5) objT14, ul8.N(850221130, new bd2((Object) sm1Var2, (Object) sm1Var, (byte) 13), uu5Var7), null, false, ul8.N(775949261, new f6(sm1Var2, (byte) 10), uu5Var7), false, b7aVar, uu5Var7, 196992);
                    }
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                pw7 pw7Var = (pw7) obj4;
                vtc vtcVar = (vtc) obj6;
                gt5 gt5Var5 = (gt5) obj5;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var8.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    ListIterator listIterator = pw7Var.listIterator(0);
                    while (true) {
                        ow7 ow7Var = (ow7) listIterator;
                        if (ow7Var.hasNext()) {
                            w1g w1gVar = (w1g) ow7Var.next();
                            String str2 = w1gVar.b;
                            boolean z5 = w1gVar.a == vtcVar;
                            boolean zG12 = uu5Var8.g(gt5Var5) | uu5Var8.g(w1gVar);
                            Object objT15 = uu5Var8.T();
                            if (zG12 || objT15 == jy1Var) {
                                objT15 = new m12(gt5Var5, w1gVar, (byte) 22);
                                uu5Var8.t0(objT15);
                            }
                            p7e.b(str2, z5, (et5) objT15, null, false, null, ul8.N(-1711584337, new hw4(w1gVar), uu5Var8), null, uu5Var8, 1572864, 184);
                        }
                    }
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                jqf jqfVar = (jqf) obj6;
                gt5 gt5Var6 = (gt5) obj5;
                et5 et5Var8 = (et5) obj4;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var9.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var9, 0);
                    int iHashCode5 = Long.hashCode(uu5Var9.U);
                    scb scbVarM5 = uu5Var9.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var9, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(akd.y, uu5Var9, bo2VarA3);
                    tl8.P(akd.x, uu5Var9, scbVarM5);
                    tl8.P(akd.z, uu5Var9, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var9);
                    tl8.P(akd.w, uu5Var9, sr9VarF5);
                    qf2.d(0, 30, null, uu5Var9, null, ual.d0(R.string.simkl_trending_window, uu5Var9), null, false);
                    sr9 sr9VarG = dtk.g(pr9Var, p7e.a);
                    ee0 ee0Var = new ee0(1.0f, true, new ds());
                    boolean zE = uu5Var9.e(jqfVar.ordinal()) | uu5Var9.g(gt5Var6) | uu5Var9.g(et5Var8);
                    Object objT16 = uu5Var9.T();
                    if (zE || objT16 == jy1Var) {
                        objT16 = new sm4(jqfVar, gt5Var6, et5Var8, b3);
                        uu5Var9.t0(objT16);
                    }
                    gk7.b(sr9VarG, null, null, ee0Var, null, null, false, null, null, (gt5) objT16, uu5Var9, 24576, 0, 1006);
                    uu5Var9.r(true);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                ma4 ma4Var = (ma4) obj6;
                gt5 gt5Var7 = (gt5) obj5;
                et5 et5Var9 = (et5) obj4;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var10.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    sr9 sr9VarJ1 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA4 = zn2.a(jn4.c, xe8.G, uu5Var10, 0);
                    int iHashCode6 = Long.hashCode(uu5Var10.U);
                    scb scbVarM6 = uu5Var10.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var10, sr9VarJ1);
                    u03.d.getClass();
                    uu5Var10.m0();
                    if (uu5Var10.T) {
                        uu5Var10.l(za7Var);
                    } else {
                        uu5Var10.w0();
                    }
                    tl8.P(akd.y, uu5Var10, bo2VarA4);
                    tl8.P(akd.x, uu5Var10, scbVarM6);
                    tl8.P(akd.z, uu5Var10, Integer.valueOf(iHashCode6));
                    tl8.K(uu5Var10);
                    tl8.P(akd.w, uu5Var10, sr9VarF6);
                    qf2.d(0, 30, null, uu5Var10, null, ual.d0(R.string.list_sort_type, uu5Var10), null, false);
                    sr9 sr9VarG2 = dtk.g(pr9Var, p7e.a);
                    ee0 ee0Var2 = new ee0(1.0f, true, new ds());
                    boolean zE2 = uu5Var10.e(ma4Var.ordinal()) | uu5Var10.g(gt5Var7) | uu5Var10.g(et5Var9);
                    Object objT17 = uu5Var10.T();
                    if (zE2 || objT17 == jy1Var) {
                        objT17 = new sm4((Object) ma4Var, (Object) gt5Var7, (Object) et5Var9, (byte) 3);
                        uu5Var10.t0(objT17);
                    }
                    gk7.b(sr9VarG2, null, null, ee0Var2, null, null, false, null, null, (gt5) objT17, uu5Var10, 24576, 0, 1006);
                    uu5Var10.r(true);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                la4 la4Var = (la4) obj6;
                gt5 gt5Var8 = (gt5) obj5;
                et5 et5Var10 = (et5) obj4;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var11.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    sr9 sr9VarJ2 = leg.J0(leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA5 = zn2.a(jn4.c, xe8.G, uu5Var11, 0);
                    int iHashCode7 = Long.hashCode(uu5Var11.U);
                    scb scbVarM7 = uu5Var11.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var11, sr9VarJ2);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(akd.y, uu5Var11, bo2VarA5);
                    tl8.P(akd.x, uu5Var11, scbVarM7);
                    tl8.P(akd.z, uu5Var11, Integer.valueOf(iHashCode7));
                    tl8.K(uu5Var11);
                    tl8.P(akd.w, uu5Var11, sr9VarF7);
                    qf2.d(0, 30, null, uu5Var11, null, ual.d0(R.string.list_filter_type, uu5Var11), null, false);
                    sr9 sr9VarG3 = dtk.g(pr9Var, p7e.a);
                    ee0 ee0Var3 = new ee0(1.0f, true, new ds());
                    boolean zE3 = uu5Var11.e(la4Var.ordinal()) | uu5Var11.g(gt5Var8) | uu5Var11.g(et5Var10);
                    Object objT18 = uu5Var11.T();
                    if (zE3 || objT18 == jy1Var) {
                        objT18 = new sm4((Object) la4Var, (Object) gt5Var8, (Object) et5Var10, (byte) 4);
                        uu5Var11.t0(objT18);
                    }
                    gk7.b(sr9VarG3, null, null, ee0Var3, null, null, false, null, null, (gt5) objT18, uu5Var11, 24576, 0, 1006);
                    uu5Var11.r(true);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 11:
                return a(obj, obj2, obj3);
            case 12:
                return c(obj, obj2, obj3);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                nv9 nv9Var = (nv9) obj4;
                gt5 gt5Var9 = (gt5) obj5;
                gt5 gt5Var10 = (gt5) obj6;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var12.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    xg7.P(nv9Var.A, gt5Var9, gt5Var10, uu5Var12, 0);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 14:
                return e(obj, obj2, obj3);
            case 15:
                sja sjaVar = (sja) obj4;
                gt5 gt5Var11 = (gt5) obj5;
                e4a e4aVar5 = (e4a) obj6;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var13.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    sr9 sr9VarJ3 = leg.J0(pr9.q, 56.0f, 0.0f, 16.0f, 8.0f, 2);
                    bo2 bo2VarA6 = zn2.a(jn4.c, xe8.G, uu5Var13, 0);
                    int iHashCode8 = Long.hashCode(uu5Var13.U);
                    scb scbVarM8 = uu5Var13.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var13, sr9VarJ3);
                    u03.d.getClass();
                    uu5Var13.m0();
                    if (uu5Var13.T) {
                        uu5Var13.l(za7Var);
                    } else {
                        uu5Var13.w0();
                    }
                    tl8.P(akd.y, uu5Var13, bo2VarA6);
                    tl8.P(akd.x, uu5Var13, scbVarM8);
                    tl8.P(akd.z, uu5Var13, Integer.valueOf(iHashCode8));
                    tl8.K(uu5Var13);
                    tl8.P(akd.w, uu5Var13, sr9VarF8);
                    uu5Var13.i0(-2024890840);
                    for (sja sjaVar2 : sja.x) {
                        String strY = k2a.y(sjaVar2, uu5Var13);
                        boolean z6 = sjaVar == sjaVar2;
                        boolean zG13 = uu5Var13.g(gt5Var11) | uu5Var13.e(sjaVar2.ordinal());
                        Object objT19 = uu5Var13.T();
                        if (zG13 || objT19 == jy1Var) {
                            objT19 = new zi9(gt5Var11, sjaVar2, e4aVar5, b2);
                            uu5Var13.t0(objT19);
                        }
                        k2a.r(0, (et5) objT19, uu5Var13, strY, z6);
                    }
                    uu5Var13.r(false);
                    uu5Var13.r(true);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 16:
                return f(obj, obj2, obj3);
            case 17:
                pxa pxaVar = (pxa) obj5;
                et5 et5Var11 = (et5) obj4;
                et5 et5Var12 = (et5) obj6;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var14.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    hz1.b(pxaVar.S, et5Var11, et5Var12, true, null, uu5Var14, 3072, 16);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 18:
                return h(obj, obj2, obj3);
            case 19:
                return k(obj, obj2, obj3);
            case 20:
                return l(obj, obj2, obj3);
            case 21:
                return m(obj, obj2, obj3);
            case 22:
                return s(obj, obj2, obj3);
            case 23:
                return t(obj, obj2, obj3);
            case 24:
                return u(obj, obj2, obj3);
            case 25:
                return v(obj, obj2, obj3);
            case 26:
                return w(obj, obj2, obj3);
            case 27:
                return x(obj, obj2, obj3);
            case 28:
                wb1 wb1Var = (wb1) obj5;
                et5 et5Var13 = (et5) obj4;
                et5 et5Var14 = (et5) obj6;
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var15.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    if (!wb1Var.i) {
                        et5Var14 = null;
                    }
                    a7e.O(wb1Var, et5Var13, et5Var14, uu5Var15, 0);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            default:
                kb0 kb0Var = (kb0) obj4;
                kb0 kb0Var2 = (kb0) obj6;
                gt5 gt5Var12 = (gt5) obj5;
                do2 do2Var = (do2) obj;
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                do2Var.getClass();
                if ((iIntValue15 & 6) == 0) {
                    iIntValue15 |= uu5Var16.g(do2Var) ? (byte) 4 : (byte) 2;
                }
                if (uu5Var16.Y(iIntValue15 & 1, (iIntValue15 & 19) != 18)) {
                    a7e.h0(0, uu5Var16, ual.d0(R.string.share_card_screen_language, uu5Var16));
                    sr9 sr9VarB2 = do2Var.b(1.0f, pr9Var, false);
                    boolean zE4 = uu5Var16.e(kb0Var.ordinal()) | uu5Var16.e(kb0Var2.ordinal()) | uu5Var16.g(gt5Var12);
                    Object objT20 = uu5Var16.T();
                    if (zE4 || objT20 == jy1Var) {
                        objT20 = new qxb((byte) 17, gt5Var12, (Object) kb0Var, (Object) kb0Var2);
                        uu5Var16.t0(objT20);
                    }
                    gk7.b(sr9VarB2, null, null, null, null, null, false, null, null, (gt5) objT20, uu5Var16, 0, 0, 1022);
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ qa0(byte b, gt5 gt5Var, Object obj, Object obj2) {
        this.q = b;
        this.u = obj;
        this.t = gt5Var;
        this.v = obj2;
    }

    public /* synthetic */ qa0(Object obj, et5 et5Var, gt5 gt5Var, byte b) {
        this.q = b;
        this.v = obj;
        this.u = et5Var;
        this.t = gt5Var;
    }

    public /* synthetic */ qa0(Object obj, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.v = obj;
        this.t = gt5Var;
        this.u = et5Var;
    }

    public /* synthetic */ qa0(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    public /* synthetic */ qa0(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = obj3;
    }
}
