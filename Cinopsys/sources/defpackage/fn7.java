package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fn7 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hn7 t;

    public /* synthetic */ fn7(hn7 hn7Var, byte b) {
        this.q = b;
        this.t = hn7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        hn7 hn7Var = this.t;
        switch (b) {
            case 0:
                lm7 lm7Var = (lm7) hn7Var.G.b();
                int iB = lm7Var.b();
                int i = 0;
                while (i < iB) {
                    if (lm7Var.a(i).equals(obj)) {
                        return Integer.valueOf(i);
                    }
                    i++;
                }
                i = -1;
                return Integer.valueOf(i);
            default:
                int iIntValue = ((Integer) obj).intValue();
                lm7 lm7Var2 = (lm7) hn7Var.G.b();
                if (iIntValue < 0 || iIntValue >= lm7Var2.b()) {
                    m17.a("Can't scroll to index " + iIntValue + ", it is out of bounds [0, " + lm7Var2.b() + ")");
                }
                i53.A(hn7Var.h1(), null, null, new fl0(hn7Var, iIntValue, null, (byte) 7), 3);
                return Boolean.TRUE;
        }
    }
}
