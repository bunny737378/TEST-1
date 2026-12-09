package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t3h extends ojg implements vt5 {
    public final /* synthetic */ s3h A;
    public boolean w;
    public /* synthetic */ mqb x;
    public /* synthetic */ long y;
    public final /* synthetic */ c3a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3h(c3a c3aVar, s3h s3hVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = c3aVar;
        this.A = s3hVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        long j = ((rma) obj2).a;
        t3h t3hVar = new t3h(this.z, this.A, (ja3) obj3);
        t3hVar.x = (mqb) obj;
        t3hVar.y = j;
        return t3hVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        mqb mqbVar = this.x;
        long j = this.y;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            c3a c3aVar = this.z;
            if (c3aVar != null) {
                zh8 zh8Var = new zh8(mqbVar, this.A, j, c3aVar, null);
                this.x = null;
                this.y = j;
                this.w = true;
                Object objQ = bv3.q(this, zh8Var);
                jc3 jc3Var = jc3.q;
                if (objQ == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
