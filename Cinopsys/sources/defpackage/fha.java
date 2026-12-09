package defpackage;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class fha {
    public final wv0 a;
    public final zmh b;
    public final qb9 c;
    public final gw0 d;
    public final i3g e;
    public final ef8 f;

    public fha(wv0 wv0Var, zmh zmhVar, qb9 qb9Var, gw0 gw0Var, i3g i3gVar) {
        wv0Var.getClass();
        zmhVar.getClass();
        qb9Var.getClass();
        gw0Var.getClass();
        i3gVar.getClass();
        this.a = wv0Var;
        this.b = zmhVar;
        this.c = qb9Var;
        this.d = gw0Var;
        this.e = i3gVar;
        this.f = new ef8("NotificationImageFetcher");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:57:0x0101 A[Catch: Exception -> 0x0114, TryCatch #2 {Exception -> 0x0114, blocks: (B:16:0x003b, B:55:0x00f9, B:57:0x0101, B:59:0x0107, B:61:0x010d), top: B:76:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(int i, int i2, la3 la3Var, Integer num, String str) {
        cha chaVar;
        int i3;
        int i4;
        Integer num2;
        rb9 rb9Var;
        String strN;
        o1d o1dVar;
        String strE;
        Exception exc;
        int i5;
        int i6;
        pbd pbdVar;
        igh ighVar;
        String strC;
        if (la3Var instanceof cha) {
            chaVar = (cha) la3Var;
            int i7 = chaVar.D;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                chaVar.D = i7 - Integer.MIN_VALUE;
            } else {
                chaVar = new cha(this, la3Var);
            }
        } else {
            chaVar = new cha(this, la3Var);
        }
        cha chaVar2 = chaVar;
        Object objV = chaVar2.B;
        int i8 = chaVar2.D;
        Serializable serializable = jc3.q;
        if (i8 == 0) {
            d26.N(objV);
            xrb xrbVar = this.e.b;
            chaVar2.v = str;
            chaVar2.w = num;
            chaVar2.z = i;
            chaVar2.A = i2;
            chaVar2.D = 1;
            objV = bf3.v(xrbVar, chaVar2);
            if (objV != serializable) {
            }
            return serializable;
        }
        if (i8 != 1) {
            if (i8 == 2) {
                d26.N(objV);
                return objV;
            }
            if (i8 != 3) {
                if (i8 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i4 = chaVar2.A;
                i5 = chaVar2.z;
                o1dVar = chaVar2.y;
                strN = chaVar2.x;
                num2 = chaVar2.w;
                try {
                    d26.N(objV);
                    pbdVar = (pbd) objV;
                    if (pbdVar.a() && (ighVar = (igh) pbdVar.d) != null && (strC = ighVar.c()) != null) {
                        o1dVar.q = "https://image.tmdb.org/t/p/original".concat(strC);
                    }
                } catch (Exception e) {
                    exc = e;
                    leg.X0(this.f.a, exc, "TMDB episode fetch failed for tmdbId=" + num2 + " s=" + i5 + " e=" + i4, true);
                }
                return new k3b(strN, o1dVar.q);
            }
            i4 = chaVar2.A;
            int i9 = chaVar2.z;
            num = chaVar2.w;
            d26.N(objV);
            i3 = i9;
            num2 = num;
            rb9Var = (rb9) objV;
            if (rb9Var != null) {
                strN = rb9Var.n();
            } else {
                strN = null;
            }
            o1dVar = new o1d();
            if (rb9Var != null) {
                strE = rb9Var.e();
            } else {
                strE = null;
            }
            o1dVar.q = strE;
            Set set = gw0.b;
            if (this.d.b(this.a, ty1.n0, null)) {
                return new k3b(strN, o1dVar.q);
            }
            if (num2 != null) {
                try {
                    zmh zmhVar = this.b;
                    int iIntValue = num2.intValue();
                    chaVar2.v = null;
                    chaVar2.w = num2;
                    chaVar2.x = strN;
                    chaVar2.y = o1dVar;
                    chaVar2.z = i3;
                    chaVar2.A = i4;
                    chaVar2.D = 4;
                    i6 = i4;
                    try {
                        objV = zmhVar.b(iIntValue, i3, i6, chaVar2, null);
                        if (objV != serializable) {
                            i5 = i3;
                            i4 = i6;
                            pbdVar = (pbd) objV;
                            if (pbdVar.a()) {
                                o1dVar.q = "https://image.tmdb.org/t/p/original".concat(strC);
                            }
                        }
                        return serializable;
                    } catch (Exception e2) {
                        exc = e2;
                        i5 = i3;
                        i4 = i6;
                        leg.X0(this.f.a, exc, "TMDB episode fetch failed for tmdbId=" + num2 + " s=" + i5 + " e=" + i4, true);
                    }
                } catch (Exception e3) {
                    exc = e3;
                    i5 = i3;
                }
            }
            return new k3b(strN, o1dVar.q);
        }
        i2 = chaVar2.A;
        i = chaVar2.z;
        num = chaVar2.w;
        str = chaVar2.v;
        d26.N(objV);
        if (((a3g) objV).c) {
            chaVar2.v = null;
            chaVar2.w = null;
            chaVar2.z = i;
            chaVar2.A = i2;
            chaVar2.D = 2;
            Serializable serializableC = c(chaVar2, num, str);
            if (serializableC != serializable) {
                return serializableC;
            }
        } else {
            wh9 wh9Var = wh9.u;
            chaVar2.v = null;
            chaVar2.w = num;
            chaVar2.z = i;
            chaVar2.A = i2;
            chaVar2.D = 3;
            objV = this.c.a(chaVar2, wh9Var, str);
            if (objV != serializable) {
                i3 = i;
                i4 = i2;
                num2 = num;
                rb9Var = (rb9) objV;
                if (rb9Var != null) {
                    strN = rb9Var.n();
                } else {
                    strN = null;
                }
                o1dVar = new o1d();
                if (rb9Var != null) {
                    strE = rb9Var.e();
                } else {
                    strE = null;
                }
                o1dVar.q = strE;
                Set set2 = gw0.b;
                if (this.d.b(this.a, ty1.n0, null)) {
                    return new k3b(strN, o1dVar.q);
                }
                if (num2 != null) {
                    zmh zmhVar2 = this.b;
                    int iIntValue2 = num2.intValue();
                    chaVar2.v = null;
                    chaVar2.w = num2;
                    chaVar2.x = strN;
                    chaVar2.y = o1dVar;
                    chaVar2.z = i3;
                    chaVar2.A = i4;
                    chaVar2.D = 4;
                    i6 = i4;
                    objV = zmhVar2.b(iIntValue2, i3, i6, chaVar2, null);
                    if (objV != serializable) {
                        i5 = i3;
                        i4 = i6;
                        pbdVar = (pbd) objV;
                        if (pbdVar.a()) {
                            o1dVar.q = "https://image.tmdb.org/t/p/original".concat(strC);
                        }
                    }
                }
                return new k3b(strN, o1dVar.q);
            }
        }
        return serializable;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
    
        if (r9 == r5) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable b(defpackage.n0a r8, defpackage.la3 r9) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fha.b(n0a, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        if (r7 == r5) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable c(defpackage.la3 r7, java.lang.Integer r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fha.c(la3, java.lang.Integer, java.lang.String):java.io.Serializable");
    }
}
