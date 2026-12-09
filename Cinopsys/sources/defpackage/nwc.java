package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nwc extends ojg implements vt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ int B;
    public final /* synthetic */ int C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nwc(ja3 ja3Var, Object obj, String str, int i, int i2, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.D = obj;
        this.A = str;
        this.B = i;
        this.C = i2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.D;
        sg5 sg5Var = (sg5) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                nwc nwcVar = new nwc(ja3Var, (lxc) obj4, this.A, this.B, this.C, (byte) 0);
                nwcVar.y = sg5Var;
                nwcVar.z = obj2;
                return nwcVar.x(woiVar);
            default:
                nwc nwcVar2 = new nwc(ja3Var, (w6j) obj4, this.A, this.B, this.C, (byte) 1);
                nwcVar2.y = sg5Var;
                nwcVar2.z = obj2;
                return nwcVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.D;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj3 = this.z;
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
                wu4 wu4Var = ((lxc) obj2).h;
                wu4Var.getClass();
                String str = this.A;
                str.getClass();
                p28 p28Var = new p28(jn4.D(wu4Var.a, new String[]{"episodes"}, new du4(str, this.B, this.C, (ja3) null, (byte) 8)), (byte) 11);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, p28Var, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var2 = this.y;
                Object obj4 = this.z;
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
                wu4 wu4Var2 = ((w6j) obj2).e;
                wu4Var2.getClass();
                String str2 = this.A;
                str2.getClass();
                p28 p28Var2 = new p28(jn4.D(wu4Var2.a, new String[]{"episodes"}, new du4(str2, this.B, this.C, (ja3) null, (byte) 7)), (byte) 16);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, p28Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
