package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class krd {
    public final /* synthetic */ nrd a;

    public krd(nrd nrdVar) {
        this.a = nrdVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:102:0x0207  */
    /* JADX WARN: Code duplicated, block: B:104:0x020c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0214  */
    /* JADX WARN: Code duplicated, block: B:107:0x0218  */
    /* JADX WARN: Code duplicated, block: B:110:0x0224  */
    /* JADX WARN: Code duplicated, block: B:112:0x0229  */
    /* JADX WARN: Code duplicated, block: B:114:0x0231  */
    /* JADX WARN: Code duplicated, block: B:115:0x0235  */
    /* JADX WARN: Code duplicated, block: B:117:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x023e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0246  */
    /* JADX WARN: Code duplicated, block: B:128:0x0268  */
    /* JADX WARN: Code duplicated, block: B:138:0x0290  */
    /* JADX WARN: Code duplicated, block: B:148:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:165:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:76:0x016b A[PHI: r8
      0x016b: PHI (r8v10 float) = (r8v9 float), (r8v13 float) binds: [B:74:0x0164, B:64:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x016e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0188  */
    /* JADX WARN: Multi-variable type inference failed */
    public final long a(int i, long j) {
        long j2;
        float fIntBitsToFloat;
        int i2;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jH;
        long jH2;
        boolean z;
        boolean zF;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        float fH;
        nrd nrdVar = this.a;
        nrdVar.j = i;
        vu vuVar = nrdVar.b;
        if (vuVar == null || !nrdVar.b()) {
            return nrdVar.d(nrdVar.k, j, i);
        }
        byte b = nrdVar.j;
        iqd iqdVar = nrdVar.m;
        wl4 wl4Var = vuVar.c;
        if (ysf.c(vuVar.g)) {
            return ((rma) iqdVar.j(new rma(j))).a;
        }
        if (!vuVar.f) {
            if (wl4.g(wl4Var.f)) {
                vuVar.g(0L);
            }
            if (wl4.g(wl4Var.g)) {
                vuVar.h(0L);
            }
            if (wl4.g(wl4Var.d)) {
                vuVar.i(0L);
            }
            if (wl4.g(wl4Var.e)) {
                vuVar.f(0L);
            }
            vuVar.f = true;
        }
        int i5 = wv.a;
        float f = b == 2 ? 4.0f : 1.0f;
        long j3 = rma.j(f, j);
        int i6 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i6) != 0.0f) {
            if (!wl4.g(wl4Var.d) || Float.intBitsToFloat(i6) >= 0.0f) {
                j2 = 4294967295L;
                if (wl4.g(wl4Var.e) && Float.intBitsToFloat(i6) > 0.0f) {
                    float f2 = vuVar.f(j3);
                    if (!wl4.g(wl4Var.e)) {
                        wl4Var.b().finish();
                    }
                    fIntBitsToFloat = f2 == Float.intBitsToFloat((int) (j3 & 4294967295L)) ? Float.intBitsToFloat(i6) : f2 / f;
                }
            } else {
                float fI = vuVar.i(j3);
                j2 = 4294967295L;
                if (!wl4.g(wl4Var.d)) {
                    wl4Var.e().finish();
                }
                fIntBitsToFloat = fI == Float.intBitsToFloat((int) (j3 & 4294967295L)) ? Float.intBitsToFloat(i6) : fI / f;
            }
            i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) == 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else if (!wl4.g(wl4Var.f) && Float.intBitsToFloat(i2) < 0.0f) {
                fH = vuVar.g(j3);
                if (!wl4.g(wl4Var.f)) {
                    wl4Var.c().finish();
                }
                if (fH == Float.intBitsToFloat((int) (j3 >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fH / f;
                }
            } else if (wl4.g(wl4Var.g) || Float.intBitsToFloat(i2) <= 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fH = vuVar.h(j3);
                if (!wl4.g(wl4Var.g)) {
                    wl4Var.d().finish();
                }
                if (fH == Float.intBitsToFloat((int) (j3 >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fH / f;
                }
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
            if (!rma.c(jFloatToRawIntBits, 0L)) {
                vuVar.d();
            }
            jH = rma.h(j, jFloatToRawIntBits);
            long j4 = ((rma) iqdVar.j(new rma(jH))).a;
            jH2 = rma.h(jH, j4);
            if ((Float.intBitsToFloat((int) (jH >> 32)) == 0.0f || Float.intBitsToFloat((int) (jH & j2)) != 0.0f) && ((Float.intBitsToFloat((int) (j4 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j4 & j2)) != 0.0f) && (wl4.g(wl4Var.f) || wl4.g(wl4Var.d) || wl4.g(wl4Var.g) || wl4.g(wl4Var.e)))) {
                vuVar.a();
            }
            if (b == 1) {
                i3 = (int) (jH2 >> 32);
                if (Float.intBitsToFloat(i3) > 0.5f) {
                    vuVar.g(jH2);
                } else {
                    if (Float.intBitsToFloat(i3) < -0.5f) {
                        vuVar.h(jH2);
                    } else {
                        z3 = false;
                    }
                    i4 = (int) (jH2 & j2);
                    if (Float.intBitsToFloat(i4) > 0.5f) {
                        vuVar.i(jH2);
                    } else {
                        if (Float.intBitsToFloat(i4) < -0.5f) {
                            vuVar.f(jH2);
                        } else {
                            z4 = false;
                        }
                        if (!z3 || z4) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    z4 = true;
                    if (z3) {
                    }
                    z = true;
                }
                z3 = true;
                i4 = (int) (jH2 & j2);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    vuVar.i(jH2);
                } else {
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        vuVar.f(jH2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            } else {
                z = false;
            }
            if (!rma.c(jH, 0L)) {
                if (wl4.f(wl4Var.f) || Float.intBitsToFloat(i2) >= 0.0f) {
                    zF = false;
                } else {
                    hz1.o0(wl4Var.c(), Float.intBitsToFloat(i2));
                    zF = wl4.f(wl4Var.f);
                }
                if (wl4.f(wl4Var.g) && Float.intBitsToFloat(i2) > 0.0f) {
                    hz1.o0(wl4Var.d(), Float.intBitsToFloat(i2));
                    if (!zF || wl4.f(wl4Var.g)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (wl4.f(wl4Var.d) && Float.intBitsToFloat(i6) < 0.0f) {
                    hz1.o0(wl4Var.e(), Float.intBitsToFloat(i6));
                    if (!zF || wl4.f(wl4Var.d)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (wl4.f(wl4Var.e) && Float.intBitsToFloat(i6) > 0.0f) {
                    hz1.o0(wl4Var.b(), Float.intBitsToFloat(i6));
                    if (!zF || wl4.f(wl4Var.e)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (!zF || z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = z2;
            }
            if (z) {
                vuVar.d();
            }
            return rma.i(jFloatToRawIntBits, j4);
        }
        j2 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) == 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (!wl4.g(wl4Var.f)) {
            if (wl4.g(wl4Var.g)) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fIntBitsToFloat2 = 0.0f;
            }
        } else if (wl4.g(wl4Var.g)) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fIntBitsToFloat2 = 0.0f;
        }
        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
        if (!rma.c(jFloatToRawIntBits, 0L)) {
            vuVar.d();
        }
        jH = rma.h(j, jFloatToRawIntBits);
        long j5 = ((rma) iqdVar.j(new rma(jH))).a;
        jH2 = rma.h(jH, j5);
        if (Float.intBitsToFloat((int) (jH >> 32)) == 0.0f) {
            vuVar.a();
        } else {
            vuVar.a();
        }
        if (b == 1) {
            i3 = (int) (jH2 >> 32);
            if (Float.intBitsToFloat(i3) > 0.5f) {
                vuVar.g(jH2);
            } else {
                if (Float.intBitsToFloat(i3) < -0.5f) {
                    vuVar.h(jH2);
                } else {
                    z3 = false;
                }
                i4 = (int) (jH2 & j2);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    vuVar.i(jH2);
                } else {
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        vuVar.f(jH2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            }
            z3 = true;
            i4 = (int) (jH2 & j2);
            if (Float.intBitsToFloat(i4) > 0.5f) {
                vuVar.i(jH2);
            } else {
                if (Float.intBitsToFloat(i4) < -0.5f) {
                    vuVar.f(jH2);
                } else {
                    z4 = false;
                }
                if (z3) {
                }
                z = true;
            }
            z4 = true;
            if (z3) {
            }
            z = true;
        } else {
            z = false;
        }
        if (!rma.c(jH, 0L)) {
            if (wl4.f(wl4Var.f)) {
                zF = false;
            } else {
                zF = false;
            }
            if (wl4.f(wl4Var.g)) {
                hz1.o0(wl4Var.d(), Float.intBitsToFloat(i2));
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (wl4.f(wl4Var.d)) {
                hz1.o0(wl4Var.e(), Float.intBitsToFloat(i6));
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (wl4.f(wl4Var.e)) {
                hz1.o0(wl4Var.b(), Float.intBitsToFloat(i6));
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (zF) {
                z2 = true;
            } else {
                z2 = true;
            }
            z = z2;
        }
        if (z) {
            vuVar.d();
        }
        return rma.i(jFloatToRawIntBits, j5);
    }
}
