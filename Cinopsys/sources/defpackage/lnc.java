package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lnc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qnc y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lnc(qnc qncVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qncVar;
        this.z = str;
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((lnc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new lnc(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new lnc(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new lnc(this.y, this.z, ja3Var, (byte) 2);
            case 3:
                return new lnc(this.y, this.z, ja3Var, (byte) 3);
            case 4:
                return new lnc(this.y, this.z, ja3Var, (byte) 4);
            case 5:
                return new lnc(this.y, this.z, ja3Var, (byte) 5);
            case 6:
                return new lnc(this.y, this.z, ja3Var, (byte) 6);
            case 7:
                return new lnc(this.y, this.z, ja3Var, (byte) 7);
            case 8:
                return new lnc(this.y, this.z, ja3Var, (byte) 8);
            case 9:
                return new lnc(this.y, this.z, ja3Var, (byte) 9);
            case 10:
                return new lnc(this.y, this.z, ja3Var, (byte) 10);
            default:
                return new lnc(this.y, this.z, ja3Var, (byte) 11);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        mni mniVar = mni.a;
        nni nniVar = nni.a;
        qni qniVar = qni.a;
        pni pniVar = pni.a;
        oni oniVar = oni.a;
        Object obj2 = woi.a;
        String str = this.z;
        jc3 jc3Var = jc3.q;
        qnc qncVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        ll2 ll2Var = qncVar.e;
                        this.x = true;
                        if (ll2Var.f(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused) {
                    qncVar.A(mniVar);
                    return obj2;
                }
            case 1:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        k65 k65Var = qncVar.d;
                        this.x = true;
                        if (k65Var.n(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused2) {
                    qncVar.A(nniVar);
                    return obj2;
                }
            case 2:
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        w6j w6jVar = qncVar.g;
                        this.x = true;
                        if (w6jVar.J(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused3) {
                    qncVar.A(oniVar);
                    return obj2;
                }
            case 3:
                boolean z4 = this.x;
                try {
                    if (!z4) {
                        d26.N(obj);
                        x7j x7jVar = qncVar.c;
                        this.x = true;
                        if (x7jVar.g(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused4) {
                    qncVar.A(qniVar);
                    return obj2;
                }
            case 4:
                boolean z5 = this.x;
                try {
                    if (!z5) {
                        d26.N(obj);
                        lxc lxcVar = qncVar.f;
                        this.x = true;
                        if (lxcVar.z(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused5) {
                    qncVar.A(pniVar);
                    return obj2;
                }
            case 5:
                boolean z6 = this.x;
                try {
                    if (!z6) {
                        d26.N(obj);
                        ll2 ll2Var2 = qncVar.e;
                        this.x = true;
                        if (ll2Var2.g(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z6) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused6) {
                    qncVar.A(mniVar);
                    return obj2;
                }
            case 6:
                boolean z7 = this.x;
                try {
                    if (!z7) {
                        d26.N(obj);
                        k65 k65Var2 = qncVar.d;
                        this.x = true;
                        if (k65Var2.o(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z7) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused7) {
                    qncVar.A(nniVar);
                    return obj2;
                }
            case 7:
                boolean z8 = this.x;
                try {
                    if (!z8) {
                        d26.N(obj);
                        x7j x7jVar2 = qncVar.c;
                        this.x = true;
                        if (x7jVar2.h(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z8) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused8) {
                    qncVar.A(qniVar);
                    return obj2;
                }
            case 8:
                boolean z9 = this.x;
                try {
                    if (!z9) {
                        d26.N(obj);
                        lxc lxcVar2 = qncVar.f;
                        this.x = true;
                        if (lxcVar2.C(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z9) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused9) {
                    qncVar.A(pniVar);
                    return obj2;
                }
            case 9:
                boolean z10 = this.x;
                try {
                    if (!z10) {
                        d26.N(obj);
                        vd6 vd6Var = qncVar.k;
                        this.x = true;
                        if (vd6Var.s(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z10) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused10) {
                    qncVar.A(rni.a);
                    return obj2;
                }
            case 10:
                boolean z11 = this.x;
                try {
                    if (!z11) {
                        d26.N(obj);
                        vd6 vd6Var2 = qncVar.k;
                        this.x = true;
                        Object objT = i53.T(vd6Var2.k, new kg0(vd6Var2, str, true, (ja3) null), this);
                        if (objT != jc3Var) {
                            objT = obj2;
                        }
                        if (objT == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z11) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused11) {
                    qncVar.A(tni.a);
                    return obj2;
                }
            default:
                boolean z12 = this.x;
                try {
                    if (!z12) {
                        d26.N(obj);
                        w6j w6jVar2 = qncVar.g;
                        this.x = true;
                        if (w6jVar2.V(this, str, true) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z12) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception unused12) {
                    qncVar.A(oniVar);
                    return obj2;
                }
        }
    }
}
