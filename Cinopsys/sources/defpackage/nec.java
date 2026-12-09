package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nec extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yec y;
    public final /* synthetic */ z2c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nec(yec yecVar, z2c z2cVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yecVar;
        this.z = z2cVar;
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
            case 11:
                break;
            case 12:
                break;
        }
        return ((nec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new nec(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new nec(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new nec(this.y, this.z, ja3Var, (byte) 2);
            case 3:
                return new nec(this.y, this.z, ja3Var, (byte) 3);
            case 4:
                return new nec(this.y, this.z, ja3Var, (byte) 4);
            case 5:
                return new nec(this.y, this.z, ja3Var, (byte) 5);
            case 6:
                return new nec(this.y, this.z, ja3Var, (byte) 6);
            case 7:
                return new nec(this.y, this.z, ja3Var, (byte) 7);
            case 8:
                return new nec(this.y, this.z, ja3Var, (byte) 8);
            case 9:
                return new nec(this.y, this.z, ja3Var, (byte) 9);
            case 10:
                return new nec(this.y, this.z, ja3Var, (byte) 10);
            case 11:
                return new nec(this.y, this.z, ja3Var, (byte) 11);
            case 12:
                return new nec(this.y, this.z, ja3Var, (byte) 12);
            default:
                return new nec(this.y, this.z, ja3Var, (byte) 13);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str;
        byte b = this.w;
        String str2 = "watching";
        String str3 = "watchlist";
        woi woiVar = woi.a;
        z2c z2cVar = this.z;
        yec yecVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    q6c q6cVar = yecVar.h;
                    int iOrdinal = ((qzb) z2cVar).a.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            str3 = "watched";
                        } else if (iOrdinal == 2) {
                            str3 = "calendar";
                        } else if (iOrdinal == 3) {
                            str3 = "dropped";
                        } else {
                            qp3.c();
                        }
                    }
                    this.x = true;
                    return q6cVar.B(str3, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    q6c q6cVar2 = yecVar.h;
                    int iOrdinal2 = ((vzb) z2cVar).a.ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 == 1) {
                            str2 = "watchlist";
                        } else if (iOrdinal2 == 2) {
                            str2 = "watched";
                        } else if (iOrdinal2 == 3) {
                            str2 = "calendar";
                        } else if (iOrdinal2 == 4) {
                            str2 = "dropped";
                        } else {
                            qp3.c();
                        }
                    }
                    this.x = true;
                    return q6cVar2.L(str2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    q6c q6cVar3 = yecVar.h;
                    int iOrdinal3 = ((hzb) z2cVar).a.ordinal();
                    if (iOrdinal3 != 0) {
                        if (iOrdinal3 == 1) {
                            str2 = "watchlist";
                        } else if (iOrdinal3 == 2) {
                            str2 = "watched";
                        } else if (iOrdinal3 == 3) {
                            str2 = "calendar";
                        } else if (iOrdinal3 == 4) {
                            str2 = "dropped";
                        } else {
                            qp3.c();
                        }
                    }
                    this.x = true;
                    return q6cVar3.l(str2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    q6c q6cVar4 = yecVar.h;
                    int iOrdinal4 = ((mzb) z2cVar).a.ordinal();
                    if (iOrdinal4 == 0) {
                        str = "movies";
                    } else if (iOrdinal4 == 1) {
                        str = "shows";
                    } else if (iOrdinal4 == 2) {
                        str = "anime";
                    } else if (iOrdinal4 == 3) {
                        str = "lists";
                    } else {
                        qp3.c();
                    }
                    this.x = true;
                    return q6cVar4.t(str, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                q6c q6cVar5 = yecVar.h;
                String strName = ((lzb) z2cVar).a.name();
                i1g i1gVar = ((lcc) yecVar.R.getValue()).R0.b;
                this.x = true;
                return q6cVar5.G(strName, i1gVar, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    q6c q6cVar6 = yecVar.h;
                    int iOrdinal5 = ((pzb) z2cVar).a.ordinal();
                    if (iOrdinal5 != 0) {
                        if (iOrdinal5 == 1) {
                            str3 = "watched";
                        } else if (iOrdinal5 == 2) {
                            str3 = "calendar";
                        } else if (iOrdinal5 == 3) {
                            str3 = "dropped";
                        } else {
                            qp3.c();
                        }
                    }
                    this.x = true;
                    return q6cVar6.B(str3, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z6) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    g38 g38Var = yecVar.t;
                    String str4 = ((r2c) z2cVar).a;
                    this.x = true;
                    return g38Var.s(str4, this) == jc3Var ? jc3Var : woiVar;
                }
                if (!z7) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Object obj2 = ((dcd) obj).q;
                return woiVar;
            case 7:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                mmd mmdVar = yecVar.v;
                String str5 = ((o0c) z2cVar).a;
                this.x = true;
                return mmdVar.b(str5, this) == jc3Var ? jc3Var : woiVar;
            case 8:
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qxf qxfVar = yecVar.u;
                String str6 = ((p0c) z2cVar).a;
                this.x = true;
                return qxfVar.b(str6, this) == jc3Var ? jc3Var : woiVar;
            case 9:
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                q6c q6cVar7 = yecVar.h;
                String strName2 = ((wzb) z2cVar).a.name();
                i1g i1gVar2 = ((lcc) yecVar.R.getValue()).Z.b;
                this.x = true;
                return q6cVar7.S(strName2, i1gVar2, this) == jc3Var ? jc3Var : woiVar;
            case 10:
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                q6c q6cVar8 = yecVar.h;
                String strName3 = ((jzb) z2cVar).a.name();
                i1g i1gVar3 = ((lcc) yecVar.R.getValue()).T.b;
                this.x = true;
                return q6cVar8.w(strName3, i1gVar3, this) == jc3Var ? jc3Var : woiVar;
            case 11:
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                q6c q6cVar9 = yecVar.h;
                lv1 lv1Var = ((nzb) z2cVar).a;
                this.x = true;
                return q6cVar9.x(lv1Var, this) == jc3Var ? jc3Var : woiVar;
            case 12:
                boolean z13 = this.x;
                if (!z13) {
                    d26.N(obj);
                    q6c q6cVar10 = yecVar.h;
                    int iOrdinal6 = ((uzb) z2cVar).a.ordinal();
                    if (iOrdinal6 != 0) {
                        if (iOrdinal6 == 1) {
                            str2 = "watchlist";
                        } else if (iOrdinal6 == 2) {
                            str2 = "watched";
                        } else if (iOrdinal6 == 3) {
                            str2 = "calendar";
                        } else if (iOrdinal6 == 4) {
                            str2 = "dropped";
                        } else {
                            qp3.c();
                        }
                    }
                    this.x = true;
                    return q6cVar10.L(str2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z13) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z14 = this.x;
                if (!z14) {
                    d26.N(obj);
                    q6c q6cVar11 = yecVar.h;
                    int iOrdinal7 = ((gzb) z2cVar).a.ordinal();
                    if (iOrdinal7 != 0) {
                        if (iOrdinal7 == 1) {
                            str2 = "watchlist";
                        } else if (iOrdinal7 == 2) {
                            str2 = "watched";
                        } else if (iOrdinal7 == 3) {
                            str2 = "calendar";
                        } else if (iOrdinal7 == 4) {
                            str2 = "dropped";
                        } else {
                            qp3.c();
                        }
                    }
                    this.x = true;
                    return q6cVar11.l(str2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z14) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
