package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class qzc {
    /* JADX WARN: Code duplicated, block: B:21:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    public static rzc a(wag wagVar, oag oagVar, zi8 zi8Var, boolean z) {
        dfg dfgVar;
        zdl zdlVar;
        sqb sqbVarD;
        sqb sqbVarD2;
        sqb sqbVarD3;
        Map mapSingletonMap;
        dfg dfgVar2;
        j46 j46Var;
        efg efgVarG;
        Object next;
        wagVar.getClass();
        if (oagVar == null || (efgVarG = oagVar.g()) == null) {
            dfgVar = null;
        } else {
            Iterator it = efgVarG.q.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!e77.i(((dfg) next).getId(), wagVar.F));
            dfgVar = (dfg) next;
        }
        if (dfgVar != null) {
            if (dfgVar instanceof z46) {
                z46 z46Var = (z46) dfgVar;
                zdlVar = new j46(z46Var.a, z46Var.b, z46Var.c);
            } else {
                zdlVar = null;
            }
            if (zdlVar == null) {
                if (oagVar != null) {
                    zdlVar = new zdl(oagVar.getId(), (byte) 3);
                } else {
                    zdlVar = null;
                }
            }
        } else if (oagVar != null) {
            zdlVar = new zdl(oagVar.getId(), (byte) 3);
        } else {
            zdlVar = null;
        }
        List<String> list = wagVar.t;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        for (String str : list) {
            if (e77.i(str, zdlVar != null ? zdlVar.b() : null)) {
                mapSingletonMap = zdlVar.a();
            } else if (zi8Var == null || (dfgVar2 = (dfg) zi8Var.get(str)) == null) {
                str.getClass();
                mapSingletonMap = Collections.singletonMap("product_id", str);
                mapSingletonMap.getClass();
            } else {
                if (dfgVar2 instanceof z46) {
                    z46 z46Var2 = (z46) dfgVar2;
                    j46Var = new j46(z46Var2.a, z46Var2.b, z46Var2.c);
                } else {
                    j46Var = null;
                }
                if (j46Var != null) {
                    mapSingletonMap = j46Var.a();
                } else {
                    str.getClass();
                    mapSingletonMap = Collections.singletonMap("product_id", str);
                    mapSingletonMap.getClass();
                }
            }
            arrayList.add(mapSingletonMap);
        }
        return new rzc(wagVar.t, Long.valueOf(wagVar.v), wagVar.B, (oagVar == null || (sqbVarD3 = oagVar.d()) == null) ? null : Double.valueOf(sqbVarD3.t / 1000000.0d), (oagVar == null || (sqbVarD2 = oagVar.d()) == null) ? null : sqbVarD2.q, (oagVar == null || (sqbVarD = oagVar.d()) == null) ? null : sqbVarD.u, oagVar != null ? oagVar.f() : null, dfgVar != null ? dfgVar.d() : null, wagVar.H, arrayList, z, wagVar.C, wagVar.E);
    }

    public final id7 serializer() {
        return pzc.a;
    }
}
