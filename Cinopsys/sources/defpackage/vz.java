package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vz extends ojg implements gt5 {
    public final /* synthetic */ yz w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz(yz yzVar, Object obj, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = yzVar;
        this.x = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        vz vzVar = (vz) t((ja3) obj);
        woi woiVar = woi.a;
        vzVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new vz(this.w, this.x, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        d26.N(obj);
        yz yzVar = this.w;
        yzVar.c();
        Object objB = yzVar.b(this.x);
        yzVar.d.t.setValue(objB);
        yzVar.f.setValue(objB);
        return woi.a;
    }
}
