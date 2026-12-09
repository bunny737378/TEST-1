package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class oc6 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oc6(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((oc6) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                ((oc6) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                return ((oc6) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((oc6) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (b) {
            case 0:
                oc6 oc6Var = new oc6((sc6) obj4, (de6) obj3, (wh9) obj2, ja3Var, (byte) 0);
                oc6Var.x = obj;
                return oc6Var;
            case 1:
                oc6 oc6Var2 = new oc6((zsg) obj4, (wv0) obj3, (String) obj2, ja3Var, (byte) 1);
                oc6Var2.x = obj;
                return oc6Var2;
            case 2:
                oc6 oc6Var3 = new oc6((utg) obj4, (rmg) obj3, (wh9) obj2, ja3Var, (byte) 2);
                oc6Var3.x = obj;
                return oc6Var3;
            default:
                oc6 oc6Var4 = new oc6((String) obj4, (List) obj3, (utg) obj2, ja3Var, (byte) 3);
                oc6Var4.x = obj;
                return oc6Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        wtg wtgVar;
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT backend_id FROM hidden_items WHERE section = ? AND media_type = ?");
                try {
                    jjdVarF0.A(1, hi2.i((de6) obj3));
                    jjdVarF0.A(2, ((wh9) obj2).name());
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                wv0 wv0Var = (wv0) obj3;
                String str = (String) obj2;
                t3aVar.d(zsg.P(wv0Var, str));
                t3aVar.d(zsg.O(wv0Var, str));
                return woi.a;
            case 2:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT DISTINCT backend_id FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n    ");
                try {
                    jjdVarF1.A(1, ((rmg) obj3).name());
                    jjdVarF1.A(2, hi2.j((wh9) obj2));
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(jjdVarF1.L(0));
                    }
                    jjdVarF1.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            default:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0((String) this.y);
                try {
                    Iterator it = ((List) obj3).iterator();
                    int i = 1;
                    while (it.hasNext()) {
                        jjdVarF2.A(i, (String) it.next());
                        i++;
                    }
                    if (jjdVarF2.Z()) {
                        String strL = jjdVarF2.L(0);
                        hi2 hi2Var = ((utg) obj2).c;
                        wtgVar = new wtg(hi2.q(strL), jjdVarF2.L(1), (int) jjdVarF2.getLong(2));
                        break;
                    } else {
                        wtgVar = null;
                    }
                    return wtgVar;
                } finally {
                    jjdVarF2.close();
                }
        }
    }
}
