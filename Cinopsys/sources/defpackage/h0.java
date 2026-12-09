package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ i0 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(i0 i0Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = i0Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((h0) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((h0) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        i0 i0Var = this.x;
        switch (b) {
            case 0:
                return new h0(i0Var, ja3Var, (byte) 0);
            default:
                return new h0(i0Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        i0 i0Var = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                if (i0Var.V == null) {
                    jl6 jl6Var = new jl6();
                    c3a c3aVar = i0Var.I;
                    if (c3aVar != null) {
                        i53.A(i0Var.h1(), null, null, new a0((byte) 0, ja3Var, (Object) c3aVar, (Object) jl6Var), 3);
                    }
                    i0Var.V = jl6Var;
                }
                break;
            default:
                d26.N(obj);
                jl6 jl6Var2 = i0Var.V;
                if (jl6Var2 != null) {
                    kl6 kl6Var = new kl6(jl6Var2);
                    c3a c3aVar2 = i0Var.I;
                    if (c3aVar2 != null) {
                        i53.A(i0Var.h1(), null, null, new a0((byte) 1, ja3Var, (Object) c3aVar2, (Object) kl6Var), 3);
                    }
                    i0Var.V = null;
                }
                break;
        }
        return woiVar;
    }
}
