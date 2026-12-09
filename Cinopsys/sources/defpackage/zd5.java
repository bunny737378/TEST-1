package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zd5 extends ojg implements ut5 {
    public boolean w;
    public byte x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ce5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd5(ce5 ce5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = ce5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((zd5) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        zd5 zd5Var = new zd5(this.z, ja3Var);
        zd5Var.y = obj;
        return zd5Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z;
        hc3 hc3Var = (hc3) this.y;
        byte b = this.x;
        ja3 ja3Var = null;
        ce5 ce5Var = this.z;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                bg9 bg9Var = ce5Var.d.b;
                this.y = hc3Var;
                this.x = (byte) 1;
                obj = bf3.v(bg9Var, this);
                if (obj != jc3Var) {
                }
                return jc3Var;
            }
            if (b == 1) {
                d26.N(obj);
            } else {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.w;
                d26.N(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            ce5Var.a(z);
            uyk uykVar = ce5Var.b.a;
            uykVar.getClass();
            uykVar.c(new hxk(uykVar, bool));
            i53.A(hc3Var, null, null, new x40(ce5Var, ja3Var, (byte) 4), 3);
            return woi.a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            xrb xrbVar = ce5Var.d.c;
            this.y = hc3Var;
            this.w = zBooleanValue;
            this.x = (byte) 2;
            Object objV = bf3.v(xrbVar, this);
            if (objV != jc3Var) {
                obj = objV;
                z = zBooleanValue;
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ce5Var.a(z);
                uyk uykVar2 = ce5Var.b.a;
                uykVar2.getClass();
                uykVar2.c(new hxk(uykVar2, bool2));
                i53.A(hc3Var, null, null, new x40(ce5Var, ja3Var, (byte) 4), 3);
                return woi.a;
            }
            return jc3Var;
        } catch (Exception e) {
            leg.g0(ce5Var.g.a, "Failed to initialize Firebase preferences", e);
        }
    }
}
