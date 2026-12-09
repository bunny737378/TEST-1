package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kc6 extends ojg implements ut5 {
    public final /* synthetic */ de6 A;
    public final /* synthetic */ wh9 B;
    public final /* synthetic */ List C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ sc6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kc6(String str, sc6 sc6Var, de6 de6Var, wh9 wh9Var, List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = sc6Var;
        this.A = de6Var;
        this.B = wh9Var;
        this.C = list;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((kc6) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((kc6) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                kc6 kc6Var = new kc6(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                kc6Var.x = obj;
                return kc6Var;
            default:
                kc6 kc6Var2 = new kc6(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                kc6Var2.x = obj;
                return kc6Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        List list = this.C;
        int i = 3;
        wh9 wh9Var = this.B;
        de6 de6Var = this.A;
        String str = this.y;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str);
                try {
                    jjdVarF0.A(1, hi2.i(de6Var));
                    jjdVarF0.A(2, hi2.j(wh9Var));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        jjdVarF0.A(i, (String) it.next());
                        i++;
                    }
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0(str);
                try {
                    jjdVarF1.A(1, hi2.i(de6Var));
                    jjdVarF1.A(2, hi2.j(wh9Var));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        jjdVarF1.A(i, (String) it2.next());
                        i++;
                    }
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
