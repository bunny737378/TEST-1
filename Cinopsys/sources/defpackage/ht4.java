package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ht4 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ l7k z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ht4(l7k l7kVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = l7kVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ht4) v((ja3) obj2, (jv1) obj)).x(woiVar);
            case 1:
                return ((ht4) v((ja3) obj2, (s0a) obj)).x(woiVar);
            default:
                return ((ht4) v((ja3) obj2, (k3b) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ht4 ht4Var = new ht4(this.z, ja3Var, (byte) 0);
                ht4Var.y = obj;
                return ht4Var;
            case 1:
                ht4 ht4Var2 = new ht4(this.z, ja3Var, (byte) 1);
                ht4Var2.y = obj;
                return ht4Var2;
            default:
                ht4 ht4Var3 = new ht4(this.z, ja3Var, (byte) 2);
                ht4Var3.y = obj;
                return ht4Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String strN;
        byte b = this.w;
        l7k l7kVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                jv1 jv1Var = (jv1) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wh9 wh9Var = wh9.u;
                Integer num = jv1Var.b;
                String str = jv1Var.a;
                String str2 = jv1Var.p;
                this.y = null;
                this.x = true;
                l7k l7kVar2 = this.z;
                Object objA = l7kVar2.a(wh9Var, num, str, str2, l7kVar2.i, l7kVar2.j, this);
                return objA == jc3Var ? jc3Var : objA;
            case 1:
                s0a s0aVar = (s0a) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str3 = s0aVar.w;
                if (str3 == null && (str3 = s0aVar.l) == null) {
                    str3 = s0aVar.v;
                }
                if (str3 == null) {
                    strN = "";
                } else {
                    strN = gu3.s(str3) ? null : gu3.n(str3);
                    if (strN == null) {
                        strN = "";
                    }
                }
                this.y = null;
                this.x = true;
                Object objF = gk7.F(l7kVar, s0aVar, strN, true, this);
                return objF == jc3Var ? jc3Var : objF;
            default:
                k3b k3bVar = (k3b) this.y;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                s0a s0aVar2 = (s0a) k3bVar.q;
                String str4 = (String) k3bVar.t;
                str4.getClass();
                String strN2 = gu3.s(str4) ? null : gu3.n(str4);
                if (strN2 != null) {
                    str4 = strN2;
                }
                this.y = null;
                this.x = true;
                Object objF2 = gk7.F(l7kVar, s0aVar2, str4, false, this);
                return objF2 == jc3Var ? jc3Var : objF2;
        }
    }
}
