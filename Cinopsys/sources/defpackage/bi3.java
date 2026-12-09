package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class bi3 {
    public final boolean a;
    public final AtomicReference b = new AtomicReference(null);
    public final b4b c = new b4b(0.0f);

    public bi3(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        ai3 ai3Var;
        if (la3Var instanceof ai3) {
            ai3Var = (ai3) la3Var;
            int i = ai3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ai3Var.x = i - Integer.MIN_VALUE;
            } else {
                ai3Var = new ai3(this, la3Var);
            }
        } else {
            ai3Var = new ai3(this, la3Var);
        }
        Object obj = ai3Var.v;
        int i2 = ai3Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            p6 p6Var = new p6(this, ja3Var, (byte) 15);
            ai3Var.x = 1;
            Object objQ = bv3.q(ai3Var, p6Var);
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
