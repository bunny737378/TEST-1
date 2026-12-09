package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class z8c extends ojg implements ut5 {
    public final /* synthetic */ yec A;
    public final /* synthetic */ e4a B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qx3 y;
    public final /* synthetic */ mx6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z8c(qx3 qx3Var, mx6 mx6Var, yec yecVar, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qx3Var;
        this.z = mx6Var;
        this.A = yecVar;
        this.B = e4aVar;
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
        }
        return ((z8c) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new z8c(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                return new z8c(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
            default:
                return new z8c(this.y, this.z, this.A, this.B, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        e4a e4aVar = this.B;
        yec yecVar = this.A;
        mx6 mx6Var = this.z;
        qx3 qx3Var = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ba0 ba0VarW = e77.W(new z34(qx3Var, (byte) 8));
                    y8c y8cVar = new y8c(mx6Var, yecVar, e4aVar, (byte) 0);
                    this.x = true;
                    Object objA = ba0VarW.a(new b83((Serializable) new m1d(), (sg5) y8cVar, (byte) 2), this);
                    if (objA != jc3Var) {
                        objA = woiVar;
                    }
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ba0 ba0VarW2 = e77.W(new z34(qx3Var, (byte) 9));
                    y8c y8cVar2 = new y8c(mx6Var, yecVar, e4aVar, b3);
                    this.x = true;
                    Object objA2 = ba0VarW2.a(new b83((Serializable) new m1d(), (sg5) y8cVar2, (byte) 2), this);
                    if (objA2 != jc3Var) {
                        objA2 = woiVar;
                    }
                    if (objA2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    ba0 ba0VarW3 = e77.W(new z34(qx3Var, (byte) 10));
                    y8c y8cVar3 = new y8c(mx6Var, yecVar, e4aVar, b2);
                    this.x = true;
                    Object objA3 = ba0VarW3.a(new b83((Serializable) new m1d(), (sg5) y8cVar3, (byte) 2), this);
                    if (objA3 != jc3Var) {
                        objA3 = woiVar;
                    }
                    if (objA3 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
