package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class p72 extends ojg implements vt5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ byte w = 0;
    public byte x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p72(zh2 zh2Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.A = zh2Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                p72 p72Var = new p72(3, (ja3) obj3);
                p72Var.z = (sg5) obj;
                p72Var.A = (ze) obj2;
                return p72Var.x(woiVar);
            default:
                p72 p72Var2 = new p72((zh2) this.A, (ja3) obj3);
                p72Var2.y = (t8e) obj;
                p72Var2.z = (ip6) obj2;
                return p72Var2.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Long l;
        long jLongValue;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                sg5 sg5Var = (sg5) this.z;
                ze zeVar = (ze) this.A;
                byte b2 = this.x;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            l = (Long) this.y;
                            d26.N(obj);
                            jLongValue = l.longValue();
                            this.z = sg5Var;
                            this.A = null;
                            this.y = null;
                            this.x = (byte) 3;
                            if (bf3.p(jLongValue, this) == jc3Var) {
                                return jc3Var;
                            }
                        } else if (b2 == 3) {
                            d26.N(obj);
                        } else if (b2 != 4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        this.z = null;
                        this.A = null;
                        this.y = null;
                        this.x = (byte) 4;
                        if (sg5Var.m(null, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    d26.N(obj);
                } else {
                    d26.N(obj);
                    if (zeVar != null) {
                        long jA = zeVar.a();
                        gu3 gu3Var = gu3.a;
                        l = new Long(jA - gu3.A());
                    } else {
                        l = null;
                    }
                    if (zeVar == null || l == null || l.longValue() <= 0) {
                        this.z = null;
                        this.A = null;
                        this.y = null;
                        this.x = (byte) 1;
                        if (sg5Var.m(null, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        this.z = sg5Var;
                        this.A = null;
                        this.y = l;
                        this.x = (byte) 2;
                        if (sg5Var.m(zeVar, this) == jc3Var) {
                            return jc3Var;
                        }
                        jLongValue = l.longValue();
                        this.z = sg5Var;
                        this.A = null;
                        this.y = null;
                        this.x = (byte) 3;
                        if (bf3.p(jLongValue, this) == jc3Var) {
                            return jc3Var;
                        }
                        this.z = null;
                        this.A = null;
                        this.y = null;
                        this.x = (byte) 4;
                        if (sg5Var.m(null, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                }
                return woi.a;
            default:
                t8e t8eVar = (t8e) this.y;
                ip6 ip6Var = (ip6) this.z;
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    this.y = t8eVar;
                    this.z = ip6Var;
                    this.x = (byte) 1;
                    obj = t8eVar.q.a(ip6Var, this);
                    if (obj != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ln6 ln6Var = (ln6) obj;
                if (!ep6.a.contains(ln6Var.c().g())) {
                    return ln6Var;
                }
                jn6 jn6Var = ((zh2) this.A).a;
                this.y = null;
                this.z = null;
                this.x = (byte) 2;
                Object objA = ep6.a(t8eVar, ip6Var, ln6Var, jn6Var, this);
                if (objA != jc3Var) {
                    return objA;
                }
                return jc3Var;
        }
    }

    public /* synthetic */ p72(int i, ja3 ja3Var) {
        super(i, ja3Var);
    }
}
