package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nxb {
    public static final Set a = ze0.f1(new cyb[]{cyb.u, cyb.v, cyb.w, cyb.x});
    public static final Set b = ze0.f1(new String[]{"hero", "sync_progress", "active_checkin"});

    public static final pw7 a(pxa pxaVar, boolean z) {
        pxaVar.getClass();
        pw7 pw7VarW = bn1.w();
        pw7VarW.add(cyb.t);
        for (cyb cybVar : pxaVar.F0) {
            if (!pxaVar.G0.contains(cybVar)) {
                switch (cybVar.ordinal()) {
                    case 0:
                    case 14:
                        break;
                    case 1:
                    case 2:
                    case 3:
                        pw7VarW.add(cybVar);
                        break;
                    case 4:
                        if (pxaVar.X != null || pxaVar.W || pxaVar.e0 != null) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 5:
                        if (!pxaVar.H.isEmpty()) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 6:
                        if (pxaVar.d && pxaVar.D0 && (!pxaVar.s0.isEmpty() || pxaVar.t0)) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 7:
                        if (!pxaVar.x.isEmpty()) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 8:
                        if (!pxaVar.y.isEmpty()) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 9:
                        if (!pxaVar.C.isEmpty()) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 10:
                        if (pxaVar.P || pxaVar.O.a != 0) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 11:
                        if (!pxaVar.D.isEmpty()) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 12:
                        if (pxaVar.H0) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        if (!pxaVar.E.isEmpty()) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 15:
                        if (!pxaVar.n0.isEmpty()) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 16:
                        if (pxaVar.E0 && !pxaVar.f0.isEmpty()) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    case 17:
                        if (z) {
                            pw7VarW.add(cybVar);
                        }
                        break;
                    default:
                        qp3.c();
                        return null;
                }
            }
        }
        return bn1.n(pw7VarW);
    }

    public static final String b(int i, boolean z) {
        int iAbs = Math.abs(i);
        int i2 = z ? iAbs / 1440 : 0;
        int i3 = (iAbs - (i2 * 1440)) / 60;
        int i4 = iAbs % 60;
        String strJ = bjb.j(i2, "d");
        String str = null;
        if (i2 <= 0) {
            strJ = null;
        }
        String strJ2 = bjb.j(i3, "h");
        if (i3 <= 0) {
            strJ2 = null;
        }
        String strJ3 = bjb.j(i4, "m");
        if (i4 > 0 || (i2 == 0 && i3 == 0)) {
            str = strJ3;
        }
        return (i < 0 ? "-" : "").concat(ql2.R0(ze0.M0(new String[]{strJ, strJ2, str}), " ", null, null, null, 62));
    }

    public static final ArrayList c(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (!a.contains((cyb) obj)) {
                arrayListW.add(obj);
            }
        }
        return arrayListW;
    }

    public static final pw7 d(boolean z, boolean z2) {
        pw7 pw7VarW = bn1.w();
        pw7VarW.add("hero");
        if (z) {
            pw7VarW.add("sync_progress");
        }
        if (z2) {
            pw7VarW.add("active_checkin");
        }
        return bn1.n(pw7VarW);
    }

    public static final Integer e(cyb cybVar, List list, List list2) {
        list.getClass();
        list2.getClass();
        cyb cybVar2 = cyb.t;
        if (cybVar == cybVar2) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((cyb) obj) != cybVar2) {
                arrayList.add(obj);
            }
        }
        int iIndexOf = arrayList.indexOf(cybVar);
        if (iIndexOf < 0) {
            return null;
        }
        return Integer.valueOf(list.size() + iIndexOf);
    }

    public static final cyb f(Object obj, List list, List list2) {
        list.getClass();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((cyb) it.next()).q.equals(obj)) {
                break;
            }
            i++;
        }
        Object obj2 = null;
        if (i < 0) {
            if ((obj instanceof String) && b.contains(obj)) {
                return cyb.t;
            }
            return null;
        }
        List listQ1 = ql2.q1(list, i + 1);
        ListIterator listIterator = listQ1.listIterator(listQ1.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            if (list2.contains((cyb) objPrevious)) {
                obj2 = objPrevious;
                break;
            }
        }
        return (cyb) obj2;
    }

    public static final c1e g(uyb uybVar, pl2 pl2Var) {
        int iOrdinal = uybVar.ordinal();
        if (iOrdinal == 0) {
            int iOrdinal2 = pl2Var.ordinal();
            if (iOrdinal2 == 0) {
                return c1e.A;
            }
            if (iOrdinal2 == 1) {
                return c1e.u;
            }
            if (iOrdinal2 == 2) {
                return c1e.t;
            }
            if (iOrdinal2 == 3) {
                return c1e.C;
            }
            qp3.c();
            return null;
        }
        if (iOrdinal != 1) {
            qp3.c();
            return null;
        }
        int iOrdinal3 = pl2Var.ordinal();
        if (iOrdinal3 == 0) {
            return c1e.B;
        }
        if (iOrdinal3 == 1) {
            return c1e.v;
        }
        if (iOrdinal3 == 2) {
            return c1e.w;
        }
        if (iOrdinal3 == 3) {
            return c1e.D;
        }
        qp3.c();
        return null;
    }
}
