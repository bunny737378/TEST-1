package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f62 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ m62 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f62(m62 m62Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = m62Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((f62) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new f62(this.y, ja3Var, (byte) 0);
            default:
                return new f62(this.y, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object value;
        Object objB;
        Object value2;
        v82 v82Var;
        Throwable thA;
        Object value3;
        byte b = this.w;
        m62 m62Var = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    n5g n5gVar = m62Var.f;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, v82.a((v82) value, null, null, null, false, false, false, true, null, null, null, null, null, null, 8127)));
                    d82 d82Var = m62Var.b;
                    l82 l82Var = ((v82) m62Var.f.getValue()).l;
                    this.x = true;
                    objB = d82Var.b(l82Var, this);
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB = ((dcd) obj).q;
                }
                Object obj2 = objB;
                if (obj2 instanceof acd) {
                    n5g n5gVar2 = m62Var.f;
                    do {
                        value2 = n5gVar2.getValue();
                        v82Var = (v82) value2;
                        thA = dcd.a(obj2);
                    } while (!n5gVar2.i(value2, v82.a(v82Var, null, null, null, false, false, false, false, null, null, null, null, null, thA != null ? gk7.L(thA) : new xd9("Could not cancel check-in"), 4031)));
                } else {
                    n5g n5gVar3 = m62Var.f;
                    do {
                        value3 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value3, v82.a(m62.b((v82) value3, null), null, null, null, false, false, false, false, null, null, null, null, null, null, 8123)));
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    d82 d82Var2 = m62Var.b;
                    this.x = true;
                    Object objB2 = d82Var2.c.b(this);
                    if (objB2 != jc3Var) {
                        objB2 = woiVar;
                    }
                    if (objB2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
