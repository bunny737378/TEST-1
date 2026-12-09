package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q36 extends ojg implements ut5 {
    public final /* synthetic */ byte w = 0;
    public final /* synthetic */ String x;
    public final /* synthetic */ c46 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q36(c46 c46Var, String str, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = c46Var;
        this.x = str;
        this.z = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((q36) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            default:
                return ((q36) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        c46 c46Var = this.y;
        String str2 = this.x;
        switch (b) {
            case 0:
                return new q36(c46Var, str2, str, ja3Var);
            default:
                return new q36(str2, c46Var, str, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        c46 c46Var = this.y;
        String str = this.x;
        String str2 = this.z;
        switch (b) {
            case 0:
                d26.N(obj);
                c46Var.e.getClass();
                str2.getClass();
                new di4(new vjk(d46.a(str)), str2).f();
                return woi.a;
            default:
                d26.N(obj);
                c46Var.e.getClass();
                if (str != null) {
                    return d46.c(str2, str);
                }
                ni4 ni4VarB0 = sy1.b0(d46.e(d46.a(str2)));
                if (ni4VarB0 == null) {
                    return null;
                }
                return d46.c(str2, ni4VarB0.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q36(String str, c46 c46Var, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = c46Var;
        this.z = str2;
    }
}
