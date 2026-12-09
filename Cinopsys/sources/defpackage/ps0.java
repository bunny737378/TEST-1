package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ps0 {
    public static final Set a = ze0.f1(new String[]{"flatrate", "free", "ads"});
    public static final Set b = ze0.f1(new String[]{"rent", "buy"});

    /* JADX WARN: Code duplicated, block: B:39:0x0117  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[LOOP:7: B:40:0x011b->B:96:?, LOOP_END, SYNTHETIC] */
    public static os0 a(ArrayList arrayList, Set set, Set set2, Set set3, boolean z, boolean z2, String str, HashSet hashSet) {
        Iterator it;
        arrayList.getClass();
        set.getClass();
        set2.getClass();
        set3.getClass();
        str.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xs0 xs0Var = (xs0) obj;
            rs0 rs0Var = new rs0(xs0Var.a, xs0Var.b);
            Object arrayList4 = linkedHashMap.get(rs0Var);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(rs0Var, arrayList4);
            }
            ((List) arrayList4).add(obj);
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            rs0 rs0Var2 = (rs0) it2.next();
            Collection collection = (List) linkedHashMap.get(rs0Var2);
            if (collection == null) {
                collection = mp4.q;
            }
            pw7 pw7VarW = bn1.w();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : collection) {
                if (a.contains(((xs0) obj2).e)) {
                    arrayList5.add(obj2);
                }
            }
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList6 = new ArrayList();
            int size2 = arrayList5.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayList5.get(i2);
                i2++;
                if (hashSet2.add(Integer.valueOf(((xs0) obj3).c))) {
                    arrayList6.add(obj3);
                }
            }
            int size3 = arrayList6.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj4 = arrayList6.get(i3);
                i3++;
                xs0 xs0Var2 = (xs0) obj4;
                pw7VarW.add(new qs0(rs0Var2.a, xs0Var2.c, rs0Var2.b, "subscription", xs0Var2.d));
            }
            if (!hashSet.contains(rs0Var2)) {
                if (!collection.isEmpty()) {
                    it = collection.iterator();
                    while (it.hasNext()) {
                        if (b.contains(((xs0) it.next()).e)) {
                            pw7VarW.add(new qs0(rs0Var2.a, 0, rs0Var2.b, "digital", ""));
                            break;
                        }
                    }
                }
            } else if (!collection.isEmpty()) {
                Iterator it3 = collection.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (e77.i(((xs0) it3.next()).e, "rent")) {
                            if (!collection.isEmpty()) {
                                it = collection.iterator();
                                while (it.hasNext()) {
                                    if (b.contains(((xs0) it.next()).e)) {
                                        pw7VarW.add(new qs0(rs0Var2.a, 0, rs0Var2.b, "digital", ""));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            if (set2.contains(b(rs0Var2.a, 0, rs0Var2.b, "baseline", str))) {
                ListIterator listIterator = pw7VarN.listIterator(0);
                while (true) {
                    ow7 ow7Var = (ow7) listIterator;
                    if (ow7Var.hasNext()) {
                        qs0 qs0Var = (qs0) ow7Var.next();
                        int i4 = qs0Var.a;
                        int i5 = qs0Var.d;
                        String str2 = qs0Var.c;
                        if (!set2.contains(b(i4, i5, qs0Var.b, str2, str))) {
                            arrayList2.add(qs0Var);
                            if (str2.equals("subscription") ? z && set3.contains(Integer.valueOf(i5)) : z2) {
                                arrayList3.add(qs0Var);
                            }
                        }
                    }
                }
            } else {
                vl2.x0(arrayList2, pw7VarN);
                arrayList2.add(new qs0(rs0Var2.a, 0, rs0Var2.b, "baseline", ""));
            }
        }
        return new os0(arrayList2, arrayList3);
    }

    public static String b(int i, int i2, String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("_");
        sb.append(i2);
        return tb2.q(sb, "_", str3);
    }
}
