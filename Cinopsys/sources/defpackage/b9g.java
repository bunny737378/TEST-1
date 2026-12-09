package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b9g {
    public static final b9g a = new b9g();

    public static dab a(int i, List list, boolean z) {
        list.getClass();
        if (!z) {
            return new dab(ayc.j0(list), false);
        }
        sx6 sx6VarJ0 = ayc.j0(ql2.q1(list, i < 0 ? 0 : i));
        return new dab(sx6VarJ0, sx6VarJ0.size() >= i);
    }

    public static boolean b(a9g a9gVar) {
        a9gVar.getClass();
        if (a9gVar.a) {
            String str = a9gVar.b;
            str.getClass();
            if (xcg.X0(str)) {
                return true;
            }
            List listM1 = xcg.m1("2.2.114", new String[]{"."}, 6);
            ArrayList arrayList = new ArrayList();
            Iterator it = listM1.iterator();
            while (it.hasNext()) {
                Integer numH0 = edg.H0((String) it.next());
                if (numH0 != null) {
                    arrayList.add(numH0);
                }
            }
            List listM2 = xcg.m1(str, new String[]{"."}, 6);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listM2.iterator();
            while (it2.hasNext()) {
                Integer numH1 = edg.H0((String) it2.next());
                if (numH1 != null) {
                    arrayList2.add(numH1);
                }
            }
            int iMax = Math.max(arrayList.size(), arrayList2.size());
            int i = 0;
            while (i < iMax) {
                int iIntValue = ((Number) ((i < 0 || i >= arrayList.size()) ? 0 : arrayList.get(i))).intValue();
                int iIntValue2 = ((Number) ((i < 0 || i >= arrayList2.size()) ? 0 : arrayList2.get(i))).intValue();
                if (iIntValue == iIntValue2) {
                    i++;
                } else if (iIntValue > iIntValue2) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public static pw7 c(boolean z, boolean z2) {
        pw7 pw7VarW = bn1.w();
        pw7VarW.add(zu5.q);
        if (z) {
            pw7VarW.add(zu5.t);
        }
        if (z2) {
            pw7VarW.add(zu5.u);
        }
        return bn1.n(pw7VarW);
    }
}
