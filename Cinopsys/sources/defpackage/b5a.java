package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b5a {
    public static final List a;
    public static final List b;
    public static final ArrayList c;

    static {
        Integer numValueOf = Integer.valueOf(R.string.filter_all);
        a = bn1.O(new k3b(null, numValueOf), new k3b("movie", Integer.valueOf(R.string.comment_type_movie)), new k3b("show", Integer.valueOf(R.string.comment_type_show)), new k3b("season", Integer.valueOf(R.string.comment_type_season)), new k3b("episode", Integer.valueOf(R.string.comment_type_episode)), new k3b("list", Integer.valueOf(R.string.comment_type_list)));
        List listO = bn1.O(new k3b(jp2.q, numValueOf), new k3b(jp2.t, Integer.valueOf(R.string.comment_filter_reviews)), new k3b(jp2.u, Integer.valueOf(R.string.comment_filter_shouts)));
        b = listO;
        ArrayList arrayList = new ArrayList(rl2.t0(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add((jp2) ((k3b) it.next()).q);
        }
        c = arrayList;
    }

    public static final void a(jp2 jp2Var, gt5 gt5Var, int i, float f, uu5 uu5Var, int i2) {
        uu5Var.k0(1132014842);
        int i3 = i2 | (uu5Var.e(jp2Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.d(f) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 << 3;
            int i5 = i3 << 12;
            mbc.d(c, jp2Var, gt5Var, new np6((byte) 4), ttf.f(pr9.q, 1.0f), i, f, 0.0f, 0.0f, uu5Var, (i4 & 112) | 24576 | (i4 & 896) | (3670016 & i5) | (i5 & 29360128), 800);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e94(jp2Var, gt5Var, i, f, i2, (byte) 1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [ja3, jhd] */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r19v1 */
    public static final void b(et5 et5Var, gt5 gt5Var, f5a f5aVar, uu5 uu5Var, int i) {
        f5a f5aVar2;
        f5a f5aVar3;
        cyf cyfVar;
        f5a f5aVar4;
        Object obj;
        f5a f5aVar5;
        f5a f5aVar6;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(1195021708);
        int i2 = i | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | 128;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                f5aVar3 = (f5a) d26.R(r1d.a(f5a.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                f5aVar3 = f5aVar;
            }
            r5.s();
            e4a e4aVarB = zsk.B(f5aVar3.f, r5);
            Object objT = r5.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = cg5.f(uu5Var);
            }
            cyf cyfVar2 = (cyf) objT;
            r5.i0(1659605963);
            ArrayList arrayList = c;
            ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                arrayList2.add(fo7.a(0, 3, r5));
            }
            r5.r(false);
            jp2 jp2Var = ((c5a) e4aVarB.getValue()).d;
            boolean zI = r5.i(f5aVar3);
            Object objT2 = r5.T();
            if (zI || objT2 == obj2) {
                wc9 wc9Var = new wc9(1, f5aVar3, f5a.class, "setKindFilter", "setKindFilter(Lcom/cinopsys/movieshows/ui/screens/profile/comments/CommentKindFilter;)V", 0, (byte) 8);
                r5.t0(wc9Var);
                objT2 = wc9Var;
            }
            qx3 qx3VarH = mbc.h(arrayList, jp2Var, (gt5) ((fu5) objT2), r5);
            String str = ((c5a) e4aVarB.getValue()).p;
            ?? r19 = 0;
            if (str == null) {
                r5.i0(-91556873);
                r5.r(false);
                cyfVar = cyfVar2;
                r19 = 0;
            } else {
                r5.i0(-91556872);
                String strI = ry1.I(str, r5);
                boolean zG = r5.g(strI) | r5.i(f5aVar3);
                Object objT3 = r5.T();
                if (zG || objT3 == obj2) {
                    it7 it7Var = new it7(cyfVar2, strI, f5aVar3, null, (byte) 20);
                    cyfVar = cyfVar2;
                    r5.t0(it7Var);
                    objT3 = it7Var;
                } else {
                    cyfVar = cyfVar2;
                }
                jn4.h((ut5) objT3, r5, str);
                r5.r(false);
            }
            Object objT4 = r5.T();
            if (objT4 == obj2) {
                objT4 = tl8.B(Boolean.TRUE);
                r5.t0(objT4);
            }
            e4a e4aVar = (e4a) objT4;
            String str2 = ((c5a) e4aVarB.getValue()).g;
            String str3 = ((c5a) e4aVarB.getValue()).c;
            boolean zI2 = r5.i(arrayList2) | r5.g(qx3VarH);
            Object objT5 = r5.T();
            if (zI2 || objT5 == obj2) {
                objT5 = new xh(arrayList2, e4aVar, qx3VarH, (ja3) r19);
                r5.t0(objT5);
            }
            jn4.i(str2, str3, (ut5) objT5, r5);
            ea6 ea6VarQ = n86.q(r5);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarV = v76.v(ttf.d(pr9Var, 1.0f), aab.o0(r5), r19, 6);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(r5.U);
            scb scbVarM = r5.m();
            sr9 sr9VarF0 = v7h.f0(r5, sr9VarV);
            u03.d.getClass();
            r5.m0();
            if (r5.T) {
                r5.l(ci7.l0);
            } else {
                r5.w0();
            }
            tl8.P(akd.y, r5, wa9VarC);
            tl8.P(akd.x, r5, scbVarM);
            tl8.P(akd.z, r5, Integer.valueOf(iHashCode));
            tl8.K(r5);
            tl8.P(akd.w, r5, sr9VarF0);
            f5a f5aVar7 = f5aVar3;
            m26.b(ea6VarQ, (yqd) arrayList2.get(((c4b) qx3VarH.e.u).h()), ul8.N(-1492029932, new pm5(et5Var, (Object) f5aVar3, (Object) qx3VarH, e4aVarB, (byte) 10), r5), hoe.R(ttf.d(pr9Var, 1.0f)), ul8.N(-664203718, new rj1((byte) 5, e4aVarB, (Object) qx3VarH, (Object) arrayList2, (Object) f5aVar7, (Object) gt5Var), r5), r5, 24960);
            boolean z = false;
            ick.b(cyfVar, hoe.R(yn1.a.a(pr9Var, xe8.B)), r5, 6, 0);
            r5.r(true);
            qti qtiVar = ((c5a) e4aVarB.getValue()).h;
            if (qtiVar == null) {
                r5.i0(-85929288);
                r5.r(false);
                f5aVar5 = f5aVar7;
                obj = obj2;
            } else {
                r5.i0(-85929287);
                String str4 = ((c5a) e4aVarB.getValue()).i;
                boolean z2 = ((c5a) e4aVarB.getValue()).j;
                boolean z3 = ((c5a) e4aVarB.getValue()).m;
                boolean zI3 = r5.i(f5aVar7);
                Object objT6 = r5.T();
                if (zI3 || objT6 == obj2) {
                    f5aVar4 = f5aVar7;
                    wc9 wc9Var2 = new wc9(1, f5aVar4, f5a.class, "updateEditText", "updateEditText(Ljava/lang/String;)V", 0, (byte) 6);
                    r5.t0(wc9Var2);
                    objT6 = wc9Var2;
                } else {
                    f5aVar4 = f5aVar7;
                }
                gt5 gt5Var2 = (gt5) ((fu5) objT6);
                boolean zI4 = r5.i(f5aVar4);
                Object objT7 = r5.T();
                if (zI4 || objT7 == obj2) {
                    wc9 wc9Var3 = new wc9(1, f5aVar4, f5a.class, "updateEditSpoiler", "updateEditSpoiler(Z)V", 0, (byte) 7);
                    r5.t0(wc9Var3);
                    objT7 = wc9Var3;
                }
                gt5 gt5Var3 = (gt5) ((fu5) objT7);
                boolean zI5 = r5.i(f5aVar4);
                Object objT8 = r5.T();
                if (zI5 || objT8 == obj2) {
                    ut7 ut7Var = new ut7(0, f5aVar4, f5a.class, "saveEdit", "saveEdit()V", 0, (byte) 7);
                    r5.t0(ut7Var);
                    objT8 = ut7Var;
                }
                et5 et5Var2 = (et5) ((fu5) objT8);
                boolean zI6 = r5.i(f5aVar4);
                Object objT9 = r5.T();
                if (zI6 || objT9 == obj2) {
                    ut7 ut7Var2 = new ut7(0, f5aVar4, f5a.class, "cancelEdit", "cancelEdit()V", 0, (byte) 8);
                    r5.t0(ut7Var2);
                    objT9 = ut7Var2;
                }
                obj = obj2;
                f5aVar5 = f5aVar4;
                ry1.j(str4, z2, z3, gt5Var2, gt5Var3, et5Var2, (et5) ((fu5) objT9), null, qtiVar.x != null, (e77.i(xcg.y1(((c5a) e4aVarB.getValue()).i).toString(), xcg.y1(qtiVar.c).toString()) && ((c5a) e4aVarB.getValue()).j == qtiVar.d) ? false : true, r5, 0, 128);
                z = false;
                r5.r(false);
            }
            boolean z4 = ((c5a) e4aVarB.getValue()).n != null ? true : z;
            boolean z5 = ((c5a) e4aVarB.getValue()).o;
            boolean zI7 = r5.i(f5aVar5);
            Object objT10 = r5.T();
            if (zI7 || objT10 == obj) {
                f5aVar6 = f5aVar5;
                ut7 ut7Var3 = new ut7(0, f5aVar6, f5a.class, "confirmDelete", "confirmDelete()V", 0, (byte) 9);
                r5.t0(ut7Var3);
                objT10 = ut7Var3;
            } else {
                f5aVar6 = f5aVar5;
            }
            et5 et5Var3 = (et5) ((fu5) objT10);
            boolean zI8 = r5.i(f5aVar6);
            Object objT11 = r5.T();
            if (zI8 || objT11 == obj) {
                ut7 ut7Var4 = new ut7(0, f5aVar6, f5a.class, "dismissDelete", "dismissDelete()V", 0, (byte) 10);
                r5.t0(ut7Var4);
                objT11 = ut7Var4;
            }
            cz1.y(z4, z5, et5Var3, (et5) ((fu5) objT11), null, r5, 0);
            f5aVar2 = f5aVar6;
        } else {
            uu5Var.b0();
            f5aVar2 = f5aVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9(et5Var, gt5Var, (pzi) f5aVar2, i, (byte) 7);
        }
    }

    public static final void c(String str, boolean z, String str2, gt5 gt5Var, et5 et5Var, gt5 gt5Var2, et5 et5Var2, uu5 uu5Var, int i) {
        uu5Var.k0(-1813881487);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(gt5Var2) ? 131072 : 65536) | (uu5Var.i(et5Var2) ? 1048576 : 524288);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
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
                objT2 = new o12(z, ck5Var, null, (byte) 2);
                uu5Var.t0(objT2);
            }
            int i3 = (i2 >> 3) & 14;
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.h(ttf.f(pr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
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
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new md9((byte) 26);
                uu5Var.t0(objT3);
            }
            rn3.b(boolValueOf2, sr9VarF, (gt5) objT3, null, "myCommentsSearchTransition", null, ul8.N(442415768, new w31((Object) str2, gt5Var2, e1gVar, et5Var2, et5Var, ck5Var, (Object) str, (qt5) gt5Var, (byte) 2), uu5Var), uu5Var, i3 | 1597872, 40);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pt0(str, z, str2, gt5Var, et5Var, gt5Var2, et5Var2, i);
        }
    }
}
