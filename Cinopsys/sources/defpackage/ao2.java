package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ao2 {
    public final c5h a;
    public final t5h b;
    public final long c;
    public final long d;

    public ao2(c5h c5hVar, t5h t5hVar, long j, long j2) {
        c5hVar.getClass();
        this.a = c5hVar;
        this.b = t5hVar;
        this.c = j;
        this.d = j2;
    }

    public static ArrayList b(ArrayList arrayList, ArrayList arrayList2, xn2 xn2Var, gt5 gt5Var) {
        Float f;
        u47 u47VarE = bn1.E(arrayList);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = u47VarE.iterator();
        while (true) {
            t47 t47Var = (t47) it;
            if (!t47Var.u) {
                return arrayList3;
            }
            int iNextInt = t47Var.nextInt();
            u4h u4hVar = (u4h) arrayList.get(iNextInt);
            nib nibVar = null;
            if (u4hVar != null && (f = (Float) arrayList2.get(iNextInt)) != null) {
                nibVar = new nib(iNextInt, u4hVar, yy1.L(f.floatValue(), (int) (u4hVar.c >> 32), xn2Var.b, xn2Var.j), ((wl2) gt5Var.j(Integer.valueOf(iNextInt))).a);
            }
            if (nibVar != null) {
                arrayList3.add(nibVar);
            }
        }
    }

    public static ArrayList c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u4h u4hVar = (u4h) obj;
            arrayList2.add(u4hVar != null ? Float.valueOf((int) (u4hVar.c >> 32)) : null);
        }
        return arrayList2;
    }

    public final ArrayList a(List list, Integer num, t5h t5hVar) {
        t5h t5hVarA = t5h.a(t5hVar, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            u4h u4hVarA = null;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            String str = (String) obj;
            String str2 = str.length() > 0 ? str : null;
            if (str2 != null) {
                u4hVarA = c5h.a(this.a, str2, (num == null || i != num.intValue()) ? t5hVar : t5hVarA, false, 0, 0L, null, null, 2044);
            }
            arrayList.add(u4hVarA);
            i = i2;
        }
        return arrayList;
    }
}
