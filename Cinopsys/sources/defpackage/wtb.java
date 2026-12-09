package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wtb implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ eu0 t;

    public /* synthetic */ wtb(eu0 eu0Var, byte b) {
        this.q = b;
        this.t = eu0Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        eu0 eu0Var = this.t;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.c(eu0Var.c());
                break;
            case 1:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                eu0Var.c.setValue(qgl.g(dh7Var.F(0L), d26.P(dh7Var.a())));
                break;
            case 2:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.c(((Boolean) eu0Var.d.getValue()).booleanValue() ? 0.0f : 1.0f);
                break;
            case 3:
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                float fC = eu0Var.c() * xcdVar3.K.b() * 16.0f;
                xcdVar3.h(fC > 0.5f ? new ik1(fC, fC, 3) : null);
                break;
            case 4:
                yz yzVar = (yz) obj;
                if (!eu0Var.a() && ((Number) yzVar.d()).floatValue() < 0.03f) {
                    eu0Var.d(false);
                }
                break;
            default:
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                xcdVar4.c(((Boolean) eu0Var.d.getValue()).booleanValue() ? 0.0f : 1.0f);
                break;
        }
        return woiVar;
    }
}
