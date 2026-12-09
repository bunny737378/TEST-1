package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n1j extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n1j(String str, List list, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = list;
        this.A = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((n1j) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                n1j n1jVar = new n1j(this.y, this.z, this.A, ja3Var, (byte) 0);
                n1jVar.x = obj;
                return n1jVar;
            default:
                n1j n1jVar2 = new n1j(this.y, this.z, this.A, ja3Var, (byte) 1);
                n1jVar2.x = obj;
                return n1jVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        int i = this.A;
        String str = this.y;
        List list = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str);
                try {
                    Iterator it = list.iterator();
                    int i2 = 1;
                    while (it.hasNext()) {
                        jjdVarF0.A(i2, (String) it.next());
                        i2++;
                    }
                    int i3 = i + 1;
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        jjdVarF0.A(i3, (String) it2.next());
                        i3++;
                    }
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0(str);
                try {
                    Iterator it3 = list.iterator();
                    int i4 = 1;
                    while (it3.hasNext()) {
                        jjdVarF1.A(i4, (String) it3.next());
                        i4++;
                    }
                    int i5 = i + 1;
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        jjdVarF1.A(i5, (String) it4.next());
                        i5++;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList2.add(jjdVarF1.L(0));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
