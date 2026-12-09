package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ll9 implements a67 {
    public static final List a = bn1.O("/sync", "/users", "/oauth");
    public static final List b = bn1.O("/shows/", "/movies/", "/seasons/", "/people/", "/search/", "/genres/", "/certifications/");

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x0094 A[LOOP:3: B:30:0x007d->B:34:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:1: B:47:0x00cd->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[LOOP:2: B:57:0x00f8->B:73:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0096 A[EDGE_INSN: B:74:0x0096->B:35:0x0096 BREAK  A[LOOP:3: B:30:0x007d->B:34:0x0094], SYNTHETIC] */
    @Override // defpackage.a67
    public final obd a(dzc dzcVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        int i3;
        Collection<String> collectionUnmodifiableList;
        List list;
        Iterator it;
        List listL1;
        Iterator it2;
        bad badVar = dzcVar.e;
        obd obdVarB = dzcVar.b(badVar);
        String str = badVar.b;
        br6 br6Var = badVar.a;
        if (e77.i(str, "GET") && obdVarB.I) {
            String strB = br6Var.b();
            List list2 = a;
            if (list2 == null || !list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (edg.E0(strB, (String) it3.next(), false)) {
                    }
                }
                if (!xcg.K0(strB, "/progress", false) && !xcg.K0(strB, "/comments", false) && !xcg.K0(strB, "/episodes", false)) {
                    arrayList = br6Var.f;
                    if (arrayList == null) {
                        collectionUnmodifiableList = mp4.q;
                    } else {
                        arrayList2 = new ArrayList(4);
                        s47 s47VarY = zsk.Y(zsk.b0(0, arrayList.size()), 2);
                        i = s47VarY.q;
                        i2 = s47VarY.t;
                        i3 = s47VarY.u;
                        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
                            while (true) {
                                if ("append".equals(arrayList.get(i))) {
                                    arrayList2.add(arrayList.get(i + 1));
                                }
                                if (i == i2) {
                                    break;
                                }
                                i += i3;
                            }
                        }
                        collectionUnmodifiableList = Collections.unmodifiableList(arrayList2);
                        collectionUnmodifiableList.getClass();
                    }
                    if (collectionUnmodifiableList.isEmpty()) {
                        list = b;
                        if (list != null) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (edg.E0(strB, (String) it.next(), false)) {
                                    nbd nbdVarG = obdVarB.g();
                                    nbdVarG.c("Cache-Control", "public, max-age=1800");
                                    nbdVarG.f.c("Pragma");
                                    return nbdVarG.a();
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (edg.E0(strB, (String) it.next(), false)) {
                                    nbd nbdVarG2 = obdVarB.g();
                                    nbdVarG2.c("Cache-Control", "public, max-age=1800");
                                    nbdVarG2.f.c("Pragma");
                                    return nbdVarG2.a();
                                }
                            }
                        }
                    } else {
                        for (String str2 : collectionUnmodifiableList) {
                            if (str2 == null) {
                                str2 = "";
                            }
                            listL1 = xcg.l1(str2, new char[]{','}, 6);
                            if (!listL1.isEmpty()) {
                                it2 = listL1.iterator();
                                while (it2.hasNext()) {
                                    if (e77.i(xcg.y1((String) it2.next()).toString(), "episodes")) {
                                    }
                                }
                            }
                        }
                        list = b;
                        if (list != null || !list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (edg.E0(strB, (String) it.next(), false)) {
                                    nbd nbdVarG3 = obdVarB.g();
                                    nbdVarG3.c("Cache-Control", "public, max-age=1800");
                                    nbdVarG3.f.c("Pragma");
                                    return nbdVarG3.a();
                                }
                            }
                        }
                    }
                }
            } else if (!xcg.K0(strB, "/progress", false)) {
                arrayList = br6Var.f;
                if (arrayList == null) {
                    collectionUnmodifiableList = mp4.q;
                } else {
                    arrayList2 = new ArrayList(4);
                    s47 s47VarY2 = zsk.Y(zsk.b0(0, arrayList.size()), 2);
                    i = s47VarY2.q;
                    i2 = s47VarY2.t;
                    i3 = s47VarY2.u;
                    if (i3 > 0) {
                        while (true) {
                            if ("append".equals(arrayList.get(i))) {
                                arrayList2.add(arrayList.get(i + 1));
                            }
                            if (i == i2) {
                                break;
                                break;
                            }
                            i += i3;
                        }
                    } else {
                        while (true) {
                            if ("append".equals(arrayList.get(i))) {
                                arrayList2.add(arrayList.get(i + 1));
                            }
                            if (i == i2) {
                                break;
                                break;
                            }
                            i += i3;
                        }
                    }
                    collectionUnmodifiableList = Collections.unmodifiableList(arrayList2);
                    collectionUnmodifiableList.getClass();
                }
                if (collectionUnmodifiableList.isEmpty()) {
                    while (r8.hasNext()) {
                        if (str2 == null) {
                            str2 = "";
                        }
                        listL1 = xcg.l1(str2, new char[]{','}, 6);
                        if (!listL1.isEmpty()) {
                            it2 = listL1.iterator();
                            while (it2.hasNext()) {
                                if (e77.i(xcg.y1((String) it2.next()).toString(), "episodes")) {
                                }
                            }
                        }
                    }
                    list = b;
                    if (list != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (edg.E0(strB, (String) it.next(), false)) {
                                nbd nbdVarG4 = obdVarB.g();
                                nbdVarG4.c("Cache-Control", "public, max-age=1800");
                                nbdVarG4.f.c("Pragma");
                                return nbdVarG4.a();
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (edg.E0(strB, (String) it.next(), false)) {
                                nbd nbdVarG5 = obdVarB.g();
                                nbdVarG5.c("Cache-Control", "public, max-age=1800");
                                nbdVarG5.f.c("Pragma");
                                return nbdVarG5.a();
                            }
                        }
                    }
                } else {
                    list = b;
                    if (list != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (edg.E0(strB, (String) it.next(), false)) {
                                nbd nbdVarG6 = obdVarB.g();
                                nbdVarG6.c("Cache-Control", "public, max-age=1800");
                                nbdVarG6.f.c("Pragma");
                                return nbdVarG6.a();
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (edg.E0(strB, (String) it.next(), false)) {
                                nbd nbdVarG7 = obdVarB.g();
                                nbdVarG7.c("Cache-Control", "public, max-age=1800");
                                nbdVarG7.f.c("Pragma");
                                return nbdVarG7.a();
                            }
                        }
                    }
                }
            }
        }
        return obdVarB;
    }
}
