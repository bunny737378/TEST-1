package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a54 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ o54 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a54(o54 o54Var, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = o54Var;
        this.A = i;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((a54) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                a54 a54Var = new a54(this.z, this.A, ja3Var, (byte) 0);
                a54Var.y = obj;
                return a54Var;
            case 1:
                a54 a54Var2 = new a54(this.z, this.A, ja3Var, (byte) 1);
                a54Var2.y = obj;
                return a54Var2;
            case 2:
                a54 a54Var3 = new a54(this.z, this.A, ja3Var, (byte) 2);
                a54Var3.y = obj;
                return a54Var3;
            default:
                a54 a54Var4 = new a54(this.z, this.A, ja3Var, (byte) 3);
                a54Var4.y = obj;
                return a54Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object value;
        Object value2;
        Object objT;
        Object acdVar2;
        Object value3;
        Object value4;
        Object objT2;
        Object acdVar3;
        Object value5;
        Object value6;
        Object objT3;
        Object acdVar4;
        Object value7;
        Object value8;
        Object objT4;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        o54 o54Var = this.z;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        y9h y9hVar = ((x44) o54Var.o.getValue()).b().a;
                        boolean zBooleanValue = ((Boolean) o54Var.g.c.q.getValue()).booleanValue();
                        int i = this.A;
                        w44 w44Var = o54Var.c;
                        this.y = null;
                        this.x = true;
                        objT = i53.T(w44Var.j, new s44(w44Var, y9hVar, i, "cast", zBooleanValue ? 1 : 0, (String) null, (ja3) null), this);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT = obj;
                    }
                    acdVar = (List) objT;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    List list = (List) acdVar;
                    n5g n5gVar = o54Var.o;
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, x44.a((x44) value2, false, null, null, null, null, null, null, null, null, null, null, ayc.k0(list), false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67102719)));
                }
                if (dcd.a(acdVar) == null) {
                    return woiVar;
                }
                n5g n5gVar2 = o54Var.o;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, x44.a((x44) value, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67104767)));
                return woiVar;
            case 1:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        y9h y9hVar2 = ((x44) o54Var.o.getValue()).b().a;
                        boolean zBooleanValue2 = ((Boolean) o54Var.g.c.q.getValue()).booleanValue();
                        int i2 = this.A;
                        w44 w44Var2 = o54Var.c;
                        this.y = null;
                        this.x = true;
                        objT2 = i53.T(w44Var2.j, new s44(w44Var2, y9hVar2, i2, "cast", zBooleanValue2 ? 1 : 0, (String) null, (ja3) null), this);
                        if (objT2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT2 = obj;
                    }
                    acdVar2 = (List) objT2;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                if (!(acdVar2 instanceof acd)) {
                    List list2 = (List) acdVar2;
                    n5g n5gVar3 = o54Var.o;
                    do {
                        value4 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value4, x44.a((x44) value4, false, null, null, null, null, null, null, null, null, null, null, null, false, null, ayc.k0(list2), false, null, null, false, null, null, false, false, 0, false, null, 67059711)));
                }
                if (dcd.a(acdVar2) == null) {
                    return woiVar;
                }
                n5g n5gVar4 = o54Var.o;
                do {
                    value3 = n5gVar4.getValue();
                } while (!n5gVar4.i(value3, x44.a((x44) value3, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67076095)));
                return woiVar;
            case 2:
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        y9h y9hVar3 = ((x44) o54Var.o.getValue()).b().a;
                        boolean zBooleanValue3 = ((Boolean) o54Var.g.c.q.getValue()).booleanValue();
                        int i3 = this.A;
                        w44 w44Var3 = o54Var.c;
                        this.y = null;
                        this.x = true;
                        objT3 = i53.T(w44Var3.j, new s44(w44Var3, y9hVar3, i3, "crew", zBooleanValue3 ? 1 : 0, "Director", (ja3) null), this);
                        if (objT3 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT3 = obj;
                    }
                    acdVar3 = (List) objT3;
                    break;
                } catch (Throwable th3) {
                    acdVar3 = new acd(th3);
                }
                if (!(acdVar3 instanceof acd)) {
                    List list3 = (List) acdVar3;
                    n5g n5gVar5 = o54Var.o;
                    do {
                        value6 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value6, x44.a((x44) value6, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, ayc.k0(list3), false, null, null, false, false, 0, false, null, 66715647)));
                }
                if (dcd.a(acdVar3) == null) {
                    return woiVar;
                }
                n5g n5gVar6 = o54Var.o;
                do {
                    value5 = n5gVar6.getValue();
                } while (!n5gVar6.i(value5, x44.a((x44) value5, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 66846719)));
                return woiVar;
            default:
                boolean z4 = this.x;
                try {
                    if (!z4) {
                        d26.N(obj);
                        y9h y9hVar4 = ((x44) o54Var.o.getValue()).b().a;
                        boolean zBooleanValue4 = ((Boolean) o54Var.g.c.q.getValue()).booleanValue();
                        int i4 = this.A;
                        w44 w44Var4 = o54Var.c;
                        this.y = null;
                        this.x = true;
                        objT4 = i53.T(w44Var4.j, new k44(w44Var4, y9hVar4, i4, zBooleanValue4 ? 1 : 0, (ja3) null), this);
                        if (objT4 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT4 = obj;
                    }
                    acdVar4 = (List) objT4;
                    break;
                } catch (Throwable th4) {
                    acdVar4 = new acd(th4);
                }
                if (!(acdVar4 instanceof acd)) {
                    List list4 = (List) acdVar4;
                    n5g n5gVar7 = o54Var.o;
                    do {
                        value8 = n5gVar7.getValue();
                    } while (!n5gVar7.i(value8, x44.a((x44) value8, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, ayc.k0(list4), false, false, 0, false, null, 63963135)));
                }
                if (dcd.a(acdVar4) == null) {
                    return woiVar;
                }
                n5g n5gVar8 = o54Var.o;
                do {
                    value7 = n5gVar8.getValue();
                } while (!n5gVar8.i(value7, x44.a((x44) value7, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 65011711)));
                return woiVar;
        }
    }
}
