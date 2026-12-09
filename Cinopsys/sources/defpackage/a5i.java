package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a5i extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ p5i y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a5i(p5i p5iVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = p5iVar;
        this.z = str;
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
        }
        return ((a5i) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        p5i p5iVar = this.y;
        switch (b) {
            case 0:
                return new a5i(p5iVar, str, ja3Var, (byte) 0);
            case 1:
                return new a5i(p5iVar, str, ja3Var, (byte) 1);
            case 2:
                return new a5i(p5iVar, str, ja3Var, (byte) 2);
            case 3:
                return new a5i(p5iVar, str, ja3Var, (byte) 3);
            case 4:
                return new a5i(p5iVar, str, ja3Var, (byte) 4);
            default:
                return new a5i(p5iVar, str, ja3Var, (byte) 5);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.z;
        p5i p5iVar = this.y;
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
                x9i x9iVar = p5iVar.b;
                this.x = true;
                Object objU = x9i.u(x9iVar, str, 1, 10, this);
                return objU == jc3Var ? jc3Var : objU;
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
                x9i x9iVar2 = p5iVar.b;
                this.x = true;
                Object objV = x9i.v(x9iVar2, str, 1, 10, this);
                return objV == jc3Var ? jc3Var : objV;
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
                x9i x9iVar3 = p5iVar.b;
                this.x = true;
                Object objD = x9i.D(x9iVar3, this.z, 0, 12, this, 10);
                return objD == jc3Var ? jc3Var : objD;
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
                x9i x9iVar4 = p5iVar.b;
                this.x = true;
                Object objE = x9i.E(x9iVar4, this.z, 0, 12, this, 10);
                return objE == jc3Var ? jc3Var : objE;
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
                x9i x9iVar5 = p5iVar.b;
                this.x = true;
                Object objF = x9i.F(x9iVar5, this.z, 0, 12, this, 40);
                return objF == jc3Var ? jc3Var : objF;
            default:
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
                x9i x9iVar6 = p5iVar.b;
                this.x = true;
                Object objG = x9i.G(x9iVar6, this.z, 0, 12, this, 40);
                return objG == jc3Var ? jc3Var : objG;
        }
    }
}
