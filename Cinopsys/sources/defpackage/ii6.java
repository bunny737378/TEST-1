package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ii6 extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ ki6 B;
    public final /* synthetic */ zi8 C;
    public final /* synthetic */ String D;
    public final /* synthetic */ byte w;
    public az3 x;
    public List y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii6(ki6 ki6Var, zi8 zi8Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = ki6Var;
        this.C = zi8Var;
        this.D = str;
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
        }
        return ((ii6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ii6 ii6Var = new ii6(this.B, this.C, this.D, ja3Var, (byte) 0);
                ii6Var.A = obj;
                return ii6Var;
            default:
                ii6 ii6Var2 = new ii6(this.B, this.C, this.D, ja3Var, (byte) 1);
                ii6Var2.A = obj;
                return ii6Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        az3 az3VarC;
        Object objC;
        Object obj2;
        List list;
        az3 az3VarC2;
        Object objC2;
        Object obj3;
        List list2;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                hc3 hc3Var = (hc3) this.A;
                byte b2 = this.z;
                ja3 ja3Var = null;
                if (b2 != 0) {
                    if (b2 == 1) {
                        az3VarC = this.x;
                        d26.N(obj);
                        objC = obj;
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list = this.y;
                        d26.N(obj);
                        obj2 = obj;
                    }
                    ArrayList arrayListA = ki6.a(list, ql2.A1((Collection) obj2), new sp5((byte) 13), new sp5((byte) 14));
                    return new z2b(arrayListA, new b3b(1, arrayListA.size(), 1, arrayListA.size()));
                }
                d26.N(obj);
                ki6 ki6Var = this.B;
                zi8 zi8Var = this.C;
                String str = this.D;
                az3 az3VarC3 = i53.c(hc3Var, null, new hi6(ki6Var, zi8Var, str, ja3Var, (byte) 1), 3);
                az3VarC = i53.c(hc3Var, null, new hi6(ki6Var, zi8Var, str, ja3Var, (byte) 0), 3);
                this.A = null;
                this.x = az3VarC;
                this.z = (byte) 1;
                objC = az3VarC3.C(this);
                if (objC != jc3Var) {
                }
                return jc3Var;
                List list3 = (List) objC;
                this.A = null;
                this.x = null;
                this.y = list3;
                this.z = (byte) 2;
                Object objT = az3VarC.T(this);
                if (objT != jc3Var) {
                    obj2 = objT;
                    list = list3;
                    ArrayList arrayListA2 = ki6.a(list, ql2.A1((Collection) obj2), new sp5((byte) 13), new sp5((byte) 14));
                    return new z2b(arrayListA2, new b3b(1, arrayListA2.size(), 1, arrayListA2.size()));
                }
                return jc3Var;
            default:
                hc3 hc3Var2 = (hc3) this.A;
                byte b3 = this.z;
                ki6 ki6Var2 = this.B;
                ja3 ja3Var2 = null;
                if (b3 == 0) {
                    d26.N(obj);
                    zi8 zi8Var2 = this.C;
                    String str2 = this.D;
                    az3 az3VarC4 = i53.c(hc3Var2, null, new hi6(ki6Var2, zi8Var2, str2, ja3Var2, (byte) 3), 3);
                    az3VarC2 = i53.c(hc3Var2, null, new hi6(ki6Var2, zi8Var2, str2, ja3Var2, (byte) 2), 3);
                    this.A = null;
                    this.x = az3VarC2;
                    this.z = (byte) 1;
                    objC2 = az3VarC4.C(this);
                    if (objC2 != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 == 1) {
                    az3VarC2 = this.x;
                    d26.N(obj);
                    objC2 = obj;
                } else {
                    if (b3 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    list2 = this.y;
                    d26.N(obj);
                    obj3 = obj;
                }
                ArrayList arrayListA1 = ql2.A1((Collection) obj3);
                sp5 sp5Var = new sp5((byte) 15);
                sp5 sp5Var2 = new sp5((byte) 16);
                ki6Var2.getClass();
                ArrayList arrayListA3 = ki6.a(list2, arrayListA1, sp5Var, sp5Var2);
                return new z2b(arrayListA3, new b3b(1, arrayListA3.size(), 1, arrayListA3.size()));
                List list4 = (List) objC2;
                this.A = null;
                this.x = null;
                this.y = list4;
                this.z = (byte) 2;
                Object objT2 = az3VarC2.T(this);
                if (objT2 != jc3Var) {
                    obj3 = objT2;
                    list2 = list4;
                    ArrayList arrayListA4 = ql2.A1((Collection) obj3);
                    sp5 sp5Var3 = new sp5((byte) 15);
                    sp5 sp5Var4 = new sp5((byte) 16);
                    ki6Var2.getClass();
                    ArrayList arrayListA5 = ki6.a(list2, arrayListA4, sp5Var3, sp5Var4);
                    return new z2b(arrayListA5, new b3b(1, arrayListA5.size(), 1, arrayListA5.size()));
                }
                return jc3Var;
        }
    }
}
