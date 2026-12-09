package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gh0 extends rr9 implements qh7 {
    public float G;
    public boolean H;

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.G) : sa9Var.e0(i);
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.G) : sa9Var.u(i);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        long jT1;
        if (this.H) {
            jT1 = t1(j, true);
            if (a57.b(jT1, 0L)) {
                jT1 = u1(j, true);
                if (a57.b(jT1, 0L)) {
                    jT1 = v1(j, true);
                    if (a57.b(jT1, 0L)) {
                        jT1 = w1(j, true);
                        if (a57.b(jT1, 0L)) {
                            jT1 = t1(j, false);
                            if (a57.b(jT1, 0L)) {
                                jT1 = u1(j, false);
                                if (a57.b(jT1, 0L)) {
                                    jT1 = v1(j, false);
                                    if (a57.b(jT1, 0L)) {
                                        jT1 = w1(j, false);
                                        if (a57.b(jT1, 0L)) {
                                            jT1 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jT1 = u1(j, true);
            if (a57.b(jT1, 0L)) {
                jT1 = t1(j, true);
                if (a57.b(jT1, 0L)) {
                    jT1 = w1(j, true);
                    if (a57.b(jT1, 0L)) {
                        jT1 = v1(j, true);
                        if (a57.b(jT1, 0L)) {
                            jT1 = u1(j, false);
                            if (a57.b(jT1, 0L)) {
                                jT1 = t1(j, false);
                                if (a57.b(jT1, 0L)) {
                                    jT1 = w1(j, false);
                                    if (a57.b(jT1, 0L)) {
                                        jT1 = v1(j, false);
                                        if (a57.b(jT1, 0L)) {
                                            jT1 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!a57.b(jT1, 0L)) {
            int i = (int) (jT1 >> 32);
            int i2 = (int) (jT1 & 4294967295L);
            if (!((i >= 0) & (i2 >= 0))) {
                l17.a("width(" + i + ") and height(" + i2 + ") must be >= 0");
            }
            j = h63.h(i, i, i2, i2);
        }
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new p0(libVarI, (byte) 2));
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.G) : sa9Var.D(i);
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.G) : sa9Var.d(i);
    }

    public final long t1(long j, boolean z) {
        int iRound;
        int iG = g63.g(j);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.G)) <= 0) {
            return 0L;
        }
        if (!z || d26.D(iRound, iG, j)) {
            return (((long) iRound) << 32) | (((long) iG) & 4294967295L);
        }
        return 0L;
    }

    public final long u1(long j, boolean z) {
        int iRound;
        int iH = g63.h(j);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.G)) <= 0) {
            return 0L;
        }
        if (!z || d26.D(iH, iRound, j)) {
            return (((long) iH) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    public final long v1(long j, boolean z) {
        int i = g63.i(j);
        int iRound = Math.round(i * this.G);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || d26.D(iRound, i, j)) {
            return (((long) iRound) << 32) | (((long) i) & 4294967295L);
        }
        return 0L;
    }

    public final long w1(long j, boolean z) {
        int iJ = g63.j(j);
        int iRound = Math.round(iJ / this.G);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || d26.D(iJ, iRound, j)) {
            return (((long) iJ) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }
}
