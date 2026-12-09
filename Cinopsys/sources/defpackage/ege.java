package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ege {
    public static final LinkedHashMap a;
    public static final LinkedHashMap b;
    public static final Map c;
    public static final List d;
    public static final List e;
    public static final Set f;
    public static final Set g;
    public static final List h;
    public static final List i;
    public static final List j;
    public static final ArrayList k;

    static {
        List listO = bn1.O(lge.a, lge.b, lge.c, lge.d, lge.e, lge.f, lge.g, lge.h, lge.j, lge.k);
        ArrayList arrayList = new ArrayList();
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            vl2.x0(arrayList, ((fce) it.next()).c);
        }
        int iQ = kk8.Q(rl2.t0(arrayList, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            linkedHashMap.put(((ece) obj).a, obj);
        }
        a = linkedHashMap;
        List list = rk.a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            vl2.x0(arrayList2, ((fce) it2.next()).c);
        }
        int iQ2 = kk8.Q(rl2.t0(arrayList2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            linkedHashMap2.put(((ece) obj2).a, obj2);
        }
        b = linkedHashMap2;
        fge fgeVar = fge.y;
        gce gceVar = gce.q;
        tge tgeVar = tge.u;
        k3b k3bVar = new k3b(fgeVar, b(c(gceVar, tgeVar), c(gce.t, tgeVar), c(gce.u, tgeVar), c(gce.v, tgeVar), c(gce.w, tgeVar), c(gce.H0, tgeVar), a(gce.G0, tgeVar), c(gce.C, tgeVar), a(gce.L0, tgeVar), a(gce.J0, tgeVar), a(gce.K0, tgeVar)));
        fge fgeVar2 = fge.z;
        gce gceVar2 = gce.A;
        tge tgeVar2 = tge.v;
        k3b k3bVar2 = new k3b(fgeVar2, b(c(gceVar2, tgeVar2), c(gce.B, tgeVar2), a(gce.W0, tgeVar2), a(gce.R0, tgeVar2), a(gce.S0, tgeVar2), a(gce.T0, tgeVar2), a(gce.U0, tgeVar2), a(gce.V0, tgeVar2)));
        fge fgeVar3 = fge.A;
        gce gceVar3 = gce.x;
        tge tgeVar3 = tge.w;
        k3b k3bVar3 = new k3b(fgeVar3, b(c(gceVar3, tgeVar3), c(gce.y, tgeVar3), c(gce.z, tgeVar3), c(gce.G, tgeVar3), a(gce.F0, tgeVar3)));
        fge fgeVar4 = fge.B;
        gce gceVar4 = gce.F;
        tge tgeVar4 = tge.x;
        k3b k3bVar4 = new k3b(fgeVar4, b(c(gceVar4, tgeVar4), c(gce.H, tgeVar4), c(gce.I, tgeVar4), c(gce.d0, tgeVar4), a(gce.M0, tgeVar4), a(gce.N0, tgeVar4), c(gce.M, tgeVar4), c(gce.D, tgeVar4), c(gce.E, tgeVar4), a(gce.Q0, tgeVar4)));
        fge fgeVar5 = fge.C;
        gce gceVar5 = gce.J;
        tge tgeVar5 = tge.y;
        c = jk8.S(k3bVar, k3bVar2, k3bVar3, k3bVar4, new k3b(fgeVar5, b(c(gceVar5, tgeVar5), c(gce.K, tgeVar5), c(gce.L, tgeVar5), a(gce.I0, tgeVar5), c(gce.c0, tgeVar5))));
        gce gceVar6 = gce.O0;
        tge tgeVar6 = tge.t;
        d = bn1.N(new fce(null, null, bn1.N(a(gceVar6, tgeVar6))));
        Integer numValueOf = Integer.valueOf(R.string.settings_section_backend_sync);
        h1e h1eVar = new h1e((byte) 20);
        gce gceVar7 = gce.b0;
        ece eceVarC = c(gceVar7, tgeVar6);
        gce gceVar8 = gce.P0;
        List listN = bn1.N(new fce(numValueOf, h1eVar, bn1.O(eceVarC, a(gceVar8, tgeVar6), c(gce.k0, tgeVar6), c(gce.f0, tgeVar6), c(gce.e0, tgeVar6))));
        e = listN;
        f = ze0.f1(new gce[]{gceVar7, gceVar8});
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = listN.iterator();
        while (it3.hasNext()) {
            List list2 = ((fce) it3.next()).c;
            ArrayList arrayList4 = new ArrayList(rl2.t0(list2, 10));
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((ece) it4.next()).a);
            }
            vl2.x0(arrayList3, arrayList4);
        }
        g = ql2.D1(arrayList3);
        h = bn1.N(new fce(null, null, bn1.N(new ece(gce.g0, tgeVar6, R.string.backend_copy_section_title, Integer.valueOf(R.string.backend_copy_section_body), Integer.valueOf(R.array.settings_keywords_copy_activity), new h1e((byte) 21), f81.U, 64))));
        i = bn1.N(new fce(Integer.valueOf(R.string.settings_advanced_section_legacy_backup), null, bn1.N(a(gce.X0, tgeVar6))));
        List listN2 = bn1.N(jk8.R(gce.l0, a));
        ws4 ws4Var = fge.E;
        ArrayList arrayList5 = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            fge fgeVar6 = (fge) g2Var.next();
            arrayList5.add(q6e.y(fgeVar6.t, tge.q, fgeVar6.u, null, null, null, null, new cz2(11850727, true, new old(fgeVar6, (byte) 3)), 120));
        }
        List listO2 = bn1.O(lge.i, new fce(null, null, ql2.g1(ql2.f1(listN2, arrayList5), jk8.R(gce.N, a))), lge.h, lge.g, lge.j);
        j = listO2;
        k = ql2.f1(ql2.f1(ql2.f1(ql2.f1(ql2.f1(ql2.f1(ql2.f1(listO2, rl2.u0(c.values())), d), e), h), i), z2g.a), eja.a);
    }

    public static final ece a(gce gceVar, tge tgeVar) {
        return d((ece) jk8.R(gceVar, b), tgeVar, new h1e((byte) 23));
    }

    public static final List b(ece... eceVarArr) {
        return bn1.N(new fce(null, null, ze0.e1(eceVarArr)));
    }

    public static final ece c(gce gceVar, tge tgeVar) {
        return d((ece) jk8.R(gceVar, a), tgeVar, new h1e((byte) 22));
    }

    public static final ece d(ece eceVar, tge tgeVar, gt5 gt5Var) {
        return new ece(eceVar.a, tgeVar, eceVar.c, eceVar.d, eceVar.e, eceVar.f, eceVar.g, new cz2(1691016609, true, new k08((Object) eceVar, (Object) gt5Var, (byte) 26)));
    }
}
