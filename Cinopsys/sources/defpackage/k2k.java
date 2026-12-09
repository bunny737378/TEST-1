package defpackage;

import com.cinopsys.movieshows.data.worker.SyncWorker;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class k2k extends vmg {
    public final mbj b;
    public final n2k c;
    public final t9j d;
    public final l6k e;
    public final rkj f;
    public final xqj g;
    public final nhj h;
    public final qyj i;
    public final ixj j;
    public final qrj k;
    public final utj l;
    public final jjj m;
    public final fzj n;
    public final qck o;
    public final guj p;
    public final etj q;
    public final zsg r;
    public final w1j s;
    public final ya8 t;
    public final fc0 u;
    public final qgh v;
    public final ef8 w;

    public k2k(mbj mbjVar, n2k n2kVar, t9j t9jVar, l6k l6kVar, rkj rkjVar, xqj xqjVar, nhj nhjVar, qyj qyjVar, ixj ixjVar, qrj qrjVar, utj utjVar, jjj jjjVar, fzj fzjVar, qck qckVar, guj gujVar, etj etjVar, zsg zsgVar, w1j w1jVar, ya8 ya8Var, fc0 fc0Var, qgh qghVar) {
        mbjVar.getClass();
        n2kVar.getClass();
        t9jVar.getClass();
        l6kVar.getClass();
        rkjVar.getClass();
        xqjVar.getClass();
        nhjVar.getClass();
        qyjVar.getClass();
        ixjVar.getClass();
        qrjVar.getClass();
        utjVar.getClass();
        jjjVar.getClass();
        fzjVar.getClass();
        qckVar.getClass();
        gujVar.getClass();
        etjVar.getClass();
        zsgVar.getClass();
        w1jVar.getClass();
        ya8Var.getClass();
        fc0Var.getClass();
        qghVar.getClass();
        this.b = mbjVar;
        this.c = n2kVar;
        this.d = t9jVar;
        this.e = l6kVar;
        this.f = rkjVar;
        this.g = xqjVar;
        this.h = nhjVar;
        this.i = qyjVar;
        this.j = ixjVar;
        this.k = qrjVar;
        this.l = utjVar;
        this.m = jjjVar;
        this.n = fzjVar;
        this.o = qckVar;
        this.p = gujVar;
        this.q = etjVar;
        this.r = zsgVar;
        this.s = w1jVar;
        this.t = ya8Var;
        this.u = fc0Var;
        this.v = qghVar;
        this.w = new ef8("WetrakrSync");
        ov0 ov0Var = wv0.Companion;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r2.equals("history_episodes") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2.equals("history_movies") == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        return defpackage.cng.y;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.cng A(java.lang.String r2) {
        /*
            int r0 = r2.hashCode()
            r1 = -272027314(0xffffffffefc9314e, float:-1.2453219E29)
            if (r0 == r1) goto L27
            r1 = 42022179(0x2813523, float:1.8985345E-37)
            if (r0 == r1) goto L1e
            r1 = 144518515(0x89d2d73, float:9.459779E-34)
            if (r0 != r1) goto L2f
            java.lang.String r0 = "structure"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L2f
            cng r2 = defpackage.cng.A
            return r2
        L1e:
            java.lang.String r0 = "history_episodes"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L32
            goto L2f
        L27:
            java.lang.String r0 = "history_movies"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L32
        L2f:
            cng r2 = defpackage.cng.x
            return r2
        L32:
            cng r2 = defpackage.cng.y
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.A(java.lang.String):cng");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x0109  */
    /* JADX WARN: Code duplicated, block: B:40:0x0116  */
    /* JADX WARN: Code duplicated, block: B:43:0x0124 A[PHI: r1 r3
      0x0124: PHI (r1v11 boolean) = (r1v3 boolean), (r1v13 boolean) binds: [B:34:0x00f6, B:42:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r3v6 boolean) = (r3v2 boolean), (r3v7 boolean) binds: [B:34:0x00f6, B:42:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x0133  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x014f A[PHI: r0 r1 r3 r9
      0x014f: PHI (r0v1 k2k) = (r0v0 k2k), (r0v4 k2k) binds: [B:49:0x014d, B:23:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r1v21 java.lang.Object) = (r1v20 java.lang.Object), (r1v1 java.lang.Object) binds: [B:49:0x014d, B:23:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r3v11 boolean) = (r3v9 boolean), (r3v14 boolean) binds: [B:49:0x014d, B:23:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x014f: PHI (r9v19 boolean) = (r9v17 boolean), (r9v20 boolean) binds: [B:49:0x014d, B:23:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0161  */
    /* JADX WARN: Code duplicated, block: B:55:0x0170 A[PHI: r1 r3 r9
      0x0170: PHI (r1v23 java.lang.Object) = (r1v18 java.lang.Object), (r1v1 java.lang.Object) binds: [B:54:0x016e, B:20:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r3v15 boolean) = (r3v9 boolean), (r3v16 boolean) binds: [B:54:0x016e, B:20:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r9v21 boolean) = (r9v17 boolean), (r9v22 boolean) binds: [B:54:0x016e, B:20:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0188  */
    /* JADX WARN: Code duplicated, block: B:60:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:64:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01de A[DONT_INVERT, PHI: r1 r3 r9 r10
      0x01de: PHI (r1v39 chc) = (r1v35 chc), (r1v35 chc), (r1v42 chc) binds: [B:71:0x01c6, B:72:0x01c8, B:75:0x01dc] A[DONT_GENERATE, DONT_INLINE]
      0x01de: PHI (r3v27 boolean) = (r3v24 boolean), (r3v24 boolean), (r3v29 boolean) binds: [B:71:0x01c6, B:72:0x01c8, B:75:0x01dc] A[DONT_GENERATE, DONT_INLINE]
      0x01de: PHI (r9v31 boolean) = (r9v28 boolean), (r9v28 boolean), (r9v32 boolean) binds: [B:71:0x01c6, B:72:0x01c8, B:75:0x01dc] A[DONT_GENERATE, DONT_INLINE]
      0x01de: PHI (r10v15 boolean) = (r10v12 boolean), (r10v12 boolean), (r10v16 boolean) binds: [B:71:0x01c6, B:72:0x01c8, B:75:0x01dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x01e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x021e A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0121, code lost:
    
        if (r0.j(r2) != r8) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01ad, code lost:
    
        if (r1 != r8) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01c2, code lost:
    
        if (r1 != r8) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01da, code lost:
    
        if (r1 != r8) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(boolean r21, boolean r22, defpackage.la3 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.B(boolean, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object C(la3 la3Var) {
        v1k v1kVar;
        if (la3Var instanceof v1k) {
            v1kVar = (v1k) la3Var;
            int i = v1kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                v1kVar.x = i - Integer.MIN_VALUE;
            } else {
                v1kVar = new v1k(this, la3Var);
            }
        } else {
            v1kVar = new v1k(this, la3Var);
        }
        v1k v1kVar2 = v1kVar;
        Object objE = v1kVar2.v;
        int i2 = v1kVar2.x;
        o37 o37VarE = null;
        if (i2 == 0) {
            d26.N(objE);
            v1kVar2.x = 1;
            bm2 bm2Var = this.c.a;
            objE = bm2Var.e(qo6.b, "sync/last_activities", d60.t, new m2k(bm2Var, (byte) 3), v1kVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (!pbdVar.a()) {
            leg.X0(this.w.a, null, bjb.C(pbdVar.a, "last_activities answered HTTP "), false);
            return null;
        }
        ylj yljVar = (ylj) pbdVar.d;
        if (yljVar == null) {
            return null;
        }
        String strB = yljVar.b();
        if (strB != null) {
            if (xcg.X0(strB)) {
                strB = null;
            }
            if (strB != null) {
                gu3 gu3Var = gu3.a;
                o37VarE = gu3.E(strB);
            }
        }
        return new j1k(yljVar, o37VarE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(la3 la3Var) throws dhj {
        w1k w1kVar;
        if (la3Var instanceof w1k) {
            w1kVar = (w1k) la3Var;
            int i = w1kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w1kVar.x = i - Integer.MIN_VALUE;
            } else {
                w1kVar = new w1k(this, la3Var);
            }
        } else {
            w1kVar = new w1k(this, la3Var);
        }
        Object objD = w1kVar.v;
        int i2 = w1kVar.x;
        String str = "";
        try {
            if (i2 == 0) {
                d26.N(objD);
                jjj jjjVar = this.m;
                w1kVar.x = 1;
                objD = jjjVar.d(w1kVar);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objD);
            }
            return (ybj) objD;
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                String strD = r1d.a(e.getClass()).d();
                if (strD != null) {
                    str = strD;
                }
            } else {
                str = message;
            }
            return new wbj(str);
        } catch (CancellationException e2) {
            throw e2;
        } catch (o9e e3) {
            return new wbj(bjb.p("unreadable response: ", e3.getMessage()));
        } catch (xvj e4) {
            String message2 = e4.getMessage();
            return new wbj(message2 != null ? message2 : "");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(la3 la3Var) {
        x1k x1kVar;
        if (la3Var instanceof x1k) {
            x1kVar = (x1k) la3Var;
            int i = x1kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x1kVar.x = i - Integer.MIN_VALUE;
            } else {
                x1kVar = new x1k(this, la3Var);
            }
        } else {
            x1kVar = new x1k(this, la3Var);
        }
        Object objA = x1kVar.v;
        int i2 = x1kVar.x;
        String str = "";
        try {
            if (i2 == 0) {
                d26.N(objA);
                utj utjVar = this.l;
                x1kVar.x = 1;
                objA = utjVar.a(x1kVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objA);
            }
            return (ybj) objA;
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                String strD = r1d.a(e.getClass()).d();
                if (strD != null) {
                    str = strD;
                }
            } else {
                str = message;
            }
            return new wbj(str);
        } catch (CancellationException e2) {
            throw e2;
        } catch (o9e e3) {
            return new wbj(bjb.p("unreadable response: ", e3.getMessage()));
        } catch (xvj e4) {
            String message2 = e4.getMessage();
            return new wbj(message2 != null ? message2 : "");
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(xbj xbjVar, la3 la3Var) {
        y1k y1kVar;
        wv0 wv0Var;
        String strB;
        if (la3Var instanceof y1k) {
            y1kVar = (y1k) la3Var;
            int i = y1kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                y1kVar.y = i - Integer.MIN_VALUE;
            } else {
                y1kVar = new y1k(this, la3Var);
            }
        } else {
            y1kVar = new y1k(this, la3Var);
        }
        Object objV = y1kVar.w;
        int i2 = y1kVar.y;
        zsg zsgVar = this.r;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objV);
                if (!xbjVar.a().isEmpty()) {
                    jog jogVarY0 = zsgVar.y0(wv0.x);
                    y1kVar.v = xbjVar;
                    y1kVar.y = 1;
                    objV = bf3.v(jogVarY0, y1kVar);
                    if (objV != jc3Var) {
                    }
                    return jc3Var;
                }
                return woiVar;
            }
            if (i2 == 1) {
                xbjVar = y1kVar.v;
                d26.N(objV);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        d26.N(objV);
                        return woiVar;
                    }
                    if (i2 == 4) {
                        d26.N(objV);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objV);
            }
            if (objV == null) {
                wv0Var = wv0.x;
                gu3 gu3Var = gu3.a;
                strB = gu3.B();
                y1kVar.v = null;
                y1kVar.y = 3;
                if (zsgVar.a0(wv0Var, strB, y1kVar) == jc3Var) {
                    return jc3Var;
                }
            }
            return woiVar;
            if (((Boolean) objV).booleanValue()) {
                qyj qyjVar = this.i;
                Map mapA = xbjVar.a();
                y1kVar.v = null;
                y1kVar.y = 4;
                if (qyjVar.c(mapA, y1kVar) != jc3Var) {
                    return woiVar;
                }
            } else {
                wv0 wv0Var2 = wv0.x;
                y1kVar.v = null;
                y1kVar.y = 2;
                objV = zsgVar.r(wv0Var2, y1kVar);
                if (objV != jc3Var) {
                    if (objV == null) {
                        wv0Var = wv0.x;
                        gu3 gu3Var2 = gu3.a;
                        strB = gu3.B();
                        y1kVar.v = null;
                        y1kVar.y = 3;
                        if (zsgVar.a0(wv0Var, strB, y1kVar) == jc3Var) {
                        }
                    }
                    return woiVar;
                }
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.w.a, "Removal reconcile failed; stale rows stay until the next full re-sync", e2);
            return woiVar;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0065, code lost:
    
        if (r9 != r7) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
    
        if (r9 != r7) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
    
        if (r9 != r7) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a4, code lost:
    
        if (r9 != r7) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ba, code lost:
    
        if (r9 != r7) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
    
        if (r9 == r7) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d8, code lost:
    
        return r7;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(defpackage.la3 r9, java.lang.String r10, boolean r11) throws defpackage.dhj {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.G(la3, java.lang.String, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(la3 la3Var) {
        a2k a2kVar;
        if (la3Var instanceof a2k) {
            a2kVar = (a2k) la3Var;
            int i = a2kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                a2kVar.x = i - Integer.MIN_VALUE;
            } else {
                a2kVar = new a2k(this, la3Var);
            }
        } else {
            a2kVar = new a2k(this, la3Var);
        }
        Object objX = a2kVar.v;
        int i2 = a2kVar.x;
        dtg dtgVar = atg.a;
        try {
            if (i2 == 0) {
                d26.N(objX);
                a2kVar.x = 1;
                objX = x(a2kVar);
                Object obj = jc3.q;
                if (objX == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objX);
            }
            chc chcVar = (chc) objX;
            l(dtgVar);
            return chcVar;
        } catch (Throwable th) {
            l(dtgVar);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(la3 la3Var) {
        b2k b2kVar;
        if (la3Var instanceof b2k) {
            b2kVar = (b2k) la3Var;
            int i = b2kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                b2kVar.x = i - Integer.MIN_VALUE;
            } else {
                b2kVar = new b2k(this, la3Var);
            }
        } else {
            b2kVar = new b2k(this, la3Var);
        }
        Object objL = b2kVar.v;
        int i2 = b2kVar.x;
        if (i2 == 0) {
            d26.N(objL);
            ue2 ue2Var = new ue2(this, (byte) 8);
            b2kVar.x = 1;
            objL = this.q.l(ue2Var, b2kVar);
            jc3 jc3Var = jc3.q;
            if (objL == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objL);
        }
        smg smgVar = (smg) objL;
        int i3 = smgVar.c;
        int i4 = 0;
        if (i3 > 0) {
            leg.X0(this.w.a, null, bjb.j(i3, " titles stay due for the ordinary refresh"), false);
        }
        return new xbj(smgVar.a + smgVar.b, i4, 6);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ce, code lost:
    
        if (r3.d(r12, r0) == r10) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f8, code lost:
    
        if (r3.d0(r12, r0) == r10) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fb, code lost:
    
        r12 = r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object J(int r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.J(int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099 A[PHI: r12 r13 r14
      0x0099: PHI (r12v6 chc) = (r12v3 chc), (r12v12 chc) binds: [B:34:0x0097, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r13v6 boolean) = (r13v3 boolean), (r13v17 boolean) binds: [B:34:0x0097, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r14v11 java.lang.Object) = (r14v7 java.lang.Object), (r14v1 java.lang.Object) binds: [B:34:0x0097, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K(chc chcVar, boolean z, la3 la3Var) {
        f2k f2kVar;
        chc chcVar2;
        boolean z2;
        ybj ybjVar;
        Object objT;
        chc chcVar3;
        if (la3Var instanceof f2k) {
            f2kVar = (f2k) la3Var;
            int i = f2kVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                f2kVar.z = i - Integer.MIN_VALUE;
            } else {
                f2kVar = new f2k(this, la3Var);
            }
        } else {
            f2kVar = new f2k(this, la3Var);
        }
        Object objM = f2kVar.x;
        int i2 = f2kVar.z;
        l6k l6kVar = this.e;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objM);
            f2kVar.v = chcVar;
            f2kVar.w = z;
            f2kVar.z = 1;
            objM = l6kVar.m(f2kVar);
            if (objM != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            z = f2kVar.w;
            chcVar = f2kVar.v;
            d26.N(objM);
        } else {
            if (i2 == 2) {
                z2 = f2kVar.w;
                chcVar2 = f2kVar.v;
                d26.N(objM);
                if (!((Boolean) objM).booleanValue()) {
                    return chcVar2;
                }
                chc chcVar4 = chcVar2;
                z = z2;
                chcVar = chcVar4;
                f2kVar.v = chcVar;
                f2kVar.w = z;
                f2kVar.z = 3;
                objM = E(f2kVar);
                if (objM != obj) {
                    ybjVar = (ybj) objM;
                    if (ybjVar instanceof xbj) {
                        if (ybjVar instanceof wbj) {
                            qp3.c();
                            return null;
                        }
                        leg.X0(this.w.a, null, "Own comments failed: ".concat(((wbj) ybjVar).a()), false);
                        return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
                    }
                    f2kVar.v = chcVar;
                    f2kVar.w = z;
                    f2kVar.z = 4;
                    l6kVar.getClass();
                    gu3 gu3Var = gu3.a;
                    objT = l6kVar.t(skg.i0, gu3.B(), f2kVar);
                    if (objT != obj) {
                        objT = woi.a;
                    }
                    if (objT != obj) {
                        chcVar3 = chcVar;
                    }
                }
                return obj;
            }
            if (i2 == 3) {
                boolean z3 = f2kVar.w;
                chc chcVar5 = f2kVar.v;
                d26.N(objM);
                z = z3;
                chcVar = chcVar5;
                ybjVar = (ybj) objM;
                if (ybjVar instanceof xbj) {
                    if (ybjVar instanceof wbj) {
                        qp3.c();
                        return null;
                    }
                    leg.X0(this.w.a, null, "Own comments failed: ".concat(((wbj) ybjVar).a()), false);
                    return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
                }
                f2kVar.v = chcVar;
                f2kVar.w = z;
                f2kVar.z = 4;
                l6kVar.getClass();
                gu3 gu3Var2 = gu3.a;
                objT = l6kVar.t(skg.i0, gu3.B(), f2kVar);
                if (objT != obj) {
                    objT = woi.a;
                }
                if (objT != obj) {
                    chcVar3 = chcVar;
                }
                return obj;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            chcVar3 = f2kVar.v;
            d26.N(objM);
        }
        return chc.a(chcVar3, chcVar3.a + 1, 0, null, 126);
        if (!((Boolean) objM).booleanValue()) {
            return chcVar;
        }
        if (z) {
            f2kVar.v = chcVar;
            f2kVar.w = z;
            f2kVar.z = 3;
            objM = E(f2kVar);
            if (objM != obj) {
                ybjVar = (ybj) objM;
                if (ybjVar instanceof xbj) {
                    if (ybjVar instanceof wbj) {
                        qp3.c();
                        return null;
                    }
                    leg.X0(this.w.a, null, "Own comments failed: ".concat(((wbj) ybjVar).a()), false);
                    return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
                }
                f2kVar.v = chcVar;
                f2kVar.w = z;
                f2kVar.z = 4;
                l6kVar.getClass();
                gu3 gu3Var3 = gu3.a;
                objT = l6kVar.t(skg.i0, gu3.B(), f2kVar);
                if (objT != obj) {
                    objT = woi.a;
                }
                if (objT != obj) {
                    chcVar3 = chcVar;
                    return chc.a(chcVar3, chcVar3.a + 1, 0, null, 126);
                }
            }
        } else {
            f2kVar.v = chcVar;
            f2kVar.w = z;
            f2kVar.z = 2;
            objM = l6kVar.c(f2kVar);
            if (objM != obj) {
                boolean z4 = z;
                chcVar2 = chcVar;
                z2 = z4;
                if (!((Boolean) objM).booleanValue()) {
                    return chcVar2;
                }
                chc chcVar6 = chcVar2;
                z = z2;
                chcVar = chcVar6;
                f2kVar.v = chcVar;
                f2kVar.w = z;
                f2kVar.z = 3;
                objM = E(f2kVar);
                if (objM != obj) {
                    ybjVar = (ybj) objM;
                    if (ybjVar instanceof xbj) {
                        if (ybjVar instanceof wbj) {
                            qp3.c();
                            return null;
                        }
                        leg.X0(this.w.a, null, "Own comments failed: ".concat(((wbj) ybjVar).a()), false);
                        return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
                    }
                    f2kVar.v = chcVar;
                    f2kVar.w = z;
                    f2kVar.z = 4;
                    l6kVar.getClass();
                    gu3 gu3Var4 = gu3.a;
                    objT = l6kVar.t(skg.i0, gu3.B(), f2kVar);
                    if (objT != obj) {
                        objT = woi.a;
                    }
                    if (objT != obj) {
                        chcVar3 = chcVar;
                        return chc.a(chcVar3, chcVar3.a + 1, 0, null, 126);
                    }
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099 A[PHI: r12 r13 r14
      0x0099: PHI (r12v6 chc) = (r12v3 chc), (r12v12 chc) binds: [B:34:0x0097, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r13v6 boolean) = (r13v3 boolean), (r13v17 boolean) binds: [B:34:0x0097, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r14v11 java.lang.Object) = (r14v7 java.lang.Object), (r14v1 java.lang.Object) binds: [B:34:0x0097, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object L(chc chcVar, boolean z, la3 la3Var) throws dhj {
        g2k g2kVar;
        chc chcVar2;
        boolean z2;
        ybj ybjVar;
        Object objT;
        chc chcVar3;
        if (la3Var instanceof g2k) {
            g2kVar = (g2k) la3Var;
            int i = g2kVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g2kVar.z = i - Integer.MIN_VALUE;
            } else {
                g2kVar = new g2k(this, la3Var);
            }
        } else {
            g2kVar = new g2k(this, la3Var);
        }
        Object objM = g2kVar.x;
        int i2 = g2kVar.z;
        l6k l6kVar = this.e;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objM);
            g2kVar.v = chcVar;
            g2kVar.w = z;
            g2kVar.z = 1;
            objM = l6kVar.m(g2kVar);
            if (objM != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            z = g2kVar.w;
            chcVar = g2kVar.v;
            d26.N(objM);
        } else {
            if (i2 == 2) {
                z2 = g2kVar.w;
                chcVar2 = g2kVar.v;
                d26.N(objM);
                if (!((Boolean) objM).booleanValue()) {
                    return chcVar2;
                }
                chc chcVar4 = chcVar2;
                z = z2;
                chcVar = chcVar4;
                g2kVar.v = chcVar;
                g2kVar.w = z;
                g2kVar.z = 3;
                objM = D(g2kVar);
                if (objM != obj) {
                    ybjVar = (ybj) objM;
                    if (ybjVar instanceof xbj) {
                        if (ybjVar instanceof wbj) {
                            qp3.c();
                            return null;
                        }
                        leg.X0(this.w.a, null, "Favorites failed: ".concat(((wbj) ybjVar).a()), false);
                        return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
                    }
                    g2kVar.v = chcVar;
                    g2kVar.w = z;
                    g2kVar.z = 4;
                    l6kVar.getClass();
                    gu3 gu3Var = gu3.a;
                    objT = l6kVar.t(skg.j0, gu3.B(), g2kVar);
                    if (objT != obj) {
                        objT = woi.a;
                    }
                    if (objT != obj) {
                        chcVar3 = chcVar;
                    }
                }
                return obj;
            }
            if (i2 == 3) {
                boolean z3 = g2kVar.w;
                chc chcVar5 = g2kVar.v;
                d26.N(objM);
                z = z3;
                chcVar = chcVar5;
                ybjVar = (ybj) objM;
                if (ybjVar instanceof xbj) {
                    if (ybjVar instanceof wbj) {
                        qp3.c();
                        return null;
                    }
                    leg.X0(this.w.a, null, "Favorites failed: ".concat(((wbj) ybjVar).a()), false);
                    return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
                }
                g2kVar.v = chcVar;
                g2kVar.w = z;
                g2kVar.z = 4;
                l6kVar.getClass();
                gu3 gu3Var2 = gu3.a;
                objT = l6kVar.t(skg.j0, gu3.B(), g2kVar);
                if (objT != obj) {
                    objT = woi.a;
                }
                if (objT != obj) {
                    chcVar3 = chcVar;
                }
                return obj;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            chcVar3 = g2kVar.v;
            d26.N(objM);
        }
        return chc.a(chcVar3, chcVar3.a + 1, 0, null, 126);
        if (!((Boolean) objM).booleanValue()) {
            return chcVar;
        }
        if (z) {
            g2kVar.v = chcVar;
            g2kVar.w = z;
            g2kVar.z = 3;
            objM = D(g2kVar);
            if (objM != obj) {
                ybjVar = (ybj) objM;
                if (ybjVar instanceof xbj) {
                    if (ybjVar instanceof wbj) {
                        qp3.c();
                        return null;
                    }
                    leg.X0(this.w.a, null, "Favorites failed: ".concat(((wbj) ybjVar).a()), false);
                    return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
                }
                g2kVar.v = chcVar;
                g2kVar.w = z;
                g2kVar.z = 4;
                l6kVar.getClass();
                gu3 gu3Var3 = gu3.a;
                objT = l6kVar.t(skg.j0, gu3.B(), g2kVar);
                if (objT != obj) {
                    objT = woi.a;
                }
                if (objT != obj) {
                    chcVar3 = chcVar;
                    return chc.a(chcVar3, chcVar3.a + 1, 0, null, 126);
                }
            }
        } else {
            g2kVar.v = chcVar;
            g2kVar.w = z;
            g2kVar.z = 2;
            objM = l6kVar.i(g2kVar);
            if (objM != obj) {
                boolean z4 = z;
                chcVar2 = chcVar;
                z2 = z4;
                if (!((Boolean) objM).booleanValue()) {
                    return chcVar2;
                }
                chc chcVar6 = chcVar2;
                z = z2;
                chcVar = chcVar6;
                g2kVar.v = chcVar;
                g2kVar.w = z;
                g2kVar.z = 3;
                objM = D(g2kVar);
                if (objM != obj) {
                    ybjVar = (ybj) objM;
                    if (ybjVar instanceof xbj) {
                        if (ybjVar instanceof wbj) {
                            qp3.c();
                            return null;
                        }
                        leg.X0(this.w.a, null, "Favorites failed: ".concat(((wbj) ybjVar).a()), false);
                        return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
                    }
                    g2kVar.v = chcVar;
                    g2kVar.w = z;
                    g2kVar.z = 4;
                    l6kVar.getClass();
                    gu3 gu3Var4 = gu3.a;
                    objT = l6kVar.t(skg.j0, gu3.B(), g2kVar);
                    if (objT != obj) {
                        objT = woi.a;
                    }
                    if (objT != obj) {
                        chcVar3 = chcVar;
                        return chc.a(chcVar3, chcVar3.a + 1, 0, null, 126);
                    }
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x0090  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[PHI: r9 r10 r11
      0x00a8: PHI (r9v6 boolean) = (r9v4 boolean), (r9v7 boolean) binds: [B:31:0x00a6, B:16:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r10v6 chc) = (r10v4 chc), (r10v7 chc) binds: [B:31:0x00a6, B:16:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r11v13 java.lang.Object) = (r11v12 java.lang.Object), (r11v1 java.lang.Object) binds: [B:31:0x00a6, B:16:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd A[PHI: r9 r10 r11
      0x00bd: PHI (r9v8 boolean) = (r9v6 boolean), (r9v9 boolean) binds: [B:35:0x00bb, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r10v8 chc) = (r10v6 chc), (r10v9 chc) binds: [B:35:0x00bb, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r11v18 java.lang.Object) = (r11v17 java.lang.Object), (r11v1 java.lang.Object) binds: [B:35:0x00bb, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6 A[PHI: r9 r10
      0x00e6: PHI (r9v11 boolean) = (r9v4 boolean), (r9v6 boolean), (r9v8 boolean), (r9v13 boolean) binds: [B:29:0x0099, B:33:0x00ae, B:37:0x00c3, B:41:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x00e6: PHI (r10v11 chc) = (r10v4 chc), (r10v6 chc), (r10v8 chc), (r10v13 chc) binds: [B:29:0x0099, B:33:0x00ae, B:37:0x00c3, B:41:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9 A[PHI: r9 r10
      0x00e9: PHI (r9v10 chc) = (r9v1 chc), (r9v12 chc) binds: [B:24:0x0081, B:43:0x00e6] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r10v10 boolean) = (r10v1 boolean), (r10v12 boolean) binds: [B:24:0x0081, B:43:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe A[PHI: r9 r10 r11
      0x00fe: PHI (r9v15 chc) = (r9v10 chc), (r9v17 chc) binds: [B:45:0x00fc, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r10v15 boolean) = (r10v10 boolean), (r10v18 boolean) binds: [B:45:0x00fc, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x00fe: PHI (r11v31 java.lang.Object) = (r11v27 java.lang.Object), (r11v1 java.lang.Object) binds: [B:45:0x00fc, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:54:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0133  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
    
        if (r11 != r6) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(defpackage.chc r9, boolean r10, defpackage.la3 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.M(chc, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(chc chcVar, boolean z, la3 la3Var) throws Throwable {
        i2k i2kVar;
        k2k k2kVar;
        boolean z2;
        Object objL;
        if (la3Var instanceof i2k) {
            i2kVar = (i2k) la3Var;
            int i = i2kVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                i2kVar.A = i - Integer.MIN_VALUE;
            } else {
                i2kVar = new i2k(this, la3Var);
            }
        } else {
            i2kVar = new i2k(this, la3Var);
        }
        Object objM = i2kVar.y;
        int i2 = i2kVar.A;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM);
            i2kVar.v = this;
            i2kVar.w = this;
            i2kVar.x = z;
            i2kVar.A = 1;
            objM = M(chcVar, z, i2kVar);
            if (objM != jc3Var) {
                k2kVar = this;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            z = i2kVar.x;
            this = i2kVar.w;
            k2kVar = i2kVar.v;
            d26.N(objM);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objM);
                    return objM;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = i2kVar.x;
            k2kVar = i2kVar.v;
            d26.N(objM);
        }
        i2kVar.v = null;
        i2kVar.x = z2;
        i2kVar.A = 3;
        objL = k2kVar.L((chc) objM, z2, i2kVar);
        if (objL != jc3Var) {
            return jc3Var;
        }
        return objL;
        i2kVar.v = k2kVar;
        i2kVar.w = null;
        i2kVar.x = z;
        i2kVar.A = 2;
        objM = this.K((chc) objM, z, i2kVar);
        if (objM != jc3Var) {
            z2 = z;
            i2kVar.v = null;
            i2kVar.x = z2;
            i2kVar.A = 3;
            objL = k2kVar.L((chc) objM, z2, i2kVar);
            if (objL != jc3Var) {
                return objL;
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O(chc chcVar, String str, la3 la3Var) {
        j2k j2kVar;
        if (la3Var instanceof j2k) {
            j2kVar = (j2k) la3Var;
            int i = j2kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                j2kVar.y = i - Integer.MIN_VALUE;
            } else {
                j2kVar = new j2k(this, la3Var);
            }
        } else {
            j2kVar = new j2k(this, la3Var);
        }
        Object obj = j2kVar.w;
        int i2 = j2kVar.y;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                chc chcVar2 = j2kVar.v;
                d26.N(obj);
                return chcVar2;
            }
            d26.N(obj);
            xqj xqjVar = this.g;
            j2kVar.v = chcVar;
            j2kVar.y = 1;
            Object objI = xqjVar.i(j2kVar, str, true);
            jc3 jc3Var = jc3.q;
            return objI == jc3Var ? jc3Var : chcVar;
        } catch (IOException e) {
            return z(chcVar, e.getMessage());
        } catch (CancellationException e2) {
            throw e2;
        } catch (xvj e3) {
            return z(chcVar, e3.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.y01
    public final Object a(ja3 ja3Var) {
        m1k m1kVar;
        if (ja3Var instanceof m1k) {
            m1kVar = (m1k) ja3Var;
            int i = m1kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                m1kVar.x = i - Integer.MIN_VALUE;
            } else {
                m1kVar = new m1k(this, (la3) ja3Var);
            }
        } else {
            m1kVar = new m1k(this, (la3) ja3Var);
        }
        m1k m1kVar2 = m1kVar;
        Object objE = m1kVar2.v;
        int i2 = m1kVar2.x;
        try {
            if (i2 == 0) {
                d26.N(objE);
                fzj fzjVar = this.n;
                m1kVar2.x = 1;
                bm2 bm2Var = fzjVar.a;
                objE = bm2Var.e(qo6.b, "scrobble/playing", d60.t, new drj(bm2Var, (byte) 9), m1kVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            muj mujVar = (muj) pbdVar.d;
            if (pbdVar.a() && mujVar != null) {
                if (e77.i(mujVar.a(), "playing")) {
                    gu3 gu3Var = gu3.a;
                    ze zeVarR = bgd.R(mujVar, gu3.A());
                    if (zeVarR != null) {
                        return new d7j(zeVarR);
                    }
                } else if (e77.i(mujVar.a(), "paused") || e77.i(mujVar.a(), "none")) {
                    return c7j.a;
                }
            }
        } catch (IOException | o9e unused) {
        }
        return e7j.a;
    }

    @Override // defpackage.vmg, defpackage.y01
    public final Object b(ja3 ja3Var) {
        return vmg.q(this, (la3) ja3Var);
    }

    @Override // defpackage.y01
    public final Object d(boolean z, la3 la3Var) {
        return B(z, z, la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[PHI: r11
      0x0099: PHI (r11v2 boolean) = (r11v0 boolean), (r11v1 boolean), (r11v4 boolean) binds: [B:23:0x0056, B:27:0x0068, B:31:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y01
    public final Object e(boolean z, ja3 ja3Var) throws Throwable {
        t1k t1kVar;
        Object objB;
        Object objN;
        if (ja3Var instanceof t1k) {
            t1kVar = (t1k) ja3Var;
            int i = t1kVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                t1kVar.z = i - Integer.MIN_VALUE;
            } else {
                t1kVar = new t1k(this, (la3) ja3Var);
            }
        } else {
            t1kVar = new t1k(this, (la3) ja3Var);
        }
        Object objH = t1kVar.x;
        int i2 = t1kVar.z;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objH);
            if (z) {
                t1kVar.v = z;
                t1kVar.z = 1;
                objH = h(t1kVar);
                if (objH != jc3Var) {
                }
            } else {
                t1kVar.v = z;
                t1kVar.z = 5;
                objB = B(false, false, t1kVar);
                if (objB == jc3Var) {
                    return objB;
                }
            }
            return jc3Var;
        }
        if (i2 == 1) {
            z = t1kVar.v;
            d26.N(objH);
        } else {
            if (i2 == 2) {
                z = t1kVar.v;
                d26.N(objH);
                if (((Boolean) objH).booleanValue()) {
                    t1kVar.w = this;
                    t1kVar.v = z;
                    t1kVar.z = 3;
                    objH = y(t1kVar);
                    if (objH != jc3Var) {
                    }
                } else {
                    t1kVar.v = z;
                    t1kVar.z = 5;
                    objB = B(false, false, t1kVar);
                    if (objB == jc3Var) {
                        return objB;
                    }
                }
                return jc3Var;
            }
            if (i2 != 3) {
                if (i2 == 4 || i2 == 5) {
                    d26.N(objH);
                    return objH;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = t1kVar.v;
            k2k k2kVar = t1kVar.w;
            d26.N(objH);
            z = z2;
            this = k2kVar;
        }
        t1kVar.w = null;
        t1kVar.v = z;
        t1kVar.z = 4;
        objN = this.N((chc) objH, true, t1kVar);
        if (objN != jc3Var) {
            return objN;
        }
        return jc3Var;
        if (((Boolean) objH).booleanValue()) {
            t1kVar.v = z;
            t1kVar.z = 2;
            objH = this.e.m(t1kVar);
            if (objH != jc3Var) {
                if (((Boolean) objH).booleanValue()) {
                    t1kVar.w = this;
                    t1kVar.v = z;
                    t1kVar.z = 3;
                    objH = y(t1kVar);
                    if (objH != jc3Var) {
                        t1kVar.w = null;
                        t1kVar.v = z;
                        t1kVar.z = 4;
                        objN = this.N((chc) objH, true, t1kVar);
                        if (objN != jc3Var) {
                            return objN;
                        }
                    }
                } else {
                    t1kVar.v = z;
                    t1kVar.z = 5;
                    objB = B(false, false, t1kVar);
                    if (objB == jc3Var) {
                        return objB;
                    }
                }
            }
        } else {
            t1kVar.v = z;
            t1kVar.z = 5;
            objB = B(false, false, t1kVar);
            if (objB == jc3Var) {
                return objB;
            }
        }
        return jc3Var;
    }

    @Override // defpackage.y01
    public final Object f(nug nugVar) {
        return B(true, false, nugVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y01
    public final Object g(g82 g82Var, la3 la3Var) {
        c2k c2kVar;
        if (la3Var instanceof c2k) {
            c2kVar = (c2k) la3Var;
            int i = c2kVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2kVar.y = i - Integer.MIN_VALUE;
            } else {
                c2kVar = new c2k(this, la3Var);
            }
        } else {
            c2kVar = new c2k(this, la3Var);
        }
        Object objA = c2kVar.w;
        int i2 = c2kVar.y;
        try {
            if (i2 == 0) {
                d26.N(objA);
                wh9 wh9VarC = g82Var.c();
                String strA = g82Var.a();
                Integer numF = g82Var.f();
                Integer numB = g82Var.b();
                this.u.getClass();
                azj azjVarG = bgd.g(wh9VarC, strA, numF, numB, "2.2.114");
                if (azjVarG == null) {
                    return new a72(new IllegalArgumentException("Nothing WeTrakr can check in: " + g82Var.c()));
                }
                fzj fzjVar = this.n;
                String string = bn1.Y().toString();
                c2kVar.v = g82Var;
                c2kVar.y = 1;
                objA = fzjVar.a(azjVarG, string, c2kVar);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                g82Var = c2kVar.v;
                d26.N(objA);
            }
            pbd pbdVar = (pbd) objA;
            if (!pbdVar.a()) {
                return new a72(new bo6(pbdVar));
            }
            Integer numE = g82Var.e();
            if (numE != null) {
                if (numE.intValue() <= 0) {
                    numE = null;
                }
                if (numE != null) {
                    int iIntValue = numE.intValue();
                    qck qckVar = this.o;
                    qckVar.getClass();
                    ef8 ef8Var = SyncWorker.i;
                    uug.e(qckVar.a, (((long) iIntValue) * 60) + 120);
                }
            }
            return new b72(7, null, null, null);
        } catch (IOException e) {
            return new a72(e);
        } catch (o9e e2) {
            return new a72(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r6 == r4) goto L22;
     */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.la3 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.q1k
            if (r0 == 0) goto L13
            r0 = r6
            q1k r0 = (defpackage.q1k) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            q1k r0 = new q1k
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r6)
            goto L60
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L31:
            defpackage.d26.N(r6)
            goto L44
        L35:
            defpackage.d26.N(r6)
            mbj r6 = r5.b
            rg5 r6 = r6.i
            r0.x = r3
            java.lang.Object r6 = defpackage.bf3.v(r6, r0)
            if (r6 == r4) goto L5f
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L68
            wv0 r6 = defpackage.wv0.x
            zsg r5 = r5.r
            r5.getClass()
            jog r5 = r5.H(r6)
            r0.x = r2
            java.lang.Object r6 = defpackage.bf3.v(r5, r0)
            if (r6 != r4) goto L60
        L5f:
            return r4
        L60:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 == 0) goto L69
        L68:
            r3 = 0
        L69:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.h(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.y01
    public final Object i(cag cagVar, la3 la3Var) {
        d2k d2kVar;
        if (la3Var instanceof d2k) {
            d2kVar = (d2k) la3Var;
            int i = d2kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                d2kVar.x = i - Integer.MIN_VALUE;
            } else {
                d2kVar = new d2k(this, la3Var);
            }
        } else {
            d2kVar = new d2k(this, la3Var);
        }
        d2k d2kVar2 = d2kVar;
        Object objE = d2kVar2.v;
        int i2 = d2kVar2.x;
        try {
            if (i2 == 0) {
                d26.N(objE);
                azj azjVarG = bgd.g(cagVar.c(), cagVar.a(), cagVar.d(), cagVar.b(), null);
                fzj fzjVar = this.n;
                String string = bn1.Y().toString();
                d2kVar2.x = 1;
                bm2 bm2Var = fzjVar.a;
                objE = bm2Var.e(qo6.f, "scrobble/playing", new ezj(string, azjVarG, (byte) 0), new drj(bm2Var, (byte) 7), d2kVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            return (pbdVar.a() || pbdVar.a == 404) ? woi.a : new acd(new bo6(pbdVar));
        } catch (IOException e) {
            return new acd(e);
        } catch (o9e e2) {
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1 A[Catch: all -> 0x00e4, TryCatch #0 {all -> 0x00e4, blocks: (B:14:0x0031, B:36:0x008d, B:38:0x00b1, B:41:0x00b9, B:44:0x00be), top: B:71:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:77:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y01
    public final Object j(la3 la3Var) throws Throwable {
        u1k u1kVar;
        j1d j1dVar;
        j1d j1dVar2;
        Throwable th;
        dwj dwjVar;
        Object objC;
        dwj dwjVar2;
        dtg dtgVar;
        dtg dtgVar2;
        if (la3Var instanceof u1k) {
            u1kVar = (u1k) la3Var;
            int i = u1kVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u1kVar.z = i - Integer.MIN_VALUE;
            } else {
                u1kVar = new u1k(this, la3Var);
            }
        } else {
            u1kVar = new u1k(this, la3Var);
        }
        Object objH = u1kVar.x;
        int i2 = u1kVar.z;
        dtg dtgVar3 = atg.a;
        n5g n5gVar = this.a;
        boolean z = true;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objH);
            u1kVar.z = 1;
            objH = h(u1kVar);
            if (objH != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dwjVar2 = u1kVar.w;
                j1dVar = u1kVar.v;
                try {
                    d26.N(objH);
                    v68 v68Var = (v68) objH;
                    int iF = dwjVar2.f();
                    int i3 = v68Var.a;
                    int i4 = v68Var.b;
                    int i5 = iF + i3;
                    int iB = dwjVar2.b() + i4;
                    int iA = dwjVar2.a() + dwjVar2.c();
                    if (dwjVar2.b() <= 0 && !dwjVar2.e() && i4 <= 0 && !v68Var.c) {
                        z = false;
                    }
                    elc elcVar = new elc(z, i5, iB, iA, dwjVar2.d());
                    if (j1dVar.q) {
                        dtgVar2 = (dtg) n5gVar.getValue();
                        if ((dtgVar2 instanceof atg) || ((dtgVar2 instanceof ctg) && ((ctg) dtgVar2).a == cng.v)) {
                            l(dtgVar3);
                        }
                    }
                    return elcVar;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    if (!j1dVar.q) {
                        throw th;
                    }
                    dtgVar = (dtg) n5gVar.getValue();
                    if ((dtgVar instanceof atg) && (!(dtgVar instanceof ctg) || ((ctg) dtgVar).a != cng.v)) {
                        throw th;
                    }
                    l(dtgVar3);
                    throw th;
                }
            }
            j1dVar2 = u1kVar.v;
            try {
                d26.N(objH);
                dwjVar = (dwj) objH;
                qrj qrjVar = this.k;
                u1kVar.v = j1dVar2;
                u1kVar.w = dwjVar;
                u1kVar.z = 3;
                objC = qrjVar.c(u1kVar);
                if (objC != obj) {
                    j1dVar = j1dVar2;
                    dwjVar2 = dwjVar;
                    objH = objC;
                    v68 v68Var2 = (v68) objH;
                    int iF2 = dwjVar2.f();
                    int i6 = v68Var2.a;
                    int i7 = v68Var2.b;
                    int i8 = iF2 + i6;
                    int iB2 = dwjVar2.b() + i7;
                    int iA2 = dwjVar2.a() + dwjVar2.c();
                    if (dwjVar2.b() <= 0) {
                        z = false;
                    }
                    elc elcVar2 = new elc(z, i8, iB2, iA2, dwjVar2.d());
                    if (j1dVar.q) {
                        dtgVar2 = (dtg) n5gVar.getValue();
                        if (dtgVar2 instanceof atg) {
                            l(dtgVar3);
                        } else {
                            l(dtgVar3);
                        }
                    }
                    return elcVar2;
                }
                return obj;
            } catch (Throwable th3) {
                th = th3;
                j1dVar = j1dVar2;
                if (!j1dVar.q) {
                    throw th;
                }
                dtgVar = (dtg) n5gVar.getValue();
                if (dtgVar instanceof atg) {
                }
                l(dtgVar3);
                throw th;
            }
        }
        d26.N(objH);
        if (!((Boolean) objH).booleanValue()) {
            return new elc();
        }
        j1d j1dVar3 = new j1d();
        try {
            ixj ixjVar = this.j;
            uch uchVar = new uch((Object) j1dVar3, (Object) this, (byte) 7);
            u1kVar.v = j1dVar3;
            u1kVar.z = 2;
            Object objI = ixjVar.i(uchVar, u1kVar);
            if (objI != obj) {
                j1dVar2 = j1dVar3;
                objH = objI;
                dwjVar = (dwj) objH;
                qrj qrjVar2 = this.k;
                u1kVar.v = j1dVar2;
                u1kVar.w = dwjVar;
                u1kVar.z = 3;
                objC = qrjVar2.c(u1kVar);
                if (objC != obj) {
                    j1dVar = j1dVar2;
                    dwjVar2 = dwjVar;
                    objH = objC;
                    v68 v68Var3 = (v68) objH;
                    int iF3 = dwjVar2.f();
                    int i9 = v68Var3.a;
                    int i10 = v68Var3.b;
                    int i11 = iF3 + i9;
                    int iB3 = dwjVar2.b() + i10;
                    int iA3 = dwjVar2.a() + dwjVar2.c();
                    if (dwjVar2.b() <= 0) {
                        z = false;
                    }
                    elc elcVar3 = new elc(z, i11, iB3, iA3, dwjVar2.d());
                    if (j1dVar.q) {
                        dtgVar2 = (dtg) n5gVar.getValue();
                        if (dtgVar2 instanceof atg) {
                            l(dtgVar3);
                        } else {
                            l(dtgVar3);
                        }
                    }
                    return elcVar3;
                }
            }
            return obj;
        } catch (Throwable th4) {
            th = th4;
            j1dVar = j1dVar3;
            th = th;
            if (!j1dVar.q) {
                throw th;
            }
            dtgVar = (dtg) n5gVar.getValue();
            if (dtgVar instanceof atg) {
            }
            l(dtgVar3);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0087 A[PHI: r1 r12
      0x0087: PHI (r1v3 java.lang.Object) = (r1v2 java.lang.Object), (r1v7 java.lang.Object) binds: [B:29:0x0085, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r12v10 elc) = (r12v9 elc), (r12v14 elc) binds: [B:29:0x0085, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y01
    public final Object k(ja3 ja3Var) throws Throwable {
        s1k s1kVar;
        elc elcVar;
        Object objV;
        Object objB;
        elc elcVar2;
        if (ja3Var instanceof s1k) {
            s1kVar = (s1k) ja3Var;
            int i = s1kVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                s1kVar.z = i - Integer.MIN_VALUE;
            } else {
                s1kVar = new s1k(this, (la3) ja3Var);
            }
        } else {
            s1kVar = new s1k(this, (la3) ja3Var);
        }
        Object objH = s1kVar.x;
        int i2 = s1kVar.z;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objH);
            s1kVar.z = 1;
            objH = h(s1kVar);
            if (objH != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            d26.N(objH);
        } else {
            if (i2 == 2) {
                d26.N(objH);
                elcVar = (elc) objH;
                wv0 wv0Var = wv0.x;
                s1kVar.v = elcVar;
                s1kVar.z = 3;
                zsg zsgVar = this.r;
                objV = bf3.v(new jog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 0), s1kVar);
                if (objV != obj) {
                    if (((Number) objV).intValue() == 0) {
                    }
                    s1kVar.v = null;
                    s1kVar.w = elcVar;
                    s1kVar.z = 4;
                    objB = B(z, z, s1kVar);
                    if (objB != obj) {
                        elc elcVar3 = elcVar;
                        objH = objB;
                        elcVar2 = elcVar3;
                    }
                }
                return obj;
            }
            if (i2 == 3) {
                elc elcVar4 = s1kVar.v;
                d26.N(objH);
                objV = objH;
                elcVar = elcVar4;
                boolean z = ((Number) objV).intValue() == 0;
                s1kVar.v = null;
                s1kVar.w = elcVar;
                s1kVar.z = 4;
                objB = B(z, z, s1kVar);
                if (objB != obj) {
                    elc elcVar5 = elcVar;
                    objH = objB;
                    elcVar2 = elcVar5;
                }
                return obj;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elcVar2 = s1kVar.w;
            d26.N(objH);
        }
        return new yo5(elcVar2, (chc) objH);
        if (!((Boolean) objH).booleanValue()) {
            return xo5.a;
        }
        s1kVar.z = 2;
        objH = j(s1kVar);
        if (objH != obj) {
            elcVar = (elc) objH;
            wv0 wv0Var2 = wv0.x;
            s1kVar.v = elcVar;
            s1kVar.z = 3;
            zsg zsgVar2 = this.r;
            objV = bf3.v(new jog(zsgVar2.a.b(), zsgVar2, wv0Var2, (byte) 0), s1kVar);
            if (objV != obj) {
                if (((Number) objV).intValue() == 0) {
                }
                s1kVar.v = null;
                s1kVar.w = elcVar;
                s1kVar.z = 4;
                objB = B(z, z, s1kVar);
                if (objB != obj) {
                    elc elcVar6 = elcVar;
                    objH = objB;
                    elcVar2 = elcVar6;
                    return new yo5(elcVar2, (chc) objH);
                }
            }
        }
        return obj;
    }

    @Override // defpackage.vmg
    public final Object p(umg umgVar) {
        Object objO = o(this.v, umgVar);
        return objO == jc3.q ? objO : woi.a;
    }

    @Override // defpackage.vmg
    public final Object r(ja3 ja3Var) {
        return this.q.e(true, new i1k(this, (byte) 0), (la3) ja3Var);
    }

    @Override // defpackage.vmg
    public final Object s(ja3 ja3Var) {
        return this.q.p(true, new i1k(this, (byte) 1), (la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c A[Catch: IOException -> 0x01bd, PHI: r0
      0x009c: PHI (r0v12 java.lang.Object) = (r0v9 java.lang.Object), (r0v1 java.lang.Object) binds: [B:34:0x009a, B:21:0x005f] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {IOException -> 0x01bd, blocks: (B:21:0x005f, B:35:0x009c, B:37:0x00a0, B:40:0x00ae, B:82:0x01aa, B:33:0x0094), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[Catch: IOException -> 0x01bd, TryCatch #1 {IOException -> 0x01bd, blocks: (B:21:0x005f, B:35:0x009c, B:37:0x00a0, B:40:0x00ae, B:82:0x01aa, B:33:0x0094), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0103  */
    /* JADX WARN: Code duplicated, block: B:58:0x0116 A[Catch: all -> 0x01a5, TRY_ENTER, TryCatch #0 {all -> 0x01a5, blocks: (B:13:0x003e, B:70:0x0170, B:16:0x0047, B:64:0x0151, B:17:0x004c, B:60:0x0138, B:62:0x013e, B:65:0x0154, B:67:0x015c, B:71:0x0173, B:73:0x0177, B:77:0x019f, B:78:0x01a4, B:58:0x0116), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0138 A[Catch: all -> 0x01a5, PHI: r0
      0x0138: PHI (r0v28 java.lang.Object) = (r0v20 java.lang.Object), (r0v1 java.lang.Object) binds: [B:59:0x0136, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x01a5, blocks: (B:13:0x003e, B:70:0x0170, B:16:0x0047, B:64:0x0151, B:17:0x004c, B:60:0x0138, B:62:0x013e, B:65:0x0154, B:67:0x015c, B:71:0x0173, B:73:0x0177, B:77:0x019f, B:78:0x01a4, B:58:0x0116), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x013e A[Catch: all -> 0x01a5, TryCatch #0 {all -> 0x01a5, blocks: (B:13:0x003e, B:70:0x0170, B:16:0x0047, B:64:0x0151, B:17:0x004c, B:60:0x0138, B:62:0x013e, B:65:0x0154, B:67:0x015c, B:71:0x0173, B:73:0x0177, B:77:0x019f, B:78:0x01a4, B:58:0x0116), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0154 A[Catch: all -> 0x01a5, TryCatch #0 {all -> 0x01a5, blocks: (B:13:0x003e, B:70:0x0170, B:16:0x0047, B:64:0x0151, B:17:0x004c, B:60:0x0138, B:62:0x013e, B:65:0x0154, B:67:0x015c, B:71:0x0173, B:73:0x0177, B:77:0x019f, B:78:0x01a4, B:58:0x0116), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x015c A[Catch: all -> 0x01a5, TryCatch #0 {all -> 0x01a5, blocks: (B:13:0x003e, B:70:0x0170, B:16:0x0047, B:64:0x0151, B:17:0x004c, B:60:0x0138, B:62:0x013e, B:65:0x0154, B:67:0x015c, B:71:0x0173, B:73:0x0177, B:77:0x019f, B:78:0x01a4, B:58:0x0116), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0173 A[Catch: all -> 0x01a5, TryCatch #0 {all -> 0x01a5, blocks: (B:13:0x003e, B:70:0x0170, B:16:0x0047, B:64:0x0151, B:17:0x004c, B:60:0x0138, B:62:0x013e, B:65:0x0154, B:67:0x015c, B:71:0x0173, B:73:0x0177, B:77:0x019f, B:78:0x01a4, B:58:0x0116), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0177 A[Catch: all -> 0x01a5, TRY_LEAVE, TryCatch #0 {all -> 0x01a5, blocks: (B:13:0x003e, B:70:0x0170, B:16:0x0047, B:64:0x0151, B:17:0x004c, B:60:0x0138, B:62:0x013e, B:65:0x0154, B:67:0x015c, B:71:0x0173, B:73:0x0177, B:77:0x019f, B:78:0x01a4, B:58:0x0116), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x019f A[Catch: all -> 0x01a5, TRY_ENTER, TryCatch #0 {all -> 0x01a5, blocks: (B:13:0x003e, B:70:0x0170, B:16:0x0047, B:64:0x0151, B:17:0x004c, B:60:0x0138, B:62:0x013e, B:65:0x0154, B:67:0x015c, B:71:0x0173, B:73:0x0177, B:77:0x019f, B:78:0x01a4, B:58:0x0116), top: B:87:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:82:0x01aa A[Catch: IOException -> 0x01bd, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x01bd, blocks: (B:21:0x005f, B:35:0x009c, B:37:0x00a0, B:40:0x00ae, B:82:0x01aa, B:33:0x0094), top: B:87:0x0031 }] */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        if (w(r4) != r12) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0105, code lost:
    
        if (r0 != r12) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014f, code lost:
    
        if (r0 != r12) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016d, code lost:
    
        if (r0 == r12) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.u(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008d, code lost:
    
        if (r3.d0(r15, r0) == r11) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bf, code lost:
    
        if (r3.d(r15, r0) == r11) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(int r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.v(int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[Catch: o9e -> 0x00e7, IOException -> 0x00ff, TRY_ENTER, TryCatch #2 {IOException -> 0x00ff, o9e -> 0x00e7, blocks: (B:14:0x0038, B:17:0x0043, B:46:0x00d7, B:20:0x004e, B:43:0x00c0, B:21:0x0053, B:36:0x00a2, B:38:0x00aa, B:40:0x00b0, B:34:0x0088), top: B:54:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2 A[Catch: o9e -> 0x00e7, IOException -> 0x00ff, PHI: r15
      0x00a2: PHI (r15v15 java.lang.Object) = (r15v14 java.lang.Object), (r15v1 java.lang.Object) binds: [B:35:0x00a0, B:21:0x0053] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {IOException -> 0x00ff, o9e -> 0x00e7, blocks: (B:14:0x0038, B:17:0x0043, B:46:0x00d7, B:20:0x004e, B:43:0x00c0, B:21:0x0053, B:36:0x00a2, B:38:0x00aa, B:40:0x00b0, B:34:0x0088), top: B:54:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[Catch: o9e -> 0x00e7, IOException -> 0x00ff, TryCatch #2 {IOException -> 0x00ff, o9e -> 0x00e7, blocks: (B:14:0x0038, B:17:0x0043, B:46:0x00d7, B:20:0x004e, B:43:0x00c0, B:21:0x0053, B:36:0x00a2, B:38:0x00aa, B:40:0x00b0, B:34:0x0088), top: B:54:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5 A[DONT_INVERT, PHI: r0
      0x00d5: PHI (r0v18 int) = (r0v16 int), (r0v19 int) binds: [B:44:0x00d3, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7 A[Catch: o9e -> 0x00e7, IOException -> 0x00ff, TRY_LEAVE, TryCatch #2 {IOException -> 0x00ff, o9e -> 0x00e7, blocks: (B:14:0x0038, B:17:0x0043, B:46:0x00d7, B:20:0x004e, B:43:0x00c0, B:21:0x0053, B:36:0x00a2, B:38:0x00aa, B:40:0x00b0, B:34:0x0088), top: B:54:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object w(la3 la3Var) {
        n1k n1kVar;
        l6k l6kVar;
        String str;
        Object objT;
        w9j w9jVar;
        String strE;
        String str2;
        int i;
        guj gujVar;
        String str3 = this.w.a;
        if (la3Var instanceof n1k) {
            n1kVar = (n1k) la3Var;
            int i2 = n1kVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n1kVar.A = i2 - Integer.MIN_VALUE;
            } else {
                n1kVar = new n1k(this, la3Var);
            }
        } else {
            n1kVar = new n1k(this, la3Var);
        }
        n1k n1kVar2 = n1kVar;
        Object objY = n1kVar2.y;
        int i3 = n1kVar2.A;
        woi woiVar = woi.a;
        mbj mbjVar = this.b;
        jc3 jc3Var = jc3.q;
        try {
            switch (i3) {
                case 0:
                    d26.N(objY);
                    l6kVar = this.e;
                    n1kVar2.v = l6kVar;
                    n1kVar2.A = 1;
                    objY = l6kVar.y(n1kVar2);
                    if (objY != jc3Var) {
                        str = (String) objY;
                        if (str == null) {
                            str = "";
                        }
                        n1kVar2.v = null;
                        n1kVar2.A = 2;
                        objT = l6kVar.t(skg.e0, str, n1kVar2);
                        if (objT != jc3Var) {
                            objT = woiVar;
                        }
                        if (objT != jc3Var) {
                            t9j t9jVar = this.d;
                            n1kVar2.A = 3;
                            bm2 bm2Var = t9jVar.a;
                            objY = bm2Var.e(qo6.b, "account/settings", d60.t, new xdi(bm2Var, (byte) 8), n1kVar2);
                            if (objY != jc3Var) {
                                w9jVar = (w9j) ((pbd) objY).d;
                                if (w9jVar != null && (strE = w9jVar.e()) != null) {
                                    abj abjVar = mbjVar.w;
                                    n1kVar2.v = strE;
                                    n1kVar2.w = strE;
                                    n1kVar2.A = 4;
                                    objY = bf3.v(abjVar, n1kVar2);
                                    if (objY != jc3Var) {
                                        str2 = strE;
                                        i = !e77.i(strE, objY) ? 1 : 0;
                                        n1kVar2.v = null;
                                        n1kVar2.w = null;
                                        n1kVar2.x = i;
                                        n1kVar2.A = 5;
                                        if (mbjVar.i(str2, n1kVar2) != jc3Var) {
                                            if (i != 0) {
                                                gujVar = this.p;
                                                n1kVar2.v = null;
                                                n1kVar2.x = i;
                                                n1kVar2.A = 6;
                                                if (gujVar.a(n1kVar2) == jc3Var) {
                                                }
                                            }
                                        }
                                    }
                                }
                                return woiVar;
                            }
                        }
                    }
                    return jc3Var;
                case 1:
                    l6kVar = (l6k) n1kVar2.v;
                    d26.N(objY);
                    str = (String) objY;
                    if (str == null) {
                        str = "";
                    }
                    n1kVar2.v = null;
                    n1kVar2.A = 2;
                    objT = l6kVar.t(skg.e0, str, n1kVar2);
                    if (objT != jc3Var) {
                        objT = woiVar;
                    }
                    if (objT != jc3Var) {
                        t9j t9jVar2 = this.d;
                        n1kVar2.A = 3;
                        bm2 bm2Var2 = t9jVar2.a;
                        objY = bm2Var2.e(qo6.b, "account/settings", d60.t, new xdi(bm2Var2, (byte) 8), n1kVar2);
                        if (objY != jc3Var) {
                            w9jVar = (w9j) ((pbd) objY).d;
                            if (w9jVar != null) {
                                abj abjVar2 = mbjVar.w;
                                n1kVar2.v = strE;
                                n1kVar2.w = strE;
                                n1kVar2.A = 4;
                                objY = bf3.v(abjVar2, n1kVar2);
                                if (objY != jc3Var) {
                                    str2 = strE;
                                    i = !e77.i(strE, objY) ? 1 : 0;
                                    n1kVar2.v = null;
                                    n1kVar2.w = null;
                                    n1kVar2.x = i;
                                    n1kVar2.A = 5;
                                    if (mbjVar.i(str2, n1kVar2) != jc3Var) {
                                        if (i != 0) {
                                            gujVar = this.p;
                                            n1kVar2.v = null;
                                            n1kVar2.x = i;
                                            n1kVar2.A = 6;
                                            if (gujVar.a(n1kVar2) == jc3Var) {
                                            }
                                        }
                                    }
                                }
                            }
                            return woiVar;
                        }
                    }
                    return jc3Var;
                case 2:
                    d26.N(objY);
                    t9j t9jVar3 = this.d;
                    n1kVar2.A = 3;
                    bm2 bm2Var3 = t9jVar3.a;
                    objY = bm2Var3.e(qo6.b, "account/settings", d60.t, new xdi(bm2Var3, (byte) 8), n1kVar2);
                    if (objY != jc3Var) {
                        w9jVar = (w9j) ((pbd) objY).d;
                        if (w9jVar != null) {
                            abj abjVar3 = mbjVar.w;
                            n1kVar2.v = strE;
                            n1kVar2.w = strE;
                            n1kVar2.A = 4;
                            objY = bf3.v(abjVar3, n1kVar2);
                            if (objY != jc3Var) {
                                str2 = strE;
                                i = !e77.i(strE, objY) ? 1 : 0;
                                n1kVar2.v = null;
                                n1kVar2.w = null;
                                n1kVar2.x = i;
                                n1kVar2.A = 5;
                                if (mbjVar.i(str2, n1kVar2) != jc3Var) {
                                    if (i != 0) {
                                        gujVar = this.p;
                                        n1kVar2.v = null;
                                        n1kVar2.x = i;
                                        n1kVar2.A = 6;
                                        if (gujVar.a(n1kVar2) == jc3Var) {
                                        }
                                    }
                                }
                            }
                        }
                        return woiVar;
                    }
                    return jc3Var;
                case 3:
                    d26.N(objY);
                    w9jVar = (w9j) ((pbd) objY).d;
                    if (w9jVar != null) {
                        abj abjVar4 = mbjVar.w;
                        n1kVar2.v = strE;
                        n1kVar2.w = strE;
                        n1kVar2.A = 4;
                        objY = bf3.v(abjVar4, n1kVar2);
                        if (objY != jc3Var) {
                            str2 = strE;
                            i = !e77.i(strE, objY) ? 1 : 0;
                            n1kVar2.v = null;
                            n1kVar2.w = null;
                            n1kVar2.x = i;
                            n1kVar2.A = 5;
                            if (mbjVar.i(str2, n1kVar2) != jc3Var) {
                                if (i != 0) {
                                    gujVar = this.p;
                                    n1kVar2.v = null;
                                    n1kVar2.x = i;
                                    n1kVar2.A = 6;
                                    if (gujVar.a(n1kVar2) == jc3Var) {
                                    }
                                }
                            }
                        }
                        return jc3Var;
                    }
                    return woiVar;
                case 4:
                    strE = n1kVar2.w;
                    str2 = (String) n1kVar2.v;
                    d26.N(objY);
                    i = !e77.i(strE, objY) ? 1 : 0;
                    n1kVar2.v = null;
                    n1kVar2.w = null;
                    n1kVar2.x = i;
                    n1kVar2.A = 5;
                    if (mbjVar.i(str2, n1kVar2) != jc3Var) {
                        if (i != 0) {
                            gujVar = this.p;
                            n1kVar2.v = null;
                            n1kVar2.x = i;
                            n1kVar2.A = 6;
                            if (gujVar.a(n1kVar2) == jc3Var) {
                            }
                        }
                        return woiVar;
                    }
                    return jc3Var;
                case 5:
                    i = n1kVar2.x;
                    d26.N(objY);
                    if (i != 0) {
                        gujVar = this.p;
                        n1kVar2.v = null;
                        n1kVar2.x = i;
                        n1kVar2.A = 6;
                        if (gujVar.a(n1kVar2) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                case 6:
                    d26.N(objY);
                    return woiVar;
                default:
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (IOException e) {
            leg.X0(str3, null, "Account settings read failed: " + e.getMessage(), false);
        } catch (o9e e2) {
            leg.X0(str3, null, "Account settings unreadable: " + e2.getMessage(), false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0148 A[Catch: IOException -> 0x03f9, TRY_LEAVE, TryCatch #0 {IOException -> 0x03f9, blocks: (B:24:0x0130, B:29:0x0144, B:31:0x0148, B:27:0x013c), top: B:127:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x015e  */
    /* JADX WARN: Code duplicated, block: B:35:0x016c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0183  */
    /* JADX WARN: Code duplicated, block: B:41:0x018a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0198 A[PHI: r4
      0x0198: PHI (r4v3 ylj) = (r4v2 ylj), (r4v4 ylj) binds: [B:43:0x0196, B:21:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:61:0x0202  */
    /* JADX WARN: Code duplicated, block: B:64:0x020d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0217  */
    /* JADX WARN: Code duplicated, block: B:67:0x021a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0222 A[PHI: r18
      0x0222: PHI (r18v20 java.util.Set) = (r18v18 java.util.Set), (r18v21 java.util.Set) binds: [B:68:0x0220, B:62:0x020a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0225  */
    /* JADX WARN: Code duplicated, block: B:72:0x022d A[PHI: r18
      0x022d: PHI (r18v26 java.util.Set) = 
      (r18v17 java.util.Set)
      (r18v18 java.util.Set)
      (r18v19 java.util.Set)
      (r18v21 java.util.Set)
      (r18v22 java.util.Set)
      (r18v24 java.util.Set)
      (r18v27 java.util.Set)
     binds: [B:71:0x022b, B:68:0x0220, B:65:0x0215, B:62:0x020a, B:59:0x01fd, B:55:0x01ee, B:53:0x01e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0230  */
    /* JADX WARN: Code duplicated, block: B:76:0x0279  */
    /* JADX WARN: Code duplicated, block: B:79:0x0287  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:84:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x0300  */
    /* JADX WARN: Code duplicated, block: B:89:0x030a  */
    /* JADX WARN: Failed to find 'out' block for switch in B:52:0x01e0. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.String, java.util.Iterator, java.util.Set, xbj, ylj] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x02ea -> B:16:0x009d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x033e -> B:47:0x01c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x036e -> B:90:0x031a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object x(defpackage.la3 r30) {
        /*
            Method dump skipped, instruction units count: 1108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2k.x(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(la3 la3Var) {
        p1k p1kVar;
        Object objH;
        if (la3Var instanceof p1k) {
            p1kVar = (p1k) la3Var;
            int i = p1kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                p1kVar.x = i - Integer.MIN_VALUE;
            } else {
                p1kVar = new p1k(this, la3Var);
            }
        } else {
            p1kVar = new p1k(this, la3Var);
        }
        Object obj = p1kVar.v;
        int i2 = p1kVar.x;
        l6k l6kVar = this.e;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            p1kVar.x = 1;
            if (l6kVar.u(p1kVar) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            d26.N(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        p1kVar.x = 3;
        objH = H(p1kVar);
        if (objH != obj2) {
            return obj2;
        }
        return objH;
        p1kVar.x = 2;
        Object objP = l6kVar.p("reconcile", p1kVar);
        if (objP != obj2) {
            objP = woi.a;
        }
        if (objP != obj2) {
            p1kVar.x = 3;
            objH = H(p1kVar);
            if (objH != obj2) {
                return objH;
            }
        }
        return obj2;
    }

    public final chc z(chc chcVar, String str) {
        leg.X0(this.w.a, null, bjb.p("Notes catch-up failed: ", str), false);
        return chc.a(chcVar, 0, chcVar.c + 1, ql2.g1(chcVar.e, cng.x), 35);
    }
}
