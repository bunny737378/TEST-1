package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class f5d {
    public static final zk4 a = new zk4(new my5((byte) 22), (byte) 1);

    public static final void a(e5d e5dVar, boolean z, gt5 gt5Var, uu5 uu5Var, int i) {
        e5dVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(645044439);
        int i2 = i | (uu5Var.e(e5dVar.ordinal()) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            int iOrdinal = e5dVar.ordinal();
            if (iOrdinal != 0) {
                pr9 pr9Var = pr9.q;
                if (iOrdinal == 1) {
                    bvc.p(8.0f, 835438492, uu5Var, uu5Var, pr9Var);
                    String strD0 = ual.d0(R.string.remove_history_rating_cleared, uu5Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
                    uu5Var.r(false);
                } else {
                    if (iOrdinal != 2) {
                        throw q8k.g(1412420454, uu5Var, false);
                    }
                    bvc.p(8.0f, 835801068, uu5Var, uu5Var, pr9Var);
                    sr9 sr9VarV0 = o7g.v0(ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2), z, new hgd(1), gt5Var);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarV0);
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
                    hz1.d(z, null, false, null, uu5Var, ((i2 >> 3) & 14) | 48, 60);
                    ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
                    r4h.b(ual.d0(R.string.also_remove_my_rating, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.j, uu5Var, 0, 0, 131070);
                    uu5Var.r(true);
                    uu5Var.r(false);
                }
            } else {
                uu5Var.i0(1412421019);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) e5dVar, z, (Object) gt5Var, i, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0144 A[PHI: r1 r4 r5 r6 r7 r8
      0x0144: PHI (r1v23 int) = (r1v15 int), (r1v27 int) binds: [B:138:0x01b7, B:115:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r4v11 java.lang.String) = (r4v5 java.lang.String), (r4v3 java.lang.String) binds: [B:138:0x01b7, B:115:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r5v22 java.lang.String) = (r5v4 java.lang.String), (r5v2 java.lang.String) binds: [B:138:0x01b7, B:115:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r6v11 java.lang.String) = (r6v5 java.lang.String), (r6v3 java.lang.String) binds: [B:138:0x01b7, B:115:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r7v9 e5d) = (r7v4 e5d), (r7v14 e5d) binds: [B:138:0x01b7, B:115:0x0142] A[DONT_GENERATE, DONT_INLINE]
      0x0144: PHI (r8v10 boolean) = (r8v6 boolean), (r8v3 boolean) binds: [B:138:0x01b7, B:115:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0151  */
    /* JADX WARN: Code duplicated, block: B:120:0x0155  */
    /* JADX WARN: Code duplicated, block: B:123:0x0162  */
    /* JADX WARN: Code duplicated, block: B:125:0x0170  */
    /* JADX WARN: Code duplicated, block: B:126:0x018d  */
    /* JADX WARN: Code duplicated, block: B:128:0x019c  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:150:0x0229  */
    /* JADX WARN: Code duplicated, block: B:153:0x0236  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x0112  */
    public static final void b(et5 et5Var, et5 et5Var2, wv0 wv0Var, String str, String str2, String str3, boolean z, e5d e5dVar, et5 et5Var3, uu5 uu5Var, int i, int i2) {
        et5 et5Var4;
        int i3;
        et5 et5Var5;
        String strD0;
        String strL;
        String strD1;
        boolean z2;
        int i4;
        int iOrdinal;
        int i5;
        et5 et5Var6;
        boolean z3;
        boolean z4;
        et5 et5Var7;
        e5d e5dVar2;
        f0d f0dVarW;
        int i6;
        e5d e5dVar3;
        et5 et5Var8;
        String str4;
        String str5;
        String str6;
        boolean z5;
        Object objT;
        e4a e4aVar;
        et5 et5Var9;
        et5Var.getClass();
        et5Var2.getClass();
        wv0Var.getClass();
        uu5Var.k0(777049920);
        if ((i & 6) == 0) {
            et5Var4 = et5Var;
            i3 = (uu5Var.i(et5Var4) ? 4 : 2) | i;
        } else {
            et5Var4 = et5Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            et5Var5 = et5Var2;
            i3 |= uu5Var.i(et5Var5) ? 32 : 16;
        } else {
            et5Var5 = et5Var2;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.e(wv0Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                strD0 = str;
                int i7 = uu5Var.g(strD0) ? 2048 : 1024;
                i3 |= i7;
            } else {
                strD0 = str;
            }
            i3 |= i7;
        } else {
            strD0 = str;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                strL = str2;
                int i8 = uu5Var.g(strL) ? 16384 : 8192;
                i3 |= i8;
            } else {
                strL = str2;
            }
            i3 |= i8;
        } else {
            strL = str2;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                strD1 = str3;
                int i9 = uu5Var.g(strD1) ? 131072 : 65536;
                i3 |= i9;
            } else {
                strD1 = str3;
            }
            i3 |= i9;
        } else {
            strD1 = str3;
        }
        int i10 = i2 & 64;
        if (i10 == 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                i3 |= uu5Var.h(z2) ? 1048576 : 524288;
            }
            i4 = i2 & 128;
            if (i4 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (e5dVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = e5dVar.ordinal();
                }
                if (uu5Var.e(iOrdinal)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            if ((100663296 & i) == 0) {
                if ((i2 & 256) == 0) {
                    et5Var6 = et5Var3;
                    int i11 = uu5Var.i(et5Var6) ? 67108864 : 33554432;
                    i3 |= i11;
                } else {
                    et5Var6 = et5Var3;
                }
                i3 |= i11;
            } else {
                et5Var6 = et5Var3;
            }
            if ((38347923 & i3) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                uu5Var.d0();
                i6 = -234881025;
                if ((i & 1) != 0 || uu5Var.D()) {
                    if ((i2 & 8) != 0) {
                        strD0 = ual.d0(R.string.remove_confirm_title, uu5Var);
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        if (((Boolean) uu5Var.k(a)).booleanValue()) {
                            uu5Var.i0(-779316701);
                            strL = ual.e0(R.string.remove_confirm_message, new Object[]{e77.n(wv0Var, uu5Var)}, uu5Var);
                            uu5Var.r(false);
                        } else {
                            strL = cg5.l(uu5Var, -779217315, R.string.remove_confirm_message_local, uu5Var, false);
                        }
                        i3 &= -57345;
                    } else {
                        i6 = -234881025;
                    }
                    if ((i2 & 32) != 0) {
                        strD1 = ual.d0(R.string.remove, uu5Var);
                        i3 &= -458753;
                    }
                    if (i10 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        e5dVar3 = e5d.q;
                    } else {
                        e5dVar3 = e5dVar;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= i6;
                        et5Var8 = et5Var5;
                        str4 = strD0;
                        str5 = strL;
                        str6 = strD1;
                        z5 = z2;
                    }
                    uu5Var.s();
                    Object[] objArr = new Object[0];
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new noc((byte) 16);
                        uu5Var.t0(objT);
                    }
                    e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
                    if (((Boolean) e4aVar.getValue()).booleanValue() || e5dVar3 != e5d.u) {
                        et5Var9 = et5Var5;
                    } else {
                        et5Var9 = et5Var8;
                    }
                    e5d e5dVar4 = e5dVar3;
                    qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1648743769, new u14(str4, str5, e5dVar4, e4aVar, et5Var4, et5Var9, z5, str6), uu5Var), uu5Var, (i3 & 14) | 12582912, 126);
                    strD0 = str4;
                    strL = str5;
                    e5dVar2 = e5dVar4;
                    z4 = z5;
                    strD1 = str6;
                    et5Var7 = et5Var8;
                } else {
                    uu5Var.b0();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                    }
                    e5dVar3 = e5dVar;
                }
                str4 = strD0;
                str5 = strL;
                str6 = strD1;
                z5 = z2;
                et5Var8 = et5Var6;
                uu5Var.s();
                Object[] objArr2 = new Object[0];
                objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new noc((byte) 16);
                    uu5Var.t0(objT);
                }
                e4aVar = (e4a) bf3.W(objArr2, (et5) objT, uu5Var, 48);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    et5Var9 = et5Var5;
                } else {
                    et5Var9 = et5Var5;
                }
                e5d e5dVar5 = e5dVar3;
                qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1648743769, new u14(str4, str5, e5dVar5, e4aVar, et5Var4, et5Var9, z5, str6), uu5Var), uu5Var, (i3 & 14) | 12582912, 126);
                strD0 = str4;
                strL = str5;
                e5dVar2 = e5dVar5;
                z4 = z5;
                strD1 = str6;
                et5Var7 = et5Var8;
            } else {
                uu5Var.b0();
                z4 = z2;
                et5Var7 = et5Var6;
                e5dVar2 = e5dVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new q20(et5Var, et5Var2, wv0Var, strD0, strL, strD1, z4, e5dVar2, et5Var7, i, i2);
            }
        }
        i3 |= 1572864;
        z2 = z;
        i4 = i2 & 128;
        if (i4 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (e5dVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = e5dVar.ordinal();
            }
            if (uu5Var.e(iOrdinal)) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
            i3 |= i5;
        }
        if ((100663296 & i) == 0) {
            if ((i2 & 256) == 0) {
                et5Var6 = et5Var3;
                if (uu5Var.i(et5Var6)) {
                }
                i3 |= i11;
            } else {
                et5Var6 = et5Var3;
            }
            i3 |= i11;
        } else {
            et5Var6 = et5Var3;
        }
        if ((38347923 & i3) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i3 & 1, z3)) {
            uu5Var.d0();
            i6 = -234881025;
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    strD0 = ual.d0(R.string.remove_confirm_title, uu5Var);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    if (((Boolean) uu5Var.k(a)).booleanValue()) {
                        uu5Var.i0(-779316701);
                        strL = ual.e0(R.string.remove_confirm_message, new Object[]{e77.n(wv0Var, uu5Var)}, uu5Var);
                        uu5Var.r(false);
                    } else {
                        strL = cg5.l(uu5Var, -779217315, R.string.remove_confirm_message_local, uu5Var, false);
                    }
                    i3 &= -57345;
                } else {
                    i6 = -234881025;
                }
                if ((i2 & 32) != 0) {
                    strD1 = ual.d0(R.string.remove, uu5Var);
                    i3 &= -458753;
                }
                if (i10 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    e5dVar3 = e5d.q;
                } else {
                    e5dVar3 = e5dVar;
                }
                if ((i2 & 256) != 0) {
                    i3 &= i6;
                    et5Var8 = et5Var5;
                    str4 = strD0;
                    str5 = strL;
                    str6 = strD1;
                    z5 = z2;
                } else {
                    str4 = strD0;
                    str5 = strL;
                    str6 = strD1;
                    z5 = z2;
                    et5Var8 = et5Var6;
                }
            } else {
                if ((i2 & 8) != 0) {
                    strD0 = ual.d0(R.string.remove_confirm_title, uu5Var);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    if (((Boolean) uu5Var.k(a)).booleanValue()) {
                        uu5Var.i0(-779316701);
                        strL = ual.e0(R.string.remove_confirm_message, new Object[]{e77.n(wv0Var, uu5Var)}, uu5Var);
                        uu5Var.r(false);
                    } else {
                        strL = cg5.l(uu5Var, -779217315, R.string.remove_confirm_message_local, uu5Var, false);
                    }
                    i3 &= -57345;
                } else {
                    i6 = -234881025;
                }
                if ((i2 & 32) != 0) {
                    strD1 = ual.d0(R.string.remove, uu5Var);
                    i3 &= -458753;
                }
                if (i10 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    e5dVar3 = e5d.q;
                } else {
                    e5dVar3 = e5dVar;
                }
                if ((i2 & 256) != 0) {
                    i3 &= i6;
                    et5Var8 = et5Var5;
                    str4 = strD0;
                    str5 = strL;
                    str6 = strD1;
                    z5 = z2;
                } else {
                    str4 = strD0;
                    str5 = strL;
                    str6 = strD1;
                    z5 = z2;
                    et5Var8 = et5Var6;
                }
            }
            uu5Var.s();
            Object[] objArr3 = new Object[0];
            objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new noc((byte) 16);
                uu5Var.t0(objT);
            }
            e4aVar = (e4a) bf3.W(objArr3, (et5) objT, uu5Var, 48);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                et5Var9 = et5Var5;
            } else {
                et5Var9 = et5Var5;
            }
            e5d e5dVar6 = e5dVar3;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1648743769, new u14(str4, str5, e5dVar6, e4aVar, et5Var4, et5Var9, z5, str6), uu5Var), uu5Var, (i3 & 14) | 12582912, 126);
            strD0 = str4;
            strL = str5;
            e5dVar2 = e5dVar6;
            z4 = z5;
            strD1 = str6;
            et5Var7 = et5Var8;
        } else {
            uu5Var.b0();
            z4 = z2;
            et5Var7 = et5Var6;
            e5dVar2 = e5dVar;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q20(et5Var, et5Var2, wv0Var, strD0, strL, strD1, z4, e5dVar2, et5Var7, i, i2);
        }
    }
}
