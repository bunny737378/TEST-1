package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class mlj {
    public static final long n;
    public static final Set o;
    public static final Set p;
    public final rkj a;
    public final xqj b;
    public final yy0 c;
    public final ate d;
    public final rud e;
    public final wu4 f;
    public final mv9 g;
    public final sc6 h;
    public final aea i;
    public final m45 j;
    public final w1j k;
    public final zsg l;
    public final ikj m;

    static {
        xw2 xw2Var = uk4.t;
        n = bki.d0(5, yk4.SECONDS);
        o = ze0.f1(new String[]{"planning", "dropped", "paused"});
        p = ze0.f1(new String[]{"movie", "show", "season", "episode"});
    }

    public mlj(rkj rkjVar, xqj xqjVar, yy0 yy0Var, ate ateVar, rud rudVar, wu4 wu4Var, mv9 mv9Var, sc6 sc6Var, aea aeaVar, m45 m45Var, w1j w1jVar, zsg zsgVar, ikj ikjVar) {
        rkjVar.getClass();
        xqjVar.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        sc6Var.getClass();
        aeaVar.getClass();
        m45Var.getClass();
        w1jVar.getClass();
        zsgVar.getClass();
        ikjVar.getClass();
        this.a = rkjVar;
        this.b = xqjVar;
        this.c = yy0Var;
        this.d = ateVar;
        this.e = rudVar;
        this.f = wu4Var;
        this.g = mv9Var;
        this.h = sc6Var;
        this.i = aeaVar;
        this.j = m45Var;
        this.k = w1jVar;
        this.l = zsgVar;
        this.m = ikjVar;
    }

    public static final ArrayList h(String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (e77.i(((plj) obj).n(), str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Long lD = ((plj) obj2).d();
            String strValueOf = lD != null ? String.valueOf(lD.longValue()) : null;
            if (strValueOf != null) {
                arrayList2.add(strValueOf);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[LOOP:1: B:103:0x02a5->B:117:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x01c1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0059 A[PHI: r1 r3 r8
      0x0059: PHI (r1v16 java.lang.Object) = (r1v15 java.lang.Object), (r1v1 java.lang.Object) binds: [B:48:0x0133, B:14:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r3v19 int) = (r3v17 int), (r3v20 int) binds: [B:48:0x0133, B:14:0x0052] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r8v6 java.util.ArrayList) = (r8v4 java.util.ArrayList), (r8v10 java.util.ArrayList) binds: [B:48:0x0133, B:14:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x006a A[PHI: r1 r3
      0x006a: PHI (r1v11 java.lang.Object) = (r1v10 java.lang.Object), (r1v1 java.lang.Object) binds: [B:42:0x010c, B:17:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x006a: PHI (r3v12 java.util.ArrayList) = (r3v8 java.util.ArrayList), (r3v16 java.util.ArrayList) binds: [B:42:0x010c, B:17:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff A[PHI: r3
      0x00ff: PHI (r3v8 java.util.ArrayList) = (r3v3 java.util.ArrayList), (r3v4 java.util.ArrayList), (r3v11 java.util.ArrayList) binds: [B:24:0x009b, B:40:0x00fe, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0125  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    /* JADX WARN: Code duplicated, block: B:56:0x015f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x0210  */
    /* JADX WARN: Code duplicated, block: B:86:0x021e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0246  */
    /* JADX WARN: Code duplicated, block: B:95:0x0282  */
    /* JADX WARN: Code duplicated, block: B:97:0x028e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0295  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fc, code lost:
    
        if (i(r8, r2) != r7) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.ArrayList r28, defpackage.la3 r29) throws defpackage.xvj {
        /*
            Method dump skipped, instruction units count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlj.a(java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:1: B:47:0x0128->B:82:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01a3 -> B:68:0x01ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.util.List r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlj.b(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0272  */
    /* JADX WARN: Code duplicated, block: B:104:0x027f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0285  */
    /* JADX WARN: Code duplicated, block: B:108:0x028c  */
    /* JADX WARN: Code duplicated, block: B:115:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[LOOP:0: B:107:0x028a->B:116:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x014d  */
    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0189  */
    /* JADX WARN: Code duplicated, block: B:59:0x018e  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x020c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x020f  */
    /* JADX WARN: Code duplicated, block: B:83:0x021d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0220  */
    /* JADX WARN: Code duplicated, block: B:87:0x022e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0231  */
    /* JADX WARN: Code duplicated, block: B:91:0x023f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0242  */
    /* JADX WARN: Code duplicated, block: B:95:0x0250  */
    /* JADX WARN: Code duplicated, block: B:96:0x0253  */
    public final Object c(ArrayList arrayList, la3 la3Var) {
        clj cljVar;
        List listY1;
        Iterator it;
        List list;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i;
        ArrayList arrayList4;
        int size2;
        int i2;
        Object objC;
        List list2;
        ArrayList arrayList5;
        plj pljVar;
        rtj rtjVar;
        slj sljVarG;
        String strB;
        slj sljVarG2;
        Boolean boolA;
        rtj rtjVar2;
        rtj rtjVar3;
        rtj rtjVar4;
        rtj rtjVar5;
        rtj rtjVar6;
        int iIntValue;
        plj pljVar2;
        slj sljVarG3;
        String strB2;
        int size3;
        int i3;
        Object obj;
        boolean z;
        if (la3Var instanceof clj) {
            cljVar = (clj) la3Var;
            int i4 = cljVar.A;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cljVar.A = i4 - Integer.MIN_VALUE;
            } else {
                cljVar = new clj(this, la3Var);
            }
        } else {
            cljVar = new clj(this, la3Var);
        }
        Object obj2 = cljVar.y;
        int i5 = cljVar.A;
        jc3 jc3Var = jc3.q;
        if (i5 != 0) {
            if (i5 == 1) {
                it = (Iterator) cljVar.x;
                list = cljVar.v;
                d26.N(obj2);
            } else {
                if (i5 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list2 = (List) cljVar.x;
                arrayList5 = cljVar.w;
                d26.N(obj2);
            }
            iIntValue = ((Number) obj2).intValue();
            arrayList2 = arrayList5;
            if (arrayList2 == null && arrayList2.isEmpty()) {
                z = false;
            } else {
                size3 = arrayList2.size();
                i3 = 0;
                while (i3 < size3) {
                    obj = arrayList2.get(i3);
                    i3++;
                    if (!list2.contains((plj) obj)) {
                        z = true;
                    }
                }
                z = false;
            }
            return new zkj(iIntValue, z);
        }
        ArrayList arrayListV = tb2.v(obj2);
        int size4 = arrayList.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj3 = arrayList.get(i6);
            i6++;
            plj pljVar3 = (plj) obj3;
            if (e77.i(pljVar3.b(), "notes") && pljVar3.d() != null && pljVar3.n() != null) {
                arrayListV.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size5 = arrayListV.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj4 = arrayListV.get(i7);
            i7++;
            plj pljVar4 = (plj) obj4;
            pljVar4.getClass();
            linkedHashMap.put(new k3b(pljVar4.n(), pljVar4.d()), pljVar4);
        }
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        listY1 = ql2.y1(collectionValues);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : listY1) {
            if (e77.i(((plj) obj5).m(), "removed")) {
                arrayList6.add(obj5);
            }
        }
        ArrayList arrayList7 = new ArrayList(rl2.t0(arrayList6, 10));
        int size6 = arrayList6.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj6 = arrayList6.get(i8);
            i8++;
            plj pljVar5 = (plj) obj6;
            arrayList7.add(pljVar5.n() + ":" + pljVar5.d());
        }
        if (!arrayList7.isEmpty()) {
            it = ql2.D0(arrayList7, 900).iterator();
            list = listY1;
        }
        arrayList2 = new ArrayList();
        for (Object obj7 : listY1) {
            if (!e77.i(((plj) obj7).m(), "removed")) {
                arrayList2.add(obj7);
            }
        }
        arrayList3 = new ArrayList();
        size = arrayList2.size();
        i = 0;
        while (i < size) {
            Object obj8 = arrayList2.get(i);
            i++;
            pljVar2 = (plj) obj8;
            if (!e77.i(pljVar2.m(), "added")) {
                sljVarG3 = pljVar2.g();
                if (sljVarG3 != null) {
                    strB2 = sljVarG3.b();
                } else {
                    strB2 = null;
                }
                if (strB2 == null && !xcg.X0(strB2)) {
                    arrayList3.add(obj8);
                }
            }
        }
        if (arrayList3.isEmpty()) {
            arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
            size2 = arrayList3.size();
            i2 = 0;
            while (i2 < size2) {
                Object obj9 = arrayList3.get(i2);
                i2++;
                pljVar = (plj) obj9;
                rtjVar = new rtj(pljVar.d(), pljVar.f(), pljVar.l(), pljVar.h());
                String strN = pljVar.n();
                sljVarG = pljVar.g();
                if (sljVarG != null) {
                    strB = sljVarG.b();
                } else {
                    strB = null;
                }
                sljVarG2 = pljVar.g();
                if (sljVarG2 != null) {
                    boolA = sljVarG2.a();
                } else {
                    boolA = null;
                }
                String strM = pljVar.m();
                String strA = pljVar.a();
                String strA2 = pljVar.a();
                if (e77.i(pljVar.n(), "movie")) {
                    rtjVar2 = rtjVar;
                } else {
                    rtjVar2 = null;
                }
                if (e77.i(pljVar.n(), "show")) {
                    rtjVar3 = rtjVar;
                } else {
                    rtjVar3 = null;
                }
                if (e77.i(pljVar.n(), "season")) {
                    rtjVar4 = rtjVar;
                } else {
                    rtjVar4 = null;
                }
                if (e77.i(pljVar.n(), "episode")) {
                    rtjVar5 = rtjVar;
                } else {
                    rtjVar5 = null;
                }
                if (e77.i(pljVar.n(), "person")) {
                    rtjVar6 = rtjVar;
                } else {
                    rtjVar6 = null;
                }
                arrayList4.add(new otj(strN, strB, boolA, strM, strA, strA2, rtjVar2, rtjVar3, rtjVar4, rtjVar5, rtjVar6));
            }
            cljVar.v = null;
            cljVar.w = arrayList2;
            cljVar.x = arrayList3;
            cljVar.A = 2;
            objC = this.b.c(arrayList4, cljVar);
            if (objC != jc3Var) {
                obj2 = objC;
                list2 = arrayList3;
                arrayList5 = arrayList2;
                iIntValue = ((Number) obj2).intValue();
                arrayList2 = arrayList5;
            }
            return jc3Var;
        }
        list2 = arrayList3;
        iIntValue = 0;
        if (arrayList2 == null) {
            size3 = arrayList2.size();
            i3 = 0;
            while (i3 < size3) {
                obj = arrayList2.get(i3);
                i3++;
                if (!list2.contains((plj) obj)) {
                    z = true;
                }
            }
            z = false;
        } else {
            size3 = arrayList2.size();
            i3 = 0;
            while (i3 < size3) {
                obj = arrayList2.get(i3);
                i3++;
                if (!list2.contains((plj) obj)) {
                    z = true;
                }
            }
            z = false;
        }
        return new zkj(iIntValue, z);
        while (it.hasNext()) {
            List list3 = (List) it.next();
            cljVar.v = list;
            cljVar.w = null;
            cljVar.x = it;
            cljVar.A = 1;
            if (this.i.b(list3, cljVar) == jc3Var) {
                return jc3Var;
            }
        }
        listY1 = list;
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            if (!e77.i(((plj) obj7).m(), "removed")) {
                arrayList2.add(obj7);
            }
        }
        arrayList3 = new ArrayList();
        size = arrayList2.size();
        i = 0;
        while (i < size) {
            Object obj10 = arrayList2.get(i);
            i++;
            pljVar2 = (plj) obj10;
            if (!e77.i(pljVar2.m(), "added")) {
                sljVarG3 = pljVar2.g();
                if (sljVarG3 != null) {
                    strB2 = sljVarG3.b();
                } else {
                    strB2 = null;
                }
                if (strB2 == null) {
                }
            }
        }
        if (arrayList3.isEmpty()) {
            arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
            size2 = arrayList3.size();
            i2 = 0;
            while (i2 < size2) {
                Object obj11 = arrayList3.get(i2);
                i2++;
                pljVar = (plj) obj11;
                rtjVar = new rtj(pljVar.d(), pljVar.f(), pljVar.l(), pljVar.h());
                String strN2 = pljVar.n();
                sljVarG = pljVar.g();
                if (sljVarG != null) {
                    strB = sljVarG.b();
                } else {
                    strB = null;
                }
                sljVarG2 = pljVar.g();
                if (sljVarG2 != null) {
                    boolA = sljVarG2.a();
                } else {
                    boolA = null;
                }
                String strM2 = pljVar.m();
                String strA3 = pljVar.a();
                String strA4 = pljVar.a();
                if (e77.i(pljVar.n(), "movie")) {
                    rtjVar2 = rtjVar;
                } else {
                    rtjVar2 = null;
                }
                if (e77.i(pljVar.n(), "show")) {
                    rtjVar3 = rtjVar;
                } else {
                    rtjVar3 = null;
                }
                if (e77.i(pljVar.n(), "season")) {
                    rtjVar4 = rtjVar;
                } else {
                    rtjVar4 = null;
                }
                if (e77.i(pljVar.n(), "episode")) {
                    rtjVar5 = rtjVar;
                } else {
                    rtjVar5 = null;
                }
                if (e77.i(pljVar.n(), "person")) {
                    rtjVar6 = rtjVar;
                } else {
                    rtjVar6 = null;
                }
                arrayList4.add(new otj(strN2, strB, boolA, strM2, strA3, strA4, rtjVar2, rtjVar3, rtjVar4, rtjVar5, rtjVar6));
            }
            cljVar.v = null;
            cljVar.w = arrayList2;
            cljVar.x = arrayList3;
            cljVar.A = 2;
            objC = this.b.c(arrayList4, cljVar);
            if (objC != jc3Var) {
                obj2 = objC;
                list2 = arrayList3;
                arrayList5 = arrayList2;
                iIntValue = ((Number) obj2).intValue();
                arrayList2 = arrayList5;
            }
            return jc3Var;
        }
        list2 = arrayList3;
        iIntValue = 0;
        if (arrayList2 == null) {
            size3 = arrayList2.size();
            i3 = 0;
            while (i3 < size3) {
                obj = arrayList2.get(i3);
                i3++;
                if (!list2.contains((plj) obj)) {
                    z = true;
                }
            }
            z = false;
        } else {
            size3 = arrayList2.size();
            i3 = 0;
            while (i3 < size3) {
                obj = arrayList2.get(i3);
                i3++;
                if (!list2.contains((plj) obj)) {
                    z = true;
                }
            }
            z = false;
        }
        return new zkj(iIntValue, z);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x0206  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0229  */
    /* JADX WARN: Code duplicated, block: B:86:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x01bf A[SYNTHETIC] */
    public final Object d(ArrayList arrayList, la3 la3Var) {
        dlj dljVar;
        ArrayList arrayList2;
        int iIntValue;
        ArrayList arrayList3;
        int i;
        String strI;
        ArrayList arrayList4;
        int iIntValue2;
        ArrayList arrayList5;
        int size;
        int i2;
        ArrayList arrayList6;
        Object obj;
        ArrayList arrayList7;
        int size2;
        int i3;
        String strI2;
        if (la3Var instanceof dlj) {
            dljVar = (dlj) la3Var;
            int i4 = dljVar.B;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dljVar.B = i4 - Integer.MIN_VALUE;
            } else {
                dljVar = new dlj(this, la3Var);
            }
        } else {
            dljVar = new dlj(this, la3Var);
        }
        Object objC = dljVar.z;
        int i5 = dljVar.B;
        int i6 = 0;
        rkj rkjVar = this.a;
        Object obj2 = jc3.q;
        if (i5 == 0) {
            ArrayList arrayListV = tb2.v(objC);
            int size3 = arrayList.size();
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList.get(i7);
                i7++;
                plj pljVar = (plj) obj3;
                if (e77.i(pljVar.b(), "watched") && (strI = pljVar.i()) != null && !xcg.X0(strI) && (e77.i(pljVar.n(), "movie") || e77.i(pljVar.n(), "episode"))) {
                    arrayListV.add(obj3);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size4 = arrayListV.size();
            int i8 = 0;
            while (i8 < size4) {
                Object obj4 = arrayListV.get(i8);
                i8++;
                plj pljVar2 = (plj) obj4;
                pljVar2.getClass();
                String strI3 = pljVar2.i();
                if (strI3 != null) {
                    linkedHashMap.put(strI3, pljVar2);
                }
            }
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            List listY1 = ql2.y1(collectionValues);
            arrayList2 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            for (Object obj5 : listY1) {
                if (e77.i(((plj) obj5).m(), "removed")) {
                    arrayList2.add(obj5);
                } else {
                    arrayList8.add(obj5);
                }
            }
            if (arrayList8.isEmpty()) {
                iIntValue = 0;
                if (!arrayList2.isEmpty()) {
                    arrayList7 = new ArrayList();
                    size2 = arrayList2.size();
                    while (i6 < size2) {
                        Object obj6 = arrayList2.get(i6);
                        i6++;
                        strI2 = ((plj) obj6).i();
                        if (strI2 != null) {
                            arrayList7.add(strI2);
                        }
                    }
                    dljVar.v = null;
                    dljVar.w = null;
                    dljVar.x = iIntValue;
                    dljVar.B = 4;
                    if (j(arrayList7, dljVar) != obj2) {
                        i3 = iIntValue;
                        iIntValue = i3;
                    }
                }
                return new Integer(iIntValue);
            }
            arrayList3 = new ArrayList(rl2.t0(arrayList8, 10));
            int size5 = arrayList8.size();
            int i9 = 0;
            while (i9 < size5) {
                Object obj7 = arrayList8.get(i9);
                i9++;
                plj pljVar3 = (plj) obj7;
                arrayList3.add(new gfj(pljVar3.n(), pljVar3.d(), pljVar3.e(), pljVar3.f(), pljVar3.k(), pljVar3.l(), pljVar3.h(), pljVar3.i(), pljVar3.o(), pljVar3.p(), null, null, null, null, 30736));
            }
            dljVar.v = arrayList2;
            dljVar.w = arrayList3;
            dljVar.x = 0;
            dljVar.B = 1;
            if (l(arrayList3, dljVar) != obj2) {
                i = 0;
            }
            return obj2;
        }
        if (i5 == 1) {
            i = dljVar.x;
            ArrayList arrayList9 = dljVar.w;
            arrayList2 = dljVar.v;
            d26.N(objC);
            arrayList3 = arrayList9;
        } else {
            if (i5 == 2) {
                i = dljVar.y;
                arrayList4 = dljVar.w;
                ArrayList arrayList10 = dljVar.v;
                d26.N(objC);
                arrayList2 = arrayList10;
                iIntValue2 = i + ((Number) objC).intValue();
                arrayList5 = new ArrayList();
                size = arrayList4.size();
                i2 = 0;
                while (i2 < size) {
                    obj = arrayList4.get(i2);
                    i2++;
                    if (e77.i(((gfj) obj).k(), "movie")) {
                        arrayList5.add(obj);
                    }
                }
                dljVar.v = arrayList2;
                dljVar.w = null;
                dljVar.x = iIntValue2;
                dljVar.y = iIntValue2;
                dljVar.B = 3;
                objC = rkjVar.c(arrayList5, dljVar);
                if (objC != obj2) {
                    arrayList6 = arrayList2;
                    iIntValue = ((Number) objC).intValue() + iIntValue2;
                    arrayList2 = arrayList6;
                    if (!arrayList2.isEmpty()) {
                        arrayList7 = new ArrayList();
                        size2 = arrayList2.size();
                        while (i6 < size2) {
                            Object obj8 = arrayList2.get(i6);
                            i6++;
                            strI2 = ((plj) obj8).i();
                            if (strI2 != null) {
                                arrayList7.add(strI2);
                            }
                        }
                        dljVar.v = null;
                        dljVar.w = null;
                        dljVar.x = iIntValue;
                        dljVar.B = 4;
                        if (j(arrayList7, dljVar) != obj2) {
                            i3 = iIntValue;
                        }
                    }
                    return new Integer(iIntValue);
                }
                return obj2;
            }
            if (i5 == 3) {
                iIntValue2 = dljVar.y;
                arrayList6 = dljVar.v;
                d26.N(objC);
                iIntValue = ((Number) objC).intValue() + iIntValue2;
                arrayList2 = arrayList6;
                if (!arrayList2.isEmpty()) {
                    arrayList7 = new ArrayList();
                    size2 = arrayList2.size();
                    while (i6 < size2) {
                        Object obj9 = arrayList2.get(i6);
                        i6++;
                        strI2 = ((plj) obj9).i();
                        if (strI2 != null) {
                            arrayList7.add(strI2);
                        }
                    }
                    dljVar.v = null;
                    dljVar.w = null;
                    dljVar.x = iIntValue;
                    dljVar.B = 4;
                    if (j(arrayList7, dljVar) != obj2) {
                        i3 = iIntValue;
                    }
                    return obj2;
                }
                return new Integer(iIntValue);
            }
            if (i5 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = dljVar.x;
            d26.N(objC);
        }
        iIntValue = i3;
        return new Integer(iIntValue);
        ArrayList arrayList11 = new ArrayList();
        int size6 = arrayList3.size();
        int i10 = 0;
        while (i10 < size6) {
            Object obj10 = arrayList3.get(i10);
            i10++;
            if (e77.i(((gfj) obj10).k(), "episode")) {
                arrayList11.add(obj10);
            }
        }
        dljVar.v = arrayList2;
        dljVar.w = arrayList3;
        dljVar.x = i;
        dljVar.y = i;
        dljVar.B = 2;
        Object objB = rkjVar.b(arrayList11, dljVar);
        if (objB != obj2) {
            arrayList4 = arrayList3;
            objC = objB;
            iIntValue2 = i + ((Number) objC).intValue();
            arrayList5 = new ArrayList();
            size = arrayList4.size();
            i2 = 0;
            while (i2 < size) {
                obj = arrayList4.get(i2);
                i2++;
                if (e77.i(((gfj) obj).k(), "movie")) {
                    arrayList5.add(obj);
                }
            }
            dljVar.v = arrayList2;
            dljVar.w = null;
            dljVar.x = iIntValue2;
            dljVar.y = iIntValue2;
            dljVar.B = 3;
            objC = rkjVar.c(arrayList5, dljVar);
            if (objC != obj2) {
                arrayList6 = arrayList2;
                iIntValue = ((Number) objC).intValue() + iIntValue2;
                arrayList2 = arrayList6;
                if (!arrayList2.isEmpty()) {
                    arrayList7 = new ArrayList();
                    size2 = arrayList2.size();
                    while (i6 < size2) {
                        Object obj11 = arrayList2.get(i6);
                        i6++;
                        strI2 = ((plj) obj11).i();
                        if (strI2 != null) {
                            arrayList7.add(strI2);
                        }
                    }
                    dljVar.v = null;
                    dljVar.w = null;
                    dljVar.x = iIntValue;
                    dljVar.B = 4;
                    if (j(arrayList7, dljVar) != obj2) {
                        i3 = iIntValue;
                        iIntValue = i3;
                    }
                }
                return new Integer(iIntValue);
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x010b  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
    /* JADX WARN: Code duplicated, block: B:56:0x0148  */
    /* JADX WARN: Code duplicated, block: B:58:0x015a A[LOOP:3: B:57:0x0158->B:58:0x015a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:0: B:68:0x01c2->B:76:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ee, code lost:
    
        if (r1 != r9) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.util.ArrayList r31, defpackage.la3 r32) throws defpackage.xvj {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlj.e(java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ArrayList arrayList, la3 la3Var) throws xvj {
        flj fljVar;
        if (la3Var instanceof flj) {
            fljVar = (flj) la3Var;
            int i = fljVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fljVar.x = i - Integer.MIN_VALUE;
            } else {
                fljVar = new flj(this, la3Var);
            }
        } else {
            fljVar = new flj(this, la3Var);
        }
        Object objB = fljVar.v;
        int i2 = fljVar.x;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(objB);
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                plj pljVar = (plj) obj;
                if (ql2.E0(o, pljVar.b()) && pljVar.d() != null && (e77.i(pljVar.n(), "show") || (e77.i(pljVar.n(), "movie") && !e77.i(pljVar.b(), "paused")))) {
                    arrayListV.add(obj);
                }
            }
            ryi ryiVar = new ryi((byte) 20);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayListV.size();
            while (i3 < size2) {
                Object obj2 = arrayListV.get(i3);
                i3++;
                plj pljVar2 = (plj) obj2;
                linkedHashMap.put(ryiVar.j(pljVar2), pljVar2);
            }
            Collection collectionValues = linkedHashMap.values();
            collectionValues.getClass();
            List listY1 = ql2.y1(collectionValues);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : listY1) {
                plj pljVar3 = (plj) obj3;
                if (!e77.i(pljVar3.m(), "removed")) {
                    String strN = pljVar3.n();
                    if (strN == null) {
                        strN = "";
                    }
                    Long lD = pljVar3.d();
                    long jLongValue = lD != null ? lD.longValue() : 0L;
                    ikj ikjVar = this.m;
                    ikjVar.getClass();
                    Long l = (Long) ikjVar.d.c(strN + ":" + jLongValue);
                    if (l != null) {
                        long jLongValue2 = l.longValue();
                        gu3 gu3Var = gu3.a;
                        if (jLongValue2 < gu3.A() - 60000) {
                        }
                    }
                }
                arrayList2.add(obj3);
            }
            if (!arrayList2.isEmpty()) {
                wv0 wv0Var = wv0.x;
                a09 a09Var = new a09(arrayList2, this, null);
                fljVar.x = 1;
                objB = this.c.b(wv0Var, a09Var, fljVar);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objB);
        if (((woi) objB) == null) {
            throw new xvj("Active backend changed mid-pull");
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc A[LOOP:6: B:43:0x00fa->B:44:0x00fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0132  */
    /* JADX WARN: Code duplicated, block: B:54:0x0157  */
    /* JADX WARN: Code duplicated, block: B:65:0x0190 A[LOOP:3: B:64:0x018e->B:65:0x0190, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:0: B:67:0x01c9->B:77:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:? A[LOOP:1: B:46:0x012c->B:81:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0151 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[LOOP:4: B:27:0x009e->B:97:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00fc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0190, please report this as an issue */
    public final Object g(ArrayList arrayList, la3 la3Var) {
        glj gljVar;
        List list;
        Iterator it;
        List list2;
        Iterator it2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i;
        Iterator it3;
        List list3;
        plj pljVar;
        List list4;
        ArrayList arrayList4;
        ArrayList arrayList5;
        int size2;
        int i2;
        Iterator it4;
        plj pljVar2;
        List list5;
        List list6;
        if (la3Var instanceof glj) {
            gljVar = (glj) la3Var;
            int i3 = gljVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gljVar.z = i3 - Integer.MIN_VALUE;
            } else {
                gljVar = new glj(this, la3Var);
            }
        } else {
            gljVar = new glj(this, la3Var);
        }
        Object obj = gljVar.x;
        int i4 = gljVar.z;
        jc3 jc3Var = jc3.q;
        if (i4 != 0) {
            if (i4 == 1) {
                Iterator it5 = gljVar.w;
                List list7 = gljVar.v;
                d26.N(obj);
                it = it5;
                list = list7;
            } else if (i4 == 2) {
                it2 = gljVar.w;
                list2 = gljVar.v;
                d26.N(obj);
                while (it2.hasNext()) {
                    list4 = (List) it2.next();
                    gljVar.v = list2;
                    gljVar.w = it2;
                    gljVar.z = 2;
                    if (this.d.A(list4, gljVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    pljVar = (plj) obj2;
                    if (!e77.i(pljVar.n(), "season") && pljVar.f() != null && pljVar.h() != null) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    plj pljVar3 = (plj) obj3;
                    arrayList3.add(pljVar3.f() + ":" + pljVar3.h());
                }
                it3 = ql2.D0(arrayList3, 900).iterator();
                list3 = list2;
                while (it3.hasNext()) {
                    list5 = (List) it3.next();
                    gljVar.v = list3;
                    gljVar.w = it3;
                    gljVar.z = 3;
                    if (this.e.c(list5, gljVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                arrayList4 = new ArrayList();
                while (r3.hasNext()) {
                    pljVar2 = (plj) obj;
                    if (!e77.i(pljVar2.n(), "episode")) {
                    }
                }
                arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                size2 = arrayList4.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj4 = arrayList4.get(i2);
                    i2++;
                    plj pljVar4 = (plj) obj4;
                    arrayList5.add(pljVar4.f() + ":" + pljVar4.l() + ":" + pljVar4.h());
                }
                it4 = ql2.D0(arrayList5, 900).iterator();
            } else if (i4 == 3) {
                it3 = gljVar.w;
                list3 = gljVar.v;
                d26.N(obj);
                while (it3.hasNext()) {
                    list5 = (List) it3.next();
                    gljVar.v = list3;
                    gljVar.w = it3;
                    gljVar.z = 3;
                    if (this.e.c(list5, gljVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                arrayList4 = new ArrayList();
                for (Object obj5 : list3) {
                    pljVar2 = (plj) obj5;
                    if (!e77.i(pljVar2.n(), "episode") && pljVar2.f() != null && pljVar2.l() != null && pljVar2.h() != null) {
                        arrayList4.add(obj5);
                    }
                }
                arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                size2 = arrayList4.size();
                i2 = 0;
                while (i2 < size2) {
                    Object obj6 = arrayList4.get(i2);
                    i2++;
                    plj pljVar5 = (plj) obj6;
                    arrayList5.add(pljVar5.f() + ":" + pljVar5.l() + ":" + pljVar5.h());
                }
                it4 = ql2.D0(arrayList5, 900).iterator();
            } else {
                if (i4 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it4 = gljVar.w;
                d26.N(obj);
            }
            while (it4.hasNext()) {
                list6 = (List) it4.next();
                gljVar.v = null;
                gljVar.w = it4;
                gljVar.z = 4;
                if (this.f.a(list6, gljVar) == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        d26.N(obj);
        list = arrayList;
        it = ql2.D0(h("movie", list), 900).iterator();
        while (it.hasNext()) {
            List list8 = (List) it.next();
            gljVar.v = list;
            gljVar.w = it;
            gljVar.z = 1;
            if (this.g.s(list8, gljVar) == jc3Var) {
                return jc3Var;
            }
        }
        list2 = list;
        it2 = ql2.D0(h("show", list), 900).iterator();
        while (it2.hasNext()) {
            list4 = (List) it2.next();
            gljVar.v = list2;
            gljVar.w = it2;
            gljVar.z = 2;
            if (this.d.A(list4, gljVar) == jc3Var) {
                return jc3Var;
            }
        }
        arrayList2 = new ArrayList();
        while (r3.hasNext()) {
            pljVar = (plj) obj2;
            if (!e77.i(pljVar.n(), "season")) {
            }
        }
        arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        size = arrayList2.size();
        i = 0;
        while (i < size) {
            Object obj7 = arrayList2.get(i);
            i++;
            plj pljVar6 = (plj) obj7;
            arrayList3.add(pljVar6.f() + ":" + pljVar6.h());
        }
        it3 = ql2.D0(arrayList3, 900).iterator();
        list3 = list2;
        while (it3.hasNext()) {
            list5 = (List) it3.next();
            gljVar.v = list3;
            gljVar.w = it3;
            gljVar.z = 3;
            if (this.e.c(list5, gljVar) == jc3Var) {
                return jc3Var;
            }
        }
        arrayList4 = new ArrayList();
        while (r3.hasNext()) {
            pljVar2 = (plj) obj5;
            if (!e77.i(pljVar2.n(), "episode")) {
            }
        }
        arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
        size2 = arrayList4.size();
        i2 = 0;
        while (i2 < size2) {
            Object obj8 = arrayList4.get(i2);
            i2++;
            plj pljVar7 = (plj) obj8;
            arrayList5.add(pljVar7.f() + ":" + pljVar7.l() + ":" + pljVar7.h());
        }
        it4 = ql2.D0(arrayList5, 900).iterator();
        while (it4.hasNext()) {
            list6 = (List) it4.next();
            gljVar.v = null;
            gljVar.w = it4;
            gljVar.z = 4;
            if (this.f.a(list6, gljVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(ArrayList arrayList, la3 la3Var) {
        hlj hljVar;
        String strB;
        o37 o37VarB;
        o37 o37VarE;
        if (la3Var instanceof hlj) {
            hljVar = (hlj) la3Var;
            int i = hljVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hljVar.y = i - Integer.MIN_VALUE;
            } else {
                hljVar = new hlj(this, la3Var);
            }
        } else {
            hljVar = new hlj(this, la3Var);
        }
        Object objR = hljVar.w;
        int i2 = hljVar.y;
        woi woiVar = woi.a;
        zsg zsgVar = this.l;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objR);
            wv0 wv0Var = wv0.x;
            hljVar.v = arrayList;
            hljVar.y = 1;
            objR = zsgVar.r(wv0Var, hljVar);
            if (objR != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objR);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList = hljVar.v;
        d26.N(objR);
        if (objR == null) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                String strA = ((plj) obj).a();
                if (strA != null) {
                    gu3 gu3Var = gu3.a;
                    o37VarE = gu3.E(strA);
                } else {
                    o37VarE = null;
                }
                if (o37VarE != null) {
                    arrayList2.add(o37VarE);
                }
            }
            o37 o37Var = (o37) ql2.Z0(arrayList2);
            if (o37Var == null || (o37VarB = o37Var.b(n)) == null) {
                gu3 gu3Var2 = gu3.a;
                strB = gu3.B();
            } else {
                strB = o37VarB.toString();
            }
            wv0 wv0Var2 = wv0.x;
            hljVar.v = null;
            hljVar.y = 2;
            if (zsgVar.a0(wv0Var2, strB, hljVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r9 != r5) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
    
        if (r9 == r5) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0069 -> B:21:0x006b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.util.ArrayList r8, defpackage.la3 r9) throws defpackage.xvj {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.ilj
            if (r0 == 0) goto L13
            r0 = r9
            ilj r0 = (defpackage.ilj) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            ilj r0 = new ilj
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L39
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
            defpackage.d26.N(r9)
            goto L8f
        L29:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r4
        L2f:
            java.util.Iterator r8 = r0.w
            java.util.Collection r1 = r0.v
            java.util.Collection r1 = (java.util.Collection) r1
            defpackage.d26.N(r9)
            goto L6b
        L39:
            defpackage.d26.N(r9)
            r9 = 900(0x384, float:1.261E-42)
            java.util.ArrayList r8 = defpackage.ql2.D0(r8, r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r8.iterator()
            r1 = r9
        L4c:
            boolean r9 = r8.hasNext()
            jc3 r5 = defpackage.jc3.q
            if (r9 == 0) goto L71
            java.lang.Object r9 = r8.next()
            java.util.List r9 = (java.util.List) r9
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6
            r0.v = r6
            r0.w = r8
            r0.z = r3
            w1j r6 = r7.k
            java.lang.Object r9 = r6.j(r9, r0)
            if (r9 == r5) goto L8e
        L6b:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            defpackage.vl2.x0(r1, r9)
            goto L4c
        L71:
            java.util.List r1 = (java.util.List) r1
            boolean r8 = r1.isEmpty()
            if (r8 != 0) goto L93
            wv0 r8 = defpackage.wv0.x
            jlj r9 = new jlj
            r9.<init>(r1, r7, r4)
            r0.v = r4
            r0.w = r4
            r0.z = r2
            yy0 r7 = r7.c
            java.lang.Object r9 = r7.b(r8, r9, r0)
            if (r9 != r5) goto L8f
        L8e:
            return r5
        L8f:
            woi r9 = (defpackage.woi) r9
            if (r9 == 0) goto L96
        L93:
            woi r7 = defpackage.woi.a
            return r7
        L96:
            xvj r7 = new xvj
            java.lang.String r8 = "Active backend changed mid-pull"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlj.j(java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149 A[PHI: r1 r2 r4
      0x0149: PHI (r1v8 java.lang.String) = 
      (r1v5 java.lang.String)
      (r1v5 java.lang.String)
      (r1v5 java.lang.String)
      (r1v5 java.lang.String)
      (r1v10 java.lang.String)
      (r1v12 java.lang.String)
     binds: [B:54:0x012c, B:45:0x00fc, B:30:0x00b3, B:32:0x00bb, B:60:0x0147, B:43:0x00f2] A[DONT_GENERATE, DONT_INLINE]
      0x0149: PHI (r2v5 boolean) = (r2v4 boolean), (r2v4 boolean), (r2v4 boolean), (r2v4 boolean), (r2v6 boolean), (r2v7 boolean) binds: [B:54:0x012c, B:45:0x00fc, B:30:0x00b3, B:32:0x00bb, B:60:0x0147, B:43:0x00f2] A[DONT_GENERATE, DONT_INLINE]
      0x0149: PHI (r4v6 java.util.Iterator) = 
      (r4v4 java.util.Iterator)
      (r4v4 java.util.Iterator)
      (r4v4 java.util.Iterator)
      (r4v4 java.util.Iterator)
      (r4v7 java.util.Iterator)
      (r4v9 java.util.Iterator)
     binds: [B:54:0x012c, B:45:0x00fc, B:30:0x00b3, B:32:0x00bb, B:60:0x0147, B:43:0x00f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b3 -> B:61:0x0149). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00bb -> B:61:0x0149). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ef -> B:60:0x0147). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f2 -> B:61:0x0149). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00fc -> B:61:0x0149). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x012c -> B:61:0x0149). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0145 -> B:60:0x0147). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.lang.String r19, java.lang.String r20, java.util.ArrayList r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlj.k(java.lang.String, java.lang.String, java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1 A[LOOP:1: B:32:0x00bb->B:34:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        if (r1 != r5) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0099 -> B:27:0x009b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.util.ArrayList r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlj.l(java.util.ArrayList, la3):java.lang.Object");
    }
}
