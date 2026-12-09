package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i8j {
    public final zsg a;
    public final mmg b;
    public final mmg c;
    public final cof d;
    public final jt8 e;
    public final fr7 f;
    public final j4e g;
    public final ef8 h;

    public i8j(zsg zsgVar, mmg mmgVar, mmg mmgVar2, cof cofVar, jt8 jt8Var, fr7 fr7Var, j4e j4eVar) {
        zsgVar.getClass();
        mmgVar.getClass();
        mmgVar2.getClass();
        cofVar.getClass();
        jt8Var.getClass();
        fr7Var.getClass();
        j4eVar.getClass();
        this.a = zsgVar;
        this.b = mmgVar;
        this.c = mmgVar2;
        this.d = cofVar;
        this.e = jt8Var;
        this.f = fr7Var;
        this.g = j4eVar;
        this.h = new ef8("WatermarkOwnerGuard");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(wv0 wv0Var, String str, la3 la3Var) {
        g8j g8jVar;
        String str2;
        String str3 = this.h.a;
        if (la3Var instanceof g8j) {
            g8jVar = (g8j) la3Var;
            int i = g8jVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g8jVar.z = i - Integer.MIN_VALUE;
            } else {
                g8jVar = new g8j(this, la3Var);
            }
        } else {
            g8jVar = new g8j(this, la3Var);
        }
        Object objU = g8jVar.x;
        int i2 = g8jVar.z;
        zsg zsgVar = this.a;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objU);
            g8jVar.v = wv0Var;
            g8jVar.w = str;
            g8jVar.z = 1;
            objU = zsgVar.u(wv0Var, g8jVar);
            if (objU != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 == 4) {
                    str2 = g8jVar.w;
                    wv0Var = g8jVar.v;
                    d26.N(objU);
                } else if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(objU);
            return woiVar;
        }
        str = g8jVar.w;
        wv0Var = g8jVar.v;
        d26.N(objU);
        g8jVar.v = null;
        g8jVar.w = null;
        g8jVar.z = 5;
        if (zsgVar.x0(wv0Var, str2, g8jVar) == obj) {
            return obj;
        }
        return woiVar;
        String str4 = (String) objU;
        if (str == null) {
            if (str4 == null) {
                leg.X0(str3, null, wv0Var + " login without an account slug; ownership unchecked", false);
                return woiVar;
            }
            leg.X0(str3, null, wv0Var + " login without an account slug; can't match owner " + str4 + ", treating as changed", false);
            g8jVar.v = null;
            g8jVar.w = null;
            g8jVar.z = 2;
            if (b(wv0Var, g8jVar) == obj) {
                return obj;
            }
            return woiVar;
        }
        if (str4 == null) {
            g8jVar.v = null;
            g8jVar.w = null;
            g8jVar.z = 3;
            if (zsgVar.x0(wv0Var, str, g8jVar) == obj) {
                return obj;
            }
            return woiVar;
        }
        if (!str4.equals(str)) {
            leg.X0(str3, null, wv0Var + " account changed (" + str4 + " -> " + str + "); clearing watermarks for a full re-pull", false);
            g8jVar.v = wv0Var;
            g8jVar.w = str;
            g8jVar.z = 4;
            if (b(wv0Var, g8jVar) != obj) {
                str2 = str;
                g8jVar.v = null;
                g8jVar.w = null;
                g8jVar.z = 5;
                if (zsgVar.x0(wv0Var, str2, g8jVar) == obj) {
                }
            }
            return obj;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c9 A[PHI: r12
      0x00c9: PHI (r12v3 wv0) = (r12v1 wv0), (r12v1 wv0), (r12v1 wv0), (r12v1 wv0), (r12v7 wv0) binds: [B:44:0x00c7, B:39:0x00b0, B:36:0x00a3, B:31:0x0090, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e6 A[PHI: r12
      0x00e6: PHI (r12v10 wv0) = (r12v8 wv0), (r12v11 wv0) binds: [B:49:0x00e4, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f2 A[PHI: r12
      0x00f2: PHI (r12v12 wv0) = (r12v10 wv0), (r12v13 wv0) binds: [B:51:0x00f0, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fe A[PHI: r12
      0x00fe: PHI (r12v14 wv0) = (r12v12 wv0), (r12v15 wv0) binds: [B:53:0x00fc, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(wv0 wv0Var, la3 la3Var) {
        h8j h8jVar;
        int iOrdinal;
        byte b;
        Object objM0;
        Object objM1;
        wv0 wv0Var2;
        wv0 wv0Var3;
        if (la3Var instanceof h8j) {
            h8jVar = (h8j) la3Var;
            int i = h8jVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                h8jVar.y = i - Integer.MIN_VALUE;
            } else {
                h8jVar = new h8j(this, la3Var);
            }
        } else {
            h8jVar = new h8j(this, la3Var);
        }
        h8j h8jVar2 = h8jVar;
        Object obj = h8jVar2.w;
        int i2 = h8jVar2.y;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        zsg zsgVar = this.a;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj);
                h8jVar2.v = wv0Var;
                h8jVar2.y = 1;
                if (zsgVar.h0(wv0Var, true, h8jVar2) != jc3Var) {
                    iOrdinal = wv0Var.ordinal();
                    b = 24;
                    if (iOrdinal != 0) {
                        h8jVar2.v = wv0Var;
                        h8jVar2.y = 2;
                        objM0 = leg.M0(h8jVar2, new pse(ja3Var, b), this.b.a, false, true);
                        if (objM0 != jc3Var) {
                            objM0 = woiVar;
                        }
                        if (objM0 != jc3Var) {
                            wv0Var2 = wv0Var;
                            h8jVar2.v = wv0Var2;
                            h8jVar2.y = 6;
                            if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                                wv0Var3 = wv0Var2;
                                h8jVar2.v = wv0Var3;
                                h8jVar2.y = 7;
                                if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                                    h8jVar2.v = wv0Var3;
                                    h8jVar2.y = 8;
                                    if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                                        h8jVar2.v = wv0Var3;
                                        h8jVar2.y = 9;
                                        if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                            h8jVar2.v = null;
                                            h8jVar2.y = 10;
                                            if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (iOrdinal != 1) {
                        h8jVar2.v = wv0Var;
                        h8jVar2.y = 3;
                        if (this.d.a(h8jVar2) != jc3Var) {
                            wv0Var2 = wv0Var;
                            h8jVar2.v = wv0Var2;
                            h8jVar2.y = 6;
                            if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                                wv0Var3 = wv0Var2;
                                h8jVar2.v = wv0Var3;
                                h8jVar2.y = 7;
                                if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                                    h8jVar2.v = wv0Var3;
                                    h8jVar2.y = 8;
                                    if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                                        h8jVar2.v = wv0Var3;
                                        h8jVar2.y = 9;
                                        if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                            h8jVar2.v = null;
                                            h8jVar2.y = 10;
                                            if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (iOrdinal != 2) {
                        h8jVar2.v = wv0Var;
                        h8jVar2.y = 4;
                        if (this.e.a(h8jVar2) != jc3Var) {
                            wv0Var2 = wv0Var;
                            h8jVar2.v = wv0Var2;
                            h8jVar2.y = 6;
                            if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                                wv0Var3 = wv0Var2;
                                h8jVar2.v = wv0Var3;
                                h8jVar2.y = 7;
                                if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                                    h8jVar2.v = wv0Var3;
                                    h8jVar2.y = 8;
                                    if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                                        h8jVar2.v = wv0Var3;
                                        h8jVar2.y = 9;
                                        if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                            h8jVar2.v = null;
                                            h8jVar2.y = 10;
                                            if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (iOrdinal == 3) {
                            qp3.c();
                            return null;
                        }
                        h8jVar2.v = wv0Var;
                        h8jVar2.y = 5;
                        objM1 = leg.M0(h8jVar2, new pse(ja3Var, b), this.c.a, false, true);
                        if (objM1 != jc3Var) {
                            objM1 = woiVar;
                        }
                        if (objM1 != jc3Var) {
                            wv0Var2 = wv0Var;
                            h8jVar2.v = wv0Var2;
                            h8jVar2.y = 6;
                            if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                                wv0Var3 = wv0Var2;
                                h8jVar2.v = wv0Var3;
                                h8jVar2.y = 7;
                                if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                                    h8jVar2.v = wv0Var3;
                                    h8jVar2.y = 8;
                                    if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                                        h8jVar2.v = wv0Var3;
                                        h8jVar2.y = 9;
                                        if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                            h8jVar2.v = null;
                                            h8jVar2.y = 10;
                                            if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                wv0Var = h8jVar2.v;
                d26.N(obj);
                iOrdinal = wv0Var.ordinal();
                b = 24;
                if (iOrdinal != 0) {
                    h8jVar2.v = wv0Var;
                    h8jVar2.y = 2;
                    objM0 = leg.M0(h8jVar2, new pse(ja3Var, b), this.b.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woiVar;
                    }
                    if (objM0 != jc3Var) {
                        wv0Var2 = wv0Var;
                        h8jVar2.v = wv0Var2;
                        h8jVar2.y = 6;
                        if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                            wv0Var3 = wv0Var2;
                            h8jVar2.v = wv0Var3;
                            h8jVar2.y = 7;
                            if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                                h8jVar2.v = wv0Var3;
                                h8jVar2.y = 8;
                                if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                                    h8jVar2.v = wv0Var3;
                                    h8jVar2.y = 9;
                                    if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                        h8jVar2.v = null;
                                        h8jVar2.y = 10;
                                        if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                            return woiVar;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (iOrdinal != 1) {
                    h8jVar2.v = wv0Var;
                    h8jVar2.y = 3;
                    if (this.d.a(h8jVar2) != jc3Var) {
                        wv0Var2 = wv0Var;
                        h8jVar2.v = wv0Var2;
                        h8jVar2.y = 6;
                        if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                            wv0Var3 = wv0Var2;
                            h8jVar2.v = wv0Var3;
                            h8jVar2.y = 7;
                            if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                                h8jVar2.v = wv0Var3;
                                h8jVar2.y = 8;
                                if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                                    h8jVar2.v = wv0Var3;
                                    h8jVar2.y = 9;
                                    if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                        h8jVar2.v = null;
                                        h8jVar2.y = 10;
                                        if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                            return woiVar;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (iOrdinal != 2) {
                    h8jVar2.v = wv0Var;
                    h8jVar2.y = 4;
                    if (this.e.a(h8jVar2) != jc3Var) {
                        wv0Var2 = wv0Var;
                        h8jVar2.v = wv0Var2;
                        h8jVar2.y = 6;
                        if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                            wv0Var3 = wv0Var2;
                            h8jVar2.v = wv0Var3;
                            h8jVar2.y = 7;
                            if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                                h8jVar2.v = wv0Var3;
                                h8jVar2.y = 8;
                                if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                                    h8jVar2.v = wv0Var3;
                                    h8jVar2.y = 9;
                                    if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                        h8jVar2.v = null;
                                        h8jVar2.y = 10;
                                        if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                            return woiVar;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (iOrdinal == 3) {
                        qp3.c();
                        return null;
                    }
                    h8jVar2.v = wv0Var;
                    h8jVar2.y = 5;
                    objM1 = leg.M0(h8jVar2, new pse(ja3Var, b), this.c.a, false, true);
                    if (objM1 != jc3Var) {
                        objM1 = woiVar;
                    }
                    if (objM1 != jc3Var) {
                        wv0Var2 = wv0Var;
                        h8jVar2.v = wv0Var2;
                        h8jVar2.y = 6;
                        if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                            wv0Var3 = wv0Var2;
                            h8jVar2.v = wv0Var3;
                            h8jVar2.y = 7;
                            if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                                h8jVar2.v = wv0Var3;
                                h8jVar2.y = 8;
                                if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                                    h8jVar2.v = wv0Var3;
                                    h8jVar2.y = 9;
                                    if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                        h8jVar2.v = null;
                                        h8jVar2.y = 10;
                                        if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                            return woiVar;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
            case 3:
            case 4:
            case 5:
                wv0Var = h8jVar2.v;
                d26.N(obj);
                wv0Var2 = wv0Var;
                h8jVar2.v = wv0Var2;
                h8jVar2.y = 6;
                if (this.g.b(wv0Var2, 0L, false, h8jVar2) != jc3Var) {
                    wv0Var3 = wv0Var2;
                    h8jVar2.v = wv0Var3;
                    h8jVar2.y = 7;
                    if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                        h8jVar2.v = wv0Var3;
                        h8jVar2.y = 8;
                        if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                            h8jVar2.v = wv0Var3;
                            h8jVar2.y = 9;
                            if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                                h8jVar2.v = null;
                                h8jVar2.y = 10;
                                if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                    return woiVar;
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 6:
                wv0Var3 = h8jVar2.v;
                d26.N(obj);
                h8jVar2.v = wv0Var3;
                h8jVar2.y = 7;
                if (zsgVar.g(wv0Var3, h8jVar2) != jc3Var) {
                    h8jVar2.v = wv0Var3;
                    h8jVar2.y = 8;
                    if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                        h8jVar2.v = wv0Var3;
                        h8jVar2.y = 9;
                        if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                            h8jVar2.v = null;
                            h8jVar2.y = 10;
                            if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                                return woiVar;
                            }
                        }
                    }
                }
                return jc3Var;
            case 7:
                wv0Var3 = h8jVar2.v;
                d26.N(obj);
                h8jVar2.v = wv0Var3;
                h8jVar2.y = 8;
                if (zsgVar.c(wv0Var3, h8jVar2) != jc3Var) {
                    h8jVar2.v = wv0Var3;
                    h8jVar2.y = 9;
                    if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                        h8jVar2.v = null;
                        h8jVar2.y = 10;
                        if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
            case 8:
                wv0Var3 = h8jVar2.v;
                d26.N(obj);
                h8jVar2.v = wv0Var3;
                h8jVar2.y = 9;
                if (zsgVar.d(wv0Var3, h8jVar2) != jc3Var) {
                    h8jVar2.v = null;
                    h8jVar2.y = 10;
                    if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            case 9:
                wv0Var3 = h8jVar2.v;
                d26.N(obj);
                h8jVar2.v = null;
                h8jVar2.y = 10;
                if (this.f.a(wv0Var3, h8jVar2) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 10:
                d26.N(obj);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
