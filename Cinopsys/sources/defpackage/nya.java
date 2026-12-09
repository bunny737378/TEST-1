package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nya extends ojg implements vt5 {
    public final /* synthetic */ qza A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nya(byte b, ja3 ja3Var, qza qzaVar) {
        super(3, ja3Var);
        this.w = b;
        this.A = qzaVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        qza qzaVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                nya nyaVar = new nya((byte) 0, ja3Var, qzaVar);
                nyaVar.y = sg5Var;
                nyaVar.z = obj2;
                return nyaVar.x(woiVar);
            case 1:
                nya nyaVar2 = new nya((byte) 1, ja3Var, qzaVar);
                nyaVar2.y = sg5Var;
                nyaVar2.z = obj2;
                return nyaVar2.x(woiVar);
            case 2:
                nya nyaVar3 = new nya((byte) 2, ja3Var, qzaVar);
                nyaVar3.y = sg5Var;
                nyaVar3.z = obj2;
                return nyaVar3.x(woiVar);
            case 3:
                nya nyaVar4 = new nya((byte) 3, ja3Var, qzaVar);
                nyaVar4.y = sg5Var;
                nyaVar4.z = obj2;
                return nyaVar4.x(woiVar);
            case 4:
                nya nyaVar5 = new nya((byte) 4, ja3Var, qzaVar);
                nyaVar5.y = sg5Var;
                nyaVar5.z = obj2;
                return nyaVar5.x(woiVar);
            case 5:
                nya nyaVar6 = new nya((byte) 5, ja3Var, qzaVar);
                nyaVar6.y = sg5Var;
                nyaVar6.z = obj2;
                return nyaVar6.x(woiVar);
            case 6:
                nya nyaVar7 = new nya((byte) 6, ja3Var, qzaVar);
                nyaVar7.y = sg5Var;
                nyaVar7.z = obj2;
                return nyaVar7.x(woiVar);
            default:
                nya nyaVar8 = new nya((byte) 7, ja3Var, qzaVar);
                nyaVar8.y = sg5Var;
                nyaVar8.z = obj2;
                return nyaVar8.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 ba0Var;
        rg5 c83Var;
        byte b = this.w;
        int i = 3;
        int i2 = 2;
        woi woiVar = woi.a;
        qza qzaVar = this.A;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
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
                wv0 wv0Var = (wv0) obj2;
                e87 e87Var = new e87(qzaVar.y.b(wv0Var), wv0Var, (byte) 1);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, e87Var, this) == jc3Var ? jc3Var : woiVar;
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
                xl5 xl5Var = (xl5) qzaVar.f.get((wv0) obj3);
                if (xl5Var == null || (ba0Var = xl5Var.a()) == null) {
                    ba0Var = new ba0(new fs5(), (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            case 2:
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
                if (((Boolean) obj4).booleanValue()) {
                    c83Var = new ba0(Boolean.FALSE, (byte) 7);
                } else {
                    vc8 vc8Var = qzaVar.w;
                    c83Var = new c83(vc8Var.e, vc8Var.f, new ah4(i, ja3Var, (byte) 5), (byte) 1);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, c83Var, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                vc8 vc8Var2 = qzaVar.w;
                sg5 sg5Var4 = this.y;
                Object obj5 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wv0 wv0Var2 = (wv0) obj5;
                cc8 cc8VarC = vc8Var2.c(wv0Var2);
                cc8 cc8Var = new cc8(vc8Var2.a.b(), vc8Var2, wv0Var2, (byte) 2);
                yya yyaVar = new yya(i, ja3Var, (byte) 0);
                this.y = null;
                this.z = null;
                this.x = true;
                s06.L(sg5Var4);
                Object objM = d26.m(this, sg5Var4, z63.u, new ci5((Object) yyaVar, ja3Var, (byte) 4), new rg5[]{cc8VarC, cc8Var});
                if (objM != jc3Var) {
                    objM = woiVar;
                }
                if (objM != jc3Var) {
                    objM = woiVar;
                }
                return objM == jc3Var ? jc3Var : woiVar;
            case 4:
                sg5 sg5Var5 = this.y;
                Object obj6 = this.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c83 c83VarD = jn4.D(qzaVar.h.a, new String[]{"sync_queue"}, new tse(i2, ja3Var, (byte) 15));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var5, c83VarD, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                sg5 sg5Var6 = this.y;
                Object obj7 = this.z;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                pub pubVar = qzaVar.y;
                rg5 rg5VarA0 = leg.a0(new kub(pubVar.a.b(), pubVar, (wv0) obj7, (byte) 1));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var6, rg5VarA0, this) == jc3Var ? jc3Var : woiVar;
            case 6:
                sg5 sg5Var7 = this.y;
                Object obj8 = this.z;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vc8 vc8Var3 = qzaVar.w;
                cc8 cc8Var2 = new cc8(vc8Var3.a.b(), vc8Var3, (wv0) obj8, (byte) 1);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var7, cc8Var2, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var8 = this.y;
                Object obj9 = this.z;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarC = ((y01) ((et5) jk8.R((wv0) obj9, qzaVar.C)).b()).c();
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var8, rg5VarC, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
