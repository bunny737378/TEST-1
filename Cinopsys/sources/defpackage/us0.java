package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class us0 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ List B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ us0(String str, String str2, String str3, List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = str2;
        this.A = str3;
        this.B = list;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((us0) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((us0) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                us0 us0Var = new us0(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                us0Var.x = obj;
                return us0Var;
            default:
                us0 us0Var2 = new us0(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                us0Var2.x = obj;
                return us0Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        List list = this.B;
        String str = this.A;
        String str2 = this.z;
        String str3 = this.y;
        int i = 3;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str3);
                try {
                    jjdVarF0.A(1, str2);
                    jjdVarF0.A(2, str);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jjdVarF0.e(i, ((Number) it.next()).intValue());
                        i++;
                    }
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0(str3);
                try {
                    jjdVarF1.A(1, str2);
                    jjdVarF1.A(2, str);
                    Iterator it2 = list.iterator();
                    int i2 = 3;
                    while (it2.hasNext()) {
                        jjdVarF1.e(i2, ((Number) it2.next()).intValue());
                        i2++;
                    }
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList.add(new ns0((int) jjdVarF1.getLong(0), (int) jjdVarF1.getLong(2), jjdVarF1.L(1), jjdVarF1.L(3), jjdVarF1.L(4)));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
