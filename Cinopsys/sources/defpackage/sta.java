package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sta extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ fua y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sta(fua fuaVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = fuaVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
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
        return ((sta) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new sta(this.y, ja3Var, (byte) 0);
            case 1:
                return new sta(this.y, ja3Var, (byte) 1);
            case 2:
                return new sta(this.y, ja3Var, (byte) 2);
            case 3:
                return new sta(this.y, ja3Var, (byte) 3);
            default:
                return new sta(this.y, ja3Var, (byte) 4);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        fua fuaVar = this.y;
        jc3 jc3Var = jc3.q;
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
                ixb ixbVar = fuaVar.c;
                String str = fuaVar.n;
                this.x = true;
                Object objQ = ixbVar.f().q(1, 10, this, str);
                return objQ == jc3Var ? jc3Var : objQ;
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
                ixb ixbVar2 = fuaVar.c;
                String str2 = fuaVar.n;
                this.x = true;
                Object objB = ixbVar2.f().b(1, 5, this, str2);
                return objB == jc3Var ? jc3Var : objB;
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
                lxc lxcVar = fuaVar.f;
                String str3 = fuaVar.n;
                this.x = true;
                Object objL = lxc.l(lxcVar, str3, 1, null, this, 8);
                return objL == jc3Var ? jc3Var : objL;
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
                ixb ixbVar3 = fuaVar.c;
                String str4 = fuaVar.n;
                this.x = true;
                Object objJ = ixbVar3.f().j(str4, this);
                return objJ == jc3Var ? jc3Var : objJ;
            default:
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
                ixb ixbVar4 = fuaVar.c;
                String str5 = fuaVar.n;
                this.x = true;
                Object objO = ixbVar4.f().o(str5, this);
                return objO == jc3Var ? jc3Var : objO;
        }
    }
}
