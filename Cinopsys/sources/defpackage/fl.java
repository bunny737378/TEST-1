package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fl extends ojg implements vt5 {
    public final /* synthetic */ gl A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl(byte b, gl glVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.w = b;
        this.A = glVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        gl glVar = this.A;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                fl flVar = new fl((byte) 0, glVar, ja3Var);
                flVar.y = sg5Var;
                flVar.z = obj2;
                return flVar.x(woiVar);
            default:
                fl flVar2 = new fl((byte) 1, glVar, ja3Var);
                flVar2.y = sg5Var;
                flVar2.z = obj2;
                return flVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        gl glVar = this.A;
        jc3 jc3Var = jc3.q;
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
                jog jogVarY0 = glVar.d.y0((wv0) obj2);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, jogVarY0, this) == jc3Var ? jc3Var : woiVar;
            default:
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
                wv0 wv0Var = (wv0) obj3;
                zsg zsgVar = glVar.d;
                zsgVar.getClass();
                wv0Var.getClass();
                aog aogVar = new aog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 5);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, aogVar, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
