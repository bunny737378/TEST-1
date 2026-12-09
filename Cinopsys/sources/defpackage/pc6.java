package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pc6 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ List B;
    public final /* synthetic */ byte w;
    public jjd x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pc6(String str, List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = str;
        this.B = list;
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((pc6) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        List list = this.B;
        String str = this.A;
        switch (b) {
            case 0:
                pc6 pc6Var = new pc6(str, list, ja3Var, (byte) 0);
                pc6Var.z = obj;
                return pc6Var;
            case 1:
                pc6 pc6Var2 = new pc6(str, list, ja3Var, (byte) 1);
                pc6Var2.z = obj;
                return pc6Var2;
            case 2:
                pc6 pc6Var3 = new pc6(str, list, ja3Var, (byte) 2);
                pc6Var3.z = obj;
                return pc6Var3;
            case 3:
                pc6 pc6Var4 = new pc6(str, list, ja3Var, (byte) 3);
                pc6Var4.z = obj;
                return pc6Var4;
            default:
                pc6 pc6Var5 = new pc6(str, list, ja3Var, (byte) 4);
                pc6Var5.z = obj;
                return pc6Var5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        Throwable th2;
        jjd jjdVar2;
        Throwable th3;
        jjd jjdVar3;
        Throwable th4;
        jjd jjdVar4;
        Throwable th5;
        jjd jjdVar5;
        byte b = this.w;
        List list = this.B;
        String str = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0(str);
                    try {
                        Iterator it = list.iterator();
                        int i = 1;
                        while (it.hasNext()) {
                            jjdVarF0.A(i, (String) it.next());
                            i++;
                        }
                        jjdVarF0.Z();
                        this.z = null;
                        this.x = jjdVarF0;
                        this.y = true;
                        Integer numQ = e9e.q(bjdVar);
                        if (numQ == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ;
                        jjdVar = jjdVarF0;
                    } catch (Throwable th6) {
                        th = th6;
                        jjdVar = jjdVarF0;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th7) {
                        th = th7;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) obj).intValue());
            case 1:
                bjd bjdVar2 = (bjd) this.z;
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    jjd jjdVarF1 = bjdVar2.f0(str);
                    try {
                        Iterator it2 = list.iterator();
                        int i2 = 1;
                        while (it2.hasNext()) {
                            jjdVarF1.A(i2, (String) it2.next());
                            i2++;
                        }
                        jjdVarF1.Z();
                        this.z = null;
                        this.x = jjdVarF1;
                        this.y = true;
                        Integer numQ2 = e9e.q(bjdVar2);
                        if (numQ2 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ2;
                        jjdVar2 = jjdVarF1;
                    } catch (Throwable th8) {
                        th2 = th8;
                        jjdVar2 = jjdVarF1;
                        jjdVar2.close();
                        throw th2;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar2 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th9) {
                        th2 = th9;
                        jjdVar2.close();
                        throw th2;
                    }
                }
                return lra.l(jjdVar2, ((Number) obj).intValue());
            case 2:
                bjd bjdVar3 = (bjd) this.z;
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    jjd jjdVarF2 = bjdVar3.f0(str);
                    try {
                        Iterator it3 = list.iterator();
                        int i3 = 1;
                        while (it3.hasNext()) {
                            jjdVarF2.A(i3, (String) it3.next());
                            i3++;
                        }
                        jjdVarF2.Z();
                        this.z = null;
                        this.x = jjdVarF2;
                        this.y = true;
                        Integer numQ3 = e9e.q(bjdVar3);
                        if (numQ3 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ3;
                        jjdVar3 = jjdVarF2;
                    } catch (Throwable th10) {
                        th3 = th10;
                        jjdVar3 = jjdVarF2;
                        jjdVar3.close();
                        throw th3;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar3 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th11) {
                        th3 = th11;
                        jjdVar3.close();
                        throw th3;
                    }
                }
                return lra.l(jjdVar3, ((Number) obj).intValue());
            case 3:
                bjd bjdVar4 = (bjd) this.z;
                boolean z4 = this.y;
                if (!z4) {
                    d26.N(obj);
                    jjd jjdVarF3 = bjdVar4.f0(str);
                    try {
                        Iterator it4 = list.iterator();
                        int i4 = 1;
                        while (it4.hasNext()) {
                            jjdVarF3.A(i4, (String) it4.next());
                            i4++;
                        }
                        jjdVarF3.Z();
                        this.z = null;
                        this.x = jjdVarF3;
                        this.y = true;
                        Integer numQ4 = e9e.q(bjdVar4);
                        if (numQ4 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ4;
                        jjdVar4 = jjdVarF3;
                    } catch (Throwable th12) {
                        th4 = th12;
                        jjdVar4 = jjdVarF3;
                        jjdVar4.close();
                        throw th4;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar4 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th13) {
                        th4 = th13;
                        jjdVar4.close();
                        throw th4;
                    }
                }
                return lra.l(jjdVar4, ((Number) obj).intValue());
            default:
                bjd bjdVar5 = (bjd) this.z;
                boolean z5 = this.y;
                if (!z5) {
                    d26.N(obj);
                    jjd jjdVarF4 = bjdVar5.f0(str);
                    try {
                        Iterator it5 = list.iterator();
                        int i5 = 1;
                        while (it5.hasNext()) {
                            jjdVarF4.A(i5, (String) it5.next());
                            i5++;
                        }
                        jjdVarF4.Z();
                        this.z = null;
                        this.x = jjdVarF4;
                        this.y = true;
                        Integer numQ5 = e9e.q(bjdVar5);
                        if (numQ5 == jc3Var) {
                            return jc3Var;
                        }
                        obj = numQ5;
                        jjdVar5 = jjdVarF4;
                    } catch (Throwable th14) {
                        th5 = th14;
                        jjdVar5 = jjdVarF4;
                        jjdVar5.close();
                        throw th5;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar5 = this.x;
                    try {
                        d26.N(obj);
                    } catch (Throwable th15) {
                        th5 = th15;
                        jjdVar5.close();
                        throw th5;
                    }
                }
                return lra.l(jjdVar5, ((Number) obj).intValue());
        }
    }
}
