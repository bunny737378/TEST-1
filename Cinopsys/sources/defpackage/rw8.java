package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class rw8 {
    public final ao8 a;
    public final rji b;

    public rw8(ao8 ao8Var) {
        ao8Var.getClass();
        this.a = ao8Var;
        new ef8("MdblistMediaInfo");
        this.b = new rji(1800000L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var, wh9 wh9Var, String str) {
        qw8 qw8Var;
        String str2;
        if (la3Var instanceof qw8) {
            qw8Var = (qw8) la3Var;
            int i = qw8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qw8Var.x = i - Integer.MIN_VALUE;
            } else {
                qw8Var = new qw8(this, la3Var);
            }
        } else {
            qw8Var = new qw8(this, la3Var);
        }
        Object objB = qw8Var.v;
        int i2 = qw8Var.x;
        try {
            if (i2 == 0) {
                d26.N(objB);
                Integer numH0 = edg.H0(str);
                if (numH0 != null) {
                    if (numH0.intValue() <= 0) {
                        numH0 = null;
                    }
                    if (numH0 != null) {
                        int iIntValue = numH0.intValue();
                        int iOrdinal = wh9Var.ordinal();
                        if (iOrdinal != 0) {
                            str2 = iOrdinal == 1 ? "show" : "movie";
                        }
                        h54 h54Var = new h54(this, str2, iIntValue, null);
                        qw8Var.x = 1;
                        objB = this.b.b(str2 + "/" + iIntValue, false, h54Var, qw8Var);
                        jc3 jc3Var = jc3.q;
                        if (objB == jc3Var) {
                            return jc3Var;
                        }
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
            return (pw8) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }
}
