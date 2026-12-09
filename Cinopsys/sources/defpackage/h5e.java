package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h5e extends ojg implements gt5 {
    public final /* synthetic */ qgi A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ o5e y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h5e(o5e o5eVar, Object obj, qgi qgiVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = o5eVar;
        this.z = obj;
        this.A = qgiVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((h5e) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new h5e(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new h5e(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        float f;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    lg0 lg0Var = new lg0((Object) this.y, this.z, (Object) this.A, (ja3) null, (byte) 15);
                    this.x = true;
                    return bv3.q(this, lg0Var) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                o5e o5eVar = this.y;
                f4b f4bVar = o5eVar.t;
                boolean z2 = this.x;
                qgi qgiVar = this.A;
                if (!z2) {
                    d26.N(obj);
                    o5eVar.c0();
                    o5eVar.E = Long.MIN_VALUE;
                    o5eVar.i0(0.0f);
                    Object value = o5eVar.u.getValue();
                    Object obj2 = this.z;
                    if (e77.i(obj2, value)) {
                        f = -4.0f;
                    } else {
                        f = e77.i(obj2, f4bVar.getValue()) ? -5.0f : -3.0f;
                    }
                    qgiVar.s(obj2);
                    qgiVar.o(0L);
                    f4bVar.setValue(obj2);
                    o5eVar.i0(0.0f);
                    o5eVar.x(obj2);
                    qgiVar.k(f);
                    if (f == -3.0f) {
                        this.x = true;
                        if (o5eVar.m0(this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                qgiVar.j();
                return woiVar;
        }
    }
}
