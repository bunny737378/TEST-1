package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class inf {
    public final wu4 a;
    public final rud b;

    public inf(wu4 wu4Var, rud rudVar) {
        wu4Var.getClass();
        rudVar.getClass();
        this.a = wu4Var;
        this.b = rudVar;
        new ef8("SimklStructurePruner");
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0122 A[LOOP:1: B:43:0x011c->B:45:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0158  */
    /* JADX WARN: Code duplicated, block: B:52:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x0167  */
    /* JADX WARN: Code duplicated, block: B:55:0x0179 A[LOOP:0: B:54:0x0177->B:55:0x0179, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0179, please report this as an issue */
    public final Object a(String str, Set set, la3 la3Var) {
        hnf hnfVar;
        Object obj;
        Set set2;
        ArrayList arrayList;
        String str2;
        Set set3;
        ArrayList arrayList2;
        HashSet hashSet;
        Iterator it;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size;
        String str3 = str;
        if (la3Var instanceof hnf) {
            hnfVar = (hnf) la3Var;
            int i = hnfVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                hnfVar.A = i - Integer.MIN_VALUE;
            } else {
                hnfVar = new hnf(this, la3Var);
            }
        } else {
            hnfVar = new hnf(this, la3Var);
        }
        Object objO = hnfVar.y;
        int i2 = hnfVar.A;
        jc3 jc3Var = jc3.q;
        wu4 wu4Var = this.a;
        ja3 ja3Var = null;
        int i3 = 0;
        if (i2 == 0) {
            d26.N(objO);
            if (set.isEmpty()) {
                return new Integer(0);
            }
            hnfVar.v = str3;
            hnfVar.w = set;
            hnfVar.A = 1;
            Object objM0 = leg.M0(hnfVar, new n90(str3, ja3Var, (byte) 19), wu4Var.a, true, false);
            if (objM0 != jc3Var) {
                obj = objM0;
                set2 = set;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            Set set4 = hnfVar.w;
            String str4 = hnfVar.v;
            d26.N(objO);
            set2 = set4;
            str3 = str4;
            obj = objO;
        } else {
            if (i2 == 2) {
                arrayList2 = hnfVar.x;
                set3 = hnfVar.w;
                str2 = hnfVar.v;
                d26.N(objO);
                arrayList = arrayList2;
                set2 = set3;
                str3 = str2;
                hashSet = new HashSet();
                it = set2.iterator();
                while (it.hasNext()) {
                    hashSet.add(new Integer(((Number) ((k3b) it.next()).q).intValue()));
                }
                List listY1 = ql2.y1(cce.o0(hashSet, new Integer(0)));
                hnfVar.v = str3;
                hnfVar.w = null;
                hnfVar.x = arrayList;
                hnfVar.A = 3;
                objO = this.b.o(hnfVar, str3, listY1);
                if (objO != jc3Var) {
                    arrayList3 = arrayList;
                }
                return jc3Var;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList3 = hnfVar.x;
            Set set5 = hnfVar.w;
            d26.N(objO);
        }
        int iIntValue = ((Number) objO).intValue();
        if (arrayList3.isEmpty() || iIntValue > 0) {
            arrayList3.size();
            arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
            size = arrayList3.size();
            while (i3 < size) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                yv4 yv4Var = (yv4) obj2;
                arrayList4.add("S" + yv4Var.c() + "E" + yv4Var.a());
            }
            arrayList4.toString();
        }
        return new Integer(arrayList3.size());
        arrayList = new ArrayList();
        for (Object obj3 : (Iterable) obj) {
            yv4 yv4Var2 = (yv4) obj3;
            if (!set2.contains(new k3b(new Integer(yv4Var2.c()), new Integer(yv4Var2.a())))) {
                arrayList.add(obj3);
            }
        }
        if (arrayList.isEmpty()) {
            hashSet = new HashSet();
            it = set2.iterator();
            while (it.hasNext()) {
                hashSet.add(new Integer(((Number) ((k3b) it.next()).q).intValue()));
            }
            List listY2 = ql2.y1(cce.o0(hashSet, new Integer(0)));
            hnfVar.v = str3;
            hnfVar.w = null;
            hnfVar.x = arrayList;
            hnfVar.A = 3;
            objO = this.b.o(hnfVar, str3, listY2);
            if (objO != jc3Var) {
                arrayList3 = arrayList;
                int iIntValue2 = ((Number) objO).intValue();
                if (arrayList3.isEmpty()) {
                    arrayList3.size();
                    arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                    size = arrayList3.size();
                    while (i3 < size) {
                        Object obj4 = arrayList3.get(i3);
                        i3++;
                        yv4 yv4Var3 = (yv4) obj4;
                        arrayList4.add("S" + yv4Var3.c() + "E" + yv4Var3.a());
                    }
                    arrayList4.toString();
                } else {
                    arrayList3.size();
                    arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                    size = arrayList3.size();
                    while (i3 < size) {
                        Object obj5 = arrayList3.get(i3);
                        i3++;
                        yv4 yv4Var4 = (yv4) obj5;
                        arrayList4.add("S" + yv4Var4.c() + "E" + yv4Var4.a());
                    }
                    arrayList4.toString();
                }
                return new Integer(arrayList3.size());
            }
        } else {
            ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList, 10));
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj6 = arrayList.get(i4);
                i4++;
                bjb.x(((yv4) obj6).b(), arrayList5);
            }
            hnfVar.v = str3;
            hnfVar.w = set2;
            hnfVar.x = arrayList;
            hnfVar.A = 2;
            Object objL0 = leg.L0(hnfVar, new c8((byte) 8, ja3Var, wu4Var, arrayList5), wu4Var.a);
            if (objL0 != jc3Var) {
                objL0 = woi.a;
            }
            if (objL0 != jc3Var) {
                str2 = str3;
                set3 = set2;
                arrayList2 = arrayList;
                arrayList = arrayList2;
                set2 = set3;
                str3 = str2;
                hashSet = new HashSet();
                it = set2.iterator();
                while (it.hasNext()) {
                    hashSet.add(new Integer(((Number) ((k3b) it.next()).q).intValue()));
                }
                List listY3 = ql2.y1(cce.o0(hashSet, new Integer(0)));
                hnfVar.v = str3;
                hnfVar.w = null;
                hnfVar.x = arrayList;
                hnfVar.A = 3;
                objO = this.b.o(hnfVar, str3, listY3);
                if (objO != jc3Var) {
                    arrayList3 = arrayList;
                    int iIntValue3 = ((Number) objO).intValue();
                    if (arrayList3.isEmpty()) {
                        arrayList3.size();
                        arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                        size = arrayList3.size();
                        while (i3 < size) {
                            Object obj7 = arrayList3.get(i3);
                            i3++;
                            yv4 yv4Var5 = (yv4) obj7;
                            arrayList4.add("S" + yv4Var5.c() + "E" + yv4Var5.a());
                        }
                        arrayList4.toString();
                    } else {
                        arrayList3.size();
                        arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                        size = arrayList3.size();
                        while (i3 < size) {
                            Object obj8 = arrayList3.get(i3);
                            i3++;
                            yv4 yv4Var6 = (yv4) obj8;
                            arrayList4.add("S" + yv4Var6.c() + "E" + yv4Var6.a());
                        }
                        arrayList4.toString();
                    }
                    return new Integer(arrayList3.size());
                }
            }
        }
        return jc3Var;
    }
}
