package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ci5 extends ojg implements vt5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ci5(ja3 ja3Var, qt5 qt5Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.B = qt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.B;
        switch (b) {
            case 0:
                ci5 ci5Var = new ci5(obj4, (ja3) obj3, (byte) 0);
                ci5Var.z = (sg5) obj;
                ci5Var.A = obj2;
                return ci5Var.x(woiVar);
            case 1:
                ci5 ci5Var2 = new ci5((ja3) obj3, (qt5) obj4, (byte) 1);
                ci5Var2.z = (sg5) obj;
                ci5Var2.A = (Object[]) obj2;
                return ci5Var2.x(woiVar);
            case 2:
                ci5 ci5Var3 = new ci5((ja3) obj3, (qt5) obj4, (byte) 2);
                ci5Var3.z = (sg5) obj;
                ci5Var3.A = (Object[]) obj2;
                return ci5Var3.x(woiVar);
            case 3:
                ci5 ci5Var4 = new ci5((ja3) obj3, (qt5) obj4, (byte) 3);
                ci5Var4.z = (sg5) obj;
                ci5Var4.A = (Object[]) obj2;
                return ci5Var4.x(woiVar);
            case 4:
                ci5 ci5Var5 = new ci5(obj4, (ja3) obj3, (byte) 4);
                ci5Var5.z = (sg5) obj;
                ci5Var5.A = (Object[]) obj2;
                return ci5Var5.x(woiVar);
            default:
                ci5 ci5Var6 = new ci5(obj4, (ja3) obj3, (byte) 5);
                ci5Var6.z = (t8e) obj;
                ci5Var6.A = (ip6) obj2;
                return ci5Var6.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objP;
        Object objN;
        Object objQ;
        Object objO;
        Object objG;
        Object objA;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                sg5 sg5Var = (sg5) this.z;
                Object obj3 = this.A;
                byte b2 = this.y;
                if (b2 == 0) {
                    d26.N(obj);
                    this.z = null;
                    this.A = null;
                    this.x = sg5Var;
                    this.y = (byte) 1;
                    objP = ((ut5) obj2).p(obj3, this);
                    if (objP != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sg5Var = (sg5) this.x;
                d26.N(obj);
                objP = obj;
                this.z = null;
                this.A = null;
                this.x = null;
                this.y = (byte) 2;
                if (sg5Var.m(objP, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            case 1:
                sg5 sg5Var2 = (sg5) this.z;
                Object[] objArr = (Object[]) this.A;
                byte b3 = this.y;
                if (b3 == 0) {
                    d26.N(obj);
                    Object obj4 = objArr[0];
                    Object obj5 = objArr[1];
                    Object obj6 = objArr[2];
                    this.z = null;
                    this.A = null;
                    this.x = sg5Var2;
                    this.y = (byte) 1;
                    objN = ((wt5) obj2).n(obj4, obj5, obj6, this);
                    if (objN != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sg5Var2 = (sg5) this.x;
                d26.N(obj);
                objN = obj;
                this.z = null;
                this.A = null;
                this.x = null;
                this.y = (byte) 2;
                if (sg5Var2.m(objN, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            case 2:
                sg5 sg5Var3 = (sg5) this.z;
                Object[] objArr2 = (Object[]) this.A;
                byte b4 = this.y;
                if (b4 == 0) {
                    d26.N(obj);
                    xt5 xt5Var = (xt5) obj2;
                    Object obj7 = objArr2[0];
                    Object obj8 = objArr2[1];
                    Object obj9 = objArr2[2];
                    Object obj10 = objArr2[3];
                    this.z = null;
                    this.A = null;
                    this.x = sg5Var3;
                    this.y = (byte) 1;
                    objQ = xt5Var.q(obj7, obj8, obj9, obj10, this);
                    if (objQ != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sg5Var3 = (sg5) this.x;
                d26.N(obj);
                objQ = obj;
                this.z = null;
                this.A = null;
                this.x = null;
                this.y = (byte) 2;
                if (sg5Var3.m(objQ, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            case 3:
                sg5 sg5Var4 = (sg5) this.z;
                Object[] objArr3 = (Object[]) this.A;
                byte b5 = this.y;
                if (b5 == 0) {
                    d26.N(obj);
                    yt5 yt5Var = (yt5) obj2;
                    Object obj11 = objArr3[0];
                    Object obj12 = objArr3[1];
                    Object obj13 = objArr3[2];
                    Object obj14 = objArr3[3];
                    Object obj15 = objArr3[4];
                    this.z = null;
                    this.A = null;
                    this.x = sg5Var4;
                    this.y = (byte) 1;
                    objO = yt5Var.o(obj11, obj12, obj13, obj14, obj15, this);
                    if (objO != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sg5Var4 = (sg5) this.x;
                d26.N(obj);
                objO = obj;
                this.z = null;
                this.A = null;
                this.x = null;
                this.y = (byte) 2;
                if (sg5Var4.m(objO, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            case 4:
                sg5 sg5Var5 = (sg5) this.z;
                Object[] objArr4 = (Object[]) this.A;
                byte b6 = this.y;
                if (b6 == 0) {
                    d26.N(obj);
                    Object obj16 = objArr4[0];
                    Object obj17 = objArr4[1];
                    this.z = null;
                    this.A = null;
                    this.x = sg5Var5;
                    this.y = (byte) 1;
                    objG = ((vt5) obj2).g(obj16, obj17, this);
                    if (objG != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sg5Var5 = (sg5) this.x;
                d26.N(obj);
                objG = obj;
                this.z = null;
                this.A = null;
                this.x = null;
                this.y = (byte) 2;
                if (sg5Var5.m(objG, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                t8e t8eVar = (t8e) this.z;
                ip6 ip6Var = (ip6) this.A;
                byte b7 = this.y;
                if (b7 == 0) {
                    d26.N(obj);
                    this.z = null;
                    this.A = null;
                    this.y = (byte) 1;
                    objA = t8eVar.q.a(ip6Var, this);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (b7 != 1) {
                        if (b7 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ln6 ln6Var = (ln6) this.x;
                        d26.N(obj);
                        return ln6Var;
                    }
                    d26.N(obj);
                    objA = obj;
                }
                ln6 ln6Var2 = (ln6) objA;
                up6 up6VarD = ln6Var2.d();
                this.z = null;
                this.A = null;
                this.x = ln6Var2;
                this.y = (byte) 2;
                return gn6.b((List) obj2, up6VarD, this) != jc3Var ? ln6Var2 : jc3Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ci5(Object obj, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.B = obj;
    }
}
