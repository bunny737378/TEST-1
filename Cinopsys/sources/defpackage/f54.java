package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f54 extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ o54 y;
    public final /* synthetic */ y9h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f54(o54 o54Var, y9h y9hVar, int i, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = o54Var;
        this.z = y9hVar;
        this.A = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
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
            case 11:
                break;
            case 12:
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
        }
        return ((f54) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 0);
            case 1:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 1);
            case 2:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 2);
            case 3:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 3);
            case 4:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 4);
            case 5:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 5);
            case 6:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 6);
            case 7:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 7);
            case 8:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 8);
            case 9:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 9);
            case 10:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 10);
            case 11:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 11);
            case 12:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 13);
            case 14:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 14);
            case 15:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 15);
            case 16:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 16);
            case 17:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 17);
            default:
                return new f54(this.y, this.z, this.A, ja3Var, (byte) 18);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = this.A;
        y9h y9hVar = this.z;
        o54 o54Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                w44 w44Var = o54Var.c;
                this.x = true;
                Object objT = i53.T(w44Var.j, new l44(w44Var, this.z, this.A, null, (byte) 0), this);
                return objT == jc3Var ? jc3Var : objT;
            case 1:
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
                w44 w44Var2 = o54Var.c;
                this.x = true;
                Object objE = w44.e(w44Var2, y9hVar, i, this);
                return objE == jc3Var ? jc3Var : objE;
            case 2:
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
                w44 w44Var3 = o54Var.c;
                this.x = true;
                Object objF = w44.f(w44Var3, y9hVar, i, this);
                return objF == jc3Var ? jc3Var : objF;
            case 3:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var4 = o54Var.c;
                this.x = true;
                Object objT2 = i53.T(w44Var4.j, new n44(w44Var4, this.z, this.A, null, (byte) 2), this);
                return objT2 == jc3Var ? jc3Var : objT2;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var5 = o54Var.c;
                this.x = true;
                Object objT3 = i53.T(w44Var5.j, new p44(w44Var5, y9hVar, i, null), this);
                return objT3 == jc3Var ? jc3Var : objT3;
            case 5:
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var6 = o54Var.c;
                this.x = true;
                Object objT4 = i53.T(w44Var6.j, new n44(w44Var6, this.z, this.A, null, (byte) 4), this);
                return objT4 == jc3Var ? jc3Var : objT4;
            case 6:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var7 = o54Var.c;
                this.x = true;
                Object objT5 = i53.T(w44Var7.j, new n44(w44Var7, this.z, this.A, null, (byte) 6), this);
                return objT5 == jc3Var ? jc3Var : objT5;
            case 7:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var8 = o54Var.c;
                this.x = true;
                Object objT6 = i53.T(w44Var8.j, new n44(w44Var8, this.z, this.A, null, (byte) 7), this);
                return objT6 == jc3Var ? jc3Var : objT6;
            case 8:
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var9 = o54Var.c;
                this.x = true;
                Object objT7 = i53.T(w44Var9.j, new n44(w44Var9, this.z, this.A, null, (byte) 8), this);
                return objT7 == jc3Var ? jc3Var : objT7;
            case 9:
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var10 = o54Var.c;
                this.x = true;
                Object objT8 = i53.T(w44Var10.j, new n44(w44Var10, this.z, this.A, null, (byte) 9), this);
                return objT8 == jc3Var ? jc3Var : objT8;
            case 10:
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var11 = o54Var.c;
                this.x = true;
                Object objT9 = i53.T(w44Var11.j, new l44(w44Var11, this.z, this.A, null, (byte) 1), this);
                return objT9 == jc3Var ? jc3Var : objT9;
            case 11:
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var12 = o54Var.c;
                this.x = true;
                Object objT10 = i53.T(w44Var12.j, new v44(w44Var12, y9hVar, i, null), this);
                return objT10 == jc3Var ? jc3Var : objT10;
            case 12:
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var13 = o54Var.c;
                this.x = true;
                Object objT11 = i53.T(w44Var13.j, new n44(w44Var13, this.z, this.A, null, (byte) 3), this);
                return objT11 == jc3Var ? jc3Var : objT11;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var14 = o54Var.c;
                this.x = true;
                Object objT12 = i53.T(w44Var14.j, new n44(w44Var14, this.z, this.A, null, (byte) 5), this);
                return objT12 == jc3Var ? jc3Var : objT12;
            case 14:
                boolean z15 = this.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var15 = o54Var.c;
                this.x = true;
                Object objT13 = i53.T(w44Var15.j, new n44(w44Var15, this.z, this.A, null, (byte) 11), this);
                return objT13 == jc3Var ? jc3Var : objT13;
            case 15:
                boolean z16 = this.x;
                if (z16) {
                    if (z16) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var16 = o54Var.c;
                this.x = true;
                Object objT14 = i53.T(w44Var16.j, new t44(w44Var16, this.z, 10, this.A, null, (byte) 0), this);
                return objT14 == jc3Var ? jc3Var : objT14;
            case 16:
                boolean z17 = this.x;
                if (z17) {
                    if (z17) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var17 = o54Var.c;
                this.x = true;
                Object objT15 = i53.T(w44Var17.j, new t44(w44Var17, this.z, 10, this.A, null, (byte) 1), this);
                return objT15 == jc3Var ? jc3Var : objT15;
            case 17:
                boolean z18 = this.x;
                if (z18) {
                    if (z18) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var18 = o54Var.c;
                this.x = true;
                Object objT16 = i53.T(w44Var18.j, new n44(w44Var18, this.z, this.A, null, (byte) 10), this);
                return objT16 == jc3Var ? jc3Var : objT16;
            default:
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w44 w44Var19 = o54Var.c;
                this.x = true;
                Object objT17 = i53.T(w44Var19.j, new u44(w44Var19, y9hVar, i, null), this);
                return objT17 == jc3Var ? jc3Var : objT17;
        }
    }
}
