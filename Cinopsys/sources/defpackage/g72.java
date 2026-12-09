package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g72 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g72(Object obj, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.z = obj;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.z;
        switch (b) {
            case 0:
                g72 g72Var = new g72((o72) obj4, (ja3) obj3, (byte) 0);
                g72Var.x = (t3a) obj;
                g72Var.y = (wv0) obj2;
                return g72Var.x(woiVar);
            default:
                g72 g72Var2 = new g72((kie) obj4, (ja3) obj3, (byte) 1);
                g72Var2.x = (m7h) obj;
                g72Var2.y = (v2) obj2;
                return g72Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                wv0 wv0Var = (wv0) this.y;
                d26.N(obj);
                ze zeVarC = o72.c(t3aVar);
                if (zeVarC == null || zeVarC.a != wv0Var) {
                    return null;
                }
                return zeVarC;
            default:
                m7h m7hVar = (m7h) this.x;
                v2 v2Var = (v2) this.y;
                d26.N(obj);
                kie kieVar = (kie) this.z;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : v2Var) {
                    hw0 hw0Var = (hw0) obj2;
                    if (hw0Var.b || hw0Var.a == kieVar.b) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    arrayList2.add(((hw0) obj3).a);
                }
                return new iji(Boolean.valueOf(m7hVar.c), ayc.l0(m7hVar.d), ayc.k0(arrayList2));
        }
    }
}
