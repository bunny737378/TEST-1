package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cya extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ qza z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cya(byte b, ja3 ja3Var, qza qzaVar) {
        super(2, ja3Var);
        this.w = b;
        this.z = qzaVar;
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
        return ((cya) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        qza qzaVar = this.z;
        switch (b) {
            case 0:
                cya cyaVar = new cya((byte) 0, ja3Var, qzaVar);
                cyaVar.y = obj;
                return cyaVar;
            case 1:
                cya cyaVar2 = new cya((byte) 1, ja3Var, qzaVar);
                cyaVar2.y = obj;
                return cyaVar2;
            case 2:
                cya cyaVar3 = new cya((byte) 2, ja3Var, qzaVar);
                cyaVar3.y = obj;
                return cyaVar3;
            default:
                cya cyaVar4 = new cya((byte) 3, ja3Var, qzaVar);
                cyaVar4.y = obj;
                return cyaVar4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        byte b2 = 4;
        woi woiVar = woi.a;
        byte b3 = 2;
        byte b4 = 3;
        jc3 jc3Var = jc3.q;
        qza qzaVar = this.z;
        byte b5 = 7;
        byte b6 = 0;
        byte b7 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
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
                w0g w0gVar = qzaVar.g;
                ph5 ph5VarP = bv3.p(jn4.D(w0gVar.a, new String[]{"social_relationships"}, new v0g(w0gVar, ja3Var, b4)), jn4.D(w0gVar.a, new String[]{"social_relationships"}, new v0g(w0gVar, ja3Var, b3)), w0gVar.e(), new aya(b2, ja3Var, b6));
                bya byaVar = new bya(qzaVar, (byte) 0);
                this.y = null;
                this.x = true;
                return ph5VarP.a(byaVar, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                hc3 hc3Var = (hc3) this.y;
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
                rg5 rg5VarA0 = leg.a0(new kh5(new ab4((int) b3, ja3Var, (byte) 12), new kya(di5.b(leg.a0(qzaVar.F.a), new t8h(v8h.a, null)), (byte) 0)));
                ixb ixbVar = qzaVar.c;
                f42 f42VarB = di5.b(new ba0(ixbVar.a, (byte) 7), new swb(ja3Var, ixbVar, b7));
                j03 j03Var = new j03(b4, ja3Var, b7);
                bya byaVar2 = new bya(hc3Var, qzaVar);
                this.y = null;
                this.x = true;
                Object objM = d26.m(this, byaVar2, z63.u, new ci5(j03Var, ja3Var, b2), new rg5[]{f42VarB, rg5VarA0});
                if (objM != jc3Var) {
                    objM = woiVar;
                }
                return objM == jc3Var ? jc3Var : woiVar;
            case 2:
                hc3 hc3Var2 = (hc3) this.y;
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
                i53.A(hc3Var2, null, null, new lya(b5, ja3Var, qzaVar), 3);
                c83 c83VarK = qzaVar.d.k();
                ly0 ly0Var = new ly0(qzaVar, hc3Var2, (byte) 23);
                this.y = null;
                this.x = true;
                return c83VarK.a(ly0Var, this) == jc3Var ? jc3Var : woiVar;
            default:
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
                ixb ixbVar2 = qzaVar.c;
                f42 f42VarB2 = di5.b(new ba0(ixbVar2.a, (byte) 7), new swb(ja3Var, ixbVar2, b7));
                f42 f42VarB3 = di5.b(new ba0(ixbVar2.a, (byte) 7), new swb(ja3Var, ixbVar2, b4));
                z6c z6cVar = ixbVar2.b;
                rg5 rg5VarK = qgl.K(new my0(bv3.n(f42VarB2, f42VarB3, di5.b(new ba0(z6cVar.a, (byte) 7), new y6c(ja3Var, z6cVar, b6)), ixbVar2.c(false), ixbVar2.c(true), new ax4(ja3Var, b3)), qzaVar, (byte) 15), xc4.a);
                bya byaVar3 = new bya(qzaVar, (byte) 19);
                this.y = null;
                this.x = true;
                return rg5VarK.a(byaVar3, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
