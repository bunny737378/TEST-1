package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class br extends ojg implements vt5 {
    public final /* synthetic */ l1d A;
    public final /* synthetic */ float B;
    public l1d w;
    public boolean x;
    public /* synthetic */ ir y;
    public final /* synthetic */ dr z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(dr drVar, l1d l1dVar, float f, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = drVar;
        this.A = l1dVar;
        this.B = f;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        l1d l1dVar = this.A;
        float f = this.B;
        br brVar = new br(this.z, l1dVar, f, (ja3) obj3);
        brVar.y = (ir) obj;
        return brVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        l1d l1dVar;
        ir irVar = this.y;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            dr drVar = this.z;
            ar arVar = new ar(drVar, irVar, (byte) 0);
            bg5 bg5Var = drVar.f0;
            if (bg5Var == null) {
                e77.X("resolvedFlingBehavior");
                throw null;
            }
            this.y = null;
            l1d l1dVar2 = this.A;
            this.w = l1dVar2;
            this.x = true;
            obj = bg5Var.a(arVar, this.B, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
            l1dVar = l1dVar2;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l1dVar = this.w;
            d26.N(obj);
        }
        l1dVar.q = ((Number) obj).floatValue();
        return woi.a;
    }
}
