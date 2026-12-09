package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dga extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;
    public /* synthetic */ v30 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dga(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 3;
        List list = (List) obj;
        v30 v30Var = (v30) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                dga dgaVar = new dga(i, ja3Var, (byte) 0);
                dgaVar.x = list;
                dgaVar.y = v30Var;
                return dgaVar.x(woiVar);
            default:
                dga dgaVar2 = new dga(i, ja3Var, (byte) 1);
                dgaVar2.x = list;
                dgaVar2.y = v30Var;
                return dgaVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        v30 v30Var = v30.v;
        switch (b) {
            case 0:
                List list = this.x;
                v30 v30Var2 = this.y;
                d26.N(obj);
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(uh7.d0((rfa) it.next(), v30Var2 == v30Var));
                }
                return ayc.h0(arrayList);
            default:
                List list2 = this.x;
                v30 v30Var3 = this.y;
                d26.N(obj);
                List listQ1 = ql2.q1(list2, 10);
                ArrayList arrayList2 = new ArrayList(rl2.t0(listQ1, 10));
                Iterator it2 = listQ1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(uh7.d0((rfa) it2.next(), v30Var3 == v30Var));
                }
                return ayc.h0(arrayList2);
        }
    }
}
