package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kyf extends ojg implements ut5 {
    public final /* synthetic */ nyf A;
    public final /* synthetic */ float B;
    public final /* synthetic */ gt5 C;
    public final /* synthetic */ hqd D;
    public float w;
    public float x;
    public l1d y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kyf(nyf nyfVar, float f, gt5 gt5Var, hqd hqdVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = nyfVar;
        this.B = f;
        this.C = gt5Var;
        this.D = hqdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((kyf) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new kyf(this.A, this.B, this.C, this.D, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        float fA;
        Object objD;
        float f;
        l1d l1dVar;
        nyf nyfVar = this.A;
        qyf qyfVar = nyfVar.a;
        byte b = this.z;
        gt5 gt5Var = this.C;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            ev3 ev3Var = nyfVar.b;
            float f2 = this.B;
            float fN = qgl.n(ev3Var, 0.0f, f2);
            fA = qyfVar.a(f2, fN);
            if (Float.isNaN(fA)) {
                m17.c("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            l1d l1dVar2 = new l1d();
            float fSignum = Math.signum(f2) * Math.abs(fA);
            l1dVar2.q = fSignum;
            gt5Var.j(new Float(fSignum));
            float f3 = l1dVar2.q;
            jyf jyfVar = new jyf(l1dVar2, gt5Var, (byte) 0);
            this.y = l1dVar2;
            this.w = fN;
            this.x = fA;
            this.z = (byte) 1;
            objD = nyfVar.d(this.D, f3, this.B, jyfVar, this);
            if (objD != jc3Var) {
                f = fN;
                l1dVar = l1dVar2;
            }
        }
        if (b != 1) {
            if (b == 2) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        float f4 = this.x;
        f = this.w;
        l1dVar = this.y;
        d26.N(obj);
        fA = f4;
        objD = obj;
        c30 c30Var = (c30) objD;
        float fB = qyfVar.b(((Number) c30Var.b()).floatValue());
        if (Float.isNaN(fB)) {
            m17.c("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        l1dVar.q = fB;
        c30 c30VarX = leg.X(c30Var, 0.0f, 0.0f, 30);
        id5 id5Var = nyfVar.c;
        jyf jyfVar2 = new jyf(l1dVar, gt5Var, (byte) 1);
        this.y = null;
        this.w = f;
        this.x = fA;
        this.z = (byte) 2;
        Object objH = bv3.h(this.D, fB, fB, c30VarX, id5Var, jyfVar2, this);
        return objH == jc3Var ? jc3Var : objH;
    }
}
