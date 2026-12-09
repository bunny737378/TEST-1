package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t24 {
    public static final List a;
    public static final List b;
    public static final Set c;

    static {
        k24 k24Var = k24.t;
        k24 k24Var2 = k24.u;
        k24 k24Var3 = k24.x;
        k24 k24Var4 = k24.z;
        k24 k24Var5 = k24.A;
        k24 k24Var6 = k24.B;
        k24 k24Var7 = k24.C;
        k24 k24Var8 = k24.D;
        a = bn1.O(k24Var, k24Var2, k24Var3, k24Var4, k24Var5, k24Var6, k24Var7, k24Var8);
        b = bn1.O(k24Var, k24Var2, k24.v, k24.w, k24Var3, k24.y, k24Var4, k24Var5, k24Var6, k24Var7, k24Var8);
        c = ze0.f1(new k24[]{k24Var, k24Var2});
    }

    public static final List a() {
        return a;
    }

    public static final List b() {
        return b;
    }

    public static final Set c(String str, List list) {
        Object next;
        list.getClass();
        if (str == null || xcg.X0(str)) {
            return tp4.q;
        }
        List<String> listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        for (String str2 : listM1) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((k24) next).q.equals(xcg.y1(str2).toString()));
            k24 k24Var = (k24) next;
            if (k24Var != null) {
                arrayList.add(k24Var);
            }
        }
        return ql2.D1(arrayList);
    }

    public static final List d(String str, List list) {
        Object objPrevious;
        list.getClass();
        if (str == null || xcg.X0(str)) {
            return list;
        }
        List listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM1.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            for (Object obj2 : list) {
                if (((k24) obj2).q.equals(xcg.y1(str2).toString())) {
                    obj = obj2;
                    break;
                }
            }
            k24 k24Var = (k24) obj;
            if (k24Var != null) {
                arrayList.add(k24Var);
            }
        }
        ArrayList arrayList2 = new ArrayList(ql2.y1(ql2.C1(arrayList)));
        int i = 0;
        for (Object obj3 : list) {
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            k24 k24Var2 = (k24) obj3;
            if (!arrayList2.contains(k24Var2)) {
                List listSubList = list.subList(0, i);
                ListIterator listIterator = listSubList.listIterator(listSubList.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!arrayList2.contains((k24) objPrevious));
                k24 k24Var3 = (k24) objPrevious;
                arrayList2.add(k24Var3 == null ? 0 : arrayList2.indexOf(k24Var3) + 1, k24Var2);
            }
            i = i2;
        }
        return arrayList2;
    }

    public static final k3b e(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (!c.contains((k24) obj)) {
                break;
            }
            arrayListW.add(obj);
        }
        return new k3b(arrayListW, ql2.G0(list, arrayListW.size()));
    }
}
