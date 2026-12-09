package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xq3 {
    public final int a;
    public final int b;
    public final String c;

    public xq3(qq3 qq3Var) {
        String str = qq3Var.a;
        char c = qq3Var.b;
        this.a = xcg.T0(str, c, 0, 6);
        this.b = xcg.Z0(str, c, 0, 6);
        this.c = String.valueOf(c);
    }

    public final void a(q0h q0hVar) {
        l42 l42Var = q0hVar.u;
        int length = l42Var.length();
        String str = this.c;
        int i = this.a;
        if (i >= 0 && i <= length) {
            q0hVar.c(i, i, str);
        }
        int i2 = this.b;
        if (i2 > i) {
            int length2 = l42Var.length();
            if (i2 < 0 || i2 > length2) {
                return;
            }
            q0hVar.c(i2, i2, str);
        }
    }
}
