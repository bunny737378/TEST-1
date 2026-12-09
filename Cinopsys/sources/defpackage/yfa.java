package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yfa {
    public static final List a = bn1.O(new k3b(null, Integer.valueOf(R.string.filter_all)), new k3b(wh9.t, Integer.valueOf(R.string.comment_type_movie)), new k3b(wh9.u, Integer.valueOf(R.string.comment_type_show)), new k3b(wh9.v, Integer.valueOf(R.string.comment_type_season)), new k3b(wh9.w, Integer.valueOf(R.string.comment_type_episode)), new k3b(wh9.z, Integer.valueOf(R.string.search_result_type_person)));

    public static final void a(wh9 wh9Var, int i, float f, boolean z, String str, gt5 gt5Var, et5 et5Var, gt5 gt5Var2, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(56427472);
        int i3 = i2 | (uu5Var.e(wh9Var == null ? -1 : wh9Var.ordinal()) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.d(f) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | (uu5Var.g(str) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288) | (uu5Var.i(gt5Var2) ? 8388608 : 4194304) | (uu5Var.i(et5Var2) ? 67108864 : 33554432);
        if (uu5Var.Y(i3 & 1, (38347923 & i3) != 38347922)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = fk2.g(uu5Var);
            }
            ck5 ck5Var = (ck5) objT;
            e1g e1gVar = (e1g) uu5Var.k(x13.m);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z2 = (i3 & 7168) == 2048;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new o12(z, ck5Var, null, (byte) 3);
                uu5Var.t0(objT2);
            }
            int i4 = (i3 >> 9) & 14;
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.h(ttf.f(pr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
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
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new c7a((byte) 15);
                uu5Var.t0(objT3);
            }
            rn3.b(boolValueOf2, sr9VarF, (gt5) objT3, null, "notesSearchTransition", null, ul8.N(-1351873417, new wf0(str, gt5Var2, e1gVar, et5Var2, et5Var, ck5Var, gt5Var, i, f, wh9Var), uu5Var), uu5Var, i4 | 1597872, 40);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ufa(wh9Var, i, f, z, str, gt5Var, et5Var, gt5Var2, et5Var2, i2);
        }
    }

    public static final void b(mx6 mx6Var, wh9 wh9Var, do7 do7Var, float f, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, uu5 uu5Var, int i) {
        ee0 ee0Var;
        Object mfVar;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-11717387);
        int i2 = i | (uu5Var2.g(mx6Var) ? 4 : 2) | (uu5Var2.e(wh9Var == null ? -1 : wh9Var.ordinal()) ? 32 : 16) | (uu5Var2.g(do7Var) ? 256 : 128) | (uu5Var2.d(f) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192) | (uu5Var2.i(gt5Var2) ? 131072 : 65536) | (uu5Var2.i(gt5Var3) ? 1048576 : 524288);
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                if (wh9Var == null) {
                    objT = mx6Var;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : mx6Var) {
                        if (((bea) obj).b == wh9Var) {
                            arrayList.add(obj);
                        }
                    }
                    objT = arrayList;
                }
                uu5Var2.t0(objT);
            }
            List list = (List) objT;
            boolean zIsEmpty = list.isEmpty();
            pr9 pr9Var = pr9.q;
            if (zIsEmpty) {
                uu5Var2.i0(-1179801549);
                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, wa9VarC);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                String strD0 = ual.d0(R.string.no_notes_yet, uu5Var2);
                zk4 zk4Var = sl8.a;
                r4h.b(strD0, leg.H0(pr9Var, 32.0f, 0.0f, 2), ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 48, 0, 131064);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1179397619);
                sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                s1b s1bVar = new s1b(16.0f, 8.0f + f + 0.0f, 16.0f, 8.0f);
                ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                boolean zI = uu5Var2.i(list) | ((57344 & i2) == 16384) | ((458752 & i2) == 131072) | ((3670016 & i2) == 1048576);
                Object objT2 = uu5Var2.T();
                if (zI || objT2 == jy1Var) {
                    ee0Var = ee0Var2;
                    mfVar = new mf((byte) 23, gt5Var, list, gt5Var2, gt5Var3);
                    uu5Var2.t0(mfVar);
                } else {
                    mfVar = objT2;
                    ee0Var = ee0Var2;
                }
                gk7.b(sr9VarD2, do7Var, s1bVar, ee0Var, null, null, false, null, null, (gt5) mfVar, uu5Var2, ((i2 >> 3) & 112) | 24582, 0, 1000);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ra1(mx6Var, wh9Var, do7Var, f, gt5Var, gt5Var2, gt5Var3, i);
        }
    }

    public static final void c(et5 et5Var, gt5 gt5Var, ega egaVar, uu5 uu5Var, int i) {
        ega egaVar2;
        final ega egaVar3;
        Object next;
        ArrayList arrayList;
        String strC;
        boolean z;
        String strC2;
        String strName;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-638348152);
        int i2 = i | (uu5Var2.i(et5Var) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | 128;
        final byte b = 1;
        final byte b2 = 0;
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var2.d0();
            if ((i & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                egaVar3 = (ega) d26.R(r1d.a(ega.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var2.b0();
                egaVar3 = egaVar;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(egaVar3.h, uu5Var2);
            List list = a;
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((k3b) next).q != ((zfa) e4aVarB.getValue()).d);
            k3b k3bVar = (k3b) next;
            if (k3bVar == null) {
                k3bVar = (k3b) ql2.K0(list);
            }
            boolean zI = uu5Var2.i(egaVar3);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new gt5() { // from class: tfa
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                k3b k3bVar2 = (k3b) obj;
                                k3bVar2.getClass();
                                egaVar3.g((wh9) k3bVar2.q);
                                break;
                            default:
                                String str = (String) obj;
                                str.getClass();
                                ega egaVar4 = egaVar3;
                                bea beaVar = ((zfa) egaVar4.g.getValue()).g;
                                if (beaVar != null) {
                                    i53.A(e9e.r(egaVar4), null, null, new ii(beaVar, egaVar4, str, null, (byte) 15), 3);
                                }
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var2.t0(objT);
            }
            qx3 qx3VarH = mbc.h(list, k3bVar, (gt5) objT, uu5Var2);
            uu5Var2.i0(727768337);
            ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                wh9 wh9Var = (wh9) ((k3b) it2.next()).q;
                if (wh9Var == null || (strName = wh9Var.name()) == null) {
                    strName = "ALL";
                }
                uu5Var2.f0(-1293894473, strName);
                do7 do7VarA = fo7.a(0, 3, uu5Var2);
                uu5Var2.r(false);
                arrayList2.add(do7VarA);
            }
            uu5Var2.r(false);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(Boolean.TRUE);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            String str = ((zfa) e4aVarB.getValue()).f;
            boolean zI2 = uu5Var2.i(arrayList2) | uu5Var2.g(qx3VarH);
            Object objT3 = uu5Var2.T();
            if (zI2 || objT3 == jy1Var) {
                objT3 = new it7(arrayList2, qx3VarH, e4aVar, null, (byte) 26);
                arrayList = arrayList2;
                uu5Var2.t0(objT3);
            } else {
                arrayList = arrayList2;
            }
            jn4.h((ut5) objT3, uu5Var2, str);
            ea6 ea6VarQ = n86.q(uu5Var2);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarV = v76.v(ttf.d(pr9Var, 1.0f), aab.o0(uu5Var2), 0, 6);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            final ega egaVar4 = egaVar3;
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarV);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            yqd yqdVar = (yqd) arrayList.get(((c4b) qx3VarH.e.u).h());
            cz2 cz2VarN = ul8.N(520945424, new pm5(et5Var, (Object) qx3VarH, (Object) egaVar4, e4aVarB, (byte) 11), uu5Var2);
            sr9 sr9VarR = hoe.R(ttf.d(pr9Var, 1.0f));
            cz2 cz2VarN2 = ul8.N(-126976842, new rj1(qx3VarH, e4aVarB, arrayList, egaVar4, gt5Var), uu5Var2);
            uu5Var2 = uu5Var2;
            m26.b(ea6VarQ, yqdVar, cz2VarN, sr9VarR, cz2VarN2, uu5Var2, 24960);
            uu5Var2.r(true);
            bea beaVar = ((zfa) e4aVarB.getValue()).g;
            if (beaVar == null) {
                uu5Var2.i0(1089248531);
                z = false;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1089248532);
                String strG = k2a.G(beaVar, uu5Var2);
                if (strG == null) {
                    uu5Var2.i0(969208274);
                    uu5Var2.r(false);
                    strC = null;
                } else {
                    uu5Var2.i0(969208275);
                    strC = k2a.C(beaVar, uu5Var2) + " " + strG;
                    uu5Var2.r(false);
                }
                if (strC == null) {
                    uu5Var2.i0(31266326);
                    strC = k2a.C(beaVar, uu5Var2);
                } else {
                    uu5Var2.i0(31264094);
                }
                uu5Var2.r(false);
                String str2 = strC;
                String strD0 = ual.d0(R.string.my_note, uu5Var2);
                String str3 = beaVar.i;
                int i3 = ((zfa) e4aVarB.getValue()).h;
                boolean zI3 = uu5Var2.i(egaVar4);
                Object objT4 = uu5Var2.T();
                if (zI3 || objT4 == jy1Var) {
                    final byte b3 = 0;
                    objT4 = new et5() { // from class: vfa
                        @Override // defpackage.et5
                        public final Object b() {
                            Object value;
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            ega egaVar5 = egaVar4;
                            switch (b4) {
                                case 0:
                                    n5g n5gVar = egaVar5.g;
                                    do {
                                        value = n5gVar.getValue();
                                    } while (!n5gVar.i(value, zfa.a((zfa) value, null, null, null, false, null, null, 0, null, false, 959)));
                                    break;
                                default:
                                    bea beaVar2 = ((zfa) egaVar5.g.getValue()).g;
                                    if (beaVar2 != null) {
                                        i53.A(e9e.r(egaVar5), null, null, new bga(egaVar5, beaVar2, null, (byte) 1), 3);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT4);
                }
                et5 et5Var2 = (et5) objT4;
                boolean zI4 = uu5Var2.i(egaVar4);
                Object objT5 = uu5Var2.T();
                if (zI4 || objT5 == jy1Var) {
                    objT5 = new gt5() { // from class: tfa
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            byte b4 = b;
                            woi woiVar = woi.a;
                            switch (b4) {
                                case 0:
                                    k3b k3bVar2 = (k3b) obj;
                                    k3bVar2.getClass();
                                    egaVar4.g((wh9) k3bVar2.q);
                                    break;
                                default:
                                    String str4 = (String) obj;
                                    str4.getClass();
                                    ega egaVar5 = egaVar4;
                                    bea beaVar2 = ((zfa) egaVar5.g.getValue()).g;
                                    if (beaVar2 != null) {
                                        i53.A(e9e.r(egaVar5), null, null, new ii(beaVar2, egaVar5, str4, null, (byte) 15), 3);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT5);
                }
                gt5 gt5Var2 = (gt5) objT5;
                boolean zI5 = uu5Var2.i(egaVar4);
                Object objT6 = uu5Var2.T();
                if (zI5 || objT6 == jy1Var) {
                    objT6 = new et5() { // from class: vfa
                        @Override // defpackage.et5
                        public final Object b() {
                            Object value;
                            byte b4 = b;
                            woi woiVar = woi.a;
                            ega egaVar5 = egaVar4;
                            switch (b4) {
                                case 0:
                                    n5g n5gVar = egaVar5.g;
                                    do {
                                        value = n5gVar.getValue();
                                    } while (!n5gVar.i(value, zfa.a((zfa) value, null, null, null, false, null, null, 0, null, false, 959)));
                                    break;
                                default:
                                    bea beaVar2 = ((zfa) egaVar5.g.getValue()).g;
                                    if (beaVar2 != null) {
                                        i53.A(e9e.r(egaVar5), null, null, new bga(egaVar5, beaVar2, null, (byte) 1), 3);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT6);
                }
                yg7.k(strD0, str2, str3, false, false, i3, et5Var2, gt5Var2, (et5) objT6, uu5Var, 0, 24);
                uu5Var2 = uu5Var;
                z = false;
                uu5Var2.r(false);
            }
            bea beaVar2 = ((zfa) e4aVarB.getValue()).i;
            if (beaVar2 == null) {
                uu5Var2.i0(1089792271);
                uu5Var2.r(z);
            } else {
                uu5Var2.i0(1089792272);
                String strG2 = k2a.G(beaVar2, uu5Var2);
                if (strG2 == null) {
                    uu5Var2.i0(1398081097);
                    uu5Var2.r(z);
                    strC2 = null;
                } else {
                    uu5Var2.i0(1398081098);
                    strC2 = k2a.C(beaVar2, uu5Var2) + " " + strG2;
                    uu5Var2.r(z);
                }
                if (strC2 == null) {
                    uu5Var2.i0(1984763583);
                    strC2 = k2a.C(beaVar2, uu5Var2);
                } else {
                    uu5Var2.i0(1984761351);
                }
                uu5Var2.r(z);
                boolean z2 = ((zfa) e4aVarB.getValue()).j;
                String strD1 = ual.d0(R.string.delete_note_title, uu5Var2);
                String strE0 = ual.e0(R.string.delete_note_message, new Object[]{strC2}, uu5Var2);
                boolean zI6 = uu5Var2.i(egaVar4);
                Object objT7 = uu5Var2.T();
                if (zI6 || objT7 == jy1Var) {
                    ut7 ut7Var = new ut7(0, egaVar4, ega.class, "confirmDelete", "confirmDelete()V", 0, (byte) 17);
                    uu5Var2.t0(ut7Var);
                    objT7 = ut7Var;
                }
                et5 et5Var3 = (et5) ((fu5) objT7);
                boolean zI7 = uu5Var2.i(egaVar4);
                Object objT8 = uu5Var2.T();
                if (zI7 || objT8 == jy1Var) {
                    ut7 ut7Var2 = new ut7(0, egaVar4, ega.class, "dismissDelete", "dismissDelete()V", 0, (byte) 18);
                    uu5Var2.t0(ut7Var2);
                    objT8 = ut7Var2;
                }
                cz1.v(true, z2, strD1, strE0, et5Var3, (et5) ((fu5) objT8), null, null, uu5Var, 6, 192);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            egaVar2 = egaVar4;
        } else {
            uu5Var2.b0();
            egaVar2 = egaVar;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9(et5Var, gt5Var, (pzi) egaVar2, i, (byte) 11);
        }
    }
}
