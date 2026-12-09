package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i8k {
    public final ibg a;

    public i8k(ibg ibgVar) {
        ibgVar.getClass();
        this.a = ibgVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        h8k h8kVar;
        Integer numValueOf;
        if (la3Var instanceof h8k) {
            h8kVar = (h8k) la3Var;
            int i = h8kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                h8kVar.x = i - Integer.MIN_VALUE;
            } else {
                h8kVar = new h8k(this, la3Var);
            }
        } else {
            h8kVar = new h8k(this, la3Var);
        }
        Object objV = h8kVar.v;
        int i2 = h8kVar.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarA = this.a.a();
            h8kVar.x = 1;
            objV = bf3.v(rg5VarA, h8kVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        ls9 ls9Var = (ls9) objV;
        int i3 = ls9Var.c;
        Map map = ls9Var.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(((l2) map).c()));
        for (Map.Entry entry : ((l2) map).a()) {
            Object key = entry.getKey();
            ks9 ks9Var = (ks9) entry.getValue();
            linkedHashMap.put(key, new Integer(ks9Var.a + ks9Var.b));
        }
        gu3 gu3Var = gu3.a;
        ea8 ea8VarN = gu3.N();
        int iC = ez1.C(ea8VarN.b()) - 1;
        eu3.Companion.getClass();
        ea8 ea8VarZ = tl8.z(ea8VarN, iC, eu3.a);
        u47 u47Var = new u47(0, 6, 1);
        ArrayList arrayList = new ArrayList(rl2.t0(u47Var, 10));
        Iterator it = u47Var.iterator();
        while (true) {
            t47 t47Var = (t47) it;
            if (!t47Var.u) {
                return new g8k(arrayList, i3, iC);
            }
            int iNextInt = t47Var.nextInt();
            if (iNextInt > iC) {
                numValueOf = null;
            } else {
                eu3.Companion.getClass();
                Integer num = (Integer) linkedHashMap.get(tl8.I(ea8VarZ, iNextInt, eu3.a));
                numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
            }
            arrayList.add(numValueOf);
        }
    }
}
