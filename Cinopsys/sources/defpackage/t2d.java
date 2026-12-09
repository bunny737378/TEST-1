package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t2d {
    public static final long a;

    static {
        xw2 xw2Var = uk4.t;
        a = bki.d0(24, yk4.HOURS);
    }

    public static final ArrayList a(ArrayList arrayList, o37 o37Var, o37 o37Var2, boolean z) {
        o37Var.getClass();
        o37Var2.getClass();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            s2d s2dVar = (s2d) obj;
            if (i >= 10) {
                break;
            }
            o37 o37Var3 = s2dVar.b;
            o37Var3.getClass();
            if (o37Var3.compareTo(o37Var) >= 0 && o37Var3.compareTo(o37Var2) <= 0 && (!z || s2dVar.c.compareTo(o37Var2) <= 0)) {
                arrayList2.add(new sk4(s2dVar, !z));
                if (!z) {
                    i++;
                }
            }
        }
        return arrayList2;
    }

    public static final o37 b(String str) {
        str.getClass();
        gu3 gu3Var = gu3.a;
        return gu3.E(str);
    }

    public static final long c() {
        return a;
    }

    public static final o37 d(String str) {
        str.getClass();
        gu3 gu3Var = gu3.a;
        ea8 ea8VarF = gu3.F(str);
        if (ea8VarF == null) {
            return null;
        }
        of5 of5Var = vah.b;
        return rn3.t(ea8VarF, bf3.o());
    }

    public static final o37 f(o37 o37Var, sja sjaVar, ArrayList arrayList, ArrayList arrayList2) {
        o37 o37VarD;
        o37Var.getClass();
        sjaVar.getClass();
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(d((String) obj));
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            arrayList4.add(b((String) obj2));
        }
        ArrayList arrayListF1 = ql2.f1(arrayList3, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayListF1.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayListF1.get(i4);
            i4++;
            o37 o37Var2 = (o37) obj3;
            if (o37Var2 != null) {
                xw2 xw2Var = uk4.t;
                o37VarD = o37Var2.d(bki.e0(sjaVar.t, yk4.MINUTES));
            } else {
                o37VarD = null;
            }
            if (o37VarD != null) {
                arrayList5.add(o37VarD);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj4 = arrayList5.get(i);
            i++;
            if (((o37) obj4).compareTo(o37Var) > 0) {
                arrayList6.add(obj4);
            }
        }
        return (o37) ql2.Z0(arrayList6);
    }

    public static final Set g(Collection collection, Collection collection2, Collection collection3) {
        collection.getClass();
        collection2.getClass();
        collection3.getClass();
        return cce.l0(cce.l0(ql2.D1(collection), ql2.D1(collection2)), ql2.D1(collection3));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b5  */
    public static ArrayList h(hga hgaVar, sja sjaVar, Set set, v30 v30Var) {
        s2d s2dVar;
        o37 o37VarB;
        String str;
        o37 o37VarD;
        hgaVar.getClass();
        sjaVar.getClass();
        set.getClass();
        v30Var.getClass();
        xw2 xw2Var = uk4.t;
        long jE0 = bki.e0(sjaVar.t, yk4.MINUTES);
        List list = hgaVar.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            s2d s2dVar2 = null;
            if (!it.hasNext()) {
                break;
            }
            n0a n0aVar = (n0a) it.next();
            String str2 = n0aVar.b;
            str2.getClass();
            t1f t1fVar = new t1f(wh9.t, str2, null, null);
            if (!set.contains(t1fVar.e()) && (str = n0aVar.q) != null && (o37VarD = d(str)) != null) {
                s2dVar2 = new s2d(t1fVar, o37VarD.d(jE0), o37VarD, n0aVar.f, n0aVar.b, n0aVar, null);
            }
            if (s2dVar2 != null) {
                arrayList.add(s2dVar2);
            }
        }
        List<jv1> list2 = hgaVar.b;
        ArrayList arrayList2 = new ArrayList();
        for (jv1 jv1Var : list2) {
            Set set2 = hgaVar.c;
            String str3 = jv1Var.a;
            int i = jv1Var.l;
            int i2 = jv1Var.k;
            if (set2.contains(str3)) {
                s2dVar = null;
            } else {
                String str4 = jv1Var.a;
                str4.getClass();
                t1f t1fVar2 = new t1f(wh9.w, str4, Integer.valueOf(i2), Integer.valueOf(i));
                if (set.contains(t1fVar2.e()) || (o37VarB = b(jv1Var.o)) == null) {
                    s2dVar = null;
                } else {
                    s2dVar = new s2d(t1fVar2, o37VarB.d(jE0), o37VarB, q6e.R(v30Var, jv1Var.c, jv1Var.y), jv1Var.a, null, jv1Var);
                }
            }
            if (s2dVar != null) {
                arrayList2.add(s2dVar);
            }
        }
        return ql2.f1(arrayList, arrayList2);
    }
}
