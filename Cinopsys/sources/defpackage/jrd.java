package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jrd extends ojg implements ut5 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ nrd C;
    public final /* synthetic */ n1d D;
    public final /* synthetic */ long E;
    public nrd w;
    public nrd x;
    public n1d y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrd(nrd nrdVar, n1d n1dVar, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = nrdVar;
        this.D = n1dVar;
        this.E = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((jrd) v((ja3) obj2, (krd) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        jrd jrdVar = new jrd(this.C, this.D, this.E, ja3Var);
        jrdVar.B = obj;
        return jrdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        nrd nrdVar;
        n1d n1dVar;
        nrd nrdVar2;
        long j;
        krd krdVar = (krd) this.B;
        boolean z = this.A;
        dsa dsaVar = dsa.t;
        byte b = 1;
        if (!z) {
            d26.N(obj);
            nrdVar = this.C;
            ar arVar = new ar(nrdVar, krdVar, b);
            bg5 bg5Var = nrdVar.c;
            n1d n1dVar2 = this.D;
            long j2 = n1dVar2.q;
            dsa dsaVar2 = nrdVar.d;
            long j3 = this.E;
            float fE = nrdVar.e(dsaVar2 == dsaVar ? qxi.d(j3) : qxi.e(j3));
            this.B = null;
            this.w = nrdVar;
            this.x = nrdVar;
            this.y = n1dVar2;
            this.z = j2;
            this.A = true;
            obj = bg5Var.a(arVar, fE, this);
            jc3 jc3Var = jc3.q;
            if (obj == jc3Var) {
                return jc3Var;
            }
            n1dVar = n1dVar2;
            nrdVar2 = nrdVar;
            j = j2;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.z;
            n1dVar = this.y;
            nrdVar = this.x;
            nrdVar2 = this.w;
            d26.N(obj);
        }
        float fE2 = nrdVar2.e(((Number) obj).floatValue());
        n1dVar.q = nrdVar.d == dsaVar ? qxi.b(j, fE2, 0.0f, 2) : qxi.b(j, 0.0f, fE2, 1);
        return woi.a;
    }
}
