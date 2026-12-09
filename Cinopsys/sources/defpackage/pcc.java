package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class pcc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ yec y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pcc(byte b, ja3 ja3Var, yec yecVar) {
        super(2, ja3Var);
        this.w = b;
        this.y = yecVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((pcc) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
            case 1:
                ((pcc) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
            case 2:
                ((pcc) v((ja3) obj2, (Set) obj)).x(woiVar);
                break;
            case 3:
                ((pcc) v((ja3) obj2, (List) obj)).x(woiVar);
                break;
            case 4:
                ((pcc) v((ja3) obj2, (Map) obj)).x(woiVar);
                break;
            default:
                ((pcc) v((ja3) obj2, (epe) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        yec yecVar = this.y;
        switch (b) {
            case 0:
                pcc pccVar = new pcc((byte) 0, ja3Var, yecVar);
                pccVar.x = obj;
                return pccVar;
            case 1:
                pcc pccVar2 = new pcc((byte) 1, ja3Var, yecVar);
                pccVar2.x = obj;
                return pccVar2;
            case 2:
                pcc pccVar3 = new pcc((byte) 2, ja3Var, yecVar);
                pccVar3.x = obj;
                return pccVar3;
            case 3:
                pcc pccVar4 = new pcc((byte) 3, ja3Var, yecVar);
                pccVar4.x = obj;
                return pccVar4;
            case 4:
                pcc pccVar5 = new pcc((byte) 4, ja3Var, yecVar);
                pccVar5.x = obj;
                return pccVar5;
            default:
                pcc pccVar6 = new pcc((byte) 5, ja3Var, yecVar);
                pccVar6.x = obj;
                return pccVar6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        lcc lccVarB;
        woi woiVar;
        mx6 mx6VarH0;
        byte b = this.w;
        woi woiVar2 = woi.a;
        yec yecVar = this.y;
        switch (b) {
            case 0:
                List list = (List) this.x;
                d26.N(obj);
                mx6 mx6VarH1 = ayc.h0(list);
                n5g n5gVar = yecVar.R;
                while (true) {
                    Object value3 = n5gVar.getValue();
                    lcc lccVar = (lcc) value3;
                    mx6 mx6Var = mx6VarH1;
                    if (n5gVar.i(value3, lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, mx6VarH1.contains(lccVar.p0) ? lccVar.p0 : (i1f) ql2.K0(mx6VarH1), null, null, mx6Var, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -1153, -1, 7))) {
                        return woiVar2;
                    }
                    mx6VarH1 = mx6Var;
                }
                break;
            case 1:
                List list2 = (List) this.x;
                d26.N(obj);
                mx6 mx6VarH2 = ayc.h0(list2);
                n5g n5gVar2 = yecVar.R;
                while (true) {
                    Object value4 = n5gVar2.getValue();
                    lcc lccVar2 = (lcc) value4;
                    mx6 mx6Var2 = mx6VarH2;
                    if (n5gVar2.i(value4, lcc.b(lccVar2, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, mx6VarH2.contains(lccVar2.q0) ? lccVar2.q0 : (i1f) ql2.K0(mx6VarH2), null, null, mx6Var2, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -2305, -1, 7))) {
                        return woiVar2;
                    }
                    mx6VarH2 = mx6Var2;
                }
                break;
            case 2:
                Set set = (Set) this.x;
                d26.N(obj);
                n5g n5gVar3 = yecVar.R;
                do {
                    value = n5gVar3.getValue();
                } while (!n5gVar3.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, ayc.m0(set), -1, -1, -1, -1, 3)));
                return woiVar2;
            case 3:
                List list3 = (List) this.x;
                d26.N(obj);
                mx6 mx6VarH3 = ayc.h0(list3);
                n5g n5gVar4 = yecVar.R;
                while (true) {
                    Object value5 = n5gVar4.getValue();
                    lcc lccVar3 = (lcc) value5;
                    mx6 mx6Var3 = mx6VarH3;
                    if (n5gVar4.i(value5, lcc.b(lccVar3, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, mx6VarH3.contains(lccVar3.o0) ? lccVar3.o0 : (a1a) ql2.K0(mx6VarH3), null, null, mx6Var3, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -577, -1, 7))) {
                        return woiVar2;
                    }
                    mx6VarH3 = mx6Var3;
                }
                break;
            case 4:
                Map map = (Map) this.x;
                d26.N(obj);
                n5g n5gVar5 = yecVar.R;
                do {
                    value2 = n5gVar5.getValue();
                    lccVarB = (lcc) value2;
                    v2 v2Var = lccVarB.R;
                    if (v2Var != null) {
                        lccVarB = lcc.b(lccVarB, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, ayc.k0(yec.a0(v2Var, map)), null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -2049, -1, -1, 7);
                    }
                } while (!n5gVar5.i(value2, lccVarB));
                return woiVar2;
            default:
                epe epeVar = (epe) this.x;
                d26.N(obj);
                n5g n5gVar6 = yecVar.R;
                while (true) {
                    Object value6 = n5gVar6.getValue();
                    lcc lccVar4 = (lcc) value6;
                    List list4 = epeVar.a;
                    if (list4 != null) {
                        int i = 10;
                        ArrayList arrayList = new ArrayList(rl2.t0(list4, 10));
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            uoe uoeVar = (uoe) it.next();
                            List list5 = ncc.a;
                            uoeVar.getClass();
                            String str = uoeVar.a;
                            String str2 = uoeVar.c;
                            String str3 = uoeVar.d;
                            if (str3 == null) {
                                str3 = uoeVar.c;
                            } else {
                                if (xcg.X0(str3)) {
                                    str3 = null;
                                }
                                if (str3 == null) {
                                    str3 = uoeVar.c;
                                }
                            }
                            String str4 = !xcg.X0(str3) ? str3 : null;
                            String str5 = uoeVar.b;
                            String str6 = uoeVar.f;
                            int i2 = uoeVar.g;
                            String str7 = uoeVar.l;
                            String str8 = str7 == null ? "" : str7;
                            List list6 = uoeVar.j;
                            woi woiVar3 = woiVar2;
                            Iterator it2 = it;
                            ArrayList arrayList2 = new ArrayList(rl2.t0(list6, i));
                            Iterator it3 = list6.iterator();
                            while (it3.hasNext()) {
                                arrayList2.add(new rqb(null, null, (String) it3.next(), null));
                                i2 = i2;
                            }
                            arrayList.add(new kt7(str, str2, str4, null, str5, str6, i2, str8, str7, arrayList2));
                            it = it2;
                            woiVar2 = woiVar3;
                            i = 10;
                        }
                        woiVar = woiVar2;
                        mx6VarH0 = ayc.h0(arrayList);
                    } else {
                        woiVar = woiVar2;
                        mx6VarH0 = null;
                    }
                    if (n5gVar6.i(value6, yec.Z(lcc.b(lccVar4, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, mx6VarH0, epeVar.b, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -786433, -1, -1, 7)))) {
                        return woiVar;
                    }
                    woiVar2 = woiVar;
                }
                break;
        }
    }
}
