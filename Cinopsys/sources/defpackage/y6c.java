package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y6c extends ojg implements vt5 {
    public final /* synthetic */ z6c A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y6c(ja3 ja3Var, z6c z6cVar, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = z6cVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        z6c z6cVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                y6c y6cVar = new y6c(ja3Var, z6cVar, (byte) 0);
                y6cVar.y = sg5Var;
                y6cVar.z = obj2;
                return y6cVar.x(woiVar);
            case 1:
                y6c y6cVar2 = new y6c(ja3Var, z6cVar, (byte) 1);
                y6cVar2.y = sg5Var;
                y6cVar2.z = obj2;
                return y6cVar2.x(woiVar);
            default:
                y6c y6cVar3 = new y6c(ja3Var, z6cVar, (byte) 2);
                y6cVar3.y = sg5Var;
                y6cVar3.z = obj2;
                return y6cVar3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        byte b2 = 2;
        byte b3 = 4;
        de6 de6Var = de6.t;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        z6c z6cVar = this.A;
        ja3 ja3Var = null;
        byte b4 = 1;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mv9 mv9Var = z6cVar.b;
                c83 c83VarD = jn4.D(mv9Var.a, new String[]{"movies"}, new wu9(mv9Var, ja3Var, (byte) 7));
                c83 c83VarM = z6cVar.e.m(de6Var, wh9.t);
                wj1 wj1Var = new wj1(3, ja3Var, b4);
                this.y = null;
                this.z = null;
                this.x = true;
                s06.L(sg5Var);
                Object objM = d26.m(this, sg5Var, z63.u, new ci5(wj1Var, ja3Var, b3), new rg5[]{c83VarD, c83VarM});
                if (objM != jc3Var) {
                    objM = woiVar;
                }
                if (objM != jc3Var) {
                    objM = woiVar;
                }
                return objM == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c83 c83VarD2 = jn4.D(z6cVar.c.a, new String[]{"shows", "episodes"}, new ab4(((Boolean) obj3).booleanValue(), ja3Var, (byte) 23));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, c83VarD2, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l0f l0fVar = z6cVar.f;
                sc6 sc6Var = z6cVar.e;
                f42 f42VarB = di5.b(l0fVar.b, new y6c(ja3Var, z6cVar, b4));
                wh9 wh9Var = wh9.u;
                ph5 ph5VarP = bv3.p(f42VarB, sc6Var.m(de6.v, wh9Var), sc6Var.m(de6Var, wh9Var), new aya(b3, ja3Var, b2));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, ph5VarP, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
