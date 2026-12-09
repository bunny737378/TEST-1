package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h0a extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ l0a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0a(l0a l0aVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = l0aVar;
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
        return ((h0a) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        l0a l0aVar = this.y;
        switch (b) {
            case 0:
                return new h0a(l0aVar, ja3Var, (byte) 0);
            default:
                return new h0a(l0aVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        l0a l0aVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                boolean z = l0aVar.B;
                w6j w6jVar = l0aVar.k;
                if (z) {
                    String str = l0aVar.z;
                    this.x = (byte) 1;
                    if (w6jVar.G(str, 1, 1, true, this) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    String str2 = l0aVar.z;
                    this.x = (byte) 2;
                    if (w6jVar.J(this, str2, true) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            default:
                byte b3 = this.x;
                if (b3 != 0) {
                    if (b3 == 1 || b3 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str3 = l0aVar.z;
                boolean z2 = l0aVar.B;
                lxc lxcVar = l0aVar.j;
                if (z2) {
                    this.x = (byte) 1;
                    if (lxcVar.C(this, str3, true) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    this.x = (byte) 2;
                    if (lxcVar.z(this, str3, true) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
        }
    }
}
