package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class xo6 extends ojg implements xt5 {
    public final /* synthetic */ Charset A;
    public boolean w;
    public /* synthetic */ up6 x;
    public /* synthetic */ zs1 y;
    public /* synthetic */ aki z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo6(Charset charset, ja3 ja3Var) {
        super(5, ja3Var);
        this.A = charset;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        xo6 xo6Var = new xo6(this.A, (ja3) obj5);
        xo6Var.x = (up6) obj2;
        xo6Var.y = (zs1) obj3;
        xo6Var.z = (aki) obj4;
        return xo6Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        up6 up6Var = this.x;
        zs1 zs1Var = this.y;
        aki akiVar = this.z;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            if (!akiVar.a.equals(r1d.a(String.class))) {
                return null;
            }
            this.x = up6Var;
            this.y = null;
            this.z = null;
            this.w = true;
            obj = v76.T(zs1Var, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        ep1 ep1Var = (ep1) obj;
        ln6 ln6VarN = up6Var.N();
        ff8 ff8Var = yo6.a;
        Charset charsetM = ul8.m(ln6VarN.d());
        if (charsetM == null) {
            charsetM = this.A;
        }
        ff8 ff8Var2 = yo6.a;
        if (v7h.d0(ff8Var2)) {
            ff8Var2.i("Reading response body for " + ln6VarN.c().y() + " as String with charset " + charsetM);
        }
        return q6e.N(ep1Var, charsetM, 2);
    }
}
