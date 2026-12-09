package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lye extends ojg implements vt5 {
    public /* synthetic */ Throwable w;
    public final /* synthetic */ bze x;
    public final /* synthetic */ int y;
    public final /* synthetic */ v2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lye(bze bzeVar, int i, v2 v2Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.x = bzeVar;
        this.y = i;
        this.z = v2Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.y;
        v2 v2Var = this.z;
        lye lyeVar = new lye(this.x, i, v2Var, (ja3) obj3);
        lyeVar.w = (Throwable) obj2;
        woi woiVar = woi.a;
        lyeVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        nxe nxeVarA;
        Throwable th = this.w;
        d26.N(obj);
        bze bzeVar = this.x;
        ef8 ef8Var = bzeVar.Y;
        String str = bzeVar.F;
        String message = th.getMessage();
        int i = this.y;
        StringBuilder sbS = tb2.s("progress sheet: season ", i, " failed for ", str, ": ");
        sbS.append(message);
        leg.X0(ef8Var.a, null, sbS.toString(), false);
        n5g n5gVar = bzeVar.W;
        do {
            value = n5gVar.getValue();
            nxeVarA = (nxe) value;
            w0f w0fVar = nxeVarA.s0;
            if (w0fVar != null) {
                w0f w0fVar2 = w0fVar.a.containsKey(new Integer(i)) ? w0fVar : null;
                if (w0fVar2 != null) {
                    nxeVarA = nxe.a(nxeVarA, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, w0f.b(w0fVar2, w0fVar2.a.i(new Integer(i), new i9c(2, this.z)), null, null, null, 14), null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -65, 67108863);
                }
            }
        } while (!n5gVar.i(value, nxeVarA));
        return woi.a;
    }
}
