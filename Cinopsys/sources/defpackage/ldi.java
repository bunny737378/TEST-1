package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ldi extends ojg implements ut5 {
    public byte A;
    public final /* synthetic */ odi B;
    public final /* synthetic */ ezh C;
    public final /* synthetic */ boolean D;
    public ya6 w;
    public ezh x;
    public LinkedHashMap y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldi(odi odiVar, ezh ezhVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = odiVar;
        this.C = ezhVar;
        this.D = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ldi) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ldi(this.B, this.C, this.D, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x0171  */
    /* JADX WARN: Code duplicated, block: B:30:0x0177  */
    /* JADX WARN: Code duplicated, block: B:33:0x018b  */
    /* JADX WARN: Code duplicated, block: B:34:0x018e  */
    /* JADX WARN: Code duplicated, block: B:37:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x01de  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:57:0x024b  */
    /* JADX WARN: Code duplicated, block: B:58:0x024e  */
    /* JADX WARN: Code duplicated, block: B:61:0x025d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0260  */
    /* JADX WARN: Code duplicated, block: B:65:0x026f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0272  */
    /* JADX WARN: Code duplicated, block: B:69:0x0281  */
    /* JADX WARN: Code duplicated, block: B:70:0x0284  */
    /* JADX WARN: Code duplicated, block: B:73:0x0293  */
    /* JADX WARN: Code duplicated, block: B:74:0x0296  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objM0;
        ya6 ya6Var;
        boolean z;
        Object objA;
        ezh ezhVar;
        Map map;
        ysh yshVar;
        qzh qzhVar;
        kfi kfiVar;
        String str;
        oxh oxhVar;
        String str2;
        buh buhVar;
        String str3;
        nmg nmgVar;
        String str4;
        String str5;
        boolean z2;
        y2i y2iVar;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Long l;
        long jLongValue;
        byte b = this.A;
        ja3 ja3Var = null;
        odi odiVar = this.B;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            mmg mmgVar = odiVar.c;
            this.A = (byte) 1;
            objM0 = leg.M0(this, new vi(mmgVar, ja3Var, (byte) 20), mmgVar.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
            objM0 = obj;
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = this.z;
            map = this.y;
            ezhVar = this.x;
            ya6 ya6Var2 = this.w;
            d26.N(obj);
            z = z3;
            ya6Var = ya6Var2;
            objA = obj;
        }
        Set set = (Set) objA;
        ya6Var.getClass();
        ezhVar.getClass();
        yshVar = ezhVar.j;
        qzhVar = ezhVar.g;
        s8i s8iVar = ezhVar.e;
        cxh cxhVar = ezhVar.c;
        kai kaiVar = ezhVar.d;
        o1i o1iVar = ezhVar.b;
        map.getClass();
        set.getClass();
        if (z) {
            map = np4.q;
        }
        boolean zI = ya6Var.i((nmg) map.get(skg.q), o1iVar.a, false);
        skg skgVar = skg.t;
        boolean zI2 = ya6Var.i((nmg) map.get(skgVar), o1iVar.b, set.contains(skgVar));
        boolean zI3 = ya6Var.i((nmg) map.get(skg.u), o1iVar.c, false);
        boolean zI4 = ya6Var.i((nmg) map.get(skg.v), o1iVar.d, false);
        nmg nmgVar2 = (nmg) map.get(skg.w);
        String str11 = kaiVar.a;
        String str12 = kaiVar.e;
        boolean zI5 = ya6Var.i(nmgVar2, str11, false);
        boolean zI6 = ya6Var.i((nmg) map.get(skg.x), kaiVar.b, false);
        boolean zI7 = ya6Var.i((nmg) map.get(skg.y), cxhVar.a, false);
        skg skgVar2 = skg.z;
        boolean zI8 = ya6Var.i((nmg) map.get(skgVar2), cxhVar.b, set.contains(skgVar2));
        boolean zI9 = ya6Var.i((nmg) map.get(skg.A), cxhVar.c, false);
        boolean zI10 = ya6Var.i((nmg) map.get(skg.B), s8iVar.a, false);
        boolean zI11 = ya6Var.i((nmg) map.get(skg.C), s8iVar.b, false);
        nmg nmgVar3 = (nmg) map.get(skg.D);
        kfiVar = ezhVar.h;
        if (kfiVar != null) {
            str = kfiVar.a;
        } else {
            str = null;
        }
        boolean zI12 = ya6Var.i(nmgVar3, str, false);
        skg skgVar3 = skg.E;
        nmg nmgVar4 = (nmg) map.get(skgVar3);
        oxhVar = ezhVar.i;
        if (oxhVar != null) {
            str2 = oxhVar.a;
        } else {
            str2 = null;
        }
        boolean zI13 = ya6Var.i(nmgVar4, str2, set.contains(skgVar3));
        nmg nmgVar5 = (nmg) map.get(skg.F);
        buhVar = ezhVar.f;
        if (buhVar != null) {
            str3 = buhVar.a;
        } else {
            str3 = null;
        }
        boolean zI14 = ya6Var.i(nmgVar5, str3, false);
        nmgVar = (nmg) map.get(skg.G);
        String str13 = o1iVar.f;
        String str14 = kaiVar.d;
        String str15 = s8iVar.c;
        String str16 = cxhVar.e;
        if (qzhVar != null) {
            str4 = qzhVar.d;
        } else {
            str4 = null;
        }
        str5 = (String) ql2.U0(ze0.M0(new String[]{str13, str14, str15, str16, str4}));
        if (ya6Var.i(nmgVar, str5, false)) {
            if (nmgVar != null && (l = nmgVar.c) != null) {
                jLongValue = l.longValue();
                if (str5 != null) {
                    gu3 gu3Var = gu3.a;
                    z2 = gu3.A() - jLongValue > 21600000;
                }
            }
        }
        boolean zI15 = ya6Var.i((nmg) map.get(skg.H), o1iVar.h, false);
        boolean zI16 = ya6Var.i((nmg) map.get(skg.I), str12, false);
        boolean zI17 = ya6Var.i((nmg) map.get(skg.J), str12, false);
        boolean zI18 = ya6Var.i((nmg) map.get(skg.K), s8iVar.d, false);
        boolean zI19 = ya6Var.i((nmg) map.get(skg.L), kaiVar.f, false);
        nmg nmgVar6 = (nmg) map.get(skg.M);
        y2iVar = ezhVar.k;
        if (y2iVar != null) {
            str6 = y2iVar.a;
        } else {
            str6 = null;
        }
        boolean zI20 = ya6Var.i(nmgVar6, str6, false);
        nmg nmgVar7 = (nmg) map.get(skg.N);
        if (qzhVar != null) {
            str7 = qzhVar.c;
        } else {
            str7 = null;
        }
        boolean zI21 = ya6Var.i(nmgVar7, str7, false);
        nmg nmgVar8 = (nmg) map.get(skg.P);
        if (qzhVar != null) {
            str8 = qzhVar.a;
        } else {
            str8 = null;
        }
        boolean zI22 = ya6Var.i(nmgVar8, str8, false);
        nmg nmgVar9 = (nmg) map.get(skg.Q);
        if (yshVar != null) {
            str9 = yshVar.c;
        } else {
            str9 = null;
        }
        boolean zI23 = ya6Var.i(nmgVar9, str9, false);
        nmg nmgVar10 = (nmg) map.get(skg.R);
        if (yshVar != null) {
            str10 = yshVar.b;
        } else {
            str10 = null;
        }
        return new gng(zI, zI2, zI3, zI4, zI5, zI6, zI7, zI8, zI9, zI10, zI11, zI12, zI13, zI14, z2, zI15, zI16, zI17, zI18, zI19, zI20, zI21, zI22, zI23, ya6Var.i(nmgVar10, str10, false), ezhVar);
        Iterable iterable = (Iterable) objM0;
        int iQ = kk8.Q(rl2.t0(iterable, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj2 : iterable) {
            linkedHashMap.put(((nmg) obj2).a, obj2);
        }
        ya6Var = odiVar.f;
        this.w = ya6Var;
        ezh ezhVar2 = this.C;
        this.x = ezhVar2;
        this.y = linkedHashMap;
        z = this.D;
        this.z = z;
        this.A = (byte) 2;
        objA = odiVar.a(this);
        if (objA != jc3Var) {
            ezhVar = ezhVar2;
            map = linkedHashMap;
            Set set2 = (Set) objA;
            ya6Var.getClass();
            ezhVar.getClass();
            yshVar = ezhVar.j;
            qzhVar = ezhVar.g;
            s8i s8iVar2 = ezhVar.e;
            cxh cxhVar2 = ezhVar.c;
            kai kaiVar2 = ezhVar.d;
            o1i o1iVar2 = ezhVar.b;
            map.getClass();
            set2.getClass();
            if (z) {
                map = np4.q;
            }
            boolean zI24 = ya6Var.i((nmg) map.get(skg.q), o1iVar2.a, false);
            skg skgVar4 = skg.t;
            boolean zI25 = ya6Var.i((nmg) map.get(skgVar4), o1iVar2.b, set2.contains(skgVar4));
            boolean zI26 = ya6Var.i((nmg) map.get(skg.u), o1iVar2.c, false);
            boolean zI27 = ya6Var.i((nmg) map.get(skg.v), o1iVar2.d, false);
            nmg nmgVar11 = (nmg) map.get(skg.w);
            String str17 = kaiVar2.a;
            String str18 = kaiVar2.e;
            boolean zI28 = ya6Var.i(nmgVar11, str17, false);
            boolean zI29 = ya6Var.i((nmg) map.get(skg.x), kaiVar2.b, false);
            boolean zI30 = ya6Var.i((nmg) map.get(skg.y), cxhVar2.a, false);
            skg skgVar5 = skg.z;
            boolean zI31 = ya6Var.i((nmg) map.get(skgVar5), cxhVar2.b, set2.contains(skgVar5));
            boolean zI32 = ya6Var.i((nmg) map.get(skg.A), cxhVar2.c, false);
            boolean zI110 = ya6Var.i((nmg) map.get(skg.B), s8iVar2.a, false);
            boolean zI111 = ya6Var.i((nmg) map.get(skg.C), s8iVar2.b, false);
            nmg nmgVar12 = (nmg) map.get(skg.D);
            kfiVar = ezhVar.h;
            if (kfiVar != null) {
                str = kfiVar.a;
            } else {
                str = null;
            }
            boolean zI112 = ya6Var.i(nmgVar12, str, false);
            skg skgVar6 = skg.E;
            nmg nmgVar13 = (nmg) map.get(skgVar6);
            oxhVar = ezhVar.i;
            if (oxhVar != null) {
                str2 = oxhVar.a;
            } else {
                str2 = null;
            }
            boolean zI113 = ya6Var.i(nmgVar13, str2, set2.contains(skgVar6));
            nmg nmgVar14 = (nmg) map.get(skg.F);
            buhVar = ezhVar.f;
            if (buhVar != null) {
                str3 = buhVar.a;
            } else {
                str3 = null;
            }
            boolean zI114 = ya6Var.i(nmgVar14, str3, false);
            nmgVar = (nmg) map.get(skg.G);
            String str19 = o1iVar2.f;
            String str110 = kaiVar2.d;
            String str111 = s8iVar2.c;
            String str112 = cxhVar2.e;
            if (qzhVar != null) {
                str4 = qzhVar.d;
            } else {
                str4 = null;
            }
            str5 = (String) ql2.U0(ze0.M0(new String[]{str19, str110, str111, str112, str4}));
            if (ya6Var.i(nmgVar, str5, false)) {
                if (nmgVar != null) {
                    jLongValue = l.longValue();
                    if (str5 != null) {
                        gu3 gu3Var2 = gu3.a;
                        if (gu3.A() - jLongValue > 21600000) {
                        }
                    }
                }
            }
            boolean zI115 = ya6Var.i((nmg) map.get(skg.H), o1iVar2.h, false);
            boolean zI116 = ya6Var.i((nmg) map.get(skg.I), str18, false);
            boolean zI117 = ya6Var.i((nmg) map.get(skg.J), str18, false);
            boolean zI118 = ya6Var.i((nmg) map.get(skg.K), s8iVar2.d, false);
            boolean zI119 = ya6Var.i((nmg) map.get(skg.L), kaiVar2.f, false);
            nmg nmgVar15 = (nmg) map.get(skg.M);
            y2iVar = ezhVar.k;
            if (y2iVar != null) {
                str6 = y2iVar.a;
            } else {
                str6 = null;
            }
            boolean zI210 = ya6Var.i(nmgVar15, str6, false);
            nmg nmgVar16 = (nmg) map.get(skg.N);
            if (qzhVar != null) {
                str7 = qzhVar.c;
            } else {
                str7 = null;
            }
            boolean zI211 = ya6Var.i(nmgVar16, str7, false);
            nmg nmgVar17 = (nmg) map.get(skg.P);
            if (qzhVar != null) {
                str8 = qzhVar.a;
            } else {
                str8 = null;
            }
            boolean zI212 = ya6Var.i(nmgVar17, str8, false);
            nmg nmgVar18 = (nmg) map.get(skg.Q);
            if (yshVar != null) {
                str9 = yshVar.c;
            } else {
                str9 = null;
            }
            boolean zI213 = ya6Var.i(nmgVar18, str9, false);
            nmg nmgVar19 = (nmg) map.get(skg.R);
            if (yshVar != null) {
                str10 = yshVar.b;
            } else {
                str10 = null;
            }
            return new gng(zI24, zI25, zI26, zI27, zI28, zI29, zI30, zI31, zI32, zI110, zI111, zI112, zI113, zI114, z2, zI115, zI116, zI117, zI118, zI119, zI210, zI211, zI212, zI213, ya6Var.i(nmgVar19, str10, false), ezhVar);
        }
        return jc3Var;
    }
}
