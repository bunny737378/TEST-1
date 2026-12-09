package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class b9d extends qf7 implements gt5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ d9d u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9d(d9d d9dVar, byte b) {
        super(1);
        this.t = b;
        this.u = d9dVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.t;
        woi woiVar = woi.a;
        d9d d9dVar = this.u;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.D(rma.g(d9dVar.c()));
                xcdVar.w(rma.f(d9dVar.c()));
                break;
            default:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                xcdVar2.D(rma.g(((rma) d9dVar.t.d()).a));
                xcdVar2.w(rma.f(((rma) d9dVar.t.d()).a));
                break;
        }
        return woiVar;
    }
}
