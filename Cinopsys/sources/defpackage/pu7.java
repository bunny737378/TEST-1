package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pu7 {
    public static final float a = (4.5f + 4.0f) + 0.0f;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(mx6 mx6Var, String str, t8g t8gVar, et5 et5Var, sr9 sr9Var, int i, int i2, mx6 mx6Var2, mx6 mx6Var3, mx6 mx6Var4, Integer num, gt5 gt5Var, float f, uu5 uu5Var, int i3) {
        sr9 sr9Var2;
        int i4;
        float f2;
        int i5;
        int iB;
        sr9 sr9Var3;
        float f3;
        float f4;
        boolean z;
        sr9 sr9VarD;
        boolean z2;
        mx6Var.getClass();
        t8gVar.getClass();
        uu5Var.k0(-990484866);
        int i6 = i3 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | 24576 | (uu5Var.e(i) ? 131072 : 65536) | 524288 | (uu5Var.g(mx6Var2) ? 8388608 : 4194304) | (uu5Var.g(mx6Var3) ? 67108864 : 33554432) | (uu5Var.g(mx6Var4) ? 536870912 : 268435456);
        int i7 = (uu5Var.g(num) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | 384;
        if (uu5Var.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 147) == 146) ? false : true)) {
            uu5Var.d0();
            int i8 = i3 & 1;
            pr9 pr9Var = pr9.q;
            if (i8 == 0 || uu5Var.D()) {
                i5 = i6 & (-3670017);
                iB = ((k0) mx6Var).b() - 1;
                sr9Var3 = pr9Var;
                f3 = 88.0f;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                f3 = f;
                i5 = i6 & (-3670017);
                iB = i2;
            }
            uu5Var.s();
            egc egcVar = sl8.a;
            int i9 = iB;
            cn2 cn2Var = ((pl8) uu5Var.k(egcVar)).a;
            c5h c5hVarS = zsk.S(0, 1, uu5Var);
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(egcVar)).b.o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
            dv7 dv7Var = new dv7(c5hVarS, t5hVarA, t5h.a(((pl8) uu5Var.k(egcVar)).b.o, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), cn2Var.q, cn2Var.s);
            w04 w04Var = (w04) uu5Var.k(x13.e);
            int i10 = i5;
            boolean zG = uu5Var.g(c5hVarS) | uu5Var.g(t5hVarA) | uu5Var.g(w04Var) | ((29360128 & i10) == 8388608) | ((234881024 & i10) == 67108864);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                ArrayList arrayListG1 = ql2.g1(ql2.f1(mx6Var2, mx6Var3), "0");
                ArrayList arrayList = new ArrayList();
                int size = arrayListG1.size();
                int i11 = 0;
                while (i11 < size) {
                    int i12 = size;
                    Object obj2 = arrayListG1.get(i11);
                    i11++;
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                    size = i12;
                }
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    w46.b();
                    return;
                }
                String str2 = (String) it.next();
                c5h c5hVar = dv7Var.a;
                t5h t5hVar = dv7Var.b;
                int i13 = (int) (c5h.a(c5hVar, str2, t5hVar, false, 0, 0L, null, null, 2044).c & 4294967295L);
                while (it.hasNext()) {
                    int i14 = (int) (c5h.a(dv7Var.a, (String) it.next(), t5hVar, false, 0, 0L, null, null, 2044).c & 4294967295L);
                    if (i13 < i14) {
                        i13 = i14;
                    }
                }
                f4 = f3;
                Object ju7Var = new ju7(i13, w04Var.y0(a), w04Var.y0(4.0f), w04Var.y0(f4));
                uu5Var.t0(ju7Var);
                objT = ju7Var;
            } else {
                f4 = f3;
            }
            ju7 ju7Var2 = (ju7) objT;
            float f5 = f4;
            Object qu7Var = new qu7(mx6Var, i, i9, mx6Var2, mx6Var3);
            e4a e4aVarN = tl8.N(num, uu5Var);
            e4a e4aVarN2 = tl8.N(gt5Var, uu5Var);
            float fK0 = w04Var.k0((ju7Var2.e * 2.0f) + ju7Var2.d + ju7Var2.a + ju7Var2.c);
            eh7 eh7Var = (eh7) uu5Var.k(x13.j);
            boolean z3 = gt5Var != null;
            k0 k0Var = (k0) mx6Var;
            int iB2 = k0Var.b();
            if (!z3 || iB2 == 0 || i < iB2) {
                z = true;
                sr9VarD = pr9Var;
            } else {
                mu7 mu7Var = new mu7(iB2, i, eh7Var, (byte) 0);
                z = true;
                sr9VarD = rjg.d(rjg.d(pr9Var, new Object[]{Integer.valueOf(iB2), Integer.valueOf(i), eh7Var}, new ou7(mu7Var, e4aVarN2, e4aVarN, (byte) 0)), new Object[]{Integer.valueOf(iB2), Integer.valueOf(i), eh7Var}, new ou7(mu7Var, e4aVarN, e4aVarN2, (byte) 1));
            }
            sr9 sr9VarK = ttf.h(ttf.f(sr9Var3, 1.0f), fK0).K(sr9VarD);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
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
            yn1 yn1Var = yn1.a;
            sr9 sr9VarB = yn1Var.b(pr9Var);
            boolean z4 = (i10 & 112) == 32 ? z : false;
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == obj) {
                objT2 = new bf6(str, (byte) 6);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(sr9VarB, (gt5) objT2);
            boolean zI = uu5Var.i(qu7Var) | uu5Var.g(ju7Var2) | uu5Var.g(dv7Var) | ((i10 & 896) == 256) | ((i10 & 7168) == 2048) | uu5Var.g(e4aVarN);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                z2 = true;
                Object t9Var = new t9(qu7Var, ju7Var2, dv7Var, t8gVar, et5Var, e4aVarN, (byte) 9);
                uu5Var.t0(t9Var);
                objT3 = t9Var;
            } else {
                z2 = true;
            }
            ayc.k(uu5Var, bv3.s(sr9VarA, (gt5) objT3));
            if (((k0) mx6Var4).b() != k0Var.b() || mx6Var.isEmpty()) {
                uu5Var.i0(-464945154);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-465046059);
                int i15 = i7 << 6;
                b(mx6Var4, i, num, gt5Var, yn1Var.b(pr9Var), uu5Var, ((i10 >> 27) & 14) | ((i10 >> 12) & 112) | (i15 & 896) | (i15 & 7168));
                uu5Var.r(false);
            }
            uu5Var.r(z2);
            i4 = i9;
            sr9Var2 = sr9Var3;
            f2 = f5;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            i4 = i2;
            f2 = f;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu7(mx6Var, str, t8gVar, et5Var, sr9Var2, i, i4, mx6Var2, mx6Var3, mx6Var4, num, gt5Var, f2, i3);
        }
    }

    public static final void b(mx6 mx6Var, int i, Integer num, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        int i3;
        sr9 sr9VarB;
        Object obj = gt5Var;
        uu5Var.k0(1111841241);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(mx6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.e(i) ? 32 : 16;
        }
        Integer num2 = num;
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.g(num2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.i(obj) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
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
            uu5Var.i0(1402543630);
            int i4 = 0;
            while (i4 < i) {
                String str = (String) ql2.N0(i4, mx6Var);
                sr9 sr9Var2 = pr9.q;
                if (str != null) {
                    sr9VarB = a8e.b(wpa.h(sr9Var2, obj != null, 2), false, new rn2(str, gt5Var, i4, num2, (byte) 1));
                } else {
                    sr9VarB = null;
                }
                sr9 sr9VarC = ttf.c(new xj7(1.0f, true), 1.0f);
                if (sr9VarB != null) {
                    sr9Var2 = sr9VarB;
                }
                tn1.a(0, uu5Var, sr9VarC.K(sr9Var2));
                i4++;
                num2 = num;
                obj = gt5Var;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w9(mx6Var, i, num, gt5Var, sr9Var, i2, (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final av7 c(mx6 mx6Var, int i, tu7 tu7Var, int i2, Integer num, yj0 yj0Var, cv7 cv7Var, b1d b1dVar, float f) {
        List list;
        b1d b1dVar2;
        float fFloatValue;
        List list2;
        b1d b1dVarD;
        List list3;
        b1d b1dVarD2;
        ysf ysfVar;
        rma rmaVar;
        int i3 = i;
        float f2 = cv7Var.c;
        float f3 = tu7Var.a;
        float f4 = tu7Var.b;
        if (i3 <= 0) {
            list = mp4.q;
            b1dVar2 = null;
        } else {
            Float fV0 = ql2.V0(mx6Var);
            float f5 = 0.0f;
            if (fV0 == null || fV0.floatValue() <= 0.0f) {
                fV0 = null;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
            int i4 = 0;
            for (Object obj : mx6Var) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    bn1.b0();
                    throw null;
                }
                float fFloatValue2 = ((Number) obj).floatValue();
                if (fV0 == null) {
                    fFloatValue = f;
                } else {
                    if (fFloatValue2 < f5) {
                        fFloatValue2 = f5;
                    }
                    fFloatValue = f - ((f - f4) * (fFloatValue2 / fV0.floatValue()));
                }
                arrayList.add(new rma((((long) Float.floatToRawIntBits(((i4 + 0.5f) * f3) / i3)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue)) & 4294967295L)));
                i3 = i;
                f4 = f4;
                i4 = i5;
                f5 = 0.0f;
            }
            list = arrayList;
            b1dVar2 = null;
        }
        rma rmaVar2 = (rma) ql2.N0(i2, list);
        b1d b1dVarF = rmaVar2 != null ? qgl.f(f2, rmaVar2.a) : b1dVar2;
        b1d b1dVarF2 = (num == null || (rmaVar = (rma) ql2.N0(num.intValue(), list)) == null) ? b1dVar2 : qgl.f(f2, rmaVar.a);
        ysf ysfVar2 = (ysf) yj0Var.j(Integer.valueOf(i2));
        if (ysfVar2 != null) {
            long j = ysfVar2.a;
            List listP = bn1.P(b1dVarF2);
            list2 = list;
            b1dVarD = d(list2, i2, j, b1dVar, cv7Var, listP);
        } else {
            list2 = list;
            b1dVarD = b1dVar2;
        }
        if (num == null || (ysfVar = (ysf) yj0Var.j(num)) == null) {
            list3 = list2;
            b1dVarD2 = b1dVar2;
        } else {
            long j2 = ysfVar.a;
            list3 = list2;
            b1dVarD2 = d(list3, num.intValue(), j2, b1dVar, cv7Var, ze0.M0(new b1d[]{b1dVarF, b1dVarD}));
        }
        return new av7(list3, jk8.b0(ze0.M0(new k3b[]{b1dVarD != null ? new k3b(Integer.valueOf(i2), b1dVarD) : b1dVar2, b1dVarD2 != null ? new k3b(num, b1dVarD2) : b1dVar2})), f);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:31:0x0100  */
    /* JADX WARN: Code duplicated, block: B:32:0x0111  */
    /* JADX WARN: Code duplicated, block: B:36:0x012b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0145 A[LOOP:2: B:37:0x0143->B:38:0x0145, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0373  */
    /* JADX WARN: Code duplicated, block: B:83:0x0384 A[LOOP:1: B:34:0x0125->B:83:0x0384, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0383 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x037b A[SYNTHETIC] */
    public static final b1d d(List list, int i, long j, b1d b1dVar, cv7 cv7Var, List list2) {
        long j2;
        b1d b1dVar2;
        boolean z;
        float f;
        char c;
        long j3;
        float fIntBitsToFloat;
        int i2;
        ArrayList arrayList;
        int i3;
        Iterator it;
        char c2;
        float fIntBitsToFloat2;
        float fIntBitsToFloat3;
        List listO;
        Iterator it2;
        float fFloatValue;
        ArrayList arrayList2;
        int size;
        int i4;
        int size2;
        int i5;
        Iterator it3;
        Object obj;
        b1d b1dVar3;
        b1d b1dVar4;
        k3b k3bVar;
        float fFloatValue2;
        float fIntBitsToFloat4;
        float f2;
        List list3 = list;
        long j4 = j;
        float f3 = cv7Var.a;
        float fIntBitsToFloat5 = cv7Var.d;
        rma rmaVar = (rma) ql2.N0(i, list3);
        if (rmaVar == null) {
            return null;
        }
        long j5 = rmaVar.a;
        if (i > 0) {
            b1dVar2 = null;
            j2 = 4294967295L;
            z = Float.intBitsToFloat((int) (((rma) list3.get(i + (-1))).a & 4294967295L)) < Float.intBitsToFloat((int) (j5 & 4294967295L));
            if (i == list3.size() - 1) {
                f = 2.0f;
                c = ' ';
                fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) + fIntBitsToFloat5;
                fIntBitsToFloat5 = Float.intBitsToFloat((int) (j4 >> 32));
            } else {
                f = 2.0f;
                c = ' ';
                j3 = j5 >> 32;
                if (i == 0) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) j3);
                } else {
                    fIntBitsToFloat = Float.intBitsToFloat((int) j3);
                    fIntBitsToFloat5 = Float.intBitsToFloat((int) (j4 >> 32)) / 2.0f;
                }
            }
            i2 = (int) (j4 >> c);
            List listY1 = ql2.y1(ql2.C1(bn1.O(Float.valueOf(fIntBitsToFloat - fIntBitsToFloat5), Float.valueOf(Float.intBitsToFloat((int) (j5 >> c)) - (Float.intBitsToFloat(i2) / f)))));
            i3 = 10;
            float f4 = f;
            arrayList = new ArrayList(rl2.t0(listY1, 10));
            it = listY1.iterator();
            while (it.hasNext()) {
                fFloatValue2 = ((Number) it.next()).floatValue();
                char c3 = c;
                fIntBitsToFloat4 = b1dVar.c - Float.intBitsToFloat(i2);
                if (fFloatValue2 > fIntBitsToFloat4) {
                    fFloatValue2 = fIntBitsToFloat4;
                }
                f2 = b1dVar.a;
                if (fFloatValue2 < f2) {
                    fFloatValue2 = f2;
                }
                arrayList.add(Float.valueOf(fFloatValue2));
                c = c3;
            }
            c2 = c;
            int i6 = (int) (j5 & j2);
            fIntBitsToFloat2 = Float.intBitsToFloat(i6) + f3;
            fIntBitsToFloat3 = (Float.intBitsToFloat(i6) - f3) - Float.intBitsToFloat((int) (j4 & j2));
            if (z) {
                listO = bn1.O(Float.valueOf(fIntBitsToFloat2), Float.valueOf(fIntBitsToFloat3));
            } else {
                listO = bn1.O(Float.valueOf(fIntBitsToFloat3), Float.valueOf(fIntBitsToFloat2));
            }
            it2 = listO.iterator();
            while (it2.hasNext()) {
                fFloatValue = ((Number) it2.next()).floatValue();
                arrayList2 = new ArrayList(rl2.t0(arrayList, i3));
                size = arrayList.size();
                i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    arrayList2.add(qgl.g((((long) Float.floatToRawIntBits(((Number) obj2).floatValue())) << c2) | (((long) Float.floatToRawIntBits(fFloatValue)) & j2), j4));
                }
                size2 = arrayList2.size();
                i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        it3 = it2;
                        obj = b1dVar2;
                        break;
                    }
                    obj = arrayList2.get(i5);
                    i5++;
                    b1dVar4 = (b1d) obj;
                    if (b1dVar4.b < b1dVar.b && b1dVar4.d <= b1dVar.d) {
                        b1d b1dVarH = b1dVar4.h(cv7Var.b);
                        List listQ1 = ql2.q1(list3, 1);
                        List<k3b> listG1 = ql2.G1(list3);
                        ArrayList arrayList3 = new ArrayList();
                        for (k3b k3bVar2 : listG1) {
                            Iterator it4 = it2;
                            long j6 = ((rma) k3bVar2.q).a;
                            long j7 = ((rma) k3bVar2.t).a;
                            int i7 = (int) (j6 >> c2);
                            int i8 = (int) (j7 >> c2);
                            float fIntBitsToFloat6 = (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7)) / f4;
                            u47 u47Var = new u47(1, 12, 1);
                            ArrayList arrayList4 = new ArrayList(rl2.t0(u47Var, 10));
                            Iterator it5 = u47Var.iterator();
                            while (true) {
                                t47 t47Var = (t47) it5;
                                if (t47Var.u) {
                                    float fNextInt = t47Var.nextInt() / 12.0f;
                                    float f5 = 1.0f - fNextInt;
                                    float f6 = f5 * f5 * f5;
                                    float f7 = 3.0f * f5;
                                    float f8 = f5 * f7 * fNextInt;
                                    float f9 = f7 * fNextInt * fNextInt;
                                    float f10 = fNextInt * fNextInt * fNextInt;
                                    arrayList4.add(new rma((((long) Float.floatToRawIntBits((Float.intBitsToFloat(i8) * f10) + (((f8 + f9) * fIntBitsToFloat6) + (Float.intBitsToFloat(i7) * f6)))) << c2) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (j7 & j2)) * (f9 + f10)) + (Float.intBitsToFloat((int) (j6 & j2)) * (f6 + f8)))) & j2)));
                                    it5 = it5;
                                }
                            }
                            vl2.x0(arrayList3, arrayList4);
                            it2 = it4;
                        }
                        it3 = it2;
                        List listG2 = ql2.G1(ql2.f1(listQ1, arrayList3));
                        if (!listG2.isEmpty()) {
                            Iterator it6 = listG2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    k3b k3bVar3 = (k3b) it6.next();
                                    long j8 = ((rma) k3bVar3.q).a;
                                    long j9 = ((rma) k3bVar3.t).a;
                                    Iterator it7 = it6;
                                    int i9 = (int) (j8 >> c2);
                                    int i10 = (int) (j9 >> c2);
                                    float fMax = Math.max(Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), b1dVarH.a);
                                    float fMin = Math.min(Math.max(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10)), b1dVarH.c);
                                    if (fMax <= fMin) {
                                        if (Float.intBitsToFloat(i9) == Float.intBitsToFloat(i10)) {
                                            k3bVar = new k3b(Float.valueOf(Float.intBitsToFloat((int) (j8 & j2))), Float.valueOf(Float.intBitsToFloat((int) (j9 & j2))));
                                        } else {
                                            int i11 = (int) (j8 & j2);
                                            float fIntBitsToFloat7 = (Float.intBitsToFloat((int) (j9 & j2)) - Float.intBitsToFloat(i11)) / (Float.intBitsToFloat(i10) - Float.intBitsToFloat(i9));
                                            k3bVar = new k3b(Float.valueOf(((fMax - Float.intBitsToFloat(i9)) * fIntBitsToFloat7) + Float.intBitsToFloat(i11)), Float.valueOf(((fMin - Float.intBitsToFloat(i9)) * fIntBitsToFloat7) + Float.intBitsToFloat(i11)));
                                        }
                                        float fFloatValue3 = ((Number) k3bVar.q).floatValue();
                                        float fFloatValue4 = ((Number) k3bVar.t).floatValue();
                                        if (Math.max(fFloatValue3, fFloatValue4) < b1dVarH.b || Math.min(fFloatValue3, fFloatValue4) > b1dVarH.d) {
                                        }
                                    }
                                    it6 = it7;
                                }
                            }
                        }
                        if (list2.isEmpty()) {
                            break;
                        }
                        Iterator it8 = list2.iterator();
                        do {
                            if (!it8.hasNext()) {
                                break;
                            }
                        } while (!((b1d) it8.next()).k(b1dVar4));
                    } else {
                        it3 = it2;
                    }
                    list3 = list;
                    it2 = it3;
                }
                b1dVar3 = (b1d) obj;
                if (b1dVar3 != null) {
                    return b1dVar3;
                }
                list3 = list;
                j4 = j;
                it2 = it3;
                i3 = 10;
            }
            return b1dVar2;
        }
        j2 = 4294967295L;
        b1dVar2 = null;
        if (i == list3.size() - 1) {
            f = 2.0f;
            c = ' ';
            fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) + fIntBitsToFloat5;
            fIntBitsToFloat5 = Float.intBitsToFloat((int) (j4 >> 32));
        } else {
            f = 2.0f;
            c = ' ';
            j3 = j5 >> 32;
            if (i == 0) {
                fIntBitsToFloat = Float.intBitsToFloat((int) j3);
            } else {
                fIntBitsToFloat = Float.intBitsToFloat((int) j3);
                fIntBitsToFloat5 = Float.intBitsToFloat((int) (j4 >> 32)) / 2.0f;
            }
        }
        i2 = (int) (j4 >> c);
        List listY2 = ql2.y1(ql2.C1(bn1.O(Float.valueOf(fIntBitsToFloat - fIntBitsToFloat5), Float.valueOf(Float.intBitsToFloat((int) (j5 >> c)) - (Float.intBitsToFloat(i2) / f)))));
        i3 = 10;
        float f11 = f;
        arrayList = new ArrayList(rl2.t0(listY2, 10));
        it = listY2.iterator();
        while (it.hasNext()) {
            fFloatValue2 = ((Number) it.next()).floatValue();
            char c4 = c;
            fIntBitsToFloat4 = b1dVar.c - Float.intBitsToFloat(i2);
            if (fFloatValue2 > fIntBitsToFloat4) {
                fFloatValue2 = fIntBitsToFloat4;
            }
            f2 = b1dVar.a;
            if (fFloatValue2 < f2) {
                fFloatValue2 = f2;
            }
            arrayList.add(Float.valueOf(fFloatValue2));
            c = c4;
        }
        c2 = c;
        int i12 = (int) (j5 & j2);
        fIntBitsToFloat2 = Float.intBitsToFloat(i12) + f3;
        fIntBitsToFloat3 = (Float.intBitsToFloat(i12) - f3) - Float.intBitsToFloat((int) (j4 & j2));
        if (z) {
            listO = bn1.O(Float.valueOf(fIntBitsToFloat2), Float.valueOf(fIntBitsToFloat3));
        } else {
            listO = bn1.O(Float.valueOf(fIntBitsToFloat3), Float.valueOf(fIntBitsToFloat2));
        }
        it2 = listO.iterator();
        while (it2.hasNext()) {
            fFloatValue = ((Number) it2.next()).floatValue();
            arrayList2 = new ArrayList(rl2.t0(arrayList, i3));
            size = arrayList.size();
            i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList.get(i4);
                i4++;
                arrayList2.add(qgl.g((((long) Float.floatToRawIntBits(((Number) obj3).floatValue())) << c2) | (((long) Float.floatToRawIntBits(fFloatValue)) & j2), j4));
            }
            size2 = arrayList2.size();
            i5 = 0;
            while (true) {
                if (i5 < size2) {
                    it3 = it2;
                    obj = b1dVar2;
                    break;
                }
                obj = arrayList2.get(i5);
                i5++;
                b1dVar4 = (b1d) obj;
                if (b1dVar4.b < b1dVar.b) {
                    it3 = it2;
                } else {
                    it3 = it2;
                }
                list3 = list;
                it2 = it3;
            }
            b1dVar3 = (b1d) obj;
            if (b1dVar3 != null) {
                return b1dVar3;
            }
            list3 = list;
            j4 = j;
            it2 = it3;
            i3 = 10;
        }
        return b1dVar2;
    }
}
