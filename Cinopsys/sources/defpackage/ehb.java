package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ehb {
    public static final ef8 h = new ef8("PersonReleaseCheckStep");
    public static final long i;
    public final r1f a;
    public final rhb b;
    public final ate c;
    public final mv9 d;
    public final yia e;
    public final zmh f;
    public final hhi g;

    static {
        xw2 xw2Var = uk4.t;
        i = bki.d0(24, yk4.HOURS);
    }

    public ehb(r1f r1fVar, rhb rhbVar, ate ateVar, mv9 mv9Var, yia yiaVar, zmh zmhVar, hhi hhiVar) {
        r1fVar.getClass();
        rhbVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        yiaVar.getClass();
        zmhVar.getClass();
        hhiVar.getClass();
        this.a = r1fVar;
        this.b = rhbVar;
        this.c = ateVar;
        this.d = mv9Var;
        this.e = yiaVar;
        this.f = zmhVar;
        this.g = hhiVar;
    }

    public static void a(pw7 pw7Var, int i2, String str, String str2, String str3, String str4, String str5, String str6) {
        if (str2 == null) {
            str2 = "";
        }
        String str7 = str2;
        if (xcg.X0(str7)) {
            return;
        }
        boolean zI = e77.i(str, "movie");
        if (zI || e77.i(str, "tv")) {
            hhb hhbVarB = ohb.b(str3, str4, str5, zI);
            if (hhbVarB.b() && ohb.e(str6)) {
                return;
            }
            pw7Var.add(new seb(i2, zI, str7, hhbVarB.a(), hhbVarB.b(), ohb.e(str6)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(int i2, la3 la3Var, String str) {
        ahb ahbVar;
        String strE;
        List<qkh> listB;
        List<kkh> listA;
        List<qkh> listB2;
        List<kkh> listA2;
        int i3 = i2;
        if (la3Var instanceof ahb) {
            ahbVar = (ahb) la3Var;
            int i4 = ahbVar.y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ahbVar.y = i4 - Integer.MIN_VALUE;
            } else {
                ahbVar = new ahb(this, la3Var);
            }
        } else {
            ahbVar = new ahb(this, la3Var);
        }
        Object objH = ahbVar.w;
        int i5 = ahbVar.y;
        ef8 ef8Var = h;
        try {
            if (i5 == 0) {
                d26.N(objH);
                zmh zmhVar = this.f;
                ahbVar.v = i3;
                ahbVar.y = 1;
                objH = zmhVar.h(i3, ahbVar, str, "combined_credits");
                jc3 jc3Var = jc3.q;
                if (objH == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i5 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = ahbVar.v;
                d26.N(objH);
            }
            pbd pbdVar = (pbd) objH;
            tkh tkhVar = (tkh) pbdVar.d;
            if (tkhVar == null || (strE = tkhVar.e()) == null || xcg.X0(strE)) {
                strE = null;
            }
            if (!pbdVar.a()) {
                ef8Var.getClass();
                return null;
            }
            if (strE == null) {
                return null;
            }
            nkh nkhVarC = tkhVar.c();
            if (nkhVarC == null) {
                leg.X0(ef8Var.a, null, "person person=" + i3 + " returned no combined_credits", false);
            }
            pw7 pw7VarW = bn1.w();
            if (nkhVarC != null && (listA2 = nkhVarC.a()) != null) {
                for (kkh kkhVar : listA2) {
                    int iE = kkhVar.e();
                    String strF = kkhVar.f();
                    String strI = kkhVar.i();
                    if (strI == null) {
                        strI = kkhVar.g();
                    }
                    a(pw7VarW, iE, strF, strI, kkhVar.h(), kkhVar.c(), kkhVar.d(), kkhVar.a());
                }
            }
            if (nkhVarC != null && (listB2 = nkhVarC.b()) != null) {
                for (qkh qkhVar : listB2) {
                    int iD = qkhVar.d();
                    String strE2 = qkhVar.e();
                    String strH = qkhVar.h();
                    if (strH == null) {
                        strH = qkhVar.f();
                    }
                    a(pw7VarW, iD, strE2, strH, qkhVar.g(), qkhVar.b(), qkhVar.c(), null);
                }
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            zi8 zi8Var = new zi8();
            if (nkhVarC != null && (listA = nkhVarC.a()) != null) {
                for (kkh kkhVar2 : listA) {
                    if (e77.i(kkhVar2.f(), "tv")) {
                        List list = ohb.a;
                        if (!ohb.e(kkhVar2.a())) {
                            Integer num = new Integer(kkhVar2.e());
                            Integer num2 = (Integer) zi8Var.get(new Integer(kkhVar2.e()));
                            int iIntValue = num2 != null ? num2.intValue() : 0;
                            Integer numB = kkhVar2.b();
                            zi8Var.put(num, new Integer(Math.max(iIntValue, numB != null ? numB.intValue() : 0)));
                        }
                    }
                }
            }
            if (nkhVarC != null && (listB = nkhVarC.b()) != null) {
                for (qkh qkhVar2 : listB) {
                    if (e77.i(qkhVar2.e(), "tv")) {
                        Integer num3 = new Integer(qkhVar2.d());
                        Integer num4 = (Integer) zi8Var.get(new Integer(qkhVar2.d()));
                        int iIntValue2 = num4 != null ? num4.intValue() : 0;
                        Integer numA = qkhVar2.a();
                        zi8Var.put(num3, new Integer(Math.max(iIntValue2, numA != null ? numA.intValue() : 0)));
                    }
                }
            }
            return new zgb(strE, pw7VarN, zi8Var.b());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            ef8Var.getClass();
            leg.X0(ef8Var.a, e2, "person person=" + i3 + " failed", true);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00bc A[Catch: Exception -> 0x0133, CancellationException -> 0x0156, TryCatch #1 {Exception -> 0x0133, blocks: (B:13:0x0039, B:27:0x00b4, B:29:0x00bc, B:31:0x00c2, B:33:0x00c8, B:35:0x00ce, B:39:0x00d7, B:41:0x00dd, B:42:0x00df, B:43:0x00e8, B:45:0x00ee, B:47:0x00fa, B:50:0x010f, B:51:0x0113), top: B:65:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2 A[Catch: Exception -> 0x0133, CancellationException -> 0x0156, TryCatch #1 {Exception -> 0x0133, blocks: (B:13:0x0039, B:27:0x00b4, B:29:0x00bc, B:31:0x00c2, B:33:0x00c8, B:35:0x00ce, B:39:0x00d7, B:41:0x00dd, B:42:0x00df, B:43:0x00e8, B:45:0x00ee, B:47:0x00fa, B:50:0x010f, B:51:0x0113), top: B:65:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object c(int i2, int i3, long j, long j2, Integer num, String str, la3 la3Var) {
        bhb bhbVar;
        String str2;
        int i4;
        long j3;
        long j4;
        Integer num2;
        int i5;
        int i6;
        long j5;
        long j6;
        Integer num3;
        pbd pbdVar;
        cnh cnhVar;
        String strF;
        int i7 = i2;
        if (la3Var instanceof bhb) {
            bhbVar = (bhb) la3Var;
            int i8 = bhbVar.D;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                bhbVar.D = i8 - Integer.MIN_VALUE;
            } else {
                bhbVar = new bhb(this, la3Var);
            }
        } else {
            bhbVar = new bhb(this, la3Var);
        }
        Object obj = bhbVar.B;
        int i9 = bhbVar.D;
        ef8 ef8Var = h;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (i9 == 0) {
                d26.N(obj);
                bhbVar.z = num;
                str2 = str;
                bhbVar.A = str2;
                bhbVar.v = i7;
                i4 = i3;
                bhbVar.w = i4;
                j3 = j;
                bhbVar.x = j3;
                j4 = j2;
                bhbVar.y = j4;
                bhbVar.D = 1;
                Object objM0 = leg.M0(bhbVar, new a7(i7, ja3Var, (byte) 27), this.c.a, true, false);
                if (objM0 != jc3Var) {
                    num2 = num;
                    obj = objM0;
                }
                return jc3Var;
            }
            if (i9 != 1) {
                if (i9 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j6 = bhbVar.y;
                j5 = bhbVar.x;
                i6 = bhbVar.w;
                i5 = bhbVar.v;
                num3 = bhbVar.z;
                try {
                    d26.N(obj);
                    pbdVar = (pbd) obj;
                    if (!pbdVar.a()) {
                        ef8Var.getClass();
                        return null;
                    }
                    cnhVar = (cnh) pbdVar.d;
                    if (cnhVar == null && (strF = cnhVar.f()) != null) {
                        if (xcg.X0(strF)) {
                            strF = null;
                        }
                        if (strF == null) {
                            return null;
                        }
                        List<lnh> listI = cnhVar.i();
                        if (listI == null) {
                            listI = mp4.q;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (lnh lnhVar : listI) {
                            Integer numD = lnhVar.d();
                            ihb ihbVar = numD != null ? new ihb(numD.intValue(), lnhVar.a(), lnhVar.b()) : null;
                            if (ihbVar != null) {
                                arrayList.add(ihbVar);
                            }
                        }
                        return new xgb(ohb.a(arrayList, i6, j5, j6, num3, new wva((byte) 16)), strF);
                    }
                } catch (Exception e) {
                    e = e;
                    ef8Var.getClass();
                    leg.X0(ef8Var.a, e, "tv show=" + i5 + " failed", true);
                    return null;
                }
            }
            long j7 = bhbVar.y;
            long j8 = bhbVar.x;
            int i10 = bhbVar.w;
            int i11 = bhbVar.v;
            String str3 = bhbVar.A;
            num2 = bhbVar.z;
            d26.N(obj);
            i4 = i10;
            i7 = i11;
            j3 = j8;
            str2 = str3;
            j4 = j7;
            if (((Boolean) obj).booleanValue()) {
                return null;
            }
            try {
                zmh zmhVar = this.f;
                bhbVar.z = num2;
                bhbVar.A = null;
                bhbVar.v = i7;
                bhbVar.w = i4;
                bhbVar.x = j3;
                bhbVar.y = j4;
                bhbVar.D = 2;
                Object objJ = zmhVar.j(i7, bhbVar, str2, null);
                if (objJ != jc3Var) {
                    obj = objJ;
                    i6 = i4;
                    j5 = j3;
                    j6 = j4;
                    num3 = num2;
                    pbdVar = (pbd) obj;
                    if (!pbdVar.a()) {
                        ef8Var.getClass();
                        return null;
                    }
                    cnhVar = (cnh) pbdVar.d;
                    return cnhVar == null ? null : null;
                }
                return jc3Var;
            } catch (Exception e2) {
                e = e2;
                i5 = i7;
                ef8Var.getClass();
                leg.X0(ef8Var.a, e, "tv show=" + i5 + " failed", true);
                return null;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0410  */
    /* JADX WARN: Code duplicated, block: B:71:0x0466  */
    /* JADX WARN: Code duplicated, block: B:74:0x047e  */
    /* JADX WARN: Code duplicated, block: B:77:0x04b1 A[LOOP:5: B:75:0x04ab->B:77:0x04b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x07a6 -> B:131:0x07b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x0987 -> B:159:0x0989). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0466 -> B:20:0x01ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0590 -> B:91:0x059e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x05bf -> B:97:0x05c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(defpackage.iw1 r44, defpackage.la3 r45) {
        /*
            Method dump skipped, instruction units count: 2482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ehb.d(iw1, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0443 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x012d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0168  */
    /* JADX WARN: Code duplicated, block: B:30:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:31:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:36:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x01df  */
    /* JADX WARN: Code duplicated, block: B:42:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x024f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0271  */
    /* JADX WARN: Code duplicated, block: B:50:0x0279  */
    /* JADX WARN: Code duplicated, block: B:52:0x027f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0283  */
    /* JADX WARN: Code duplicated, block: B:56:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0317  */
    /* JADX WARN: Code duplicated, block: B:62:0x031b  */
    /* JADX WARN: Code duplicated, block: B:63:0x031e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0368  */
    /* JADX WARN: Code duplicated, block: B:68:0x036d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0380  */
    /* JADX WARN: Code duplicated, block: B:73:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x0417  */
    /* JADX WARN: Code duplicated, block: B:86:0x043b  */
    /* JADX WARN: Code duplicated, block: B:97:0x04e2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x012d -> B:26:0x0162). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0283 -> B:55:0x029e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x031e -> B:64:0x032a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0382 -> B:26:0x0162). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:77:0x03f2
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.util.LinkedHashMap r37, java.util.LinkedHashMap r38, java.util.Map r39, long r40, int r42, java.lang.String r43, defpackage.ut5 r44, defpackage.la3 r45) {
        /*
            Method dump skipped, instruction units count: 1252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ehb.e(java.util.LinkedHashMap, java.util.LinkedHashMap, java.util.Map, long, int, java.lang.String, ut5, la3):java.lang.Object");
    }
}
