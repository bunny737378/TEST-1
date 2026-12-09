package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class r4h {
    public static final zk4 a = new zk4(new w9e((byte) 21), (byte) 0);

    public static final void a(t5h t5hVar, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(15327438);
        byte b = 2;
        int i2 = (uu5Var.g(t5hVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = a;
            ick.c(zk4Var.a(((t5h) uu5Var.k(zk4Var)).e(t5hVar)), cz2Var, uu5Var, 8 | (i2 & 112));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qy1(b, i, cz2Var, t5hVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0134  */
    /* JADX WARN: Code duplicated, block: B:103:0x013e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0141  */
    /* JADX WARN: Code duplicated, block: B:106:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:0x014e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0157  */
    /* JADX WARN: Code duplicated, block: B:113:0x015d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0163  */
    /* JADX WARN: Code duplicated, block: B:116:0x0166  */
    /* JADX WARN: Code duplicated, block: B:120:0x016f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0172  */
    /* JADX WARN: Code duplicated, block: B:123:0x0178  */
    /* JADX WARN: Code duplicated, block: B:125:0x0180  */
    /* JADX WARN: Code duplicated, block: B:126:0x0183  */
    /* JADX WARN: Code duplicated, block: B:131:0x018f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0192  */
    /* JADX WARN: Code duplicated, block: B:134:0x0198  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01af  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:156:0x01df  */
    /* JADX WARN: Code duplicated, block: B:160:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:171:0x0202  */
    /* JADX WARN: Code duplicated, block: B:174:0x020d  */
    /* JADX WARN: Code duplicated, block: B:178:0x021f  */
    /* JADX WARN: Code duplicated, block: B:181:0x022b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0235  */
    /* JADX WARN: Code duplicated, block: B:186:0x023f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0267 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x0269  */
    /* JADX WARN: Code duplicated, block: B:195:0x026e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0278  */
    /* JADX WARN: Code duplicated, block: B:199:0x027a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0284  */
    /* JADX WARN: Code duplicated, block: B:204:0x028a  */
    /* JADX WARN: Code duplicated, block: B:206:0x028d  */
    /* JADX WARN: Code duplicated, block: B:207:0x028f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0293  */
    /* JADX WARN: Code duplicated, block: B:210:0x0298  */
    /* JADX WARN: Code duplicated, block: B:212:0x029c  */
    /* JADX WARN: Code duplicated, block: B:213:0x029f  */
    /* JADX WARN: Code duplicated, block: B:215:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:216:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:218:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:219:0x02af  */
    /* JADX WARN: Code duplicated, block: B:221:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:222:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:224:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:225:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:227:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:228:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:230:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:232:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:235:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:237:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:240:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:241:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:244:0x0313  */
    /* JADX WARN: Code duplicated, block: B:248:0x0328  */
    /* JADX WARN: Code duplicated, block: B:249:0x032b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:251:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:254:0x03db  */
    /* JADX WARN: Code duplicated, block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:87:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0112  */
    /* JADX WARN: Code duplicated, block: B:91:0x0116  */
    /* JADX WARN: Code duplicated, block: B:93:0x0120  */
    /* JADX WARN: Code duplicated, block: B:94:0x0123  */
    /* JADX WARN: Code duplicated, block: B:98:0x012b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0130  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r56v1 */
    public static final void b(final String str, sr9 sr9Var, long j, io0 io0Var, long j2, fo5 fo5Var, po5 po5Var, long j3, j0h j0hVar, xyg xygVar, long j4, int i, boolean z, int i2, int i3, gt5 gt5Var, t5h t5hVar, uu5 uu5Var, final int i4, final int i5, final int i6) {
        int i7;
        sr9 sr9Var2;
        int i8;
        int i9;
        long jE;
        int i10;
        int i11;
        int i12;
        boolean zI;
        int i13;
        int i14;
        long jM;
        int i15;
        int i16;
        fo5 fo5Var2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        long j5;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        boolean z2;
        final po5 po5Var2;
        final xyg xygVar2;
        final int i43;
        final boolean z3;
        final int i44;
        final int i45;
        final gt5 gt5Var2;
        final t5h t5hVar2;
        final long j6;
        final fo5 fo5Var3;
        final sr9 sr9Var3;
        final long j7;
        final j0h j0hVar2;
        final io0 io0Var2;
        final long j8;
        final long j9;
        f0d f0dVarW;
        io0 io0Var3;
        po5 po5Var3;
        long jM2;
        j0h j0hVar3;
        xyg xygVar3;
        long jM3;
        int i46;
        boolean z4;
        int i47;
        int i48;
        gt5 gt5Var3;
        t5h t5hVar3;
        xyg xygVar4;
        long jC;
        boolean z5;
        long j10;
        ?? r3;
        int i49;
        uu5Var.k0(1809465675);
        if ((i4 & 6) == 0) {
            i7 = (uu5Var.g(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i50 = i6 & 2;
        if (i50 == 0) {
            if ((i4 & 48) == 0) {
                sr9Var2 = sr9Var;
                i7 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                i10 = i7 | 384;
                jE = j;
            } else {
                i9 = i7;
                jE = j;
                if ((i4 & 384) == 0) {
                    if (uu5Var.f(jE)) {
                        i11 = 256;
                    } else {
                        i11 = 128;
                    }
                    i9 |= i11;
                }
                i10 = i9;
            }
            i12 = i6 & 8;
            if (i12 != 0) {
                i10 |= 3072;
            } else if ((i4 & 3072) == 0) {
                if ((i4 & 4096) == 0) {
                    zI = uu5Var.g(io0Var);
                } else {
                    zI = uu5Var.i(io0Var);
                }
                if (zI) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i10 |= i13;
            }
            i14 = i6 & 16;
            if (i14 != 0) {
                i10 |= 24576;
                jM = j2;
            } else {
                jM = j2;
                if ((i4 & 24576) == 0) {
                    if (uu5Var.f(jM)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i10 |= i15;
                }
            }
            i16 = i6 & 32;
            if (i16 != 0) {
                i10 |= 196608;
                fo5Var2 = fo5Var;
            } else {
                fo5Var2 = fo5Var;
                if ((i4 & 196608) == 0) {
                    if (uu5Var.g(fo5Var2)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i10 |= i17;
                }
            }
            i18 = i6 & 64;
            if (i18 != 0) {
                i10 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (uu5Var.g(po5Var)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i10 |= i19;
            }
            i20 = i10 | 12582912;
            i21 = i6 & 256;
            if (i21 != 0) {
                i20 = i10 | 113246208;
            } else if ((100663296 & i4) == 0) {
                if (uu5Var.f(j3)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i20 |= i22;
            }
            i23 = i6 & 512;
            if (i23 != 0) {
                if ((i4 & 805306368) == 0) {
                    if (uu5Var.g(j0hVar)) {
                        i24 = 536870912;
                    } else {
                        i24 = 268435456;
                    }
                    i20 |= i24;
                }
                i25 = i6 & 1024;
                if (i25 != 0) {
                    i26 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (uu5Var.g(xygVar)) {
                        i27 = 4;
                    } else {
                        i27 = 2;
                    }
                    i26 = i5 | i27;
                } else {
                    i26 = i5;
                }
                i28 = i6 & 2048;
                if (i28 != 0) {
                    i26 |= 48;
                    j5 = j4;
                } else {
                    j5 = j4;
                    if ((i5 & 48) == 0) {
                        if (uu5Var.f(j5)) {
                            i29 = 32;
                        } else {
                            i29 = 16;
                        }
                        i26 |= i29;
                    }
                }
                i30 = i26;
                i31 = i6 & 4096;
                if (i31 != 0) {
                    i33 = i30 | 384;
                } else {
                    i32 = i30;
                    if ((i5 & 384) == 0) {
                        if (uu5Var.e(i)) {
                            i34 = 256;
                        } else {
                            i34 = 128;
                        }
                        i32 |= i34;
                    }
                    i33 = i32;
                }
                i35 = i6 & 8192;
                if (i35 != 0) {
                    i37 = i33 | 3072;
                } else {
                    i36 = i33;
                    if ((i5 & 3072) == 0) {
                        i37 = i36 | (uu5Var.h(z) ? 2048 : 1024);
                    } else {
                        i37 = i36;
                    }
                }
                i38 = i6 & 16384;
                if (i38 != 0) {
                    i39 = i37 | 24576;
                } else {
                    i39 = i37;
                    if ((i5 & 24576) == 0) {
                        i39 |= uu5Var.e(i2) ? 16384 : 8192;
                    }
                }
                i40 = i6 & 32768;
                if (i40 != 0) {
                    i39 |= 196608;
                } else if ((i5 & 196608) == 0) {
                    if (uu5Var.e(i3)) {
                        i41 = 131072;
                    } else {
                        i41 = 65536;
                    }
                    i39 |= i41;
                }
                i42 = i6 & 65536;
                if (i42 != 0) {
                    i39 |= 1572864;
                } else if ((i5 & 1572864) == 0) {
                    i39 |= uu5Var.i(gt5Var) ? 1048576 : 524288;
                }
                if ((i5 & 12582912) == 0) {
                    if ((i6 & 131072) == 0 || !uu5Var.g(t5hVar)) {
                        i49 = 4194304;
                    } else {
                        i49 = 8388608;
                    }
                    i39 |= i49;
                }
                if ((i20 & 306783379) == 306783378 || (i39 & 4793491) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i20 & 1, z2)) {
                    uu5Var.d0();
                    if ((i4 & 1) != 0 || uu5Var.D()) {
                        if (i50 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i8 != 0) {
                            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                        }
                        if (i12 != 0) {
                            io0Var3 = null;
                        } else {
                            io0Var3 = io0Var;
                        }
                        if (i14 != 0) {
                            jM = qt.M(Float.NaN, 0L);
                        }
                        if (i16 != 0) {
                            fo5Var2 = null;
                        }
                        if (i18 != 0) {
                            po5Var3 = null;
                        } else {
                            po5Var3 = po5Var;
                        }
                        if (i21 != 0) {
                            jM2 = qt.M(Float.NaN, 0L);
                        } else {
                            jM2 = j3;
                        }
                        if (i23 != 0) {
                            j0hVar3 = null;
                        } else {
                            j0hVar3 = j0hVar;
                        }
                        if (i25 != 0) {
                            xygVar3 = null;
                        } else {
                            xygVar3 = xygVar;
                        }
                        if (i28 != 0) {
                            jM3 = qt.M(Float.NaN, 0L);
                        } else {
                            jM3 = j5;
                        }
                        if (i31 != 0) {
                            i46 = 1;
                        } else {
                            i46 = i;
                        }
                        if (i35 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i38 != 0) {
                            i47 = Integer.MAX_VALUE;
                        } else {
                            i47 = i2;
                        }
                        i48 = i40 == 0 ? i3 : 1;
                        gt5Var3 = i42 == 0 ? gt5Var : null;
                        if ((i6 & 131072) != 0) {
                            i39 &= -29360129;
                            t5hVar3 = (t5h) uu5Var.k(a);
                        } else {
                            t5hVar3 = t5hVar;
                        }
                        xygVar4 = xygVar3;
                    } else {
                        uu5Var.b0();
                        if ((i6 & 131072) != 0) {
                            i39 &= -29360129;
                        }
                        io0Var3 = io0Var;
                        po5Var3 = po5Var;
                        jM2 = j3;
                        j0hVar3 = j0hVar;
                        xygVar4 = xygVar;
                        i47 = i2;
                        i48 = i3;
                        gt5Var3 = gt5Var;
                        t5hVar3 = t5hVar;
                        jM3 = j5;
                        i46 = i;
                        z4 = z;
                    }
                    uu5Var.s();
                    long j11 = jM3;
                    uu5Var.i0(-565217490);
                    if (jE != 16) {
                        j10 = jE;
                        z5 = false;
                    } else {
                        uu5Var.i0(-565216717);
                        jC = t5hVar3.c();
                        if (jC == 16) {
                            jC = ((wl2) uu5Var.k(a73.a)).a;
                        }
                        long j12 = jC;
                        z5 = false;
                        uu5Var.r(false);
                        j10 = j12;
                    }
                    uu5Var.r(z5);
                    if (xygVar4 != null) {
                        r3 = xygVar4.a;
                    } else {
                        r3 = z5;
                    }
                    t5h t5hVar4 = t5hVar3;
                    int i51 = (i20 & 126) | ((i39 >> 9) & 7168);
                    int i52 = i39 << 6;
                    gt5 gt5Var4 = gt5Var3;
                    leg.I(str, sr9Var2, t5h.f(t5hVar4, j10, jM, po5Var3, fo5Var2, jM2, j0hVar3, r3 == true ? 1 : 0, j11, 16609104), gt5Var4, i46, z4, i47, i48, io0Var3, uu5Var, i51 | (i52 & 57344) | (i52 & 458752) | (i52 & 3670016) | (i52 & 29360128) | ((i20 << 18) & 1879048192), 256);
                    gt5Var2 = gt5Var4;
                    t5hVar2 = t5hVar4;
                    i43 = i46;
                    j6 = jE;
                    io0Var2 = io0Var3;
                    po5Var2 = po5Var3;
                    fo5Var3 = fo5Var2;
                    sr9Var3 = sr9Var2;
                    i45 = i48;
                    j7 = jM2;
                    j0hVar2 = j0hVar3;
                    int i53 = i47;
                    xygVar2 = xygVar4;
                    z3 = z4;
                    i44 = i53;
                    j8 = jM;
                    j9 = j11;
                } else {
                    uu5Var.b0();
                    po5Var2 = po5Var;
                    xygVar2 = xygVar;
                    i43 = i;
                    z3 = z;
                    i44 = i2;
                    i45 = i3;
                    gt5Var2 = gt5Var;
                    t5hVar2 = t5hVar;
                    j6 = jE;
                    fo5Var3 = fo5Var2;
                    sr9Var3 = sr9Var2;
                    j7 = j3;
                    j0hVar2 = j0hVar;
                    long j13 = j5;
                    io0Var2 = io0Var;
                    j8 = jM;
                    j9 = j13;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: p4h
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            r4h.b(str, sr9Var3, j6, io0Var2, j8, fo5Var3, po5Var2, j7, j0hVar2, xygVar2, j9, i43, z3, i44, i45, gt5Var2, t5hVar2, (uu5) obj, iK, iK2, i6);
                            return woi.a;
                        }
                    };
                }
            }
            i20 |= 805306368;
            i25 = i6 & 1024;
            if (i25 != 0) {
                i26 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (uu5Var.g(xygVar)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i5 | i27;
            } else {
                i26 = i5;
            }
            i28 = i6 & 2048;
            if (i28 != 0) {
                i26 |= 48;
                j5 = j4;
            } else {
                j5 = j4;
                if ((i5 & 48) == 0) {
                    if (uu5Var.f(j5)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
            }
            i30 = i26;
            i31 = i6 & 4096;
            if (i31 != 0) {
                i33 = i30 | 384;
            } else {
                i32 = i30;
                if ((i5 & 384) == 0) {
                    if (uu5Var.e(i)) {
                        i34 = 256;
                    } else {
                        i34 = 128;
                    }
                    i32 |= i34;
                }
                i33 = i32;
            }
            i35 = i6 & 8192;
            if (i35 != 0) {
                i37 = i33 | 3072;
            } else {
                i36 = i33;
                if ((i5 & 3072) == 0) {
                    i37 = i36 | (uu5Var.h(z) ? 2048 : 1024);
                } else {
                    i37 = i36;
                }
            }
            i38 = i6 & 16384;
            if (i38 != 0) {
                i39 = i37 | 24576;
            } else {
                i39 = i37;
                if ((i5 & 24576) == 0) {
                    i39 |= uu5Var.e(i2) ? 16384 : 8192;
                }
            }
            i40 = i6 & 32768;
            if (i40 != 0) {
                i39 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (uu5Var.e(i3)) {
                    i41 = 131072;
                } else {
                    i41 = 65536;
                }
                i39 |= i41;
            }
            i42 = i6 & 65536;
            if (i42 != 0) {
                i39 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                i39 |= uu5Var.i(gt5Var) ? 1048576 : 524288;
            }
            if ((i5 & 12582912) == 0) {
                if ((i6 & 131072) == 0) {
                    i49 = 4194304;
                } else {
                    i49 = 4194304;
                }
                i39 |= i49;
            }
            if ((i20 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i20 & 1, z2)) {
                uu5Var.d0();
                if ((i4 & 1) != 0) {
                    if (i50 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i12 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    if (i14 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i16 != 0) {
                        fo5Var2 = null;
                    }
                    if (i18 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    if (i21 != 0) {
                        jM2 = qt.M(Float.NaN, 0L);
                    } else {
                        jM2 = j3;
                    }
                    if (i23 != 0) {
                        j0hVar3 = null;
                    } else {
                        j0hVar3 = j0hVar;
                    }
                    if (i25 != 0) {
                        xygVar3 = null;
                    } else {
                        xygVar3 = xygVar;
                    }
                    if (i28 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j5;
                    }
                    if (i31 != 0) {
                        i46 = 1;
                    } else {
                        i46 = i;
                    }
                    if (i35 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i38 != 0) {
                        i47 = Integer.MAX_VALUE;
                    } else {
                        i47 = i2;
                    }
                    if (i40 == 0) {
                    }
                    gt5Var3 = i42 == 0 ? gt5Var : null;
                    if ((i6 & 131072) != 0) {
                        i39 &= -29360129;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    xygVar4 = xygVar3;
                } else {
                    if (i50 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i12 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    if (i14 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i16 != 0) {
                        fo5Var2 = null;
                    }
                    if (i18 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    if (i21 != 0) {
                        jM2 = qt.M(Float.NaN, 0L);
                    } else {
                        jM2 = j3;
                    }
                    if (i23 != 0) {
                        j0hVar3 = null;
                    } else {
                        j0hVar3 = j0hVar;
                    }
                    if (i25 != 0) {
                        xygVar3 = null;
                    } else {
                        xygVar3 = xygVar;
                    }
                    if (i28 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j5;
                    }
                    if (i31 != 0) {
                        i46 = 1;
                    } else {
                        i46 = i;
                    }
                    if (i35 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i38 != 0) {
                        i47 = Integer.MAX_VALUE;
                    } else {
                        i47 = i2;
                    }
                    if (i40 == 0) {
                    }
                    gt5Var3 = i42 == 0 ? gt5Var : null;
                    if ((i6 & 131072) != 0) {
                        i39 &= -29360129;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    xygVar4 = xygVar3;
                }
                uu5Var.s();
                long j14 = jM3;
                uu5Var.i0(-565217490);
                if (jE != 16) {
                    j10 = jE;
                    z5 = false;
                } else {
                    uu5Var.i0(-565216717);
                    jC = t5hVar3.c();
                    if (jC == 16) {
                        jC = ((wl2) uu5Var.k(a73.a)).a;
                    }
                    long j15 = jC;
                    z5 = false;
                    uu5Var.r(false);
                    j10 = j15;
                }
                uu5Var.r(z5);
                if (xygVar4 != null) {
                    r3 = xygVar4.a;
                } else {
                    r3 = z5;
                }
                t5h t5hVar5 = t5hVar3;
                int i54 = (i20 & 126) | ((i39 >> 9) & 7168);
                int i55 = i39 << 6;
                gt5 gt5Var5 = gt5Var3;
                leg.I(str, sr9Var2, t5h.f(t5hVar5, j10, jM, po5Var3, fo5Var2, jM2, j0hVar3, r3 == true ? 1 : 0, j14, 16609104), gt5Var5, i46, z4, i47, i48, io0Var3, uu5Var, i54 | (i55 & 57344) | (i55 & 458752) | (i55 & 3670016) | (i55 & 29360128) | ((i20 << 18) & 1879048192), 256);
                gt5Var2 = gt5Var5;
                t5hVar2 = t5hVar5;
                i43 = i46;
                j6 = jE;
                io0Var2 = io0Var3;
                po5Var2 = po5Var3;
                fo5Var3 = fo5Var2;
                sr9Var3 = sr9Var2;
                i45 = i48;
                j7 = jM2;
                j0hVar2 = j0hVar3;
                int i56 = i47;
                xygVar2 = xygVar4;
                z3 = z4;
                i44 = i56;
                j8 = jM;
                j9 = j14;
            } else {
                uu5Var.b0();
                po5Var2 = po5Var;
                xygVar2 = xygVar;
                i43 = i;
                z3 = z;
                i44 = i2;
                i45 = i3;
                gt5Var2 = gt5Var;
                t5hVar2 = t5hVar;
                j6 = jE;
                fo5Var3 = fo5Var2;
                sr9Var3 = sr9Var2;
                j7 = j3;
                j0hVar2 = j0hVar;
                long j16 = j5;
                io0Var2 = io0Var;
                j8 = jM;
                j9 = j16;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: p4h
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        r4h.b(str, sr9Var3, j6, io0Var2, j8, fo5Var3, po5Var2, j7, j0hVar2, xygVar2, j9, i43, z3, i44, i45, gt5Var2, t5hVar2, (uu5) obj, iK, iK2, i6);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 48;
        sr9Var2 = sr9Var;
        i8 = i6 & 4;
        if (i8 != 0) {
            i10 = i7 | 384;
            jE = j;
        } else {
            i9 = i7;
            jE = j;
            if ((i4 & 384) == 0) {
                if (uu5Var.f(jE)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i9 |= i11;
            }
            i10 = i9;
        }
        i12 = i6 & 8;
        if (i12 != 0) {
            i10 |= 3072;
        } else if ((i4 & 3072) == 0) {
            if ((i4 & 4096) == 0) {
                zI = uu5Var.g(io0Var);
            } else {
                zI = uu5Var.i(io0Var);
            }
            if (zI) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i10 |= i13;
        }
        i14 = i6 & 16;
        if (i14 != 0) {
            i10 |= 24576;
            jM = j2;
        } else {
            jM = j2;
            if ((i4 & 24576) == 0) {
                if (uu5Var.f(jM)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i10 |= i15;
            }
        }
        i16 = i6 & 32;
        if (i16 != 0) {
            i10 |= 196608;
            fo5Var2 = fo5Var;
        } else {
            fo5Var2 = fo5Var;
            if ((i4 & 196608) == 0) {
                if (uu5Var.g(fo5Var2)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i10 |= i17;
            }
        }
        i18 = i6 & 64;
        if (i18 != 0) {
            i10 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (uu5Var.g(po5Var)) {
                i19 = 1048576;
            } else {
                i19 = 524288;
            }
            i10 |= i19;
        }
        i20 = i10 | 12582912;
        i21 = i6 & 256;
        if (i21 != 0) {
            i20 = i10 | 113246208;
        } else if ((100663296 & i4) == 0) {
            if (uu5Var.f(j3)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i20 |= i22;
        }
        i23 = i6 & 512;
        if (i23 != 0) {
            if ((i4 & 805306368) == 0) {
                if (uu5Var.g(j0hVar)) {
                    i24 = 536870912;
                } else {
                    i24 = 268435456;
                }
                i20 |= i24;
            }
            i25 = i6 & 1024;
            if (i25 != 0) {
                i26 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (uu5Var.g(xygVar)) {
                    i27 = 4;
                } else {
                    i27 = 2;
                }
                i26 = i5 | i27;
            } else {
                i26 = i5;
            }
            i28 = i6 & 2048;
            if (i28 != 0) {
                i26 |= 48;
                j5 = j4;
            } else {
                j5 = j4;
                if ((i5 & 48) == 0) {
                    if (uu5Var.f(j5)) {
                        i29 = 32;
                    } else {
                        i29 = 16;
                    }
                    i26 |= i29;
                }
            }
            i30 = i26;
            i31 = i6 & 4096;
            if (i31 != 0) {
                i33 = i30 | 384;
            } else {
                i32 = i30;
                if ((i5 & 384) == 0) {
                    if (uu5Var.e(i)) {
                        i34 = 256;
                    } else {
                        i34 = 128;
                    }
                    i32 |= i34;
                }
                i33 = i32;
            }
            i35 = i6 & 8192;
            if (i35 != 0) {
                i37 = i33 | 3072;
            } else {
                i36 = i33;
                if ((i5 & 3072) == 0) {
                    i37 = i36 | (uu5Var.h(z) ? 2048 : 1024);
                } else {
                    i37 = i36;
                }
            }
            i38 = i6 & 16384;
            if (i38 != 0) {
                i39 = i37 | 24576;
            } else {
                i39 = i37;
                if ((i5 & 24576) == 0) {
                    i39 |= uu5Var.e(i2) ? 16384 : 8192;
                }
            }
            i40 = i6 & 32768;
            if (i40 != 0) {
                i39 |= 196608;
            } else if ((i5 & 196608) == 0) {
                if (uu5Var.e(i3)) {
                    i41 = 131072;
                } else {
                    i41 = 65536;
                }
                i39 |= i41;
            }
            i42 = i6 & 65536;
            if (i42 != 0) {
                i39 |= 1572864;
            } else if ((i5 & 1572864) == 0) {
                i39 |= uu5Var.i(gt5Var) ? 1048576 : 524288;
            }
            if ((i5 & 12582912) == 0) {
                if ((i6 & 131072) == 0) {
                    i49 = 4194304;
                } else {
                    i49 = 4194304;
                }
                i39 |= i49;
            }
            if ((i20 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i20 & 1, z2)) {
                uu5Var.d0();
                if ((i4 & 1) != 0) {
                    if (i50 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i12 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    if (i14 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i16 != 0) {
                        fo5Var2 = null;
                    }
                    if (i18 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    if (i21 != 0) {
                        jM2 = qt.M(Float.NaN, 0L);
                    } else {
                        jM2 = j3;
                    }
                    if (i23 != 0) {
                        j0hVar3 = null;
                    } else {
                        j0hVar3 = j0hVar;
                    }
                    if (i25 != 0) {
                        xygVar3 = null;
                    } else {
                        xygVar3 = xygVar;
                    }
                    if (i28 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j5;
                    }
                    if (i31 != 0) {
                        i46 = 1;
                    } else {
                        i46 = i;
                    }
                    if (i35 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i38 != 0) {
                        i47 = Integer.MAX_VALUE;
                    } else {
                        i47 = i2;
                    }
                    if (i40 == 0) {
                    }
                    gt5Var3 = i42 == 0 ? gt5Var : null;
                    if ((i6 & 131072) != 0) {
                        i39 &= -29360129;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    xygVar4 = xygVar3;
                } else {
                    if (i50 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i12 != 0) {
                        io0Var3 = null;
                    } else {
                        io0Var3 = io0Var;
                    }
                    if (i14 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i16 != 0) {
                        fo5Var2 = null;
                    }
                    if (i18 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    if (i21 != 0) {
                        jM2 = qt.M(Float.NaN, 0L);
                    } else {
                        jM2 = j3;
                    }
                    if (i23 != 0) {
                        j0hVar3 = null;
                    } else {
                        j0hVar3 = j0hVar;
                    }
                    if (i25 != 0) {
                        xygVar3 = null;
                    } else {
                        xygVar3 = xygVar;
                    }
                    if (i28 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j5;
                    }
                    if (i31 != 0) {
                        i46 = 1;
                    } else {
                        i46 = i;
                    }
                    if (i35 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i38 != 0) {
                        i47 = Integer.MAX_VALUE;
                    } else {
                        i47 = i2;
                    }
                    if (i40 == 0) {
                    }
                    gt5Var3 = i42 == 0 ? gt5Var : null;
                    if ((i6 & 131072) != 0) {
                        i39 &= -29360129;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    xygVar4 = xygVar3;
                }
                uu5Var.s();
                long j17 = jM3;
                uu5Var.i0(-565217490);
                if (jE != 16) {
                    j10 = jE;
                    z5 = false;
                } else {
                    uu5Var.i0(-565216717);
                    jC = t5hVar3.c();
                    if (jC == 16) {
                        jC = ((wl2) uu5Var.k(a73.a)).a;
                    }
                    long j18 = jC;
                    z5 = false;
                    uu5Var.r(false);
                    j10 = j18;
                }
                uu5Var.r(z5);
                if (xygVar4 != null) {
                    r3 = xygVar4.a;
                } else {
                    r3 = z5;
                }
                t5h t5hVar6 = t5hVar3;
                int i57 = (i20 & 126) | ((i39 >> 9) & 7168);
                int i58 = i39 << 6;
                gt5 gt5Var6 = gt5Var3;
                leg.I(str, sr9Var2, t5h.f(t5hVar6, j10, jM, po5Var3, fo5Var2, jM2, j0hVar3, r3 == true ? 1 : 0, j17, 16609104), gt5Var6, i46, z4, i47, i48, io0Var3, uu5Var, i57 | (i58 & 57344) | (i58 & 458752) | (i58 & 3670016) | (i58 & 29360128) | ((i20 << 18) & 1879048192), 256);
                gt5Var2 = gt5Var6;
                t5hVar2 = t5hVar6;
                i43 = i46;
                j6 = jE;
                io0Var2 = io0Var3;
                po5Var2 = po5Var3;
                fo5Var3 = fo5Var2;
                sr9Var3 = sr9Var2;
                i45 = i48;
                j7 = jM2;
                j0hVar2 = j0hVar3;
                int i59 = i47;
                xygVar2 = xygVar4;
                z3 = z4;
                i44 = i59;
                j8 = jM;
                j9 = j17;
            } else {
                uu5Var.b0();
                po5Var2 = po5Var;
                xygVar2 = xygVar;
                i43 = i;
                z3 = z;
                i44 = i2;
                i45 = i3;
                gt5Var2 = gt5Var;
                t5hVar2 = t5hVar;
                j6 = jE;
                fo5Var3 = fo5Var2;
                sr9Var3 = sr9Var2;
                j7 = j3;
                j0hVar2 = j0hVar;
                long j19 = j5;
                io0Var2 = io0Var;
                j8 = jM;
                j9 = j19;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: p4h
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        r4h.b(str, sr9Var3, j6, io0Var2, j8, fo5Var3, po5Var2, j7, j0hVar2, xygVar2, j9, i43, z3, i44, i45, gt5Var2, t5hVar2, (uu5) obj, iK, iK2, i6);
                        return woi.a;
                    }
                };
            }
        }
        i20 |= 805306368;
        i25 = i6 & 1024;
        if (i25 != 0) {
            i26 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (uu5Var.g(xygVar)) {
                i27 = 4;
            } else {
                i27 = 2;
            }
            i26 = i5 | i27;
        } else {
            i26 = i5;
        }
        i28 = i6 & 2048;
        if (i28 != 0) {
            i26 |= 48;
            j5 = j4;
        } else {
            j5 = j4;
            if ((i5 & 48) == 0) {
                if (uu5Var.f(j5)) {
                    i29 = 32;
                } else {
                    i29 = 16;
                }
                i26 |= i29;
            }
        }
        i30 = i26;
        i31 = i6 & 4096;
        if (i31 != 0) {
            i33 = i30 | 384;
        } else {
            i32 = i30;
            if ((i5 & 384) == 0) {
                if (uu5Var.e(i)) {
                    i34 = 256;
                } else {
                    i34 = 128;
                }
                i32 |= i34;
            }
            i33 = i32;
        }
        i35 = i6 & 8192;
        if (i35 != 0) {
            i37 = i33 | 3072;
        } else {
            i36 = i33;
            if ((i5 & 3072) == 0) {
                i37 = i36 | (uu5Var.h(z) ? 2048 : 1024);
            } else {
                i37 = i36;
            }
        }
        i38 = i6 & 16384;
        if (i38 != 0) {
            i39 = i37 | 24576;
        } else {
            i39 = i37;
            if ((i5 & 24576) == 0) {
                i39 |= uu5Var.e(i2) ? 16384 : 8192;
            }
        }
        i40 = i6 & 32768;
        if (i40 != 0) {
            i39 |= 196608;
        } else if ((i5 & 196608) == 0) {
            if (uu5Var.e(i3)) {
                i41 = 131072;
            } else {
                i41 = 65536;
            }
            i39 |= i41;
        }
        i42 = i6 & 65536;
        if (i42 != 0) {
            i39 |= 1572864;
        } else if ((i5 & 1572864) == 0) {
            i39 |= uu5Var.i(gt5Var) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            if ((i6 & 131072) == 0) {
                i49 = 4194304;
            } else {
                i49 = 4194304;
            }
            i39 |= i49;
        }
        if ((i20 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (uu5Var.Y(i20 & 1, z2)) {
            uu5Var.d0();
            if ((i4 & 1) != 0) {
                if (i50 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i8 != 0) {
                    jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                }
                if (i12 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                if (i14 != 0) {
                    jM = qt.M(Float.NaN, 0L);
                }
                if (i16 != 0) {
                    fo5Var2 = null;
                }
                if (i18 != 0) {
                    po5Var3 = null;
                } else {
                    po5Var3 = po5Var;
                }
                if (i21 != 0) {
                    jM2 = qt.M(Float.NaN, 0L);
                } else {
                    jM2 = j3;
                }
                if (i23 != 0) {
                    j0hVar3 = null;
                } else {
                    j0hVar3 = j0hVar;
                }
                if (i25 != 0) {
                    xygVar3 = null;
                } else {
                    xygVar3 = xygVar;
                }
                if (i28 != 0) {
                    jM3 = qt.M(Float.NaN, 0L);
                } else {
                    jM3 = j5;
                }
                if (i31 != 0) {
                    i46 = 1;
                } else {
                    i46 = i;
                }
                if (i35 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i38 != 0) {
                    i47 = Integer.MAX_VALUE;
                } else {
                    i47 = i2;
                }
                if (i40 == 0) {
                }
                gt5Var3 = i42 == 0 ? gt5Var : null;
                if ((i6 & 131072) != 0) {
                    i39 &= -29360129;
                    t5hVar3 = (t5h) uu5Var.k(a);
                } else {
                    t5hVar3 = t5hVar;
                }
                xygVar4 = xygVar3;
            } else {
                if (i50 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i8 != 0) {
                    jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                }
                if (i12 != 0) {
                    io0Var3 = null;
                } else {
                    io0Var3 = io0Var;
                }
                if (i14 != 0) {
                    jM = qt.M(Float.NaN, 0L);
                }
                if (i16 != 0) {
                    fo5Var2 = null;
                }
                if (i18 != 0) {
                    po5Var3 = null;
                } else {
                    po5Var3 = po5Var;
                }
                if (i21 != 0) {
                    jM2 = qt.M(Float.NaN, 0L);
                } else {
                    jM2 = j3;
                }
                if (i23 != 0) {
                    j0hVar3 = null;
                } else {
                    j0hVar3 = j0hVar;
                }
                if (i25 != 0) {
                    xygVar3 = null;
                } else {
                    xygVar3 = xygVar;
                }
                if (i28 != 0) {
                    jM3 = qt.M(Float.NaN, 0L);
                } else {
                    jM3 = j5;
                }
                if (i31 != 0) {
                    i46 = 1;
                } else {
                    i46 = i;
                }
                if (i35 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i38 != 0) {
                    i47 = Integer.MAX_VALUE;
                } else {
                    i47 = i2;
                }
                if (i40 == 0) {
                }
                gt5Var3 = i42 == 0 ? gt5Var : null;
                if ((i6 & 131072) != 0) {
                    i39 &= -29360129;
                    t5hVar3 = (t5h) uu5Var.k(a);
                } else {
                    t5hVar3 = t5hVar;
                }
                xygVar4 = xygVar3;
            }
            uu5Var.s();
            long j110 = jM3;
            uu5Var.i0(-565217490);
            if (jE != 16) {
                j10 = jE;
                z5 = false;
            } else {
                uu5Var.i0(-565216717);
                jC = t5hVar3.c();
                if (jC == 16) {
                    jC = ((wl2) uu5Var.k(a73.a)).a;
                }
                long j111 = jC;
                z5 = false;
                uu5Var.r(false);
                j10 = j111;
            }
            uu5Var.r(z5);
            if (xygVar4 != null) {
                r3 = xygVar4.a;
            } else {
                r3 = z5;
            }
            t5h t5hVar7 = t5hVar3;
            int i510 = (i20 & 126) | ((i39 >> 9) & 7168);
            int i511 = i39 << 6;
            gt5 gt5Var7 = gt5Var3;
            leg.I(str, sr9Var2, t5h.f(t5hVar7, j10, jM, po5Var3, fo5Var2, jM2, j0hVar3, r3 == true ? 1 : 0, j110, 16609104), gt5Var7, i46, z4, i47, i48, io0Var3, uu5Var, i510 | (i511 & 57344) | (i511 & 458752) | (i511 & 3670016) | (i511 & 29360128) | ((i20 << 18) & 1879048192), 256);
            gt5Var2 = gt5Var7;
            t5hVar2 = t5hVar7;
            i43 = i46;
            j6 = jE;
            io0Var2 = io0Var3;
            po5Var2 = po5Var3;
            fo5Var3 = fo5Var2;
            sr9Var3 = sr9Var2;
            i45 = i48;
            j7 = jM2;
            j0hVar2 = j0hVar3;
            int i512 = i47;
            xygVar2 = xygVar4;
            z3 = z4;
            i44 = i512;
            j8 = jM;
            j9 = j110;
        } else {
            uu5Var.b0();
            po5Var2 = po5Var;
            xygVar2 = xygVar;
            i43 = i;
            z3 = z;
            i44 = i2;
            i45 = i3;
            gt5Var2 = gt5Var;
            t5hVar2 = t5hVar;
            j6 = jE;
            fo5Var3 = fo5Var2;
            sr9Var3 = sr9Var2;
            j7 = j3;
            j0hVar2 = j0hVar;
            long j112 = j5;
            io0Var2 = io0Var;
            j8 = jM;
            j9 = j112;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: p4h
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i4 | 1);
                    int iK2 = nal.K(i5);
                    r4h.b(str, sr9Var3, j6, io0Var2, j8, fo5Var3, po5Var2, j7, j0hVar2, xygVar2, j9, i43, z3, i44, i45, gt5Var2, t5hVar2, (uu5) obj, iK, iK2, i6);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:105:0x0138  */
    /* JADX WARN: Code duplicated, block: B:108:0x0142  */
    /* JADX WARN: Code duplicated, block: B:109:0x0147  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158  */
    /* JADX WARN: Code duplicated, block: B:118:0x0164  */
    /* JADX WARN: Code duplicated, block: B:120:0x0168  */
    /* JADX WARN: Code duplicated, block: B:123:0x0173  */
    /* JADX WARN: Code duplicated, block: B:127:0x0183  */
    /* JADX WARN: Code duplicated, block: B:130:0x018f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0199  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:144:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:147:0x01de  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:161:0x0202  */
    /* JADX WARN: Code duplicated, block: B:163:0x0206  */
    /* JADX WARN: Code duplicated, block: B:164:0x020a  */
    /* JADX WARN: Code duplicated, block: B:166:0x020e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0214  */
    /* JADX WARN: Code duplicated, block: B:170:0x0221  */
    /* JADX WARN: Code duplicated, block: B:173:0x0229  */
    /* JADX WARN: Code duplicated, block: B:175:0x0239  */
    /* JADX WARN: Code duplicated, block: B:178:0x024d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0253  */
    /* JADX WARN: Code duplicated, block: B:181:0x0261  */
    /* JADX WARN: Code duplicated, block: B:183:0x0265  */
    /* JADX WARN: Code duplicated, block: B:187:0x0294 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x0299  */
    /* JADX WARN: Code duplicated, block: B:192:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:195:0x02dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x02df  */
    /* JADX WARN: Code duplicated, block: B:199:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:200:0x0301  */
    /* JADX WARN: Code duplicated, block: B:202:0x0390  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    /* JADX WARN: Code duplicated, block: B:99:0x0125  */
    public static final void c(final b40 b40Var, sr9 sr9Var, long j, long j2, po5 po5Var, long j3, xyg xygVar, long j4, int i, boolean z, int i2, int i3, Map map, gt5 gt5Var, t5h t5hVar, uu5 uu5Var, final int i4, final int i5, final int i6) {
        int i7;
        sr9 sr9Var2;
        int i8;
        long jE;
        int i9;
        int i10;
        int i11;
        long jM;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        xyg xygVar2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        boolean z2;
        final int i36;
        final long j5;
        final po5 po5Var2;
        final boolean z3;
        final int i37;
        final Map map2;
        final gt5 gt5Var2;
        final t5h t5hVar2;
        final long j6;
        final sr9 sr9Var3;
        final xyg xygVar3;
        final long j7;
        final long j8;
        final int i38;
        f0d f0dVarW;
        int i39;
        jy1 jy1Var;
        po5 po5Var3;
        long jM2;
        long jM3;
        boolean z4;
        int i40;
        gt5 gt5Var3;
        int i41;
        Map map3;
        t5h t5hVar3;
        gt5 gt5Var4;
        int i42;
        Object objT;
        long jC;
        boolean z5;
        long j9;
        boolean zF;
        Object objT2;
        a5h a5hVar;
        boolean zG;
        Object objT3;
        int i43;
        int i44;
        uu5Var.k0(292247417);
        if ((i4 & 6) == 0) {
            i7 = (uu5Var.g(b40Var) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i45 = i6 & 2;
        if (i45 == 0) {
            if ((i4 & 48) == 0) {
                sr9Var2 = sr9Var;
                i7 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            i8 = i6 & 4;
            if (i8 != 0) {
                i7 |= 384;
                jE = j;
            } else {
                jE = j;
                if ((i4 & 384) == 0) {
                    if (uu5Var.f(jE)) {
                        i9 = 256;
                    } else {
                        i9 = 128;
                    }
                    i7 |= i9;
                }
            }
            i10 = i7 | 3072;
            i11 = i6 & 16;
            if (i11 != 0) {
                i10 = i7 | 27648;
                jM = j2;
            } else {
                jM = j2;
                if ((i4 & 24576) == 0) {
                    if (uu5Var.f(jM)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i10 |= i12;
                }
            }
            i13 = i10 | 196608;
            i14 = i6 & 64;
            if (i14 != 0) {
                i13 = i10 | 1769472;
            } else if ((1572864 & i4) == 0) {
                if (uu5Var.g(po5Var)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            i16 = i13 | 918552576;
            i17 = i6 & 1024;
            if (i17 != 0) {
                i18 = i5 | 6;
                xygVar2 = xygVar;
            } else {
                xygVar2 = xygVar;
                if ((i5 & 6) == 0) {
                    if (uu5Var.g(xygVar2)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i5 | i19;
                } else {
                    i18 = i5;
                }
            }
            i20 = i6 & 2048;
            if (i20 != 0) {
                if ((i5 & 48) == 0) {
                    if (uu5Var.f(j4)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i6 & 4096;
                if (i23 != 0) {
                    if ((i5 & 384) == 0) {
                        i24 = i;
                        if (uu5Var.e(i24)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i22 |= i25;
                    }
                    i26 = i6 & 8192;
                    if (i26 != 0) {
                        i28 = i22 | 3072;
                    } else {
                        i27 = i22;
                        if ((i5 & 3072) == 0) {
                            if (uu5Var.h(z)) {
                                i29 = 2048;
                            } else {
                                i29 = 1024;
                            }
                            i27 |= i29;
                        }
                        i28 = i27;
                    }
                    i30 = i6 & 16384;
                    if (i30 != 0) {
                        i32 = i28 | 24576;
                    } else {
                        i31 = i28;
                        if ((i5 & 24576) == 0) {
                            i32 = i31 | (uu5Var.e(i2) ? 16384 : 8192);
                        } else {
                            i32 = i31;
                        }
                    }
                    i33 = i32 | 1769472;
                    i34 = i6 & 131072;
                    if (i34 != 0) {
                        i33 = i32 | 14352384;
                    } else if ((i5 & 12582912) == 0) {
                        if (uu5Var.i(gt5Var)) {
                            i35 = 8388608;
                        } else {
                            i35 = 4194304;
                        }
                        i33 |= i35;
                    }
                    if ((i5 & 100663296) == 0) {
                        if ((i6 & 262144) == 0 || !uu5Var.g(t5hVar)) {
                            i44 = 33554432;
                        } else {
                            i44 = 67108864;
                        }
                        i33 |= i44;
                    }
                    if ((i16 & 306783379) == 306783378 || (i33 & 38347923) != 38347922) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (uu5Var.Y(i16 & 1, z2)) {
                        uu5Var.d0();
                        i39 = i4 & 1;
                        jy1Var = a13.a;
                        if (i39 != 0 || uu5Var.D()) {
                            if (i45 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i8 != 0) {
                                jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                            }
                            if (i11 != 0) {
                                jM = qt.M(Float.NaN, 0L);
                            }
                            if (i14 != 0) {
                                po5Var3 = null;
                            } else {
                                po5Var3 = po5Var;
                            }
                            jM2 = qt.M(Float.NaN, 0L);
                            if (i17 != 0) {
                                xygVar2 = null;
                            }
                            if (i20 != 0) {
                                jM3 = qt.M(Float.NaN, 0L);
                            } else {
                                jM3 = j4;
                            }
                            if (i23 != 0) {
                                i24 = 1;
                            }
                            if (i26 != 0) {
                                z4 = true;
                            } else {
                                z4 = z;
                            }
                            if (i30 != 0) {
                                i40 = Integer.MAX_VALUE;
                            } else {
                                i40 = i2;
                            }
                            if (i34 != 0) {
                                objT = uu5Var.T();
                                if (objT == jy1Var) {
                                    objT = new j4h((byte) 5);
                                    uu5Var.t0(objT);
                                }
                                gt5Var3 = (gt5) objT;
                            } else {
                                gt5Var3 = gt5Var;
                            }
                            i41 = i6 & 262144;
                            map3 = np4.q;
                            if (i41 != 0) {
                                i33 &= -234881025;
                                t5hVar3 = (t5h) uu5Var.k(a);
                            } else {
                                t5hVar3 = t5hVar;
                            }
                            gt5Var4 = gt5Var3;
                            i42 = 1;
                        } else {
                            uu5Var.b0();
                            if ((i6 & 262144) != 0) {
                                i33 &= -234881025;
                            }
                            po5Var3 = po5Var;
                            jM2 = j3;
                            jM3 = j4;
                            z4 = z;
                            i40 = i2;
                            i42 = i3;
                            map3 = map;
                            gt5Var4 = gt5Var;
                            t5hVar3 = t5hVar;
                        }
                        uu5Var.s();
                        boolean z6 = z4;
                        uu5Var.i0(1676919260);
                        if (jE != 16) {
                            jM3 = jM3;
                            jC = jE;
                            z5 = false;
                        } else {
                            uu5Var.i0(1676920033);
                            jC = t5hVar3.c();
                            if (jC != 16) {
                                jC = ((wl2) uu5Var.k(a73.a)).a;
                            }
                            z5 = false;
                            uu5Var.r(false);
                        }
                        uu5Var.r(z5);
                        j9 = ((pl8) uu5Var.k(sl8.a)).a.a;
                        zF = uu5Var.f(j9);
                        objT2 = uu5Var.T();
                        if (zF || objT2 == jy1Var) {
                            objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                            uu5Var.t0(objT2);
                        }
                        a5hVar = (a5h) objT2;
                        zG = ((i16 & 14) == 4) | uu5Var.g(a5hVar);
                        objT3 = uu5Var.T();
                        if (zG || objT3 == jy1Var) {
                            tof tofVar = new tof((Object) a5hVar, (byte) 20);
                            b40Var.getClass();
                            z30 z30Var = new z30(b40Var);
                            z30Var.e(tofVar);
                            objT3 = z30Var.j();
                            uu5Var.t0(objT3);
                        }
                        b40 b40Var2 = (b40) objT3;
                        if (xygVar2 != null) {
                            i43 = xygVar2.a;
                        } else {
                            i43 = 0;
                        }
                        t5h t5hVar4 = t5hVar3;
                        int i46 = (i16 & 112) | ((i33 >> 12) & 7168);
                        int i47 = i33 << 6;
                        int i48 = i24;
                        int i49 = i42;
                        gt5 gt5Var5 = gt5Var4;
                        leg.H(b40Var2, sr9Var2, t5h.f(t5hVar4, jC, jM, po5Var3, null, jM2, null, i43, jM3, 16609104), gt5Var5, i48, z6, i40, i49, map3, null, uu5Var, i46 | (i47 & 57344) | (i47 & 458752) | (i47 & 3670016) | (i47 & 29360128) | (i47 & 234881024), (i16 >> 9) & 14, 512);
                        long j10 = jM;
                        i36 = i48;
                        j5 = j10;
                        z3 = z6;
                        sr9Var3 = sr9Var2;
                        map2 = map3;
                        j8 = jM3;
                        i37 = i49;
                        t5hVar2 = t5hVar4;
                        j6 = jE;
                        xygVar3 = xygVar2;
                        i38 = i40;
                        po5Var2 = po5Var3;
                        gt5Var2 = gt5Var5;
                        j7 = jM2;
                    } else {
                        uu5Var.b0();
                        long j11 = jM;
                        i36 = i24;
                        j5 = j11;
                        po5Var2 = po5Var;
                        z3 = z;
                        i37 = i3;
                        map2 = map;
                        gt5Var2 = gt5Var;
                        t5hVar2 = t5hVar;
                        j6 = jE;
                        sr9Var3 = sr9Var2;
                        xygVar3 = xygVar2;
                        j7 = j3;
                        j8 = j4;
                        i38 = i2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: n4h
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i4 | 1);
                                int iK2 = nal.K(i5);
                                b40 b40Var3 = b40Var;
                                sr9 sr9Var4 = sr9Var3;
                                long j12 = j6;
                                long j13 = j5;
                                po5 po5Var4 = po5Var2;
                                long j14 = j7;
                                xyg xygVar4 = xygVar3;
                                long j15 = j8;
                                byte b = i36;
                                boolean z7 = z3;
                                int i50 = i38;
                                boolean z8 = i37;
                                Map map4 = map2;
                                gt5 gt5Var6 = gt5Var2;
                                t5h t5hVar5 = t5hVar2;
                                int i51 = i6;
                                r4h.c(b40Var3, sr9Var4, j12, j13, po5Var4, j14, xygVar4, j15, b, z7, i50, z8 ? 1 : 0, map4, gt5Var6, t5hVar5, (uu5) obj, iK, iK2, i51);
                                return woi.a;
                            }
                        };
                    }
                }
                i22 |= 384;
                i24 = i;
                i26 = i6 & 8192;
                if (i26 != 0) {
                    i28 = i22 | 3072;
                } else {
                    i27 = i22;
                    if ((i5 & 3072) == 0) {
                        if (uu5Var.h(z)) {
                            i29 = 2048;
                        } else {
                            i29 = 1024;
                        }
                        i27 |= i29;
                    }
                    i28 = i27;
                }
                i30 = i6 & 16384;
                if (i30 != 0) {
                    i32 = i28 | 24576;
                } else {
                    i31 = i28;
                    if ((i5 & 24576) == 0) {
                        i32 = i31 | (uu5Var.e(i2) ? 16384 : 8192);
                    } else {
                        i32 = i31;
                    }
                }
                i33 = i32 | 1769472;
                i34 = i6 & 131072;
                if (i34 != 0) {
                    i33 = i32 | 14352384;
                } else if ((i5 & 12582912) == 0) {
                    if (uu5Var.i(gt5Var)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i33 |= i35;
                }
                if ((i5 & 100663296) == 0) {
                    if ((i6 & 262144) == 0) {
                        i44 = 33554432;
                    } else {
                        i44 = 33554432;
                    }
                    i33 |= i44;
                }
                if ((i16 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (uu5Var.Y(i16 & 1, z2)) {
                    uu5Var.d0();
                    i39 = i4 & 1;
                    jy1Var = a13.a;
                    if (i39 != 0) {
                        if (i45 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i8 != 0) {
                            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                        }
                        if (i11 != 0) {
                            jM = qt.M(Float.NaN, 0L);
                        }
                        if (i14 != 0) {
                            po5Var3 = null;
                        } else {
                            po5Var3 = po5Var;
                        }
                        jM2 = qt.M(Float.NaN, 0L);
                        if (i17 != 0) {
                            xygVar2 = null;
                        }
                        if (i20 != 0) {
                            jM3 = qt.M(Float.NaN, 0L);
                        } else {
                            jM3 = j4;
                        }
                        if (i23 != 0) {
                            i24 = 1;
                        }
                        if (i26 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i30 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i34 != 0) {
                            objT = uu5Var.T();
                            if (objT == jy1Var) {
                                objT = new j4h((byte) 5);
                                uu5Var.t0(objT);
                            }
                            gt5Var3 = (gt5) objT;
                        } else {
                            gt5Var3 = gt5Var;
                        }
                        i41 = i6 & 262144;
                        map3 = np4.q;
                        if (i41 != 0) {
                            i33 &= -234881025;
                            t5hVar3 = (t5h) uu5Var.k(a);
                        } else {
                            t5hVar3 = t5hVar;
                        }
                        gt5Var4 = gt5Var3;
                        i42 = 1;
                    } else {
                        if (i45 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i8 != 0) {
                            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                        }
                        if (i11 != 0) {
                            jM = qt.M(Float.NaN, 0L);
                        }
                        if (i14 != 0) {
                            po5Var3 = null;
                        } else {
                            po5Var3 = po5Var;
                        }
                        jM2 = qt.M(Float.NaN, 0L);
                        if (i17 != 0) {
                            xygVar2 = null;
                        }
                        if (i20 != 0) {
                            jM3 = qt.M(Float.NaN, 0L);
                        } else {
                            jM3 = j4;
                        }
                        if (i23 != 0) {
                            i24 = 1;
                        }
                        if (i26 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i30 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i34 != 0) {
                            objT = uu5Var.T();
                            if (objT == jy1Var) {
                                objT = new j4h((byte) 5);
                                uu5Var.t0(objT);
                            }
                            gt5Var3 = (gt5) objT;
                        } else {
                            gt5Var3 = gt5Var;
                        }
                        i41 = i6 & 262144;
                        map3 = np4.q;
                        if (i41 != 0) {
                            i33 &= -234881025;
                            t5hVar3 = (t5h) uu5Var.k(a);
                        } else {
                            t5hVar3 = t5hVar;
                        }
                        gt5Var4 = gt5Var3;
                        i42 = 1;
                    }
                    uu5Var.s();
                    boolean z7 = z4;
                    uu5Var.i0(1676919260);
                    if (jE != 16) {
                        jM3 = jM3;
                        jC = jE;
                        z5 = false;
                    } else {
                        uu5Var.i0(1676920033);
                        jC = t5hVar3.c();
                        if (jC != 16) {
                            jC = ((wl2) uu5Var.k(a73.a)).a;
                        }
                        z5 = false;
                        uu5Var.r(false);
                    }
                    uu5Var.r(z5);
                    j9 = ((pl8) uu5Var.k(sl8.a)).a.a;
                    zF = uu5Var.f(j9);
                    objT2 = uu5Var.T();
                    if (zF) {
                        objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                        uu5Var.t0(objT2);
                    }
                    a5hVar = (a5h) objT2;
                    zG = ((i16 & 14) == 4) | uu5Var.g(a5hVar);
                    objT3 = uu5Var.T();
                    if (zG) {
                        tof tofVar2 = new tof((Object) a5hVar, (byte) 20);
                        b40Var.getClass();
                        z30 z30Var2 = new z30(b40Var);
                        z30Var2.e(tofVar2);
                        objT3 = z30Var2.j();
                        uu5Var.t0(objT3);
                    } else {
                        tof tofVar3 = new tof((Object) a5hVar, (byte) 20);
                        b40Var.getClass();
                        z30 z30Var3 = new z30(b40Var);
                        z30Var3.e(tofVar3);
                        objT3 = z30Var3.j();
                        uu5Var.t0(objT3);
                    }
                    b40 b40Var3 = (b40) objT3;
                    if (xygVar2 != null) {
                        i43 = xygVar2.a;
                    } else {
                        i43 = 0;
                    }
                    t5h t5hVar5 = t5hVar3;
                    int i410 = (i16 & 112) | ((i33 >> 12) & 7168);
                    int i411 = i33 << 6;
                    int i412 = i24;
                    int i413 = i42;
                    gt5 gt5Var6 = gt5Var4;
                    leg.H(b40Var3, sr9Var2, t5h.f(t5hVar5, jC, jM, po5Var3, null, jM2, null, i43, jM3, 16609104), gt5Var6, i412, z7, i40, i413, map3, null, uu5Var, i410 | (i411 & 57344) | (i411 & 458752) | (i411 & 3670016) | (i411 & 29360128) | (i411 & 234881024), (i16 >> 9) & 14, 512);
                    long j12 = jM;
                    i36 = i412;
                    j5 = j12;
                    z3 = z7;
                    sr9Var3 = sr9Var2;
                    map2 = map3;
                    j8 = jM3;
                    i37 = i413;
                    t5hVar2 = t5hVar5;
                    j6 = jE;
                    xygVar3 = xygVar2;
                    i38 = i40;
                    po5Var2 = po5Var3;
                    gt5Var2 = gt5Var6;
                    j7 = jM2;
                } else {
                    uu5Var.b0();
                    long j13 = jM;
                    i36 = i24;
                    j5 = j13;
                    po5Var2 = po5Var;
                    z3 = z;
                    i37 = i3;
                    map2 = map;
                    gt5Var2 = gt5Var;
                    t5hVar2 = t5hVar;
                    j6 = jE;
                    sr9Var3 = sr9Var2;
                    xygVar3 = xygVar2;
                    j7 = j3;
                    j8 = j4;
                    i38 = i2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: n4h
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var4 = b40Var;
                            sr9 sr9Var4 = sr9Var3;
                            long j14 = j6;
                            long j15 = j5;
                            po5 po5Var4 = po5Var2;
                            long j16 = j7;
                            xyg xygVar4 = xygVar3;
                            long j17 = j8;
                            byte b = i36;
                            boolean z8 = z3;
                            int i50 = i38;
                            boolean z9 = i37;
                            Map map4 = map2;
                            gt5 gt5Var7 = gt5Var2;
                            t5h t5hVar6 = t5hVar2;
                            int i51 = i6;
                            r4h.c(b40Var4, sr9Var4, j14, j15, po5Var4, j16, xygVar4, j17, b, z8, i50, z9 ? 1 : 0, map4, gt5Var7, t5hVar6, (uu5) obj, iK, iK2, i51);
                            return woi.a;
                        }
                    };
                }
            }
            i18 |= 48;
            i22 = i18;
            i23 = i6 & 4096;
            if (i23 != 0) {
                if ((i5 & 384) == 0) {
                    i24 = i;
                    if (uu5Var.e(i24)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i22 |= i25;
                }
                i26 = i6 & 8192;
                if (i26 != 0) {
                    i28 = i22 | 3072;
                } else {
                    i27 = i22;
                    if ((i5 & 3072) == 0) {
                        if (uu5Var.h(z)) {
                            i29 = 2048;
                        } else {
                            i29 = 1024;
                        }
                        i27 |= i29;
                    }
                    i28 = i27;
                }
                i30 = i6 & 16384;
                if (i30 != 0) {
                    i32 = i28 | 24576;
                } else {
                    i31 = i28;
                    if ((i5 & 24576) == 0) {
                        i32 = i31 | (uu5Var.e(i2) ? 16384 : 8192);
                    } else {
                        i32 = i31;
                    }
                }
                i33 = i32 | 1769472;
                i34 = i6 & 131072;
                if (i34 != 0) {
                    i33 = i32 | 14352384;
                } else if ((i5 & 12582912) == 0) {
                    if (uu5Var.i(gt5Var)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i33 |= i35;
                }
                if ((i5 & 100663296) == 0) {
                    if ((i6 & 262144) == 0) {
                        i44 = 33554432;
                    } else {
                        i44 = 33554432;
                    }
                    i33 |= i44;
                }
                if ((i16 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (uu5Var.Y(i16 & 1, z2)) {
                    uu5Var.d0();
                    i39 = i4 & 1;
                    jy1Var = a13.a;
                    if (i39 != 0) {
                        if (i45 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i8 != 0) {
                            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                        }
                        if (i11 != 0) {
                            jM = qt.M(Float.NaN, 0L);
                        }
                        if (i14 != 0) {
                            po5Var3 = null;
                        } else {
                            po5Var3 = po5Var;
                        }
                        jM2 = qt.M(Float.NaN, 0L);
                        if (i17 != 0) {
                            xygVar2 = null;
                        }
                        if (i20 != 0) {
                            jM3 = qt.M(Float.NaN, 0L);
                        } else {
                            jM3 = j4;
                        }
                        if (i23 != 0) {
                            i24 = 1;
                        }
                        if (i26 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i30 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i34 != 0) {
                            objT = uu5Var.T();
                            if (objT == jy1Var) {
                                objT = new j4h((byte) 5);
                                uu5Var.t0(objT);
                            }
                            gt5Var3 = (gt5) objT;
                        } else {
                            gt5Var3 = gt5Var;
                        }
                        i41 = i6 & 262144;
                        map3 = np4.q;
                        if (i41 != 0) {
                            i33 &= -234881025;
                            t5hVar3 = (t5h) uu5Var.k(a);
                        } else {
                            t5hVar3 = t5hVar;
                        }
                        gt5Var4 = gt5Var3;
                        i42 = 1;
                    } else {
                        if (i45 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i8 != 0) {
                            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                        }
                        if (i11 != 0) {
                            jM = qt.M(Float.NaN, 0L);
                        }
                        if (i14 != 0) {
                            po5Var3 = null;
                        } else {
                            po5Var3 = po5Var;
                        }
                        jM2 = qt.M(Float.NaN, 0L);
                        if (i17 != 0) {
                            xygVar2 = null;
                        }
                        if (i20 != 0) {
                            jM3 = qt.M(Float.NaN, 0L);
                        } else {
                            jM3 = j4;
                        }
                        if (i23 != 0) {
                            i24 = 1;
                        }
                        if (i26 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i30 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i34 != 0) {
                            objT = uu5Var.T();
                            if (objT == jy1Var) {
                                objT = new j4h((byte) 5);
                                uu5Var.t0(objT);
                            }
                            gt5Var3 = (gt5) objT;
                        } else {
                            gt5Var3 = gt5Var;
                        }
                        i41 = i6 & 262144;
                        map3 = np4.q;
                        if (i41 != 0) {
                            i33 &= -234881025;
                            t5hVar3 = (t5h) uu5Var.k(a);
                        } else {
                            t5hVar3 = t5hVar;
                        }
                        gt5Var4 = gt5Var3;
                        i42 = 1;
                    }
                    uu5Var.s();
                    boolean z8 = z4;
                    uu5Var.i0(1676919260);
                    if (jE != 16) {
                        jM3 = jM3;
                        jC = jE;
                        z5 = false;
                    } else {
                        uu5Var.i0(1676920033);
                        jC = t5hVar3.c();
                        if (jC != 16) {
                            jC = ((wl2) uu5Var.k(a73.a)).a;
                        }
                        z5 = false;
                        uu5Var.r(false);
                    }
                    uu5Var.r(z5);
                    j9 = ((pl8) uu5Var.k(sl8.a)).a.a;
                    zF = uu5Var.f(j9);
                    objT2 = uu5Var.T();
                    if (zF) {
                        objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                        uu5Var.t0(objT2);
                    }
                    a5hVar = (a5h) objT2;
                    zG = ((i16 & 14) == 4) | uu5Var.g(a5hVar);
                    objT3 = uu5Var.T();
                    if (zG) {
                        tof tofVar4 = new tof((Object) a5hVar, (byte) 20);
                        b40Var.getClass();
                        z30 z30Var4 = new z30(b40Var);
                        z30Var4.e(tofVar4);
                        objT3 = z30Var4.j();
                        uu5Var.t0(objT3);
                    } else {
                        tof tofVar5 = new tof((Object) a5hVar, (byte) 20);
                        b40Var.getClass();
                        z30 z30Var5 = new z30(b40Var);
                        z30Var5.e(tofVar5);
                        objT3 = z30Var5.j();
                        uu5Var.t0(objT3);
                    }
                    b40 b40Var4 = (b40) objT3;
                    if (xygVar2 != null) {
                        i43 = xygVar2.a;
                    } else {
                        i43 = 0;
                    }
                    t5h t5hVar6 = t5hVar3;
                    int i414 = (i16 & 112) | ((i33 >> 12) & 7168);
                    int i415 = i33 << 6;
                    int i416 = i24;
                    int i417 = i42;
                    gt5 gt5Var7 = gt5Var4;
                    leg.H(b40Var4, sr9Var2, t5h.f(t5hVar6, jC, jM, po5Var3, null, jM2, null, i43, jM3, 16609104), gt5Var7, i416, z8, i40, i417, map3, null, uu5Var, i414 | (i415 & 57344) | (i415 & 458752) | (i415 & 3670016) | (i415 & 29360128) | (i415 & 234881024), (i16 >> 9) & 14, 512);
                    long j14 = jM;
                    i36 = i416;
                    j5 = j14;
                    z3 = z8;
                    sr9Var3 = sr9Var2;
                    map2 = map3;
                    j8 = jM3;
                    i37 = i417;
                    t5hVar2 = t5hVar6;
                    j6 = jE;
                    xygVar3 = xygVar2;
                    i38 = i40;
                    po5Var2 = po5Var3;
                    gt5Var2 = gt5Var7;
                    j7 = jM2;
                } else {
                    uu5Var.b0();
                    long j15 = jM;
                    i36 = i24;
                    j5 = j15;
                    po5Var2 = po5Var;
                    z3 = z;
                    i37 = i3;
                    map2 = map;
                    gt5Var2 = gt5Var;
                    t5hVar2 = t5hVar;
                    j6 = jE;
                    sr9Var3 = sr9Var2;
                    xygVar3 = xygVar2;
                    j7 = j3;
                    j8 = j4;
                    i38 = i2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: n4h
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var5 = b40Var;
                            sr9 sr9Var4 = sr9Var3;
                            long j16 = j6;
                            long j17 = j5;
                            po5 po5Var4 = po5Var2;
                            long j18 = j7;
                            xyg xygVar4 = xygVar3;
                            long j19 = j8;
                            byte b = i36;
                            boolean z9 = z3;
                            int i50 = i38;
                            boolean z10 = i37;
                            Map map4 = map2;
                            gt5 gt5Var8 = gt5Var2;
                            t5h t5hVar7 = t5hVar2;
                            int i51 = i6;
                            r4h.c(b40Var5, sr9Var4, j16, j17, po5Var4, j18, xygVar4, j19, b, z9, i50, z10 ? 1 : 0, map4, gt5Var8, t5hVar7, (uu5) obj, iK, iK2, i51);
                            return woi.a;
                        }
                    };
                }
            }
            i22 |= 384;
            i24 = i;
            i26 = i6 & 8192;
            if (i26 != 0) {
                i28 = i22 | 3072;
            } else {
                i27 = i22;
                if ((i5 & 3072) == 0) {
                    if (uu5Var.h(z)) {
                        i29 = 2048;
                    } else {
                        i29 = 1024;
                    }
                    i27 |= i29;
                }
                i28 = i27;
            }
            i30 = i6 & 16384;
            if (i30 != 0) {
                i32 = i28 | 24576;
            } else {
                i31 = i28;
                if ((i5 & 24576) == 0) {
                    i32 = i31 | (uu5Var.e(i2) ? 16384 : 8192);
                } else {
                    i32 = i31;
                }
            }
            i33 = i32 | 1769472;
            i34 = i6 & 131072;
            if (i34 != 0) {
                i33 = i32 | 14352384;
            } else if ((i5 & 12582912) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i33 |= i35;
            }
            if ((i5 & 100663296) == 0) {
                if ((i6 & 262144) == 0) {
                    i44 = 33554432;
                } else {
                    i44 = 33554432;
                }
                i33 |= i44;
            }
            if ((i16 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i16 & 1, z2)) {
                uu5Var.d0();
                i39 = i4 & 1;
                jy1Var = a13.a;
                if (i39 != 0) {
                    if (i45 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i11 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i14 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    jM2 = qt.M(Float.NaN, 0L);
                    if (i17 != 0) {
                        xygVar2 = null;
                    }
                    if (i20 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j4;
                    }
                    if (i23 != 0) {
                        i24 = 1;
                    }
                    if (i26 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i30 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i34 != 0) {
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = new j4h((byte) 5);
                            uu5Var.t0(objT);
                        }
                        gt5Var3 = (gt5) objT;
                    } else {
                        gt5Var3 = gt5Var;
                    }
                    i41 = i6 & 262144;
                    map3 = np4.q;
                    if (i41 != 0) {
                        i33 &= -234881025;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    gt5Var4 = gt5Var3;
                    i42 = 1;
                } else {
                    if (i45 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i11 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i14 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    jM2 = qt.M(Float.NaN, 0L);
                    if (i17 != 0) {
                        xygVar2 = null;
                    }
                    if (i20 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j4;
                    }
                    if (i23 != 0) {
                        i24 = 1;
                    }
                    if (i26 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i30 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i34 != 0) {
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = new j4h((byte) 5);
                            uu5Var.t0(objT);
                        }
                        gt5Var3 = (gt5) objT;
                    } else {
                        gt5Var3 = gt5Var;
                    }
                    i41 = i6 & 262144;
                    map3 = np4.q;
                    if (i41 != 0) {
                        i33 &= -234881025;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    gt5Var4 = gt5Var3;
                    i42 = 1;
                }
                uu5Var.s();
                boolean z9 = z4;
                uu5Var.i0(1676919260);
                if (jE != 16) {
                    jM3 = jM3;
                    jC = jE;
                    z5 = false;
                } else {
                    uu5Var.i0(1676920033);
                    jC = t5hVar3.c();
                    if (jC != 16) {
                        jC = ((wl2) uu5Var.k(a73.a)).a;
                    }
                    z5 = false;
                    uu5Var.r(false);
                }
                uu5Var.r(z5);
                j9 = ((pl8) uu5Var.k(sl8.a)).a.a;
                zF = uu5Var.f(j9);
                objT2 = uu5Var.T();
                if (zF) {
                    objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                    uu5Var.t0(objT2);
                }
                a5hVar = (a5h) objT2;
                zG = ((i16 & 14) == 4) | uu5Var.g(a5hVar);
                objT3 = uu5Var.T();
                if (zG) {
                    tof tofVar6 = new tof((Object) a5hVar, (byte) 20);
                    b40Var.getClass();
                    z30 z30Var6 = new z30(b40Var);
                    z30Var6.e(tofVar6);
                    objT3 = z30Var6.j();
                    uu5Var.t0(objT3);
                } else {
                    tof tofVar7 = new tof((Object) a5hVar, (byte) 20);
                    b40Var.getClass();
                    z30 z30Var7 = new z30(b40Var);
                    z30Var7.e(tofVar7);
                    objT3 = z30Var7.j();
                    uu5Var.t0(objT3);
                }
                b40 b40Var5 = (b40) objT3;
                if (xygVar2 != null) {
                    i43 = xygVar2.a;
                } else {
                    i43 = 0;
                }
                t5h t5hVar7 = t5hVar3;
                int i418 = (i16 & 112) | ((i33 >> 12) & 7168);
                int i419 = i33 << 6;
                int i4110 = i24;
                int i4111 = i42;
                gt5 gt5Var8 = gt5Var4;
                leg.H(b40Var5, sr9Var2, t5h.f(t5hVar7, jC, jM, po5Var3, null, jM2, null, i43, jM3, 16609104), gt5Var8, i4110, z9, i40, i4111, map3, null, uu5Var, i418 | (i419 & 57344) | (i419 & 458752) | (i419 & 3670016) | (i419 & 29360128) | (i419 & 234881024), (i16 >> 9) & 14, 512);
                long j16 = jM;
                i36 = i4110;
                j5 = j16;
                z3 = z9;
                sr9Var3 = sr9Var2;
                map2 = map3;
                j8 = jM3;
                i37 = i4111;
                t5hVar2 = t5hVar7;
                j6 = jE;
                xygVar3 = xygVar2;
                i38 = i40;
                po5Var2 = po5Var3;
                gt5Var2 = gt5Var8;
                j7 = jM2;
            } else {
                uu5Var.b0();
                long j17 = jM;
                i36 = i24;
                j5 = j17;
                po5Var2 = po5Var;
                z3 = z;
                i37 = i3;
                map2 = map;
                gt5Var2 = gt5Var;
                t5hVar2 = t5hVar;
                j6 = jE;
                sr9Var3 = sr9Var2;
                xygVar3 = xygVar2;
                j7 = j3;
                j8 = j4;
                i38 = i2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: n4h
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        b40 b40Var6 = b40Var;
                        sr9 sr9Var4 = sr9Var3;
                        long j18 = j6;
                        long j19 = j5;
                        po5 po5Var4 = po5Var2;
                        long j110 = j7;
                        xyg xygVar4 = xygVar3;
                        long j111 = j8;
                        byte b = i36;
                        boolean z10 = z3;
                        int i50 = i38;
                        boolean z11 = i37;
                        Map map4 = map2;
                        gt5 gt5Var9 = gt5Var2;
                        t5h t5hVar8 = t5hVar2;
                        int i51 = i6;
                        r4h.c(b40Var6, sr9Var4, j18, j19, po5Var4, j110, xygVar4, j111, b, z10, i50, z11 ? 1 : 0, map4, gt5Var9, t5hVar8, (uu5) obj, iK, iK2, i51);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 48;
        sr9Var2 = sr9Var;
        i8 = i6 & 4;
        if (i8 != 0) {
            i7 |= 384;
            jE = j;
        } else {
            jE = j;
            if ((i4 & 384) == 0) {
                if (uu5Var.f(jE)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i7 |= i9;
            }
        }
        i10 = i7 | 3072;
        i11 = i6 & 16;
        if (i11 != 0) {
            i10 = i7 | 27648;
            jM = j2;
        } else {
            jM = j2;
            if ((i4 & 24576) == 0) {
                if (uu5Var.f(jM)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i10 |= i12;
            }
        }
        i13 = i10 | 196608;
        i14 = i6 & 64;
        if (i14 != 0) {
            i13 = i10 | 1769472;
        } else if ((1572864 & i4) == 0) {
            if (uu5Var.g(po5Var)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i13 |= i15;
        }
        i16 = i13 | 918552576;
        i17 = i6 & 1024;
        if (i17 != 0) {
            i18 = i5 | 6;
            xygVar2 = xygVar;
        } else {
            xygVar2 = xygVar;
            if ((i5 & 6) == 0) {
                if (uu5Var.g(xygVar2)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i5 | i19;
            } else {
                i18 = i5;
            }
        }
        i20 = i6 & 2048;
        if (i20 != 0) {
            if ((i5 & 48) == 0) {
                if (uu5Var.f(j4)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i6 & 4096;
            if (i23 != 0) {
                if ((i5 & 384) == 0) {
                    i24 = i;
                    if (uu5Var.e(i24)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i22 |= i25;
                }
                i26 = i6 & 8192;
                if (i26 != 0) {
                    i28 = i22 | 3072;
                } else {
                    i27 = i22;
                    if ((i5 & 3072) == 0) {
                        if (uu5Var.h(z)) {
                            i29 = 2048;
                        } else {
                            i29 = 1024;
                        }
                        i27 |= i29;
                    }
                    i28 = i27;
                }
                i30 = i6 & 16384;
                if (i30 != 0) {
                    i32 = i28 | 24576;
                } else {
                    i31 = i28;
                    if ((i5 & 24576) == 0) {
                        i32 = i31 | (uu5Var.e(i2) ? 16384 : 8192);
                    } else {
                        i32 = i31;
                    }
                }
                i33 = i32 | 1769472;
                i34 = i6 & 131072;
                if (i34 != 0) {
                    i33 = i32 | 14352384;
                } else if ((i5 & 12582912) == 0) {
                    if (uu5Var.i(gt5Var)) {
                        i35 = 8388608;
                    } else {
                        i35 = 4194304;
                    }
                    i33 |= i35;
                }
                if ((i5 & 100663296) == 0) {
                    if ((i6 & 262144) == 0) {
                        i44 = 33554432;
                    } else {
                        i44 = 33554432;
                    }
                    i33 |= i44;
                }
                if ((i16 & 306783379) == 306783378) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (uu5Var.Y(i16 & 1, z2)) {
                    uu5Var.d0();
                    i39 = i4 & 1;
                    jy1Var = a13.a;
                    if (i39 != 0) {
                        if (i45 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i8 != 0) {
                            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                        }
                        if (i11 != 0) {
                            jM = qt.M(Float.NaN, 0L);
                        }
                        if (i14 != 0) {
                            po5Var3 = null;
                        } else {
                            po5Var3 = po5Var;
                        }
                        jM2 = qt.M(Float.NaN, 0L);
                        if (i17 != 0) {
                            xygVar2 = null;
                        }
                        if (i20 != 0) {
                            jM3 = qt.M(Float.NaN, 0L);
                        } else {
                            jM3 = j4;
                        }
                        if (i23 != 0) {
                            i24 = 1;
                        }
                        if (i26 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i30 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i34 != 0) {
                            objT = uu5Var.T();
                            if (objT == jy1Var) {
                                objT = new j4h((byte) 5);
                                uu5Var.t0(objT);
                            }
                            gt5Var3 = (gt5) objT;
                        } else {
                            gt5Var3 = gt5Var;
                        }
                        i41 = i6 & 262144;
                        map3 = np4.q;
                        if (i41 != 0) {
                            i33 &= -234881025;
                            t5hVar3 = (t5h) uu5Var.k(a);
                        } else {
                            t5hVar3 = t5hVar;
                        }
                        gt5Var4 = gt5Var3;
                        i42 = 1;
                    } else {
                        if (i45 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i8 != 0) {
                            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                        }
                        if (i11 != 0) {
                            jM = qt.M(Float.NaN, 0L);
                        }
                        if (i14 != 0) {
                            po5Var3 = null;
                        } else {
                            po5Var3 = po5Var;
                        }
                        jM2 = qt.M(Float.NaN, 0L);
                        if (i17 != 0) {
                            xygVar2 = null;
                        }
                        if (i20 != 0) {
                            jM3 = qt.M(Float.NaN, 0L);
                        } else {
                            jM3 = j4;
                        }
                        if (i23 != 0) {
                            i24 = 1;
                        }
                        if (i26 != 0) {
                            z4 = true;
                        } else {
                            z4 = z;
                        }
                        if (i30 != 0) {
                            i40 = Integer.MAX_VALUE;
                        } else {
                            i40 = i2;
                        }
                        if (i34 != 0) {
                            objT = uu5Var.T();
                            if (objT == jy1Var) {
                                objT = new j4h((byte) 5);
                                uu5Var.t0(objT);
                            }
                            gt5Var3 = (gt5) objT;
                        } else {
                            gt5Var3 = gt5Var;
                        }
                        i41 = i6 & 262144;
                        map3 = np4.q;
                        if (i41 != 0) {
                            i33 &= -234881025;
                            t5hVar3 = (t5h) uu5Var.k(a);
                        } else {
                            t5hVar3 = t5hVar;
                        }
                        gt5Var4 = gt5Var3;
                        i42 = 1;
                    }
                    uu5Var.s();
                    boolean z10 = z4;
                    uu5Var.i0(1676919260);
                    if (jE != 16) {
                        jM3 = jM3;
                        jC = jE;
                        z5 = false;
                    } else {
                        uu5Var.i0(1676920033);
                        jC = t5hVar3.c();
                        if (jC != 16) {
                            jC = ((wl2) uu5Var.k(a73.a)).a;
                        }
                        z5 = false;
                        uu5Var.r(false);
                    }
                    uu5Var.r(z5);
                    j9 = ((pl8) uu5Var.k(sl8.a)).a.a;
                    zF = uu5Var.f(j9);
                    objT2 = uu5Var.T();
                    if (zF) {
                        objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                        uu5Var.t0(objT2);
                    }
                    a5hVar = (a5h) objT2;
                    zG = ((i16 & 14) == 4) | uu5Var.g(a5hVar);
                    objT3 = uu5Var.T();
                    if (zG) {
                        tof tofVar8 = new tof((Object) a5hVar, (byte) 20);
                        b40Var.getClass();
                        z30 z30Var8 = new z30(b40Var);
                        z30Var8.e(tofVar8);
                        objT3 = z30Var8.j();
                        uu5Var.t0(objT3);
                    } else {
                        tof tofVar9 = new tof((Object) a5hVar, (byte) 20);
                        b40Var.getClass();
                        z30 z30Var9 = new z30(b40Var);
                        z30Var9.e(tofVar9);
                        objT3 = z30Var9.j();
                        uu5Var.t0(objT3);
                    }
                    b40 b40Var6 = (b40) objT3;
                    if (xygVar2 != null) {
                        i43 = xygVar2.a;
                    } else {
                        i43 = 0;
                    }
                    t5h t5hVar8 = t5hVar3;
                    int i4112 = (i16 & 112) | ((i33 >> 12) & 7168);
                    int i4113 = i33 << 6;
                    int i4114 = i24;
                    int i4115 = i42;
                    gt5 gt5Var9 = gt5Var4;
                    leg.H(b40Var6, sr9Var2, t5h.f(t5hVar8, jC, jM, po5Var3, null, jM2, null, i43, jM3, 16609104), gt5Var9, i4114, z10, i40, i4115, map3, null, uu5Var, i4112 | (i4113 & 57344) | (i4113 & 458752) | (i4113 & 3670016) | (i4113 & 29360128) | (i4113 & 234881024), (i16 >> 9) & 14, 512);
                    long j18 = jM;
                    i36 = i4114;
                    j5 = j18;
                    z3 = z10;
                    sr9Var3 = sr9Var2;
                    map2 = map3;
                    j8 = jM3;
                    i37 = i4115;
                    t5hVar2 = t5hVar8;
                    j6 = jE;
                    xygVar3 = xygVar2;
                    i38 = i40;
                    po5Var2 = po5Var3;
                    gt5Var2 = gt5Var9;
                    j7 = jM2;
                } else {
                    uu5Var.b0();
                    long j19 = jM;
                    i36 = i24;
                    j5 = j19;
                    po5Var2 = po5Var;
                    z3 = z;
                    i37 = i3;
                    map2 = map;
                    gt5Var2 = gt5Var;
                    t5hVar2 = t5hVar;
                    j6 = jE;
                    sr9Var3 = sr9Var2;
                    xygVar3 = xygVar2;
                    j7 = j3;
                    j8 = j4;
                    i38 = i2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: n4h
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i4 | 1);
                            int iK2 = nal.K(i5);
                            b40 b40Var7 = b40Var;
                            sr9 sr9Var4 = sr9Var3;
                            long j110 = j6;
                            long j111 = j5;
                            po5 po5Var4 = po5Var2;
                            long j112 = j7;
                            xyg xygVar4 = xygVar3;
                            long j113 = j8;
                            byte b = i36;
                            boolean z11 = z3;
                            int i50 = i38;
                            boolean z12 = i37;
                            Map map4 = map2;
                            gt5 gt5Var10 = gt5Var2;
                            t5h t5hVar9 = t5hVar2;
                            int i51 = i6;
                            r4h.c(b40Var7, sr9Var4, j110, j111, po5Var4, j112, xygVar4, j113, b, z11, i50, z12 ? 1 : 0, map4, gt5Var10, t5hVar9, (uu5) obj, iK, iK2, i51);
                            return woi.a;
                        }
                    };
                }
            }
            i22 |= 384;
            i24 = i;
            i26 = i6 & 8192;
            if (i26 != 0) {
                i28 = i22 | 3072;
            } else {
                i27 = i22;
                if ((i5 & 3072) == 0) {
                    if (uu5Var.h(z)) {
                        i29 = 2048;
                    } else {
                        i29 = 1024;
                    }
                    i27 |= i29;
                }
                i28 = i27;
            }
            i30 = i6 & 16384;
            if (i30 != 0) {
                i32 = i28 | 24576;
            } else {
                i31 = i28;
                if ((i5 & 24576) == 0) {
                    i32 = i31 | (uu5Var.e(i2) ? 16384 : 8192);
                } else {
                    i32 = i31;
                }
            }
            i33 = i32 | 1769472;
            i34 = i6 & 131072;
            if (i34 != 0) {
                i33 = i32 | 14352384;
            } else if ((i5 & 12582912) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i33 |= i35;
            }
            if ((i5 & 100663296) == 0) {
                if ((i6 & 262144) == 0) {
                    i44 = 33554432;
                } else {
                    i44 = 33554432;
                }
                i33 |= i44;
            }
            if ((i16 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i16 & 1, z2)) {
                uu5Var.d0();
                i39 = i4 & 1;
                jy1Var = a13.a;
                if (i39 != 0) {
                    if (i45 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i11 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i14 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    jM2 = qt.M(Float.NaN, 0L);
                    if (i17 != 0) {
                        xygVar2 = null;
                    }
                    if (i20 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j4;
                    }
                    if (i23 != 0) {
                        i24 = 1;
                    }
                    if (i26 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i30 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i34 != 0) {
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = new j4h((byte) 5);
                            uu5Var.t0(objT);
                        }
                        gt5Var3 = (gt5) objT;
                    } else {
                        gt5Var3 = gt5Var;
                    }
                    i41 = i6 & 262144;
                    map3 = np4.q;
                    if (i41 != 0) {
                        i33 &= -234881025;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    gt5Var4 = gt5Var3;
                    i42 = 1;
                } else {
                    if (i45 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i11 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i14 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    jM2 = qt.M(Float.NaN, 0L);
                    if (i17 != 0) {
                        xygVar2 = null;
                    }
                    if (i20 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j4;
                    }
                    if (i23 != 0) {
                        i24 = 1;
                    }
                    if (i26 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i30 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i34 != 0) {
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = new j4h((byte) 5);
                            uu5Var.t0(objT);
                        }
                        gt5Var3 = (gt5) objT;
                    } else {
                        gt5Var3 = gt5Var;
                    }
                    i41 = i6 & 262144;
                    map3 = np4.q;
                    if (i41 != 0) {
                        i33 &= -234881025;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    gt5Var4 = gt5Var3;
                    i42 = 1;
                }
                uu5Var.s();
                boolean z11 = z4;
                uu5Var.i0(1676919260);
                if (jE != 16) {
                    jM3 = jM3;
                    jC = jE;
                    z5 = false;
                } else {
                    uu5Var.i0(1676920033);
                    jC = t5hVar3.c();
                    if (jC != 16) {
                        jC = ((wl2) uu5Var.k(a73.a)).a;
                    }
                    z5 = false;
                    uu5Var.r(false);
                }
                uu5Var.r(z5);
                j9 = ((pl8) uu5Var.k(sl8.a)).a.a;
                zF = uu5Var.f(j9);
                objT2 = uu5Var.T();
                if (zF) {
                    objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                    uu5Var.t0(objT2);
                }
                a5hVar = (a5h) objT2;
                zG = ((i16 & 14) == 4) | uu5Var.g(a5hVar);
                objT3 = uu5Var.T();
                if (zG) {
                    tof tofVar10 = new tof((Object) a5hVar, (byte) 20);
                    b40Var.getClass();
                    z30 z30Var10 = new z30(b40Var);
                    z30Var10.e(tofVar10);
                    objT3 = z30Var10.j();
                    uu5Var.t0(objT3);
                } else {
                    tof tofVar11 = new tof((Object) a5hVar, (byte) 20);
                    b40Var.getClass();
                    z30 z30Var11 = new z30(b40Var);
                    z30Var11.e(tofVar11);
                    objT3 = z30Var11.j();
                    uu5Var.t0(objT3);
                }
                b40 b40Var7 = (b40) objT3;
                if (xygVar2 != null) {
                    i43 = xygVar2.a;
                } else {
                    i43 = 0;
                }
                t5h t5hVar9 = t5hVar3;
                int i4116 = (i16 & 112) | ((i33 >> 12) & 7168);
                int i4117 = i33 << 6;
                int i4118 = i24;
                int i4119 = i42;
                gt5 gt5Var10 = gt5Var4;
                leg.H(b40Var7, sr9Var2, t5h.f(t5hVar9, jC, jM, po5Var3, null, jM2, null, i43, jM3, 16609104), gt5Var10, i4118, z11, i40, i4119, map3, null, uu5Var, i4116 | (i4117 & 57344) | (i4117 & 458752) | (i4117 & 3670016) | (i4117 & 29360128) | (i4117 & 234881024), (i16 >> 9) & 14, 512);
                long j110 = jM;
                i36 = i4118;
                j5 = j110;
                z3 = z11;
                sr9Var3 = sr9Var2;
                map2 = map3;
                j8 = jM3;
                i37 = i4119;
                t5hVar2 = t5hVar9;
                j6 = jE;
                xygVar3 = xygVar2;
                i38 = i40;
                po5Var2 = po5Var3;
                gt5Var2 = gt5Var10;
                j7 = jM2;
            } else {
                uu5Var.b0();
                long j111 = jM;
                i36 = i24;
                j5 = j111;
                po5Var2 = po5Var;
                z3 = z;
                i37 = i3;
                map2 = map;
                gt5Var2 = gt5Var;
                t5hVar2 = t5hVar;
                j6 = jE;
                sr9Var3 = sr9Var2;
                xygVar3 = xygVar2;
                j7 = j3;
                j8 = j4;
                i38 = i2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: n4h
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        b40 b40Var8 = b40Var;
                        sr9 sr9Var4 = sr9Var3;
                        long j112 = j6;
                        long j113 = j5;
                        po5 po5Var4 = po5Var2;
                        long j114 = j7;
                        xyg xygVar4 = xygVar3;
                        long j115 = j8;
                        byte b = i36;
                        boolean z12 = z3;
                        int i50 = i38;
                        boolean z13 = i37;
                        Map map4 = map2;
                        gt5 gt5Var11 = gt5Var2;
                        t5h t5hVar10 = t5hVar2;
                        int i51 = i6;
                        r4h.c(b40Var8, sr9Var4, j112, j113, po5Var4, j114, xygVar4, j115, b, z12, i50, z13 ? 1 : 0, map4, gt5Var11, t5hVar10, (uu5) obj, iK, iK2, i51);
                        return woi.a;
                    }
                };
            }
        }
        i18 |= 48;
        i22 = i18;
        i23 = i6 & 4096;
        if (i23 != 0) {
            if ((i5 & 384) == 0) {
                i24 = i;
                if (uu5Var.e(i24)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i22 |= i25;
            }
            i26 = i6 & 8192;
            if (i26 != 0) {
                i28 = i22 | 3072;
            } else {
                i27 = i22;
                if ((i5 & 3072) == 0) {
                    if (uu5Var.h(z)) {
                        i29 = 2048;
                    } else {
                        i29 = 1024;
                    }
                    i27 |= i29;
                }
                i28 = i27;
            }
            i30 = i6 & 16384;
            if (i30 != 0) {
                i32 = i28 | 24576;
            } else {
                i31 = i28;
                if ((i5 & 24576) == 0) {
                    i32 = i31 | (uu5Var.e(i2) ? 16384 : 8192);
                } else {
                    i32 = i31;
                }
            }
            i33 = i32 | 1769472;
            i34 = i6 & 131072;
            if (i34 != 0) {
                i33 = i32 | 14352384;
            } else if ((i5 & 12582912) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i35 = 8388608;
                } else {
                    i35 = 4194304;
                }
                i33 |= i35;
            }
            if ((i5 & 100663296) == 0) {
                if ((i6 & 262144) == 0) {
                    i44 = 33554432;
                } else {
                    i44 = 33554432;
                }
                i33 |= i44;
            }
            if ((i16 & 306783379) == 306783378) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (uu5Var.Y(i16 & 1, z2)) {
                uu5Var.d0();
                i39 = i4 & 1;
                jy1Var = a13.a;
                if (i39 != 0) {
                    if (i45 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i11 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i14 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    jM2 = qt.M(Float.NaN, 0L);
                    if (i17 != 0) {
                        xygVar2 = null;
                    }
                    if (i20 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j4;
                    }
                    if (i23 != 0) {
                        i24 = 1;
                    }
                    if (i26 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i30 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i34 != 0) {
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = new j4h((byte) 5);
                            uu5Var.t0(objT);
                        }
                        gt5Var3 = (gt5) objT;
                    } else {
                        gt5Var3 = gt5Var;
                    }
                    i41 = i6 & 262144;
                    map3 = np4.q;
                    if (i41 != 0) {
                        i33 &= -234881025;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    gt5Var4 = gt5Var3;
                    i42 = 1;
                } else {
                    if (i45 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i8 != 0) {
                        jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                    }
                    if (i11 != 0) {
                        jM = qt.M(Float.NaN, 0L);
                    }
                    if (i14 != 0) {
                        po5Var3 = null;
                    } else {
                        po5Var3 = po5Var;
                    }
                    jM2 = qt.M(Float.NaN, 0L);
                    if (i17 != 0) {
                        xygVar2 = null;
                    }
                    if (i20 != 0) {
                        jM3 = qt.M(Float.NaN, 0L);
                    } else {
                        jM3 = j4;
                    }
                    if (i23 != 0) {
                        i24 = 1;
                    }
                    if (i26 != 0) {
                        z4 = true;
                    } else {
                        z4 = z;
                    }
                    if (i30 != 0) {
                        i40 = Integer.MAX_VALUE;
                    } else {
                        i40 = i2;
                    }
                    if (i34 != 0) {
                        objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = new j4h((byte) 5);
                            uu5Var.t0(objT);
                        }
                        gt5Var3 = (gt5) objT;
                    } else {
                        gt5Var3 = gt5Var;
                    }
                    i41 = i6 & 262144;
                    map3 = np4.q;
                    if (i41 != 0) {
                        i33 &= -234881025;
                        t5hVar3 = (t5h) uu5Var.k(a);
                    } else {
                        t5hVar3 = t5hVar;
                    }
                    gt5Var4 = gt5Var3;
                    i42 = 1;
                }
                uu5Var.s();
                boolean z12 = z4;
                uu5Var.i0(1676919260);
                if (jE != 16) {
                    jM3 = jM3;
                    jC = jE;
                    z5 = false;
                } else {
                    uu5Var.i0(1676920033);
                    jC = t5hVar3.c();
                    if (jC != 16) {
                        jC = ((wl2) uu5Var.k(a73.a)).a;
                    }
                    z5 = false;
                    uu5Var.r(false);
                }
                uu5Var.r(z5);
                j9 = ((pl8) uu5Var.k(sl8.a)).a.a;
                zF = uu5Var.f(j9);
                objT2 = uu5Var.T();
                if (zF) {
                    objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                    uu5Var.t0(objT2);
                }
                a5hVar = (a5h) objT2;
                zG = ((i16 & 14) == 4) | uu5Var.g(a5hVar);
                objT3 = uu5Var.T();
                if (zG) {
                    tof tofVar12 = new tof((Object) a5hVar, (byte) 20);
                    b40Var.getClass();
                    z30 z30Var12 = new z30(b40Var);
                    z30Var12.e(tofVar12);
                    objT3 = z30Var12.j();
                    uu5Var.t0(objT3);
                } else {
                    tof tofVar13 = new tof((Object) a5hVar, (byte) 20);
                    b40Var.getClass();
                    z30 z30Var13 = new z30(b40Var);
                    z30Var13.e(tofVar13);
                    objT3 = z30Var13.j();
                    uu5Var.t0(objT3);
                }
                b40 b40Var8 = (b40) objT3;
                if (xygVar2 != null) {
                    i43 = xygVar2.a;
                } else {
                    i43 = 0;
                }
                t5h t5hVar10 = t5hVar3;
                int i41110 = (i16 & 112) | ((i33 >> 12) & 7168);
                int i41111 = i33 << 6;
                int i41112 = i24;
                int i41113 = i42;
                gt5 gt5Var11 = gt5Var4;
                leg.H(b40Var8, sr9Var2, t5h.f(t5hVar10, jC, jM, po5Var3, null, jM2, null, i43, jM3, 16609104), gt5Var11, i41112, z12, i40, i41113, map3, null, uu5Var, i41110 | (i41111 & 57344) | (i41111 & 458752) | (i41111 & 3670016) | (i41111 & 29360128) | (i41111 & 234881024), (i16 >> 9) & 14, 512);
                long j112 = jM;
                i36 = i41112;
                j5 = j112;
                z3 = z12;
                sr9Var3 = sr9Var2;
                map2 = map3;
                j8 = jM3;
                i37 = i41113;
                t5hVar2 = t5hVar10;
                j6 = jE;
                xygVar3 = xygVar2;
                i38 = i40;
                po5Var2 = po5Var3;
                gt5Var2 = gt5Var11;
                j7 = jM2;
            } else {
                uu5Var.b0();
                long j113 = jM;
                i36 = i24;
                j5 = j113;
                po5Var2 = po5Var;
                z3 = z;
                i37 = i3;
                map2 = map;
                gt5Var2 = gt5Var;
                t5hVar2 = t5hVar;
                j6 = jE;
                sr9Var3 = sr9Var2;
                xygVar3 = xygVar2;
                j7 = j3;
                j8 = j4;
                i38 = i2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: n4h
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i4 | 1);
                        int iK2 = nal.K(i5);
                        b40 b40Var9 = b40Var;
                        sr9 sr9Var4 = sr9Var3;
                        long j114 = j6;
                        long j115 = j5;
                        po5 po5Var4 = po5Var2;
                        long j116 = j7;
                        xyg xygVar4 = xygVar3;
                        long j117 = j8;
                        byte b = i36;
                        boolean z13 = z3;
                        int i50 = i38;
                        boolean z14 = i37;
                        Map map4 = map2;
                        gt5 gt5Var12 = gt5Var2;
                        t5h t5hVar11 = t5hVar2;
                        int i51 = i6;
                        r4h.c(b40Var9, sr9Var4, j114, j115, po5Var4, j116, xygVar4, j117, b, z13, i50, z14 ? 1 : 0, map4, gt5Var12, t5hVar11, (uu5) obj, iK, iK2, i51);
                        return woi.a;
                    }
                };
            }
        }
        i22 |= 384;
        i24 = i;
        i26 = i6 & 8192;
        if (i26 != 0) {
            i28 = i22 | 3072;
        } else {
            i27 = i22;
            if ((i5 & 3072) == 0) {
                if (uu5Var.h(z)) {
                    i29 = 2048;
                } else {
                    i29 = 1024;
                }
                i27 |= i29;
            }
            i28 = i27;
        }
        i30 = i6 & 16384;
        if (i30 != 0) {
            i32 = i28 | 24576;
        } else {
            i31 = i28;
            if ((i5 & 24576) == 0) {
                i32 = i31 | (uu5Var.e(i2) ? 16384 : 8192);
            } else {
                i32 = i31;
            }
        }
        i33 = i32 | 1769472;
        i34 = i6 & 131072;
        if (i34 != 0) {
            i33 = i32 | 14352384;
        } else if ((i5 & 12582912) == 0) {
            if (uu5Var.i(gt5Var)) {
                i35 = 8388608;
            } else {
                i35 = 4194304;
            }
            i33 |= i35;
        }
        if ((i5 & 100663296) == 0) {
            if ((i6 & 262144) == 0) {
                i44 = 33554432;
            } else {
                i44 = 33554432;
            }
            i33 |= i44;
        }
        if ((i16 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (uu5Var.Y(i16 & 1, z2)) {
            uu5Var.d0();
            i39 = i4 & 1;
            jy1Var = a13.a;
            if (i39 != 0) {
                if (i45 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i8 != 0) {
                    jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                }
                if (i11 != 0) {
                    jM = qt.M(Float.NaN, 0L);
                }
                if (i14 != 0) {
                    po5Var3 = null;
                } else {
                    po5Var3 = po5Var;
                }
                jM2 = qt.M(Float.NaN, 0L);
                if (i17 != 0) {
                    xygVar2 = null;
                }
                if (i20 != 0) {
                    jM3 = qt.M(Float.NaN, 0L);
                } else {
                    jM3 = j4;
                }
                if (i23 != 0) {
                    i24 = 1;
                }
                if (i26 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i30 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i2;
                }
                if (i34 != 0) {
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new j4h((byte) 5);
                        uu5Var.t0(objT);
                    }
                    gt5Var3 = (gt5) objT;
                } else {
                    gt5Var3 = gt5Var;
                }
                i41 = i6 & 262144;
                map3 = np4.q;
                if (i41 != 0) {
                    i33 &= -234881025;
                    t5hVar3 = (t5h) uu5Var.k(a);
                } else {
                    t5hVar3 = t5hVar;
                }
                gt5Var4 = gt5Var3;
                i42 = 1;
            } else {
                if (i45 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i8 != 0) {
                    jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                }
                if (i11 != 0) {
                    jM = qt.M(Float.NaN, 0L);
                }
                if (i14 != 0) {
                    po5Var3 = null;
                } else {
                    po5Var3 = po5Var;
                }
                jM2 = qt.M(Float.NaN, 0L);
                if (i17 != 0) {
                    xygVar2 = null;
                }
                if (i20 != 0) {
                    jM3 = qt.M(Float.NaN, 0L);
                } else {
                    jM3 = j4;
                }
                if (i23 != 0) {
                    i24 = 1;
                }
                if (i26 != 0) {
                    z4 = true;
                } else {
                    z4 = z;
                }
                if (i30 != 0) {
                    i40 = Integer.MAX_VALUE;
                } else {
                    i40 = i2;
                }
                if (i34 != 0) {
                    objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new j4h((byte) 5);
                        uu5Var.t0(objT);
                    }
                    gt5Var3 = (gt5) objT;
                } else {
                    gt5Var3 = gt5Var;
                }
                i41 = i6 & 262144;
                map3 = np4.q;
                if (i41 != 0) {
                    i33 &= -234881025;
                    t5hVar3 = (t5h) uu5Var.k(a);
                } else {
                    t5hVar3 = t5hVar;
                }
                gt5Var4 = gt5Var3;
                i42 = 1;
            }
            uu5Var.s();
            boolean z13 = z4;
            uu5Var.i0(1676919260);
            if (jE != 16) {
                jM3 = jM3;
                jC = jE;
                z5 = false;
            } else {
                uu5Var.i0(1676920033);
                jC = t5hVar3.c();
                if (jC != 16) {
                    jC = ((wl2) uu5Var.k(a73.a)).a;
                }
                z5 = false;
                uu5Var.r(false);
            }
            uu5Var.r(z5);
            j9 = ((pl8) uu5Var.k(sl8.a)).a.a;
            zF = uu5Var.f(j9);
            objT2 = uu5Var.T();
            if (zF) {
                objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                uu5Var.t0(objT2);
            } else {
                objT2 = new a5h(new f2g(j9, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, j0h.c, (wie) null, 61438), null, 14);
                uu5Var.t0(objT2);
            }
            a5hVar = (a5h) objT2;
            zG = ((i16 & 14) == 4) | uu5Var.g(a5hVar);
            objT3 = uu5Var.T();
            if (zG) {
                tof tofVar14 = new tof((Object) a5hVar, (byte) 20);
                b40Var.getClass();
                z30 z30Var14 = new z30(b40Var);
                z30Var14.e(tofVar14);
                objT3 = z30Var14.j();
                uu5Var.t0(objT3);
            } else {
                tof tofVar15 = new tof((Object) a5hVar, (byte) 20);
                b40Var.getClass();
                z30 z30Var15 = new z30(b40Var);
                z30Var15.e(tofVar15);
                objT3 = z30Var15.j();
                uu5Var.t0(objT3);
            }
            b40 b40Var9 = (b40) objT3;
            if (xygVar2 != null) {
                i43 = xygVar2.a;
            } else {
                i43 = 0;
            }
            t5h t5hVar11 = t5hVar3;
            int i41114 = (i16 & 112) | ((i33 >> 12) & 7168);
            int i41115 = i33 << 6;
            int i41116 = i24;
            int i41117 = i42;
            gt5 gt5Var12 = gt5Var4;
            leg.H(b40Var9, sr9Var2, t5h.f(t5hVar11, jC, jM, po5Var3, null, jM2, null, i43, jM3, 16609104), gt5Var12, i41116, z13, i40, i41117, map3, null, uu5Var, i41114 | (i41115 & 57344) | (i41115 & 458752) | (i41115 & 3670016) | (i41115 & 29360128) | (i41115 & 234881024), (i16 >> 9) & 14, 512);
            long j114 = jM;
            i36 = i41116;
            j5 = j114;
            z3 = z13;
            sr9Var3 = sr9Var2;
            map2 = map3;
            j8 = jM3;
            i37 = i41117;
            t5hVar2 = t5hVar11;
            j6 = jE;
            xygVar3 = xygVar2;
            i38 = i40;
            po5Var2 = po5Var3;
            gt5Var2 = gt5Var12;
            j7 = jM2;
        } else {
            uu5Var.b0();
            long j115 = jM;
            i36 = i24;
            j5 = j115;
            po5Var2 = po5Var;
            z3 = z;
            i37 = i3;
            map2 = map;
            gt5Var2 = gt5Var;
            t5hVar2 = t5hVar;
            j6 = jE;
            sr9Var3 = sr9Var2;
            xygVar3 = xygVar2;
            j7 = j3;
            j8 = j4;
            i38 = i2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: n4h
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i4 | 1);
                    int iK2 = nal.K(i5);
                    b40 b40Var10 = b40Var;
                    sr9 sr9Var4 = sr9Var3;
                    long j116 = j6;
                    long j117 = j5;
                    po5 po5Var4 = po5Var2;
                    long j118 = j7;
                    xyg xygVar4 = xygVar3;
                    long j119 = j8;
                    byte b = i36;
                    boolean z14 = z3;
                    int i50 = i38;
                    boolean z15 = i37;
                    Map map4 = map2;
                    gt5 gt5Var13 = gt5Var2;
                    t5h t5hVar12 = t5hVar2;
                    int i51 = i6;
                    r4h.c(b40Var10, sr9Var4, j116, j117, po5Var4, j118, xygVar4, j119, b, z14, i50, z15 ? 1 : 0, map4, gt5Var13, t5hVar12, (uu5) obj, iK, iK2, i51);
                    return woi.a;
                }
            };
        }
    }
}
