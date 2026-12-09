package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class mhf {
    public final ha7 a;

    public mhf(ha7 ha7Var) {
        ha7Var.getClass();
        this.a = ha7Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    public static ogf b(pcf pcfVar, d3j d3jVar, String str) {
        obf obfVarA;
        Long lG;
        String strValueOf;
        String strZ;
        cea ceaVar;
        String strA;
        vkf vkfVarA;
        String strA2;
        scf scfVarD = pcfVar.d();
        if (scfVarD == null || (obfVarA = scfVarD.a()) == null || (lG = obfVarA.g()) == null || (strValueOf = String.valueOf(lG.longValue())) == null) {
            return null;
        }
        String strI = obfVarA.i();
        Integer numG0 = strI != null ? edg.G0(10, strI) : null;
        String strD = obfVarA.d();
        String strH = obfVarA.h();
        String strF = scfVarD.f();
        String str2 = (strF == null || (strA2 = wl6.a(strF)) == null) ? "Unknown" : strA2;
        Integer numG = scfVarD.g();
        Integer numG2 = pcfVar.g();
        String strB = pcfVar.b();
        if (strB != null) {
            gu3 gu3Var = gu3.a;
            strZ = gu3.z(strB);
        } else {
            strZ = null;
        }
        String strA3 = str == null ? pcfVar.a() : str;
        String strE = pcfVar.e();
        Integer numE = scfVarD.e();
        zkf zkfVarC = scfVarD.c();
        n0a n0aVar = new n0a(strValueOf, numG0, strD, strH, str2, numG, d3jVar, numG2, (Double) null, strZ, strA3, strE, 0L, numE, (zkfVarC == null || (vkfVarA = zkfVarC.a()) == null) ? null : vkfVarA.a(), scfVarD.d(), (Long) null, 0, false, false, 1974785);
        iff iffVarC = pcfVar.c();
        if (iffVarC == null) {
            ceaVar = null;
        } else {
            if (!iffVarC.a()) {
                iffVarC = null;
            }
            if (iffVarC != null) {
                wh9 wh9Var = wh9.t;
                String strB2 = iffVarC.b();
                strB2.getClass();
                ceaVar = new cea(0L, null, wh9Var, strValueOf, 0, 0, wl6.a(strB2), null, null, 0L, 947);
                strValueOf = strValueOf;
            } else {
                ceaVar = null;
            }
        }
        String strI2 = obfVarA.i();
        Integer numG1 = strI2 != null ? edg.G0(10, strI2) : null;
        String strD2 = obfVarA.d();
        wh9 wh9Var2 = wh9.t;
        String strF2 = scfVarD.f();
        return new ogf(n0aVar, new rb9(strValueOf, numG1, strD2, null, wh9Var2, (strF2 == null || (strA = wl6.a(strF2)) == null) ? "Unknown" : strA, scfVarD.g(), null, null, scfVarD.d(), null, c6e.Y(yaf.t, scfVarD.b(), zaf.t), null, scfVarD.e(), null, null, null, 0L, 764689), ceaVar, pcfVar.c() != null);
    }

    public final String a(obf obfVar) {
        zi8 zi8Var = new zi8();
        String strF = obfVar.f();
        if (strF != null) {
        }
        String strA = obfVar.a();
        if (strA != null) {
        }
        String strB = obfVar.b();
        if (strB != null) {
        }
        String strE = obfVar.e();
        if (strE != null) {
        }
        String strC = obfVar.c();
        if (strC != null) {
            zi8Var.put("crunchyroll", strC);
        }
        zi8 zi8VarB = zi8Var.b();
        if (zi8VarB.isEmpty()) {
            return null;
        }
        ocg ocgVar = ocg.a;
        return this.a.c(new aw7(ocgVar, ocgVar), zi8VarB);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0272  */
    /* JADX WARN: Code duplicated, block: B:102:0x027d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0294  */
    /* JADX WARN: Code duplicated, block: B:109:0x02be  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x032b  */
    /* JADX WARN: Code duplicated, block: B:132:0x032f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0340  */
    /* JADX WARN: Code duplicated, block: B:136:0x0345  */
    /* JADX WARN: Code duplicated, block: B:138:0x0349  */
    /* JADX WARN: Code duplicated, block: B:141:0x0386  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:147:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:155:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:157:0x0412  */
    /* JADX WARN: Code duplicated, block: B:158:0x0418  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:209:0x0522  */
    /* JADX WARN: Code duplicated, block: B:232:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x03b2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x041c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x026e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:86:0x0247. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public final enf c(cdf cdfVar, String str, boolean z, String str2, boolean z2) {
        obf obfVarB;
        Long lG;
        String strValueOf;
        String strZ;
        int i;
        ArrayList arrayList;
        int size;
        int i2;
        List list;
        int iIntValue;
        int iIntValue2;
        String str3;
        ux4 ux4Var;
        ArrayList arrayList2;
        ux4 ux4Var2;
        String strD;
        String strC;
        int i3;
        k3b k3bVar;
        Integer numL;
        int iIntValue3;
        int size2;
        int i4;
        int iIntValue4;
        String str4;
        ol8 ol8VarO;
        Integer numH0;
        Integer numH1;
        long jA;
        cea ceaVar;
        String strA;
        vkf vkfVarA;
        String strA2;
        str.getClass();
        fdf fdfVarF = cdfVar.f();
        if (fdfVarF == null || (obfVarB = fdfVarF.b()) == null || (lG = obfVarB.g()) == null || (strValueOf = String.valueOf(lG.longValue())) == null) {
            return null;
        }
        String strI = obfVarB.i();
        int i5 = 10;
        Integer numG0 = strI != null ? edg.G0(10, strI) : null;
        String strD2 = obfVarB.d();
        String strJ = obfVarB.j();
        Integer numG1 = strJ != null ? edg.G0(10, strJ) : null;
        String strH = obfVarB.h();
        String strF = fdfVarF.f();
        String str5 = (strF == null || (strA2 = wl6.a(strF)) == null) ? "Unknown" : strA2;
        Integer numH = fdfVarF.h();
        String strA3 = fdfVarF.a();
        Integer numK = cdfVar.k();
        Integer numG = fdfVarF.g();
        if (numG == null) {
            numG = cdfVar.j();
        }
        Integer num = numG;
        Integer numL2 = cdfVar.l();
        String strD3 = cdfVar.d();
        if (strD3 != null) {
            gu3 gu3Var = gu3.a;
            strZ = gu3.z(strD3);
        } else {
            strZ = null;
        }
        String strA4 = str2 == null ? cdfVar.a() : str2;
        String strG = cdfVar.g();
        zkf zkfVarD = fdfVarF.d();
        cze czeVar = new cze(strValueOf, numG0, strD2, numG1, strH, str5, numH, strA3, z2, z, numK, null, num, numL2, 0, strZ, strA4, strG, null, 0L, null, null, (zkfVarD == null || (vkfVarA = zkfVarD.a()) == null) ? null : vkfVarA.a(), 0, fdfVarF.e(), cdfVar.b(), a(obfVarB), false, 394861697, 3);
        List listH = cdfVar.h();
        mp4 mp4Var = mp4.q;
        if (listH == null) {
            listH = mp4Var;
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(listH, 10));
        Iterator it = listH.iterator();
        while (true) {
            int size3 = 0;
            if (!it.hasNext()) {
                break;
            }
            zcf zcfVar = (zcf) it.next();
            ArrayList arrayList4 = arrayList3;
            int iB = zcfVar.b();
            List listA = zcfVar.a();
            if (listA != null) {
                size3 = listA.size();
            }
            String str6 = strValueOf;
            strValueOf = str6;
            arrayList4.add(new xzd(0L, str6, iB, null, null, Integer.valueOf(size3), null, false, null, null, null, null, null, 32729));
            arrayList3 = arrayList4;
        }
        ArrayList arrayList5 = arrayList3;
        List<zcf> listH2 = cdfVar.h();
        if (listH2 == null) {
            listH2 = mp4Var;
        }
        ArrayList arrayList6 = new ArrayList();
        for (zcf zcfVar2 : listH2) {
            List<ibf> listA2 = zcfVar2.a();
            if (listA2 == null) {
                listA2 = mp4Var;
            }
            ArrayList arrayList7 = new ArrayList(rl2.t0(listA2, i5));
            for (ibf ibfVar : listA2) {
                ArrayList arrayList8 = arrayList7;
                int iB2 = zcfVar2.b();
                int iB3 = ibfVar.b();
                lbf lbfVarA = ibfVar.a();
                arrayList8.add(new lv4(strValueOf, iB2, iB3, null, null, null, null, null, false, null, null, null, null, null, null, 0, null, lbfVarA != null ? lbfVarA.a() : null, null, 3932145));
                arrayList7 = arrayList8;
                fdfVarF = fdfVarF;
            }
            vl2.x0(arrayList6, arrayList7);
            fdfVarF = fdfVarF;
            i5 = 10;
        }
        fdf fdfVar = fdfVarF;
        List<zcf> listH3 = cdfVar.h();
        if (listH3 == null) {
            listH3 = mp4Var;
        }
        ArrayList arrayList9 = new ArrayList();
        for (zcf zcfVar3 : listH3) {
            List<ibf> listA3 = zcfVar3.a();
            if (listA3 == null) {
                listA3 = mp4Var;
            }
            ArrayList arrayList10 = new ArrayList(rl2.t0(listA3, 10));
            for (ibf ibfVar2 : listA3) {
                arrayList10.add(new iji(Integer.valueOf(zcfVar3.b()), Integer.valueOf(ibfVar2.b()), ibfVar2.c()));
            }
            vl2.x0(arrayList9, arrayList10);
        }
        if (!arrayList9.isEmpty()) {
            switch (str.hashCode()) {
                case -1402931637:
                    i = 0;
                    if (str.equals("completed")) {
                        String strD4 = cdfVar.d();
                        if (strD4 == null) {
                            gu3 gu3Var2 = gu3.a;
                            strD4 = gu3.B();
                        }
                        arrayList2 = new ArrayList();
                        int size4 = arrayList9.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            Object obj = arrayList9.get(i6);
                            i6++;
                            iji ijiVar = (iji) obj;
                            int iIntValue5 = ((Number) ijiVar.q).intValue();
                            int iIntValue6 = ((Number) ijiVar.t).intValue();
                            String str7 = (String) ijiVar.u;
                            if (iIntValue5 == 0 && str7 == null) {
                                ux4Var2 = null;
                            } else {
                                if (str7 == null) {
                                    str7 = strD4;
                                }
                                ux4Var2 = new ux4(strValueOf, iIntValue5, iIntValue6, str7);
                            }
                            if (ux4Var2 != null) {
                                arrayList2.add(ux4Var2);
                            }
                        }
                        list = arrayList2;
                    } else {
                        arrayList = new ArrayList();
                        size = arrayList9.size();
                        i2 = i;
                        while (i2 < size) {
                            Object obj2 = arrayList9.get(i2);
                            i2++;
                            iji ijiVar2 = (iji) obj2;
                            iIntValue = ((Number) ijiVar2.q).intValue();
                            iIntValue2 = ((Number) ijiVar2.t).intValue();
                            str3 = (String) ijiVar2.u;
                            if (str3 != null) {
                                ux4Var = new ux4(strValueOf, iIntValue, iIntValue2, str3);
                            } else {
                                ux4Var = null;
                            }
                            if (ux4Var != null) {
                                arrayList.add(ux4Var);
                            }
                        }
                        list = arrayList;
                    }
                    break;
                case -1070542869:
                    if (str.equals("plantowatch")) {
                        strD = cdfVar.d();
                        strC = cdfVar.c();
                        if (strC != null) {
                            Pattern patternCompile = Pattern.compile("S(\\d+)E(\\d+)");
                            patternCompile.getClass();
                            Matcher matcher = patternCompile.matcher(strC);
                            matcher.getClass();
                            i3 = 0;
                            ol8VarO = s06.O(matcher, 0, strC);
                            if (ol8VarO == null && (numH0 = edg.H0((String) ((ml8) ol8VarO.a()).get(1))) != null && (numH1 = edg.H0((String) ((ml8) ol8VarO.a()).get(2))) != null) {
                                k3bVar = new k3b(numH0, numH1);
                            }
                            if (k3bVar == null && strD != null) {
                                int iIntValue7 = ((Number) k3bVar.q).intValue();
                                int iIntValue8 = ((Number) k3bVar.t).intValue();
                                ArrayList arrayList11 = new ArrayList();
                                int size5 = arrayList9.size();
                                int i7 = i3;
                                while (i7 < size5) {
                                    Object obj3 = arrayList9.get(i7);
                                    i7++;
                                    iji ijiVar3 = (iji) obj3;
                                    int iIntValue9 = ((Number) ijiVar3.q).intValue();
                                    int i8 = i3;
                                    int iIntValue10 = ((Number) ijiVar3.t).intValue();
                                    String str8 = (String) ijiVar3.u;
                                    ux4 ux4Var3 = str8 != null ? new ux4(strValueOf, iIntValue9, iIntValue10, str8) : (iIntValue9 == 0 || (iIntValue9 >= iIntValue7 && (iIntValue9 != iIntValue7 || iIntValue10 > iIntValue8))) ? null : new ux4(strValueOf, iIntValue9, iIntValue10, strD);
                                    if (ux4Var3 != null) {
                                        arrayList11.add(ux4Var3);
                                    }
                                    i3 = i8;
                                }
                                i = i3;
                                if (!arrayList11.isEmpty()) {
                                    list = arrayList11;
                                }
                            } else {
                                i = i3;
                            }
                            if (strD == null) {
                                gu3 gu3Var3 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar = new n6f((byte) 13);
                                n6f n6fVar2 = new n6f((byte) 14);
                                gt5[] gt5VarArr = new gt5[2];
                                gt5VarArr[i] = n6fVar;
                                gt5VarArr[1] = n6fVar2;
                                for (iji ijiVar4 : d9e.X(new ub5(fd5Var, v76.y(gt5VarArr)), iIntValue3)) {
                                    int iIntValue11 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue12 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue11, iIntValue12, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj4 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar5 = (iji) obj4;
                                iIntValue4 = ((Number) ijiVar5.q).intValue();
                                int iIntValue13 = ((Number) ijiVar5.t).intValue();
                                String str9 = (String) ijiVar5.u;
                                if (iIntValue4 != 0 && str9 != null) {
                                    arrayList2.add(new ux4(strValueOf, iIntValue4, iIntValue13, str9));
                                }
                            }
                            list = arrayList2;
                        } else {
                            i3 = 0;
                        }
                        k3bVar = null;
                        if (k3bVar == null) {
                            i = i3;
                            if (strD == null) {
                                gu3 gu3Var4 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var2 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar3 = new n6f((byte) 13);
                                n6f n6fVar4 = new n6f((byte) 14);
                                gt5[] gt5VarArr2 = new gt5[2];
                                gt5VarArr2[i] = n6fVar3;
                                gt5VarArr2[1] = n6fVar4;
                                while (r8.hasNext()) {
                                    int iIntValue14 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue15 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue14, iIntValue15, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj5 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar6 = (iji) obj5;
                                iIntValue4 = ((Number) ijiVar6.q).intValue();
                                int iIntValue16 = ((Number) ijiVar6.t).intValue();
                                String str10 = (String) ijiVar6.u;
                                if (iIntValue4 != 0) {
                                }
                            }
                            list = arrayList2;
                        } else {
                            i = i3;
                            if (strD == null) {
                                gu3 gu3Var5 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var3 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar5 = new n6f((byte) 13);
                                n6f n6fVar6 = new n6f((byte) 14);
                                gt5[] gt5VarArr3 = new gt5[2];
                                gt5VarArr3[i] = n6fVar5;
                                gt5VarArr3[1] = n6fVar6;
                                while (r8.hasNext()) {
                                    int iIntValue17 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue18 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue17, iIntValue18, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj6 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar7 = (iji) obj6;
                                iIntValue4 = ((Number) ijiVar7.q).intValue();
                                int iIntValue19 = ((Number) ijiVar7.t).intValue();
                                String str11 = (String) ijiVar7.u;
                                if (iIntValue4 != 0) {
                                }
                            }
                            list = arrayList2;
                        }
                    } else {
                        i = 0;
                        arrayList = new ArrayList();
                        size = arrayList9.size();
                        i2 = i;
                        while (i2 < size) {
                            Object obj7 = arrayList9.get(i2);
                            i2++;
                            iji ijiVar8 = (iji) obj7;
                            iIntValue = ((Number) ijiVar8.q).intValue();
                            iIntValue2 = ((Number) ijiVar8.t).intValue();
                            str3 = (String) ijiVar8.u;
                            if (str3 != null) {
                                ux4Var = new ux4(strValueOf, iIntValue, iIntValue2, str3);
                            } else {
                                ux4Var = null;
                            }
                            if (ux4Var != null) {
                                arrayList.add(ux4Var);
                            }
                        }
                        list = arrayList;
                    }
                    break;
                case 3208383:
                    if (str.equals("hold")) {
                        strD = cdfVar.d();
                        strC = cdfVar.c();
                        if (strC != null) {
                            Pattern patternCompile2 = Pattern.compile("S(\\d+)E(\\d+)");
                            patternCompile2.getClass();
                            Matcher matcher2 = patternCompile2.matcher(strC);
                            matcher2.getClass();
                            i3 = 0;
                            ol8VarO = s06.O(matcher2, 0, strC);
                            if (ol8VarO == null) {
                            }
                            if (k3bVar == null) {
                                i = i3;
                                if (strD == null) {
                                    gu3 gu3Var6 = gu3.a;
                                    strD = gu3.B();
                                }
                                arrayList2 = new ArrayList();
                                numL = cdfVar.l();
                                if (numL != null) {
                                    iIntValue3 = numL.intValue();
                                } else {
                                    iIntValue3 = i;
                                }
                                if (iIntValue3 > 0) {
                                    fd5 fd5Var4 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                    n6f n6fVar7 = new n6f((byte) 13);
                                    n6f n6fVar8 = new n6f((byte) 14);
                                    gt5[] gt5VarArr4 = new gt5[2];
                                    gt5VarArr4[i] = n6fVar7;
                                    gt5VarArr4[1] = n6fVar8;
                                    while (r8.hasNext()) {
                                        int iIntValue110 = ((Number) ijiVar4.q).intValue();
                                        int iIntValue111 = ((Number) ijiVar4.t).intValue();
                                        str4 = (String) ijiVar4.u;
                                        if (str4 == null) {
                                            str4 = strD;
                                        }
                                        arrayList2.add(new ux4(strValueOf, iIntValue110, iIntValue111, str4));
                                    }
                                }
                                size2 = arrayList9.size();
                                i4 = i;
                                while (i4 < size2) {
                                    Object obj8 = arrayList9.get(i4);
                                    i4++;
                                    iji ijiVar9 = (iji) obj8;
                                    iIntValue4 = ((Number) ijiVar9.q).intValue();
                                    int iIntValue112 = ((Number) ijiVar9.t).intValue();
                                    String str12 = (String) ijiVar9.u;
                                    if (iIntValue4 != 0) {
                                    }
                                }
                                list = arrayList2;
                            } else {
                                i = i3;
                                if (strD == null) {
                                    gu3 gu3Var7 = gu3.a;
                                    strD = gu3.B();
                                }
                                arrayList2 = new ArrayList();
                                numL = cdfVar.l();
                                if (numL != null) {
                                    iIntValue3 = numL.intValue();
                                } else {
                                    iIntValue3 = i;
                                }
                                if (iIntValue3 > 0) {
                                    fd5 fd5Var5 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                    n6f n6fVar9 = new n6f((byte) 13);
                                    n6f n6fVar10 = new n6f((byte) 14);
                                    gt5[] gt5VarArr5 = new gt5[2];
                                    gt5VarArr5[i] = n6fVar9;
                                    gt5VarArr5[1] = n6fVar10;
                                    while (r8.hasNext()) {
                                        int iIntValue113 = ((Number) ijiVar4.q).intValue();
                                        int iIntValue114 = ((Number) ijiVar4.t).intValue();
                                        str4 = (String) ijiVar4.u;
                                        if (str4 == null) {
                                            str4 = strD;
                                        }
                                        arrayList2.add(new ux4(strValueOf, iIntValue113, iIntValue114, str4));
                                    }
                                }
                                size2 = arrayList9.size();
                                i4 = i;
                                while (i4 < size2) {
                                    Object obj9 = arrayList9.get(i4);
                                    i4++;
                                    iji ijiVar10 = (iji) obj9;
                                    iIntValue4 = ((Number) ijiVar10.q).intValue();
                                    int iIntValue115 = ((Number) ijiVar10.t).intValue();
                                    String str13 = (String) ijiVar10.u;
                                    if (iIntValue4 != 0) {
                                    }
                                }
                                list = arrayList2;
                            }
                        } else {
                            i3 = 0;
                        }
                        k3bVar = null;
                        if (k3bVar == null) {
                            i = i3;
                            if (strD == null) {
                                gu3 gu3Var8 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var6 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar11 = new n6f((byte) 13);
                                n6f n6fVar12 = new n6f((byte) 14);
                                gt5[] gt5VarArr6 = new gt5[2];
                                gt5VarArr6[i] = n6fVar11;
                                gt5VarArr6[1] = n6fVar12;
                                while (r8.hasNext()) {
                                    int iIntValue116 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue117 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue116, iIntValue117, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj10 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar11 = (iji) obj10;
                                iIntValue4 = ((Number) ijiVar11.q).intValue();
                                int iIntValue118 = ((Number) ijiVar11.t).intValue();
                                String str14 = (String) ijiVar11.u;
                                if (iIntValue4 != 0) {
                                }
                            }
                            list = arrayList2;
                        } else {
                            i = i3;
                            if (strD == null) {
                                gu3 gu3Var9 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var7 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar13 = new n6f((byte) 13);
                                n6f n6fVar14 = new n6f((byte) 14);
                                gt5[] gt5VarArr7 = new gt5[2];
                                gt5VarArr7[i] = n6fVar13;
                                gt5VarArr7[1] = n6fVar14;
                                while (r8.hasNext()) {
                                    int iIntValue119 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue1110 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue119, iIntValue1110, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj11 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar12 = (iji) obj11;
                                iIntValue4 = ((Number) ijiVar12.q).intValue();
                                int iIntValue1111 = ((Number) ijiVar12.t).intValue();
                                String str15 = (String) ijiVar12.u;
                                if (iIntValue4 != 0) {
                                }
                            }
                            list = arrayList2;
                        }
                    } else {
                        i = 0;
                        arrayList = new ArrayList();
                        size = arrayList9.size();
                        i2 = i;
                        while (i2 < size) {
                            Object obj12 = arrayList9.get(i2);
                            i2++;
                            iji ijiVar13 = (iji) obj12;
                            iIntValue = ((Number) ijiVar13.q).intValue();
                            iIntValue2 = ((Number) ijiVar13.t).intValue();
                            str3 = (String) ijiVar13.u;
                            if (str3 != null) {
                                ux4Var = new ux4(strValueOf, iIntValue, iIntValue2, str3);
                            } else {
                                ux4Var = null;
                            }
                            if (ux4Var != null) {
                                arrayList.add(ux4Var);
                            }
                        }
                        list = arrayList;
                    }
                    break;
                case 545156275:
                    if (str.equals("watching")) {
                        strD = cdfVar.d();
                        strC = cdfVar.c();
                        if (strC != null) {
                            Pattern patternCompile3 = Pattern.compile("S(\\d+)E(\\d+)");
                            patternCompile3.getClass();
                            Matcher matcher3 = patternCompile3.matcher(strC);
                            matcher3.getClass();
                            i3 = 0;
                            ol8VarO = s06.O(matcher3, 0, strC);
                            if (ol8VarO == null) {
                            }
                            if (k3bVar == null) {
                                i = i3;
                                if (strD == null) {
                                    gu3 gu3Var10 = gu3.a;
                                    strD = gu3.B();
                                }
                                arrayList2 = new ArrayList();
                                numL = cdfVar.l();
                                if (numL != null) {
                                    iIntValue3 = numL.intValue();
                                } else {
                                    iIntValue3 = i;
                                }
                                if (iIntValue3 > 0) {
                                    fd5 fd5Var8 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                    n6f n6fVar15 = new n6f((byte) 13);
                                    n6f n6fVar16 = new n6f((byte) 14);
                                    gt5[] gt5VarArr8 = new gt5[2];
                                    gt5VarArr8[i] = n6fVar15;
                                    gt5VarArr8[1] = n6fVar16;
                                    while (r8.hasNext()) {
                                        int iIntValue1112 = ((Number) ijiVar4.q).intValue();
                                        int iIntValue1113 = ((Number) ijiVar4.t).intValue();
                                        str4 = (String) ijiVar4.u;
                                        if (str4 == null) {
                                            str4 = strD;
                                        }
                                        arrayList2.add(new ux4(strValueOf, iIntValue1112, iIntValue1113, str4));
                                    }
                                }
                                size2 = arrayList9.size();
                                i4 = i;
                                while (i4 < size2) {
                                    Object obj13 = arrayList9.get(i4);
                                    i4++;
                                    iji ijiVar14 = (iji) obj13;
                                    iIntValue4 = ((Number) ijiVar14.q).intValue();
                                    int iIntValue1114 = ((Number) ijiVar14.t).intValue();
                                    String str16 = (String) ijiVar14.u;
                                    if (iIntValue4 != 0) {
                                    }
                                }
                                list = arrayList2;
                            } else {
                                i = i3;
                                if (strD == null) {
                                    gu3 gu3Var11 = gu3.a;
                                    strD = gu3.B();
                                }
                                arrayList2 = new ArrayList();
                                numL = cdfVar.l();
                                if (numL != null) {
                                    iIntValue3 = numL.intValue();
                                } else {
                                    iIntValue3 = i;
                                }
                                if (iIntValue3 > 0) {
                                    fd5 fd5Var9 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                    n6f n6fVar17 = new n6f((byte) 13);
                                    n6f n6fVar18 = new n6f((byte) 14);
                                    gt5[] gt5VarArr9 = new gt5[2];
                                    gt5VarArr9[i] = n6fVar17;
                                    gt5VarArr9[1] = n6fVar18;
                                    while (r8.hasNext()) {
                                        int iIntValue1115 = ((Number) ijiVar4.q).intValue();
                                        int iIntValue1116 = ((Number) ijiVar4.t).intValue();
                                        str4 = (String) ijiVar4.u;
                                        if (str4 == null) {
                                            str4 = strD;
                                        }
                                        arrayList2.add(new ux4(strValueOf, iIntValue1115, iIntValue1116, str4));
                                    }
                                }
                                size2 = arrayList9.size();
                                i4 = i;
                                while (i4 < size2) {
                                    Object obj14 = arrayList9.get(i4);
                                    i4++;
                                    iji ijiVar15 = (iji) obj14;
                                    iIntValue4 = ((Number) ijiVar15.q).intValue();
                                    int iIntValue1117 = ((Number) ijiVar15.t).intValue();
                                    String str17 = (String) ijiVar15.u;
                                    if (iIntValue4 != 0) {
                                    }
                                }
                                list = arrayList2;
                            }
                        } else {
                            i3 = 0;
                        }
                        k3bVar = null;
                        if (k3bVar == null) {
                            i = i3;
                            if (strD == null) {
                                gu3 gu3Var12 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var10 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar19 = new n6f((byte) 13);
                                n6f n6fVar110 = new n6f((byte) 14);
                                gt5[] gt5VarArr10 = new gt5[2];
                                gt5VarArr10[i] = n6fVar19;
                                gt5VarArr10[1] = n6fVar110;
                                while (r8.hasNext()) {
                                    int iIntValue1118 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue1119 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue1118, iIntValue1119, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj15 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar16 = (iji) obj15;
                                iIntValue4 = ((Number) ijiVar16.q).intValue();
                                int iIntValue11110 = ((Number) ijiVar16.t).intValue();
                                String str18 = (String) ijiVar16.u;
                                if (iIntValue4 != 0) {
                                }
                            }
                            list = arrayList2;
                        } else {
                            i = i3;
                            if (strD == null) {
                                gu3 gu3Var13 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var11 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar111 = new n6f((byte) 13);
                                n6f n6fVar112 = new n6f((byte) 14);
                                gt5[] gt5VarArr11 = new gt5[2];
                                gt5VarArr11[i] = n6fVar111;
                                gt5VarArr11[1] = n6fVar112;
                                while (r8.hasNext()) {
                                    int iIntValue11111 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue11112 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue11111, iIntValue11112, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj16 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar17 = (iji) obj16;
                                iIntValue4 = ((Number) ijiVar17.q).intValue();
                                int iIntValue11113 = ((Number) ijiVar17.t).intValue();
                                String str19 = (String) ijiVar17.u;
                                if (iIntValue4 != 0) {
                                }
                            }
                            list = arrayList2;
                        }
                    } else {
                        i = 0;
                        arrayList = new ArrayList();
                        size = arrayList9.size();
                        i2 = i;
                        while (i2 < size) {
                            Object obj17 = arrayList9.get(i2);
                            i2++;
                            iji ijiVar18 = (iji) obj17;
                            iIntValue = ((Number) ijiVar18.q).intValue();
                            iIntValue2 = ((Number) ijiVar18.t).intValue();
                            str3 = (String) ijiVar18.u;
                            if (str3 != null) {
                                ux4Var = new ux4(strValueOf, iIntValue, iIntValue2, str3);
                            } else {
                                ux4Var = null;
                            }
                            if (ux4Var != null) {
                                arrayList.add(ux4Var);
                            }
                        }
                        list = arrayList;
                    }
                    break;
                case 1925736384:
                    if (str.equals("dropped")) {
                        strD = cdfVar.d();
                        strC = cdfVar.c();
                        if (strC != null) {
                            Pattern patternCompile4 = Pattern.compile("S(\\d+)E(\\d+)");
                            patternCompile4.getClass();
                            Matcher matcher4 = patternCompile4.matcher(strC);
                            matcher4.getClass();
                            i3 = 0;
                            ol8VarO = s06.O(matcher4, 0, strC);
                            if (ol8VarO == null) {
                            }
                            if (k3bVar == null) {
                                i = i3;
                                if (strD == null) {
                                    gu3 gu3Var14 = gu3.a;
                                    strD = gu3.B();
                                }
                                arrayList2 = new ArrayList();
                                numL = cdfVar.l();
                                if (numL != null) {
                                    iIntValue3 = numL.intValue();
                                } else {
                                    iIntValue3 = i;
                                }
                                if (iIntValue3 > 0) {
                                    fd5 fd5Var12 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                    n6f n6fVar113 = new n6f((byte) 13);
                                    n6f n6fVar114 = new n6f((byte) 14);
                                    gt5[] gt5VarArr12 = new gt5[2];
                                    gt5VarArr12[i] = n6fVar113;
                                    gt5VarArr12[1] = n6fVar114;
                                    while (r8.hasNext()) {
                                        int iIntValue11114 = ((Number) ijiVar4.q).intValue();
                                        int iIntValue11115 = ((Number) ijiVar4.t).intValue();
                                        str4 = (String) ijiVar4.u;
                                        if (str4 == null) {
                                            str4 = strD;
                                        }
                                        arrayList2.add(new ux4(strValueOf, iIntValue11114, iIntValue11115, str4));
                                    }
                                }
                                size2 = arrayList9.size();
                                i4 = i;
                                while (i4 < size2) {
                                    Object obj18 = arrayList9.get(i4);
                                    i4++;
                                    iji ijiVar19 = (iji) obj18;
                                    iIntValue4 = ((Number) ijiVar19.q).intValue();
                                    int iIntValue11116 = ((Number) ijiVar19.t).intValue();
                                    String str110 = (String) ijiVar19.u;
                                    if (iIntValue4 != 0) {
                                    }
                                }
                                list = arrayList2;
                            } else {
                                i = i3;
                                if (strD == null) {
                                    gu3 gu3Var15 = gu3.a;
                                    strD = gu3.B();
                                }
                                arrayList2 = new ArrayList();
                                numL = cdfVar.l();
                                if (numL != null) {
                                    iIntValue3 = numL.intValue();
                                } else {
                                    iIntValue3 = i;
                                }
                                if (iIntValue3 > 0) {
                                    fd5 fd5Var13 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                    n6f n6fVar115 = new n6f((byte) 13);
                                    n6f n6fVar116 = new n6f((byte) 14);
                                    gt5[] gt5VarArr13 = new gt5[2];
                                    gt5VarArr13[i] = n6fVar115;
                                    gt5VarArr13[1] = n6fVar116;
                                    while (r8.hasNext()) {
                                        int iIntValue11117 = ((Number) ijiVar4.q).intValue();
                                        int iIntValue11118 = ((Number) ijiVar4.t).intValue();
                                        str4 = (String) ijiVar4.u;
                                        if (str4 == null) {
                                            str4 = strD;
                                        }
                                        arrayList2.add(new ux4(strValueOf, iIntValue11117, iIntValue11118, str4));
                                    }
                                }
                                size2 = arrayList9.size();
                                i4 = i;
                                while (i4 < size2) {
                                    Object obj19 = arrayList9.get(i4);
                                    i4++;
                                    iji ijiVar110 = (iji) obj19;
                                    iIntValue4 = ((Number) ijiVar110.q).intValue();
                                    int iIntValue11119 = ((Number) ijiVar110.t).intValue();
                                    String str111 = (String) ijiVar110.u;
                                    if (iIntValue4 != 0) {
                                    }
                                }
                                list = arrayList2;
                            }
                        } else {
                            i3 = 0;
                        }
                        k3bVar = null;
                        if (k3bVar == null) {
                            i = i3;
                            if (strD == null) {
                                gu3 gu3Var16 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var14 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar117 = new n6f((byte) 13);
                                n6f n6fVar118 = new n6f((byte) 14);
                                gt5[] gt5VarArr14 = new gt5[2];
                                gt5VarArr14[i] = n6fVar117;
                                gt5VarArr14[1] = n6fVar118;
                                while (r8.hasNext()) {
                                    int iIntValue111110 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue111111 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue111110, iIntValue111111, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj110 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar111 = (iji) obj110;
                                iIntValue4 = ((Number) ijiVar111.q).intValue();
                                int iIntValue111112 = ((Number) ijiVar111.t).intValue();
                                String str112 = (String) ijiVar111.u;
                                if (iIntValue4 != 0) {
                                }
                            }
                            list = arrayList2;
                        } else {
                            i = i3;
                            if (strD == null) {
                                gu3 gu3Var17 = gu3.a;
                                strD = gu3.B();
                            }
                            arrayList2 = new ArrayList();
                            numL = cdfVar.l();
                            if (numL != null) {
                                iIntValue3 = numL.intValue();
                            } else {
                                iIntValue3 = i;
                            }
                            if (iIntValue3 > 0) {
                                fd5 fd5Var15 = new fd5(new df0(arrayList9, (byte) 1), true, new n6f((byte) 12));
                                n6f n6fVar119 = new n6f((byte) 13);
                                n6f n6fVar1110 = new n6f((byte) 14);
                                gt5[] gt5VarArr15 = new gt5[2];
                                gt5VarArr15[i] = n6fVar119;
                                gt5VarArr15[1] = n6fVar1110;
                                while (r8.hasNext()) {
                                    int iIntValue111113 = ((Number) ijiVar4.q).intValue();
                                    int iIntValue111114 = ((Number) ijiVar4.t).intValue();
                                    str4 = (String) ijiVar4.u;
                                    if (str4 == null) {
                                        str4 = strD;
                                    }
                                    arrayList2.add(new ux4(strValueOf, iIntValue111113, iIntValue111114, str4));
                                }
                            }
                            size2 = arrayList9.size();
                            i4 = i;
                            while (i4 < size2) {
                                Object obj111 = arrayList9.get(i4);
                                i4++;
                                iji ijiVar112 = (iji) obj111;
                                iIntValue4 = ((Number) ijiVar112.q).intValue();
                                int iIntValue111115 = ((Number) ijiVar112.t).intValue();
                                String str113 = (String) ijiVar112.u;
                                if (iIntValue4 != 0) {
                                }
                            }
                            list = arrayList2;
                        }
                    } else {
                        i = 0;
                        arrayList = new ArrayList();
                        size = arrayList9.size();
                        i2 = i;
                        while (i2 < size) {
                            Object obj112 = arrayList9.get(i2);
                            i2++;
                            iji ijiVar113 = (iji) obj112;
                            iIntValue = ((Number) ijiVar113.q).intValue();
                            iIntValue2 = ((Number) ijiVar113.t).intValue();
                            str3 = (String) ijiVar113.u;
                            if (str3 != null) {
                                ux4Var = new ux4(strValueOf, iIntValue, iIntValue2, str3);
                            } else {
                                ux4Var = null;
                            }
                            if (ux4Var != null) {
                                arrayList.add(ux4Var);
                            }
                        }
                        list = arrayList;
                    }
                    break;
                default:
                    i = 0;
                    arrayList = new ArrayList();
                    size = arrayList9.size();
                    i2 = i;
                    while (i2 < size) {
                        Object obj113 = arrayList9.get(i2);
                        i2++;
                        iji ijiVar114 = (iji) obj113;
                        iIntValue = ((Number) ijiVar114.q).intValue();
                        iIntValue2 = ((Number) ijiVar114.t).intValue();
                        str3 = (String) ijiVar114.u;
                        if (str3 != null) {
                            ux4Var = new ux4(strValueOf, iIntValue, iIntValue2, str3);
                        } else {
                            ux4Var = null;
                        }
                        if (ux4Var != null) {
                            arrayList.add(ux4Var);
                        }
                    }
                    list = arrayList;
                    break;
            }
        } else {
            list = mp4Var;
            i = 0;
        }
        String strI2 = obfVarB.i();
        Integer numG2 = strI2 != null ? edg.G0(10, strI2) : null;
        String strD5 = obfVarB.d();
        String strJ2 = obfVarB.j();
        Integer numG3 = strJ2 != null ? edg.G0(10, strJ2) : null;
        wh9 wh9Var = wh9.u;
        String strF2 = fdfVar.f();
        String str20 = (strF2 == null || (strA = wl6.a(strF2)) == null) ? "Unknown" : strA;
        Integer numH2 = fdfVar.h();
        String strA5 = fdfVar.a();
        String strY = c6e.Y(yaf.t, fdfVar.c(), zaf.t);
        if (z) {
            String strI3 = obfVarB.i();
            if ((strI3 != null ? edg.G0(10, strI3) : null) == null) {
                gu3 gu3Var18 = gu3.a;
                jA = gu3.A();
            } else {
                jA = 0;
            }
        } else {
            jA = 0;
        }
        int i9 = i;
        rb9 rb9Var = new rb9(strValueOf, numG2, strD5, numG3, wh9Var, str20, numH2, null, null, null, strA5, strY, null, null, null, null, null, jA, 780033);
        iff iffVarE = cdfVar.e();
        if (iffVarE == null) {
            ceaVar = null;
        } else {
            if (!iffVarE.a()) {
                iffVarE = null;
            }
            if (iffVarE != null) {
                String strB = iffVarE.b();
                strB.getClass();
                ceaVar = new cea(0L, null, wh9Var, strValueOf, 0, 0, wl6.a(strB), null, null, 0L, 947);
            } else {
                ceaVar = null;
            }
        }
        return new enf(czeVar, arrayList5, arrayList6, list, cdfVar.l(), rb9Var, ceaVar, cdfVar.e() != null ? 1 : i9, cdfVar.d());
    }
}
