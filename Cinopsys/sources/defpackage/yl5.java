package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class yl5 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl5(String str, ArrayList arrayList, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = arrayList;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((yl5) v(ja3Var, bjdVar)).x(woiVar);
                break;
            case 1:
                ((yl5) v(ja3Var, bjdVar)).x(woiVar);
                break;
            case 2:
                ((yl5) v(ja3Var, bjdVar)).x(woiVar);
                break;
            default:
                ((yl5) v(ja3Var, bjdVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ArrayList arrayList = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                yl5 yl5Var = new yl5(str, arrayList, ja3Var, (byte) 0);
                yl5Var.x = obj;
                return yl5Var;
            case 1:
                yl5 yl5Var2 = new yl5(str, arrayList, ja3Var, (byte) 1);
                yl5Var2.x = obj;
                return yl5Var2;
            case 2:
                yl5 yl5Var3 = new yl5(str, arrayList, ja3Var, (byte) 2);
                yl5Var3.x = obj;
                return yl5Var3;
            default:
                yl5 yl5Var4 = new yl5(str, arrayList, ja3Var, (byte) 3);
                yl5Var4.x = obj;
                return yl5Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 0;
        ArrayList arrayList = this.z;
        String str = this.y;
        int i2 = 1;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str);
                try {
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        jjdVarF0.A(i2, (String) obj2);
                        i2++;
                    }
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0(str);
                try {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        jjdVarF1.A(i2, (String) obj3);
                        i2++;
                    }
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0(str);
                try {
                    int size3 = arrayList.size();
                    while (i < size3) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        jjdVarF2.A(i2, (String) obj4);
                        i2++;
                    }
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            default:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0(str);
                try {
                    int size4 = arrayList.size();
                    while (i < size4) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        jjdVarF3.A(i2, (String) obj5);
                        i2++;
                    }
                    jjdVarF3.Z();
                    return woiVar;
                } finally {
                    jjdVarF3.close();
                }
        }
    }
}
