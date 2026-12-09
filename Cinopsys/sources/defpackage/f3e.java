package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class f3e implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ z3e t;

    public /* synthetic */ f3e(z3e z3eVar, byte b) {
        this.q = b;
        this.t = z3eVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x0102  */
    /* JADX WARN: Code duplicated, block: B:37:0x010d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:41:0x011c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0150  */
    /* JADX WARN: Code duplicated, block: B:48:0x0189  */
    /* JADX WARN: Code duplicated, block: B:49:0x018c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0192  */
    /* JADX WARN: Code duplicated, block: B:53:0x0195  */
    /* JADX WARN: Code duplicated, block: B:56:0x019b  */
    /* JADX WARN: Code duplicated, block: B:57:0x019e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x020f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b8 A[LOOP:5: B:84:0x02b2->B:86:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f2 A[LOOP:6: B:91:0x02ec->B:93:0x02f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x0304  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b A[EDGE_INSN: B:99:0x013b->B:43:0x013b BREAK  A[LOOP:0: B:32:0x00d2->B:42:0x011e], SYNTHETIC] */
    public final Object a(k3b k3bVar, ja3 ja3Var) {
        u3e u3eVar;
        List list;
        List<cze> list2;
        Map map;
        List<n0a> list3;
        Map map2;
        ArrayList arrayList;
        Iterator it;
        boolean zHasNext;
        mp4 mp4Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        zi8 zi8Var;
        n5g n5gVar;
        Object value;
        ArrayList arrayList4;
        Iterator it2;
        ArrayList arrayList5;
        Iterator it3;
        String str;
        String str2;
        rb9 rb9Var;
        Integer num;
        boolean z;
        boolean zJ0;
        Integer num2;
        boolean z2;
        boolean z3;
        String str3;
        String str4;
        String str5;
        String str6;
        rb9 rb9Var2;
        String str7;
        String str8;
        String str9;
        String str10;
        z3e z3eVar = this.t;
        cd9 cd9Var = z3eVar.d;
        if (ja3Var instanceof u3e) {
            u3eVar = (u3e) ja3Var;
            int i = u3eVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                u3eVar.A = i - Integer.MIN_VALUE;
            } else {
                u3eVar = new u3e(this, ja3Var);
            }
        } else {
            u3eVar = new u3e(this, ja3Var);
        }
        Object obj = u3eVar.y;
        int i2 = u3eVar.A;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            List list4 = (List) k3bVar.q;
            List list5 = (List) k3bVar.t;
            ArrayList arrayList6 = new ArrayList(rl2.t0(list4, 10));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList6.add(((n0a) it4.next()).b);
            }
            u3eVar.v = list4;
            u3eVar.w = list5;
            u3eVar.A = 1;
            Serializable serializableK = cd9Var.k(arrayList6, u3eVar);
            if (serializableK != jc3Var) {
                list = list4;
                obj = serializableK;
                list2 = list5;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            List list6 = u3eVar.w;
            List list7 = u3eVar.v;
            d26.N(obj);
            list2 = list6;
            list = list7;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = u3eVar.x;
            list2 = u3eVar.w;
            list3 = u3eVar.v;
            d26.N(obj);
        }
        map2 = (Map) obj;
        arrayList = new ArrayList(rl2.t0(list3, 10));
        it = list3.iterator();
        while (true) {
            zHasNext = it.hasNext();
            mp4Var = mp4.q;
            if (zHasNext) {
                break;
            }
            n0a n0aVar = (n0a) it.next();
            rb9Var2 = (rb9) map.get(n0aVar.b);
            String str11 = n0aVar.b;
            String str12 = n0aVar.f;
            Integer num3 = n0aVar.g;
            Integer num4 = n0aVar.o;
            Double d = n0aVar.p;
            Integer num5 = n0aVar.c;
            String str13 = n0aVar.d;
            String str14 = n0aVar.q;
            str11.getClass();
            str12.getClass();
            Map map3 = map;
            if (rb9Var2 != null) {
                str8 = rb9Var2.m;
                String str15 = rb9Var2.n;
                str7 = rb9Var2.i;
                str9 = str15;
            } else {
                str7 = null;
                str8 = null;
                str9 = null;
            }
            if ((65479 & 32) != 0) {
                str10 = null;
            } else {
                str10 = str7;
            }
            arrayList.add(new rvb(str11, str12, num3, str8, str9, str10, num4, d, num5, str13, null, false, false, false, str14, mp4Var));
            map = map3;
        }
        arrayList2 = new ArrayList(rl2.t0(list2, 10));
        for (cze czeVar : list2) {
            rb9Var = (rb9) map2.get(czeVar.b);
            String str16 = czeVar.b;
            String str17 = czeVar.g;
            Integer num6 = czeVar.i;
            Integer num7 = czeVar.A;
            Double d2 = czeVar.B;
            Integer num8 = czeVar.c;
            String str18 = czeVar.d;
            Map map4 = map2;
            num = czeVar.r;
            ArrayList arrayList7 = arrayList;
            z = czeVar.o;
            zJ0 = o7g.j0(num, czeVar.E);
            String str19 = czeVar.j;
            if ((32784 & 1024) != 0) {
                num2 = null;
            } else {
                num2 = num;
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
            str16.getClass();
            str17.getClass();
            if (rb9Var != null) {
                String str20 = rb9Var.m;
                String str21 = rb9Var.n;
                str3 = rb9Var.i;
                str4 = str20;
                str5 = str21;
            } else {
                str3 = null;
                str4 = null;
                str5 = null;
            }
            if ((65479 & 32) != 0) {
                str6 = null;
            } else {
                str6 = str3;
            }
            arrayList2.add(new rvb(str16, str17, num6, str4, str5, str6, num7, d2, num8, str18, num2, true, z2, z3, str19, mp4Var));
            map2 = map4;
            arrayList = arrayList7;
        }
        arrayList3 = arrayList;
        zi8Var = new zi8();
        for (n0a n0aVar2 : list3) {
            str2 = n0aVar2.l;
            if (str2 != null) {
                zi8Var.put(dbb.d0(n0aVar2.b, false), str2);
            }
        }
        for (cze czeVar2 : list2) {
            str = czeVar2.v;
            if (str != null) {
                zi8Var.put(dbb.d0(czeVar2.b, true), str);
            }
        }
        z3eVar.N = zi8Var.b();
        n5gVar = z3eVar.J;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, ayc.h0(arrayList3), ayc.h0(arrayList2), null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -194, 16383)));
        z3eVar.y();
        arrayList4 = new ArrayList(rl2.t0(list3, 10));
        it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((n0a) it2.next()).b);
        }
        if (!arrayList4.isEmpty()) {
            ri2 ri2VarR = e9e.r(z3eVar);
            ay3 ay3Var = xc4.a;
            i53.A(ri2VarR, gx3.u, null, new y2e(z3eVar, arrayList4, null, (byte) 0), 2);
        }
        arrayList5 = new ArrayList(rl2.t0(list2, 10));
        it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((cze) it3.next()).b);
        }
        if (!arrayList5.isEmpty()) {
            ri2 ri2VarR2 = e9e.r(z3eVar);
            ay3 ay3Var2 = xc4.a;
            i53.A(ri2VarR2, gx3.u, null, new y2e(z3eVar, arrayList5, null, (byte) 1), 2);
        }
        return woi.a;
        Map map5 = (Map) obj;
        ArrayList arrayList8 = new ArrayList(rl2.t0(list2, 10));
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            arrayList8.add(((cze) it5.next()).b);
        }
        u3eVar.v = list;
        u3eVar.w = list2;
        u3eVar.x = map5;
        u3eVar.A = 2;
        Serializable serializableL = cd9Var.l(arrayList8, u3eVar);
        if (serializableL != jc3Var) {
            List list8 = list;
            map = map5;
            obj = serializableL;
            list3 = list8;
            map2 = (Map) obj;
            arrayList = new ArrayList(rl2.t0(list3, 10));
            it = list3.iterator();
            while (true) {
                zHasNext = it.hasNext();
                mp4Var = mp4.q;
                if (zHasNext) {
                    break;
                    break;
                }
                n0a n0aVar3 = (n0a) it.next();
                rb9Var2 = (rb9) map.get(n0aVar3.b);
                String str110 = n0aVar3.b;
                String str111 = n0aVar3.f;
                Integer num9 = n0aVar3.g;
                Integer num10 = n0aVar3.o;
                Double d3 = n0aVar3.p;
                Integer num11 = n0aVar3.c;
                String str112 = n0aVar3.d;
                String str113 = n0aVar3.q;
                str110.getClass();
                str111.getClass();
                Map map6 = map;
                if (rb9Var2 != null) {
                    str8 = rb9Var2.m;
                    String str114 = rb9Var2.n;
                    str7 = rb9Var2.i;
                    str9 = str114;
                } else {
                    str7 = null;
                    str8 = null;
                    str9 = null;
                }
                if ((65479 & 32) != 0) {
                    str10 = null;
                } else {
                    str10 = str7;
                }
                arrayList.add(new rvb(str110, str111, num9, str8, str9, str10, num10, d3, num11, str112, null, false, false, false, str113, mp4Var));
                map = map6;
            }
            arrayList2 = new ArrayList(rl2.t0(list2, 10));
            while (r6.hasNext()) {
                rb9Var = (rb9) map2.get(czeVar.b);
                String str115 = czeVar.b;
                String str116 = czeVar.g;
                Integer num12 = czeVar.i;
                Integer num13 = czeVar.A;
                Double d4 = czeVar.B;
                Integer num14 = czeVar.c;
                String str117 = czeVar.d;
                Map map7 = map2;
                num = czeVar.r;
                ArrayList arrayList9 = arrayList;
                z = czeVar.o;
                zJ0 = o7g.j0(num, czeVar.E);
                String str118 = czeVar.j;
                if ((32784 & 1024) != 0) {
                    num2 = null;
                } else {
                    num2 = num;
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
                str115.getClass();
                str116.getClass();
                if (rb9Var != null) {
                    String str22 = rb9Var.m;
                    String str23 = rb9Var.n;
                    str3 = rb9Var.i;
                    str4 = str22;
                    str5 = str23;
                } else {
                    str3 = null;
                    str4 = null;
                    str5 = null;
                }
                if ((65479 & 32) != 0) {
                    str6 = null;
                } else {
                    str6 = str3;
                }
                arrayList2.add(new rvb(str115, str116, num12, str4, str5, str6, num13, d4, num14, str117, num2, true, z2, z3, str118, mp4Var));
                map2 = map7;
                arrayList = arrayList9;
            }
            arrayList3 = arrayList;
            zi8Var = new zi8();
            while (r5.hasNext()) {
                str2 = n0aVar2.l;
                if (str2 != null) {
                    zi8Var.put(dbb.d0(n0aVar2.b, false), str2);
                }
            }
            while (r5.hasNext()) {
                str = czeVar2.v;
                if (str != null) {
                    zi8Var.put(dbb.d0(czeVar2.b, true), str);
                }
            }
            z3eVar.N = zi8Var.b();
            n5gVar = z3eVar.J;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, ayc.h0(arrayList3), ayc.h0(arrayList2), null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -194, 16383)));
            z3eVar.y();
            arrayList4 = new ArrayList(rl2.t0(list3, 10));
            it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((n0a) it2.next()).b);
            }
            if (!arrayList4.isEmpty()) {
                ri2 ri2VarR3 = e9e.r(z3eVar);
                ay3 ay3Var3 = xc4.a;
                i53.A(ri2VarR3, gx3.u, null, new y2e(z3eVar, arrayList4, null, (byte) 0), 2);
            }
            arrayList5 = new ArrayList(rl2.t0(list2, 10));
            it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList5.add(((cze) it3.next()).b);
            }
            if (!arrayList5.isEmpty()) {
                ri2 ri2VarR4 = e9e.r(z3eVar);
                ay3 ay3Var4 = xc4.a;
                i53.A(ri2VarR4, gx3.u, null, new y2e(z3eVar, arrayList5, null, (byte) 1), 2);
            }
            return woi.a;
        }
        return jc3Var;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        switch (this.q) {
            case 0:
                ml2 ml2Var = (ml2) obj;
                z3e z3eVar = this.t;
                n5g n5gVar = z3eVar.J;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, ayc.h0(ml2Var.a), null, null, null, null, null, null, null, null, false, ayc.l0(ml2Var.b), null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -262402, 16383)));
                z3eVar.D();
                ArrayList arrayList = ml2Var.c;
                List list = ml2Var.d;
                ri2 ri2VarR = e9e.r(z3eVar);
                ay3 ay3Var = xc4.a;
                i53.A(ri2VarR, gx3.u, null, new ji(z3eVar, arrayList, list, (ja3) null), 2);
                return woi.a;
            default:
                return a((k3b) obj, ja3Var);
        }
    }
}
