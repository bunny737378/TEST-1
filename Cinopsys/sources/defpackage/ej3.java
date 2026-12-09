package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ej3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ fj3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej3(fj3 fj3Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = fj3Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((ej3) v(ja3Var, hc3Var)).x(woiVar);
            case 1:
                return ((ej3) v(ja3Var, hc3Var)).x(woiVar);
            case 2:
                return ((ej3) v(ja3Var, hc3Var)).x(woiVar);
            default:
                ((ej3) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        fj3 fj3Var = this.y;
        switch (b) {
            case 0:
                return new ej3(fj3Var, ja3Var, (byte) 0);
            case 1:
                return new ej3(fj3Var, ja3Var, (byte) 1);
            case 2:
                return new ej3(fj3Var, ja3Var, (byte) 2);
            default:
                return new ej3(fj3Var, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        byte b2 = 3;
        woi woiVar = woi.a;
        fj3 fj3Var = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        byte b3 = 1;
        switch (b) {
            case 0:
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
                f42 f42VarB = di5.b(new ba0(fj3Var.b, (byte) 7), new wi(ja3Var, fj3Var, b2));
                dj3 dj3Var = new dj3(fj3Var, (byte) 0);
                this.x = true;
                return f42VarB.a(dj3Var, this) == jc3Var ? jc3Var : woiVar;
            case 1:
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
                wv0 wv0Var = fj3Var.b;
                dj3 dj3Var2 = new dj3(fj3Var, b3);
                this.x = true;
                dj3Var2.m(wv0Var, this);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 2:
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
                c83 c83VarK = fj3Var.c.k();
                dj3 dj3Var3 = new dj3(fj3Var, (byte) 2);
                this.x = true;
                return c83VarK.a(dj3Var3, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                myc mycVar = fj3Var.f.b;
                dj3 dj3Var4 = new dj3(fj3Var, b2);
                this.x = true;
                mycVar.q.a(dj3Var4, this);
                return jc3Var;
        }
    }
}
