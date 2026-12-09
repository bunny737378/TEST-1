package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iwc extends ojg implements vt5 {
    public final /* synthetic */ lxc A;
    public final /* synthetic */ String B;
    public final /* synthetic */ int C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iwc(byte b, int i, ja3 ja3Var, lxc lxcVar, String str) {
        super(3, ja3Var);
        this.w = b;
        this.A = lxcVar;
        this.B = str;
        this.C = i;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                iwc iwcVar = new iwc((byte) 0, this.C, ja3Var, this.A, this.B);
                iwcVar.y = sg5Var;
                iwcVar.z = obj2;
                return iwcVar.x(woiVar);
            default:
                iwc iwcVar2 = new iwc((byte) 1, this.C, ja3Var, this.A, this.B);
                iwcVar2.y = sg5Var;
                iwcVar2.z = obj2;
                return iwcVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = this.C;
        String str = this.B;
        lxc lxcVar = this.A;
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
                wu4 wu4Var = lxcVar.h;
                wu4Var.getClass();
                str.getClass();
                p28 p28Var = new p28(jn4.D(wu4Var.a, new String[]{"episodes"}, new c7(str, i, ja3Var, (byte) 16)), (byte) 9);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, p28Var, this) == jc3Var ? jc3Var : woiVar;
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
                rud rudVar = lxcVar.g;
                rudVar.getClass();
                str.getClass();
                p28 p28Var2 = new p28(jn4.D(rudVar.a, new String[]{"seasons"}, new nud(str, i, ja3Var, (byte) 5)), (byte) 12);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, p28Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
