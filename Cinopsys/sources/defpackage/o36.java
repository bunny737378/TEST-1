package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o36 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ c46 x;
    public final /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o36(c46 c46Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = c46Var;
        this.y = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((o36) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.y;
        c46 c46Var = this.x;
        switch (b) {
            case 0:
                return new o36(c46Var, str, ja3Var, (byte) 0);
            default:
                return new o36(c46Var, str, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.y;
        c46 c46Var = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                c46Var.e.getClass();
                ai4 ai4Var = new ai4(d46.a(str), "GET", "about", null, l.class);
                ai4Var.n("user(emailAddress)");
                bti btiVarH = ((l) ai4Var.f()).h();
                if (btiVarH != null) {
                    return btiVarH.h();
                }
                return null;
            default:
                d26.N(obj);
                c46Var.e.getClass();
                ni4 ni4VarA0 = sy1.a0(d46.e(d46.a(str)));
                if (ni4VarA0 != null) {
                    return d46.c(str, ni4VarA0.b());
                }
                return null;
        }
    }
}
