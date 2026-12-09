package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zti {
    public static final List a;
    public static final List b;
    public static final ArrayList c;

    static {
        Integer numValueOf = Integer.valueOf(R.string.filter_all);
        a = bn1.O(new k3b("all", numValueOf), new k3b("movies", Integer.valueOf(R.string.comment_type_movie)), new k3b("shows", Integer.valueOf(R.string.comment_type_show)), new k3b("seasons", Integer.valueOf(R.string.comment_type_season)), new k3b("episodes", Integer.valueOf(R.string.comment_type_episode)), new k3b("lists", Integer.valueOf(R.string.comment_type_list)));
        List listO = bn1.O(new k3b("all", numValueOf), new k3b("reviews", Integer.valueOf(R.string.comment_filter_reviews)), new k3b("shouts", Integer.valueOf(R.string.comment_filter_shouts)));
        b = listO;
        ArrayList arrayList = new ArrayList(rl2.t0(listO, 10));
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((k3b) it.next()).q);
        }
        c = arrayList;
    }

    public static final void a(fui fuiVar, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        jy1 jy1Var;
        ArrayList arrayList;
        fui fuiVar2 = fuiVar;
        fuiVar2.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1054528019);
        int i2 = i | (uu5Var.i(fuiVar2) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            e4a e4aVarB = zsk.B(fuiVar2.j, uu5Var);
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            ((aui) e4aVarB.getValue()).getClass();
            String str = ((aui) e4aVarB.getValue()).f;
            boolean zI = uu5Var.i(fuiVar2);
            Object objT = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (zI || objT == jy1Var2) {
                jy1Var = jy1Var2;
                kne kneVar = new kne(1, fuiVar, fui.class, "setKindFilter", "setKindFilter(Ljava/lang/String;)V", 0, (byte) 20);
                fuiVar2 = fuiVar;
                uu5Var.t0(kneVar);
                objT = kneVar;
            } else {
                jy1Var = jy1Var2;
            }
            ArrayList arrayList2 = c;
            qx3 qx3VarH = mbc.h(arrayList2, str, (gt5) ((fu5) objT), uu5Var);
            Object[] objArr = new Object[0];
            boolean zI2 = uu5Var.i(fuiVar2);
            Object objT2 = uu5Var.T();
            if (zI2 || objT2 == jy1Var) {
                arrayList = arrayList2;
                ogb ogbVar = new ogb(0, fuiVar, fui.class, "loadMore", "loadMore()V", 0, (byte) 26);
                uu5Var.t0(ogbVar);
                objT2 = ogbVar;
            } else {
                arrayList = arrayList2;
            }
            v76.g(do7VarA, 3, objArr, null, (et5) ((fu5) objT2), uu5Var, 48, 8);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = tl8.B(Boolean.TRUE);
                uu5Var.t0(objT3);
            }
            e4a e4aVar = (e4a) objT3;
            String str2 = ((aui) e4aVarB.getValue()).e;
            String str3 = ((aui) e4aVarB.getValue()).f;
            boolean zG = uu5Var.g(do7VarA);
            Object objT4 = uu5Var.T();
            if (zG || objT4 == jy1Var) {
                objT4 = new a44(do7VarA, e4aVar, (ja3) null);
                uu5Var.t0(objT4);
            }
            jn4.i(str2, str3, (ut5) objT4, uu5Var);
            ea6 ea6VarQ = n86.q(uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarV = v76.v(ttf.d(pr9Var, 1.0f), aab.o0(uu5Var), null, 6);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarV);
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
            uu5Var2 = uu5Var;
            m26.b(ea6VarQ, do7VarA, ul8.N(-993427339, new cri(fuiVar, et5Var, qx3VarH, e4aVarB, (byte) 2), uu5Var), hoe.R(ttf.d(pr9Var, 1.0f)), ul8.N(404089883, new j12(qx3VarH, arrayList, do7VarA, e4aVarB, gt5Var, fuiVar, (byte) 3), uu5Var), uu5Var2, 24960);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg((Object) fuiVar, et5Var, (Object) gt5Var, i, (byte) 17);
        }
    }
}
