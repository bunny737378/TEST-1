package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class p5c extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w = 1;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ q6c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5c(q6c q6cVar, String str, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = q6cVar;
        this.y = str;
        this.A = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((p5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((p5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.A;
        q6c q6cVar = this.z;
        String str2 = this.y;
        switch (b) {
            case 0:
                p5c p5cVar = new p5c(q6cVar, str2, str, ja3Var);
                p5cVar.x = obj;
                return p5cVar;
            default:
                p5c p5cVar2 = new p5c(str2, q6cVar, str, ja3Var);
                p5cVar2.x = obj;
                return p5cVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Set linkedHashSet;
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.y;
        String str2 = this.A;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                qpb qpbVar = q6c.c0;
                LinkedHashMap linkedHashMap = new LinkedHashMap(q6c.c((String) t3aVar.c(qpbVar)));
                linkedHashMap.put(str, str2);
                t3aVar.f(qpbVar, ql2.R0(linkedHashMap.entrySet(), ";", null, null, new nwb((byte) 22), 30));
                break;
            default:
                d26.N(obj);
                qpb qpbVar2 = q6c.c;
                qpb qpbVar3 = new qpb(cg5.m(str, "_", q6c.a(t3aVar).name()));
                String str3 = (String) t3aVar.c(qpbVar3);
                if (str3 == null) {
                    str3 = (String) t3aVar.c(bv3.Q(str));
                }
                if (str3 != null) {
                    List listM1 = xcg.m1(str3, new String[]{","}, 6);
                    ArrayList arrayList = new ArrayList(rl2.t0(listM1, 10));
                    Iterator it = listM1.iterator();
                    while (it.hasNext()) {
                        arrayList.add(xcg.y1((String) it.next()).toString());
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (!xcg.X0((String) obj2)) {
                            arrayList2.add(obj2);
                        }
                    }
                    linkedHashSet = ql2.C1(arrayList2);
                } else {
                    linkedHashSet = new LinkedHashSet();
                }
                Set set = linkedHashSet;
                if (set.contains(str2)) {
                    set.remove(str2);
                } else {
                    set.add(str2);
                }
                t3aVar.f(qpbVar3, ql2.R0(set, ",", null, null, null, 62));
                break;
        }
        return woiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5c(String str, q6c q6cVar, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = str;
        this.z = q6cVar;
        this.A = str2;
    }
}
