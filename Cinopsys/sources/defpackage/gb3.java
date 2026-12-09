package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gb3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ omb y;
    public final /* synthetic */ o0h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gb3(omb ombVar, o0h o0hVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ombVar;
        this.z = o0hVar;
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
            case 1:
                break;
        }
        return ((gb3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new gb3(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new gb3(this.y, this.z, ja3Var, (byte) 1);
            default:
                return new gb3(this.y, this.z, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        omb ombVar = this.y;
        final o0h o0hVar = this.z;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        final byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    if (gk7.p(ombVar, o0hVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    Object objV = zr4.v(ombVar, new xm1(o0hVar, ja3Var, (byte) 2), this);
                    if (objV != jc3Var) {
                        objV = woiVar;
                    }
                    if (objV == jc3Var) {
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
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    final byte b3 = 0;
                    Object objS = yy1.S(this.y, new bg8(o0hVar, b3), new et5() { // from class: cg8
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b3;
                            woi woiVar2 = woi.a;
                            o0h o0hVar2 = o0hVar;
                            switch (b4) {
                                case 0:
                                    o0hVar2.b();
                                    break;
                                default:
                                    o0hVar2.onCancel();
                                    break;
                            }
                            return woiVar2;
                        }
                    }, new et5() { // from class: cg8
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b2;
                            woi woiVar2 = woi.a;
                            o0h o0hVar2 = o0hVar;
                            switch (b4) {
                                case 0:
                                    o0hVar2.b();
                                    break;
                                default:
                                    o0hVar2.onCancel();
                                    break;
                            }
                            return woiVar2;
                        }
                    }, new om5(o0hVar, (byte) 6), this);
                    if (objS != jc3Var) {
                        objS = woiVar;
                    }
                    if (objS == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
