package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class uuf {
    public static final gyi a = new gyi(quf.z);

    public static final void a(ti2 ti2Var, gt5 gt5Var, sr9 sr9Var, boolean z, ti2 ti2Var2, et5 et5Var, guf gufVar, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        boolean z2;
        guf gufVar2;
        int i3;
        sr9 sr9Var3;
        final guf gufVar3;
        final boolean z3;
        uu5Var.k0(-743091416);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(ti2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        int i4 = i2 | 3456;
        if ((i & 24576) == 0) {
            i4 |= uu5Var.g(ti2Var2) ? 16384 : 8192;
        }
        int i5 = i4 | 196608;
        if ((1572864 & i) == 0) {
            i5 |= uu5Var.i(et5Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i5 |= 4194304;
        }
        if (uu5Var.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                kuf kufVar = kuf.a;
                cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                guf gufVar4 = cn2Var.o0;
                if (gufVar4 == null) {
                    guf gufVar5 = new guf(dn2.d(cn2Var, 25), dn2.d(cn2Var, 25), dn2.d(cn2Var, 31), dn2.d(cn2Var, 31), dn2.d(cn2Var, 25), rn3.u(wl2.c(0.38f, dn2.d(cn2Var, 17)), cn2Var.p), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.12f, dn2.d(cn2Var, 17)), wl2.c(0.12f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                    cn2Var.o0 = gufVar5;
                    gufVar4 = gufVar5;
                }
                i3 = i5 & (-29360129);
                sr9Var3 = pr9.q;
                gufVar3 = gufVar4;
                z3 = true;
            } else {
                uu5Var.b0();
                i3 = i5 & (-29360129);
                sr9Var3 = sr9Var;
                z3 = z;
                gufVar3 = gufVar;
            }
            uu5Var.s();
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            final c3a c3aVar = (c3a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = tb2.h(uu5Var);
            }
            final c3a c3aVar2 = (c3a) objT2;
            boolean z4 = ((458752 & i3) == 131072) | ((((i3 & 57344) ^ 24576) > 16384 && uu5Var.g(ti2Var2)) || (i3 & 24576) == 16384);
            Object objT3 = uu5Var.T();
            if (z4 || objT3 == jy1Var) {
                objT3 = new hqc(ti2Var.a, ti2Var.b, ti2Var2);
                uu5Var.t0(objT3);
            }
            hqc hqcVar = (hqc) objT3;
            hqcVar.i(ti2Var.a);
            hqcVar.h(ti2Var.b);
            final byte b = 0;
            final byte b2 = 1;
            b(hqcVar, gt5Var, sr9Var3, z3, et5Var, gufVar3, c3aVar, c3aVar2, ul8.N(1274259914, new vt5() { // from class: luf
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    byte b3 = b;
                    woi woiVar = woi.a;
                    uu5 uu5Var2 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    switch (b3) {
                        case 0:
                            kuf.a.a(c3aVar, null, gufVar3, z3, 0L, uu5Var2, 196614);
                            break;
                        default:
                            kuf.a.a(c3aVar, null, gufVar3, z3, 0L, uu5Var2, 196614);
                            break;
                    }
                    return woiVar;
                }
            }, uu5Var), ul8.N(-811582901, new vt5() { // from class: luf
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    uu5 uu5Var2 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    switch (b3) {
                        case 0:
                            kuf.a.a(c3aVar2, null, gufVar3, z3, 0L, uu5Var2, 196614);
                            break;
                        default:
                            kuf.a.a(c3aVar2, null, gufVar3, z3, 0L, uu5Var2, 196614);
                            break;
                    }
                    return woiVar;
                }
            }, uu5Var), ul8.N(-1832060001, new x65(z3, (Object) gufVar3, (byte) 7), uu5Var), uu5Var, (i3 & 112) | 920125440 | (i3 & 896) | (i3 & 7168) | ((i3 >> 6) & 57344));
            sr9Var2 = sr9Var3;
            z2 = z3;
            gufVar2 = gufVar3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z2 = z;
            gufVar2 = gufVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d7a(ti2Var, gt5Var, sr9Var2, z2, ti2Var2, et5Var, gufVar2, i);
        }
    }

    public static final void b(final hqc hqcVar, final gt5 gt5Var, final sr9 sr9Var, final boolean z, final et5 et5Var, final guf gufVar, final c3a c3aVar, final c3a c3aVar2, final cz2 cz2Var, final cz2 cz2Var2, final cz2 cz2Var3, uu5 uu5Var, final int i) {
        int i2;
        sr9 sr9Var2;
        boolean z2;
        et5 et5Var2;
        c3a c3aVar3;
        cz2 cz2Var4;
        uu5Var.k0(1920092092);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(hqcVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            sr9Var2 = sr9Var;
            i2 |= uu5Var.g(sr9Var2) ? 256 : 128;
        } else {
            sr9Var2 = sr9Var;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i2 |= uu5Var.h(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i & 24576) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 16384 : 8192;
        } else {
            et5Var2 = et5Var;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.g(gufVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(c3aVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            c3aVar3 = c3aVar2;
            i2 |= uu5Var.g(c3aVar3) ? 8388608 : 4194304;
        } else {
            c3aVar3 = c3aVar2;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            cz2Var4 = cz2Var2;
            i2 |= uu5Var.i(cz2Var4) ? 536870912 : 268435456;
        } else {
            cz2Var4 = cz2Var2;
        }
        if (uu5Var.Y(i2 & 1, (306783379 & i2) != 306783378)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i3 = i2 >> 3;
            c(sr9Var2, hqcVar, z2, gt5Var, et5Var2, c3aVar, c3aVar3, cz2Var, cz2Var4, cz2Var3, uu5Var, ((i2 >> 6) & 14) | ((i2 << 3) & 112) | (i3 & 896) | ((i2 << 6) & 7168) | (i2 & 57344) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024) | 805306368);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ouf
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    uuf.b(hqcVar, gt5Var, sr9Var, z, et5Var, gufVar, c3aVar, c3aVar2, cz2Var, cz2Var2, cz2Var3, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0477  */
    /* JADX WARN: Code duplicated, block: B:151:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:155:0x0513  */
    /* JADX WARN: Code duplicated, block: B:156:0x0517  */
    public static final void c(sr9 sr9Var, final hqc hqcVar, final boolean z, gt5 gt5Var, final et5 et5Var, c3a c3aVar, c3a c3aVar2, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, uu5 uu5Var, int i) {
        int i2;
        boolean z2;
        cz2 cz2Var4;
        hqc hqcVar2;
        cz2 cz2Var5;
        Object obj;
        sr9 sr9VarD;
        rg1 rg1Var;
        Object obj2;
        byte b;
        boolean zG;
        Object objT;
        final hqc hqcVar3 = hqcVar;
        c3a c3aVar3 = c3aVar2;
        ti2 ti2Var = hqcVar3.a;
        b4b b4bVar = hqcVar3.b;
        b4b b4bVar2 = hqcVar3.c;
        uu5Var.k0(-740397791);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.g(sr9Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(hqcVar3) ? 32 : 16;
        }
        ti2 ti2Var2 = ti2Var;
        if ((i & 384) == 0) {
            i2 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(gt5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(et5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.g(c3aVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(c3aVar3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.i(cz2Var2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= uu5Var.i(cz2Var3) ? 536870912 : 268435456;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 306783379) != 306783378)) {
            boolean z3 = (i3 & 7168) == 2048;
            Object objT2 = uu5Var.T();
            Object obj3 = a13.a;
            if (z3 || objT2 == obj3) {
                objT2 = new n9c(gt5Var, (byte) 20);
                uu5Var.t0(objT2);
            }
            final gt5 gt5Var2 = (gt5) objT2;
            hqcVar3.m.setValue(Boolean.valueOf(uu5Var.k(x13.j) == eh7.t));
            final e4a e4aVarZ = zr4.z(c3aVar, uu5Var, (i3 >> 15) & 14);
            int i4 = i3 >> 18;
            e4a e4aVarZ2 = zr4.z(c3aVar3, uu5Var, i4 & 14);
            Boolean bool = (Boolean) e4aVarZ.getValue();
            bool.getClass();
            hqcVar3.n.setValue(bool);
            Boolean bool2 = (Boolean) e4aVarZ2.getValue();
            bool2.getClass();
            hqcVar3.o.setValue(bool2);
            int i5 = i3 >> 9;
            int i6 = (i3 & 112) | 6 | (i5 & 896) | (i5 & 7168);
            int i7 = i3 << 6;
            int i8 = i6 | (i7 & 57344) | (i7 & 3670016);
            uu5Var.i0(-427165022);
            sr9 sr9Var2 = pr9.q;
            if (z) {
                e4a e4aVarN = tl8.N(gt5Var2, uu5Var);
                e4a e4aVarN2 = tl8.N(et5Var, uu5Var);
                Object[] objArr = {c3aVar, c3aVar3, hqcVar3};
                boolean zI = uu5Var.i(hqcVar3) | ((((i8 & 896) ^ 384) > 256 && uu5Var.g(c3aVar)) || (i8 & 384) == 256) | ((((i8 & 7168) ^ 3072) > 2048 && uu5Var.g(c3aVar3)) || (i8 & 3072) == 2048) | uu5Var.g(e4aVarN) | uu5Var.g(e4aVarN2);
                Object objT3 = uu5Var.T();
                if (zI || objT3 == obj3) {
                    obj = obj3;
                    objT3 = new nk0(hqcVar, c3aVar, c3aVar3, e4aVarN, e4aVarN2, (byte) 2);
                    hqcVar3 = hqcVar;
                    uu5Var.t0(objT3);
                } else {
                    hqcVar3 = hqcVar;
                    obj = obj3;
                }
                sr9VarD = rjg.d(sr9Var2, objArr, (PointerInputEventHandler) objT3);
                uu5Var.r(false);
            } else {
                uu5Var.r(false);
                obj = obj3;
                ti2Var2 = ti2Var2;
                e4aVarZ2 = e4aVarZ2;
                sr9VarD = sr9Var2;
                sr9Var2 = sr9VarD;
            }
            String strA = bv3.A(R.string.range_start, uu5Var);
            String strA2 = bv3.A(R.string.range_end, uu5Var);
            ((ggd) uu5Var.k(sfd.a)).getClass();
            uu5Var.i0(1763527745);
            uu5Var.r(false);
            uu5Var.i0(1764236033);
            uu5Var.r(false);
            final w04 w04Var = (w04) uu5Var.k(x13.e);
            yk6 yk6Var = x57.a;
            sr9 sr9VarK = ttf.n(sr9Var.K(lm9.q), 4.0f, 16.0f, 0.0f, 0.0f, 12).K(sr9VarD);
            boolean zH = uu5Var.h(false) | uu5Var.g(e4aVarZ) | uu5Var.g(e4aVarZ2) | uu5Var.i(hqcVar3);
            Object objT4 = uu5Var.T();
            if (zH || objT4 == obj) {
                objT4 = new ew7(hqcVar3, e4aVarZ, e4aVarZ2);
                uu5Var.t0(objT4);
            }
            wa9 wa9Var = (wa9) objT4;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
            u03.d.getClass();
            uu5Var.m0();
            boolean z4 = uu5Var.T;
            et5 et5Var2 = ci7.l0;
            if (z4) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            final e4a e4aVar = e4aVarZ2;
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9Var);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarA = ttf.A(f81.m(sr9Var2, gqc.t).K(sr9Var2), 3);
            boolean zH2 = uu5Var.h(false) | uu5Var.g(e4aVarZ) | uu5Var.g(w04Var) | uu5Var.i(hqcVar3);
            Object objT5 = uu5Var.T();
            if (zH2 || objT5 == obj) {
                final byte b2 = 0;
                objT5 = new gt5(w04Var, hqcVar3, e4aVarZ, b2) { // from class: puf
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ hqc t;

                    {
                        this.q = b2;
                        this.t = hqcVar3;
                    }

                    @Override // defpackage.gt5
                    public final Object j(Object obj4) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        hqc hqcVar4 = this.t;
                        a57 a57Var = (a57) obj4;
                        switch (b3) {
                            case 0:
                                hqcVar4.e.i((int) (a57Var.a >> 32));
                                hqcVar4.f.i((int) (a57Var.a & 4294967295L));
                                break;
                            default:
                                hqcVar4.g.i((int) (a57Var.a >> 32));
                                hqcVar4.h.i((int) (a57Var.a & 4294967295L));
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var.t0(objT5);
            }
            sr9 sr9VarK2 = d77.k(sr9VarA, (gt5) objT5);
            final ti2 ti2Var3 = new ti2(ti2Var2.a, b4bVar2.h());
            final byte b3 = 1;
            sr9 sr9Var3 = sr9Var2;
            sr9 sr9VarB = a8e.b(sr9VarK2, false, new gt5() { // from class: muf
                @Override // defpackage.gt5
                public final Object j(Object obj4) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    boolean z5 = z;
                    l8e l8eVar = (l8e) obj4;
                    switch (b4) {
                        case 0:
                            if (!z5) {
                                j8e.a(l8eVar);
                            }
                            final hqc hqcVar4 = hqcVar3;
                            j8e.u(l8eVar, String.valueOf(ul8.R(hqcVar4.c.h() * 100.0f) / 100.0f));
                            final byte b5 = 0;
                            final ti2 ti2Var4 = ti2Var3;
                            final gt5 gt5Var3 = gt5Var2;
                            final et5 et5Var3 = et5Var;
                            l8eVar.b(u7e.i, new k4(null, new gt5() { // from class: nuf
                                /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
                                @Override // defpackage.gt5
                                public final Object j(Object obj5) {
                                    int iC;
                                    int iD;
                                    byte b6 = b5;
                                    boolean z6 = true;
                                    et5 et5Var4 = et5Var3;
                                    gt5 gt5Var4 = gt5Var3;
                                    hqc hqcVar5 = hqcVar4;
                                    ti2 ti2Var5 = ti2Var4;
                                    switch (b6) {
                                        case 0:
                                            b4b b4bVar3 = hqcVar5.b;
                                            b4b b4bVar4 = hqcVar5.c;
                                            float fFloatValue = ((Float) obj5).floatValue();
                                            float f = ti2Var5.a;
                                            float f2 = ti2Var5.b;
                                            float fT = zsk.t(fFloatValue, f, f2);
                                            if (hqcVar5.c() > 0 && (iC = hqcVar5.c() + 1) >= 0) {
                                                int i9 = 0;
                                                float fAbs = fT;
                                                float f3 = fAbs;
                                                while (true) {
                                                    float fW = tl8.w(f, f2, i9 / (hqcVar5.c() + 1));
                                                    float f4 = fW - fT;
                                                    if (Math.abs(f4) <= fAbs) {
                                                        fAbs = Math.abs(f4);
                                                        f3 = fW;
                                                    }
                                                    if (i9 != iC) {
                                                        i9++;
                                                    } else {
                                                        fT = f3;
                                                    }
                                                }
                                            }
                                            if (fT != b4bVar4.h()) {
                                                long jD = uuf.d(b4bVar3.h(), fT);
                                                if (jD != uuf.d(b4bVar3.h(), b4bVar4.h())) {
                                                    gt5Var4.j(new vuf(jD));
                                                }
                                                if (et5Var4 != null) {
                                                    et5Var4.b();
                                                }
                                            } else {
                                                z6 = false;
                                            }
                                            break;
                                        default:
                                            b4b b4bVar5 = hqcVar5.c;
                                            b4b b4bVar6 = hqcVar5.b;
                                            float fFloatValue2 = ((Float) obj5).floatValue();
                                            float f5 = ti2Var5.a;
                                            float f6 = ti2Var5.b;
                                            float fT2 = zsk.t(fFloatValue2, f5, f6);
                                            if (hqcVar5.d() > 0 && (iD = hqcVar5.d() + 1) >= 0) {
                                                int i10 = 0;
                                                float fAbs2 = fT2;
                                                float f7 = fAbs2;
                                                while (true) {
                                                    float fW2 = tl8.w(f5, f6, i10 / (hqcVar5.d() + 1));
                                                    float f8 = fW2 - fT2;
                                                    if (Math.abs(f8) <= fAbs2) {
                                                        fAbs2 = Math.abs(f8);
                                                        f7 = fW2;
                                                    }
                                                    if (i10 != iD) {
                                                        i10++;
                                                    } else {
                                                        fT2 = f7;
                                                    }
                                                }
                                            }
                                            if (fT2 == b4bVar6.h()) {
                                                z6 = false;
                                            } else {
                                                long jD2 = uuf.d(fT2, b4bVar5.h());
                                                if (jD2 != uuf.d(b4bVar6.h(), b4bVar5.h())) {
                                                    gt5Var4.j(new vuf(jD2));
                                                }
                                                if (et5Var4 != null) {
                                                    et5Var4.b();
                                                }
                                            }
                                            break;
                                    }
                                    return Boolean.valueOf(z6);
                                }
                            }));
                            break;
                        default:
                            if (!z5) {
                                j8e.a(l8eVar);
                            }
                            final hqc hqcVar5 = hqcVar3;
                            j8e.u(l8eVar, String.valueOf(ul8.R(hqcVar5.b.h() * 100.0f) / 100.0f));
                            final byte b6 = 1;
                            final ti2 ti2Var5 = ti2Var3;
                            final gt5 gt5Var4 = gt5Var2;
                            final et5 et5Var4 = et5Var;
                            l8eVar.b(u7e.i, new k4(null, new gt5() { // from class: nuf
                                /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
                                @Override // defpackage.gt5
                                public final Object j(Object obj5) {
                                    int iC;
                                    int iD;
                                    byte b7 = b6;
                                    boolean z6 = true;
                                    et5 et5Var5 = et5Var4;
                                    gt5 gt5Var5 = gt5Var4;
                                    hqc hqcVar6 = hqcVar5;
                                    ti2 ti2Var6 = ti2Var5;
                                    switch (b7) {
                                        case 0:
                                            b4b b4bVar3 = hqcVar6.b;
                                            b4b b4bVar4 = hqcVar6.c;
                                            float fFloatValue = ((Float) obj5).floatValue();
                                            float f = ti2Var6.a;
                                            float f2 = ti2Var6.b;
                                            float fT = zsk.t(fFloatValue, f, f2);
                                            if (hqcVar6.c() > 0 && (iC = hqcVar6.c() + 1) >= 0) {
                                                int i9 = 0;
                                                float fAbs = fT;
                                                float f3 = fAbs;
                                                while (true) {
                                                    float fW = tl8.w(f, f2, i9 / (hqcVar6.c() + 1));
                                                    float f4 = fW - fT;
                                                    if (Math.abs(f4) <= fAbs) {
                                                        fAbs = Math.abs(f4);
                                                        f3 = fW;
                                                    }
                                                    if (i9 != iC) {
                                                        i9++;
                                                    } else {
                                                        fT = f3;
                                                    }
                                                }
                                            }
                                            if (fT != b4bVar4.h()) {
                                                long jD = uuf.d(b4bVar3.h(), fT);
                                                if (jD != uuf.d(b4bVar3.h(), b4bVar4.h())) {
                                                    gt5Var5.j(new vuf(jD));
                                                }
                                                if (et5Var5 != null) {
                                                    et5Var5.b();
                                                }
                                            } else {
                                                z6 = false;
                                            }
                                            break;
                                        default:
                                            b4b b4bVar5 = hqcVar6.c;
                                            b4b b4bVar6 = hqcVar6.b;
                                            float fFloatValue2 = ((Float) obj5).floatValue();
                                            float f5 = ti2Var6.a;
                                            float f6 = ti2Var6.b;
                                            float fT2 = zsk.t(fFloatValue2, f5, f6);
                                            if (hqcVar6.d() > 0 && (iD = hqcVar6.d() + 1) >= 0) {
                                                int i10 = 0;
                                                float fAbs2 = fT2;
                                                float f7 = fAbs2;
                                                while (true) {
                                                    float fW2 = tl8.w(f5, f6, i10 / (hqcVar6.d() + 1));
                                                    float f8 = fW2 - fT2;
                                                    if (Math.abs(f8) <= fAbs2) {
                                                        fAbs2 = Math.abs(f8);
                                                        f7 = fW2;
                                                    }
                                                    if (i10 != iD) {
                                                        i10++;
                                                    } else {
                                                        fT2 = f7;
                                                    }
                                                }
                                            }
                                            if (fT2 == b4bVar6.h()) {
                                                z6 = false;
                                            } else {
                                                long jD2 = uuf.d(fT2, b4bVar5.h());
                                                if (jD2 != uuf.d(b4bVar6.h(), b4bVar5.h())) {
                                                    gt5Var5.j(new vuf(jD2));
                                                }
                                                if (et5Var5 != null) {
                                                    et5Var5.b();
                                                }
                                            }
                                            break;
                                    }
                                    return Boolean.valueOf(z6);
                                }
                            }));
                            break;
                    }
                    return woiVar;
                }
            });
            sr9 sr9Var4 = m5.a;
            sr9 sr9VarB2 = a8e.b(sr9VarB.K(sr9Var4), true, new j9c(b4bVar.h(), ti2Var3, hqcVar.d()));
            boolean zG2 = uu5Var.g(strA);
            Object objT6 = uu5Var.T();
            if (zG2 || objT6 == obj) {
                objT6 = new b5f(strA, (byte) 2);
                uu5Var.t0(objT6);
            }
            sr9 sr9VarB3 = a8e.b(sr9VarB2, true, (gt5) objT6);
            ti2 ti2Var4 = ti2Var2;
            Object obj4 = obj;
            sr9 sr9VarG = wpa.g(ihk.j(sr9VarB3, new ruf(z, ti2Var4, hqcVar.e(), true, b4bVar2.h(), gt5Var2, b4bVar.h(), et5Var)), z, c3aVar);
            rg1 rg1Var2 = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var2, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarG);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            int i9 = (i3 >> 3) & 14;
            cz2Var.g(hqcVar, uu5Var, Integer.valueOf(i9 | (i4 & 112)));
            uu5Var.r(true);
            sr9 sr9VarA2 = ttf.A(f81.m(sr9Var3, gqc.q).K(sr9Var3), 3);
            boolean zH3 = uu5Var.h(false) | uu5Var.g(e4aVar) | uu5Var.g(w04Var) | uu5Var.i(hqcVar);
            Object objT7 = uu5Var.T();
            if (zH3) {
                rg1Var = rg1Var2;
                obj2 = obj4;
            } else {
                rg1Var = rg1Var2;
                obj2 = obj4;
                if (objT7 == obj2) {
                }
                sr9 sr9VarK3 = d77.k(sr9VarA2, (gt5) objT7);
                final ti2 ti2Var5 = new ti2(b4bVar.h(), ti2Var4.b);
                final byte b4 = 0;
                b = 3;
                sr9 sr9VarB4 = a8e.b(a8e.b(sr9VarK3, false, new gt5() { // from class: muf
                    @Override // defpackage.gt5
                    public final Object j(Object obj5) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        boolean z5 = z;
                        l8e l8eVar = (l8e) obj5;
                        switch (b5) {
                            case 0:
                                if (!z5) {
                                    j8e.a(l8eVar);
                                }
                                final hqc hqcVar4 = hqcVar;
                                j8e.u(l8eVar, String.valueOf(ul8.R(hqcVar4.c.h() * 100.0f) / 100.0f));
                                final byte b6 = 0;
                                final ti2 ti2Var6 = ti2Var5;
                                final gt5 gt5Var3 = gt5Var2;
                                final et5 et5Var3 = et5Var;
                                l8eVar.b(u7e.i, new k4(null, new gt5() { // from class: nuf
                                    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj6) {
                                        int iC;
                                        int iD;
                                        byte b7 = b6;
                                        boolean z6 = true;
                                        et5 et5Var5 = et5Var3;
                                        gt5 gt5Var5 = gt5Var3;
                                        hqc hqcVar6 = hqcVar4;
                                        ti2 ti2Var7 = ti2Var6;
                                        switch (b7) {
                                            case 0:
                                                b4b b4bVar3 = hqcVar6.b;
                                                b4b b4bVar4 = hqcVar6.c;
                                                float fFloatValue = ((Float) obj6).floatValue();
                                                float f = ti2Var7.a;
                                                float f2 = ti2Var7.b;
                                                float fT = zsk.t(fFloatValue, f, f2);
                                                if (hqcVar6.c() > 0 && (iC = hqcVar6.c() + 1) >= 0) {
                                                    int i10 = 0;
                                                    float fAbs = fT;
                                                    float f3 = fAbs;
                                                    while (true) {
                                                        float fW = tl8.w(f, f2, i10 / (hqcVar6.c() + 1));
                                                        float f4 = fW - fT;
                                                        if (Math.abs(f4) <= fAbs) {
                                                            fAbs = Math.abs(f4);
                                                            f3 = fW;
                                                        }
                                                        if (i10 != iC) {
                                                            i10++;
                                                        } else {
                                                            fT = f3;
                                                        }
                                                    }
                                                }
                                                if (fT != b4bVar4.h()) {
                                                    long jD = uuf.d(b4bVar3.h(), fT);
                                                    if (jD != uuf.d(b4bVar3.h(), b4bVar4.h())) {
                                                        gt5Var5.j(new vuf(jD));
                                                    }
                                                    if (et5Var5 != null) {
                                                        et5Var5.b();
                                                    }
                                                } else {
                                                    z6 = false;
                                                }
                                                break;
                                            default:
                                                b4b b4bVar5 = hqcVar6.c;
                                                b4b b4bVar6 = hqcVar6.b;
                                                float fFloatValue2 = ((Float) obj6).floatValue();
                                                float f5 = ti2Var7.a;
                                                float f6 = ti2Var7.b;
                                                float fT2 = zsk.t(fFloatValue2, f5, f6);
                                                if (hqcVar6.d() > 0 && (iD = hqcVar6.d() + 1) >= 0) {
                                                    int i11 = 0;
                                                    float fAbs2 = fT2;
                                                    float f7 = fAbs2;
                                                    while (true) {
                                                        float fW2 = tl8.w(f5, f6, i11 / (hqcVar6.d() + 1));
                                                        float f8 = fW2 - fT2;
                                                        if (Math.abs(f8) <= fAbs2) {
                                                            fAbs2 = Math.abs(f8);
                                                            f7 = fW2;
                                                        }
                                                        if (i11 != iD) {
                                                            i11++;
                                                        } else {
                                                            fT2 = f7;
                                                        }
                                                    }
                                                }
                                                if (fT2 == b4bVar6.h()) {
                                                    z6 = false;
                                                } else {
                                                    long jD2 = uuf.d(fT2, b4bVar5.h());
                                                    if (jD2 != uuf.d(b4bVar6.h(), b4bVar5.h())) {
                                                        gt5Var5.j(new vuf(jD2));
                                                    }
                                                    if (et5Var5 != null) {
                                                        et5Var5.b();
                                                    }
                                                }
                                                break;
                                        }
                                        return Boolean.valueOf(z6);
                                    }
                                }));
                                break;
                            default:
                                if (!z5) {
                                    j8e.a(l8eVar);
                                }
                                final hqc hqcVar5 = hqcVar;
                                j8e.u(l8eVar, String.valueOf(ul8.R(hqcVar5.b.h() * 100.0f) / 100.0f));
                                final byte b7 = 1;
                                final ti2 ti2Var7 = ti2Var5;
                                final gt5 gt5Var4 = gt5Var2;
                                final et5 et5Var4 = et5Var;
                                l8eVar.b(u7e.i, new k4(null, new gt5() { // from class: nuf
                                    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj6) {
                                        int iC;
                                        int iD;
                                        byte b8 = b7;
                                        boolean z6 = true;
                                        et5 et5Var5 = et5Var4;
                                        gt5 gt5Var5 = gt5Var4;
                                        hqc hqcVar6 = hqcVar5;
                                        ti2 ti2Var8 = ti2Var7;
                                        switch (b8) {
                                            case 0:
                                                b4b b4bVar3 = hqcVar6.b;
                                                b4b b4bVar4 = hqcVar6.c;
                                                float fFloatValue = ((Float) obj6).floatValue();
                                                float f = ti2Var8.a;
                                                float f2 = ti2Var8.b;
                                                float fT = zsk.t(fFloatValue, f, f2);
                                                if (hqcVar6.c() > 0 && (iC = hqcVar6.c() + 1) >= 0) {
                                                    int i10 = 0;
                                                    float fAbs = fT;
                                                    float f3 = fAbs;
                                                    while (true) {
                                                        float fW = tl8.w(f, f2, i10 / (hqcVar6.c() + 1));
                                                        float f4 = fW - fT;
                                                        if (Math.abs(f4) <= fAbs) {
                                                            fAbs = Math.abs(f4);
                                                            f3 = fW;
                                                        }
                                                        if (i10 != iC) {
                                                            i10++;
                                                        } else {
                                                            fT = f3;
                                                        }
                                                    }
                                                }
                                                if (fT != b4bVar4.h()) {
                                                    long jD = uuf.d(b4bVar3.h(), fT);
                                                    if (jD != uuf.d(b4bVar3.h(), b4bVar4.h())) {
                                                        gt5Var5.j(new vuf(jD));
                                                    }
                                                    if (et5Var5 != null) {
                                                        et5Var5.b();
                                                    }
                                                } else {
                                                    z6 = false;
                                                }
                                                break;
                                            default:
                                                b4b b4bVar5 = hqcVar6.c;
                                                b4b b4bVar6 = hqcVar6.b;
                                                float fFloatValue2 = ((Float) obj6).floatValue();
                                                float f5 = ti2Var8.a;
                                                float f6 = ti2Var8.b;
                                                float fT2 = zsk.t(fFloatValue2, f5, f6);
                                                if (hqcVar6.d() > 0 && (iD = hqcVar6.d() + 1) >= 0) {
                                                    int i11 = 0;
                                                    float fAbs2 = fT2;
                                                    float f7 = fAbs2;
                                                    while (true) {
                                                        float fW2 = tl8.w(f5, f6, i11 / (hqcVar6.d() + 1));
                                                        float f8 = fW2 - fT2;
                                                        if (Math.abs(f8) <= fAbs2) {
                                                            fAbs2 = Math.abs(f8);
                                                            f7 = fW2;
                                                        }
                                                        if (i11 != iD) {
                                                            i11++;
                                                        } else {
                                                            fT2 = f7;
                                                        }
                                                    }
                                                }
                                                if (fT2 == b4bVar6.h()) {
                                                    z6 = false;
                                                } else {
                                                    long jD2 = uuf.d(fT2, b4bVar5.h());
                                                    if (jD2 != uuf.d(b4bVar6.h(), b4bVar5.h())) {
                                                        gt5Var5.j(new vuf(jD2));
                                                    }
                                                    if (et5Var5 != null) {
                                                        et5Var5.b();
                                                    }
                                                }
                                                break;
                                        }
                                        return Boolean.valueOf(z6);
                                    }
                                }));
                                break;
                        }
                        return woiVar;
                    }
                }).K(sr9Var4), true, new j9c(b4bVar2.h(), ti2Var5, hqcVar.c()));
                zG = uu5Var.g(strA2);
                objT = uu5Var.T();
                if (zG || objT == obj2) {
                    objT = new b5f(strA2, b);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarB5 = a8e.b(sr9VarB4, true, (gt5) objT);
                float fH = b4bVar.h();
                z2 = z;
                rg1 rg1Var3 = rg1Var;
                c3aVar3 = c3aVar2;
                sr9 sr9VarG2 = wpa.g(ihk.j(sr9VarB5, new ruf(z2, ti2Var4, hqcVar.e(), false, b4bVar2.h(), gt5Var2, fH, et5Var)), z2, c3aVar3);
                wa9 wa9VarC2 = tn1.c(rg1Var3, false);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG2);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var2);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC2);
                tl8.P(e00Var2, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF2);
                hqcVar2 = hqcVar;
                cz2Var5 = cz2Var2;
                cz2Var5.g(hqcVar2, uu5Var, Integer.valueOf(i9 | ((i3 >> 21) & 112)));
                uu5Var.r(true);
                sr9 sr9VarM = f81.m(sr9Var3, gqc.u);
                wa9 wa9VarC3 = tn1.c(rg1Var3, false);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarM);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var2);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC3);
                tl8.P(e00Var2, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF3);
                cz2Var4 = cz2Var3;
                cz2Var4.g(hqcVar2, uu5Var, Integer.valueOf(i9 | ((i3 >> 24) & 112)));
                uu5Var.r(true);
                uu5Var.r(true);
            }
            final byte b5 = 1;
            objT7 = new gt5(w04Var, hqcVar, e4aVar, b5) { // from class: puf
                public final /* synthetic */ byte q;
                public final /* synthetic */ hqc t;

                {
                    this.q = b5;
                    this.t = hqcVar;
                }

                @Override // defpackage.gt5
                public final Object j(Object obj5) {
                    byte b6 = this.q;
                    woi woiVar = woi.a;
                    hqc hqcVar4 = this.t;
                    a57 a57Var = (a57) obj5;
                    switch (b6) {
                        case 0:
                            hqcVar4.e.i((int) (a57Var.a >> 32));
                            hqcVar4.f.i((int) (a57Var.a & 4294967295L));
                            break;
                        default:
                            hqcVar4.g.i((int) (a57Var.a >> 32));
                            hqcVar4.h.i((int) (a57Var.a & 4294967295L));
                            break;
                    }
                    return woiVar;
                }
            };
            uu5Var.t0(objT7);
            sr9 sr9VarK4 = d77.k(sr9VarA2, (gt5) objT7);
            final ti2 ti2Var6 = new ti2(b4bVar.h(), ti2Var4.b);
            final byte b6 = 0;
            b = 3;
            sr9 sr9VarB6 = a8e.b(a8e.b(sr9VarK4, false, new gt5() { // from class: muf
                @Override // defpackage.gt5
                public final Object j(Object obj5) {
                    byte b7 = b6;
                    woi woiVar = woi.a;
                    boolean z5 = z;
                    l8e l8eVar = (l8e) obj5;
                    switch (b7) {
                        case 0:
                            if (!z5) {
                                j8e.a(l8eVar);
                            }
                            final hqc hqcVar4 = hqcVar;
                            j8e.u(l8eVar, String.valueOf(ul8.R(hqcVar4.c.h() * 100.0f) / 100.0f));
                            final byte b8 = 0;
                            final ti2 ti2Var7 = ti2Var6;
                            final gt5 gt5Var3 = gt5Var2;
                            final et5 et5Var3 = et5Var;
                            l8eVar.b(u7e.i, new k4(null, new gt5() { // from class: nuf
                                /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
                                @Override // defpackage.gt5
                                public final Object j(Object obj6) {
                                    int iC;
                                    int iD;
                                    byte b9 = b8;
                                    boolean z6 = true;
                                    et5 et5Var5 = et5Var3;
                                    gt5 gt5Var5 = gt5Var3;
                                    hqc hqcVar6 = hqcVar4;
                                    ti2 ti2Var8 = ti2Var7;
                                    switch (b9) {
                                        case 0:
                                            b4b b4bVar3 = hqcVar6.b;
                                            b4b b4bVar4 = hqcVar6.c;
                                            float fFloatValue = ((Float) obj6).floatValue();
                                            float f = ti2Var8.a;
                                            float f2 = ti2Var8.b;
                                            float fT = zsk.t(fFloatValue, f, f2);
                                            if (hqcVar6.c() > 0 && (iC = hqcVar6.c() + 1) >= 0) {
                                                int i10 = 0;
                                                float fAbs = fT;
                                                float f3 = fAbs;
                                                while (true) {
                                                    float fW = tl8.w(f, f2, i10 / (hqcVar6.c() + 1));
                                                    float f4 = fW - fT;
                                                    if (Math.abs(f4) <= fAbs) {
                                                        fAbs = Math.abs(f4);
                                                        f3 = fW;
                                                    }
                                                    if (i10 != iC) {
                                                        i10++;
                                                    } else {
                                                        fT = f3;
                                                    }
                                                }
                                            }
                                            if (fT != b4bVar4.h()) {
                                                long jD = uuf.d(b4bVar3.h(), fT);
                                                if (jD != uuf.d(b4bVar3.h(), b4bVar4.h())) {
                                                    gt5Var5.j(new vuf(jD));
                                                }
                                                if (et5Var5 != null) {
                                                    et5Var5.b();
                                                }
                                            } else {
                                                z6 = false;
                                            }
                                            break;
                                        default:
                                            b4b b4bVar5 = hqcVar6.c;
                                            b4b b4bVar6 = hqcVar6.b;
                                            float fFloatValue2 = ((Float) obj6).floatValue();
                                            float f5 = ti2Var8.a;
                                            float f6 = ti2Var8.b;
                                            float fT2 = zsk.t(fFloatValue2, f5, f6);
                                            if (hqcVar6.d() > 0 && (iD = hqcVar6.d() + 1) >= 0) {
                                                int i11 = 0;
                                                float fAbs2 = fT2;
                                                float f7 = fAbs2;
                                                while (true) {
                                                    float fW2 = tl8.w(f5, f6, i11 / (hqcVar6.d() + 1));
                                                    float f8 = fW2 - fT2;
                                                    if (Math.abs(f8) <= fAbs2) {
                                                        fAbs2 = Math.abs(f8);
                                                        f7 = fW2;
                                                    }
                                                    if (i11 != iD) {
                                                        i11++;
                                                    } else {
                                                        fT2 = f7;
                                                    }
                                                }
                                            }
                                            if (fT2 == b4bVar6.h()) {
                                                z6 = false;
                                            } else {
                                                long jD2 = uuf.d(fT2, b4bVar5.h());
                                                if (jD2 != uuf.d(b4bVar6.h(), b4bVar5.h())) {
                                                    gt5Var5.j(new vuf(jD2));
                                                }
                                                if (et5Var5 != null) {
                                                    et5Var5.b();
                                                }
                                            }
                                            break;
                                    }
                                    return Boolean.valueOf(z6);
                                }
                            }));
                            break;
                        default:
                            if (!z5) {
                                j8e.a(l8eVar);
                            }
                            final hqc hqcVar5 = hqcVar;
                            j8e.u(l8eVar, String.valueOf(ul8.R(hqcVar5.b.h() * 100.0f) / 100.0f));
                            final byte b9 = 1;
                            final ti2 ti2Var8 = ti2Var6;
                            final gt5 gt5Var4 = gt5Var2;
                            final et5 et5Var4 = et5Var;
                            l8eVar.b(u7e.i, new k4(null, new gt5() { // from class: nuf
                                /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
                                @Override // defpackage.gt5
                                public final Object j(Object obj6) {
                                    int iC;
                                    int iD;
                                    byte b10 = b9;
                                    boolean z6 = true;
                                    et5 et5Var5 = et5Var4;
                                    gt5 gt5Var5 = gt5Var4;
                                    hqc hqcVar6 = hqcVar5;
                                    ti2 ti2Var9 = ti2Var8;
                                    switch (b10) {
                                        case 0:
                                            b4b b4bVar3 = hqcVar6.b;
                                            b4b b4bVar4 = hqcVar6.c;
                                            float fFloatValue = ((Float) obj6).floatValue();
                                            float f = ti2Var9.a;
                                            float f2 = ti2Var9.b;
                                            float fT = zsk.t(fFloatValue, f, f2);
                                            if (hqcVar6.c() > 0 && (iC = hqcVar6.c() + 1) >= 0) {
                                                int i10 = 0;
                                                float fAbs = fT;
                                                float f3 = fAbs;
                                                while (true) {
                                                    float fW = tl8.w(f, f2, i10 / (hqcVar6.c() + 1));
                                                    float f4 = fW - fT;
                                                    if (Math.abs(f4) <= fAbs) {
                                                        fAbs = Math.abs(f4);
                                                        f3 = fW;
                                                    }
                                                    if (i10 != iC) {
                                                        i10++;
                                                    } else {
                                                        fT = f3;
                                                    }
                                                }
                                            }
                                            if (fT != b4bVar4.h()) {
                                                long jD = uuf.d(b4bVar3.h(), fT);
                                                if (jD != uuf.d(b4bVar3.h(), b4bVar4.h())) {
                                                    gt5Var5.j(new vuf(jD));
                                                }
                                                if (et5Var5 != null) {
                                                    et5Var5.b();
                                                }
                                            } else {
                                                z6 = false;
                                            }
                                            break;
                                        default:
                                            b4b b4bVar5 = hqcVar6.c;
                                            b4b b4bVar6 = hqcVar6.b;
                                            float fFloatValue2 = ((Float) obj6).floatValue();
                                            float f5 = ti2Var9.a;
                                            float f6 = ti2Var9.b;
                                            float fT2 = zsk.t(fFloatValue2, f5, f6);
                                            if (hqcVar6.d() > 0 && (iD = hqcVar6.d() + 1) >= 0) {
                                                int i11 = 0;
                                                float fAbs2 = fT2;
                                                float f7 = fAbs2;
                                                while (true) {
                                                    float fW2 = tl8.w(f5, f6, i11 / (hqcVar6.d() + 1));
                                                    float f8 = fW2 - fT2;
                                                    if (Math.abs(f8) <= fAbs2) {
                                                        fAbs2 = Math.abs(f8);
                                                        f7 = fW2;
                                                    }
                                                    if (i11 != iD) {
                                                        i11++;
                                                    } else {
                                                        fT2 = f7;
                                                    }
                                                }
                                            }
                                            if (fT2 == b4bVar6.h()) {
                                                z6 = false;
                                            } else {
                                                long jD2 = uuf.d(fT2, b4bVar5.h());
                                                if (jD2 != uuf.d(b4bVar6.h(), b4bVar5.h())) {
                                                    gt5Var5.j(new vuf(jD2));
                                                }
                                                if (et5Var5 != null) {
                                                    et5Var5.b();
                                                }
                                            }
                                            break;
                                    }
                                    return Boolean.valueOf(z6);
                                }
                            }));
                            break;
                    }
                    return woiVar;
                }
            }).K(sr9Var4), true, new j9c(b4bVar2.h(), ti2Var6, hqcVar.c()));
            zG = uu5Var.g(strA2);
            objT = uu5Var.T();
            if (zG) {
                objT = new b5f(strA2, b);
                uu5Var.t0(objT);
            } else {
                objT = new b5f(strA2, b);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB7 = a8e.b(sr9VarB6, true, (gt5) objT);
            float fH2 = b4bVar.h();
            z2 = z;
            rg1 rg1Var4 = rg1Var;
            c3aVar3 = c3aVar2;
            sr9 sr9VarG3 = wpa.g(ihk.j(sr9VarB7, new ruf(z2, ti2Var4, hqcVar.e(), false, b4bVar2.h(), gt5Var2, fH2, et5Var)), z2, c3aVar3);
            wa9 wa9VarC4 = tn1.c(rg1Var4, false);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarG3);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC4);
            tl8.P(e00Var2, uu5Var, scbVarM5);
            tb2.x(iHashCode5, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            hqcVar2 = hqcVar;
            cz2Var5 = cz2Var2;
            cz2Var5.g(hqcVar2, uu5Var, Integer.valueOf(i9 | ((i3 >> 21) & 112)));
            uu5Var.r(true);
            sr9 sr9VarM2 = f81.m(sr9Var3, gqc.u);
            wa9 wa9VarC5 = tn1.c(rg1Var4, false);
            int iHashCode6 = Long.hashCode(uu5Var.U);
            scb scbVarM6 = uu5Var.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarM2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC5);
            tl8.P(e00Var2, uu5Var, scbVarM6);
            tb2.x(iHashCode6, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF5);
            cz2Var4 = cz2Var3;
            cz2Var4.g(hqcVar2, uu5Var, Integer.valueOf(i9 | ((i3 >> 24) & 112)));
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            z2 = z;
            cz2Var4 = cz2Var3;
            hqcVar2 = hqcVar3;
            cz2Var5 = cz2Var2;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xa3(sr9Var, hqcVar2, z2, gt5Var, et5Var, c3aVar, c3aVar3, cz2Var, cz2Var5, cz2Var4, i);
        }
    }

    public static final long d(float f, float f2) {
        if (!(Float.isNaN(f) && Float.isNaN(f2)) && f > f2) {
            ds.g(lra.o("start(", f, ") must be <= endInclusive(", f2, ")"));
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static final void e(c3a c3aVar, sr9 sr9Var, guf gufVar, boolean z, long j, uu5 uu5Var, int i) {
        int i2;
        long jFloatToRawIntBits;
        uu5Var.k0(-1844845435);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.g(c3aVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(gufVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.f(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.h(false) ? 131072 : 65536;
        }
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new kzf();
                uu5Var.t0(objT);
            }
            kzf kzfVar = (kzf) objT;
            boolean z2 = (i2 & 14) == 4;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new sr1(c3aVar, kzfVar, null, (byte) 3);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, c3aVar);
            if (kzfVar.isEmpty()) {
                jFloatToRawIntBits = j;
            } else {
                float fB = ff4.b(j) / 2.0f;
                if ((2 & 1) != 0) {
                    fB = ff4.b(j);
                }
                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(ff4.a(j))) & 4294967295L);
            }
            sr9 sr9VarK = f81.k(ttf.q(sr9Var, ff4.b(j), ff4.a(j)), c3aVar);
            gmb.a.getClass();
            sr9 sr9VarI0 = aab.i0(sr9VarK, nal.j);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarI0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            ayc.k(uu5Var, v76.w(ttf.q(pr9.q, ff4.b(jFloatToRawIntBits), ff4.a(jFloatToRawIntBits)), z ? gufVar.a : gufVar.f, kje.b(6, uu5Var)));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new od(c3aVar, sr9Var, gufVar, z, j, i);
        }
    }

    public static final float f(float f, float f2, float f3) {
        float f4 = f2 - f;
        return zsk.t(f4 == 0.0f ? 0.0f : (f3 - f) / f4, 0.0f, 1.0f);
    }

    public static final float g(float f, float[] fArr, float f2, float f3) {
        if (fArr.length == 0) {
            return f;
        }
        int length = fArr.length - 1;
        int length2 = fArr.length;
        float f4 = Float.POSITIVE_INFINITY;
        float f5 = f;
        for (int i = 0; i < length2; i++) {
            double d = f2;
            float f6 = (float) ((((((double) f3) - d) * ((double) i)) / ((double) length)) + d);
            float fAbs = Math.abs(f6 - f);
            if (fAbs < f4) {
                f5 = f6;
                f4 = fAbs;
            }
        }
        return f5;
    }
}
