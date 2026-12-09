package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class vwi extends iwi {
    public final a66 b;
    public final bxi c;
    public String d;
    public boolean e;
    public kh4 f;
    public long g;
    public boolean h;
    public boolean i;
    public et5 j;
    public final f4b k;
    public yi1 l;
    public final f4b m;
    public long n;
    public float o;
    public float p;
    public final iqd q;

    public vwi(a66 a66Var, bxi bxiVar) {
        this.b = a66Var;
        this.c = bxiVar;
        a66Var.i = new pdi(this, (byte) 7);
        this.d = "";
        this.e = true;
        this.g = 0L;
        this.h = false;
        this.j = new avi((byte) 5);
        this.k = tl8.B(null);
        this.m = tl8.B(new ysf(0L));
        this.n = 9205357640488583168L;
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = new iqd((Object) this, (byte) 18);
    }

    @Override // defpackage.iwi
    public final void a(ph4 ph4Var) {
        e(ph4Var, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:106:0x025c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0260 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0262  */
    /* JADX WARN: Code duplicated, block: B:111:0x026d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0270  */
    /* JADX WARN: Code duplicated, block: B:114:0x0278  */
    /* JADX WARN: Code duplicated, block: B:116:0x0281  */
    /* JADX WARN: Code duplicated, block: B:119:0x0288  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    /* JADX WARN: Code duplicated, block: B:51:0x010f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:60:0x012d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x012f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0141 A[PHI: r16
      0x0141: PHI (r16v4 f4b) = (r16v0 f4b), (r16v1 f4b), (r16v1 f4b), (r16v1 f4b), (r16v5 f4b) binds: [B:81:0x016a, B:71:0x0155, B:72:0x0157, B:79:0x0167, B:65:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0143 A[PHI: r16
      0x0143: PHI (r16v2 f4b) = (r16v1 f4b), (r16v5 f4b) binds: [B:79:0x0167, B:65:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x0149  */
    /* JADX WARN: Code duplicated, block: B:72:0x0157 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0166  */
    /* JADX WARN: Code duplicated, block: B:81:0x016a  */
    /* JADX WARN: Code duplicated, block: B:83:0x016f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    /* JADX WARN: Code duplicated, block: B:87:0x017f  */
    /* JADX WARN: Code duplicated, block: B:89:0x018a  */
    /* JADX WARN: Code duplicated, block: B:92:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0191  */
    /* JADX WARN: Code duplicated, block: B:94:0x019a  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(ph4 ph4Var, float f, dm2 dm2Var) {
        ?? r3;
        char c;
        long j;
        boolean z;
        long jCeil;
        kh4 kh4Var;
        boolean z2;
        f4b f4bVar;
        kh4 kh4Var2;
        int iB;
        hv hvVar;
        boolean z3;
        yi1 yi1Var;
        long jC;
        ph4 ph4Var2;
        dm2 dm2Var2;
        dm2 dm2Var3;
        hv hvVar2;
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        hv hvVarA;
        fs fsVarA;
        int i;
        int i2;
        a66 a66Var = this.b;
        boolean z4 = a66Var.d;
        f4b f4bVar2 = this.k;
        if (!z4 || a66Var.e == 16) {
            r3 = 0;
        } else {
            dm2 dm2Var4 = (dm2) f4bVar2.getValue();
            if (!(dm2Var4 instanceof yi1) ? dm2Var4 == null : (i2 = ((yi1) dm2Var4).c) == 5 || i2 == 3) {
                r3 = 0;
            } else if (!(dm2Var instanceof yi1) ? dm2Var == null : (i = ((yi1) dm2Var).c) == 5 || i == 3) {
                r3 = 0;
            } else {
                r3 = 1;
            }
        }
        if (!this.i && !ysf.a(this.n, 9205357640488583168L) && !ysf.a(this.n, ph4Var.i())) {
            this.i = true;
            if (!a57.b(this.g, 0L)) {
                this.f = null;
            }
        }
        int iRound = Math.round(Float.intBitsToFloat((int) (ph4Var.i() >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)));
        bxi bxiVar = this.c;
        if (bxiVar != 0 && !this.i && iRound >= 1 && iRound2 >= 1) {
            c = ' ';
            if (Math.abs(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - iRound) < 0.01f) {
                j = 4294967295L;
                z = Math.abs(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - ((float) iRound2)) < 0.01f;
                if (z) {
                    jCeil = (((long) iRound) << c) | (((long) iRound2) & j);
                } else {
                    jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (ph4Var.i() & j))))) & j) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (ph4Var.i() >> c))))) << c);
                }
                kh4Var = this.f;
                if (z) {
                    if (kh4Var == null && a57.b(jCeil, this.g) && r3 == this.h) {
                        z2 = false;
                    } else {
                        kh4Var = bxiVar.a(r3, jCeil);
                        if (kh4Var != this.f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.f = kh4Var;
                        this.g = jCeil;
                        this.h = r3;
                    }
                } else if (kh4Var == null) {
                    kh4Var = new kh4();
                    this.f = kh4Var;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    f4bVar = f4bVar2;
                    if (kh4Var.a == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    if (this.e) {
                        f4bVar = f4bVar2;
                    } else {
                        f4bVar = f4bVar2;
                        if (ysf.a(this.n, ph4Var.i()) && !z2) {
                            kh4Var2 = this.f;
                            if (kh4Var2 != null || (hvVar = kh4Var2.a) == null) {
                                iB = 0;
                            } else {
                                iB = hvVar.b();
                            }
                            if (r3 == iB) {
                                z3 = false;
                            }
                        }
                    }
                    z3 = true;
                }
                if (z3 || z2) {
                    if (r3 == 1) {
                        jC = a66Var.e;
                        if (wl2.d(jC) != 1.0f) {
                            jC = wl2.c(1.0f, jC);
                        }
                        yi1Var = new yi1(5, jC);
                    } else {
                        yi1Var = null;
                    }
                    this.l = yi1Var;
                }
                if (z3) {
                    if (z) {
                        fIntBitsToFloat = (int) (jCeil >> c);
                        fIntBitsToFloat2 = (int) (jCeil & j);
                    } else {
                        fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> c));
                        fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & j));
                    }
                    f4b f4bVar3 = this.m;
                    this.o = fIntBitsToFloat / Float.intBitsToFloat((int) (((ysf) f4bVar3.getValue()).a >> c));
                    this.p = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((ysf) f4bVar3.getValue()).a & j));
                    eh7 layoutDirection = ph4Var.getLayoutDirection();
                    hvVarA = kh4Var.a;
                    fsVarA = kh4Var.b;
                    if (hvVarA != null || fsVarA == null) {
                        hvVarA = dtk.a((int) (jCeil >> c), (int) (jCeil & j), r3, 24);
                        fsVarA = gs.a(hvVarA);
                        kh4Var.a = hvVarA;
                        kh4Var.b = fsVarA;
                        kh4Var.d = r3;
                    } else {
                        int i3 = (int) (jCeil >> c);
                        Bitmap bitmap = hvVarA.a;
                        if (i3 > bitmap.getWidth() || ((int) (jCeil & j)) > bitmap.getHeight() || kh4Var.d != r3) {
                            hvVarA = dtk.a((int) (jCeil >> c), (int) (jCeil & j), r3, 24);
                            fsVarA = gs.a(hvVarA);
                            kh4Var.a = hvVarA;
                            kh4Var.b = fsVarA;
                            kh4Var.d = r3;
                        }
                    }
                    kh4Var.c = jCeil;
                    oy1 oy1Var = kh4Var.e;
                    ny1 ny1Var = oy1Var.q;
                    long jP = d26.P(jCeil);
                    w04 w04Var = ny1Var.a;
                    eh7 eh7Var = ny1Var.b;
                    my1 my1Var = ny1Var.c;
                    fs fsVar = fsVarA;
                    long j2 = ny1Var.d;
                    ph4Var2 = ph4Var;
                    ny1Var.a = ph4Var2;
                    ny1Var.b = layoutDirection;
                    ny1Var.c = fsVar;
                    ny1Var.d = jP;
                    fsVar.j();
                    ph4.H0(oy1Var, -72057594037927936L, 0L, 0L, 0.0f, null, 0, 62);
                    this.q.j(oy1Var);
                    fsVar.q();
                    ny1Var.a = w04Var;
                    ny1Var.b = eh7Var;
                    ny1Var.c = my1Var;
                    ny1Var.d = j2;
                    hvVarA.a.prepareToDraw();
                } else {
                    ph4Var2 = ph4Var;
                }
                if (z3 || z2) {
                    this.e = false;
                    this.n = ph4Var2.i();
                }
                if (dm2Var != null) {
                    dm2Var3 = dm2Var;
                } else {
                    if (((dm2) f4bVar.getValue()) != null) {
                        dm2Var2 = (dm2) f4bVar.getValue();
                    } else {
                        dm2Var2 = this.l;
                    }
                    dm2Var3 = dm2Var2;
                }
                hvVar2 = kh4Var.a;
                if (hvVar2 == null) {
                    j17.c("drawCachedImage must be invoked first before attempting to draw the result into another destination");
                }
                ph4.t(ph4Var2, hvVar2, kh4Var.c, 0L, f, dm2Var3, 0, 858);
            }
            if (z) {
                jCeil = (((long) iRound) << c) | (((long) iRound2) & j);
            } else {
                jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (ph4Var.i() & j))))) & j) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (ph4Var.i() >> c))))) << c);
            }
            kh4Var = this.f;
            if (z) {
                if (kh4Var == null) {
                }
                kh4Var = bxiVar.a(r3, jCeil);
                if (kh4Var != this.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.f = kh4Var;
                this.g = jCeil;
                this.h = r3;
            } else if (kh4Var == null) {
                kh4Var = new kh4();
                this.f = kh4Var;
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                f4bVar = f4bVar2;
                if (kh4Var.a == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                if (this.e) {
                    f4bVar = f4bVar2;
                    if (ysf.a(this.n, ph4Var.i())) {
                        kh4Var2 = this.f;
                        if (kh4Var2 != null) {
                            iB = 0;
                        } else {
                            iB = 0;
                        }
                        if (r3 == iB) {
                            z3 = false;
                        }
                    }
                } else {
                    f4bVar = f4bVar2;
                }
                z3 = true;
            }
            if (z3) {
                if (r3 == 1) {
                    jC = a66Var.e;
                    if (wl2.d(jC) != 1.0f) {
                        jC = wl2.c(1.0f, jC);
                    }
                    yi1Var = new yi1(5, jC);
                } else {
                    yi1Var = null;
                }
                this.l = yi1Var;
            } else {
                if (r3 == 1) {
                    jC = a66Var.e;
                    if (wl2.d(jC) != 1.0f) {
                        jC = wl2.c(1.0f, jC);
                    }
                    yi1Var = new yi1(5, jC);
                } else {
                    yi1Var = null;
                }
                this.l = yi1Var;
            }
            if (z3) {
                if (z) {
                    fIntBitsToFloat = (int) (jCeil >> c);
                    fIntBitsToFloat2 = (int) (jCeil & j);
                } else {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> c));
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & j));
                }
                f4b f4bVar4 = this.m;
                this.o = fIntBitsToFloat / Float.intBitsToFloat((int) (((ysf) f4bVar4.getValue()).a >> c));
                this.p = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((ysf) f4bVar4.getValue()).a & j));
                eh7 layoutDirection2 = ph4Var.getLayoutDirection();
                hvVarA = kh4Var.a;
                fsVarA = kh4Var.b;
                if (hvVarA != null) {
                    hvVarA = dtk.a((int) (jCeil >> c), (int) (jCeil & j), r3, 24);
                    fsVarA = gs.a(hvVarA);
                    kh4Var.a = hvVarA;
                    kh4Var.b = fsVarA;
                    kh4Var.d = r3;
                } else {
                    hvVarA = dtk.a((int) (jCeil >> c), (int) (jCeil & j), r3, 24);
                    fsVarA = gs.a(hvVarA);
                    kh4Var.a = hvVarA;
                    kh4Var.b = fsVarA;
                    kh4Var.d = r3;
                }
                kh4Var.c = jCeil;
                oy1 oy1Var2 = kh4Var.e;
                ny1 ny1Var2 = oy1Var2.q;
                long jP2 = d26.P(jCeil);
                w04 w04Var2 = ny1Var2.a;
                eh7 eh7Var2 = ny1Var2.b;
                my1 my1Var2 = ny1Var2.c;
                fs fsVar2 = fsVarA;
                long j3 = ny1Var2.d;
                ph4Var2 = ph4Var;
                ny1Var2.a = ph4Var2;
                ny1Var2.b = layoutDirection2;
                ny1Var2.c = fsVar2;
                ny1Var2.d = jP2;
                fsVar2.j();
                ph4.H0(oy1Var2, -72057594037927936L, 0L, 0L, 0.0f, null, 0, 62);
                this.q.j(oy1Var2);
                fsVar2.q();
                ny1Var2.a = w04Var2;
                ny1Var2.b = eh7Var2;
                ny1Var2.c = my1Var2;
                ny1Var2.d = j3;
                hvVarA.a.prepareToDraw();
            } else {
                ph4Var2 = ph4Var;
            }
            if (z3) {
                this.e = false;
                this.n = ph4Var2.i();
            } else {
                this.e = false;
                this.n = ph4Var2.i();
            }
            if (dm2Var != null) {
                dm2Var3 = dm2Var;
            } else {
                if (((dm2) f4bVar.getValue()) != null) {
                    dm2Var2 = (dm2) f4bVar.getValue();
                } else {
                    dm2Var2 = this.l;
                }
                dm2Var3 = dm2Var2;
            }
            hvVar2 = kh4Var.a;
            if (hvVar2 == null) {
                j17.c("drawCachedImage must be invoked first before attempting to draw the result into another destination");
            }
            ph4.t(ph4Var2, hvVar2, kh4Var.c, 0L, f, dm2Var3, 0, 858);
        }
        c = ' ';
        j = 4294967295L;
        if (z) {
            jCeil = (((long) iRound) << c) | (((long) iRound2) & j);
        } else {
            jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (ph4Var.i() & j))))) & j) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (ph4Var.i() >> c))))) << c);
        }
        kh4Var = this.f;
        if (z) {
            if (kh4Var == null) {
            }
            kh4Var = bxiVar.a(r3, jCeil);
            if (kh4Var != this.f) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f = kh4Var;
            this.g = jCeil;
            this.h = r3;
        } else if (kh4Var == null) {
            kh4Var = new kh4();
            this.f = kh4Var;
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            f4bVar = f4bVar2;
            if (kh4Var.a == null) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            if (this.e) {
                f4bVar = f4bVar2;
                if (ysf.a(this.n, ph4Var.i())) {
                    kh4Var2 = this.f;
                    if (kh4Var2 != null) {
                        iB = 0;
                    } else {
                        iB = 0;
                    }
                    if (r3 == iB) {
                        z3 = false;
                    }
                }
            } else {
                f4bVar = f4bVar2;
            }
            z3 = true;
        }
        if (z3) {
            if (r3 == 1) {
                jC = a66Var.e;
                if (wl2.d(jC) != 1.0f) {
                    jC = wl2.c(1.0f, jC);
                }
                yi1Var = new yi1(5, jC);
            } else {
                yi1Var = null;
            }
            this.l = yi1Var;
        } else {
            if (r3 == 1) {
                jC = a66Var.e;
                if (wl2.d(jC) != 1.0f) {
                    jC = wl2.c(1.0f, jC);
                }
                yi1Var = new yi1(5, jC);
            } else {
                yi1Var = null;
            }
            this.l = yi1Var;
        }
        if (z3) {
            if (z) {
                fIntBitsToFloat = (int) (jCeil >> c);
                fIntBitsToFloat2 = (int) (jCeil & j);
            } else {
                fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> c));
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & j));
            }
            f4b f4bVar5 = this.m;
            this.o = fIntBitsToFloat / Float.intBitsToFloat((int) (((ysf) f4bVar5.getValue()).a >> c));
            this.p = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((ysf) f4bVar5.getValue()).a & j));
            eh7 layoutDirection3 = ph4Var.getLayoutDirection();
            hvVarA = kh4Var.a;
            fsVarA = kh4Var.b;
            if (hvVarA != null) {
                hvVarA = dtk.a((int) (jCeil >> c), (int) (jCeil & j), r3, 24);
                fsVarA = gs.a(hvVarA);
                kh4Var.a = hvVarA;
                kh4Var.b = fsVarA;
                kh4Var.d = r3;
            } else {
                hvVarA = dtk.a((int) (jCeil >> c), (int) (jCeil & j), r3, 24);
                fsVarA = gs.a(hvVarA);
                kh4Var.a = hvVarA;
                kh4Var.b = fsVarA;
                kh4Var.d = r3;
            }
            kh4Var.c = jCeil;
            oy1 oy1Var3 = kh4Var.e;
            ny1 ny1Var3 = oy1Var3.q;
            long jP3 = d26.P(jCeil);
            w04 w04Var3 = ny1Var3.a;
            eh7 eh7Var3 = ny1Var3.b;
            my1 my1Var3 = ny1Var3.c;
            fs fsVar3 = fsVarA;
            long j4 = ny1Var3.d;
            ph4Var2 = ph4Var;
            ny1Var3.a = ph4Var2;
            ny1Var3.b = layoutDirection3;
            ny1Var3.c = fsVar3;
            ny1Var3.d = jP3;
            fsVar3.j();
            ph4.H0(oy1Var3, -72057594037927936L, 0L, 0L, 0.0f, null, 0, 62);
            this.q.j(oy1Var3);
            fsVar3.q();
            ny1Var3.a = w04Var3;
            ny1Var3.b = eh7Var3;
            ny1Var3.c = my1Var3;
            ny1Var3.d = j4;
            hvVarA.a.prepareToDraw();
        } else {
            ph4Var2 = ph4Var;
        }
        if (z3) {
            this.e = false;
            this.n = ph4Var2.i();
        } else {
            this.e = false;
            this.n = ph4Var2.i();
        }
        if (dm2Var != null) {
            dm2Var3 = dm2Var;
        } else {
            if (((dm2) f4bVar.getValue()) != null) {
                dm2Var2 = (dm2) f4bVar.getValue();
            } else {
                dm2Var2 = this.l;
            }
            dm2Var3 = dm2Var2;
        }
        hvVar2 = kh4Var.a;
        if (hvVar2 == null) {
            j17.c("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        ph4.t(ph4Var2, hvVar2, kh4Var.c, 0L, f, dm2Var3, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.d);
        sb.append("\n\tviewportWidth: ");
        f4b f4bVar = this.m;
        sb.append(Float.intBitsToFloat((int) (((ysf) f4bVar.getValue()).a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((ysf) f4bVar.getValue()).a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
