package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fp8 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Integer t;
    public final /* synthetic */ Integer u;
    public final /* synthetic */ Long v;

    public /* synthetic */ fp8(Integer num, Integer num2, Long l, byte b) {
        this.q = b;
        this.t = num;
        this.u = num2;
        this.v = l;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        long jLongValue;
        byte b = this.q;
        Long l = this.v;
        Integer num = this.u;
        Integer num2 = this.t;
        n29 n29Var = (n29) obj;
        switch (b) {
            case 0:
                n29Var.getClass();
                int iIntValue = num2 != null ? num2.intValue() : n29Var.b;
                int iU = num != null ? zsk.u(num.intValue(), 0, iIntValue) : n29Var.a;
                if (l == null) {
                    jLongValue = n29Var.c;
                } else {
                    if (l.longValue() <= 0) {
                        l = null;
                    }
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = n29Var.c;
                    }
                }
                return new n29(iU, iIntValue, jLongValue);
            default:
                n29Var.getClass();
                return new n29(num2 != null ? num2.intValue() : n29Var.a, num != null ? num.intValue() : n29Var.b, l != null ? l.longValue() : n29Var.c);
        }
    }
}
