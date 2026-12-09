package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tgj extends ojg implements gt5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ wh9 B;
    public final /* synthetic */ String C;
    public pbd w;
    public byte x;
    public final /* synthetic */ wgj y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tgj(wgj wgjVar, String str, long j, wh9 wh9Var, String str2, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = wgjVar;
        this.z = str;
        this.A = j;
        this.B = wh9Var;
        this.C = str2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((tgj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new tgj(this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Long l;
        pbd pbdVar;
        r2k r2kVar;
        byte b = this.x;
        long j = this.A;
        wgj wgjVar = this.y;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            rcj rcjVar = wgjVar.b;
            this.x = (byte) 1;
            obj = rcjVar.f(j, this, this.z);
            if (obj != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pbdVar = this.w;
            d26.N(obj);
        }
        r2kVar = (r2k) obj;
        if (r2kVar != null) {
            return r2kVar;
        }
        w46.g(pbdVar);
        return null;
        pbd pbdVar2 = (pbd) obj;
        int i = pbdVar2.a;
        wh9 wh9Var = this.B;
        if (i == 404) {
            this.w = pbdVar2;
            this.x = (byte) 2;
            Object objB0 = wgjVar.b0(this, wh9Var, this.C);
            if (objB0 != jc3Var) {
                obj = objB0;
                pbdVar = pbdVar2;
                r2kVar = (r2k) obj;
                if (r2kVar != null) {
                    return r2kVar;
                }
                w46.g(pbdVar);
                return null;
            }
            return jc3Var;
        }
        if (!pbdVar2.a()) {
            w46.g(pbdVar2);
            return null;
        }
        r2k r2kVar2 = (r2k) pbdVar2.d;
        if (r2kVar2 == null) {
            wgjVar.getClass();
            throw wgj.X();
        }
        String str = r2kVar2.a;
        wgjVar.getClass();
        if (e77.i(str, wgj.f0(wh9Var)) && (l = r2kVar2.b) != null && l.longValue() == j) {
            return r2kVar2;
        }
        throw wgj.X();
    }
}
