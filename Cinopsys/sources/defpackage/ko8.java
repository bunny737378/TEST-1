package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ko8 extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ep8 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ko8(ep8 ep8Var, int i, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = ep8Var;
        this.z = i;
        this.A = str;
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
        return ((ko8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new ko8(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new ko8(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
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
                n54 n54Var = new n54(this.y, this.z, this.A, (ja3) null, (byte) 2);
                this.x = true;
                Object objQ = bv3.q(this, n54Var);
                return objQ == jc3Var ? jc3Var : objQ;
            default:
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
                n54 n54Var2 = new n54(this.y, this.z, this.A, (ja3) null, (byte) 3);
                this.x = true;
                Object objQ2 = bv3.q(this, n54Var2);
                return objQ2 == jc3Var ? jc3Var : objQ2;
        }
    }
}
