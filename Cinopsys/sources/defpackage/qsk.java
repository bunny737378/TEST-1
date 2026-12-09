package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qsk {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ byte b;

    public qsk(byte b) {
        this.b = b;
    }

    public static csk c(gi giVar, ArrayList arrayList) {
        otk otkVar = otk.t;
        u1l.b(2, "FN", arrayList);
        dsk dskVarC = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
        dsk dskVarC2 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
        if (!(dskVarC2 instanceof fnk)) {
            ds.i(bjb.p("FN requires an ArrayValue of parameter names found ", dskVarC2.getClass().getCanonicalName()));
            return null;
        }
        List listQ = ((fnk) dskVarC2).q();
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            arrayList2 = arrayList.subList(2, arrayList.size());
        }
        return new csk(dskVarC.f(), (ArrayList) listQ, arrayList2, giVar);
    }

    public static boolean d(dsk dskVar, dsk dskVar2) {
        if (dskVar instanceof frk) {
            dskVar = new lsk(dskVar.f());
        }
        if (dskVar2 instanceof frk) {
            dskVar2 = new lsk(dskVar2.f());
        }
        if ((dskVar instanceof lsk) && (dskVar2 instanceof lsk)) {
            return ((lsk) dskVar).q.compareTo(((lsk) dskVar2).q) < 0;
        }
        double dDoubleValue = dskVar.e().doubleValue();
        double dDoubleValue2 = dskVar2.e().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static dsk e(mtk mtkVar, dsk dskVar, dsk dskVar2) {
        if (dskVar instanceof Iterable) {
            return g(mtkVar, ((Iterable) dskVar).iterator(), dskVar2);
        }
        ds.i("Non-iterable type in for...of loop.");
        return null;
    }

    public static boolean f(dsk dskVar, dsk dskVar2) {
        if (dskVar.getClass().equals(dskVar2.getClass())) {
            if ((dskVar instanceof osk) || (dskVar instanceof bsk)) {
                return true;
            }
            if (dskVar instanceof cpk) {
                return (Double.isNaN(dskVar.e().doubleValue()) || Double.isNaN(dskVar2.e().doubleValue()) || dskVar.e().doubleValue() != dskVar2.e().doubleValue()) ? false : true;
            }
            if (dskVar instanceof lsk) {
                return dskVar.f().equals(dskVar2.f());
            }
            if (dskVar instanceof unk) {
                return dskVar.b().equals(dskVar2.b());
            }
            return dskVar == dskVar2;
        }
        if (((dskVar instanceof osk) || (dskVar instanceof bsk)) && ((dskVar2 instanceof osk) || (dskVar2 instanceof bsk))) {
            return true;
        }
        boolean z = dskVar instanceof cpk;
        if (z && (dskVar2 instanceof lsk)) {
            return f(dskVar, new cpk(dskVar2.e()));
        }
        boolean z2 = dskVar instanceof lsk;
        if (z2 && (dskVar2 instanceof cpk)) {
            return f(new cpk(dskVar.e()), dskVar2);
        }
        if (dskVar instanceof unk) {
            return f(new cpk(dskVar.e()), dskVar2);
        }
        if (dskVar2 instanceof unk) {
            return f(dskVar, new cpk(dskVar2.e()));
        }
        if ((z2 || z) && (dskVar2 instanceof frk)) {
            return f(dskVar, new lsk(dskVar2.f()));
        }
        if ((dskVar instanceof frk) && ((dskVar2 instanceof lsk) || (dskVar2 instanceof cpk))) {
            return f(new lsk(dskVar.f()), dskVar2);
        }
        return false;
    }

    public static dsk g(mtk mtkVar, Iterator it, dsk dskVar) {
        if (it != null) {
            while (it.hasNext()) {
                dsk dskVarG = mtkVar.a((dsk) it.next()).g((fnk) dskVar);
                if (dskVarG instanceof kok) {
                    kok kokVar = (kok) dskVarG;
                    String str = kokVar.t;
                    if ("break".equals(str)) {
                        return dsk.i;
                    }
                    if ("return".equals(str)) {
                        return kokVar;
                    }
                }
            }
        }
        return dsk.i;
    }

    public static boolean h(dsk dskVar, dsk dskVar2) {
        if (dskVar instanceof frk) {
            dskVar = new lsk(dskVar.f());
        }
        if (dskVar2 instanceof frk) {
            dskVar2 = new lsk(dskVar2.f());
        }
        return (((dskVar instanceof lsk) && (dskVar2 instanceof lsk)) || !(Double.isNaN(dskVar.e().doubleValue()) || Double.isNaN(dskVar2.e().doubleValue()))) && !d(dskVar2, dskVar);
    }

    /* JADX WARN: Code duplicated, block: B:392:0x0bb0  */
    /* JADX WARN: Code duplicated, block: B:555:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v315 */
    /* JADX WARN: Type inference failed for: r10v320 */
    /* JADX WARN: Type inference failed for: r10v340, types: [fnk] */
    /* JADX WARN: Type inference failed for: r10v347, types: [yrk] */
    /* JADX WARN: Type inference failed for: r10v383 */
    /* JADX WARN: Type inference failed for: r10v384 */
    /* JADX WARN: Type inference failed for: r12v0, types: [gi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v54, types: [dsk] */
    public final dsk a(String str, gi giVar, ArrayList arrayList) {
        boolean zF;
        boolean zF2;
        dsk dskVar;
        dsk dskVarG;
        osk oskVar;
        kok kokVar;
        dsk lskVar;
        ?? fnkVar;
        String str2;
        int i = 0;
        switch (this.b) {
            case 0:
                otk otkVar = otk.t;
                switch (u1l.e(str).ordinal()) {
                    case 4:
                        u1l.a(2, "BITWISE_AND", arrayList);
                        return new cpk(Double.valueOf(u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue()) & u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue())));
                    case 5:
                        u1l.a(2, "BITWISE_LEFT_SHIFT", arrayList);
                        return new cpk(Double.valueOf(u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue()) << ((int) (((long) u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue())) & 31))));
                    case 6:
                        u1l.a(1, "BITWISE_NOT", arrayList);
                        return new cpk(Double.valueOf(~u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue())));
                    case 7:
                        u1l.a(2, "BITWISE_OR", arrayList);
                        return new cpk(Double.valueOf(u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue()) | u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue())));
                    case 8:
                        u1l.a(2, "BITWISE_RIGHT_SHIFT", arrayList);
                        return new cpk(Double.valueOf(u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue()) >> ((int) (((long) u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue())) & 31))));
                    case 9:
                        u1l.a(2, "BITWISE_UNSIGNED_RIGHT_SHIFT", arrayList);
                        return new cpk(Double.valueOf((((long) u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue())) & 4294967295L) >>> ((int) (((long) u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue())) & 31))));
                    case 10:
                        u1l.a(2, "BITWISE_XOR", arrayList);
                        return new cpk(Double.valueOf(u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue()) ^ u1l.g(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue())));
                    default:
                        b(str);
                        throw null;
                }
            case 1:
                u1l.a(2, u1l.e(str).name(), arrayList);
                dsk dskVarC = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                dsk dskVarC2 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                int iOrdinal = u1l.e(str).ordinal();
                if (iOrdinal != 23) {
                    if (iOrdinal == 48) {
                        zF2 = f(dskVarC, dskVarC2);
                    } else if (iOrdinal == 42) {
                        zF = d(dskVarC, dskVarC2);
                    } else if (iOrdinal != 43) {
                        switch (iOrdinal) {
                            case 37:
                                zF = d(dskVarC2, dskVarC);
                                break;
                            case 38:
                                zF = h(dskVarC2, dskVarC);
                                break;
                            case 39:
                                zF = u1l.f(dskVarC, dskVarC2);
                                break;
                            case 40:
                                zF2 = u1l.f(dskVarC, dskVarC2);
                                break;
                            default:
                                b(str);
                                throw null;
                        }
                    } else {
                        zF = h(dskVarC, dskVarC2);
                    }
                    zF = !zF2;
                } else {
                    zF = f(dskVarC, dskVarC2);
                }
                return zF ? dsk.n : dsk.o;
            case 2:
                otk otkVar2 = otk.t;
                int iOrdinal2 = u1l.e(str).ordinal();
                if (iOrdinal2 == 2) {
                    u1l.a(3, "APPLY", arrayList);
                    dsk dskVar2 = (dsk) arrayList.get(0);
                    fjk fjkVar = (fjk) giVar.b;
                    fjk fjkVar2 = (fjk) giVar.b;
                    dsk dskVarC3 = fjkVar.c(giVar, dskVar2);
                    String strF = fjkVar2.c(giVar, (dsk) arrayList.get(1)).f();
                    dsk dskVarC4 = fjkVar2.c(giVar, (dsk) arrayList.get(2));
                    if (!(dskVarC4 instanceof fnk)) {
                        ds.i(bjb.p("Function arguments for Apply are not a list found ", dskVarC4.getClass().getCanonicalName()));
                        return null;
                    }
                    if (!strF.isEmpty()) {
                        return dskVarC3.o(strF, giVar, (ArrayList) ((fnk) dskVarC4).q());
                    }
                    ds.i("Function name for apply is undefined");
                    return null;
                }
                if (iOrdinal2 == 15) {
                    u1l.a(0, "BREAK", arrayList);
                    return dsk.k;
                }
                if (iOrdinal2 == 25) {
                    return c(giVar, arrayList);
                }
                if (iOrdinal2 == 41) {
                    u1l.b(2, "IF", arrayList);
                    dsk dskVar3 = (dsk) arrayList.get(0);
                    fjk fjkVar3 = (fjk) giVar.b;
                    fjk fjkVar4 = (fjk) giVar.b;
                    dsk dskVarC5 = fjkVar3.c(giVar, dskVar3);
                    dsk dskVarC6 = fjkVar4.c(giVar, (dsk) arrayList.get(1));
                    dsk dskVarC7 = arrayList.size() > 2 ? fjkVar4.c(giVar, (dsk) arrayList.get(2)) : null;
                    osk oskVar2 = dsk.i;
                    if (!dskVarC5.b().booleanValue()) {
                        if (dskVarC7 != null) {
                            dskVarG = giVar.g((fnk) dskVarC7);
                        } else {
                            dskVar = oskVar2;
                        }
                        if (true != (dskVar instanceof kok)) {
                            return oskVar2;
                        }
                        return dskVar;
                    }
                    dskVarG = giVar.g((fnk) dskVarC6);
                    dskVar = dskVarG;
                    if (true != (dskVar instanceof kok)) {
                        return oskVar2;
                    }
                    return dskVar;
                }
                if (iOrdinal2 == 54) {
                    return new fnk(arrayList);
                }
                if (iOrdinal2 == 57) {
                    if (arrayList.isEmpty()) {
                        return dsk.m;
                    }
                    u1l.a(1, "RETURN", arrayList);
                    return new kok("return", ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)));
                }
                if (iOrdinal2 != 19) {
                    if (iOrdinal2 == 20) {
                        u1l.b(2, "DEFINE_FUNCTION", arrayList);
                        csk cskVarC = c(giVar, arrayList);
                        String str3 = cskVarC.q;
                        if (str3 == null) {
                            giVar.j("", cskVarC);
                            return cskVarC;
                        }
                        giVar.j(str3, cskVarC);
                        return cskVarC;
                    }
                    if (iOrdinal2 == 60) {
                        u1l.a(3, "SWITCH", arrayList);
                        dsk dskVar4 = (dsk) arrayList.get(0);
                        fjk fjkVar5 = (fjk) giVar.b;
                        fjk fjkVar6 = (fjk) giVar.b;
                        dsk dskVarC8 = fjkVar5.c(giVar, dskVar4);
                        dsk dskVarC9 = fjkVar6.c(giVar, (dsk) arrayList.get(1));
                        dsk dskVarC10 = fjkVar6.c(giVar, (dsk) arrayList.get(2));
                        if (!(dskVarC9 instanceof fnk)) {
                            ds.i("Malformed SWITCH statement, cases are not a list");
                            return null;
                        }
                        if (!(dskVarC10 instanceof fnk)) {
                            ds.i("Malformed SWITCH statement, case statements are not a list");
                            return null;
                        }
                        fnk fnkVar2 = (fnk) dskVarC9;
                        fnk fnkVar3 = (fnk) dskVarC10;
                        boolean z = false;
                        for (int i2 = 0; i2 < fnkVar2.s(); i2++) {
                            if (z || dskVarC8.equals(fjkVar6.c(giVar, fnkVar2.t(i2)))) {
                                dsk dskVarC11 = fjkVar6.c(giVar, fnkVar3.t(i2));
                                if (dskVarC11 instanceof kok) {
                                    return ((kok) dskVarC11).t.equals("break") ? dsk.i : dskVarC11;
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (fnkVar2.s() + 1 == fnkVar3.s()) {
                            dsk dskVarC12 = fjkVar6.c(giVar, fnkVar3.t(fnkVar2.s()));
                            if (dskVarC12 instanceof kok) {
                                String str4 = ((kok) dskVarC12).t;
                                if (str4.equals("return") || str4.equals("continue")) {
                                    return dskVarC12;
                                }
                            }
                        }
                        return dsk.i;
                    }
                    if (iOrdinal2 == 61) {
                        u1l.a(3, "TERNARY", arrayList);
                        dsk dskVar5 = (dsk) arrayList.get(0);
                        fjk fjkVar7 = (fjk) giVar.b;
                        fjk fjkVar8 = (fjk) giVar.b;
                        return fjkVar7.c(giVar, dskVar5).b().booleanValue() ? fjkVar8.c(giVar, (dsk) arrayList.get(1)) : fjkVar8.c(giVar, (dsk) arrayList.get(2));
                    }
                    switch (iOrdinal2) {
                        case 11:
                            return giVar.h().g(new fnk(arrayList));
                        case 12:
                            u1l.a(0, "BREAK", arrayList);
                            return dsk.l;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            break;
                        default:
                            b(str);
                            throw null;
                    }
                }
                if (arrayList.isEmpty()) {
                    return dsk.i;
                }
                dsk dskVarC13 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                return dskVarC13 instanceof fnk ? giVar.g((fnk) dskVarC13) : dsk.i;
            case 3:
                otk otkVar3 = otk.t;
                int iOrdinal3 = u1l.e(str).ordinal();
                if (iOrdinal3 == 1) {
                    u1l.a(2, "AND", arrayList);
                    dsk dskVarC14 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                    if (dskVarC14.b().booleanValue()) {
                        return ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                    }
                    return dskVarC14;
                }
                if (iOrdinal3 == 47) {
                    u1l.a(1, "NOT", arrayList);
                    return new unk(Boolean.valueOf(!((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).b().booleanValue()));
                }
                if (iOrdinal3 != 50) {
                    b(str);
                    throw null;
                }
                u1l.a(2, "OR", arrayList);
                dsk dskVarC15 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                if (dskVarC15.b().booleanValue()) {
                    return dskVarC15;
                }
                return ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
            case 4:
                otk otkVar4 = otk.t;
                int iOrdinal4 = u1l.e(str).ordinal();
                if (iOrdinal4 == 65) {
                    u1l.a(4, "WHILE", arrayList);
                    dsk dskVar6 = (dsk) arrayList.get(0);
                    dsk dskVar7 = (dsk) arrayList.get(1);
                    dsk dskVar8 = (dsk) arrayList.get(2);
                    dsk dskVar9 = (dsk) arrayList.get(3);
                    fjk fjkVar9 = (fjk) giVar.b;
                    fjk fjkVar10 = (fjk) giVar.b;
                    dsk dskVarC16 = fjkVar9.c(giVar, dskVar9);
                    if (fjkVar10.c(giVar, dskVar8).b().booleanValue()) {
                        dsk dskVarG2 = giVar.g((fnk) dskVarC16);
                        if (dskVarG2 instanceof kok) {
                            kok kokVar2 = (kok) dskVarG2;
                            String str5 = kokVar2.t;
                            if ("break".equals(str5)) {
                                return dsk.i;
                            }
                            if ("return".equals(str5)) {
                                return kokVar2;
                            }
                        }
                    }
                    while (fjkVar10.c(giVar, dskVar6).b().booleanValue()) {
                        dsk dskVarG3 = giVar.g((fnk) dskVarC16);
                        if (dskVarG3 instanceof kok) {
                            kok kokVar3 = (kok) dskVarG3;
                            String str6 = kokVar3.t;
                            if ("break".equals(str6)) {
                                return dsk.i;
                            }
                            if ("return".equals(str6)) {
                                return kokVar3;
                            }
                        }
                        giVar.f(dskVar7);
                    }
                    return dsk.i;
                }
                switch (iOrdinal4) {
                    case 26:
                        u1l.a(3, "FOR_IN", arrayList);
                        if (!(arrayList.get(0) instanceof lsk)) {
                            ds.i("Variable name in FOR_IN must be a string");
                            return null;
                        }
                        String strF2 = ((dsk) arrayList.get(0)).f();
                        dsk dskVarC17 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                        dsk dskVarC18 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(2));
                        Iterator itD = dskVarC17.d();
                        if (itD != null) {
                            while (itD.hasNext()) {
                                giVar.k(strF2, (dsk) itD.next());
                                dsk dskVarG4 = giVar.g((fnk) dskVarC18);
                                if (dskVarG4 instanceof kok) {
                                    kokVar = (kok) dskVarG4;
                                    String str7 = kokVar.t;
                                    if ("break".equals(str7)) {
                                        oskVar = dsk.i;
                                    } else if ("return".equals(str7)) {
                                        return kokVar;
                                    }
                                }
                            }
                            oskVar = dsk.i;
                        } else {
                            oskVar = dsk.i;
                        }
                        return oskVar;
                    case 27:
                        u1l.a(3, "FOR_IN_CONST", arrayList);
                        if (arrayList.get(0) instanceof lsk) {
                            return g(new jtk(giVar, ((dsk) arrayList.get(0)).f(), (byte) 0), ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).d(), ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(2)));
                        }
                        ds.i("Variable name in FOR_IN_CONST must be a string");
                        return null;
                    case 28:
                        u1l.a(3, "FOR_IN_LET", arrayList);
                        if (!(arrayList.get(0) instanceof lsk)) {
                            ds.i("Variable name in FOR_IN_LET must be a string");
                            return null;
                        }
                        String strF3 = ((dsk) arrayList.get(0)).f();
                        dsk dskVarC19 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                        dsk dskVarC20 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(2));
                        Iterator itD2 = dskVarC19.d();
                        if (itD2 != null) {
                            while (itD2.hasNext()) {
                                dsk dskVar10 = (dsk) itD2.next();
                                gi giVarH = giVar.h();
                                giVarH.k(strF3, dskVar10);
                                dsk dskVarG5 = giVarH.g((fnk) dskVarC20);
                                if (dskVarG5 instanceof kok) {
                                    kokVar = (kok) dskVarG5;
                                    String str8 = kokVar.t;
                                    if ("break".equals(str8)) {
                                        oskVar = dsk.i;
                                    } else if ("return".equals(str8)) {
                                        return kokVar;
                                    }
                                }
                            }
                            oskVar = dsk.i;
                        } else {
                            oskVar = dsk.i;
                        }
                        return oskVar;
                    case 29:
                        u1l.a(4, "FOR_LET", arrayList);
                        dsk dskVar11 = (dsk) arrayList.get(0);
                        fjk fjkVar11 = (fjk) giVar.b;
                        fjk fjkVar12 = (fjk) giVar.b;
                        dsk dskVarC21 = fjkVar11.c(giVar, dskVar11);
                        if (!(dskVarC21 instanceof fnk)) {
                            ds.i("Initializer variables in FOR_LET must be an ArrayList");
                            return null;
                        }
                        fnk fnkVar4 = (fnk) dskVarC21;
                        dsk dskVar12 = (dsk) arrayList.get(1);
                        dsk dskVar13 = (dsk) arrayList.get(2);
                        dsk dskVarC22 = fjkVar12.c(giVar, (dsk) arrayList.get(3));
                        gi giVarH2 = giVar.h();
                        for (int i3 = 0; i3 < fnkVar4.s(); i3++) {
                            String strF4 = fnkVar4.t(i3).f();
                            giVarH2.j(strF4, giVar.l(strF4));
                        }
                        while (fjkVar12.c(giVar, dskVar12).b().booleanValue()) {
                            dsk dskVarG6 = giVar.g((fnk) dskVarC22);
                            if (dskVarG6 instanceof kok) {
                                kok kokVar4 = (kok) dskVarG6;
                                String str9 = kokVar4.t;
                                if ("break".equals(str9)) {
                                    return dsk.i;
                                }
                                if ("return".equals(str9)) {
                                    return kokVar4;
                                }
                            }
                            gi giVarH3 = giVar.h();
                            for (int i4 = 0; i4 < fnkVar4.s(); i4++) {
                                String strF5 = fnkVar4.t(i4).f();
                                giVarH3.j(strF5, giVarH2.l(strF5));
                            }
                            giVarH3.f(dskVar13);
                            giVarH2 = giVarH3;
                        }
                        return dsk.i;
                    case 30:
                        u1l.a(3, "FOR_OF", arrayList);
                        if (arrayList.get(0) instanceof lsk) {
                            return e(new jtk(giVar, ((dsk) arrayList.get(0)).f(), (byte) 1), ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)), ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(2)));
                        }
                        ds.i("Variable name in FOR_OF must be a string");
                        return null;
                    case 31:
                        u1l.a(3, "FOR_OF_CONST", arrayList);
                        if (arrayList.get(0) instanceof lsk) {
                            return e(new jtk(giVar, ((dsk) arrayList.get(0)).f(), (byte) 0), ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)), ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(2)));
                        }
                        ds.i("Variable name in FOR_OF_CONST must be a string");
                        return null;
                    case 32:
                        u1l.a(3, "FOR_OF_LET", arrayList);
                        if (arrayList.get(0) instanceof lsk) {
                            return e(new fjk(giVar, ((dsk) arrayList.get(0)).f()), ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)), ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(2)));
                        }
                        ds.i("Variable name in FOR_OF_LET must be a string");
                        return null;
                    default:
                        b(str);
                        throw null;
                }
            case 5:
                otk otkVar5 = otk.t;
                int iOrdinal5 = u1l.e(str).ordinal();
                if (iOrdinal5 == 0) {
                    u1l.a(2, "ADD", arrayList);
                    dsk dskVarC23 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                    dsk dskVarC24 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                    lskVar = ((dskVarC23 instanceof frk) || (dskVarC23 instanceof lsk) || (dskVarC24 instanceof frk) || (dskVarC24 instanceof lsk)) ? new lsk(String.valueOf(dskVarC23.f()).concat(String.valueOf(dskVarC24.f()))) : new cpk(Double.valueOf(dskVarC24.e().doubleValue() + dskVarC23.e().doubleValue()));
                } else if (iOrdinal5 == 21) {
                    u1l.a(2, "DIVIDE", arrayList);
                    lskVar = new cpk(Double.valueOf(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue() / ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue()));
                } else {
                    if (iOrdinal5 == 59) {
                        u1l.a(2, "SUBTRACT", arrayList);
                        return new cpk(Double.valueOf(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue() + (-((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue())));
                    }
                    if (iOrdinal5 == 52 || iOrdinal5 == 53) {
                        u1l.a(2, str, arrayList);
                        dsk dskVarC25 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                        giVar.f((dsk) arrayList.get(1));
                        return dskVarC25;
                    }
                    if (iOrdinal5 == 55 || iOrdinal5 == 56) {
                        u1l.a(1, str, arrayList);
                        return ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                    }
                    switch (iOrdinal5) {
                        case 44:
                            u1l.a(2, "MODULUS", arrayList);
                            lskVar = new cpk(Double.valueOf(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue() % ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue()));
                            break;
                        case 45:
                            u1l.a(2, "MULTIPLY", arrayList);
                            return new cpk(Double.valueOf(((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1)).e().doubleValue() * ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue()));
                        case 46:
                            u1l.a(1, "NEGATE", arrayList);
                            return new cpk(Double.valueOf(-((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0)).e().doubleValue()));
                        default:
                            b(str);
                            throw null;
                    }
                }
                return lskVar;
            case 6:
                if (str == null || str.isEmpty() || !giVar.i(str)) {
                    ds.i(bjb.p("Command not found: ", str));
                    return null;
                }
                dsk dskVarL = giVar.l(str);
                if (dskVarL instanceof upk) {
                    return ((upk) dskVarL).a(giVar, arrayList);
                }
                ds.i(lra.p("Function ", str, " is not defined"));
                return null;
            default:
                otk otkVar6 = otk.t;
                int iOrdinal6 = u1l.e(str).ordinal();
                if (iOrdinal6 == 3) {
                    u1l.a(2, "ASSIGN", arrayList);
                    dsk dskVarC26 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                    if (!(dskVarC26 instanceof lsk)) {
                        ds.i(bjb.p("Expected string for assign var. got ", dskVarC26.getClass().getCanonicalName()));
                        return null;
                    }
                    String str10 = ((lsk) dskVarC26).q;
                    if (!giVar.i(str10)) {
                        ds.i(bjb.p("Attempting to assign undefined value ", str10));
                        return null;
                    }
                    dsk dskVarC27 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                    giVar.j(str10, dskVarC27);
                    return dskVarC27;
                }
                if (iOrdinal6 == 14) {
                    u1l.b(2, "CONST", arrayList);
                    if (arrayList.size() % 2 != 0) {
                        ds.i(bjb.C(arrayList.size(), "CONST requires an even number of arguments, found "));
                        return null;
                    }
                    while (i < arrayList.size() - 1) {
                        dsk dskVarC28 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(i));
                        if (!(dskVarC28 instanceof lsk)) {
                            ds.i(bjb.p("Expected string for const name. got ", dskVarC28.getClass().getCanonicalName()));
                            return null;
                        }
                        String str11 = ((lsk) dskVarC28).q;
                        giVar.k(str11, ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(i + 1)));
                        ((HashMap) giVar.d).put(str11, Boolean.TRUE);
                        i += 2;
                    }
                    return dsk.i;
                }
                if (iOrdinal6 == 24) {
                    u1l.b(1, "EXPRESSION_LIST", arrayList);
                    fnkVar = dsk.i;
                    while (i < arrayList.size()) {
                        dsk dskVarC29 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(i));
                        if (dskVarC29 instanceof kok) {
                            ds.r("ControlValue cannot be in an expression list");
                            return null;
                        }
                        i++;
                        fnkVar = dskVarC29;
                    }
                } else {
                    if (iOrdinal6 == 33) {
                        u1l.a(1, "GET", arrayList);
                        dsk dskVarC30 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                        if (dskVarC30 instanceof lsk) {
                            return giVar.l(((lsk) dskVarC30).q);
                        }
                        ds.i(bjb.p("Expected string for get var. got ", dskVarC30.getClass().getCanonicalName()));
                        return null;
                    }
                    if (iOrdinal6 == 49) {
                        u1l.a(0, "NULL", arrayList);
                        return dsk.j;
                    }
                    if (iOrdinal6 == 58) {
                        u1l.a(3, "SET_PROPERTY", arrayList);
                        dsk dskVar14 = (dsk) arrayList.get(0);
                        fjk fjkVar13 = (fjk) giVar.b;
                        fjk fjkVar14 = (fjk) giVar.b;
                        dsk dskVarC31 = fjkVar13.c(giVar, dskVar14);
                        dsk dskVarC32 = fjkVar14.c(giVar, (dsk) arrayList.get(1));
                        dsk dskVarC33 = fjkVar14.c(giVar, (dsk) arrayList.get(2));
                        if (dskVarC31 == dsk.i || dskVarC31 == dsk.j) {
                            ds.r(cg5.n("Can't set property ", dskVarC32.f(), " of ", dskVarC31.f()));
                            return null;
                        }
                        if ((dskVarC31 instanceof fnk) && (dskVarC32 instanceof cpk)) {
                            ((fnk) dskVarC31).u(((cpk) dskVarC32).q.intValue(), dskVarC33);
                        } else if (dskVarC31 instanceof frk) {
                            ((frk) dskVarC31).k(dskVarC32.f(), dskVarC33);
                        }
                        return dskVarC33;
                    }
                    if (iOrdinal6 != 17) {
                        if (iOrdinal6 != 18) {
                            if (iOrdinal6 == 35 || iOrdinal6 == 36) {
                                u1l.a(2, "GET_PROPERTY", arrayList);
                                dsk dskVarC34 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                                dsk dskVarC35 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(1));
                                if ((dskVarC34 instanceof fnk) && u1l.d(dskVarC35)) {
                                    return ((fnk) dskVarC34).t(dskVarC35.e().intValue());
                                }
                                if (dskVarC34 instanceof frk) {
                                    return ((frk) dskVarC34).i(dskVarC35.f());
                                }
                                if (dskVarC34 instanceof lsk) {
                                    if ("length".equals(dskVarC35.f())) {
                                        return new cpk(Double.valueOf(((lsk) dskVarC34).q.length()));
                                    }
                                    if (u1l.d(dskVarC35)) {
                                        double dDoubleValue = dskVarC35.e().doubleValue();
                                        String str12 = ((lsk) dskVarC34).q;
                                        if (dDoubleValue < str12.length()) {
                                            return new lsk(String.valueOf(str12.charAt(dskVarC35.e().intValue())));
                                        }
                                    }
                                }
                                return dsk.i;
                            }
                            switch (iOrdinal6) {
                                case 62:
                                    u1l.a(1, "TYPEOF", arrayList);
                                    dsk dskVarC36 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(0));
                                    if (dskVarC36 instanceof osk) {
                                        str2 = "undefined";
                                    } else if (dskVarC36 instanceof unk) {
                                        str2 = "boolean";
                                    } else if (dskVarC36 instanceof cpk) {
                                        str2 = "number";
                                    } else if (dskVarC36 instanceof lsk) {
                                        str2 = "string";
                                    } else if (dskVarC36 instanceof csk) {
                                        str2 = "function";
                                    } else {
                                        if ((dskVarC36 instanceof gsk) || (dskVarC36 instanceof kok)) {
                                            throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", dskVarC36));
                                        }
                                        str2 = "object";
                                    }
                                    return new lsk(str2);
                                case 63:
                                    u1l.a(0, "UNDEFINED", arrayList);
                                    return dsk.i;
                                case 64:
                                    u1l.b(1, "VAR", arrayList);
                                    int size = arrayList.size();
                                    while (i < size) {
                                        Object obj = arrayList.get(i);
                                        i++;
                                        dsk dskVarC37 = ((fjk) giVar.b).c(giVar, (dsk) obj);
                                        if (!(dskVarC37 instanceof lsk)) {
                                            ds.i(bjb.p("Expected string for var name. got ", dskVarC37.getClass().getCanonicalName()));
                                            return null;
                                        }
                                        giVar.k(((lsk) dskVarC37).q, dsk.i);
                                    }
                                    return dsk.i;
                                default:
                                    b(str);
                                    throw null;
                            }
                        }
                        if (arrayList.isEmpty()) {
                            return new yrk();
                        }
                        if (arrayList.size() % 2 != 0) {
                            ds.i(bjb.C(arrayList.size(), "CREATE_OBJECT requires an even number of arguments, found "));
                            return null;
                        }
                        fnkVar = new yrk();
                        while (i < arrayList.size() - 1) {
                            dsk dskVarC38 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(i));
                            dsk dskVarC39 = ((fjk) giVar.b).c(giVar, (dsk) arrayList.get(i + 1));
                            if ((dskVarC38 instanceof kok) || (dskVarC39 instanceof kok)) {
                                ds.r("Failed to evaluate map entry");
                                return null;
                            }
                            fnkVar.k(dskVarC38.f(), dskVarC39);
                            i += 2;
                        }
                    } else {
                        if (arrayList.isEmpty()) {
                            return new fnk();
                        }
                        fnkVar = new fnk();
                        int size2 = arrayList.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList.get(i5);
                            i5++;
                            dsk dskVarC40 = ((fjk) giVar.b).c(giVar, (dsk) obj2);
                            if (dskVarC40 instanceof kok) {
                                ds.r("Failed to evaluate array element");
                                return null;
                            }
                            fnkVar.u(i, dskVarC40);
                            i++;
                        }
                    }
                }
                return fnkVar;
        }
    }

    public final void b(String str) {
        if (!this.a.contains(u1l.e(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
