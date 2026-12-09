package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class xwb extends ojg implements vt5 {
    public /* synthetic */ List A;
    public /* synthetic */ List B;
    public final /* synthetic */ ixb C;
    public ArrayList w;
    public ArrayList x;
    public Map y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwb(ixb ixbVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.C = ixbVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        xwb xwbVar = new xwb(this.C, (ja3) obj3);
        xwbVar.A = (List) obj;
        xwbVar.B = (List) obj2;
        return xwbVar.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:108:0x0177 A[EDGE_INSN: B:108:0x0177->B:56:0x0177 BREAK  A[LOOP:0: B:25:0x00b6->B:55:0x0151], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0250 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00be  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:30:0x0102  */
    /* JADX WARN: Code duplicated, block: B:33:0x0108  */
    /* JADX WARN: Code duplicated, block: B:34:0x010b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0111  */
    /* JADX WARN: Code duplicated, block: B:38:0x0114  */
    /* JADX WARN: Code duplicated, block: B:43:0x0122  */
    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    /* JADX WARN: Code duplicated, block: B:46:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x0143  */
    /* JADX WARN: Code duplicated, block: B:53:0x014c  */
    /* JADX WARN: Code duplicated, block: B:54:0x014f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0190  */
    /* JADX WARN: Code duplicated, block: B:63:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x01da  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x0207  */
    /* JADX WARN: Code duplicated, block: B:78:0x020c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0233  */
    /* JADX WARN: Code duplicated, block: B:89:0x0256  */
    /* JADX WARN: Code duplicated, block: B:94:0x0274 A[LOOP:4: B:93:0x0272->B:94:0x0274, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x0297  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object objL;
        Object objK;
        ArrayList arrayList3;
        Map map;
        ArrayList arrayList4;
        Map map2;
        ArrayList arrayList5;
        Iterator it;
        boolean zHasNext;
        mp4 mp4Var;
        ArrayList arrayList6;
        ArrayList arrayList7;
        Iterator it2;
        ArrayList arrayList8;
        Iterator it3;
        ArrayList arrayListF1;
        ArrayList arrayList9;
        int size;
        int i;
        ArrayList arrayList10;
        int size2;
        int i2;
        ArrayList arrayList11;
        Object obj2;
        String str;
        String str2;
        String str3;
        rb9 rb9Var;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Integer num;
        int iIntValue;
        String str10;
        rb9 rb9Var2;
        Integer num2;
        boolean z;
        boolean zJ0;
        Integer num3;
        boolean z2;
        boolean z3;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        List list = this.A;
        List<n0a> list2 = this.B;
        byte b = this.z;
        ixb ixbVar = this.C;
        char c = 2;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList.add(((fse) it4.next()).a.b);
            }
            arrayList2 = new ArrayList(rl2.t0(list2, 10));
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((n0a) it5.next()).b);
            }
            cd9 cd9Var = ixbVar.c;
            this.A = list;
            this.B = list2;
            this.w = arrayList;
            this.x = arrayList2;
            this.z = (byte) 1;
            objL = cd9Var.l(arrayList, this);
            if (objL != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            ArrayList arrayList12 = this.x;
            ArrayList arrayList13 = this.w;
            d26.N(obj);
            arrayList2 = arrayList12;
            arrayList = arrayList13;
            objL = obj;
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = this.y;
            ArrayList arrayList14 = this.x;
            ArrayList arrayList15 = this.w;
            d26.N(obj);
            arrayList3 = arrayList15;
            arrayList4 = arrayList14;
            objK = obj;
        }
        map2 = (Map) objK;
        arrayList5 = new ArrayList(rl2.t0(list, 10));
        it = list.iterator();
        while (true) {
            zHasNext = it.hasNext();
            mp4Var = mp4.q;
            if (zHasNext) {
                break;
            }
            fse fseVar = (fse) it.next();
            cze czeVar = fseVar.a;
            str10 = czeVar.g;
            rb9Var2 = (rb9) map.get(czeVar.b);
            String str17 = czeVar.b;
            char c2 = c;
            Integer num4 = czeVar.i;
            Integer num5 = czeVar.A;
            Double d = czeVar.B;
            Integer num6 = czeVar.c;
            Iterator it6 = it;
            String str18 = czeVar.d;
            num2 = czeVar.r;
            Map map3 = map;
            z = czeVar.o;
            zJ0 = o7g.j0(num2, czeVar.E);
            String str19 = czeVar.j;
            if ((32784 & 1024) != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            if ((32784 & 4096) != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            if ((32784 & 8192) != 0) {
                z3 = false;
            } else {
                z3 = zJ0;
            }
            str17.getClass();
            str10.getClass();
            if (rb9Var2 != null || (str11 = rb9Var2.g) == null) {
                str11 = str10;
            }
            if (rb9Var2 != null) {
                String str20 = rb9Var2.m;
                String str21 = rb9Var2.n;
                str12 = rb9Var2.i;
                str14 = str21;
                str13 = str20;
            } else {
                str12 = null;
                str13 = null;
                str14 = null;
            }
            if ((65477 & 2) != 0) {
                str15 = str10;
            } else {
                str15 = str11;
            }
            if ((65477 & 32) != 0) {
                str16 = null;
            } else {
                str16 = str12;
            }
            str15.getClass();
            arrayList5.add(new b4j(new rvb(str17, str15, num4, str13, str14, str16, num5, d, num6, str18, num3, true, z2, z3, str19, mp4Var), fseVar.b, czeVar.u));
            it = it6;
            c = c2;
            map = map3;
        }
        Map map4 = map;
        arrayList6 = new ArrayList(rl2.t0(list2, 10));
        for (n0a n0aVar : list2) {
            String str22 = n0aVar.b;
            str3 = n0aVar.f;
            rb9Var = (rb9) map2.get(str22);
            String str23 = n0aVar.b;
            Integer num7 = n0aVar.g;
            Integer num8 = n0aVar.o;
            Double d2 = n0aVar.p;
            Integer num9 = n0aVar.c;
            String str24 = n0aVar.d;
            String str25 = n0aVar.q;
            str23.getClass();
            str3.getClass();
            Map map5 = map2;
            if (rb9Var != null || (str4 = rb9Var.g) == null) {
                str4 = str3;
            }
            str5 = str4;
            if (rb9Var != null) {
                String str26 = rb9Var.m;
                String str27 = rb9Var.n;
                str6 = rb9Var.i;
                str8 = str27;
                str7 = str26;
            } else {
                str6 = null;
                str7 = null;
                str8 = null;
            }
            if ((65477 & 2) != 0) {
                str5 = str3;
            }
            if ((65477 & 32) != 0) {
                str9 = null;
            } else {
                str9 = str6;
            }
            str5.getClass();
            rvb rvbVar = new rvb(str23, str5, num7, str7, str8, str9, num8, d2, num9, str24, null, false, false, false, str25, mp4Var);
            num = n0aVar.o;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i3 = n0aVar.s;
            arrayList6.add(new r3j(rvbVar, iIntValue * i3, i3, n0aVar.k));
            map2 = map5;
        }
        Map map6 = map2;
        Collection collectionValues = map4.values();
        arrayList7 = new ArrayList();
        it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            str2 = ((rb9) it2.next()).r;
            if (str2 != null) {
                arrayList7.add(str2);
            }
        }
        Collection collectionValues2 = map6.values();
        arrayList8 = new ArrayList();
        it3 = collectionValues2.iterator();
        while (it3.hasNext()) {
            str = ((rb9) it3.next()).r;
            if (str != null) {
                arrayList8.add(str);
            }
        }
        arrayListF1 = ql2.f1(arrayList7, arrayList8);
        arrayList9 = new ArrayList();
        size = arrayListF1.size();
        i = 0;
        while (i < size) {
            Object obj3 = arrayListF1.get(i);
            i++;
            vl2.x0(arrayList9, xcg.m1((String) obj3, new String[]{","}, 6));
        }
        arrayList10 = new ArrayList();
        size2 = arrayList9.size();
        i2 = 0;
        while (i2 < size2) {
            obj2 = arrayList9.get(i2);
            i2++;
            if (!xcg.X0((String) obj2)) {
                arrayList10.add(obj2);
            }
        }
        List listY1 = ql2.y1(ql2.C1(arrayList10));
        arrayList11 = new ArrayList();
        for (Object obj4 : listY1) {
            if (vbb.o0((String) obj4)) {
                arrayList11.add(obj4);
            }
        }
        return new sza(arrayList5, arrayList6, arrayList3, arrayList4, ql2.q1(ql2.m1(arrayList11), 5));
        Map map7 = (Map) objL;
        cd9 cd9Var2 = ixbVar.c;
        this.A = list;
        this.B = list2;
        this.w = arrayList;
        this.x = arrayList2;
        this.y = map7;
        this.z = (byte) 2;
        objK = cd9Var2.k(arrayList2, this);
        if (objK != jc3Var) {
            arrayList3 = arrayList;
            map = map7;
            arrayList4 = arrayList2;
            map2 = (Map) objK;
            arrayList5 = new ArrayList(rl2.t0(list, 10));
            it = list.iterator();
            while (true) {
                zHasNext = it.hasNext();
                mp4Var = mp4.q;
                if (zHasNext) {
                    break;
                    break;
                }
                fse fseVar2 = (fse) it.next();
                cze czeVar2 = fseVar2.a;
                str10 = czeVar2.g;
                rb9Var2 = (rb9) map.get(czeVar2.b);
                String str110 = czeVar2.b;
                char c3 = c;
                Integer num10 = czeVar2.i;
                Integer num11 = czeVar2.A;
                Double d3 = czeVar2.B;
                Integer num12 = czeVar2.c;
                Iterator it7 = it;
                String str111 = czeVar2.d;
                num2 = czeVar2.r;
                Map map8 = map;
                z = czeVar2.o;
                zJ0 = o7g.j0(num2, czeVar2.E);
                String str112 = czeVar2.j;
                if ((32784 & 1024) != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if ((32784 & 4096) != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if ((32784 & 8192) != 0) {
                    z3 = false;
                } else {
                    z3 = zJ0;
                }
                str110.getClass();
                str10.getClass();
                if (rb9Var2 != null) {
                    str11 = str10;
                } else {
                    str11 = str10;
                }
                if (rb9Var2 != null) {
                    String str28 = rb9Var2.m;
                    String str29 = rb9Var2.n;
                    str12 = rb9Var2.i;
                    str14 = str29;
                    str13 = str28;
                } else {
                    str12 = null;
                    str13 = null;
                    str14 = null;
                }
                if ((65477 & 2) != 0) {
                    str15 = str10;
                } else {
                    str15 = str11;
                }
                if ((65477 & 32) != 0) {
                    str16 = null;
                } else {
                    str16 = str12;
                }
                str15.getClass();
                arrayList5.add(new b4j(new rvb(str110, str15, num10, str13, str14, str16, num11, d3, num12, str111, num3, true, z2, z3, str112, mp4Var), fseVar2.b, czeVar2.u));
                it = it7;
                c = c3;
                map = map8;
            }
            Map map9 = map;
            arrayList6 = new ArrayList(rl2.t0(list2, 10));
            while (r1.hasNext()) {
                String str210 = n0aVar.b;
                str3 = n0aVar.f;
                rb9Var = (rb9) map2.get(str210);
                String str211 = n0aVar.b;
                Integer num13 = n0aVar.g;
                Integer num14 = n0aVar.o;
                Double d4 = n0aVar.p;
                Integer num15 = n0aVar.c;
                String str212 = n0aVar.d;
                String str213 = n0aVar.q;
                str211.getClass();
                str3.getClass();
                Map map10 = map2;
                if (rb9Var != null) {
                    str4 = str3;
                } else {
                    str4 = str3;
                }
                str5 = str4;
                if (rb9Var != null) {
                    String str214 = rb9Var.m;
                    String str215 = rb9Var.n;
                    str6 = rb9Var.i;
                    str8 = str215;
                    str7 = str214;
                } else {
                    str6 = null;
                    str7 = null;
                    str8 = null;
                }
                if ((65477 & 2) != 0) {
                    str5 = str3;
                }
                if ((65477 & 32) != 0) {
                    str9 = null;
                } else {
                    str9 = str6;
                }
                str5.getClass();
                rvb rvbVar2 = new rvb(str211, str5, num13, str7, str8, str9, num14, d4, num15, str212, null, false, false, false, str213, mp4Var);
                num = n0aVar.o;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                int i4 = n0aVar.s;
                arrayList6.add(new r3j(rvbVar2, iIntValue * i4, i4, n0aVar.k));
                map2 = map10;
            }
            Map map11 = map2;
            Collection collectionValues3 = map9.values();
            arrayList7 = new ArrayList();
            it2 = collectionValues3.iterator();
            while (it2.hasNext()) {
                str2 = ((rb9) it2.next()).r;
                if (str2 != null) {
                    arrayList7.add(str2);
                }
            }
            Collection collectionValues4 = map11.values();
            arrayList8 = new ArrayList();
            it3 = collectionValues4.iterator();
            while (it3.hasNext()) {
                str = ((rb9) it3.next()).r;
                if (str != null) {
                    arrayList8.add(str);
                }
            }
            arrayListF1 = ql2.f1(arrayList7, arrayList8);
            arrayList9 = new ArrayList();
            size = arrayListF1.size();
            i = 0;
            while (i < size) {
                Object obj5 = arrayListF1.get(i);
                i++;
                vl2.x0(arrayList9, xcg.m1((String) obj5, new String[]{","}, 6));
            }
            arrayList10 = new ArrayList();
            size2 = arrayList9.size();
            i2 = 0;
            while (i2 < size2) {
                obj2 = arrayList9.get(i2);
                i2++;
                if (!xcg.X0((String) obj2)) {
                    arrayList10.add(obj2);
                }
            }
            List listY2 = ql2.y1(ql2.C1(arrayList10));
            arrayList11 = new ArrayList();
            while (r0.hasNext()) {
                if (vbb.o0((String) obj4)) {
                    arrayList11.add(obj4);
                }
            }
            return new sza(arrayList5, arrayList6, arrayList3, arrayList4, ql2.q1(ql2.m1(arrayList11), 5));
        }
        return jc3Var;
    }
}
