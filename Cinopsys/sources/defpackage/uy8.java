package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uy8 extends ojg implements vt5 {
    public /* synthetic */ ip6 A;
    public final /* synthetic */ gt5 B;
    public final /* synthetic */ byte w;
    public ip6 x;
    public byte y;
    public /* synthetic */ t8e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uy8(byte b, ja3 ja3Var, gt5 gt5Var) {
        super(3, ja3Var);
        this.w = b;
        this.B = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        gt5 gt5Var = this.B;
        t8e t8eVar = (t8e) obj;
        ip6 ip6Var = (ip6) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                uy8 uy8Var = new uy8((byte) 0, ja3Var, gt5Var);
                uy8Var.z = t8eVar;
                uy8Var.A = ip6Var;
                return uy8Var.x(woiVar);
            case 1:
                uy8 uy8Var2 = new uy8((byte) 1, ja3Var, gt5Var);
                uy8Var2.z = t8eVar;
                uy8Var2.A = ip6Var;
                return uy8Var2.x(woiVar);
            default:
                uy8 uy8Var3 = new uy8((byte) 2, ja3Var, gt5Var);
                uy8Var3.z = t8eVar;
                uy8Var3.A = ip6Var;
                return uy8Var3.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ip6 ip6Var;
        Object objA;
        ip6 ip6Var2;
        ip6 ip6Var3;
        Object objA2;
        byte b = this.w;
        gt5 gt5Var = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                t8e t8eVar = this.z;
                ip6 ip6Var4 = this.A;
                byte b2 = this.y;
                if (b2 == 0) {
                    d26.N(obj);
                    if (edg.E0(bf3.E(ip6Var4.a), "/oauth/", false)) {
                        this.z = null;
                        this.A = null;
                        this.x = null;
                        this.y = (byte) 2;
                        objA = t8eVar.q.a(ip6Var4, this);
                        if (objA != jc3Var) {
                            return objA;
                        }
                    } else {
                        this.z = t8eVar;
                        this.A = ip6Var4;
                        this.x = ip6Var4;
                        this.y = (byte) 1;
                        obj = gt5Var.j(this);
                        if (obj != jc3Var) {
                            ip6Var = ip6Var4;
                        }
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ip6Var = this.x;
                d26.N(obj);
                sl0.b(ip6Var, (String) obj);
                this.z = null;
                this.A = null;
                this.x = null;
                this.y = (byte) 2;
                objA = t8eVar.q.a(ip6Var4, this);
                if (objA != jc3Var) {
                    return objA;
                }
                return jc3Var;
            case 1:
                t8e t8eVar2 = this.z;
                ip6 ip6Var5 = this.A;
                byte b3 = this.y;
                if (b3 == 0) {
                    d26.N(obj);
                    if (!((Map) ip6Var5.c.q).containsKey("Content-Type")) {
                        ip6Var5.c.i("Content-Type", "application/json");
                    }
                    this.z = t8eVar2;
                    this.A = ip6Var5;
                    this.x = ip6Var5;
                    this.y = (byte) 1;
                    obj = gt5Var.j(this);
                    if (obj != jc3Var) {
                        ip6Var2 = ip6Var5;
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ip6Var2 = this.x;
                d26.N(obj);
                sl0.b(ip6Var2, (String) obj);
                this.z = null;
                this.A = null;
                this.x = null;
                this.y = (byte) 2;
                Object objA3 = t8eVar2.q.a(ip6Var5, this);
                if (objA3 != jc3Var) {
                    return objA3;
                }
                return jc3Var;
            default:
                t8e t8eVar3 = this.z;
                ip6 ip6Var6 = this.A;
                byte b4 = this.y;
                if (b4 == 0) {
                    d26.N(obj);
                    if (sl0.a(ip6Var6) || edg.E0(bf3.E(ip6Var6.a), "/oauth/", false)) {
                        this.z = null;
                        this.A = null;
                        this.x = null;
                        this.y = (byte) 2;
                        objA2 = t8eVar3.q.a(ip6Var6, this);
                        if (objA2 != jc3Var) {
                            return objA2;
                        }
                    } else {
                        this.z = t8eVar3;
                        this.A = ip6Var6;
                        this.x = ip6Var6;
                        this.y = (byte) 1;
                        obj = gt5Var.j(this);
                        if (obj != jc3Var) {
                            ip6Var3 = ip6Var6;
                        }
                    }
                    return jc3Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ip6Var3 = this.x;
                d26.N(obj);
                sl0.b(ip6Var3, (String) obj);
                this.z = null;
                this.A = null;
                this.x = null;
                this.y = (byte) 2;
                objA2 = t8eVar3.q.a(ip6Var6, this);
                if (objA2 != jc3Var) {
                    return objA2;
                }
                return jc3Var;
        }
    }
}
