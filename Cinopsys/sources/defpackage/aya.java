package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class aya extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;
    public /* synthetic */ List y;
    public /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aya(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 4;
        List list = (List) obj;
        List list2 = (List) obj2;
        List list3 = (List) obj3;
        ja3 ja3Var = (ja3) obj4;
        switch (b) {
            case 0:
                aya ayaVar = new aya(b2, ja3Var, (byte) 0);
                ayaVar.x = list;
                ayaVar.y = list2;
                ayaVar.z = list3;
                return ayaVar.x(woiVar);
            case 1:
                aya ayaVar2 = new aya(b2, ja3Var, (byte) 1);
                ayaVar2.x = list;
                ayaVar2.y = list2;
                ayaVar2.z = list3;
                return ayaVar2.x(woiVar);
            case 2:
                aya ayaVar3 = new aya(b2, ja3Var, (byte) 2);
                ayaVar3.x = list;
                ayaVar3.y = list2;
                ayaVar3.z = list3;
                return ayaVar3.x(woiVar);
            case 3:
                aya ayaVar4 = new aya(b2, ja3Var, (byte) 3);
                ayaVar4.x = list;
                ayaVar4.y = list2;
                ayaVar4.z = list3;
                return ayaVar4.x(woiVar);
            default:
                aya ayaVar5 = new aya(b2, ja3Var, b2);
                ayaVar5.x = list;
                ayaVar5.y = list2;
                ayaVar5.z = list3;
                return ayaVar5.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                List list = this.x;
                List list2 = this.y;
                List list3 = this.z;
                d26.N(obj);
                return new iji(new Integer(list.size()), new Integer(list2.size()), new Integer(list3.size()));
            case 1:
                List list4 = this.x;
                List list5 = this.y;
                List list6 = this.z;
                d26.N(obj);
                return new iji(list4, list5, list6);
            case 2:
                List list7 = this.x;
                List list8 = this.y;
                List list9 = this.z;
                d26.N(obj);
                LinkedHashSet linkedHashSetN0 = cce.n0(ql2.D1(list8), ql2.D1(list9));
                if (linkedHashSetN0.isEmpty()) {
                    return list7;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list7) {
                    if (!linkedHashSetN0.contains(((cze) obj2).b)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            case 3:
                List list10 = this.x;
                List list11 = this.y;
                List list12 = this.z;
                d26.N(obj);
                LinkedHashSet linkedHashSetN1 = cce.n0(ql2.D1(list11), ql2.D1(list12));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list10) {
                    if (!linkedHashSetN1.contains((String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                return ql2.D1(arrayList2);
            default:
                List list13 = this.x;
                List list14 = this.y;
                List list15 = this.z;
                d26.N(obj);
                return new k3b(list13, ql2.f1(list14, list15));
        }
    }
}
