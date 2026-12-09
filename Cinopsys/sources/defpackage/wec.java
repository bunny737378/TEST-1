package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wec extends ojg implements ut5 {
    public final /* synthetic */ q8e A;
    public final /* synthetic */ yec B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wec(List list, q8e q8eVar, yec yecVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = list;
        this.A = q8eVar;
        this.B = yecVar;
        this.C = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((wec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                wec wecVar = new wec(this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                wecVar.y = obj;
                return wecVar;
            case 1:
                wec wecVar2 = new wec(this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                wecVar2.y = obj;
                return wecVar2;
            default:
                wec wecVar3 = new wec((ArrayList) this.z, this.A, this.B, this.C, ja3Var, (byte) 2);
                wecVar3.y = obj;
                return wecVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objT;
        Object objT2;
        Object objT3;
        byte b = this.w;
        List list = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                hc3 hc3Var = (hc3) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(i53.c(hc3Var, null, new wu2(this.A, (k1f) it.next(), this.B, this.C, null), 3));
                    }
                    this.y = null;
                    this.x = true;
                    objT = jn4.t(arrayList, this);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT = obj;
                }
                return jk8.b0(ql2.I0((Iterable) objT));
            case 1:
                hc3 hc3Var2 = (hc3) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(i53.c(hc3Var2, null, new uec(this.A, (l1f) it2.next(), this.B, this.C, null, (byte) 1), 3));
                    }
                    this.y = null;
                    this.x = true;
                    objT2 = jn4.t(arrayList2, this);
                    if (objT2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT2 = obj;
                }
                return jk8.b0(ql2.I0((Iterable) objT2));
            default:
                hc3 hc3Var3 = (hc3) this.y;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    ArrayList arrayList3 = (ArrayList) list;
                    ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        arrayList4.add(i53.c(hc3Var3, null, new uec(this.A, (ev1) obj2, this.B, this.C, null, (byte) 0), 3));
                    }
                    this.y = null;
                    this.x = true;
                    objT3 = jn4.t(arrayList4, this);
                    if (objT3 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT3 = obj;
                }
                return ql2.I0((Iterable) objT3);
        }
    }
}
