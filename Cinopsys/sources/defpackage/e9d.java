package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class e9d extends qf7 implements gt5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ h9d u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e9d(h9d h9dVar, byte b) {
        super(1);
        this.t = b;
        this.u = h9dVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.t;
        woi woiVar = woi.a;
        h9d h9dVar = this.u;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.D(rma.g(h9dVar.c()));
                break;
            case 1:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.w(rma.f(h9dVar.c()));
                break;
            case 2:
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                xcdVar3.D(rma.g(((rma) h9dVar.t.d()).a));
                break;
            default:
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                xcdVar4.w(rma.f(((rma) h9dVar.t.d()).a));
                break;
        }
        return woiVar;
    }
}
