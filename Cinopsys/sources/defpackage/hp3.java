package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hp3 extends ojg implements gt5 {
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp3(ut5 ut5Var, nn3 nn3Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = ut5Var;
        this.z = nn3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((hp3) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.z;
        switch (b) {
            case 0:
                return new hp3((ut5) this.y, (nn3) obj, ja3Var);
            default:
                return new hp3((o6b) obj, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        o6b o6bVar;
        switch (this.w) {
            case 0:
                jc3 jc3Var = jc3.q;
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
                ut5 ut5Var = (ut5) this.y;
                Object obj2 = ((nn3) this.z).b;
                this.x = true;
                Object objP = ut5Var.p(obj2, this);
                return objP == jc3Var ? jc3Var : objP;
            default:
                jc3 jc3Var2 = jc3.q;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    o6b o6bVar2 = (o6b) this.z;
                    if (o6bVar2.x == null) {
                        wd1 wd1Var = o6bVar2.q;
                        this.y = o6bVar2;
                        this.x = true;
                        Object objJ = wd1Var.j(this);
                        if (objJ == jc3Var2) {
                            return jc3Var2;
                        }
                        o6bVar = o6bVar2;
                        obj = objJ;
                    }
                    return woi.a;
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o6bVar = (o6b) this.y;
                d26.N(obj);
                o6bVar.x = (bjd) obj;
                if (((o6b) this.z).y) {
                    bjd bjdVar = ((o6b) this.z).x;
                    if (bjdVar == null) {
                        e77.X("connection");
                        throw null;
                    }
                    bjdVar.close();
                    q7b.j0(21, "Connection pool is closed");
                    throw null;
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp3(o6b o6bVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = o6bVar;
    }
}
