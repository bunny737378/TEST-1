package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mm6 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ mm6(Object obj, int i, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
        this.v = obj2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        Object obj = this.v;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                pm6 pm6Var = (pm6) obj2;
                try {
                    pm6Var.O.r(i, (zx4) obj);
                } catch (IOException e) {
                    zx4 zx4Var = zx4.v;
                    pm6Var.c(zx4Var, zx4Var, e);
                }
                break;
            case 1:
                Integer num = (Integer) obj2;
                c4b c4bVar = (c4b) obj;
                if (num != null && num.intValue() == i) {
                    c4bVar.i(i);
                }
                break;
            case 2:
                i53.A((hc3) obj2, null, null, new mj6((qx3) obj, i, null, (byte) 8), 3);
                break;
            default:
                ((ut5) obj2).p((String) obj, Integer.valueOf(i));
                break;
        }
        return woiVar;
        return woiVar;
    }

    public /* synthetic */ mm6(Object obj, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = i;
    }
}
