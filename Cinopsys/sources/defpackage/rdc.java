package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rdc extends ojg implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rdc(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(3, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.B;
        Object obj5 = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                rdc rdcVar = new rdc((byte) 0, ja3Var, (yec) obj5, (lv1) obj4);
                rdcVar.y = sg5Var;
                rdcVar.z = obj2;
                return rdcVar.x(woiVar);
            case 1:
                rdc rdcVar2 = new rdc((byte) 1, ja3Var, (yec) obj5, (String) obj4);
                rdcVar2.y = sg5Var;
                rdcVar2.z = obj2;
                return rdcVar2.x(woiVar);
            default:
                rdc rdcVar3 = new rdc((byte) 2, ja3Var, (lxc) obj5, (String) obj4);
                rdcVar3.y = sg5Var;
                rdcVar3.z = obj2;
                return rdcVar3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 rg5VarA0;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.B;
        Object obj3 = this.A;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                yec yecVar = (yec) obj3;
                z6c z6cVar = yecVar.c;
                sg5 sg5Var = this.y;
                Object obj4 = this.z;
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
                String strX = v76.X(yecVar.P, (String) obj4);
                int iOrdinal = ((lv1) obj2).ordinal();
                if (iOrdinal == 0) {
                    z6cVar.getClass();
                    rg5VarA0 = leg.a0(di5.b(v8h.a(), new u6c(ja3Var, z6cVar, strX, (byte) 0)));
                } else if (iOrdinal != 1) {
                    rg5VarA0 = new ba0(mp4.q, (byte) 7);
                } else {
                    z6cVar.getClass();
                    rg5VarA0 = leg.a0(di5.b(v8h.a(), new u6c(ja3Var, z6cVar, strX, b2)));
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, rg5VarA0, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
                Object obj5 = this.z;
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
                String str = (String) obj5;
                y2j y2jVar = ((yec) obj3).B;
                y2jVar.getClass();
                str.getClass();
                c83 c83VarD = jn4.D(y2jVar.a, new String[]{"watch_providers"}, new ku4(str, (String) obj2, null, (byte) 24));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, c83VarD, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var3 = this.y;
                Object obj6 = this.z;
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
                wu4 wu4Var = ((lxc) obj3).h;
                String str2 = (String) obj2;
                wu4Var.getClass();
                str2.getClass();
                p28 p28Var = new p28(jn4.D(wu4Var.a, new String[]{"episodes"}, new n90(str2, ja3Var, (byte) 28)), (byte) 10);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, p28Var, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
