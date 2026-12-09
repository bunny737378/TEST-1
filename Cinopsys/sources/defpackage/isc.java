package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class isc implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ msc t;

    public /* synthetic */ isc(msc mscVar, byte b) {
        this.q = b;
        this.t = mscVar;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        csc cscVar;
        a3b a3bVar;
        ArrayList arrayList;
        Object value2;
        csc cscVar2;
        a3b a3bVar2;
        ArrayList arrayList2;
        Object value3;
        csc cscVar3;
        a3b a3bVar3;
        ArrayList arrayList3;
        Object value4;
        csc cscVar4;
        a3b a3bVar4;
        ArrayList arrayList4;
        byte b = this.q;
        woi woiVar = woi.a;
        msc mscVar = this.t;
        switch (b) {
            case 0:
                List list = (List) obj;
                n5g n5gVar = mscVar.k;
                do {
                    value = n5gVar.getValue();
                    cscVar = (csc) value;
                    a3bVar = cscVar.g;
                    HashSet hashSet = new HashSet();
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (hashSet.add(((nrc) obj2).j())) {
                            arrayList.add(obj2);
                        }
                    }
                } while (!n5gVar.i(value, csc.a(cscVar, null, null, null, null, null, a3b.a(a3bVar, ayc.k0(arrayList), false, false, false, null, null, 52), null, null, false, null, null, null, null, null, false, null, false, null, 1048511)));
                mscVar.n();
                break;
            case 1:
                List list2 = (List) obj;
                n5g n5gVar2 = mscVar.k;
                do {
                    value2 = n5gVar2.getValue();
                    cscVar2 = (csc) value2;
                    a3bVar2 = cscVar2.d;
                    HashSet hashSet2 = new HashSet();
                    arrayList2 = new ArrayList();
                    for (Object obj3 : list2) {
                        if (hashSet2.add(((orc) obj3).j())) {
                            arrayList2.add(obj3);
                        }
                    }
                } while (!n5gVar2.i(value2, csc.a(cscVar2, null, null, a3b.a(a3bVar2, ayc.k0(arrayList2), false, false, false, null, null, 52), null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048567)));
                mscVar.n();
                break;
            case 2:
                List list3 = (List) obj;
                n5g n5gVar3 = mscVar.k;
                do {
                    value3 = n5gVar3.getValue();
                    cscVar3 = (csc) value3;
                    a3bVar3 = cscVar3.f;
                    HashSet hashSet3 = new HashSet();
                    arrayList3 = new ArrayList();
                    for (Object obj4 : list3) {
                        if (hashSet3.add(((prc) obj4).j())) {
                            arrayList3.add(obj4);
                        }
                    }
                } while (!n5gVar3.i(value3, csc.a(cscVar3, null, null, null, null, a3b.a(a3bVar3, ayc.k0(arrayList3), false, false, false, null, null, 52), null, null, null, false, null, null, null, null, null, false, null, false, null, 1048543)));
                mscVar.n();
                break;
            default:
                List list4 = (List) obj;
                n5g n5gVar4 = mscVar.k;
                do {
                    value4 = n5gVar4.getValue();
                    cscVar4 = (csc) value4;
                    a3bVar4 = cscVar4.e;
                    HashSet hashSet4 = new HashSet();
                    arrayList4 = new ArrayList();
                    for (Object obj5 : list4) {
                        if (hashSet4.add(((qrc) obj5).j())) {
                            arrayList4.add(obj5);
                        }
                    }
                } while (!n5gVar4.i(value4, csc.a(cscVar4, null, null, null, a3b.a(a3bVar4, ayc.k0(arrayList4), false, false, false, null, null, 52), null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048559)));
                mscVar.n();
                break;
        }
        return woiVar;
    }
}
