package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dma extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ nma y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dma(nma nmaVar, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = nmaVar;
        this.z = str;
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
        return ((dma) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new dma(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new dma(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objM0;
        ya8 ya8Var;
        utg utgVar;
        utg utgVar2;
        Object objM1;
        byte b = this.w;
        byte b2 = 6;
        Object obj2 = woi.a;
        byte b3 = 28;
        jc3 jc3Var = jc3.q;
        nma nmaVar = this.y;
        String str = this.z;
        byte b4 = 4;
        byte b5 = 5;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                byte b6 = this.x;
                if (b6 == 0) {
                    d26.N(obj);
                    utg utgVar3 = nmaVar.e;
                    this.x = (byte) 1;
                    if (leg.M0(this, new bu4(str, ja3Var, b5), utgVar3.a, false, true) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b6 == 1) {
                    d26.N(obj);
                } else {
                    if (b6 == 2) {
                        d26.N(obj);
                        ob8 ob8Var = nmaVar.d;
                        this.x = (byte) 3;
                        objM0 = leg.M0(this, new pu4(str, ja3Var, b3), ob8Var.a, false, true);
                        if (objM0 != jc3Var) {
                            objM0 = obj2;
                        }
                        if (objM0 != jc3Var) {
                        }
                        return jc3Var;
                    }
                    if (b6 != 3) {
                        if (b6 == 4) {
                            d26.N(obj);
                            return obj2;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ya8Var = nmaVar.c;
                this.x = (byte) 4;
                if (ya8Var.a(str, this) != jc3Var) {
                    return obj2;
                }
                return jc3Var;
                utg utgVar4 = nmaVar.e;
                this.x = (byte) 2;
                if (leg.M0(this, new bu4(str, ja3Var, b2), utgVar4.a, false, true) != jc3Var) {
                    ob8 ob8Var2 = nmaVar.d;
                    this.x = (byte) 3;
                    objM0 = leg.M0(this, new pu4(str, ja3Var, b3), ob8Var2.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = obj2;
                    }
                    if (objM0 != jc3Var) {
                        ya8Var = nmaVar.c;
                        this.x = (byte) 4;
                        if (ya8Var.a(str, this) != jc3Var) {
                            return obj2;
                        }
                    }
                }
                return jc3Var;
            default:
                byte b7 = this.x;
                if (b7 == 0) {
                    d26.N(obj);
                    ob8 ob8Var3 = nmaVar.d;
                    this.x = (byte) 1;
                    Object objM2 = leg.M0(this, new pu4(str, ja3Var, b3), ob8Var3.a, false, true);
                    if (objM2 == jc3Var) {
                        obj2 = objM2;
                    }
                    if (obj2 != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b7 == 1) {
                    d26.N(obj);
                } else {
                    if (b7 == 2) {
                        d26.N(obj);
                        utgVar = nmaVar.e;
                        this.x = (byte) 3;
                        if (leg.M0(this, new bu4(str, ja3Var, b4), utgVar.a, false, true) != jc3Var) {
                            utgVar2 = nmaVar.e;
                            this.x = (byte) 4;
                            if (leg.M0(this, new bu4(str, ja3Var, b5), utgVar2.a, false, true) != jc3Var) {
                            }
                        }
                        return jc3Var;
                    }
                    if (b7 == 3) {
                        d26.N(obj);
                        utgVar2 = nmaVar.e;
                        this.x = (byte) 4;
                        if (leg.M0(this, new bu4(str, ja3Var, b5), utgVar2.a, false, true) != jc3Var) {
                        }
                        return jc3Var;
                    }
                    if (b7 != 4) {
                        if (b7 == 5) {
                            d26.N(obj);
                            return obj;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                utg utgVar5 = nmaVar.e;
                this.x = (byte) 5;
                objM1 = leg.M0(this, new bu4(str, ja3Var, b2), utgVar5.a, false, true);
                if (objM1 != jc3Var) {
                    return objM1;
                }
                return jc3Var;
                ya8 ya8Var2 = nmaVar.c;
                this.x = (byte) 2;
                if (ya8Var2.a(str, this) != jc3Var) {
                    utgVar = nmaVar.e;
                    this.x = (byte) 3;
                    if (leg.M0(this, new bu4(str, ja3Var, b4), utgVar.a, false, true) != jc3Var) {
                        utgVar2 = nmaVar.e;
                        this.x = (byte) 4;
                        if (leg.M0(this, new bu4(str, ja3Var, b5), utgVar2.a, false, true) != jc3Var) {
                            utg utgVar6 = nmaVar.e;
                            this.x = (byte) 5;
                            objM1 = leg.M0(this, new bu4(str, ja3Var, b2), utgVar6.a, false, true);
                            if (objM1 != jc3Var) {
                                return objM1;
                            }
                        }
                    }
                }
                return jc3Var;
        }
    }
}
