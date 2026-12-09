package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class xtd extends pzi {
    public final wv0 b;
    public final j8i c;
    public final Map d;
    public final gw0 e;
    public final rsd f;
    public final ce5 g;
    public final or7 h;
    public final ixb i;
    public final lei j;
    public final n5g k;
    public final oyc l;
    public p4g m;
    public p4g n;
    public final n5g o;
    public String p;
    public dwg q;
    public final Set r;
    public final Set s;

    public xtd(wv0 wv0Var, j8i j8iVar, Map map, gw0 gw0Var, i83 i83Var, rsd rsdVar, ce5 ce5Var, or7 or7Var, ixb ixbVar, lei leiVar) {
        this.b = wv0Var;
        this.c = j8iVar;
        this.d = map;
        this.e = gw0Var;
        this.f = rsdVar;
        this.g = ce5Var;
        this.h = or7Var;
        this.i = ixbVar;
        this.j = leiVar;
        n5g n5gVarA = o5g.a(new jtd(wv0Var, ayc.m0(i83Var.b.a(wv0Var))));
        this.k = n5gVarA;
        this.l = rn3.s(n5gVarA);
        n5g n5gVarA2 = o5g.a("");
        this.o = n5gVarA2;
        ja3 ja3Var = null;
        byte b = 1;
        i53.A(e9e.r(this), null, null, new ntd(this, ja3Var, b), 3);
        i53.A(e9e.r(this), null, null, new ntd(this, ja3Var, (byte) 2), 3);
        i53.A(e9e.r(this), null, null, new ntd(this, ja3Var, (byte) 3), 3);
        ual.Q(new kh5(i83Var.c, new ptd(this, ja3Var, b), (byte) 2), e9e.r(this));
        ual.Q(new kh5(leg.a0(qt.p(n5gVarA2, 400L)), new ptd(this, ja3Var, (byte) 0), (byte) 2), e9e.r(this));
        itd itdVar = itd.y;
        itd itdVar2 = itd.u;
        this.r = ze0.f1(new itd[]{itdVar2, itdVar});
        this.s = ze0.f1(new itd[]{itdVar2, itd.z});
    }

    public static Object n(w73 w73Var, String str, itd itdVar, la3 la3Var) {
        switch (itdVar.ordinal()) {
            case 0:
            case 1:
            case 7:
                return w73Var.c(str, la3Var);
            case 2:
                return w73Var.H(str, x73.q, la3Var);
            case 3:
                return w73Var.H(str, x73.t, la3Var);
            case 4:
                return w73Var.H(str, x73.u, la3Var);
            case 5:
            case 6:
                return mp4.q;
            default:
                qp3.c();
                return null;
        }
    }

    public final w73 e() {
        Map map = this.d;
        wv0 wv0Var = this.b;
        w73 w73Var = (w73) map.get(wv0Var);
        if (w73Var != null) {
            return w73Var;
        }
        qp3.i("No ContentSource for backend ", wv0Var);
        return null;
    }

    public final void f(isd isdVar) {
        Object value;
        Object value2;
        b3b b3bVarE;
        Integer numC;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        Object value7;
        Object value8;
        boolean z = isdVar instanceof hsd;
        n5g n5gVar = this.o;
        char c = 1;
        char c2 = 1;
        n5g n5gVar2 = this.k;
        ja3 ja3Var = null;
        if (z) {
            String strA = ((hsd) isdVar).a();
            xs6 xs6VarA = ys6.a(strA);
            if (xs6VarA != null) {
                do {
                    value8 = n5gVar2.getValue();
                } while (!n5gVar2.i(value8, jtd.a((jtd) value8, xs6VarA.a(), null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, null, false, zs6.u, 262142)));
                n5gVar.j(xs6VarA.a());
                return;
            }
            if (((jtd) n5gVar2.getValue()).d() != null) {
                do {
                    value7 = n5gVar2.getValue();
                } while (!n5gVar2.i(value7, jtd.a((jtd) value7, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, null, false, null, 262143)));
            }
            if (strA.equals(((jtd) n5gVar2.getValue()).f())) {
                return;
            }
            String string = xcg.y1(strA).toString();
            p4g p4gVar = this.m;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            p4g p4gVar2 = this.n;
            if (p4gVar2 != null) {
                p4gVar2.l(null);
            }
            if (string.length() == 0) {
                n5gVar.getClass();
                n5gVar.n(null, "");
                this.p = null;
                do {
                    value6 = n5gVar2.getValue();
                } while (!n5gVar2.i(value6, jtd.a(n7b.M((jtd) value6, strA), null, null, null, null, null, false, false, null, null, null, null, null, null, null, dvf.t, false, null, false, null, 507903)));
                return;
            }
            if (string.length() >= 2 || ((jtd) n5gVar2.getValue()).d() != null) {
                do {
                    value4 = n5gVar2.getValue();
                } while (!n5gVar2.i(value4, jtd.a((jtd) value4, strA, null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, null, false, null, 524158)));
                n5gVar.getClass();
                n5gVar.n(null, string);
            } else {
                n5gVar.getClass();
                n5gVar.n(null, "");
                this.p = null;
                do {
                    value5 = n5gVar2.getValue();
                } while (!n5gVar2.i(value5, n7b.M((jtd) value5, strA)));
            }
            this.n = i53.A(e9e.r(this), null, null, new mtd(this, string, ja3Var, c2 == true ? 1 : 0), 3);
            return;
        }
        byte b = 0;
        if (isdVar instanceof xrd) {
            itd itdVarA = ((xrd) isdVar).a();
            if (((jtd) n5gVar2.getValue()).g() != itdVarA) {
                String strF = ((jtd) n5gVar2.getValue()).f();
                boolean z2 = xcg.y1(strF).toString().length() >= 2 || ((jtd) n5gVar2.getValue()).d() != null;
                while (true) {
                    Object value9 = n5gVar2.getValue();
                    itd itdVar = itdVarA;
                    if (n5gVar2.i(value9, jtd.a(n7b.n0((jtd) value9), null, null, null, null, null, z2, false, null, null, itdVar, null, null, null, null, null, false, null, false, null, 523743))) {
                        break;
                    } else {
                        itdVarA = itdVar;
                    }
                }
                if (z2) {
                    p4g p4gVar3 = this.m;
                    if (p4gVar3 != null) {
                        p4gVar3.l(null);
                    }
                    this.m = i53.A(e9e.r(this), null, null, new mtd(this, strF, ja3Var, b), 3);
                    return;
                }
                return;
            }
            return;
        }
        if (isdVar.equals(fsd.a)) {
            String string2 = xcg.y1(((jtd) n5gVar2.getValue()).f()).toString();
            if (string2.length() != 0) {
                if (string2.length() >= 2 || ((jtd) n5gVar2.getValue()).d() != null) {
                    p4g p4gVar4 = this.m;
                    if (p4gVar4 != null) {
                        p4gVar4.l(null);
                    }
                    n5gVar.getClass();
                    n5gVar.n(null, string2);
                    this.p = string2;
                    do {
                        value3 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value3, jtd.a((jtd) value3, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, true, null, false, null, 491519)));
                    this.m = i53.A(e9e.r(this), null, null, new mtd(this, string2, ja3Var, (byte) 8), 3);
                    return;
                }
                return;
            }
            return;
        }
        if (isdVar.equals(asd.a)) {
            jtd jtdVar = (jtd) n5gVar2.getValue();
            if (!jtdVar.b() || (b3bVarE = jtdVar.e()) == null || (numC = b3bVarE.c()) == null) {
                return;
            }
            int iIntValue = numC.intValue();
            if (this.b == wv0.u) {
                i53.A(e9e.r(this), null, null, new n54(this, jtdVar, iIntValue, (ja3) null), 3);
                return;
            }
            return;
        }
        if (isdVar.equals(zrd.a)) {
            p4g p4gVar5 = this.m;
            if (p4gVar5 != null) {
                p4gVar5.l(null);
            }
            p4g p4gVar6 = this.n;
            if (p4gVar6 != null) {
                p4gVar6.l(null);
            }
            n5gVar.getClass();
            n5gVar.n(null, "");
            this.p = null;
            do {
                value2 = n5gVar2.getValue();
            } while (!n5gVar2.i(value2, jtd.a(n7b.M((jtd) value2, ""), null, null, null, null, null, false, false, null, null, null, null, null, null, null, dvf.t, false, null, false, null, 507903)));
            return;
        }
        if (isdVar.equals(esd.a)) {
            String string3 = xcg.y1(((jtd) n5gVar2.getValue()).f()).toString();
            if (string3.length() >= 2 || ((jtd) n5gVar2.getValue()).d() != null) {
                p4g p4gVar7 = this.m;
                if (p4gVar7 != null) {
                    p4gVar7.l(null);
                }
                this.m = i53.A(e9e.r(this), null, null, new mtd(this, string3, ja3Var, (byte) 7), 3);
                return;
            }
            return;
        }
        if (isdVar instanceof gsd) {
            String strA2 = ((gsd) isdVar).a();
            do {
                value = n5gVar2.getValue();
            } while (!n5gVar2.i(value, jtd.a((jtd) value, strA2, null, null, null, null, false, false, null, null, null, null, null, null, null, null, true, null, false, null, 491390)));
            p4g p4gVar8 = this.m;
            if (p4gVar8 != null) {
                p4gVar8.l(null);
            }
            p4g p4gVar9 = this.n;
            if (p4gVar9 != null) {
                p4gVar9.l(null);
            }
            n5gVar.j(xcg.y1(strA2).toString());
            this.p = xcg.y1(strA2).toString();
            this.n = i53.A(e9e.r(this), null, null, new mtd(this, xcg.y1(strA2).toString(), ja3Var, c == true ? 1 : 0), 3);
            this.m = i53.A(e9e.r(this), null, null, new mtd(this, strA2, ja3Var, (byte) 9), 3);
            return;
        }
        if (isdVar instanceof dsd) {
            i53.A(e9e.r(this), null, null, new mtd(this, ((dsd) isdVar).a(), ja3Var, (byte) 6), 3);
            return;
        }
        if (isdVar.equals(yrd.a)) {
            i53.A(e9e.r(this), null, null, new ntd(this, ja3Var, b), 3);
            return;
        }
        if (!(isdVar instanceof bsd)) {
            if (!isdVar.equals(csd.a)) {
                qp3.c();
                return;
            }
            String string4 = xcg.y1(((jtd) n5gVar2.getValue()).f()).toString();
            if (string4.length() == 0 || ((jtd) n5gVar2.getValue()).d() != null) {
                return;
            }
            i53.A(e9e.r(this), null, null, new mtd(this, string4, ja3Var, (byte) 5), 3);
            return;
        }
        qh9 qh9VarA = ((bsd) isdVar).a();
        String string5 = xcg.y1(((jtd) n5gVar2.getValue()).f()).toString();
        if (string5.length() != 0) {
            String lowerCase = ((jtd) n5gVar2.getValue()).g().name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            this.g.b(new hp(lowerCase, ((jtd) n5gVar2.getValue()).h() != null));
            if (((jtd) n5gVar2.getValue()).d() == null) {
                i53.A(e9e.r(this), null, null, new mtd(this, string5, ja3Var, (byte) 4), 3);
                if (qh9VarA != null) {
                    i53.A(e9e.r(this), null, null, new oza(this, string5, qh9VarA, ja3Var, (byte) 26), 3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0114  */
    /* JADX WARN: Code duplicated, block: B:37:0x0134  */
    /* JADX WARN: Code duplicated, block: B:58:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0251 A[LOOP:1: B:76:0x020d->B:80:0x0251, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x017b, code lost:
    
        if (r0 != r11) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r36, defpackage.itd r37, boolean r38, defpackage.la3 r39) {
        /*
            Method dump skipped, instruction units count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xtd.g(java.lang.String, itd, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x019d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x014c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0158  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:68:0x0168  */
    /* JADX WARN: Code duplicated, block: B:73:0x017c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x019f  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fc  */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0247, code lost:
    
        if (r2 == r10) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [mp4] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.zs6 r31, defpackage.la3 r32) {
        /*
            Method dump skipped, instruction units count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xtd.h(zs6, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object i(String str, la3 la3Var) {
        std stdVar;
        n5g n5gVar;
        Object value;
        if (la3Var instanceof std) {
            stdVar = (std) la3Var;
            int i = stdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                stdVar.x = i - Integer.MIN_VALUE;
            } else {
                stdVar = new std(this, la3Var);
            }
        } else {
            stdVar = new std(this, la3Var);
        }
        Object objB = stdVar.v;
        int i2 = stdVar.x;
        if (i2 == 0) {
            d26.N(objB);
            stdVar.x = 1;
            objB = this.h.b(25, stdVar, str);
            Object obj = jc3.q;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        List list = (List) objB;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, jtd.a((jtd) value, null, null, null, null, null, false, false, null, null, null, null, null, null, null, ayc.k0(list), false, null, false, null, 507871)));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
    
        if (g(r36, r11, r37, r4) == r5) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.la3 r35, java.lang.String r36, boolean r37) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xtd.j(la3, java.lang.String, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0245  */
    /* JADX WARN: Code duplicated, block: B:106:0x024f  */
    /* JADX WARN: Code duplicated, block: B:109:0x025e  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ad A[LOOP:4: B:113:0x026c->B:115:0x02ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x02ea A[EDGE_INSN: B:140:0x02ea->B:118:0x02ea BREAK  A[LOOP:4: B:113:0x026c->B:115:0x02ad], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x010a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0111  */
    /* JADX WARN: Code duplicated, block: B:49:0x0128  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:55:0x014c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x017e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0183  */
    /* JADX WARN: Code duplicated, block: B:70:0x0189  */
    /* JADX WARN: Code duplicated, block: B:71:0x018e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x0200  */
    /* JADX WARN: Code duplicated, block: B:89:0x020c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0211  */
    /* JADX WARN: Code duplicated, block: B:96:0x022b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0237  */
    /* JADX WARN: Code duplicated, block: B:99:0x023c  */
    public final Object k(String str, itd itdVar, boolean z, la3 la3Var) {
        utd utdVar;
        boolean z2;
        Object objB;
        Object value;
        itd itdVar2;
        z2b z2bVar;
        String str2;
        z2b z2bVar2;
        boolean z3;
        ogk ogkVarA;
        ArrayList arrayList;
        Object objA;
        String strA;
        ogk ogkVar;
        boolean z4;
        l1i l1iVarB;
        hai haiVarD;
        qh9 qh9VarF0;
        List list;
        Object objB2;
        boolean z5;
        List list2;
        itd itdVar3;
        z2b z2bVar3;
        ogk ogkVar2;
        List listB;
        ka4 ka4Var;
        z2b z2bVar4;
        List<m8i> list3;
        ArrayList arrayList2;
        Object objA2;
        Object obj;
        l1i l1iVarB2;
        hai haiVarD2;
        qh9 qh9VarF1;
        ArrayList arrayList3;
        Iterator it;
        ArrayList arrayList4;
        Iterator it2;
        qh9 qh9VarM;
        Object value2;
        qh9 qh9Var;
        ArrayList arrayList5;
        nzh nzhVarA;
        ka4 ka4VarS;
        h3i h3iVarC;
        Object objU;
        ArrayList arrayListF1;
        HashSet hashSet;
        ArrayList arrayList6;
        int size;
        int i;
        Object obj2;
        qh9 qh9Var2;
        String str3 = str;
        itd itdVar4 = itdVar;
        if (la3Var instanceof utd) {
            utdVar = (utd) la3Var;
            int i2 = utdVar.E;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                utdVar.E = i2 - Integer.MIN_VALUE;
            } else {
                utdVar = new utd(this, la3Var);
            }
        } else {
            utdVar = new utd(this, la3Var);
        }
        Object obj3 = utdVar.C;
        int i3 = utdVar.E;
        j8i j8iVar = this.c;
        n5g n5gVar = this.k;
        or7 or7Var = this.h;
        qh9 qh9Var3 = null;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj3);
            utdVar.v = str3;
            utdVar.w = itdVar4;
            z2 = z;
            utdVar.B = z2;
            utdVar.E = 1;
            objB = j8iVar.b(str3, itdVar4, 1, utdVar);
            if (objB != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            boolean z6 = utdVar.B;
            itdVar4 = utdVar.w;
            String str4 = utdVar.v;
            d26.N(obj3);
            z2 = z6;
            str3 = str4;
            objB = obj3;
        } else {
            if (i3 == 2) {
                z3 = utdVar.B;
                z2bVar2 = utdVar.x;
                itdVar4 = utdVar.w;
                str2 = utdVar.v;
                d26.N(obj3);
                itd itdVar5 = itdVar4;
                z2bVar = z2bVar2;
                str3 = str2;
                itdVar2 = itdVar5;
                z2 = z3;
                ogkVarA = aud.a(str3);
                Iterable<m8i> iterable = (Iterable) z2bVar.a;
                arrayList = new ArrayList();
                for (m8i m8iVar : iterable) {
                    l1iVarB = m8iVar.b();
                    if (l1iVarB != null) {
                        qh9VarF0 = e77.e0(l1iVarB);
                    } else {
                        haiVarD = m8iVar.d();
                        if (haiVarD != null) {
                            qh9VarF0 = e77.f0(haiVarD);
                        }
                        if (qh9Var3 != null) {
                            arrayList.add(qh9Var3);
                        }
                        qh9Var3 = null;
                    }
                    qh9Var3 = qh9VarF0;
                    if (qh9Var3 != null) {
                        arrayList.add(qh9Var3);
                    }
                    qh9Var3 = null;
                }
                utdVar.v = str3;
                utdVar.w = itdVar2;
                utdVar.x = z2bVar;
                utdVar.y = ogkVarA;
                utdVar.B = z2;
                utdVar.E = 3;
                objA = or7Var.a(arrayList, utdVar);
                if (objA != jc3Var) {
                    strA = str3;
                    ogkVar = ogkVarA;
                    z4 = z2;
                    obj3 = objA;
                    list = (List) obj3;
                    if (ogkVar != null) {
                        listB = list;
                        ka4Var = null;
                    } else {
                        String strA2 = ogkVar.a();
                        utdVar.v = strA;
                        utdVar.w = itdVar2;
                        utdVar.x = z2bVar;
                        utdVar.y = ogkVar;
                        utdVar.z = list;
                        utdVar.B = z4;
                        utdVar.E = 4;
                        objB2 = j8iVar.b(strA2, itdVar2, 1, utdVar);
                        if (objB2 != jc3Var) {
                            ogk ogkVar3 = ogkVar;
                            z5 = z4;
                            list2 = list;
                            obj3 = objB2;
                            itdVar3 = itdVar2;
                            z2bVar3 = z2bVar;
                            ogkVar2 = ogkVar3;
                            z2bVar4 = (z2b) obj3;
                            if (z2bVar4 != null) {
                                list3 = (List) z2bVar4.a;
                            } else {
                                list3 = null;
                            }
                            if (list3 == null) {
                                list3 = mp4.q;
                            }
                            arrayList2 = new ArrayList();
                            for (m8i m8iVar2 : list3) {
                                l1iVarB2 = m8iVar2.b();
                                if (l1iVarB2 != null) {
                                    qh9VarF1 = e77.e0(l1iVarB2);
                                } else {
                                    haiVarD2 = m8iVar2.d();
                                    if (haiVarD2 != null) {
                                        qh9VarF1 = e77.f0(haiVarD2);
                                    } else {
                                        qh9VarF1 = null;
                                    }
                                }
                                if (qh9VarF1 != null) {
                                    arrayList2.add(qh9VarF1);
                                }
                            }
                            utdVar.v = strA;
                            utdVar.w = itdVar3;
                            utdVar.x = z2bVar3;
                            utdVar.y = ogkVar2;
                            ka4Var = null;
                            utdVar.z = null;
                            utdVar.A = list2;
                            utdVar.B = z5;
                            utdVar.E = 5;
                            objA2 = or7Var.a(arrayList2, utdVar);
                            if (objA2 != jc3Var) {
                                obj = objA2;
                                ogkVar = ogkVar2;
                                z2bVar = z2bVar3;
                                itdVar2 = itdVar3;
                            }
                        }
                    }
                    Iterable iterable2 = (Iterable) z2bVar.a;
                    arrayList3 = new ArrayList();
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        h3iVarC = ((m8i) it.next()).c();
                        if (h3iVarC != null) {
                            objU = tl8.U(h3iVarC);
                        } else {
                            objU = ka4Var;
                        }
                        if (objU != null) {
                            arrayList3.add(objU);
                        }
                    }
                    Iterable iterable3 = (Iterable) z2bVar.a;
                    arrayList4 = new ArrayList();
                    it2 = iterable3.iterator();
                    while (it2.hasNext()) {
                        nzhVarA = ((m8i) it2.next()).a();
                        if (nzhVarA != null) {
                            ka4VarS = tl8.S(nzhVarA);
                        } else {
                            ka4VarS = ka4Var;
                        }
                        if (ka4VarS != null) {
                            arrayList4.add(ka4VarS);
                        }
                    }
                    if (ogkVar != null) {
                        strA = ogkVar.a();
                    }
                    qh9VarM = fcb.M(listB, strA, itdVar2);
                    if (qh9VarM != null) {
                        arrayList5 = new ArrayList();
                        for (Object obj4 : listB) {
                            if (((qh9) obj4) != qh9VarM) {
                                arrayList5.add(obj4);
                            }
                        }
                        listB = arrayList5;
                    }
                    while (true) {
                        value2 = n5gVar.getValue();
                        qh9Var = qh9VarM;
                        if (n5gVar.i(value2, jtd.a((jtd) value2, null, ayc.k0(listB), ayc.k0(arrayList3), ayc.k0(arrayList4), qh9Var, false, false, null, z2bVar.b, null, null, null, null, null, null, false, null, false, null, 523969))) {
                            break;
                            break;
                        }
                        qh9VarM = qh9Var;
                    }
                    return woi.a;
                }
                return jc3Var;
            }
            if (i3 == 3) {
                z4 = utdVar.B;
                ogkVar = utdVar.y;
                z2bVar = utdVar.x;
                itdVar2 = utdVar.w;
                strA = utdVar.v;
                d26.N(obj3);
                list = (List) obj3;
                if (ogkVar != null) {
                    String strA3 = ogkVar.a();
                    utdVar.v = strA;
                    utdVar.w = itdVar2;
                    utdVar.x = z2bVar;
                    utdVar.y = ogkVar;
                    utdVar.z = list;
                    utdVar.B = z4;
                    utdVar.E = 4;
                    objB2 = j8iVar.b(strA3, itdVar2, 1, utdVar);
                    if (objB2 != jc3Var) {
                        ogk ogkVar4 = ogkVar;
                        z5 = z4;
                        list2 = list;
                        obj3 = objB2;
                        itdVar3 = itdVar2;
                        z2bVar3 = z2bVar;
                        ogkVar2 = ogkVar4;
                        z2bVar4 = (z2b) obj3;
                        if (z2bVar4 != null) {
                            list3 = (List) z2bVar4.a;
                        } else {
                            list3 = null;
                        }
                        if (list3 == null) {
                            list3 = mp4.q;
                        }
                        arrayList2 = new ArrayList();
                        while (r3.hasNext()) {
                            l1iVarB2 = m8iVar2.b();
                            if (l1iVarB2 != null) {
                                qh9VarF1 = e77.e0(l1iVarB2);
                            } else {
                                haiVarD2 = m8iVar2.d();
                                if (haiVarD2 != null) {
                                    qh9VarF1 = e77.f0(haiVarD2);
                                } else {
                                    qh9VarF1 = null;
                                }
                            }
                            if (qh9VarF1 != null) {
                                arrayList2.add(qh9VarF1);
                            }
                        }
                        utdVar.v = strA;
                        utdVar.w = itdVar3;
                        utdVar.x = z2bVar3;
                        utdVar.y = ogkVar2;
                        ka4Var = null;
                        utdVar.z = null;
                        utdVar.A = list2;
                        utdVar.B = z5;
                        utdVar.E = 5;
                        objA2 = or7Var.a(arrayList2, utdVar);
                        if (objA2 != jc3Var) {
                            obj = objA2;
                            ogkVar = ogkVar2;
                            z2bVar = z2bVar3;
                            itdVar2 = itdVar3;
                        }
                    }
                    return jc3Var;
                }
                listB = list;
                ka4Var = null;
                Iterable iterable4 = (Iterable) z2bVar.a;
                arrayList3 = new ArrayList();
                it = iterable4.iterator();
                while (it.hasNext()) {
                    h3iVarC = ((m8i) it.next()).c();
                    if (h3iVarC != null) {
                        objU = tl8.U(h3iVarC);
                    } else {
                        objU = ka4Var;
                    }
                    if (objU != null) {
                        arrayList3.add(objU);
                    }
                }
                Iterable iterable5 = (Iterable) z2bVar.a;
                arrayList4 = new ArrayList();
                it2 = iterable5.iterator();
                while (it2.hasNext()) {
                    nzhVarA = ((m8i) it2.next()).a();
                    if (nzhVarA != null) {
                        ka4VarS = tl8.S(nzhVarA);
                    } else {
                        ka4VarS = ka4Var;
                    }
                    if (ka4VarS != null) {
                        arrayList4.add(ka4VarS);
                    }
                }
                if (ogkVar != null) {
                    strA = ogkVar.a();
                }
                qh9VarM = fcb.M(listB, strA, itdVar2);
                if (qh9VarM != null) {
                    arrayList5 = new ArrayList();
                    while (r0.hasNext()) {
                        if (((qh9) obj4) != qh9VarM) {
                            arrayList5.add(obj4);
                        }
                    }
                    listB = arrayList5;
                }
                while (true) {
                    value2 = n5gVar.getValue();
                    qh9Var = qh9VarM;
                    if (n5gVar.i(value2, jtd.a((jtd) value2, null, ayc.k0(listB), ayc.k0(arrayList3), ayc.k0(arrayList4), qh9Var, false, false, null, z2bVar.b, null, null, null, null, null, null, false, null, false, null, 523969))) {
                        break;
                    }
                    qh9VarM = qh9Var;
                }
                return woi.a;
            }
            if (i3 == 4) {
                boolean z7 = utdVar.B;
                List list4 = utdVar.z;
                ogkVar2 = utdVar.y;
                z2bVar3 = utdVar.x;
                itdVar3 = utdVar.w;
                String str5 = utdVar.v;
                d26.N(obj3);
                z5 = z7;
                list2 = list4;
                strA = str5;
                z2bVar4 = (z2b) obj3;
                if (z2bVar4 != null) {
                    list3 = (List) z2bVar4.a;
                } else {
                    list3 = null;
                }
                if (list3 == null) {
                    list3 = mp4.q;
                }
                arrayList2 = new ArrayList();
                while (r3.hasNext()) {
                    l1iVarB2 = m8iVar2.b();
                    if (l1iVarB2 != null) {
                        qh9VarF1 = e77.e0(l1iVarB2);
                    } else {
                        haiVarD2 = m8iVar2.d();
                        if (haiVarD2 != null) {
                            qh9VarF1 = e77.f0(haiVarD2);
                        } else {
                            qh9VarF1 = null;
                        }
                    }
                    if (qh9VarF1 != null) {
                        arrayList2.add(qh9VarF1);
                    }
                }
                utdVar.v = strA;
                utdVar.w = itdVar3;
                utdVar.x = z2bVar3;
                utdVar.y = ogkVar2;
                ka4Var = null;
                utdVar.z = null;
                utdVar.A = list2;
                utdVar.B = z5;
                utdVar.E = 5;
                objA2 = or7Var.a(arrayList2, utdVar);
                if (objA2 != jc3Var) {
                    obj = objA2;
                    ogkVar = ogkVar2;
                    z2bVar = z2bVar3;
                    itdVar2 = itdVar3;
                }
                return jc3Var;
            }
            if (i3 != 5) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = utdVar.A;
            ogkVar = utdVar.y;
            z2bVar = utdVar.x;
            itdVar2 = utdVar.w;
            String str6 = utdVar.v;
            d26.N(obj3);
            strA = str6;
            obj = obj3;
            ka4Var = null;
        }
        arrayListF1 = ql2.f1(list2, (Iterable) obj);
        hashSet = new HashSet();
        arrayList6 = new ArrayList();
        size = arrayListF1.size();
        i = 0;
        while (i < size) {
            obj2 = arrayListF1.get(i);
            i++;
            qh9Var2 = (qh9) obj2;
            if (hashSet.add(new k3b(qh9Var2.a, qh9Var2.b))) {
                arrayList6.add(obj2);
            }
        }
        listB = aud.b(ogkVar.b(), arrayList6);
        Iterable iterable6 = (Iterable) z2bVar.a;
        arrayList3 = new ArrayList();
        it = iterable6.iterator();
        while (it.hasNext()) {
            h3iVarC = ((m8i) it.next()).c();
            if (h3iVarC != null) {
                objU = tl8.U(h3iVarC);
            } else {
                objU = ka4Var;
            }
            if (objU != null) {
                arrayList3.add(objU);
            }
        }
        Iterable iterable7 = (Iterable) z2bVar.a;
        arrayList4 = new ArrayList();
        it2 = iterable7.iterator();
        while (it2.hasNext()) {
            nzhVarA = ((m8i) it2.next()).a();
            if (nzhVarA != null) {
                ka4VarS = tl8.S(nzhVarA);
            } else {
                ka4VarS = ka4Var;
            }
            if (ka4VarS != null) {
                arrayList4.add(ka4VarS);
            }
        }
        if (ogkVar != null) {
            strA = ogkVar.a();
        }
        qh9VarM = fcb.M(listB, strA, itdVar2);
        if (qh9VarM != null) {
            arrayList5 = new ArrayList();
            while (r0.hasNext()) {
                if (((qh9) obj4) != qh9VarM) {
                    arrayList5.add(obj4);
                }
            }
            listB = arrayList5;
        }
        while (true) {
            value2 = n5gVar.getValue();
            qh9Var = qh9VarM;
            if (n5gVar.i(value2, jtd.a((jtd) value2, null, ayc.k0(listB), ayc.k0(arrayList3), ayc.k0(arrayList4), qh9Var, false, false, null, z2bVar.b, null, null, null, null, null, null, false, null, false, null, 523969))) {
                break;
                break;
            }
            qh9VarM = qh9Var;
        }
        return woi.a;
        z2b z2bVar5 = (z2b) objB;
        if (z2bVar5 != null) {
            if (z2 && !((Collection) z2bVar5.a).isEmpty()) {
                utdVar.v = str3;
                utdVar.w = itdVar4;
                utdVar.x = z2bVar5;
                utdVar.B = z2;
                utdVar.E = 2;
                if (this.f.a(str3, utdVar) != jc3Var) {
                    str2 = str3;
                    z2bVar2 = z2bVar5;
                    z3 = z2;
                    itd itdVar6 = itdVar4;
                    z2bVar = z2bVar2;
                    str3 = str2;
                    itdVar2 = itdVar6;
                    z2 = z3;
                    ogkVarA = aud.a(str3);
                    Iterable<m8i> iterable8 = (Iterable) z2bVar.a;
                    arrayList = new ArrayList();
                    while (r9.hasNext()) {
                        l1iVarB = m8iVar.b();
                        if (l1iVarB != null) {
                            qh9VarF0 = e77.e0(l1iVarB);
                        } else {
                            haiVarD = m8iVar.d();
                            if (haiVarD != null) {
                                qh9VarF0 = e77.f0(haiVarD);
                            }
                            if (qh9Var3 != null) {
                                arrayList.add(qh9Var3);
                            }
                            qh9Var3 = null;
                        }
                        qh9Var3 = qh9VarF0;
                        if (qh9Var3 != null) {
                            arrayList.add(qh9Var3);
                        }
                        qh9Var3 = null;
                    }
                    utdVar.v = str3;
                    utdVar.w = itdVar2;
                    utdVar.x = z2bVar;
                    utdVar.y = ogkVarA;
                    utdVar.B = z2;
                    utdVar.E = 3;
                    objA = or7Var.a(arrayList, utdVar);
                    if (objA != jc3Var) {
                        strA = str3;
                        ogkVar = ogkVarA;
                        z4 = z2;
                        obj3 = objA;
                        list = (List) obj3;
                        if (ogkVar != null) {
                            listB = list;
                            ka4Var = null;
                        } else {
                            String strA4 = ogkVar.a();
                            utdVar.v = strA;
                            utdVar.w = itdVar2;
                            utdVar.x = z2bVar;
                            utdVar.y = ogkVar;
                            utdVar.z = list;
                            utdVar.B = z4;
                            utdVar.E = 4;
                            objB2 = j8iVar.b(strA4, itdVar2, 1, utdVar);
                            if (objB2 != jc3Var) {
                                ogk ogkVar5 = ogkVar;
                                z5 = z4;
                                list2 = list;
                                obj3 = objB2;
                                itdVar3 = itdVar2;
                                z2bVar3 = z2bVar;
                                ogkVar2 = ogkVar5;
                                z2bVar4 = (z2b) obj3;
                                if (z2bVar4 != null) {
                                    list3 = (List) z2bVar4.a;
                                } else {
                                    list3 = null;
                                }
                                if (list3 == null) {
                                    list3 = mp4.q;
                                }
                                arrayList2 = new ArrayList();
                                while (r3.hasNext()) {
                                    l1iVarB2 = m8iVar2.b();
                                    if (l1iVarB2 != null) {
                                        qh9VarF1 = e77.e0(l1iVarB2);
                                    } else {
                                        haiVarD2 = m8iVar2.d();
                                        if (haiVarD2 != null) {
                                            qh9VarF1 = e77.f0(haiVarD2);
                                        } else {
                                            qh9VarF1 = null;
                                        }
                                    }
                                    if (qh9VarF1 != null) {
                                        arrayList2.add(qh9VarF1);
                                    }
                                }
                                utdVar.v = strA;
                                utdVar.w = itdVar3;
                                utdVar.x = z2bVar3;
                                utdVar.y = ogkVar2;
                                ka4Var = null;
                                utdVar.z = null;
                                utdVar.A = list2;
                                utdVar.B = z5;
                                utdVar.E = 5;
                                objA2 = or7Var.a(arrayList2, utdVar);
                                if (objA2 != jc3Var) {
                                    obj = objA2;
                                    ogkVar = ogkVar2;
                                    z2bVar = z2bVar3;
                                    itdVar2 = itdVar3;
                                    arrayListF1 = ql2.f1(list2, (Iterable) obj);
                                    hashSet = new HashSet();
                                    arrayList6 = new ArrayList();
                                    size = arrayListF1.size();
                                    i = 0;
                                    while (i < size) {
                                        obj2 = arrayListF1.get(i);
                                        i++;
                                        qh9Var2 = (qh9) obj2;
                                        if (hashSet.add(new k3b(qh9Var2.a, qh9Var2.b))) {
                                            arrayList6.add(obj2);
                                        }
                                    }
                                    listB = aud.b(ogkVar.b(), arrayList6);
                                }
                            }
                        }
                        Iterable iterable9 = (Iterable) z2bVar.a;
                        arrayList3 = new ArrayList();
                        it = iterable9.iterator();
                        while (it.hasNext()) {
                            h3iVarC = ((m8i) it.next()).c();
                            if (h3iVarC != null) {
                                objU = tl8.U(h3iVarC);
                            } else {
                                objU = ka4Var;
                            }
                            if (objU != null) {
                                arrayList3.add(objU);
                            }
                        }
                        Iterable iterable10 = (Iterable) z2bVar.a;
                        arrayList4 = new ArrayList();
                        it2 = iterable10.iterator();
                        while (it2.hasNext()) {
                            nzhVarA = ((m8i) it2.next()).a();
                            if (nzhVarA != null) {
                                ka4VarS = tl8.S(nzhVarA);
                            } else {
                                ka4VarS = ka4Var;
                            }
                            if (ka4VarS != null) {
                                arrayList4.add(ka4VarS);
                            }
                        }
                        if (ogkVar != null) {
                            strA = ogkVar.a();
                        }
                        qh9VarM = fcb.M(listB, strA, itdVar2);
                        if (qh9VarM != null) {
                            arrayList5 = new ArrayList();
                            while (r0.hasNext()) {
                                if (((qh9) obj4) != qh9VarM) {
                                    arrayList5.add(obj4);
                                }
                            }
                            listB = arrayList5;
                        }
                        while (true) {
                            value2 = n5gVar.getValue();
                            qh9Var = qh9VarM;
                            if (n5gVar.i(value2, jtd.a((jtd) value2, null, ayc.k0(listB), ayc.k0(arrayList3), ayc.k0(arrayList4), qh9Var, false, false, null, z2bVar.b, null, null, null, null, null, null, false, null, false, null, 523969))) {
                                break;
                                break;
                            }
                            qh9VarM = qh9Var;
                        }
                    }
                }
            } else {
                itdVar2 = itdVar4;
                z2bVar = z2bVar5;
                ogkVarA = aud.a(str3);
                Iterable<m8i> iterable11 = (Iterable) z2bVar.a;
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    l1iVarB = m8iVar.b();
                    if (l1iVarB != null) {
                        qh9VarF0 = e77.e0(l1iVarB);
                    } else {
                        haiVarD = m8iVar.d();
                        if (haiVarD != null) {
                            qh9VarF0 = e77.f0(haiVarD);
                        }
                        if (qh9Var3 != null) {
                            arrayList.add(qh9Var3);
                        }
                        qh9Var3 = null;
                    }
                    qh9Var3 = qh9VarF0;
                    if (qh9Var3 != null) {
                        arrayList.add(qh9Var3);
                    }
                    qh9Var3 = null;
                }
                utdVar.v = str3;
                utdVar.w = itdVar2;
                utdVar.x = z2bVar;
                utdVar.y = ogkVarA;
                utdVar.B = z2;
                utdVar.E = 3;
                objA = or7Var.a(arrayList, utdVar);
                if (objA != jc3Var) {
                    strA = str3;
                    ogkVar = ogkVarA;
                    z4 = z2;
                    obj3 = objA;
                    list = (List) obj3;
                    if (ogkVar != null) {
                        listB = list;
                        ka4Var = null;
                    } else {
                        String strA5 = ogkVar.a();
                        utdVar.v = strA;
                        utdVar.w = itdVar2;
                        utdVar.x = z2bVar;
                        utdVar.y = ogkVar;
                        utdVar.z = list;
                        utdVar.B = z4;
                        utdVar.E = 4;
                        objB2 = j8iVar.b(strA5, itdVar2, 1, utdVar);
                        if (objB2 != jc3Var) {
                            ogk ogkVar6 = ogkVar;
                            z5 = z4;
                            list2 = list;
                            obj3 = objB2;
                            itdVar3 = itdVar2;
                            z2bVar3 = z2bVar;
                            ogkVar2 = ogkVar6;
                            z2bVar4 = (z2b) obj3;
                            if (z2bVar4 != null) {
                                list3 = (List) z2bVar4.a;
                            } else {
                                list3 = null;
                            }
                            if (list3 == null) {
                                list3 = mp4.q;
                            }
                            arrayList2 = new ArrayList();
                            while (r3.hasNext()) {
                                l1iVarB2 = m8iVar2.b();
                                if (l1iVarB2 != null) {
                                    qh9VarF1 = e77.e0(l1iVarB2);
                                } else {
                                    haiVarD2 = m8iVar2.d();
                                    if (haiVarD2 != null) {
                                        qh9VarF1 = e77.f0(haiVarD2);
                                    } else {
                                        qh9VarF1 = null;
                                    }
                                }
                                if (qh9VarF1 != null) {
                                    arrayList2.add(qh9VarF1);
                                }
                            }
                            utdVar.v = strA;
                            utdVar.w = itdVar3;
                            utdVar.x = z2bVar3;
                            utdVar.y = ogkVar2;
                            ka4Var = null;
                            utdVar.z = null;
                            utdVar.A = list2;
                            utdVar.B = z5;
                            utdVar.E = 5;
                            objA2 = or7Var.a(arrayList2, utdVar);
                            if (objA2 != jc3Var) {
                                obj = objA2;
                                ogkVar = ogkVar2;
                                z2bVar = z2bVar3;
                                itdVar2 = itdVar3;
                                arrayListF1 = ql2.f1(list2, (Iterable) obj);
                                hashSet = new HashSet();
                                arrayList6 = new ArrayList();
                                size = arrayListF1.size();
                                i = 0;
                                while (i < size) {
                                    obj2 = arrayListF1.get(i);
                                    i++;
                                    qh9Var2 = (qh9) obj2;
                                    if (hashSet.add(new k3b(qh9Var2.a, qh9Var2.b))) {
                                        arrayList6.add(obj2);
                                    }
                                }
                                listB = aud.b(ogkVar.b(), arrayList6);
                            }
                        }
                    }
                    Iterable iterable12 = (Iterable) z2bVar.a;
                    arrayList3 = new ArrayList();
                    it = iterable12.iterator();
                    while (it.hasNext()) {
                        h3iVarC = ((m8i) it.next()).c();
                        if (h3iVarC != null) {
                            objU = tl8.U(h3iVarC);
                        } else {
                            objU = ka4Var;
                        }
                        if (objU != null) {
                            arrayList3.add(objU);
                        }
                    }
                    Iterable iterable13 = (Iterable) z2bVar.a;
                    arrayList4 = new ArrayList();
                    it2 = iterable13.iterator();
                    while (it2.hasNext()) {
                        nzhVarA = ((m8i) it2.next()).a();
                        if (nzhVarA != null) {
                            ka4VarS = tl8.S(nzhVarA);
                        } else {
                            ka4VarS = ka4Var;
                        }
                        if (ka4VarS != null) {
                            arrayList4.add(ka4VarS);
                        }
                    }
                    if (ogkVar != null) {
                        strA = ogkVar.a();
                    }
                    qh9VarM = fcb.M(listB, strA, itdVar2);
                    if (qh9VarM != null) {
                        arrayList5 = new ArrayList();
                        while (r0.hasNext()) {
                            if (((qh9) obj4) != qh9VarM) {
                                arrayList5.add(obj4);
                            }
                        }
                        listB = arrayList5;
                    }
                    while (true) {
                        value2 = n5gVar.getValue();
                        qh9Var = qh9VarM;
                        if (n5gVar.i(value2, jtd.a((jtd) value2, null, ayc.k0(listB), ayc.k0(arrayList3), ayc.k0(arrayList4), qh9Var, false, false, null, z2bVar.b, null, null, null, null, null, null, false, null, false, null, 523969))) {
                            break;
                            break;
                        }
                        qh9VarM = qh9Var;
                    }
                }
            }
            return jc3Var;
        }
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, jtd.a((jtd) value, null, null, null, null, null, false, false, new xd9("Search failed"), null, null, null, null, null, null, null, false, null, false, null, 524127)));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(String str, la3 la3Var) throws Throwable {
        vtd vtdVar;
        String str2;
        Object obj;
        Object value;
        Object value2;
        Object value3;
        Object value4;
        if (la3Var instanceof vtd) {
            vtdVar = (vtd) la3Var;
            int i = vtdVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                vtdVar.y = i - Integer.MIN_VALUE;
            } else {
                vtdVar = new vtd(this, la3Var);
            }
        } else {
            vtdVar = new vtd(this, la3Var);
        }
        Object obj2 = vtdVar.w;
        int i2 = vtdVar.y;
        woi woiVar = woi.a;
        n5g n5gVar = this.k;
        if (i2 == 0) {
            d26.N(obj2);
            String string = xcg.y1(xcg.f1(str, "@")).toString();
            if (string.length() != 0) {
                wv0 wv0Var = this.b;
                wv0 wv0Var2 = wv0.x;
                Object obj3 = jc3.q;
                if (wv0Var == wv0Var2) {
                    vtdVar.v = null;
                    vtdVar.y = 1;
                    if (m(string, vtdVar) == obj3) {
                    }
                } else {
                    vtdVar.v = string;
                    vtdVar.y = 2;
                    Object objA = this.i.a(string, vtdVar);
                    if (objA != obj3) {
                        str2 = string;
                        obj = objA;
                    }
                }
                return obj3;
            }
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, jtd.a((jtd) value, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, dvf.t, true, null, 327647)));
            return woiVar;
        }
        if (i2 == 1) {
            d26.N(obj2);
            return woiVar;
        }
        if (i2 != 2) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str3 = vtdVar.v;
        d26.N(obj2);
        obj = ((dcd) obj2).q;
        str2 = str3;
        Throwable thA = dcd.a(obj);
        if (thA instanceof CancellationException) {
            throw thA;
        }
        if (obj instanceof acd) {
            obj = null;
        }
        sui suiVar = (sui) obj;
        if (suiVar == null) {
            suiVar = thA instanceof kwb ? new sui(str2, str2, null, str2, true, false, null, null, null, null, false, 32740) : null;
        }
        if (suiVar != null) {
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, jtd.a((jtd) value4, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, ayc.W(suiVar), true, null, 327647)));
        } else if (thA instanceof svb) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, jtd.a((jtd) value3, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, dvf.t, true, null, 327647)));
        } else {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, jtd.a((jtd) value2, null, null, null, null, null, false, false, thA != null ? gk7.L(thA) : null, null, null, null, null, null, null, null, false, dvf.t, true, null, 327519)));
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object m(String str, la3 la3Var) throws Throwable {
        wtd wtdVar;
        Object objE;
        n5g n5gVar;
        Object value;
        jtd jtdVar;
        Iterable iterable;
        if (la3Var instanceof wtd) {
            wtdVar = (wtd) la3Var;
            int i = wtdVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wtdVar.x = i - Integer.MIN_VALUE;
            } else {
                wtdVar = new wtd(this, la3Var);
            }
        } else {
            wtdVar = new wtd(this, la3Var);
        }
        Object obj = wtdVar.v;
        int i2 = wtdVar.x;
        if (i2 == 0) {
            d26.N(obj);
            wtdVar.x = 1;
            objE = this.i.e(str, wtdVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objE = ((dcd) obj).q;
        }
        Throwable thA = dcd.a(objE);
        if (thA instanceof CancellationException) {
            throw thA;
        }
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
            jtdVar = (jtd) value;
            iterable = (List) (objE instanceof acd ? null : objE);
            if (iterable == null) {
                iterable = mp4.q;
            }
        } while (!n5gVar.i(value, jtd.a(jtdVar, null, null, null, null, null, false, false, thA != null ? gk7.L(thA) : null, null, null, null, null, null, null, null, false, ayc.k0(iterable), true, null, 327519)));
        return woi.a;
    }
}
