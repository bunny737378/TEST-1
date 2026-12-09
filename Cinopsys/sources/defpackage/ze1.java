package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ze1 implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ ze1(gt5 gt5Var, e4a e4aVar, e4a e4aVar2) {
        this.u = gt5Var;
        this.t = e4aVar;
        this.v = e4aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        gt5 gt5Var = this.u;
        e4a e4aVar2 = this.t;
        switch (b) {
            case 0:
                c4h c4hVar = (c4h) obj;
                e4aVar2.setValue(c4hVar);
                boolean zI = e77.i((String) e4aVar.getValue(), c4hVar.a.t);
                b40 b40Var = c4hVar.a;
                e4aVar.setValue(b40Var.t);
                if (!zI) {
                    gt5Var.j(b40Var.t);
                }
                break;
            default:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mx6 mx6Var = ((vm5) e4aVar2.getValue()).a;
                mn7Var.u0(((k0) mx6Var).b(), new gl5(new wva((byte) 8), mx6Var, (byte) 28), new w7a(mx6Var, (byte) 6), new cz2(802480018, true, new zt0((List) mx6Var, gt5Var, (Object) e4aVar, (byte) 7)));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ze1(e4a e4aVar, gt5 gt5Var, e4a e4aVar2) {
        this.t = e4aVar;
        this.u = gt5Var;
        this.v = e4aVar2;
    }
}
