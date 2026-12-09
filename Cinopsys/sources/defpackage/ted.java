package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ted {
    public static final zk4 a = new zk4(new noc((byte) 21), (byte) 0);
    public static final zk4 b = new zk4(bi.A, (byte) 0);

    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x0139  */
    /* JADX WARN: Code duplicated, block: B:86:0x0144  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void a(ued uedVar, b40 b40Var, sr9 sr9Var, gt5 gt5Var, Map map, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        Map map2;
        int i5;
        sr9 sr9Var3;
        Map map3;
        f0d f0dVarW;
        Map map4;
        long jC;
        int i6;
        int i7;
        int i8;
        int i9;
        b40Var.getClass();
        uu5Var.k0(559740240);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(uedVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(b40Var) ? 32 : 16;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i & 24576) == 0) {
                if (uu5Var.e(1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((196608 & i) == 0) {
                if (uu5Var.h(true)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((1572864 & i) == 0) {
                if (uu5Var.e(Integer.MAX_VALUE)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i3 |= i6;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((12582912 & i) == 0) {
                    map2 = map;
                    if (uu5Var.i(map2)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                    i3 |= i5;
                }
                if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
                    if (i10 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        map4 = np4.q;
                    } else {
                        map4 = map2;
                    }
                    uu5Var.i0(1039469618);
                    jC = d(uedVar, uu5Var).c();
                    if (jC == 16) {
                        jC = c(uedVar, uu5Var);
                    }
                    long j = jC;
                    uu5Var.r(false);
                    leg.H(b40Var, sr9Var3, t5h.a(d(uedVar, uu5Var), j, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), gt5Var, 1, true, Integer.MAX_VALUE, 0, map4, null, uu5Var, ((i3 >> 3) & 126) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | ((i3 << 3) & 234881024), 0, 1664);
                    map3 = map4;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    map3 = map2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new fv6(uedVar, b40Var, sr9Var3, gt5Var, map3, i, i2);
                }
            }
            i3 |= 12582912;
            map2 = map;
            if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
                if (i10 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    map4 = np4.q;
                } else {
                    map4 = map2;
                }
                uu5Var.i0(1039469618);
                jC = d(uedVar, uu5Var).c();
                if (jC == 16) {
                    jC = c(uedVar, uu5Var);
                }
                long j2 = jC;
                uu5Var.r(false);
                leg.H(b40Var, sr9Var3, t5h.a(d(uedVar, uu5Var), j2, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), gt5Var, 1, true, Integer.MAX_VALUE, 0, map4, null, uu5Var, ((i3 >> 3) & 126) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | ((i3 << 3) & 234881024), 0, 1664);
                map3 = map4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                map3 = map2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new fv6(uedVar, b40Var, sr9Var3, gt5Var, map3, i, i2);
            }
        }
        i3 |= 384;
        sr9Var2 = sr9Var;
        if ((i & 3072) == 0) {
            if (uu5Var.i(gt5Var)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i3 |= i9;
        }
        if ((i & 24576) == 0) {
            if (uu5Var.e(1)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((196608 & i) == 0) {
            if (uu5Var.h(true)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        if ((1572864 & i) == 0) {
            if (uu5Var.e(Integer.MAX_VALUE)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            i3 |= i6;
        }
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((12582912 & i) == 0) {
                map2 = map;
                if (uu5Var.i(map2)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
                if (i10 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    map4 = np4.q;
                } else {
                    map4 = map2;
                }
                uu5Var.i0(1039469618);
                jC = d(uedVar, uu5Var).c();
                if (jC == 16) {
                    jC = c(uedVar, uu5Var);
                }
                long j3 = jC;
                uu5Var.r(false);
                leg.H(b40Var, sr9Var3, t5h.a(d(uedVar, uu5Var), j3, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), gt5Var, 1, true, Integer.MAX_VALUE, 0, map4, null, uu5Var, ((i3 >> 3) & 126) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | ((i3 << 3) & 234881024), 0, 1664);
                map3 = map4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                map3 = map2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new fv6(uedVar, b40Var, sr9Var3, gt5Var, map3, i, i2);
            }
        }
        i3 |= 12582912;
        map2 = map;
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            if (i10 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var2;
            }
            if (i4 != 0) {
                map4 = np4.q;
            } else {
                map4 = map2;
            }
            uu5Var.i0(1039469618);
            jC = d(uedVar, uu5Var).c();
            if (jC == 16) {
                jC = c(uedVar, uu5Var);
            }
            long j4 = jC;
            uu5Var.r(false);
            leg.H(b40Var, sr9Var3, t5h.a(d(uedVar, uu5Var), j4, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), gt5Var, 1, true, Integer.MAX_VALUE, 0, map4, null, uu5Var, ((i3 >> 3) & 126) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | ((i3 << 3) & 234881024), 0, 1664);
            map3 = map4;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            map3 = map2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fv6(uedVar, b40Var, sr9Var3, gt5Var, map3, i, i2);
        }
    }

    public static final void b(ued uedVar, String str, sr9 sr9Var, gt5 gt5Var, int i, boolean z, int i2, uu5 uu5Var, int i3) {
        int i4;
        String str2;
        sr9 sr9Var2;
        gt5 gt5Var2;
        int i5;
        boolean z2;
        int i6;
        str.getClass();
        uu5Var.k0(-1456639868);
        if ((i3 & 6) == 0) {
            i4 = i3 | (uu5Var.g(uedVar) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            str2 = str;
            i4 |= uu5Var.g(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i7 = i4 | 1797504;
        if (uu5Var.Y(i7 & 1, (599187 & i7) != 599186)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new ysc((byte) 26);
                uu5Var.t0(objT);
            }
            gt5 gt5Var3 = (gt5) objT;
            uu5Var.i0(328434118);
            long jC = d(uedVar, uu5Var).c();
            if (jC == 16) {
                jC = c(uedVar, uu5Var);
            }
            long j = jC;
            uu5Var.r(false);
            sr9Var2 = pr9.q;
            leg.I(str2, sr9Var2, t5h.a(d(uedVar, uu5Var), j, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214), gt5Var3, 1, true, Integer.MAX_VALUE, 0, null, uu5Var, ((i7 >> 3) & 126) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (i7 & 3670016), 896);
            gt5Var2 = gt5Var3;
            i5 = 1;
            z2 = true;
            i6 = Integer.MAX_VALUE;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            gt5Var2 = gt5Var;
            i5 = i;
            z2 = z;
            i6 = i2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mm5(uedVar, str, sr9Var2, gt5Var2, i5, z2, i6, i3);
        }
    }

    public static final long c(ued uedVar, uu5 uu5Var) {
        return ((wl2) ((ifd) uu5Var.k(jfd.a)).c.p(uu5Var, 0)).a;
    }

    public static final t5h d(ued uedVar, uu5 uu5Var) {
        return (t5h) ((ifd) uu5Var.k(jfd.a)).a.p(uu5Var, 0);
    }
}
