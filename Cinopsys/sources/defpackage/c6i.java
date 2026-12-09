package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c6i extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ f7i y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c6i(f7i f7iVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = f7iVar;
        this.z = z;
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((c6i) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.z;
        f7i f7iVar = this.y;
        switch (b) {
            case 0:
                return new c6i(f7iVar, z, ja3Var, (byte) 0);
            case 1:
                return new c6i(f7iVar, z, ja3Var, (byte) 1);
            case 2:
                return new c6i(f7iVar, z, ja3Var, (byte) 2);
            case 3:
                return new c6i(f7iVar, z, ja3Var, (byte) 3);
            case 4:
                return new c6i(f7iVar, z, ja3Var, (byte) 4);
            case 5:
                return new c6i(f7iVar, z, ja3Var, (byte) 5);
            case 6:
                return new c6i(f7iVar, z, ja3Var, (byte) 6);
            default:
                return new c6i(f7iVar, z, ja3Var, (byte) 7);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        byte b2 = 3;
        byte b3 = 9;
        byte b4 = 7;
        byte b5 = 4;
        byte b6 = 6;
        byte b7 = 2;
        byte b8 = 5;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        byte b9 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wh9 wh9Var = wh9.u;
                this.x = true;
                Object objM = this.y.m(de6.v, wh9Var, "show", "dropped shows", this.z, this);
                return objM != jc3Var ? objM : jc3Var;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wh9 wh9Var2 = wh9.t;
                this.x = true;
                Object objM2 = this.y.m(de6.t, wh9Var2, "movie", "hidden calendar movies", this.z, this);
                return objM2 != jc3Var ? objM2 : jc3Var;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wh9 wh9Var3 = wh9.u;
                this.x = true;
                Object objM3 = this.y.m(de6.t, wh9Var3, "show", "hidden calendar shows", this.z, this);
                return objM3 != jc3Var ? objM3 : jc3Var;
            case 3:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wh9 wh9Var4 = wh9.u;
                this.x = true;
                Object objM4 = this.y.m(de6.u, wh9Var4, "show", "hidden progress shows", this.z, this);
                return objM4 != jc3Var ? objM4 : jc3Var;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f7i f7iVar = this.y;
                b6i b6iVar = new b6i(b5, f7iVar.p.f(), ja3Var, f7iVar);
                w4i w4iVar = new w4i((byte) 2);
                ny0 ny0Var = new ny0(f7iVar, ja3Var, b5);
                w5i w5iVar = new w5i(f7iVar, ja3Var, b9);
                byte b10 = 0;
                o6i o6iVar = new o6i(f7iVar, ja3Var, b10);
                p6i p6iVar = new p6i(f7iVar, ja3Var, b10);
                p6i p6iVar2 = new p6i(f7iVar, ja3Var, b9);
                w5i w5iVar2 = new w5i(f7iVar, ja3Var, b7);
                p6i p6iVar3 = new p6i(f7iVar, ja3Var, b7);
                n6i n6iVar = new n6i(f7iVar, ja3Var, b10);
                this.x = true;
                Object objA = f7iVar.A(b6iVar, w4iVar, ny0Var, w5iVar, o6iVar, p6iVar, p6iVar2, w5iVar2, "movies ratings", this.z, p6iVar3, n6iVar, this);
                return objA != jc3Var ? objA : jc3Var;
            case 5:
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f7i f7iVar2 = this.y;
                b6i b6iVar2 = new b6i(b8, f7iVar2.p.f(), ja3Var, f7iVar2);
                w4i w4iVar2 = new w4i((byte) 4);
                ny0 ny0Var2 = new ny0(f7iVar2, ja3Var, b8);
                w5i w5iVar3 = new w5i(f7iVar2, ja3Var, b8);
                o6i o6iVar2 = new o6i(f7iVar2, ja3Var, b9);
                p6i p6iVar4 = new p6i(f7iVar2, ja3Var, b2);
                p6i p6iVar5 = new p6i(f7iVar2, ja3Var, b5);
                w5i w5iVar4 = new w5i(f7iVar2, ja3Var, b6);
                p6i p6iVar6 = new p6i(f7iVar2, ja3Var, b8);
                n6i n6iVar2 = new n6i(f7iVar2, ja3Var, b9);
                this.x = true;
                Object objA2 = f7iVar2.A(b6iVar2, w4iVar2, ny0Var2, w5iVar3, o6iVar2, p6iVar4, p6iVar5, w5iVar4, "movies watchlist", this.z, p6iVar6, n6iVar2, this);
                return objA2 != jc3Var ? objA2 : jc3Var;
            case 6:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f7i f7iVar3 = this.y;
                b6i b6iVar3 = new b6i(b3, f7iVar3.p.f(), ja3Var, f7iVar3);
                w4i w4iVar3 = new w4i((byte) 5);
                ny0 ny0Var3 = new ny0(f7iVar3, ja3Var, b6);
                w5i w5iVar5 = new w5i(f7iVar3, ja3Var, b4);
                o6i o6iVar3 = new o6i(f7iVar3, ja3Var, b7);
                p6i p6iVar7 = new p6i(f7iVar3, ja3Var, b6);
                p6i p6iVar8 = new p6i(f7iVar3, ja3Var, b4);
                byte b11 = 8;
                w5i w5iVar6 = new w5i(f7iVar3, ja3Var, b11);
                p6i p6iVar9 = new p6i(f7iVar3, ja3Var, b11);
                n6i n6iVar3 = new n6i(f7iVar3, ja3Var, b7);
                this.x = true;
                Object objA3 = f7iVar3.A(b6iVar3, w4iVar3, ny0Var3, w5iVar5, o6iVar3, p6iVar7, p6iVar8, w5iVar6, "shows ratings", this.z, p6iVar9, n6iVar3, this);
                return objA3 != jc3Var ? objA3 : jc3Var;
            default:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                f7i f7iVar4 = this.y;
                byte b12 = 10;
                b6i b6iVar4 = new b6i(b12, f7iVar4.p.f(), ja3Var, f7iVar4);
                w4i w4iVar4 = new w4i((byte) 6);
                ny0 ny0Var4 = new ny0(f7iVar4, ja3Var, b4);
                w5i w5iVar7 = new w5i(f7iVar4, ja3Var, b12);
                byte b13 = 11;
                w5i w5iVar8 = new w5i(f7iVar4, ja3Var, b13);
                p6i p6iVar10 = new p6i(f7iVar4, ja3Var, b3);
                p6i p6iVar11 = new p6i(f7iVar4, ja3Var, b12);
                w5i w5iVar9 = new w5i(f7iVar4, ja3Var, (byte) 12);
                p6i p6iVar12 = new p6i(f7iVar4, ja3Var, b13);
                n6i n6iVar4 = new n6i(f7iVar4, ja3Var, b2);
                this.x = true;
                Object objA4 = f7iVar4.A(b6iVar4, w4iVar4, ny0Var4, w5iVar7, w5iVar8, p6iVar10, p6iVar11, w5iVar9, "shows watchlist", this.z, p6iVar12, n6iVar4, this);
                return objA4 != jc3Var ? objA4 : jc3Var;
        }
    }
}
