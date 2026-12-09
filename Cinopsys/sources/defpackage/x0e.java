package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x0e {
    public static final zk4 a = new zk4(new my5((byte) 22), (byte) 0);

    public static final void a(boolean z, zz zzVar, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-452850935);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(zzVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.d(20.0f) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2;
            jw6 jw6VarA = qt.A();
            String strD0 = ual.d0(z ? R.string.collapse : R.string.expand, uu5Var);
            long j = ((pl8) uu5Var.k(sl8.a)).a.s;
            sr9 sr9VarP = ttf.p(pr9.q, 20.0f);
            boolean z2 = (i3 & 112) == 32;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new cb(zzVar, (byte) 19);
                uu5Var.t0(objT);
            }
            rs6.a(jw6VarA, strD0, ick.Z(sr9VarP, (gt5) objT), j, uu5Var, 0, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a50(z, (Object) zzVar, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0122  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:106:0x012a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0136  */
    /* JADX WARN: Code duplicated, block: B:112:0x013d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0146  */
    /* JADX WARN: Code duplicated, block: B:117:0x014a  */
    /* JADX WARN: Code duplicated, block: B:119:0x014d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0150  */
    /* JADX WARN: Code duplicated, block: B:123:0x0153  */
    /* JADX WARN: Code duplicated, block: B:125:0x0156  */
    /* JADX WARN: Code duplicated, block: B:126:0x0158  */
    /* JADX WARN: Code duplicated, block: B:128:0x015c  */
    /* JADX WARN: Code duplicated, block: B:129:0x015e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0162  */
    /* JADX WARN: Code duplicated, block: B:132:0x0164  */
    /* JADX WARN: Code duplicated, block: B:134:0x0168  */
    /* JADX WARN: Code duplicated, block: B:135:0x016a  */
    /* JADX WARN: Code duplicated, block: B:137:0x016e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0171  */
    /* JADX WARN: Code duplicated, block: B:140:0x0175 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x017a  */
    /* JADX WARN: Code duplicated, block: B:144:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x0183  */
    /* JADX WARN: Code duplicated, block: B:149:0x018d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0190  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:159:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:163:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:164:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:167:0x0227  */
    /* JADX WARN: Code duplicated, block: B:168:0x022d  */
    /* JADX WARN: Code duplicated, block: B:171:0x024d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0264  */
    /* JADX WARN: Code duplicated, block: B:175:0x028f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:182:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:188:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    /* JADX WARN: Instruction removed from duplicated block: B:171:0x024d, please report this as an issue */
    public static final void b(final String str, sr9 sr9Var, jw6 jw6Var, String str2, et5 et5Var, Integer num, String str3, Boolean bool, et5 et5Var2, float f, uu5 uu5Var, final int i, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        jw6 jw6Var2;
        int i6;
        int i7;
        String str4;
        int i8;
        int i9;
        et5 et5Var3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z;
        final String str5;
        final et5 et5Var4;
        final sr9 sr9Var3;
        final jw6 jw6Var3;
        final String str6;
        final Integer num2;
        final Boolean bool2;
        final float f2;
        final et5 et5Var5;
        f0d f0dVarW;
        sr9 sr9VarJ;
        Integer num3;
        String str7;
        Boolean bool3;
        et5 et5Var6;
        float f3;
        boolean z2;
        boolean z3;
        Boolean bool4;
        float f4;
        sr9 sr9VarF;
        et5 et5Var7;
        float f5;
        float f6;
        String str8;
        str.getClass();
        uu5Var.k0(1907240805);
        if ((i & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i24 = i3 & 2;
        if (i24 == 0) {
            if ((i & 48) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i & 384) == 0) {
                    jw6Var2 = jw6Var;
                    if (uu5Var.g(jw6Var2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i & 3072) == 0) {
                        str4 = str2;
                        if (uu5Var.g(str4)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i & 24576) == 0) {
                            et5Var3 = et5Var;
                            if (uu5Var.i(et5Var3)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        i11 = i3 & 32;
                        if (i11 != 0) {
                            i4 |= 196608;
                        } else if ((i & 196608) == 0) {
                            if (uu5Var.g(num)) {
                                i12 = 131072;
                            } else {
                                i12 = 65536;
                            }
                            i4 |= i12;
                        }
                        i13 = i3 & 64;
                        if (i13 != 0) {
                            i4 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            if (uu5Var.g(str3)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i4 |= i14;
                        }
                        i15 = i4 | 12582912;
                        i16 = i4;
                        i17 = i3 & 256;
                        if (i17 != 0) {
                            if ((i & 100663296) == 0) {
                                if (uu5Var.g(bool)) {
                                    i18 = 67108864;
                                } else {
                                    i18 = 33554432;
                                }
                                i15 |= i18;
                            }
                            i19 = i3 & 512;
                            if (i19 != 0) {
                                if ((i & 805306368) == 0) {
                                    if (uu5Var.i(et5Var2)) {
                                        i20 = 536870912;
                                    } else {
                                        i20 = 268435456;
                                    }
                                    i15 |= i20;
                                }
                                i21 = i3 & 1024;
                                if (i21 != 0) {
                                    i22 = 6;
                                } else if ((i2 & 6) == 0) {
                                    if (uu5Var.d(f)) {
                                        i23 = 4;
                                    } else {
                                        i23 = 2;
                                    }
                                    i22 = i2 | i23;
                                } else {
                                    i22 = i2;
                                }
                                if ((i15 & 306783379) == 306783378 || (i22 & 3) != 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (uu5Var.Y(i15 & 1, z)) {
                                    sr9VarJ = pr9.q;
                                    if (i24 != 0) {
                                        sr9Var2 = sr9VarJ;
                                    }
                                    if (i5 != 0) {
                                        jw6Var2 = null;
                                    }
                                    if (i7 != 0) {
                                        str4 = null;
                                    }
                                    if (i9 != 0) {
                                        et5Var3 = null;
                                    }
                                    if (i11 != 0) {
                                        num3 = null;
                                    } else {
                                        num3 = num;
                                    }
                                    if (i13 != 0) {
                                        str7 = null;
                                    } else {
                                        str7 = str3;
                                    }
                                    if (i17 != 0) {
                                        bool3 = null;
                                    } else {
                                        bool3 = bool;
                                    }
                                    if (i19 != 0) {
                                        et5Var6 = null;
                                    } else {
                                        et5Var6 = et5Var2;
                                    }
                                    if (i21 != 0) {
                                        f3 = 16.0f;
                                    } else {
                                        f3 = f;
                                    }
                                    if (bool3 != null || et5Var6 == null) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    if (z2 || et5Var3 == null) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    bool4 = Boolean.TRUE;
                                    if (e77.i(bool3, bool4)) {
                                        f4 = 0.0f;
                                    } else {
                                        f4 = -90.0f;
                                    }
                                    String str9 = str7;
                                    jw6 jw6Var4 = jw6Var2;
                                    zz zzVarB = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                                    et5Var7 = z2 ? et5Var6 : null;
                                    if (et5Var7 == null) {
                                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                                    }
                                    if (z3) {
                                        f5 = 0.0f;
                                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                                    } else {
                                        f5 = 0.0f;
                                    }
                                    sr9 sr9VarK = sr9VarF.K(sr9VarJ);
                                    if (z3) {
                                        f6 = f5;
                                    } else {
                                        f6 = 12.0f;
                                    }
                                    sr9 sr9VarG0 = leg.G0(sr9VarK, f3, f6);
                                    xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                                    int iHashCode = Long.hashCode(uu5Var.U);
                                    scb scbVarM = uu5Var.m();
                                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                                    u03.d.getClass();
                                    uu5Var.m0();
                                    if (uu5Var.T) {
                                        uu5Var.l(ci7.l0);
                                    } else {
                                        uu5Var.w0();
                                    }
                                    tl8.P(akd.y, uu5Var, xhdVarA);
                                    tl8.P(akd.x, uu5Var, scbVarM);
                                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                                    tl8.K(uu5Var);
                                    tl8.P(akd.w, uu5Var, sr9VarF0);
                                    if (num3 != null) {
                                        str8 = str + " (" + num3 + ")";
                                    } else {
                                        str8 = str;
                                    }
                                    boolean z4 = z3;
                                    c(str8, str9, jw6Var4, z4, e77.i(bool3, bool4), zzVarB, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                                    if (!z2 && !z4) {
                                        uu5Var.i0(670690212);
                                        a(e77.i(bool3, bool4), zzVarB, uu5Var, 0);
                                        uu5Var.r(false);
                                    } else if (et5Var3 != null || e77.i(bool3, Boolean.FALSE)) {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var.i0(670694324);
                                        d(str4, et5Var3, uu5Var, ((i15 >> 9) & 14) | ((i15 >> 18) & 112) | ((i15 >> 6) & 896));
                                        uu5Var.r(false);
                                    }
                                    uu5Var.r(true);
                                    num2 = num3;
                                    bool2 = bool3;
                                    str6 = str4;
                                    et5Var4 = et5Var6;
                                    f2 = f3;
                                    str5 = str9;
                                    sr9Var3 = sr9Var2;
                                    jw6Var3 = jw6Var4;
                                } else {
                                    uu5Var.b0();
                                    str5 = str3;
                                    et5Var4 = et5Var2;
                                    sr9Var3 = sr9Var2;
                                    jw6Var3 = jw6Var2;
                                    str6 = str4;
                                    num2 = num;
                                    bool2 = bool;
                                    f2 = f;
                                }
                                et5Var5 = et5Var3;
                                f0dVarW = uu5Var.w();
                                if (f0dVarW != null) {
                                    f0dVarW.d = new ut5() { // from class: v0e
                                        @Override // defpackage.ut5
                                        public final Object p(Object obj, Object obj2) {
                                            ((Integer) obj2).getClass();
                                            int iK = nal.K(i | 1);
                                            int iK2 = nal.K(i2);
                                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                            return woi.a;
                                        }
                                    };
                                }
                            }
                            i15 |= 805306368;
                            i21 = i3 & 1024;
                            if (i21 != 0) {
                                i22 = 6;
                            } else if ((i2 & 6) == 0) {
                                if (uu5Var.d(f)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i2 | i23;
                            } else {
                                i22 = i2;
                            }
                            if ((i15 & 306783379) == 306783378) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (uu5Var.Y(i15 & 1, z)) {
                                sr9VarJ = pr9.q;
                                if (i24 != 0) {
                                    sr9Var2 = sr9VarJ;
                                }
                                if (i5 != 0) {
                                    jw6Var2 = null;
                                }
                                if (i7 != 0) {
                                    str4 = null;
                                }
                                if (i9 != 0) {
                                    et5Var3 = null;
                                }
                                if (i11 != 0) {
                                    num3 = null;
                                } else {
                                    num3 = num;
                                }
                                if (i13 != 0) {
                                    str7 = null;
                                } else {
                                    str7 = str3;
                                }
                                if (i17 != 0) {
                                    bool3 = null;
                                } else {
                                    bool3 = bool;
                                }
                                if (i19 != 0) {
                                    et5Var6 = null;
                                } else {
                                    et5Var6 = et5Var2;
                                }
                                if (i21 != 0) {
                                    f3 = 16.0f;
                                } else {
                                    f3 = f;
                                }
                                if (bool3 != null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                bool4 = Boolean.TRUE;
                                if (e77.i(bool3, bool4)) {
                                    f4 = 0.0f;
                                } else {
                                    f4 = -90.0f;
                                }
                                String str10 = str7;
                                jw6 jw6Var5 = jw6Var2;
                                zz zzVarB2 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                                sr9VarF = ttf.f(sr9Var2, 1.0f);
                                if (z2) {
                                }
                                if (et5Var7 == null) {
                                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                                }
                                if (z3) {
                                    f5 = 0.0f;
                                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                                } else {
                                    f5 = 0.0f;
                                }
                                sr9 sr9VarK2 = sr9VarF.K(sr9VarJ);
                                if (z3) {
                                    f6 = f5;
                                } else {
                                    f6 = 12.0f;
                                }
                                sr9 sr9VarG1 = leg.G0(sr9VarK2, f3, f6);
                                xhd xhdVarA2 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                                int iHashCode2 = Long.hashCode(uu5Var.U);
                                scb scbVarM2 = uu5Var.m();
                                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarG1);
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, xhdVarA2);
                                tl8.P(akd.x, uu5Var, scbVarM2);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF1);
                                if (num3 != null) {
                                    str8 = str + " (" + num3 + ")";
                                } else {
                                    str8 = str;
                                }
                                boolean z5 = z3;
                                c(str8, str10, jw6Var5, z5, e77.i(bool3, bool4), zzVarB2, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                                if (!z2) {
                                    if (et5Var3 != null) {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    }
                                } else if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                                uu5Var.r(true);
                                num2 = num3;
                                bool2 = bool3;
                                str6 = str4;
                                et5Var4 = et5Var6;
                                f2 = f3;
                                str5 = str10;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var5;
                            } else {
                                uu5Var.b0();
                                str5 = str3;
                                et5Var4 = et5Var2;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var2;
                                str6 = str4;
                                num2 = num;
                                bool2 = bool;
                                f2 = f;
                            }
                            et5Var5 = et5Var3;
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: v0e
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i | 1);
                                        int iK2 = nal.K(i2);
                                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i15 = i16 | 113246208;
                        i19 = i3 & 512;
                        if (i19 != 0) {
                            if ((i & 805306368) == 0) {
                                if (uu5Var.i(et5Var2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i15 |= i20;
                            }
                            i21 = i3 & 1024;
                            if (i21 != 0) {
                                i22 = 6;
                            } else if ((i2 & 6) == 0) {
                                if (uu5Var.d(f)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i2 | i23;
                            } else {
                                i22 = i2;
                            }
                            if ((i15 & 306783379) == 306783378) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (uu5Var.Y(i15 & 1, z)) {
                                sr9VarJ = pr9.q;
                                if (i24 != 0) {
                                    sr9Var2 = sr9VarJ;
                                }
                                if (i5 != 0) {
                                    jw6Var2 = null;
                                }
                                if (i7 != 0) {
                                    str4 = null;
                                }
                                if (i9 != 0) {
                                    et5Var3 = null;
                                }
                                if (i11 != 0) {
                                    num3 = null;
                                } else {
                                    num3 = num;
                                }
                                if (i13 != 0) {
                                    str7 = null;
                                } else {
                                    str7 = str3;
                                }
                                if (i17 != 0) {
                                    bool3 = null;
                                } else {
                                    bool3 = bool;
                                }
                                if (i19 != 0) {
                                    et5Var6 = null;
                                } else {
                                    et5Var6 = et5Var2;
                                }
                                if (i21 != 0) {
                                    f3 = 16.0f;
                                } else {
                                    f3 = f;
                                }
                                if (bool3 != null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                bool4 = Boolean.TRUE;
                                if (e77.i(bool3, bool4)) {
                                    f4 = 0.0f;
                                } else {
                                    f4 = -90.0f;
                                }
                                String str11 = str7;
                                jw6 jw6Var6 = jw6Var2;
                                zz zzVarB3 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                                sr9VarF = ttf.f(sr9Var2, 1.0f);
                                if (z2) {
                                }
                                if (et5Var7 == null) {
                                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                                }
                                if (z3) {
                                    f5 = 0.0f;
                                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                                } else {
                                    f5 = 0.0f;
                                }
                                sr9 sr9VarK3 = sr9VarF.K(sr9VarJ);
                                if (z3) {
                                    f6 = f5;
                                } else {
                                    f6 = 12.0f;
                                }
                                sr9 sr9VarG2 = leg.G0(sr9VarK3, f3, f6);
                                xhd xhdVarA3 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                                int iHashCode3 = Long.hashCode(uu5Var.U);
                                scb scbVarM3 = uu5Var.m();
                                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG2);
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, xhdVarA3);
                                tl8.P(akd.x, uu5Var, scbVarM3);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF2);
                                if (num3 != null) {
                                    str8 = str + " (" + num3 + ")";
                                } else {
                                    str8 = str;
                                }
                                boolean z6 = z3;
                                c(str8, str11, jw6Var6, z6, e77.i(bool3, bool4), zzVarB3, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                                if (!z2) {
                                    if (et5Var3 != null) {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    }
                                } else if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                                uu5Var.r(true);
                                num2 = num3;
                                bool2 = bool3;
                                str6 = str4;
                                et5Var4 = et5Var6;
                                f2 = f3;
                                str5 = str11;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var6;
                            } else {
                                uu5Var.b0();
                                str5 = str3;
                                et5Var4 = et5Var2;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var2;
                                str6 = str4;
                                num2 = num;
                                bool2 = bool;
                                f2 = f;
                            }
                            et5Var5 = et5Var3;
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: v0e
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i | 1);
                                        int iK2 = nal.K(i2);
                                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i15 |= 805306368;
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str12 = str7;
                            jw6 jw6Var7 = jw6Var2;
                            zz zzVarB4 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK4 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG3 = leg.G0(sr9VarK4, f3, f6);
                            xhd xhdVarA4 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode4 = Long.hashCode(uu5Var.U);
                            scb scbVarM4 = uu5Var.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarG3);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA4);
                            tl8.P(akd.x, uu5Var, scbVarM4);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF3);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z7 = z3;
                            c(str8, str12, jw6Var7, z7, e77.i(bool3, bool4), zzVarB4, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str12;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var7;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i4 |= 24576;
                    et5Var3 = et5Var;
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (uu5Var.g(num)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        i4 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (uu5Var.g(str3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    i15 = i4 | 12582912;
                    i16 = i4;
                    i17 = i3 & 256;
                    if (i17 != 0) {
                        if ((i & 100663296) == 0) {
                            if (uu5Var.g(bool)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i15 |= i18;
                        }
                        i19 = i3 & 512;
                        if (i19 != 0) {
                            if ((i & 805306368) == 0) {
                                if (uu5Var.i(et5Var2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i15 |= i20;
                            }
                            i21 = i3 & 1024;
                            if (i21 != 0) {
                                i22 = 6;
                            } else if ((i2 & 6) == 0) {
                                if (uu5Var.d(f)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i2 | i23;
                            } else {
                                i22 = i2;
                            }
                            if ((i15 & 306783379) == 306783378) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (uu5Var.Y(i15 & 1, z)) {
                                sr9VarJ = pr9.q;
                                if (i24 != 0) {
                                    sr9Var2 = sr9VarJ;
                                }
                                if (i5 != 0) {
                                    jw6Var2 = null;
                                }
                                if (i7 != 0) {
                                    str4 = null;
                                }
                                if (i9 != 0) {
                                    et5Var3 = null;
                                }
                                if (i11 != 0) {
                                    num3 = null;
                                } else {
                                    num3 = num;
                                }
                                if (i13 != 0) {
                                    str7 = null;
                                } else {
                                    str7 = str3;
                                }
                                if (i17 != 0) {
                                    bool3 = null;
                                } else {
                                    bool3 = bool;
                                }
                                if (i19 != 0) {
                                    et5Var6 = null;
                                } else {
                                    et5Var6 = et5Var2;
                                }
                                if (i21 != 0) {
                                    f3 = 16.0f;
                                } else {
                                    f3 = f;
                                }
                                if (bool3 != null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                bool4 = Boolean.TRUE;
                                if (e77.i(bool3, bool4)) {
                                    f4 = 0.0f;
                                } else {
                                    f4 = -90.0f;
                                }
                                String str13 = str7;
                                jw6 jw6Var8 = jw6Var2;
                                zz zzVarB5 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                                sr9VarF = ttf.f(sr9Var2, 1.0f);
                                if (z2) {
                                }
                                if (et5Var7 == null) {
                                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                                }
                                if (z3) {
                                    f5 = 0.0f;
                                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                                } else {
                                    f5 = 0.0f;
                                }
                                sr9 sr9VarK5 = sr9VarF.K(sr9VarJ);
                                if (z3) {
                                    f6 = f5;
                                } else {
                                    f6 = 12.0f;
                                }
                                sr9 sr9VarG4 = leg.G0(sr9VarK5, f3, f6);
                                xhd xhdVarA5 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                                int iHashCode5 = Long.hashCode(uu5Var.U);
                                scb scbVarM5 = uu5Var.m();
                                sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarG4);
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, xhdVarA5);
                                tl8.P(akd.x, uu5Var, scbVarM5);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode5));
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF4);
                                if (num3 != null) {
                                    str8 = str + " (" + num3 + ")";
                                } else {
                                    str8 = str;
                                }
                                boolean z8 = z3;
                                c(str8, str13, jw6Var8, z8, e77.i(bool3, bool4), zzVarB5, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                                if (!z2) {
                                    if (et5Var3 != null) {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    }
                                } else if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                                uu5Var.r(true);
                                num2 = num3;
                                bool2 = bool3;
                                str6 = str4;
                                et5Var4 = et5Var6;
                                f2 = f3;
                                str5 = str13;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var8;
                            } else {
                                uu5Var.b0();
                                str5 = str3;
                                et5Var4 = et5Var2;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var2;
                                str6 = str4;
                                num2 = num;
                                bool2 = bool;
                                f2 = f;
                            }
                            et5Var5 = et5Var3;
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: v0e
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i | 1);
                                        int iK2 = nal.K(i2);
                                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i15 |= 805306368;
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str14 = str7;
                            jw6 jw6Var9 = jw6Var2;
                            zz zzVarB6 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK6 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG5 = leg.G0(sr9VarK6, f3, f6);
                            xhd xhdVarA6 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode6 = Long.hashCode(uu5Var.U);
                            scb scbVarM6 = uu5Var.m();
                            sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarG5);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA6);
                            tl8.P(akd.x, uu5Var, scbVarM6);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode6));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF5);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z9 = z3;
                            c(str8, str14, jw6Var9, z9, e77.i(bool3, bool4), zzVarB6, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str14;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var9;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 = i16 | 113246208;
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str15 = str7;
                            jw6 jw6Var10 = jw6Var2;
                            zz zzVarB7 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK7 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG6 = leg.G0(sr9VarK7, f3, f6);
                            xhd xhdVarA7 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode7 = Long.hashCode(uu5Var.U);
                            scb scbVarM7 = uu5Var.m();
                            sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarG6);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA7);
                            tl8.P(akd.x, uu5Var, scbVarM7);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode7));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF6);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z10 = z3;
                            c(str8, str15, jw6Var10, z10, e77.i(bool3, bool4), zzVarB7, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str15;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var10;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str16 = str7;
                        jw6 jw6Var11 = jw6Var2;
                        zz zzVarB8 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK8 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG7 = leg.G0(sr9VarK8, f3, f6);
                        xhd xhdVarA8 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode8 = Long.hashCode(uu5Var.U);
                        scb scbVarM8 = uu5Var.m();
                        sr9 sr9VarF7 = v7h.f0(uu5Var, sr9VarG7);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA8);
                        tl8.P(akd.x, uu5Var, scbVarM8);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode8));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF7);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z11 = z3;
                        c(str8, str16, jw6Var11, z11, e77.i(bool3, bool4), zzVarB8, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str16;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var11;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 3072;
                str4 = str2;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i & 24576) == 0) {
                        et5Var3 = et5Var;
                        if (uu5Var.i(et5Var3)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (uu5Var.g(num)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        i4 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (uu5Var.g(str3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    i15 = i4 | 12582912;
                    i16 = i4;
                    i17 = i3 & 256;
                    if (i17 != 0) {
                        if ((i & 100663296) == 0) {
                            if (uu5Var.g(bool)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i15 |= i18;
                        }
                        i19 = i3 & 512;
                        if (i19 != 0) {
                            if ((i & 805306368) == 0) {
                                if (uu5Var.i(et5Var2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i15 |= i20;
                            }
                            i21 = i3 & 1024;
                            if (i21 != 0) {
                                i22 = 6;
                            } else if ((i2 & 6) == 0) {
                                if (uu5Var.d(f)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i2 | i23;
                            } else {
                                i22 = i2;
                            }
                            if ((i15 & 306783379) == 306783378) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (uu5Var.Y(i15 & 1, z)) {
                                sr9VarJ = pr9.q;
                                if (i24 != 0) {
                                    sr9Var2 = sr9VarJ;
                                }
                                if (i5 != 0) {
                                    jw6Var2 = null;
                                }
                                if (i7 != 0) {
                                    str4 = null;
                                }
                                if (i9 != 0) {
                                    et5Var3 = null;
                                }
                                if (i11 != 0) {
                                    num3 = null;
                                } else {
                                    num3 = num;
                                }
                                if (i13 != 0) {
                                    str7 = null;
                                } else {
                                    str7 = str3;
                                }
                                if (i17 != 0) {
                                    bool3 = null;
                                } else {
                                    bool3 = bool;
                                }
                                if (i19 != 0) {
                                    et5Var6 = null;
                                } else {
                                    et5Var6 = et5Var2;
                                }
                                if (i21 != 0) {
                                    f3 = 16.0f;
                                } else {
                                    f3 = f;
                                }
                                if (bool3 != null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                bool4 = Boolean.TRUE;
                                if (e77.i(bool3, bool4)) {
                                    f4 = 0.0f;
                                } else {
                                    f4 = -90.0f;
                                }
                                String str17 = str7;
                                jw6 jw6Var12 = jw6Var2;
                                zz zzVarB9 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                                sr9VarF = ttf.f(sr9Var2, 1.0f);
                                if (z2) {
                                }
                                if (et5Var7 == null) {
                                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                                }
                                if (z3) {
                                    f5 = 0.0f;
                                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                                } else {
                                    f5 = 0.0f;
                                }
                                sr9 sr9VarK9 = sr9VarF.K(sr9VarJ);
                                if (z3) {
                                    f6 = f5;
                                } else {
                                    f6 = 12.0f;
                                }
                                sr9 sr9VarG8 = leg.G0(sr9VarK9, f3, f6);
                                xhd xhdVarA9 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                                int iHashCode9 = Long.hashCode(uu5Var.U);
                                scb scbVarM9 = uu5Var.m();
                                sr9 sr9VarF8 = v7h.f0(uu5Var, sr9VarG8);
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, xhdVarA9);
                                tl8.P(akd.x, uu5Var, scbVarM9);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode9));
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF8);
                                if (num3 != null) {
                                    str8 = str + " (" + num3 + ")";
                                } else {
                                    str8 = str;
                                }
                                boolean z12 = z3;
                                c(str8, str17, jw6Var12, z12, e77.i(bool3, bool4), zzVarB9, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                                if (!z2) {
                                    if (et5Var3 != null) {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    }
                                } else if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                                uu5Var.r(true);
                                num2 = num3;
                                bool2 = bool3;
                                str6 = str4;
                                et5Var4 = et5Var6;
                                f2 = f3;
                                str5 = str17;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var12;
                            } else {
                                uu5Var.b0();
                                str5 = str3;
                                et5Var4 = et5Var2;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var2;
                                str6 = str4;
                                num2 = num;
                                bool2 = bool;
                                f2 = f;
                            }
                            et5Var5 = et5Var3;
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: v0e
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i | 1);
                                        int iK2 = nal.K(i2);
                                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i15 |= 805306368;
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str18 = str7;
                            jw6 jw6Var13 = jw6Var2;
                            zz zzVarB10 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK10 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG9 = leg.G0(sr9VarK10, f3, f6);
                            xhd xhdVarA10 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode10 = Long.hashCode(uu5Var.U);
                            scb scbVarM10 = uu5Var.m();
                            sr9 sr9VarF9 = v7h.f0(uu5Var, sr9VarG9);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA10);
                            tl8.P(akd.x, uu5Var, scbVarM10);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode10));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF9);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z13 = z3;
                            c(str8, str18, jw6Var13, z13, e77.i(bool3, bool4), zzVarB10, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str18;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var13;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 = i16 | 113246208;
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str19 = str7;
                            jw6 jw6Var14 = jw6Var2;
                            zz zzVarB11 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK11 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG10 = leg.G0(sr9VarK11, f3, f6);
                            xhd xhdVarA11 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode11 = Long.hashCode(uu5Var.U);
                            scb scbVarM11 = uu5Var.m();
                            sr9 sr9VarF10 = v7h.f0(uu5Var, sr9VarG10);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA11);
                            tl8.P(akd.x, uu5Var, scbVarM11);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF10);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z14 = z3;
                            c(str8, str19, jw6Var14, z14, e77.i(bool3, bool4), zzVarB11, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str19;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var14;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str110 = str7;
                        jw6 jw6Var15 = jw6Var2;
                        zz zzVarB12 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK12 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG11 = leg.G0(sr9VarK12, f3, f6);
                        xhd xhdVarA12 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode12 = Long.hashCode(uu5Var.U);
                        scb scbVarM12 = uu5Var.m();
                        sr9 sr9VarF11 = v7h.f0(uu5Var, sr9VarG11);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA12);
                        tl8.P(akd.x, uu5Var, scbVarM12);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode12));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z15 = z3;
                        c(str8, str110, jw6Var15, z15, e77.i(bool3, bool4), zzVarB12, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str110;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var15;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                et5Var3 = et5Var;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (uu5Var.g(num)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (uu5Var.g(str3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i4 | 12582912;
                i16 = i4;
                i17 = i3 & 256;
                if (i17 != 0) {
                    if ((i & 100663296) == 0) {
                        if (uu5Var.g(bool)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str111 = str7;
                            jw6 jw6Var16 = jw6Var2;
                            zz zzVarB13 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK13 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG12 = leg.G0(sr9VarK13, f3, f6);
                            xhd xhdVarA13 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode13 = Long.hashCode(uu5Var.U);
                            scb scbVarM13 = uu5Var.m();
                            sr9 sr9VarF12 = v7h.f0(uu5Var, sr9VarG12);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA13);
                            tl8.P(akd.x, uu5Var, scbVarM13);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode13));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF12);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z16 = z3;
                            c(str8, str111, jw6Var16, z16, e77.i(bool3, bool4), zzVarB13, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str111;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var16;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str112 = str7;
                        jw6 jw6Var17 = jw6Var2;
                        zz zzVarB14 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK14 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG13 = leg.G0(sr9VarK14, f3, f6);
                        xhd xhdVarA14 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode14 = Long.hashCode(uu5Var.U);
                        scb scbVarM14 = uu5Var.m();
                        sr9 sr9VarF13 = v7h.f0(uu5Var, sr9VarG13);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA14);
                        tl8.P(akd.x, uu5Var, scbVarM14);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode14));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF13);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z17 = z3;
                        c(str8, str112, jw6Var17, z17, e77.i(bool3, bool4), zzVarB14, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str112;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var17;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 = i16 | 113246208;
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str113 = str7;
                        jw6 jw6Var18 = jw6Var2;
                        zz zzVarB15 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK15 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG14 = leg.G0(sr9VarK15, f3, f6);
                        xhd xhdVarA15 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode15 = Long.hashCode(uu5Var.U);
                        scb scbVarM15 = uu5Var.m();
                        sr9 sr9VarF14 = v7h.f0(uu5Var, sr9VarG14);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA15);
                        tl8.P(akd.x, uu5Var, scbVarM15);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode15));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF14);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z18 = z3;
                        c(str8, str113, jw6Var18, z18, e77.i(bool3, bool4), zzVarB15, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str113;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var18;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str114 = str7;
                    jw6 jw6Var19 = jw6Var2;
                    zz zzVarB16 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK16 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG15 = leg.G0(sr9VarK16, f3, f6);
                    xhd xhdVarA16 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode16 = Long.hashCode(uu5Var.U);
                    scb scbVarM16 = uu5Var.m();
                    sr9 sr9VarF15 = v7h.f0(uu5Var, sr9VarG15);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA16);
                    tl8.P(akd.x, uu5Var, scbVarM16);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode16));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF15);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z19 = z3;
                    c(str8, str114, jw6Var19, z19, e77.i(bool3, bool4), zzVarB16, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str114;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var19;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 384;
            jw6Var2 = jw6Var;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i & 3072) == 0) {
                    str4 = str2;
                    if (uu5Var.g(str4)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i & 24576) == 0) {
                        et5Var3 = et5Var;
                        if (uu5Var.i(et5Var3)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (uu5Var.g(num)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        i4 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (uu5Var.g(str3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    i15 = i4 | 12582912;
                    i16 = i4;
                    i17 = i3 & 256;
                    if (i17 != 0) {
                        if ((i & 100663296) == 0) {
                            if (uu5Var.g(bool)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i15 |= i18;
                        }
                        i19 = i3 & 512;
                        if (i19 != 0) {
                            if ((i & 805306368) == 0) {
                                if (uu5Var.i(et5Var2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i15 |= i20;
                            }
                            i21 = i3 & 1024;
                            if (i21 != 0) {
                                i22 = 6;
                            } else if ((i2 & 6) == 0) {
                                if (uu5Var.d(f)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i2 | i23;
                            } else {
                                i22 = i2;
                            }
                            if ((i15 & 306783379) == 306783378) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (uu5Var.Y(i15 & 1, z)) {
                                sr9VarJ = pr9.q;
                                if (i24 != 0) {
                                    sr9Var2 = sr9VarJ;
                                }
                                if (i5 != 0) {
                                    jw6Var2 = null;
                                }
                                if (i7 != 0) {
                                    str4 = null;
                                }
                                if (i9 != 0) {
                                    et5Var3 = null;
                                }
                                if (i11 != 0) {
                                    num3 = null;
                                } else {
                                    num3 = num;
                                }
                                if (i13 != 0) {
                                    str7 = null;
                                } else {
                                    str7 = str3;
                                }
                                if (i17 != 0) {
                                    bool3 = null;
                                } else {
                                    bool3 = bool;
                                }
                                if (i19 != 0) {
                                    et5Var6 = null;
                                } else {
                                    et5Var6 = et5Var2;
                                }
                                if (i21 != 0) {
                                    f3 = 16.0f;
                                } else {
                                    f3 = f;
                                }
                                if (bool3 != null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                bool4 = Boolean.TRUE;
                                if (e77.i(bool3, bool4)) {
                                    f4 = 0.0f;
                                } else {
                                    f4 = -90.0f;
                                }
                                String str115 = str7;
                                jw6 jw6Var110 = jw6Var2;
                                zz zzVarB17 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                                sr9VarF = ttf.f(sr9Var2, 1.0f);
                                if (z2) {
                                }
                                if (et5Var7 == null) {
                                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                                }
                                if (z3) {
                                    f5 = 0.0f;
                                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                                } else {
                                    f5 = 0.0f;
                                }
                                sr9 sr9VarK17 = sr9VarF.K(sr9VarJ);
                                if (z3) {
                                    f6 = f5;
                                } else {
                                    f6 = 12.0f;
                                }
                                sr9 sr9VarG16 = leg.G0(sr9VarK17, f3, f6);
                                xhd xhdVarA17 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                                int iHashCode17 = Long.hashCode(uu5Var.U);
                                scb scbVarM17 = uu5Var.m();
                                sr9 sr9VarF16 = v7h.f0(uu5Var, sr9VarG16);
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, xhdVarA17);
                                tl8.P(akd.x, uu5Var, scbVarM17);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode17));
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF16);
                                if (num3 != null) {
                                    str8 = str + " (" + num3 + ")";
                                } else {
                                    str8 = str;
                                }
                                boolean z110 = z3;
                                c(str8, str115, jw6Var110, z110, e77.i(bool3, bool4), zzVarB17, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                                if (!z2) {
                                    if (et5Var3 != null) {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    }
                                } else if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                                uu5Var.r(true);
                                num2 = num3;
                                bool2 = bool3;
                                str6 = str4;
                                et5Var4 = et5Var6;
                                f2 = f3;
                                str5 = str115;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var110;
                            } else {
                                uu5Var.b0();
                                str5 = str3;
                                et5Var4 = et5Var2;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var2;
                                str6 = str4;
                                num2 = num;
                                bool2 = bool;
                                f2 = f;
                            }
                            et5Var5 = et5Var3;
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: v0e
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i | 1);
                                        int iK2 = nal.K(i2);
                                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i15 |= 805306368;
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str116 = str7;
                            jw6 jw6Var111 = jw6Var2;
                            zz zzVarB18 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK18 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG17 = leg.G0(sr9VarK18, f3, f6);
                            xhd xhdVarA18 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode18 = Long.hashCode(uu5Var.U);
                            scb scbVarM18 = uu5Var.m();
                            sr9 sr9VarF17 = v7h.f0(uu5Var, sr9VarG17);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA18);
                            tl8.P(akd.x, uu5Var, scbVarM18);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode18));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF17);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z111 = z3;
                            c(str8, str116, jw6Var111, z111, e77.i(bool3, bool4), zzVarB18, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str116;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var111;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 = i16 | 113246208;
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str117 = str7;
                            jw6 jw6Var112 = jw6Var2;
                            zz zzVarB19 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK19 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG18 = leg.G0(sr9VarK19, f3, f6);
                            xhd xhdVarA19 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode19 = Long.hashCode(uu5Var.U);
                            scb scbVarM19 = uu5Var.m();
                            sr9 sr9VarF18 = v7h.f0(uu5Var, sr9VarG18);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA19);
                            tl8.P(akd.x, uu5Var, scbVarM19);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode19));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF18);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z112 = z3;
                            c(str8, str117, jw6Var112, z112, e77.i(bool3, bool4), zzVarB19, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str117;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var112;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str118 = str7;
                        jw6 jw6Var113 = jw6Var2;
                        zz zzVarB110 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK110 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG19 = leg.G0(sr9VarK110, f3, f6);
                        xhd xhdVarA110 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode110 = Long.hashCode(uu5Var.U);
                        scb scbVarM110 = uu5Var.m();
                        sr9 sr9VarF19 = v7h.f0(uu5Var, sr9VarG19);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA110);
                        tl8.P(akd.x, uu5Var, scbVarM110);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode110));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF19);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z113 = z3;
                        c(str8, str118, jw6Var113, z113, e77.i(bool3, bool4), zzVarB110, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str118;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var113;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                et5Var3 = et5Var;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (uu5Var.g(num)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (uu5Var.g(str3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i4 | 12582912;
                i16 = i4;
                i17 = i3 & 256;
                if (i17 != 0) {
                    if ((i & 100663296) == 0) {
                        if (uu5Var.g(bool)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str119 = str7;
                            jw6 jw6Var114 = jw6Var2;
                            zz zzVarB111 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK111 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG110 = leg.G0(sr9VarK111, f3, f6);
                            xhd xhdVarA111 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode111 = Long.hashCode(uu5Var.U);
                            scb scbVarM111 = uu5Var.m();
                            sr9 sr9VarF110 = v7h.f0(uu5Var, sr9VarG110);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA111);
                            tl8.P(akd.x, uu5Var, scbVarM111);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF110);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z114 = z3;
                            c(str8, str119, jw6Var114, z114, e77.i(bool3, bool4), zzVarB111, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str119;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var114;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str1110 = str7;
                        jw6 jw6Var115 = jw6Var2;
                        zz zzVarB112 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK112 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG111 = leg.G0(sr9VarK112, f3, f6);
                        xhd xhdVarA112 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode112 = Long.hashCode(uu5Var.U);
                        scb scbVarM112 = uu5Var.m();
                        sr9 sr9VarF111 = v7h.f0(uu5Var, sr9VarG111);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA112);
                        tl8.P(akd.x, uu5Var, scbVarM112);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode112));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF111);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z115 = z3;
                        c(str8, str1110, jw6Var115, z115, e77.i(bool3, bool4), zzVarB112, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str1110;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var115;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 = i16 | 113246208;
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str1111 = str7;
                        jw6 jw6Var116 = jw6Var2;
                        zz zzVarB113 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK113 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG112 = leg.G0(sr9VarK113, f3, f6);
                        xhd xhdVarA113 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode113 = Long.hashCode(uu5Var.U);
                        scb scbVarM113 = uu5Var.m();
                        sr9 sr9VarF112 = v7h.f0(uu5Var, sr9VarG112);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA113);
                        tl8.P(akd.x, uu5Var, scbVarM113);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode113));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF112);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z116 = z3;
                        c(str8, str1111, jw6Var116, z116, e77.i(bool3, bool4), zzVarB113, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str1111;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var116;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1112 = str7;
                    jw6 jw6Var117 = jw6Var2;
                    zz zzVarB114 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK114 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG113 = leg.G0(sr9VarK114, f3, f6);
                    xhd xhdVarA114 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode114 = Long.hashCode(uu5Var.U);
                    scb scbVarM114 = uu5Var.m();
                    sr9 sr9VarF113 = v7h.f0(uu5Var, sr9VarG113);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA114);
                    tl8.P(akd.x, uu5Var, scbVarM114);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode114));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF113);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z117 = z3;
                    c(str8, str1112, jw6Var117, z117, e77.i(bool3, bool4), zzVarB114, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1112;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var117;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            str4 = str2;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i & 24576) == 0) {
                    et5Var3 = et5Var;
                    if (uu5Var.i(et5Var3)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (uu5Var.g(num)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (uu5Var.g(str3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i4 | 12582912;
                i16 = i4;
                i17 = i3 & 256;
                if (i17 != 0) {
                    if ((i & 100663296) == 0) {
                        if (uu5Var.g(bool)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str1113 = str7;
                            jw6 jw6Var118 = jw6Var2;
                            zz zzVarB115 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK115 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG114 = leg.G0(sr9VarK115, f3, f6);
                            xhd xhdVarA115 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode115 = Long.hashCode(uu5Var.U);
                            scb scbVarM115 = uu5Var.m();
                            sr9 sr9VarF114 = v7h.f0(uu5Var, sr9VarG114);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA115);
                            tl8.P(akd.x, uu5Var, scbVarM115);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode115));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF114);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z118 = z3;
                            c(str8, str1113, jw6Var118, z118, e77.i(bool3, bool4), zzVarB115, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str1113;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var118;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str1114 = str7;
                        jw6 jw6Var119 = jw6Var2;
                        zz zzVarB116 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK116 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG115 = leg.G0(sr9VarK116, f3, f6);
                        xhd xhdVarA116 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode116 = Long.hashCode(uu5Var.U);
                        scb scbVarM116 = uu5Var.m();
                        sr9 sr9VarF115 = v7h.f0(uu5Var, sr9VarG115);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA116);
                        tl8.P(akd.x, uu5Var, scbVarM116);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode116));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF115);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z119 = z3;
                        c(str8, str1114, jw6Var119, z119, e77.i(bool3, bool4), zzVarB116, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str1114;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var119;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 = i16 | 113246208;
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str1115 = str7;
                        jw6 jw6Var1110 = jw6Var2;
                        zz zzVarB117 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK117 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG116 = leg.G0(sr9VarK117, f3, f6);
                        xhd xhdVarA117 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode117 = Long.hashCode(uu5Var.U);
                        scb scbVarM117 = uu5Var.m();
                        sr9 sr9VarF116 = v7h.f0(uu5Var, sr9VarG116);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA117);
                        tl8.P(akd.x, uu5Var, scbVarM117);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode117));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF116);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z1110 = z3;
                        c(str8, str1115, jw6Var1110, z1110, e77.i(bool3, bool4), zzVarB117, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str1115;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var1110;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1116 = str7;
                    jw6 jw6Var1111 = jw6Var2;
                    zz zzVarB118 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK118 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG117 = leg.G0(sr9VarK118, f3, f6);
                    xhd xhdVarA118 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode118 = Long.hashCode(uu5Var.U);
                    scb scbVarM118 = uu5Var.m();
                    sr9 sr9VarF117 = v7h.f0(uu5Var, sr9VarG117);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA118);
                    tl8.P(akd.x, uu5Var, scbVarM118);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode118));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF117);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z1111 = z3;
                    c(str8, str1116, jw6Var1111, z1111, e77.i(bool3, bool4), zzVarB118, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1116;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var1111;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            et5Var3 = et5Var;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (uu5Var.g(num)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (uu5Var.g(str3)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            i15 = i4 | 12582912;
            i16 = i4;
            i17 = i3 & 256;
            if (i17 != 0) {
                if ((i & 100663296) == 0) {
                    if (uu5Var.g(bool)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i15 |= i18;
                }
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str1117 = str7;
                        jw6 jw6Var1112 = jw6Var2;
                        zz zzVarB119 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK119 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG118 = leg.G0(sr9VarK119, f3, f6);
                        xhd xhdVarA119 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode119 = Long.hashCode(uu5Var.U);
                        scb scbVarM119 = uu5Var.m();
                        sr9 sr9VarF118 = v7h.f0(uu5Var, sr9VarG118);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA119);
                        tl8.P(akd.x, uu5Var, scbVarM119);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode119));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF118);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z1112 = z3;
                        c(str8, str1117, jw6Var1112, z1112, e77.i(bool3, bool4), zzVarB119, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str1117;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var1112;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1118 = str7;
                    jw6 jw6Var1113 = jw6Var2;
                    zz zzVarB1110 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK1110 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG119 = leg.G0(sr9VarK1110, f3, f6);
                    xhd xhdVarA1110 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode1110 = Long.hashCode(uu5Var.U);
                    scb scbVarM1110 = uu5Var.m();
                    sr9 sr9VarF119 = v7h.f0(uu5Var, sr9VarG119);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA1110);
                    tl8.P(akd.x, uu5Var, scbVarM1110);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1110));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF119);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z1113 = z3;
                    c(str8, str1118, jw6Var1113, z1113, e77.i(bool3, bool4), zzVarB1110, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1118;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var1113;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 = i16 | 113246208;
            i19 = i3 & 512;
            if (i19 != 0) {
                if ((i & 805306368) == 0) {
                    if (uu5Var.i(et5Var2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i15 |= i20;
                }
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1119 = str7;
                    jw6 jw6Var1114 = jw6Var2;
                    zz zzVarB1111 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK1111 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG1110 = leg.G0(sr9VarK1111, f3, f6);
                    xhd xhdVarA1111 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode1111 = Long.hashCode(uu5Var.U);
                    scb scbVarM1111 = uu5Var.m();
                    sr9 sr9VarF1110 = v7h.f0(uu5Var, sr9VarG1110);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA1111);
                    tl8.P(akd.x, uu5Var, scbVarM1111);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF1110);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z1114 = z3;
                    c(str8, str1119, jw6Var1114, z1114, e77.i(bool3, bool4), zzVarB1111, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1119;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var1114;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 |= 805306368;
            i21 = i3 & 1024;
            if (i21 != 0) {
                i22 = 6;
            } else if ((i2 & 6) == 0) {
                if (uu5Var.d(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i2 | i23;
            } else {
                i22 = i2;
            }
            if ((i15 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (uu5Var.Y(i15 & 1, z)) {
                sr9VarJ = pr9.q;
                if (i24 != 0) {
                    sr9Var2 = sr9VarJ;
                }
                if (i5 != 0) {
                    jw6Var2 = null;
                }
                if (i7 != 0) {
                    str4 = null;
                }
                if (i9 != 0) {
                    et5Var3 = null;
                }
                if (i11 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i13 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i17 != 0) {
                    bool3 = null;
                } else {
                    bool3 = bool;
                }
                if (i19 != 0) {
                    et5Var6 = null;
                } else {
                    et5Var6 = et5Var2;
                }
                if (i21 != 0) {
                    f3 = 16.0f;
                } else {
                    f3 = f;
                }
                if (bool3 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                bool4 = Boolean.TRUE;
                if (e77.i(bool3, bool4)) {
                    f4 = 0.0f;
                } else {
                    f4 = -90.0f;
                }
                String str11110 = str7;
                jw6 jw6Var1115 = jw6Var2;
                zz zzVarB1112 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                sr9VarF = ttf.f(sr9Var2, 1.0f);
                if (z2) {
                }
                if (et5Var7 == null) {
                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                }
                if (z3) {
                    f5 = 0.0f;
                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                } else {
                    f5 = 0.0f;
                }
                sr9 sr9VarK1112 = sr9VarF.K(sr9VarJ);
                if (z3) {
                    f6 = f5;
                } else {
                    f6 = 12.0f;
                }
                sr9 sr9VarG1111 = leg.G0(sr9VarK1112, f3, f6);
                xhd xhdVarA1112 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                int iHashCode1112 = Long.hashCode(uu5Var.U);
                scb scbVarM1112 = uu5Var.m();
                sr9 sr9VarF1111 = v7h.f0(uu5Var, sr9VarG1111);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA1112);
                tl8.P(akd.x, uu5Var, scbVarM1112);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1112));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1111);
                if (num3 != null) {
                    str8 = str + " (" + num3 + ")";
                } else {
                    str8 = str;
                }
                boolean z1115 = z3;
                c(str8, str11110, jw6Var1115, z1115, e77.i(bool3, bool4), zzVarB1112, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                if (!z2) {
                    if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                } else if (et5Var3 != null) {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                num2 = num3;
                bool2 = bool3;
                str6 = str4;
                et5Var4 = et5Var6;
                f2 = f3;
                str5 = str11110;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var1115;
            } else {
                uu5Var.b0();
                str5 = str3;
                et5Var4 = et5Var2;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var2;
                str6 = str4;
                num2 = num;
                bool2 = bool;
                f2 = f;
            }
            et5Var5 = et5Var3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: v0e
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 48;
        sr9Var2 = sr9Var;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i & 384) == 0) {
                jw6Var2 = jw6Var;
                if (uu5Var.g(jw6Var2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i & 3072) == 0) {
                    str4 = str2;
                    if (uu5Var.g(str4)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i & 24576) == 0) {
                        et5Var3 = et5Var;
                        if (uu5Var.i(et5Var3)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 32;
                    if (i11 != 0) {
                        i4 |= 196608;
                    } else if ((i & 196608) == 0) {
                        if (uu5Var.g(num)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i4 |= i12;
                    }
                    i13 = i3 & 64;
                    if (i13 != 0) {
                        i4 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (uu5Var.g(str3)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i4 |= i14;
                    }
                    i15 = i4 | 12582912;
                    i16 = i4;
                    i17 = i3 & 256;
                    if (i17 != 0) {
                        if ((i & 100663296) == 0) {
                            if (uu5Var.g(bool)) {
                                i18 = 67108864;
                            } else {
                                i18 = 33554432;
                            }
                            i15 |= i18;
                        }
                        i19 = i3 & 512;
                        if (i19 != 0) {
                            if ((i & 805306368) == 0) {
                                if (uu5Var.i(et5Var2)) {
                                    i20 = 536870912;
                                } else {
                                    i20 = 268435456;
                                }
                                i15 |= i20;
                            }
                            i21 = i3 & 1024;
                            if (i21 != 0) {
                                i22 = 6;
                            } else if ((i2 & 6) == 0) {
                                if (uu5Var.d(f)) {
                                    i23 = 4;
                                } else {
                                    i23 = 2;
                                }
                                i22 = i2 | i23;
                            } else {
                                i22 = i2;
                            }
                            if ((i15 & 306783379) == 306783378) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (uu5Var.Y(i15 & 1, z)) {
                                sr9VarJ = pr9.q;
                                if (i24 != 0) {
                                    sr9Var2 = sr9VarJ;
                                }
                                if (i5 != 0) {
                                    jw6Var2 = null;
                                }
                                if (i7 != 0) {
                                    str4 = null;
                                }
                                if (i9 != 0) {
                                    et5Var3 = null;
                                }
                                if (i11 != 0) {
                                    num3 = null;
                                } else {
                                    num3 = num;
                                }
                                if (i13 != 0) {
                                    str7 = null;
                                } else {
                                    str7 = str3;
                                }
                                if (i17 != 0) {
                                    bool3 = null;
                                } else {
                                    bool3 = bool;
                                }
                                if (i19 != 0) {
                                    et5Var6 = null;
                                } else {
                                    et5Var6 = et5Var2;
                                }
                                if (i21 != 0) {
                                    f3 = 16.0f;
                                } else {
                                    f3 = f;
                                }
                                if (bool3 != null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                bool4 = Boolean.TRUE;
                                if (e77.i(bool3, bool4)) {
                                    f4 = 0.0f;
                                } else {
                                    f4 = -90.0f;
                                }
                                String str11111 = str7;
                                jw6 jw6Var1116 = jw6Var2;
                                zz zzVarB1113 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                                sr9VarF = ttf.f(sr9Var2, 1.0f);
                                if (z2) {
                                }
                                if (et5Var7 == null) {
                                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                                }
                                if (z3) {
                                    f5 = 0.0f;
                                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                                } else {
                                    f5 = 0.0f;
                                }
                                sr9 sr9VarK1113 = sr9VarF.K(sr9VarJ);
                                if (z3) {
                                    f6 = f5;
                                } else {
                                    f6 = 12.0f;
                                }
                                sr9 sr9VarG1112 = leg.G0(sr9VarK1113, f3, f6);
                                xhd xhdVarA1113 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                                int iHashCode1113 = Long.hashCode(uu5Var.U);
                                scb scbVarM1113 = uu5Var.m();
                                sr9 sr9VarF1112 = v7h.f0(uu5Var, sr9VarG1112);
                                u03.d.getClass();
                                uu5Var.m0();
                                if (uu5Var.T) {
                                    uu5Var.l(ci7.l0);
                                } else {
                                    uu5Var.w0();
                                }
                                tl8.P(akd.y, uu5Var, xhdVarA1113);
                                tl8.P(akd.x, uu5Var, scbVarM1113);
                                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1113));
                                tl8.K(uu5Var);
                                tl8.P(akd.w, uu5Var, sr9VarF1112);
                                if (num3 != null) {
                                    str8 = str + " (" + num3 + ")";
                                } else {
                                    str8 = str;
                                }
                                boolean z1116 = z3;
                                c(str8, str11111, jw6Var1116, z1116, e77.i(bool3, bool4), zzVarB1113, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                                if (!z2) {
                                    if (et5Var3 != null) {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    } else {
                                        uu5Var.i0(-683253503);
                                        uu5Var.r(false);
                                    }
                                } else if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                                uu5Var.r(true);
                                num2 = num3;
                                bool2 = bool3;
                                str6 = str4;
                                et5Var4 = et5Var6;
                                f2 = f3;
                                str5 = str11111;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var1116;
                            } else {
                                uu5Var.b0();
                                str5 = str3;
                                et5Var4 = et5Var2;
                                sr9Var3 = sr9Var2;
                                jw6Var3 = jw6Var2;
                                str6 = str4;
                                num2 = num;
                                bool2 = bool;
                                f2 = f;
                            }
                            et5Var5 = et5Var3;
                            f0dVarW = uu5Var.w();
                            if (f0dVarW != null) {
                                f0dVarW.d = new ut5() { // from class: v0e
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iK = nal.K(i | 1);
                                        int iK2 = nal.K(i2);
                                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                        return woi.a;
                                    }
                                };
                            }
                        }
                        i15 |= 805306368;
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str11112 = str7;
                            jw6 jw6Var1117 = jw6Var2;
                            zz zzVarB1114 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK1114 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG1113 = leg.G0(sr9VarK1114, f3, f6);
                            xhd xhdVarA1114 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode1114 = Long.hashCode(uu5Var.U);
                            scb scbVarM1114 = uu5Var.m();
                            sr9 sr9VarF1113 = v7h.f0(uu5Var, sr9VarG1113);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA1114);
                            tl8.P(akd.x, uu5Var, scbVarM1114);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1114));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF1113);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z1117 = z3;
                            c(str8, str11112, jw6Var1117, z1117, e77.i(bool3, bool4), zzVarB1114, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str11112;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var1117;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 = i16 | 113246208;
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str11113 = str7;
                            jw6 jw6Var1118 = jw6Var2;
                            zz zzVarB1115 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK1115 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG1114 = leg.G0(sr9VarK1115, f3, f6);
                            xhd xhdVarA1115 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode1115 = Long.hashCode(uu5Var.U);
                            scb scbVarM1115 = uu5Var.m();
                            sr9 sr9VarF1114 = v7h.f0(uu5Var, sr9VarG1114);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA1115);
                            tl8.P(akd.x, uu5Var, scbVarM1115);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1115));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF1114);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z1118 = z3;
                            c(str8, str11113, jw6Var1118, z1118, e77.i(bool3, bool4), zzVarB1115, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str11113;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var1118;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str11114 = str7;
                        jw6 jw6Var1119 = jw6Var2;
                        zz zzVarB1116 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK1116 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG1115 = leg.G0(sr9VarK1116, f3, f6);
                        xhd xhdVarA1116 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode1116 = Long.hashCode(uu5Var.U);
                        scb scbVarM1116 = uu5Var.m();
                        sr9 sr9VarF1115 = v7h.f0(uu5Var, sr9VarG1115);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA1116);
                        tl8.P(akd.x, uu5Var, scbVarM1116);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1116));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF1115);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z1119 = z3;
                        c(str8, str11114, jw6Var1119, z1119, e77.i(bool3, bool4), zzVarB1116, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str11114;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var1119;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 24576;
                et5Var3 = et5Var;
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (uu5Var.g(num)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (uu5Var.g(str3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i4 | 12582912;
                i16 = i4;
                i17 = i3 & 256;
                if (i17 != 0) {
                    if ((i & 100663296) == 0) {
                        if (uu5Var.g(bool)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str11115 = str7;
                            jw6 jw6Var11110 = jw6Var2;
                            zz zzVarB1117 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK1117 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG1116 = leg.G0(sr9VarK1117, f3, f6);
                            xhd xhdVarA1117 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode1117 = Long.hashCode(uu5Var.U);
                            scb scbVarM1117 = uu5Var.m();
                            sr9 sr9VarF1116 = v7h.f0(uu5Var, sr9VarG1116);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA1117);
                            tl8.P(akd.x, uu5Var, scbVarM1117);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1117));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF1116);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z11110 = z3;
                            c(str8, str11115, jw6Var11110, z11110, e77.i(bool3, bool4), zzVarB1117, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str11115;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var11110;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str11116 = str7;
                        jw6 jw6Var11111 = jw6Var2;
                        zz zzVarB1118 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK1118 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG1117 = leg.G0(sr9VarK1118, f3, f6);
                        xhd xhdVarA1118 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode1118 = Long.hashCode(uu5Var.U);
                        scb scbVarM1118 = uu5Var.m();
                        sr9 sr9VarF1117 = v7h.f0(uu5Var, sr9VarG1117);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA1118);
                        tl8.P(akd.x, uu5Var, scbVarM1118);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1118));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF1117);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z11111 = z3;
                        c(str8, str11116, jw6Var11111, z11111, e77.i(bool3, bool4), zzVarB1118, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str11116;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var11111;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 = i16 | 113246208;
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str11117 = str7;
                        jw6 jw6Var11112 = jw6Var2;
                        zz zzVarB1119 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK1119 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG1118 = leg.G0(sr9VarK1119, f3, f6);
                        xhd xhdVarA1119 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode1119 = Long.hashCode(uu5Var.U);
                        scb scbVarM1119 = uu5Var.m();
                        sr9 sr9VarF1118 = v7h.f0(uu5Var, sr9VarG1118);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA1119);
                        tl8.P(akd.x, uu5Var, scbVarM1119);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1119));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF1118);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z11112 = z3;
                        c(str8, str11117, jw6Var11112, z11112, e77.i(bool3, bool4), zzVarB1119, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str11117;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var11112;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str11118 = str7;
                    jw6 jw6Var11113 = jw6Var2;
                    zz zzVarB11110 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK11110 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG1119 = leg.G0(sr9VarK11110, f3, f6);
                    xhd xhdVarA11110 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode11110 = Long.hashCode(uu5Var.U);
                    scb scbVarM11110 = uu5Var.m();
                    sr9 sr9VarF1119 = v7h.f0(uu5Var, sr9VarG1119);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA11110);
                    tl8.P(akd.x, uu5Var, scbVarM11110);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11110));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF1119);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z11113 = z3;
                    c(str8, str11118, jw6Var11113, z11113, e77.i(bool3, bool4), zzVarB11110, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str11118;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var11113;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            str4 = str2;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i & 24576) == 0) {
                    et5Var3 = et5Var;
                    if (uu5Var.i(et5Var3)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (uu5Var.g(num)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (uu5Var.g(str3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i4 | 12582912;
                i16 = i4;
                i17 = i3 & 256;
                if (i17 != 0) {
                    if ((i & 100663296) == 0) {
                        if (uu5Var.g(bool)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str11119 = str7;
                            jw6 jw6Var11114 = jw6Var2;
                            zz zzVarB11111 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK11111 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG11110 = leg.G0(sr9VarK11111, f3, f6);
                            xhd xhdVarA11111 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode11111 = Long.hashCode(uu5Var.U);
                            scb scbVarM11111 = uu5Var.m();
                            sr9 sr9VarF11110 = v7h.f0(uu5Var, sr9VarG11110);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA11111);
                            tl8.P(akd.x, uu5Var, scbVarM11111);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11111));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF11110);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z11114 = z3;
                            c(str8, str11119, jw6Var11114, z11114, e77.i(bool3, bool4), zzVarB11111, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str11119;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var11114;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str111110 = str7;
                        jw6 jw6Var11115 = jw6Var2;
                        zz zzVarB11112 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK11112 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG11111 = leg.G0(sr9VarK11112, f3, f6);
                        xhd xhdVarA11112 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode11112 = Long.hashCode(uu5Var.U);
                        scb scbVarM11112 = uu5Var.m();
                        sr9 sr9VarF11111 = v7h.f0(uu5Var, sr9VarG11111);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA11112);
                        tl8.P(akd.x, uu5Var, scbVarM11112);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11112));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11111);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z11115 = z3;
                        c(str8, str111110, jw6Var11115, z11115, e77.i(bool3, bool4), zzVarB11112, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str111110;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var11115;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 = i16 | 113246208;
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str111111 = str7;
                        jw6 jw6Var11116 = jw6Var2;
                        zz zzVarB11113 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK11113 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG11112 = leg.G0(sr9VarK11113, f3, f6);
                        xhd xhdVarA11113 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode11113 = Long.hashCode(uu5Var.U);
                        scb scbVarM11113 = uu5Var.m();
                        sr9 sr9VarF11112 = v7h.f0(uu5Var, sr9VarG11112);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA11113);
                        tl8.P(akd.x, uu5Var, scbVarM11113);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11113));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11112);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z11116 = z3;
                        c(str8, str111111, jw6Var11116, z11116, e77.i(bool3, bool4), zzVarB11113, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str111111;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var11116;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str111112 = str7;
                    jw6 jw6Var11117 = jw6Var2;
                    zz zzVarB11114 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK11114 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG11113 = leg.G0(sr9VarK11114, f3, f6);
                    xhd xhdVarA11114 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode11114 = Long.hashCode(uu5Var.U);
                    scb scbVarM11114 = uu5Var.m();
                    sr9 sr9VarF11113 = v7h.f0(uu5Var, sr9VarG11113);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA11114);
                    tl8.P(akd.x, uu5Var, scbVarM11114);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11114));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF11113);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z11117 = z3;
                    c(str8, str111112, jw6Var11117, z11117, e77.i(bool3, bool4), zzVarB11114, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str111112;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var11117;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            et5Var3 = et5Var;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (uu5Var.g(num)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (uu5Var.g(str3)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            i15 = i4 | 12582912;
            i16 = i4;
            i17 = i3 & 256;
            if (i17 != 0) {
                if ((i & 100663296) == 0) {
                    if (uu5Var.g(bool)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i15 |= i18;
                }
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str111113 = str7;
                        jw6 jw6Var11118 = jw6Var2;
                        zz zzVarB11115 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK11115 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG11114 = leg.G0(sr9VarK11115, f3, f6);
                        xhd xhdVarA11115 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode11115 = Long.hashCode(uu5Var.U);
                        scb scbVarM11115 = uu5Var.m();
                        sr9 sr9VarF11114 = v7h.f0(uu5Var, sr9VarG11114);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA11115);
                        tl8.P(akd.x, uu5Var, scbVarM11115);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11115));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11114);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z11118 = z3;
                        c(str8, str111113, jw6Var11118, z11118, e77.i(bool3, bool4), zzVarB11115, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str111113;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var11118;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str111114 = str7;
                    jw6 jw6Var11119 = jw6Var2;
                    zz zzVarB11116 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK11116 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG11115 = leg.G0(sr9VarK11116, f3, f6);
                    xhd xhdVarA11116 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode11116 = Long.hashCode(uu5Var.U);
                    scb scbVarM11116 = uu5Var.m();
                    sr9 sr9VarF11115 = v7h.f0(uu5Var, sr9VarG11115);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA11116);
                    tl8.P(akd.x, uu5Var, scbVarM11116);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11116));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF11115);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z11119 = z3;
                    c(str8, str111114, jw6Var11119, z11119, e77.i(bool3, bool4), zzVarB11116, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str111114;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var11119;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 = i16 | 113246208;
            i19 = i3 & 512;
            if (i19 != 0) {
                if ((i & 805306368) == 0) {
                    if (uu5Var.i(et5Var2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i15 |= i20;
                }
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str111115 = str7;
                    jw6 jw6Var111110 = jw6Var2;
                    zz zzVarB11117 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK11117 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG11116 = leg.G0(sr9VarK11117, f3, f6);
                    xhd xhdVarA11117 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode11117 = Long.hashCode(uu5Var.U);
                    scb scbVarM11117 = uu5Var.m();
                    sr9 sr9VarF11116 = v7h.f0(uu5Var, sr9VarG11116);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA11117);
                    tl8.P(akd.x, uu5Var, scbVarM11117);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11117));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF11116);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z111110 = z3;
                    c(str8, str111115, jw6Var111110, z111110, e77.i(bool3, bool4), zzVarB11117, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str111115;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var111110;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 |= 805306368;
            i21 = i3 & 1024;
            if (i21 != 0) {
                i22 = 6;
            } else if ((i2 & 6) == 0) {
                if (uu5Var.d(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i2 | i23;
            } else {
                i22 = i2;
            }
            if ((i15 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (uu5Var.Y(i15 & 1, z)) {
                sr9VarJ = pr9.q;
                if (i24 != 0) {
                    sr9Var2 = sr9VarJ;
                }
                if (i5 != 0) {
                    jw6Var2 = null;
                }
                if (i7 != 0) {
                    str4 = null;
                }
                if (i9 != 0) {
                    et5Var3 = null;
                }
                if (i11 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i13 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i17 != 0) {
                    bool3 = null;
                } else {
                    bool3 = bool;
                }
                if (i19 != 0) {
                    et5Var6 = null;
                } else {
                    et5Var6 = et5Var2;
                }
                if (i21 != 0) {
                    f3 = 16.0f;
                } else {
                    f3 = f;
                }
                if (bool3 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                bool4 = Boolean.TRUE;
                if (e77.i(bool3, bool4)) {
                    f4 = 0.0f;
                } else {
                    f4 = -90.0f;
                }
                String str111116 = str7;
                jw6 jw6Var111111 = jw6Var2;
                zz zzVarB11118 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                sr9VarF = ttf.f(sr9Var2, 1.0f);
                if (z2) {
                }
                if (et5Var7 == null) {
                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                }
                if (z3) {
                    f5 = 0.0f;
                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                } else {
                    f5 = 0.0f;
                }
                sr9 sr9VarK11118 = sr9VarF.K(sr9VarJ);
                if (z3) {
                    f6 = f5;
                } else {
                    f6 = 12.0f;
                }
                sr9 sr9VarG11117 = leg.G0(sr9VarK11118, f3, f6);
                xhd xhdVarA11118 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                int iHashCode11118 = Long.hashCode(uu5Var.U);
                scb scbVarM11118 = uu5Var.m();
                sr9 sr9VarF11117 = v7h.f0(uu5Var, sr9VarG11117);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA11118);
                tl8.P(akd.x, uu5Var, scbVarM11118);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11118));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF11117);
                if (num3 != null) {
                    str8 = str + " (" + num3 + ")";
                } else {
                    str8 = str;
                }
                boolean z111111 = z3;
                c(str8, str111116, jw6Var111111, z111111, e77.i(bool3, bool4), zzVarB11118, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                if (!z2) {
                    if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                } else if (et5Var3 != null) {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                num2 = num3;
                bool2 = bool3;
                str6 = str4;
                et5Var4 = et5Var6;
                f2 = f3;
                str5 = str111116;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var111111;
            } else {
                uu5Var.b0();
                str5 = str3;
                et5Var4 = et5Var2;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var2;
                str6 = str4;
                num2 = num;
                bool2 = bool;
                f2 = f;
            }
            et5Var5 = et5Var3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: v0e
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        jw6Var2 = jw6Var;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i & 3072) == 0) {
                str4 = str2;
                if (uu5Var.g(str4)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i & 24576) == 0) {
                    et5Var3 = et5Var;
                    if (uu5Var.i(et5Var3)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 32;
                if (i11 != 0) {
                    i4 |= 196608;
                } else if ((i & 196608) == 0) {
                    if (uu5Var.g(num)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i4 |= i12;
                }
                i13 = i3 & 64;
                if (i13 != 0) {
                    i4 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (uu5Var.g(str3)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i4 |= i14;
                }
                i15 = i4 | 12582912;
                i16 = i4;
                i17 = i3 & 256;
                if (i17 != 0) {
                    if ((i & 100663296) == 0) {
                        if (uu5Var.g(bool)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i15 |= i18;
                    }
                    i19 = i3 & 512;
                    if (i19 != 0) {
                        if ((i & 805306368) == 0) {
                            if (uu5Var.i(et5Var2)) {
                                i20 = 536870912;
                            } else {
                                i20 = 268435456;
                            }
                            i15 |= i20;
                        }
                        i21 = i3 & 1024;
                        if (i21 != 0) {
                            i22 = 6;
                        } else if ((i2 & 6) == 0) {
                            if (uu5Var.d(f)) {
                                i23 = 4;
                            } else {
                                i23 = 2;
                            }
                            i22 = i2 | i23;
                        } else {
                            i22 = i2;
                        }
                        if ((i15 & 306783379) == 306783378) {
                            z = true;
                        } else {
                            z = true;
                        }
                        if (uu5Var.Y(i15 & 1, z)) {
                            sr9VarJ = pr9.q;
                            if (i24 != 0) {
                                sr9Var2 = sr9VarJ;
                            }
                            if (i5 != 0) {
                                jw6Var2 = null;
                            }
                            if (i7 != 0) {
                                str4 = null;
                            }
                            if (i9 != 0) {
                                et5Var3 = null;
                            }
                            if (i11 != 0) {
                                num3 = null;
                            } else {
                                num3 = num;
                            }
                            if (i13 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i17 != 0) {
                                bool3 = null;
                            } else {
                                bool3 = bool;
                            }
                            if (i19 != 0) {
                                et5Var6 = null;
                            } else {
                                et5Var6 = et5Var2;
                            }
                            if (i21 != 0) {
                                f3 = 16.0f;
                            } else {
                                f3 = f;
                            }
                            if (bool3 != null) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            bool4 = Boolean.TRUE;
                            if (e77.i(bool3, bool4)) {
                                f4 = 0.0f;
                            } else {
                                f4 = -90.0f;
                            }
                            String str111117 = str7;
                            jw6 jw6Var111112 = jw6Var2;
                            zz zzVarB11119 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                            sr9VarF = ttf.f(sr9Var2, 1.0f);
                            if (z2) {
                            }
                            if (et5Var7 == null) {
                                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                            }
                            if (z3) {
                                f5 = 0.0f;
                                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                            } else {
                                f5 = 0.0f;
                            }
                            sr9 sr9VarK11119 = sr9VarF.K(sr9VarJ);
                            if (z3) {
                                f6 = f5;
                            } else {
                                f6 = 12.0f;
                            }
                            sr9 sr9VarG11118 = leg.G0(sr9VarK11119, f3, f6);
                            xhd xhdVarA11119 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                            int iHashCode11119 = Long.hashCode(uu5Var.U);
                            scb scbVarM11119 = uu5Var.m();
                            sr9 sr9VarF11118 = v7h.f0(uu5Var, sr9VarG11118);
                            u03.d.getClass();
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(ci7.l0);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(akd.y, uu5Var, xhdVarA11119);
                            tl8.P(akd.x, uu5Var, scbVarM11119);
                            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode11119));
                            tl8.K(uu5Var);
                            tl8.P(akd.w, uu5Var, sr9VarF11118);
                            if (num3 != null) {
                                str8 = str + " (" + num3 + ")";
                            } else {
                                str8 = str;
                            }
                            boolean z111112 = z3;
                            c(str8, str111117, jw6Var111112, z111112, e77.i(bool3, bool4), zzVarB11119, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                            if (!z2) {
                                if (et5Var3 != null) {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-683253503);
                                    uu5Var.r(false);
                                }
                            } else if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                            uu5Var.r(true);
                            num2 = num3;
                            bool2 = bool3;
                            str6 = str4;
                            et5Var4 = et5Var6;
                            f2 = f3;
                            str5 = str111117;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var111112;
                        } else {
                            uu5Var.b0();
                            str5 = str3;
                            et5Var4 = et5Var2;
                            sr9Var3 = sr9Var2;
                            jw6Var3 = jw6Var2;
                            str6 = str4;
                            num2 = num;
                            bool2 = bool;
                            f2 = f;
                        }
                        et5Var5 = et5Var3;
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: v0e
                                @Override // defpackage.ut5
                                public final Object p(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i | 1);
                                    int iK2 = nal.K(i2);
                                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i15 |= 805306368;
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str111118 = str7;
                        jw6 jw6Var111113 = jw6Var2;
                        zz zzVarB111110 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK111110 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG11119 = leg.G0(sr9VarK111110, f3, f6);
                        xhd xhdVarA111110 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode111110 = Long.hashCode(uu5Var.U);
                        scb scbVarM111110 = uu5Var.m();
                        sr9 sr9VarF11119 = v7h.f0(uu5Var, sr9VarG11119);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA111110);
                        tl8.P(akd.x, uu5Var, scbVarM111110);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111110));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF11119);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z111113 = z3;
                        c(str8, str111118, jw6Var111113, z111113, e77.i(bool3, bool4), zzVarB111110, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str111118;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var111113;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 = i16 | 113246208;
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str111119 = str7;
                        jw6 jw6Var111114 = jw6Var2;
                        zz zzVarB111111 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK111111 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG111110 = leg.G0(sr9VarK111111, f3, f6);
                        xhd xhdVarA111111 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode111111 = Long.hashCode(uu5Var.U);
                        scb scbVarM111111 = uu5Var.m();
                        sr9 sr9VarF111110 = v7h.f0(uu5Var, sr9VarG111110);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA111111);
                        tl8.P(akd.x, uu5Var, scbVarM111111);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111111));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF111110);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z111114 = z3;
                        c(str8, str111119, jw6Var111114, z111114, e77.i(bool3, bool4), zzVarB111111, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str111119;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var111114;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1111110 = str7;
                    jw6 jw6Var111115 = jw6Var2;
                    zz zzVarB111112 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK111112 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG111111 = leg.G0(sr9VarK111112, f3, f6);
                    xhd xhdVarA111112 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode111112 = Long.hashCode(uu5Var.U);
                    scb scbVarM111112 = uu5Var.m();
                    sr9 sr9VarF111111 = v7h.f0(uu5Var, sr9VarG111111);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA111112);
                    tl8.P(akd.x, uu5Var, scbVarM111112);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111112));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111111);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z111115 = z3;
                    c(str8, str1111110, jw6Var111115, z111115, e77.i(bool3, bool4), zzVarB111112, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1111110;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var111115;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            et5Var3 = et5Var;
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (uu5Var.g(num)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (uu5Var.g(str3)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            i15 = i4 | 12582912;
            i16 = i4;
            i17 = i3 & 256;
            if (i17 != 0) {
                if ((i & 100663296) == 0) {
                    if (uu5Var.g(bool)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i15 |= i18;
                }
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str1111111 = str7;
                        jw6 jw6Var111116 = jw6Var2;
                        zz zzVarB111113 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK111113 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG111112 = leg.G0(sr9VarK111113, f3, f6);
                        xhd xhdVarA111113 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode111113 = Long.hashCode(uu5Var.U);
                        scb scbVarM111113 = uu5Var.m();
                        sr9 sr9VarF111112 = v7h.f0(uu5Var, sr9VarG111112);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA111113);
                        tl8.P(akd.x, uu5Var, scbVarM111113);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111113));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF111112);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z111116 = z3;
                        c(str8, str1111111, jw6Var111116, z111116, e77.i(bool3, bool4), zzVarB111113, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str1111111;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var111116;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1111112 = str7;
                    jw6 jw6Var111117 = jw6Var2;
                    zz zzVarB111114 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK111114 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG111113 = leg.G0(sr9VarK111114, f3, f6);
                    xhd xhdVarA111114 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode111114 = Long.hashCode(uu5Var.U);
                    scb scbVarM111114 = uu5Var.m();
                    sr9 sr9VarF111113 = v7h.f0(uu5Var, sr9VarG111113);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA111114);
                    tl8.P(akd.x, uu5Var, scbVarM111114);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111114));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111113);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z111117 = z3;
                    c(str8, str1111112, jw6Var111117, z111117, e77.i(bool3, bool4), zzVarB111114, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1111112;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var111117;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 = i16 | 113246208;
            i19 = i3 & 512;
            if (i19 != 0) {
                if ((i & 805306368) == 0) {
                    if (uu5Var.i(et5Var2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i15 |= i20;
                }
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1111113 = str7;
                    jw6 jw6Var111118 = jw6Var2;
                    zz zzVarB111115 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK111115 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG111114 = leg.G0(sr9VarK111115, f3, f6);
                    xhd xhdVarA111115 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode111115 = Long.hashCode(uu5Var.U);
                    scb scbVarM111115 = uu5Var.m();
                    sr9 sr9VarF111114 = v7h.f0(uu5Var, sr9VarG111114);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA111115);
                    tl8.P(akd.x, uu5Var, scbVarM111115);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111115));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111114);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z111118 = z3;
                    c(str8, str1111113, jw6Var111118, z111118, e77.i(bool3, bool4), zzVarB111115, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1111113;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var111118;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 |= 805306368;
            i21 = i3 & 1024;
            if (i21 != 0) {
                i22 = 6;
            } else if ((i2 & 6) == 0) {
                if (uu5Var.d(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i2 | i23;
            } else {
                i22 = i2;
            }
            if ((i15 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (uu5Var.Y(i15 & 1, z)) {
                sr9VarJ = pr9.q;
                if (i24 != 0) {
                    sr9Var2 = sr9VarJ;
                }
                if (i5 != 0) {
                    jw6Var2 = null;
                }
                if (i7 != 0) {
                    str4 = null;
                }
                if (i9 != 0) {
                    et5Var3 = null;
                }
                if (i11 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i13 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i17 != 0) {
                    bool3 = null;
                } else {
                    bool3 = bool;
                }
                if (i19 != 0) {
                    et5Var6 = null;
                } else {
                    et5Var6 = et5Var2;
                }
                if (i21 != 0) {
                    f3 = 16.0f;
                } else {
                    f3 = f;
                }
                if (bool3 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                bool4 = Boolean.TRUE;
                if (e77.i(bool3, bool4)) {
                    f4 = 0.0f;
                } else {
                    f4 = -90.0f;
                }
                String str1111114 = str7;
                jw6 jw6Var111119 = jw6Var2;
                zz zzVarB111116 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                sr9VarF = ttf.f(sr9Var2, 1.0f);
                if (z2) {
                }
                if (et5Var7 == null) {
                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                }
                if (z3) {
                    f5 = 0.0f;
                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                } else {
                    f5 = 0.0f;
                }
                sr9 sr9VarK111116 = sr9VarF.K(sr9VarJ);
                if (z3) {
                    f6 = f5;
                } else {
                    f6 = 12.0f;
                }
                sr9 sr9VarG111115 = leg.G0(sr9VarK111116, f3, f6);
                xhd xhdVarA111116 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                int iHashCode111116 = Long.hashCode(uu5Var.U);
                scb scbVarM111116 = uu5Var.m();
                sr9 sr9VarF111115 = v7h.f0(uu5Var, sr9VarG111115);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA111116);
                tl8.P(akd.x, uu5Var, scbVarM111116);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111116));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF111115);
                if (num3 != null) {
                    str8 = str + " (" + num3 + ")";
                } else {
                    str8 = str;
                }
                boolean z111119 = z3;
                c(str8, str1111114, jw6Var111119, z111119, e77.i(bool3, bool4), zzVarB111116, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                if (!z2) {
                    if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                } else if (et5Var3 != null) {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                num2 = num3;
                bool2 = bool3;
                str6 = str4;
                et5Var4 = et5Var6;
                f2 = f3;
                str5 = str1111114;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var111119;
            } else {
                uu5Var.b0();
                str5 = str3;
                et5Var4 = et5Var2;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var2;
                str6 = str4;
                num2 = num;
                bool2 = bool;
                f2 = f;
            }
            et5Var5 = et5Var3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: v0e
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 3072;
        str4 = str2;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i & 24576) == 0) {
                et5Var3 = et5Var;
                if (uu5Var.i(et5Var3)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            i11 = i3 & 32;
            if (i11 != 0) {
                i4 |= 196608;
            } else if ((i & 196608) == 0) {
                if (uu5Var.g(num)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i4 |= i12;
            }
            i13 = i3 & 64;
            if (i13 != 0) {
                i4 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (uu5Var.g(str3)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            i15 = i4 | 12582912;
            i16 = i4;
            i17 = i3 & 256;
            if (i17 != 0) {
                if ((i & 100663296) == 0) {
                    if (uu5Var.g(bool)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i15 |= i18;
                }
                i19 = i3 & 512;
                if (i19 != 0) {
                    if ((i & 805306368) == 0) {
                        if (uu5Var.i(et5Var2)) {
                            i20 = 536870912;
                        } else {
                            i20 = 268435456;
                        }
                        i15 |= i20;
                    }
                    i21 = i3 & 1024;
                    if (i21 != 0) {
                        i22 = 6;
                    } else if ((i2 & 6) == 0) {
                        if (uu5Var.d(f)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i2 | i23;
                    } else {
                        i22 = i2;
                    }
                    if ((i15 & 306783379) == 306783378) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (uu5Var.Y(i15 & 1, z)) {
                        sr9VarJ = pr9.q;
                        if (i24 != 0) {
                            sr9Var2 = sr9VarJ;
                        }
                        if (i5 != 0) {
                            jw6Var2 = null;
                        }
                        if (i7 != 0) {
                            str4 = null;
                        }
                        if (i9 != 0) {
                            et5Var3 = null;
                        }
                        if (i11 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i13 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i17 != 0) {
                            bool3 = null;
                        } else {
                            bool3 = bool;
                        }
                        if (i19 != 0) {
                            et5Var6 = null;
                        } else {
                            et5Var6 = et5Var2;
                        }
                        if (i21 != 0) {
                            f3 = 16.0f;
                        } else {
                            f3 = f;
                        }
                        if (bool3 != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        bool4 = Boolean.TRUE;
                        if (e77.i(bool3, bool4)) {
                            f4 = 0.0f;
                        } else {
                            f4 = -90.0f;
                        }
                        String str1111115 = str7;
                        jw6 jw6Var1111110 = jw6Var2;
                        zz zzVarB111117 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                        sr9VarF = ttf.f(sr9Var2, 1.0f);
                        if (z2) {
                        }
                        if (et5Var7 == null) {
                            sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                        }
                        if (z3) {
                            f5 = 0.0f;
                            sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                        } else {
                            f5 = 0.0f;
                        }
                        sr9 sr9VarK111117 = sr9VarF.K(sr9VarJ);
                        if (z3) {
                            f6 = f5;
                        } else {
                            f6 = 12.0f;
                        }
                        sr9 sr9VarG111116 = leg.G0(sr9VarK111117, f3, f6);
                        xhd xhdVarA111117 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                        int iHashCode111117 = Long.hashCode(uu5Var.U);
                        scb scbVarM111117 = uu5Var.m();
                        sr9 sr9VarF111116 = v7h.f0(uu5Var, sr9VarG111116);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA111117);
                        tl8.P(akd.x, uu5Var, scbVarM111117);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111117));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF111116);
                        if (num3 != null) {
                            str8 = str + " (" + num3 + ")";
                        } else {
                            str8 = str;
                        }
                        boolean z1111110 = z3;
                        c(str8, str1111115, jw6Var1111110, z1111110, e77.i(bool3, bool4), zzVarB111117, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                        if (!z2) {
                            if (et5Var3 != null) {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-683253503);
                                uu5Var.r(false);
                            }
                        } else if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        num2 = num3;
                        bool2 = bool3;
                        str6 = str4;
                        et5Var4 = et5Var6;
                        f2 = f3;
                        str5 = str1111115;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var1111110;
                    } else {
                        uu5Var.b0();
                        str5 = str3;
                        et5Var4 = et5Var2;
                        sr9Var3 = sr9Var2;
                        jw6Var3 = jw6Var2;
                        str6 = str4;
                        num2 = num;
                        bool2 = bool;
                        f2 = f;
                    }
                    et5Var5 = et5Var3;
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: v0e
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i | 1);
                                int iK2 = nal.K(i2);
                                x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i15 |= 805306368;
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1111116 = str7;
                    jw6 jw6Var1111111 = jw6Var2;
                    zz zzVarB111118 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK111118 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG111117 = leg.G0(sr9VarK111118, f3, f6);
                    xhd xhdVarA111118 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode111118 = Long.hashCode(uu5Var.U);
                    scb scbVarM111118 = uu5Var.m();
                    sr9 sr9VarF111117 = v7h.f0(uu5Var, sr9VarG111117);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA111118);
                    tl8.P(akd.x, uu5Var, scbVarM111118);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111118));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111117);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z1111111 = z3;
                    c(str8, str1111116, jw6Var1111111, z1111111, e77.i(bool3, bool4), zzVarB111118, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1111116;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var1111111;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 = i16 | 113246208;
            i19 = i3 & 512;
            if (i19 != 0) {
                if ((i & 805306368) == 0) {
                    if (uu5Var.i(et5Var2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i15 |= i20;
                }
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1111117 = str7;
                    jw6 jw6Var1111112 = jw6Var2;
                    zz zzVarB111119 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK111119 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG111118 = leg.G0(sr9VarK111119, f3, f6);
                    xhd xhdVarA111119 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode111119 = Long.hashCode(uu5Var.U);
                    scb scbVarM111119 = uu5Var.m();
                    sr9 sr9VarF111118 = v7h.f0(uu5Var, sr9VarG111118);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA111119);
                    tl8.P(akd.x, uu5Var, scbVarM111119);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode111119));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF111118);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z1111112 = z3;
                    c(str8, str1111117, jw6Var1111112, z1111112, e77.i(bool3, bool4), zzVarB111119, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1111117;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var1111112;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 |= 805306368;
            i21 = i3 & 1024;
            if (i21 != 0) {
                i22 = 6;
            } else if ((i2 & 6) == 0) {
                if (uu5Var.d(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i2 | i23;
            } else {
                i22 = i2;
            }
            if ((i15 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (uu5Var.Y(i15 & 1, z)) {
                sr9VarJ = pr9.q;
                if (i24 != 0) {
                    sr9Var2 = sr9VarJ;
                }
                if (i5 != 0) {
                    jw6Var2 = null;
                }
                if (i7 != 0) {
                    str4 = null;
                }
                if (i9 != 0) {
                    et5Var3 = null;
                }
                if (i11 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i13 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i17 != 0) {
                    bool3 = null;
                } else {
                    bool3 = bool;
                }
                if (i19 != 0) {
                    et5Var6 = null;
                } else {
                    et5Var6 = et5Var2;
                }
                if (i21 != 0) {
                    f3 = 16.0f;
                } else {
                    f3 = f;
                }
                if (bool3 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                bool4 = Boolean.TRUE;
                if (e77.i(bool3, bool4)) {
                    f4 = 0.0f;
                } else {
                    f4 = -90.0f;
                }
                String str1111118 = str7;
                jw6 jw6Var1111113 = jw6Var2;
                zz zzVarB1111110 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                sr9VarF = ttf.f(sr9Var2, 1.0f);
                if (z2) {
                }
                if (et5Var7 == null) {
                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                }
                if (z3) {
                    f5 = 0.0f;
                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                } else {
                    f5 = 0.0f;
                }
                sr9 sr9VarK1111110 = sr9VarF.K(sr9VarJ);
                if (z3) {
                    f6 = f5;
                } else {
                    f6 = 12.0f;
                }
                sr9 sr9VarG111119 = leg.G0(sr9VarK1111110, f3, f6);
                xhd xhdVarA1111110 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                int iHashCode1111110 = Long.hashCode(uu5Var.U);
                scb scbVarM1111110 = uu5Var.m();
                sr9 sr9VarF111119 = v7h.f0(uu5Var, sr9VarG111119);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA1111110);
                tl8.P(akd.x, uu5Var, scbVarM1111110);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111110));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF111119);
                if (num3 != null) {
                    str8 = str + " (" + num3 + ")";
                } else {
                    str8 = str;
                }
                boolean z1111113 = z3;
                c(str8, str1111118, jw6Var1111113, z1111113, e77.i(bool3, bool4), zzVarB1111110, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                if (!z2) {
                    if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                } else if (et5Var3 != null) {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                num2 = num3;
                bool2 = bool3;
                str6 = str4;
                et5Var4 = et5Var6;
                f2 = f3;
                str5 = str1111118;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var1111113;
            } else {
                uu5Var.b0();
                str5 = str3;
                et5Var4 = et5Var2;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var2;
                str6 = str4;
                num2 = num;
                bool2 = bool;
                f2 = f;
            }
            et5Var5 = et5Var3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: v0e
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 24576;
        et5Var3 = et5Var;
        i11 = i3 & 32;
        if (i11 != 0) {
            i4 |= 196608;
        } else if ((i & 196608) == 0) {
            if (uu5Var.g(num)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i4 |= i12;
        }
        i13 = i3 & 64;
        if (i13 != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (uu5Var.g(str3)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i4 |= i14;
        }
        i15 = i4 | 12582912;
        i16 = i4;
        i17 = i3 & 256;
        if (i17 != 0) {
            if ((i & 100663296) == 0) {
                if (uu5Var.g(bool)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i15 |= i18;
            }
            i19 = i3 & 512;
            if (i19 != 0) {
                if ((i & 805306368) == 0) {
                    if (uu5Var.i(et5Var2)) {
                        i20 = 536870912;
                    } else {
                        i20 = 268435456;
                    }
                    i15 |= i20;
                }
                i21 = i3 & 1024;
                if (i21 != 0) {
                    i22 = 6;
                } else if ((i2 & 6) == 0) {
                    if (uu5Var.d(f)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i2 | i23;
                } else {
                    i22 = i2;
                }
                if ((i15 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (uu5Var.Y(i15 & 1, z)) {
                    sr9VarJ = pr9.q;
                    if (i24 != 0) {
                        sr9Var2 = sr9VarJ;
                    }
                    if (i5 != 0) {
                        jw6Var2 = null;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    }
                    if (i9 != 0) {
                        et5Var3 = null;
                    }
                    if (i11 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i13 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        bool3 = null;
                    } else {
                        bool3 = bool;
                    }
                    if (i19 != 0) {
                        et5Var6 = null;
                    } else {
                        et5Var6 = et5Var2;
                    }
                    if (i21 != 0) {
                        f3 = 16.0f;
                    } else {
                        f3 = f;
                    }
                    if (bool3 != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    bool4 = Boolean.TRUE;
                    if (e77.i(bool3, bool4)) {
                        f4 = 0.0f;
                    } else {
                        f4 = -90.0f;
                    }
                    String str1111119 = str7;
                    jw6 jw6Var1111114 = jw6Var2;
                    zz zzVarB1111111 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                    sr9VarF = ttf.f(sr9Var2, 1.0f);
                    if (z2) {
                    }
                    if (et5Var7 == null) {
                        sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                    }
                    if (z3) {
                        f5 = 0.0f;
                        sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                    } else {
                        f5 = 0.0f;
                    }
                    sr9 sr9VarK1111111 = sr9VarF.K(sr9VarJ);
                    if (z3) {
                        f6 = f5;
                    } else {
                        f6 = 12.0f;
                    }
                    sr9 sr9VarG1111110 = leg.G0(sr9VarK1111111, f3, f6);
                    xhd xhdVarA1111111 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                    int iHashCode1111111 = Long.hashCode(uu5Var.U);
                    scb scbVarM1111111 = uu5Var.m();
                    sr9 sr9VarF1111110 = v7h.f0(uu5Var, sr9VarG1111110);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA1111111);
                    tl8.P(akd.x, uu5Var, scbVarM1111111);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111111));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF1111110);
                    if (num3 != null) {
                        str8 = str + " (" + num3 + ")";
                    } else {
                        str8 = str;
                    }
                    boolean z1111114 = z3;
                    c(str8, str1111119, jw6Var1111114, z1111114, e77.i(bool3, bool4), zzVarB1111111, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                    if (!z2) {
                        if (et5Var3 != null) {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-683253503);
                            uu5Var.r(false);
                        }
                    } else if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    num2 = num3;
                    bool2 = bool3;
                    str6 = str4;
                    et5Var4 = et5Var6;
                    f2 = f3;
                    str5 = str1111119;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var1111114;
                } else {
                    uu5Var.b0();
                    str5 = str3;
                    et5Var4 = et5Var2;
                    sr9Var3 = sr9Var2;
                    jw6Var3 = jw6Var2;
                    str6 = str4;
                    num2 = num;
                    bool2 = bool;
                    f2 = f;
                }
                et5Var5 = et5Var3;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: v0e
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i15 |= 805306368;
            i21 = i3 & 1024;
            if (i21 != 0) {
                i22 = 6;
            } else if ((i2 & 6) == 0) {
                if (uu5Var.d(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i2 | i23;
            } else {
                i22 = i2;
            }
            if ((i15 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (uu5Var.Y(i15 & 1, z)) {
                sr9VarJ = pr9.q;
                if (i24 != 0) {
                    sr9Var2 = sr9VarJ;
                }
                if (i5 != 0) {
                    jw6Var2 = null;
                }
                if (i7 != 0) {
                    str4 = null;
                }
                if (i9 != 0) {
                    et5Var3 = null;
                }
                if (i11 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i13 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i17 != 0) {
                    bool3 = null;
                } else {
                    bool3 = bool;
                }
                if (i19 != 0) {
                    et5Var6 = null;
                } else {
                    et5Var6 = et5Var2;
                }
                if (i21 != 0) {
                    f3 = 16.0f;
                } else {
                    f3 = f;
                }
                if (bool3 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                bool4 = Boolean.TRUE;
                if (e77.i(bool3, bool4)) {
                    f4 = 0.0f;
                } else {
                    f4 = -90.0f;
                }
                String str11111110 = str7;
                jw6 jw6Var1111115 = jw6Var2;
                zz zzVarB1111112 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                sr9VarF = ttf.f(sr9Var2, 1.0f);
                if (z2) {
                }
                if (et5Var7 == null) {
                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                }
                if (z3) {
                    f5 = 0.0f;
                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                } else {
                    f5 = 0.0f;
                }
                sr9 sr9VarK1111112 = sr9VarF.K(sr9VarJ);
                if (z3) {
                    f6 = f5;
                } else {
                    f6 = 12.0f;
                }
                sr9 sr9VarG1111111 = leg.G0(sr9VarK1111112, f3, f6);
                xhd xhdVarA1111112 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                int iHashCode1111112 = Long.hashCode(uu5Var.U);
                scb scbVarM1111112 = uu5Var.m();
                sr9 sr9VarF1111111 = v7h.f0(uu5Var, sr9VarG1111111);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA1111112);
                tl8.P(akd.x, uu5Var, scbVarM1111112);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111112));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1111111);
                if (num3 != null) {
                    str8 = str + " (" + num3 + ")";
                } else {
                    str8 = str;
                }
                boolean z1111115 = z3;
                c(str8, str11111110, jw6Var1111115, z1111115, e77.i(bool3, bool4), zzVarB1111112, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                if (!z2) {
                    if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                } else if (et5Var3 != null) {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                num2 = num3;
                bool2 = bool3;
                str6 = str4;
                et5Var4 = et5Var6;
                f2 = f3;
                str5 = str11111110;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var1111115;
            } else {
                uu5Var.b0();
                str5 = str3;
                et5Var4 = et5Var2;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var2;
                str6 = str4;
                num2 = num;
                bool2 = bool;
                f2 = f;
            }
            et5Var5 = et5Var3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: v0e
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i15 = i16 | 113246208;
        i19 = i3 & 512;
        if (i19 != 0) {
            if ((i & 805306368) == 0) {
                if (uu5Var.i(et5Var2)) {
                    i20 = 536870912;
                } else {
                    i20 = 268435456;
                }
                i15 |= i20;
            }
            i21 = i3 & 1024;
            if (i21 != 0) {
                i22 = 6;
            } else if ((i2 & 6) == 0) {
                if (uu5Var.d(f)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i2 | i23;
            } else {
                i22 = i2;
            }
            if ((i15 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (uu5Var.Y(i15 & 1, z)) {
                sr9VarJ = pr9.q;
                if (i24 != 0) {
                    sr9Var2 = sr9VarJ;
                }
                if (i5 != 0) {
                    jw6Var2 = null;
                }
                if (i7 != 0) {
                    str4 = null;
                }
                if (i9 != 0) {
                    et5Var3 = null;
                }
                if (i11 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i13 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i17 != 0) {
                    bool3 = null;
                } else {
                    bool3 = bool;
                }
                if (i19 != 0) {
                    et5Var6 = null;
                } else {
                    et5Var6 = et5Var2;
                }
                if (i21 != 0) {
                    f3 = 16.0f;
                } else {
                    f3 = f;
                }
                if (bool3 != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                bool4 = Boolean.TRUE;
                if (e77.i(bool3, bool4)) {
                    f4 = 0.0f;
                } else {
                    f4 = -90.0f;
                }
                String str11111111 = str7;
                jw6 jw6Var1111116 = jw6Var2;
                zz zzVarB1111113 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
                sr9VarF = ttf.f(sr9Var2, 1.0f);
                if (z2) {
                }
                if (et5Var7 == null) {
                    sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
                }
                if (z3) {
                    f5 = 0.0f;
                    sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
                } else {
                    f5 = 0.0f;
                }
                sr9 sr9VarK1111113 = sr9VarF.K(sr9VarJ);
                if (z3) {
                    f6 = f5;
                } else {
                    f6 = 12.0f;
                }
                sr9 sr9VarG1111112 = leg.G0(sr9VarK1111113, f3, f6);
                xhd xhdVarA1111113 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
                int iHashCode1111113 = Long.hashCode(uu5Var.U);
                scb scbVarM1111113 = uu5Var.m();
                sr9 sr9VarF1111112 = v7h.f0(uu5Var, sr9VarG1111112);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA1111113);
                tl8.P(akd.x, uu5Var, scbVarM1111113);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111113));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1111112);
                if (num3 != null) {
                    str8 = str + " (" + num3 + ")";
                } else {
                    str8 = str;
                }
                boolean z1111116 = z3;
                c(str8, str11111111, jw6Var1111116, z1111116, e77.i(bool3, bool4), zzVarB1111113, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
                if (!z2) {
                    if (et5Var3 != null) {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-683253503);
                        uu5Var.r(false);
                    }
                } else if (et5Var3 != null) {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                num2 = num3;
                bool2 = bool3;
                str6 = str4;
                et5Var4 = et5Var6;
                f2 = f3;
                str5 = str11111111;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var1111116;
            } else {
                uu5Var.b0();
                str5 = str3;
                et5Var4 = et5Var2;
                sr9Var3 = sr9Var2;
                jw6Var3 = jw6Var2;
                str6 = str4;
                num2 = num;
                bool2 = bool;
                f2 = f;
            }
            et5Var5 = et5Var3;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: v0e
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i15 |= 805306368;
        i21 = i3 & 1024;
        if (i21 != 0) {
            i22 = 6;
        } else if ((i2 & 6) == 0) {
            if (uu5Var.d(f)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i2 | i23;
        } else {
            i22 = i2;
        }
        if ((i15 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (uu5Var.Y(i15 & 1, z)) {
            sr9VarJ = pr9.q;
            if (i24 != 0) {
                sr9Var2 = sr9VarJ;
            }
            if (i5 != 0) {
                jw6Var2 = null;
            }
            if (i7 != 0) {
                str4 = null;
            }
            if (i9 != 0) {
                et5Var3 = null;
            }
            if (i11 != 0) {
                num3 = null;
            } else {
                num3 = num;
            }
            if (i13 != 0) {
                str7 = null;
            } else {
                str7 = str3;
            }
            if (i17 != 0) {
                bool3 = null;
            } else {
                bool3 = bool;
            }
            if (i19 != 0) {
                et5Var6 = null;
            } else {
                et5Var6 = et5Var2;
            }
            if (i21 != 0) {
                f3 = 16.0f;
            } else {
                f3 = f;
            }
            if (bool3 != null) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = false;
            } else {
                z3 = false;
            }
            bool4 = Boolean.TRUE;
            if (e77.i(bool3, bool4)) {
                f4 = 0.0f;
            } else {
                f4 = -90.0f;
            }
            String str11111112 = str7;
            jw6 jw6Var1111117 = jw6Var2;
            zz zzVarB1111114 = b00.b(f4, ayc.o0(200, 0, null, 6), "chevronRotation", null, uu5Var, 3072, 20);
            sr9VarF = ttf.f(sr9Var2, 1.0f);
            if (z2) {
            }
            if (et5Var7 == null) {
                sr9VarF = ayc.q(sr9VarF, false, null, new hgd(0), et5Var7, 11);
            }
            if (z3) {
                f5 = 0.0f;
                sr9VarJ = ttf.j(sr9VarJ, 48.0f, 0.0f, 2);
            } else {
                f5 = 0.0f;
            }
            sr9 sr9VarK1111114 = sr9VarF.K(sr9VarJ);
            if (z3) {
                f6 = f5;
            } else {
                f6 = 12.0f;
            }
            sr9 sr9VarG1111113 = leg.G0(sr9VarK1111114, f3, f6);
            xhd xhdVarA1111114 = uhd.a(jn4.g, xe8.E, uu5Var, 54);
            int iHashCode1111114 = Long.hashCode(uu5Var.U);
            scb scbVarM1111114 = uu5Var.m();
            sr9 sr9VarF1111113 = v7h.f0(uu5Var, sr9VarG1111113);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA1111114);
            tl8.P(akd.x, uu5Var, scbVarM1111114);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode1111114));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1111113);
            if (num3 != null) {
                str8 = str + " (" + num3 + ")";
            } else {
                str8 = str;
            }
            boolean z1111117 = z3;
            c(str8, str11111112, jw6Var1111117, z1111117, e77.i(bool3, bool4), zzVarB1111114, uu5Var, 6 | ((i15 >> 12) & 896) | ((i15 << 3) & 7168));
            if (!z2) {
                if (et5Var3 != null) {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-683253503);
                    uu5Var.r(false);
                }
            } else if (et5Var3 != null) {
                uu5Var.i0(-683253503);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-683253503);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            num2 = num3;
            bool2 = bool3;
            str6 = str4;
            et5Var4 = et5Var6;
            f2 = f3;
            str5 = str11111112;
            sr9Var3 = sr9Var2;
            jw6Var3 = jw6Var1111117;
        } else {
            uu5Var.b0();
            str5 = str3;
            et5Var4 = et5Var2;
            sr9Var3 = sr9Var2;
            jw6Var3 = jw6Var2;
            str6 = str4;
            num2 = num;
            bool2 = bool;
            f2 = f;
        }
        et5Var5 = et5Var3;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: v0e
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    x0e.b(str, sr9Var3, jw6Var3, str6, et5Var5, num2, str5, bool2, et5Var4, f2, (uu5) obj, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void c(String str, String str2, jw6 jw6Var, boolean z, boolean z2, zz zzVar, uu5 uu5Var, int i) {
        int i2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5 = z2;
        zz zzVar2 = zzVar;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1098423453);
        int i3 = i & 6;
        aid aidVar = aid.a;
        if (i3 == 0) {
            i2 = (uu5Var2.g(aidVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.g(jw6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var2.h(z5) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= uu5Var2.g(zzVar2) ? 1048576 : 524288;
        }
        int i4 = i2;
        if (uu5Var2.Y(i4 & 1, (i4 & 599187) != 599186)) {
            qg1 qg1Var = xe8.E;
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            pr9 pr9Var = pr9.q;
            sr9 sr9VarB = aidVar.b(1.0f, pr9Var, false);
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            if (jw6Var != null) {
                uu5Var2.i0(-365979979);
                if (((Boolean) uu5Var2.k(a)).booleanValue()) {
                    uu5Var2.i0(-1258726648);
                    j = ((hc2) uu5Var2.k(p6h.g)).i;
                } else {
                    uu5Var2.i0(-1258725143);
                    j = ((pl8) uu5Var2.k(sl8.a)).a.s;
                }
                uu5Var2.r(false);
                z3 = false;
                rs6.a(jw6Var, null, ttf.p(pr9Var, 20.0f), j, uu5Var2, ((i4 >> 9) & 14) | 48, 0);
                uu5Var2.r(false);
            } else {
                z3 = false;
                uu5Var2.i0(-365674071);
                uu5Var2.r(false);
            }
            zk4 zk4Var = sl8.a;
            boolean z6 = z3;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var2, ((i4 >> 3) & 14) | 1572864, 0, 131002);
            if (str2 != null) {
                uu5Var2.i0(-365411036);
                r4h.b(str2, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var, (i4 >> 6) & 14, 0, 131066);
                uu5Var2 = uu5Var;
                z4 = false;
                uu5Var2.r(false);
            } else {
                z4 = z6;
                uu5Var2.i0(-365211799);
                uu5Var2.r(z4);
            }
            if (z) {
                uu5Var2.i0(-1258706136);
                int i5 = i4 >> 15;
                z5 = z2;
                zzVar2 = zzVar;
                a(z5, zzVar2, uu5Var2, (i5 & 14) | 384 | (i5 & 112));
            } else {
                z5 = z2;
                zzVar2 = zzVar;
                uu5Var2.i0(-365139383);
            }
            uu5Var2.r(z4);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w0e(str, str2, jw6Var, z, z5, zzVar2, i);
        }
    }

    public static final void d(String str, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        byte b;
        long j;
        String strL;
        uu5Var.k0(274489639);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            if (((Boolean) uu5Var.k(a)).booleanValue()) {
                uu5Var.i0(1791545654);
                j = ((hc2) uu5Var.k(p6h.g)).i;
            } else {
                uu5Var.i0(1791547159);
                j = ((pl8) uu5Var.k(sl8.a)).a.s;
            }
            uu5Var.r(false);
            long j2 = j;
            qg1 qg1Var = xe8.E;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ayc.p(ttf.b(pr9Var, 0.0f, 48.0f, 1), c3aVar, sfd.a(false, 0.0f, 0L, null, 254), false, null, new hgd(0), et5Var, 12), 8.0f, 0.0f, 0.0f, 0.0f, 14);
            xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(1187748471);
            uu5Var.r(false);
            if (str == null) {
                strL = cg5.l(uu5Var, 315410699, R.string.see_all, uu5Var, false);
            } else {
                uu5Var.i0(315410265);
                uu5Var.r(false);
                strL = str;
            }
            b = 1;
            r4h.b(strL, null, j2, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.k, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.t(pr9Var, 2.0f));
            rs6.a(lt4.H(), null, ttf.p(pr9Var, 20.0f), j2, uu5Var2, 48, 0);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            b = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hz7(str, et5Var, i, b);
        }
    }
}
