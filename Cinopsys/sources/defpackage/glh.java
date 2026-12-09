package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class glh extends ojg implements vt5 {
    public /* synthetic */ ip6 A;
    public final /* synthetic */ ulh B;
    public ln6 w;
    public long x;
    public byte y;
    public /* synthetic */ t8e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glh(ulh ulhVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.B = ulhVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        glh glhVar = new glh(this.B, (ja3) obj3);
        glhVar.z = (t8e) obj;
        glhVar.A = (ip6) obj2;
        return glhVar.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        long j;
        ln6 ln6Var;
        t8e t8eVar = this.z;
        ip6 ip6Var = this.A;
        byte b = this.y;
        ulh ulhVar = this.B;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            this.z = t8eVar;
            this.A = ip6Var;
            this.y = (byte) 1;
            obj = ulhVar.a(this);
            if (obj != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
        } else {
            if (b != 2) {
                if (b != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ln6 ln6Var2 = this.w;
                d26.N(obj);
                return ln6Var2;
            }
            j = this.x;
            d26.N(obj);
        }
        ln6Var = (ln6) obj;
        if (e77.i(ln6Var.d().a().e("X-Cinopsys-Cache"), "hit")) {
            this.z = null;
            this.A = null;
            this.w = ln6Var;
            this.x = j;
            this.y = (byte) 3;
            if (ulhVar.b(j, this) == jc3Var) {
                return jc3Var;
            }
        }
        return ln6Var;
        long jLongValue = ((Number) obj).longValue();
        this.z = null;
        this.A = null;
        this.x = jLongValue;
        this.y = (byte) 2;
        obj = t8eVar.q.a(ip6Var, this);
        if (obj != jc3Var) {
            j = jLongValue;
            ln6Var = (ln6) obj;
            if (e77.i(ln6Var.d().a().e("X-Cinopsys-Cache"), "hit")) {
                this.z = null;
                this.A = null;
                this.w = ln6Var;
                this.x = j;
                this.y = (byte) 3;
                if (ulhVar.b(j, this) == jc3Var) {
                }
            }
            return ln6Var;
        }
        return jc3Var;
    }
}
