package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hxa implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;

    public /* synthetic */ hxa(byte b, int i, int i2, Object obj) {
        this.q = b;
        this.t = obj;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.v;
        int i2 = this.u;
        Object obj = this.t;
        switch (b) {
            case 0:
                ((gt5) obj).j(new f44(z9h.t, Integer.valueOf(i2), Integer.valueOf(i)));
                break;
            case 1:
                ((gt5) obj).j(new w9h(i2, i));
                break;
            default:
                pm6 pm6Var = (pm6) obj;
                try {
                    pm6Var.O.p(i2, i, true);
                } catch (IOException e) {
                    zx4 zx4Var = zx4.v;
                    pm6Var.c(zx4Var, zx4Var, e);
                }
                break;
        }
        return woiVar;
    }
}
