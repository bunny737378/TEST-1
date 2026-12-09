package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wo3 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ mp3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wo3(mp3 mp3Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = mp3Var;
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
        return ((wo3) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        mp3 mp3Var = this.y;
        switch (b) {
            case 0:
                return new wo3(mp3Var, ja3Var, (byte) 0);
            default:
                return new wo3(mp3Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        mp3 mp3Var = this.y;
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
                r57 r57VarD = mp3Var.d();
                this.x = true;
                Object objB = r57VarD.b(this);
                return objB == jc3Var ? jc3Var : objB;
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
                ib5 ib5Var = (ib5) mp3Var.j.getValue();
                this.x = true;
                Object objA = ib5Var.a(new mo3(3, null, (byte) 6), this);
                return objA == jc3Var ? jc3Var : objA;
        }
    }
}
