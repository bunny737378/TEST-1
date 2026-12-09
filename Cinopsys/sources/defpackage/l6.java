package defpackage;

import com.cinopsys.movieshows.data.worker.DriveBackupWorker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l6 extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l6(String str, int i, jt7 jt7Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 17;
        this.y = str;
        this.x = i;
        this.A = jt7Var;
    }

    private final Object A(Object obj) throws Throwable {
        Object value;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        Object value2;
        zs5 zs5Var = (zs5) this.A;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                n5g n5gVar = zs5Var.d;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, xs5.b((xs5) value, null, false, true, false, false, 123)));
                v4aVar = zs5Var.g;
                this.y = v4aVar;
                this.z = zs5Var;
                this.x = (byte) 1;
                if (v4aVar.c(this) != jc3Var) {
                }
                return jc3Var;
            }
            if (b != 1) {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = (v4a) this.y;
                try {
                    d26.N(obj);
                    v4aVar = v4aVar2;
                    v4aVar.g(null);
                    return woi.a;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            zs5Var = (zs5) this.z;
            v4a v4aVar3 = (v4a) this.y;
            d26.N(obj);
            v4aVar = v4aVar3;
            if (!((xs5) zs5Var.d.getValue()).e) {
                this.y = v4aVar;
                this.z = null;
                this.x = (byte) 2;
                if (zs5Var.f(false, this) != jc3Var) {
                    v4aVar2 = v4aVar;
                    v4aVar = v4aVar2;
                }
                return jc3Var;
            }
            n5g n5gVar2 = zs5Var.d;
            do {
                value2 = n5gVar2.getValue();
            } while (!n5gVar2.i(value2, xs5.b((xs5) value2, null, false, false, false, false, 123)));
            v4aVar.g(null);
            return woi.a;
        } catch (Throwable th3) {
            v4a v4aVar4 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar4;
            v4aVar2.g(null);
            throw th;
        }
    }

    private final Object B(Object obj) throws Exception {
        String str = (String) this.y;
        bjd bjdVar = (bjd) this.z;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT * FROM liked_lists\n        WHERE REPLACE(REPLACE(LOWER(list_name), ' ', ''), '-', '') LIKE '%' || ? || '%'\n        ORDER BY\n            CASE\n                WHEN REPLACE(REPLACE(LOWER(list_name), ' ', ''), '-', '') LIKE ? || '%' THEN 0\n                ELSE 1\n            END,\n            list_name COLLATE NOCASE ASC\n        LIMIT ?\n    ");
        try {
            jjdVarF0.A(1, str);
            jjdVarF0.A(2, str);
            jjdVarF0.e(3, this.x);
            int iP = dtk.p(jjdVarF0, "list_backend_id");
            int iP2 = dtk.p(jjdVarF0, "owner_slug");
            int iP3 = dtk.p(jjdVarF0, "owner_username");
            int iP4 = dtk.p(jjdVarF0, "list_name");
            int iP5 = dtk.p(jjdVarF0, "list_slug");
            int iP6 = dtk.p(jjdVarF0, "description");
            int iP7 = dtk.p(jjdVarF0, "privacy");
            int iP8 = dtk.p(jjdVarF0, "item_count");
            int iP9 = dtk.p(jjdVarF0, "liked_at");
            int iP10 = dtk.p(jjdVarF0, "list_updated_at");
            int iP11 = dtk.p(jjdVarF0, "poster_urls");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                String strL = jjdVarF0.L(iP);
                String strL2 = jjdVarF0.L(iP2);
                String strL3 = jjdVarF0.isNull(iP3) ? null : jjdVarF0.L(iP3);
                String strL4 = jjdVarF0.L(iP4);
                String strL5 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                String strL6 = jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6);
                String strL7 = jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7);
                int i = iP2;
                int i2 = iP3;
                int i3 = (int) jjdVarF0.getLong(iP8);
                String strL8 = jjdVarF0.L(iP9);
                String strL9 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                String strL10 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                hi2 hi2Var = ((jt7) this.A).c;
                arrayList.add(new lt7(strL, strL2, strL3, strL4, strL5, strL6, strL7, i3, strL8, strL9, hi2.p(strL10)));
                iP2 = i;
                iP3 = i2;
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00e4 A[EDGE_INSN: B:103:0x00e4->B:40:0x00e4 BREAK  A[LOOP:1: B:32:0x00cd->B:105:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:52:0x013d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0144  */
    /* JADX WARN: Code duplicated, block: B:56:0x0148  */
    /* JADX WARN: Code duplicated, block: B:62:0x0160  */
    /* JADX WARN: Code duplicated, block: B:64:0x0164  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    /* JADX WARN: Code duplicated, block: B:71:0x017c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0180  */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    /* JADX WARN: Code duplicated, block: B:77:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x018f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0192  */
    /* JADX WARN: Code duplicated, block: B:82:0x0196  */
    /* JADX WARN: Code duplicated, block: B:84:0x0199  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:99:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final Object C(Object obj) {
        ea8 ea8VarN;
        Object objT;
        ea8 ea8Var;
        Object objB;
        ea8 ea8Var2;
        ea8 ea8Var3;
        boolean z;
        doh dohVar;
        List list;
        Iterator it;
        Object next;
        gj9 gj9Var;
        tf5 tf5Var;
        Object next2;
        ne6 ne6Var;
        Boolean boolValueOf;
        ne6 ne6Var2;
        LinkedHashSet linkedHashSet;
        Iterator it2;
        String str;
        String str2;
        String str3;
        String str4;
        Integer num;
        String str5;
        Integer num2;
        String str6;
        ArrayList arrayList;
        String str7;
        String str8;
        String str9;
        String str10;
        ne6 ne6Var3;
        ui9 ui9Var = (ui9) this.A;
        byte b = this.x;
        int i = 0;
        byte b2 = 3;
        byte b3 = 1;
        String str11 = null;
        Object[] objArr = 0;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            gu3 gu3Var = gu3.a;
            ea8VarN = gu3.N();
            this.y = ea8VarN;
            this.x = (byte) 1;
            objT = i53.T(ui9Var.e, new l26(ui9Var, objArr == true ? 1 : 0, (byte) 12), this);
            if (objT != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            ea8VarN = (ea8) this.y;
            d26.N(obj);
            objT = obj;
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ea8Var3 = (ea8) this.z;
            ea8 ea8Var4 = (ea8) this.y;
            d26.N(obj);
            ea8Var2 = ea8Var4;
            objB = obj;
        }
        dohVar = (doh) objB;
        if (dohVar != null) {
            ea8Var = ea8Var3;
            ea8VarN = ea8Var2;
            List list2 = vi9.a;
            ea8VarN.getClass();
            if (ea8Var != null || ea8Var.compareTo(tl8.A(ea8VarN, new zq3(i, b2, i, 5))) > 0) {
                z = true;
            } else {
                z = false;
            }
            return new di9(0, 0, null, null, 0, null, null, null, null, ea8VarN, z);
        }
        list = dohVar.a;
        it = list.iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((gj9) next).a <= 0);
        gj9Var = (gj9) next;
        if (gj9Var == null) {
            gj9Var = (gj9) ql2.K0(list);
        }
        tf5Var = new tf5(new uf5(d9e.S(ze0.s0(new b9e[]{new lv7(gj9Var, (byte) 1), new fd5(new df0(list, b3), true, new o69(gj9Var, b2))}), new h1e((byte) 17)), new md9((byte) 6), g9e.z));
        do {
            if (tf5Var.hasNext()) {
                next2 = null;
                break;
            }
            next2 = tf5Var.next();
            ne6Var3 = (ne6) next2;
            if (ne6Var3.r == null) {
                break;
            }
        } while (ne6Var3.p == null);
        ne6Var = (ne6) next2;
        if (ne6Var != null) {
            boolValueOf = Boolean.valueOf(e77.i(ne6Var.d, "movie"));
        } else {
            boolValueOf = null;
        }
        ne6Var2 = (ne6) ql2.K0(gj9Var.c);
        linkedHashSet = new LinkedHashSet();
        it2 = list.iterator();
        while (it2.hasNext()) {
            List<ne6> list3 = ((gj9) it2.next()).c;
            arrayList = new ArrayList(rl2.t0(list3, 10));
            for (ne6 ne6Var4 : list3) {
                ui9Var.getClass();
                str7 = ne6Var4.d;
                str8 = ne6Var4.e;
                if (e77.i(str7, "movie")) {
                    str10 = "movie_";
                } else {
                    str9 = ne6Var4.i;
                    if (str9 != null) {
                        str8 = str9;
                    }
                    str10 = "show_";
                }
                arrayList.add(bjb.p(str10, str8));
            }
            vl2.x0(linkedHashSet, arrayList);
        }
        int i2 = gj9Var.a;
        int i3 = gj9Var.g;
        if (e77.i(ne6Var2.d, "movie")) {
            str = ne6Var2.g;
        } else {
            str = ne6Var2.k;
        }
        String str12 = str;
        str2 = ne6Var2.l;
        if (e77.i(ne6Var2.d, "movie")) {
            str3 = null;
        } else {
            str3 = str2;
        }
        int size = linkedHashSet.size() - 1;
        if (ne6Var != null) {
            str6 = ne6Var.r;
            if (str6 == null) {
                str6 = ne6Var.p;
            }
            str4 = str6;
        } else {
            str4 = null;
        }
        if (ne6Var != null) {
            if (e77.i(boolValueOf, Boolean.TRUE)) {
                num2 = ne6Var.f;
            } else {
                num2 = ne6Var.j;
            }
            num = num2;
        } else {
            num = null;
        }
        if (ne6Var != null) {
            if (e77.i(boolValueOf, Boolean.TRUE)) {
                str5 = ne6Var.e;
            } else {
                str5 = ne6Var.i;
            }
            str11 = str5;
        }
        return new di9(i2, i3, str12, str3, size, str4, num, str11, boolValueOf, ea8Var2, false);
        ea8Var = (ea8) objT;
        if (ea8Var != null) {
            this.y = ea8VarN;
            this.z = ea8Var;
            this.x = (byte) 2;
            objB = ui9Var.b(ea8Var, ea8VarN, this);
            if (objB != jc3Var) {
                ea8Var2 = ea8VarN;
                ea8Var3 = ea8Var;
                dohVar = (doh) objB;
                if (dohVar != null) {
                    list = dohVar.a;
                    it = list.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((gj9) next).a <= 0);
                    gj9Var = (gj9) next;
                    if (gj9Var == null) {
                        gj9Var = (gj9) ql2.K0(list);
                    }
                    tf5Var = new tf5(new uf5(d9e.S(ze0.s0(new b9e[]{new lv7(gj9Var, (byte) 1), new fd5(new df0(list, b3), true, new o69(gj9Var, b2))}), new h1e((byte) 17)), new md9((byte) 6), g9e.z));
                    do {
                        if (tf5Var.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = tf5Var.next();
                        ne6Var3 = (ne6) next2;
                        if (ne6Var3.r == null) {
                            break;
                            break;
                        }
                    } while (ne6Var3.p == null);
                    ne6Var = (ne6) next2;
                    if (ne6Var != null) {
                        boolValueOf = Boolean.valueOf(e77.i(ne6Var.d, "movie"));
                    } else {
                        boolValueOf = null;
                    }
                    ne6Var2 = (ne6) ql2.K0(gj9Var.c);
                    linkedHashSet = new LinkedHashSet();
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        List<ne6> list4 = ((gj9) it2.next()).c;
                        arrayList = new ArrayList(rl2.t0(list4, 10));
                        while (r10.hasNext()) {
                            ui9Var.getClass();
                            str7 = ne6Var4.d;
                            str8 = ne6Var4.e;
                            if (e77.i(str7, "movie")) {
                                str10 = "movie_";
                            } else {
                                str9 = ne6Var4.i;
                                if (str9 != null) {
                                    str8 = str9;
                                }
                                str10 = "show_";
                            }
                            arrayList.add(bjb.p(str10, str8));
                        }
                        vl2.x0(linkedHashSet, arrayList);
                    }
                    int i4 = gj9Var.a;
                    int i5 = gj9Var.g;
                    if (e77.i(ne6Var2.d, "movie")) {
                        str = ne6Var2.g;
                    } else {
                        str = ne6Var2.k;
                    }
                    String str13 = str;
                    str2 = ne6Var2.l;
                    if (e77.i(ne6Var2.d, "movie")) {
                        str3 = str2;
                    } else {
                        str3 = null;
                    }
                    int size2 = linkedHashSet.size() - 1;
                    if (ne6Var != null) {
                        str6 = ne6Var.r;
                        if (str6 == null) {
                            str6 = ne6Var.p;
                        }
                        str4 = str6;
                    } else {
                        str4 = null;
                    }
                    if (ne6Var != null) {
                        if (e77.i(boolValueOf, Boolean.TRUE)) {
                            num2 = ne6Var.f;
                        } else {
                            num2 = ne6Var.j;
                        }
                        num = num2;
                    } else {
                        num = null;
                    }
                    if (ne6Var != null) {
                        if (e77.i(boolValueOf, Boolean.TRUE)) {
                            str5 = ne6Var.e;
                        } else {
                            str5 = ne6Var.i;
                        }
                        str11 = str5;
                    }
                    return new di9(i4, i5, str13, str3, size2, str4, num, str11, boolValueOf, ea8Var2, false);
                }
                ea8Var = ea8Var3;
                ea8VarN = ea8Var2;
            }
            return jc3Var;
        }
        List list5 = vi9.a;
        ea8VarN.getClass();
        if (ea8Var != null) {
            z = true;
        } else {
            z = true;
        }
        return new di9(0, 0, null, null, 0, null, null, null, null, ea8VarN, z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036 A[PHI: r10
      0x0036: PHI (r10v4 java.util.Iterator) = (r10v2 java.util.Iterator), (r10v3 java.util.Iterator), (r10v6 java.util.Iterator) binds: [B:10:0x002d, B:16:0x0070, B:6:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0058 A[PHI: r1 r10
      0x0058: PHI (r1v1 tp9) = (r1v7 tp9), (r1v9 tp9) binds: [B:14:0x0056, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r10v3 java.util.Iterator) = (r10v4 java.util.Iterator), (r10v5 java.util.Iterator) binds: [B:14:0x0056, B:9:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0070 -> B:11:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object E(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.z
            pfi r0 = (defpackage.pfi) r0
            byte r1 = r9.x
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L20
            if (r1 != r3) goto L1a
            java.lang.Object r1 = r9.y
            java.util.Iterator r1 = (java.util.Iterator) r1
            defpackage.d26.N(r10)
            r10 = r1
            goto L36
        L1a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r2
        L20:
            java.lang.Object r1 = r9.A
            tp9 r1 = (defpackage.tp9) r1
            java.lang.Object r6 = r9.y
            java.util.Iterator r6 = (java.util.Iterator) r6
            defpackage.d26.N(r10)
            r10 = r6
            goto L58
        L2d:
            defpackage.d26.N(r10)
            java.util.List r10 = defpackage.vp9.b
            java.util.Iterator r10 = r10.iterator()
        L36:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L73
            java.lang.Object r1 = r10.next()
            tp9 r1 = (defpackage.tp9) r1
            java.lang.String r6 = r1.a
            java.lang.String r7 = "DROP TABLE IF EXISTS temp."
            java.lang.String r6 = r7.concat(r6)
            r9.z = r0
            r9.y = r10
            r9.A = r1
            r9.x = r4
            java.lang.Object r6 = defpackage.ayc.x(r0, r6, r9)
            if (r6 == r5) goto L72
        L58:
            java.lang.String r6 = r1.a
            java.lang.String r1 = r1.b
            java.lang.String r7 = "CREATE TEMP TABLE "
            java.lang.String r8 = " AS "
            java.lang.String r1 = defpackage.cg5.n(r7, r6, r8, r1)
            r9.z = r0
            r9.y = r10
            r9.A = r2
            r9.x = r3
            java.lang.Object r1 = defpackage.ayc.x(r0, r1, r9)
            if (r1 != r5) goto L36
        L72:
            return r5
        L73:
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6.E(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0163  */
    /* JADX WARN: Code duplicated, block: B:59:0x021f A[LOOP:1: B:59:0x021f->B:67:?, LOOP_START] */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0154, code lost:
    
        if (defpackage.kfa.f(r8, r6, r5, r8, r0, r12, r1, r7, 4) == r11) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object F(java.lang.Object r95) {
        /*
            Method dump skipped, instruction units count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6.F(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x010d, code lost:
    
        if (r1 != r8) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x01d6, code lost:
    
        if (r0 == r8) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x01d8, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object G(java.lang.Object r93) {
        /*
            Method dump skipped, instruction units count: 917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6.G(java.lang.Object):java.lang.Object");
    }

    private final Object H(Object obj) {
        l6 l6Var;
        l8a l8aVar = (l8a) this.y;
        byte b = this.x;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            uqi uqiVar = l8aVar.b;
            wv0 wv0Var = l8aVar.g;
            yk0 yk0Var = (yk0) this.z;
            int i = yk0Var.b;
            boolean z = yk0Var.c;
            qh9 qh9Var = (qh9) this.A;
            cn9 cn9Var = new cn9(qh9Var.a, qh9Var.i, null, null);
            this.x = (byte) 1;
            hb7 hb7Var = uqi.b;
            l6Var = this;
            obj = uqiVar.i(wv0Var, i, z, cn9Var, null, l6Var);
            if (obj != jc3Var) {
            }
            return jc3Var;
        }
        if (b != 1) {
            if (b == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        l6Var = this;
        List list = (List) obj;
        if (!list.isEmpty()) {
            l6Var.x = (byte) 2;
            if (l8aVar.p(list, l6Var) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009d, code lost:
    
        if (defpackage.yz.a(r0, r1, r2, null, null, r12, 12) == r10) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object I(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.y
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r12.z
            hc3 r0 = (defpackage.hc3) r0
            byte r1 = r12.x
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 3
            r4 = 1
            woi r8 = defpackage.woi.a
            r6 = 2
            r9 = 0
            jc3 r10 = defpackage.jc3.q
            if (r1 == 0) goto L30
            if (r1 == r4) goto L2c
            if (r1 == r6) goto L28
            if (r1 != r3) goto L22
            defpackage.d26.N(r13)
            goto La0
        L22:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r9
        L28:
            defpackage.d26.N(r13)
            goto L7e
        L2c:
            defpackage.d26.N(r13)
            return r8
        L30:
            defpackage.d26.N(r13)
            java.util.LinkedHashSet r1 = defpackage.waa.a
            boolean r11 = r1.contains(r7)
            if (r11 != 0) goto L71
            yb3 r0 = r0.i()
            xe8 r11 = defpackage.xe8.S
            wb3 r0 = r0.R(r11)
            zs9 r0 = (defpackage.zs9) r0
            if (r0 == 0) goto L53
            float r0 = r0.G()
            java.lang.Float r11 = new java.lang.Float
            r11.<init>(r0)
            goto L54
        L53:
            r11 = r9
        L54:
            r0 = 0
            boolean r0 = defpackage.e77.h(r11, r0)
            if (r0 == 0) goto L72
            r1.add(r7)
            java.lang.Object r0 = r12.A
            yz r0 = (defpackage.yz) r0
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r2)
            r12.z = r9
            r12.x = r4
            java.lang.Object r0 = r0.f(r12, r1)
            if (r0 == r10) goto L9f
        L71:
            return r8
        L72:
            r12.z = r9
            r12.x = r6
            r0 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r0 = defpackage.bf3.p(r0, r12)
            if (r0 == r10) goto L9f
        L7e:
            java.lang.Object r0 = r12.A
            yz r0 = (defpackage.yz) r0
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r2)
            r2 = 0
            qp3 r4 = defpackage.ol4.d
            r11 = 1800(0x708, float:2.522E-42)
            tji r2 = defpackage.ayc.o0(r11, r2, r4, r6)
            r12.z = r9
            r12.x = r3
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r12
            java.lang.Object r0 = defpackage.yz.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r10) goto La0
        L9f:
            return r10
        La0:
            java.util.LinkedHashSet r0 = defpackage.waa.a
            r0.add(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6.I(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r0.f((defpackage.wv0) r6, r3, r5) == r4) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object J(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.x
            r1 = 0
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r0 == 0) goto L1f
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            defpackage.d26.N(r6)
            goto L47
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            return r1
        L17:
            java.lang.Object r0 = r5.y
            vc8 r0 = (defpackage.vc8) r0
            defpackage.d26.N(r6)
            goto L36
        L1f:
            defpackage.d26.N(r6)
            java.lang.Object r6 = r5.z
            qza r6 = (defpackage.qza) r6
            vc8 r0 = r6.w
            ixb r6 = r6.c
            rg5 r6 = r6.o
            r5.y = r0
            r5.x = r3
            java.lang.Object r6 = defpackage.bf3.v(r6, r5)
            if (r6 == r4) goto L46
        L36:
            wv0 r6 = (defpackage.wv0) r6
            java.lang.Object r3 = r5.A
            ev6 r3 = (defpackage.ev6) r3
            r5.y = r1
            r5.x = r2
            java.lang.Object r5 = r0.f(r6, r3, r5)
            if (r5 != r4) goto L47
        L46:
            return r4
        L47:
            woi r5 = defpackage.woi.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6.J(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r8.m(defpackage.mm4.a, r7) == r6) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object K(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.y
            qza r0 = (defpackage.qza) r0
            byte r1 = r7.x
            r2 = 0
            r3 = 3
            r4 = 1
            r5 = 2
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L24
            if (r1 == r5) goto L1e
            if (r1 != r3) goto L18
            defpackage.d26.N(r8)
            goto L6a
        L18:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L1e:
            java.lang.Object r1 = r7.z
            defpackage.d26.N(r8)
            goto L55
        L24:
            defpackage.d26.N(r8)
            dcd r8 = (defpackage.dcd) r8
            java.lang.Object r8 = r8.q
        L2b:
            r1 = r8
            goto L3f
        L2d:
            defpackage.d26.N(r8)
            d98 r8 = r0.x
            java.lang.Object r1 = r7.A
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r7.x = r4
            java.lang.Object r8 = r8.h(r1, r7)
            if (r8 != r6) goto L2b
            goto L69
        L3f:
            boolean r8 = r1 instanceof defpackage.acd
            if (r8 != 0) goto L55
            r8 = r1
            java.lang.String r8 = (java.lang.String) r8
            vxa r4 = new vxa
            r4.<init>(r8, r2)
            r7.z = r1
            r7.x = r5
            java.lang.Object r8 = r0.m(r4, r7)
            if (r8 == r6) goto L69
        L55:
            java.lang.Throwable r8 = defpackage.dcd.a(r1)
            if (r8 == 0) goto L6a
            roe r8 = r0.O
            r7.z = r1
            r7.x = r3
            mm4 r0 = defpackage.mm4.a
            java.lang.Object r7 = r8.m(r0, r7)
            if (r7 != r6) goto L6a
        L69:
            return r6
        L6a:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6.K(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x01c5 A[LOOP:0: B:17:0x007d->B:21:0x01c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x01c2 A[SYNTHETIC] */
    private final Object L(Object obj) {
        Object objS;
        Object objJ;
        ue6 ue6Var;
        e5d e5dVar;
        n5g n5gVar;
        Object value;
        ne6 ne6Var;
        ne6 ne6Var2 = (ne6) this.A;
        qza qzaVar = (qza) this.z;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            w6j w6jVar = qzaVar.s;
            String str = ne6Var2.a;
            String str2 = ne6Var2.d;
            String str3 = ne6Var2.e;
            String str4 = ne6Var2.i;
            Integer num = ne6Var2.m;
            Integer num2 = ne6Var2.n;
            String str5 = ne6Var2.b;
            this.x = (byte) 1;
            objS = w6jVar.S(this, num, num2, str, str2, str3, str4, str5);
            if (objS != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
            objS = obj;
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ue6 ue6Var2 = (ue6) this.y;
            d26.N(obj);
            ue6Var = ue6Var2;
            objJ = obj;
        }
        e5dVar = (e5d) objJ;
        n5gVar = qzaVar.L;
        while (true) {
            value = n5gVar.getValue();
            ne6Var = ne6Var2;
            if (n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, true, ne6Var, false, ue6Var, e5dVar, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -817, 33554431))) {
                return woi.a;
            }
            ne6Var2 = ne6Var;
        }
        ue6 ue6Var3 = (ue6) objS;
        w6j w6jVar2 = qzaVar.s;
        String str6 = ne6Var2.a;
        String str7 = ne6Var2.d;
        String str8 = ne6Var2.e;
        String str9 = ne6Var2.i;
        Integer num3 = ne6Var2.m;
        Integer num4 = ne6Var2.n;
        this.y = ue6Var3;
        this.x = (byte) 2;
        objJ = w6jVar2.j(str6, str7, str8, str9, num3, num4, this);
        if (objJ != jc3Var) {
            ue6Var = ue6Var3;
            e5dVar = (e5d) objJ;
            n5gVar = qzaVar.L;
            while (true) {
                value = n5gVar.getValue();
                ne6Var = ne6Var2;
                if (n5gVar.i(value, pxa.a((pxa) value, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, true, ne6Var, false, ue6Var, e5dVar, null, false, null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -817, 33554431))) {
                    return woi.a;
                }
                ne6Var2 = ne6Var;
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Code duplicated, block: B:27:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
    private final Object z(Object obj) {
        Object value;
        ml5 ml5Var;
        dcd dcdVar;
        Object objL;
        Object objG;
        y0g y0gVar;
        dcd dcdVar2;
        Object objE;
        Object obj2;
        Object objG2;
        Throwable thA;
        String message;
        Throwable thA2;
        String message2;
        String str;
        Object value2;
        jl5 jl5Var;
        Object obj3;
        List list;
        List list2;
        mx6 mx6VarH0;
        Object obj4;
        List list3;
        ml5 ml5Var2 = (ml5) this.A;
        wv0 wv0Var = ml5Var2.b;
        Map map = ml5Var2.c;
        n5g n5gVar = ml5Var2.d;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        if (b != 0) {
            if (b == 1) {
                ml5Var = (ml5) this.z;
                d26.N(obj);
                objL = ((dcd) obj).q;
            } else {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ml5Var2 = (ml5) this.y;
                obj2 = this.z;
                d26.N(obj);
                objE = ((dcd) obj).q;
            }
            dcdVar2 = new dcd(objE);
            objG = obj2;
            ml5Var2.getClass();
            objG2 = ml5.g(dcdVar2);
            thA = dcd.a(objG);
            if (thA != null) {
                message = thA.getMessage();
            } else {
                message = null;
            }
            thA2 = dcd.a(objG2);
            if (thA2 != null) {
                message2 = thA2.getMessage();
            } else {
                message2 = null;
            }
            if (message != null) {
                if (message2 != null) {
                    message = "Failed to load requests";
                }
                str = message;
            } else if (message2 == null) {
                str = null;
            } else {
                str = message2;
            }
            do {
                value2 = n5gVar.getValue();
                jl5Var = (jl5) value2;
                if (objG instanceof acd) {
                    obj3 = null;
                } else {
                    obj3 = objG;
                }
                list = (List) obj3;
                list2 = mp4.q;
                if (list == null) {
                    list = list2;
                }
                mx6VarH0 = ayc.h0(list);
                if (objG2 instanceof acd) {
                    obj4 = null;
                } else {
                    obj4 = objG2;
                }
                list3 = (List) obj4;
                if (list3 != null) {
                    list2 = list3;
                }
            } while (!n5gVar.i(value2, jl5.a(jl5Var, false, mx6VarH0, ayc.h0(list2), null, null, str, 24)));
            return woi.a;
        }
        d26.N(obj);
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, jl5.a((jl5) value, true, null, null, null, null, null, 30)));
        y0g y0gVar2 = (y0g) map.get(wv0Var);
        if (y0gVar2 == null) {
            ml5Var = ml5Var2;
            dcdVar = null;
            ml5Var.getClass();
            objG = ml5.g(dcdVar);
            y0gVar = (y0g) map.get(wv0Var);
            if (y0gVar != null) {
                this.z = objG;
                this.y = ml5Var2;
                this.x = (byte) 2;
                objE = y0gVar.e(this);
                if (objE != jc3Var) {
                    obj2 = objG;
                    dcdVar2 = new dcd(objE);
                    objG = obj2;
                }
            } else {
                dcdVar2 = null;
            }
            ml5Var2.getClass();
            objG2 = ml5.g(dcdVar2);
            thA = dcd.a(objG);
            if (thA != null) {
                message = thA.getMessage();
            } else {
                message = null;
            }
            thA2 = dcd.a(objG2);
            if (thA2 != null) {
                message2 = thA2.getMessage();
            } else {
                message2 = null;
            }
            if (message != null) {
                if (message2 != null) {
                    message = "Failed to load requests";
                }
                str = message;
            } else if (message2 == null) {
                str = null;
            } else {
                str = message2;
            }
            do {
                value2 = n5gVar.getValue();
                jl5Var = (jl5) value2;
                if (objG instanceof acd) {
                    obj3 = null;
                } else {
                    obj3 = objG;
                }
                list = (List) obj3;
                list2 = mp4.q;
                if (list == null) {
                    list = list2;
                }
                mx6VarH0 = ayc.h0(list);
                if (objG2 instanceof acd) {
                    obj4 = null;
                } else {
                    obj4 = objG2;
                }
                list3 = (List) obj4;
                if (list3 != null) {
                    list2 = list3;
                }
            } while (!n5gVar.i(value2, jl5.a(jl5Var, false, mx6VarH0, ayc.h0(list2), null, null, str, 24)));
            return woi.a;
        }
        this.z = ml5Var2;
        this.x = (byte) 1;
        objL = y0gVar2.l(this);
        if (objL != jc3Var) {
            ml5Var = ml5Var2;
        }
        return jc3Var;
        dcdVar = new dcd(objL);
        ml5Var.getClass();
        objG = ml5.g(dcdVar);
        y0gVar = (y0g) map.get(wv0Var);
        if (y0gVar != null) {
            this.z = objG;
            this.y = ml5Var2;
            this.x = (byte) 2;
            objE = y0gVar.e(this);
            if (objE != jc3Var) {
                obj2 = objG;
                dcdVar2 = new dcd(objE);
                objG = obj2;
            }
            return jc3Var;
        }
        dcdVar2 = null;
        ml5Var2.getClass();
        objG2 = ml5.g(dcdVar2);
        thA = dcd.a(objG);
        if (thA != null) {
            message = thA.getMessage();
        } else {
            message = null;
        }
        thA2 = dcd.a(objG2);
        if (thA2 != null) {
            message2 = thA2.getMessage();
        } else {
            message2 = null;
        }
        if (message != null) {
            if (message2 != null) {
                message = "Failed to load requests";
            }
            str = message;
        } else if (message2 == null) {
            str = null;
        } else {
            str = message2;
        }
        do {
            value2 = n5gVar.getValue();
            jl5Var = (jl5) value2;
            if (objG instanceof acd) {
                obj3 = null;
            } else {
                obj3 = objG;
            }
            list = (List) obj3;
            list2 = mp4.q;
            if (list == null) {
                list = list2;
            }
            mx6VarH0 = ayc.h0(list);
            if (objG2 instanceof acd) {
                obj4 = null;
            } else {
                obj4 = objG2;
            }
            list3 = (List) obj4;
            if (list3 != null) {
                list2 = list3;
            }
        } while (!n5gVar.i(value2, jl5.a(jl5Var, false, mx6VarH0, ayc.h0(list2), null, null, str, 24)));
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((l6) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 1:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((l6) v((ja3) obj2, (rg5) obj)).x(woiVar);
            case 8:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((l6) v((ja3) obj2, (sfi) obj)).x(woiVar);
            case 11:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((l6) v((ja3) obj2, (ui4) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((l6) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 15:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((l6) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 18:
                return ((l6) v((ja3) obj2, (List) obj)).x(woiVar);
            case 19:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((l6) v((ja3) obj2, (pfi) obj)).x(woiVar);
            case 21:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((l6) v((ja3) obj2, (wfk) obj)).x(woiVar);
            case 24:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((l6) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = 2;
        switch (this.w) {
            case 0:
                l6 l6Var = new l6((r6) this.A, ja3Var, (byte) 0);
                l6Var.z = obj;
                return l6Var;
            case 1:
                return new l6((w7) this.A, ja3Var, (byte) 1);
            case 2:
                return new l6(b, ja3Var, (mg0) this.z, (dw6) this.A);
            case 3:
                return new l6((byte) 3, ja3Var, this.z, this.A);
            case 4:
                return new l6(this.y, this.z, this.A, ja3Var, (byte) 4);
            case 5:
                return new l6((byte) 5, ja3Var, this.z, this.A);
            case 6:
                return new l6(this.y, this.z, this.A, ja3Var, (byte) 6);
            case 7:
                l6 l6Var2 = new l6(this.y, this.A, false, ja3Var, (byte) 7);
                l6Var2.z = obj;
                return l6Var2;
            case 8:
                return new l6(this.y, this.z, this.A, ja3Var, (byte) 8);
            case 9:
                return new l6((byte) 9, ja3Var, this.z, this.A);
            case 10:
                l6 l6Var3 = new l6(this.y, this.A, false, ja3Var, (byte) 10);
                l6Var3.z = obj;
                return l6Var3;
            case 11:
                return new l6((w44) this.A, ja3Var, (byte) 11);
            case 12:
                l6 l6Var4 = new l6((DriveBackupWorker) this.A, ja3Var, (byte) 12);
                l6Var4.z = obj;
                return l6Var4;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new l6((byte) 13, ja3Var, this.z, this.A);
            case 14:
                l6 l6Var5 = new l6((ba0) this.A, ja3Var, (byte) 14);
                l6Var5.z = obj;
                return l6Var5;
            case 15:
                return new l6((ml5) this.A, ja3Var, (byte) 15);
            case 16:
                return new l6((zs5) this.A, ja3Var, (byte) 16);
            case 17:
                l6 l6Var6 = new l6((String) this.y, this.x, (jt7) this.A, ja3Var);
                l6Var6.z = obj;
                return l6Var6;
            case 18:
                l6 l6Var7 = new l6(this.y, this.A, false, ja3Var, (byte) 18);
                l6Var7.z = obj;
                return l6Var7;
            case 19:
                return new l6((ui9) this.A, ja3Var, (byte) 19);
            case 20:
                l6 l6Var8 = new l6(b, ja3Var);
                l6Var8.z = obj;
                return l6Var8;
            case 21:
                l6 l6Var9 = new l6(this.y, this.A, false, ja3Var, (byte) 21);
                l6Var9.z = obj;
                return l6Var9;
            case 22:
                l6 l6Var10 = new l6((l0a) this.A, ja3Var, (byte) 22);
                l6Var10.z = obj;
                return l6Var10;
            case 23:
                l6 l6Var11 = new l6(this.y, this.A, false, ja3Var, (byte) 23);
                l6Var11.z = obj;
                return l6Var11;
            case 24:
                return new l6(this.y, this.z, this.A, ja3Var, (byte) 24);
            case 25:
                l6 l6Var12 = new l6(this.y, this.A, false, ja3Var, (byte) 25);
                l6Var12.z = obj;
                return l6Var12;
            case 26:
                return new l6((byte) 26, ja3Var, this.z, this.A);
            case 27:
                return new l6(this.y, this.A, false, ja3Var, (byte) 27);
            case 28:
                return new l6((byte) 28, ja3Var, this.z, this.A);
            default:
                return new l6(this.y, this.z, this.A, ja3Var, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0384  */
    /* JADX WARN: Code duplicated, block: B:168:0x0393 A[Catch: Exception -> 0x042e, TRY_LEAVE, TryCatch #1 {Exception -> 0x042e, blocks: (B:166:0x038b, B:168:0x0393, B:180:0x0428), top: B:454:0x038b }] */
    /* JADX WARN: Code duplicated, block: B:172:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:174:0x03de A[LOOP:1: B:170:0x03ce->B:174:0x03de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x040f A[LOOP:2: B:176:0x0409->B:178:0x040f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x0428 A[Catch: Exception -> 0x042e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x042e, blocks: (B:166:0x038b, B:168:0x0393, B:180:0x0428), top: B:454:0x038b }] */
    /* JADX WARN: Code duplicated, block: B:197:0x048f  */
    /* JADX WARN: Code duplicated, block: B:199:0x049d A[PHI: r2
      0x049d: PHI (r2v51 sfi) = (r2v48 sfi), (r2v48 sfi), (r2v53 sfi) binds: [B:196:0x048d, B:198:0x049b, B:191:0x0464] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:201:0x04b2 A[PHI: r2
      0x04b2: PHI (r2v54 sfi) = (r2v51 sfi), (r2v56 sfi) binds: [B:200:0x04b0, B:190:0x045c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x04bc A[PHI: r1 r2
      0x04bc: PHI (r1v72 java.lang.Object) = (r1v71 java.lang.Object), (r1v81 java.lang.Object) binds: [B:202:0x04ba, B:189:0x0451] A[DONT_GENERATE, DONT_INLINE]
      0x04bc: PHI (r2v57 sfi) = (r2v54 sfi), (r2v58 sfi) binds: [B:202:0x04ba, B:189:0x0451] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:205:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:207:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:454:0x038b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x03f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:550:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x023b, code lost:
    
        if (r3 == r11) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x04dd, code lost:
    
        if (defpackage.ayc.x(r1, "VACUUM", r5) == r11) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x05de, code lost:
    
        if (r1.b(r5) == r11) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x06ee, code lost:
    
        if (r0.a(r1, r5) != r11) goto L275;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0712, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x07a2, code lost:
    
        if (r0.a(r13, r5) == r11) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0949, code lost:
    
        if (r1 == r11) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x09a4, code lost:
    
        if (r1.g(r0, null, r5) == r11) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0a10, code lost:
    
        if (r0.b(r2, r5) == r11) goto L429;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [it6] */
    /* JADX WARN: Type inference failed for: r13v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v12, types: [t4a] */
    /* JADX WARN: Type inference failed for: r1v151 */
    /* JADX WARN: Type inference failed for: r1v152 */
    /* JADX WARN: Type inference failed for: r1v9, types: [t4a] */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6(int i, ja3 ja3Var) {
        super(i, ja3Var);
        this.w = (byte) 20;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6(Object obj, Object obj2, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.A = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }
}
