package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class iq6 implements w8e {
    public final int a;
    public final jn6 b;
    public int c;
    public ln6 d;

    public iq6(int i, jn6 jn6Var) {
        this.a = i;
        this.b = jn6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.w8e
    public final Object a(ip6 ip6Var, ja3 ja3Var) {
        hq6 hq6Var;
        if (ja3Var instanceof hq6) {
            hq6Var = (hq6) ja3Var;
            int i = hq6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hq6Var.x = i - Integer.MIN_VALUE;
            } else {
                hq6Var = new hq6(this, ja3Var);
            }
        } else {
            hq6Var = new hq6(this, ja3Var);
        }
        Object objA = hq6Var.v;
        int i2 = hq6Var.x;
        if (i2 == 0) {
            d26.N(objA);
            ln6 ln6Var = this.d;
            if (ln6Var != null) {
                bv3.j(ln6Var, null);
            }
            int i3 = this.c;
            int i4 = this.a;
            if (i3 >= i4) {
                throw new uh2(tb2.k(i4, "Max send count ", " exceeded. Consider increasing the property maxSendCount if more is required."), (byte) 7);
            }
            this.c = i3 + 1;
            ap6 ap6Var = this.b.x;
            Object obj = ip6Var.d;
            hq6Var.x = 1;
            objA = ap6Var.a(ip6Var, obj, hq6Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA);
        }
        ln6 ln6Var2 = objA instanceof ln6 ? (ln6) objA : null;
        if (ln6Var2 != null) {
            this.d = ln6Var2;
            return ln6Var2;
        }
        qp3.i("Failed to execute send pipeline. Expected [HttpClientCall], but received ", objA);
        return null;
    }
}
