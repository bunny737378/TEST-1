package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lk2 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ ok2 B;
    public final /* synthetic */ wh9 C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk2(String str, List list, int i, ok2 ok2Var, wh9 wh9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = list;
        this.A = i;
        this.B = ok2Var;
        this.C = wh9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((lk2) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((lk2) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                lk2 lk2Var = new lk2(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                lk2Var.x = obj;
                return lk2Var;
            default:
                lk2 lk2Var2 = new lk2(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                lk2Var2.x = obj;
                return lk2Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        wh9 wh9Var = this.C;
        int i = this.A;
        List list = this.z;
        String str = this.y;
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
                    jjdVarF0.A(i + 1, wh9Var.name());
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0(str);
                try {
                    Iterator it2 = list.iterator();
                    int i3 = 1;
                    while (it2.hasNext()) {
                        jjdVarF1.A(i3, (String) it2.next());
                        i3++;
                    }
                    jjdVarF1.A(i + 1, wh9Var.name());
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
