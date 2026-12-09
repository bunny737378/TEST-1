package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wfb extends fu5 implements gt5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wfb(bze bzeVar, byte b) {
        super(1, bzeVar, bze.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/show/ShowDetailAction;)V", 0);
        this.z = b;
        switch (b) {
            case 6:
                super(1, bzeVar, bze.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/show/ShowDetailAction;)V", 0);
                break;
            case 7:
                super(1, bzeVar, bze.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/show/ShowDetailAction;)V", 0);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String str;
        Object value;
        Object value2;
        Object value3;
        byte b = this.z;
        final byte b2 = 0;
        final byte b3 = 2;
        boolean z = true;
        char c = 1;
        final byte b4 = 3;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                gfb gfbVar = (gfb) obj;
                gfbVar.getClass();
                ((igb) obj2).h(gfbVar);
                return woiVar;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                vgb vgbVar = (vgb) obj2;
                vgbVar.getClass();
                n5g n5gVar = vgbVar.k;
                teb tebVar = ((rgb) n5gVar.getValue()).a;
                if (tebVar != null && (str = ((rgb) n5gVar.getValue()).f) != null) {
                    i53.A(e9e.r(vgbVar), null, null, new lg0(vgbVar, str2, str, tebVar, null, (byte) 12), 3);
                }
                return woiVar;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                hx4 hx4Var = (hx4) obj2;
                hx4Var.getClass();
                String str3 = hx4Var.l;
                String str4 = hx4Var.o;
                if (str4 == null) {
                    str4 = hx4Var.b;
                }
                return new ypa(false, str3, null, str4, hx4Var.n, Integer.valueOf(hx4Var.c), Integer.valueOf(iIntValue));
            case 3:
                Map map = (Map) obj;
                map.getClass();
                ((yec) obj2).e(map);
                return woiVar;
            case 4:
                Map map2 = (Map) obj;
                map2.getClass();
                ((yec) obj2).f(map2);
                return woiVar;
            case 5:
                lwe lweVar = (lwe) obj;
                lweVar.getClass();
                ((bze) obj2).V(lweVar);
                return woiVar;
            case 6:
                lwe lweVar2 = (lwe) obj;
                lweVar2.getClass();
                ((bze) obj2).V(lweVar2);
                return woiVar;
            case 7:
                lwe lweVar3 = (lwe) obj;
                lweVar3.getClass();
                ((bze) obj2).V(lweVar3);
                return woiVar;
            case 8:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n5g n5gVar2 = ((u6d) obj2).c;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, s6d.a((s6d) value, zBooleanValue, null, null, null, null, 30)));
                return woiVar;
            case 9:
                v9g v9gVar = (v9g) obj;
                v9gVar.getClass();
                jld jldVar = (jld) obj2;
                jldVar.getClass();
                i53.A(e9e.r(jldVar), null, null, new lb1((Object) v9gVar, (Object) jldVar, !((ald) jldVar.f.getValue()).o.contains(v9gVar), (ja3) null, (byte) 10), 3);
                return woiVar;
            case 10:
                final String str5 = (String) obj;
                str5.getClass();
                final xld xldVar = (xld) obj2;
                xldVar.getClass();
                xldVar.i(new gt5() { // from class: sld
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        byte b5 = b2;
                        String str6 = str5;
                        xld xldVar2 = xldVar;
                        switch (b5) {
                            case 0:
                                omd omdVar = (omd) obj3;
                                omdVar.getClass();
                                List list = omdVar.d;
                                xldVar2.getClass();
                                return omd.a(omdVar, null, null, null, xld.h(list, str6), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048567);
                            case 1:
                                omd omdVar2 = (omd) obj3;
                                omdVar2.getClass();
                                List list2 = omdVar2.r;
                                xldVar2.getClass();
                                return omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list2, str6), null, null, 917503);
                            case 2:
                                omd omdVar3 = (omd) obj3;
                                omdVar3.getClass();
                                List list3 = omdVar3.o;
                                xldVar2.getClass();
                                return omd.a(omdVar3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list3, str6), null, null, null, null, null, 1032191);
                            case 3:
                                omd omdVar4 = (omd) obj3;
                                omdVar4.getClass();
                                List list4 = omdVar4.q;
                                xldVar2.getClass();
                                return omd.a(omdVar4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list4, str6), null, null, null, 983039);
                            default:
                                omd omdVar5 = (omd) obj3;
                                omdVar5.getClass();
                                List list5 = omdVar5.s;
                                xldVar2.getClass();
                                return omd.a(omdVar5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list5, str6), null, 786431);
                        }
                    }
                });
                return woiVar;
            case 11:
                final String str6 = (String) obj;
                str6.getClass();
                final xld xldVar2 = (xld) obj2;
                xldVar2.getClass();
                xldVar2.i(new gt5() { // from class: sld
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        byte b5 = b3;
                        String str7 = str6;
                        xld xldVar3 = xldVar2;
                        switch (b5) {
                            case 0:
                                omd omdVar = (omd) obj3;
                                omdVar.getClass();
                                List list = omdVar.d;
                                xldVar3.getClass();
                                return omd.a(omdVar, null, null, null, xld.h(list, str7), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048567);
                            case 1:
                                omd omdVar2 = (omd) obj3;
                                omdVar2.getClass();
                                List list2 = omdVar2.r;
                                xldVar3.getClass();
                                return omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list2, str7), null, null, 917503);
                            case 2:
                                omd omdVar3 = (omd) obj3;
                                omdVar3.getClass();
                                List list3 = omdVar3.o;
                                xldVar3.getClass();
                                return omd.a(omdVar3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list3, str7), null, null, null, null, null, 1032191);
                            case 3:
                                omd omdVar4 = (omd) obj3;
                                omdVar4.getClass();
                                List list4 = omdVar4.q;
                                xldVar3.getClass();
                                return omd.a(omdVar4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list4, str7), null, null, null, 983039);
                            default:
                                omd omdVar5 = (omd) obj3;
                                omdVar5.getClass();
                                List list5 = omdVar5.s;
                                xldVar3.getClass();
                                return omd.a(omdVar5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list5, str7), null, 786431);
                        }
                    }
                });
                return woiVar;
            case 12:
                final String str7 = (String) obj;
                str7.getClass();
                final xld xldVar3 = (xld) obj2;
                xldVar3.getClass();
                final byte b5 = 4;
                xldVar3.i(new gt5() { // from class: sld
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        byte b6 = b5;
                        String str8 = str7;
                        xld xldVar4 = xldVar3;
                        switch (b6) {
                            case 0:
                                omd omdVar = (omd) obj3;
                                omdVar.getClass();
                                List list = omdVar.d;
                                xldVar4.getClass();
                                return omd.a(omdVar, null, null, null, xld.h(list, str8), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048567);
                            case 1:
                                omd omdVar2 = (omd) obj3;
                                omdVar2.getClass();
                                List list2 = omdVar2.r;
                                xldVar4.getClass();
                                return omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list2, str8), null, null, 917503);
                            case 2:
                                omd omdVar3 = (omd) obj3;
                                omdVar3.getClass();
                                List list3 = omdVar3.o;
                                xldVar4.getClass();
                                return omd.a(omdVar3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list3, str8), null, null, null, null, null, 1032191);
                            case 3:
                                omd omdVar4 = (omd) obj3;
                                omdVar4.getClass();
                                List list4 = omdVar4.q;
                                xldVar4.getClass();
                                return omd.a(omdVar4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list4, str8), null, null, null, 983039);
                            default:
                                omd omdVar5 = (omd) obj3;
                                omdVar5.getClass();
                                List list5 = omdVar5.s;
                                xldVar4.getClass();
                                return omd.a(omdVar5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list5, str8), null, 786431);
                        }
                    }
                });
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                final String str8 = (String) obj;
                str8.getClass();
                final xld xldVar4 = (xld) obj2;
                xldVar4.getClass();
                final char c2 = c == true ? 1 : 0;
                xldVar4.i(new gt5() { // from class: sld
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        byte b6 = c2;
                        String str9 = str8;
                        xld xldVar5 = xldVar4;
                        switch (b6) {
                            case 0:
                                omd omdVar = (omd) obj3;
                                omdVar.getClass();
                                List list = omdVar.d;
                                xldVar5.getClass();
                                return omd.a(omdVar, null, null, null, xld.h(list, str9), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048567);
                            case 1:
                                omd omdVar2 = (omd) obj3;
                                omdVar2.getClass();
                                List list2 = omdVar2.r;
                                xldVar5.getClass();
                                return omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list2, str9), null, null, 917503);
                            case 2:
                                omd omdVar3 = (omd) obj3;
                                omdVar3.getClass();
                                List list3 = omdVar3.o;
                                xldVar5.getClass();
                                return omd.a(omdVar3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list3, str9), null, null, null, null, null, 1032191);
                            case 3:
                                omd omdVar4 = (omd) obj3;
                                omdVar4.getClass();
                                List list4 = omdVar4.q;
                                xldVar5.getClass();
                                return omd.a(omdVar4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list4, str9), null, null, null, 983039);
                            default:
                                omd omdVar5 = (omd) obj3;
                                omdVar5.getClass();
                                List list5 = omdVar5.s;
                                xldVar5.getClass();
                                return omd.a(omdVar5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list5, str9), null, 786431);
                        }
                    }
                });
                return woiVar;
            case 14:
                final String str9 = (String) obj;
                str9.getClass();
                final xld xldVar5 = (xld) obj2;
                xldVar5.getClass();
                xldVar5.i(new gt5() { // from class: sld
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        byte b6 = b4;
                        String str10 = str9;
                        xld xldVar6 = xldVar5;
                        switch (b6) {
                            case 0:
                                omd omdVar = (omd) obj3;
                                omdVar.getClass();
                                List list = omdVar.d;
                                xldVar6.getClass();
                                return omd.a(omdVar, null, null, null, xld.h(list, str10), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048567);
                            case 1:
                                omd omdVar2 = (omd) obj3;
                                omdVar2.getClass();
                                List list2 = omdVar2.r;
                                xldVar6.getClass();
                                return omd.a(omdVar2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list2, str10), null, null, 917503);
                            case 2:
                                omd omdVar3 = (omd) obj3;
                                omdVar3.getClass();
                                List list3 = omdVar3.o;
                                xldVar6.getClass();
                                return omd.a(omdVar3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list3, str10), null, null, null, null, null, 1032191);
                            case 3:
                                omd omdVar4 = (omd) obj3;
                                omdVar4.getClass();
                                List list4 = omdVar4.q;
                                xldVar6.getClass();
                                return omd.a(omdVar4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list4, str10), null, null, null, 983039);
                            default:
                                omd omdVar5 = (omd) obj3;
                                omdVar5.getClass();
                                List list5 = omdVar5.s;
                                xldVar6.getClass();
                                return omd.a(omdVar5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(list5, str10), null, 786431);
                        }
                    }
                });
                return woiVar;
            case 15:
                ym4 ym4Var = (ym4) obj;
                ym4Var.getClass();
                xld xldVar6 = (xld) obj2;
                xldVar6.getClass();
                n5g n5gVar3 = xldVar6.f;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, rld.a((rld) value2, null, null, null, null, false, false, ym4Var, 255)));
                return woiVar;
            case 16:
                String str10 = (String) obj;
                str10.getClass();
                xld xldVar7 = (xld) obj2;
                xldVar7.getClass();
                n5g n5gVar4 = xldVar7.f;
                do {
                    value3 = n5gVar4.getValue();
                } while (!n5gVar4.i(value3, rld.a((rld) value3, str10, null, null, null, false, false, null, 509)));
                return woiVar;
            case 17:
                nmd nmdVar = (nmd) obj;
                nmdVar.getClass();
                xld xldVar8 = (xld) obj2;
                xldVar8.getClass();
                if ((nmdVar == nmd.u || nmdVar == nmd.v) && nmdVar != ((rld) xldVar8.f.getValue()).c.a) {
                    i53.A(e9e.r(xldVar8), null, null, new lbc((byte) 18, ja3Var, (Object) xldVar8, (Object) nmdVar), 3);
                }
                return woiVar;
            case 18:
                ywd ywdVar = (ywd) obj;
                ywdVar.getClass();
                ((wzd) obj2).z(ywdVar);
                return woiVar;
            case 19:
                Integer num = (Integer) obj;
                tyd tydVar = (tyd) obj2;
                tydVar.getClass();
                String str11 = tydVar.j0;
                Integer num2 = tydVar.k0;
                String str12 = tydVar.k;
                if (str12 == null) {
                    str12 = tydVar.j;
                }
                return new ypa(false, str11, num == null ? num2 : null, str12, tydVar.l, Integer.valueOf(tydVar.c), num);
            case 20:
                String str13 = (String) obj;
                str13.getClass();
                ((a4e) obj2).getClass();
                return Boolean.valueOf(edg.E0(str13, "WETRAKR_UNPARK_EPOCH:", false));
            case 21:
                pfe pfeVar = (pfe) obj;
                pfeVar.getClass();
                ((kie) obj2).h(pfeVar);
                return woiVar;
            case 22:
                qk qkVar = (qk) obj;
                qkVar.getClass();
                ((gl) obj2).e(qkVar);
                return woiVar;
            case 23:
                kz1 kz1Var = (kz1) obj;
                kz1Var.getClass();
                tme tmeVar = (tme) obj2;
                tmeVar.getClass();
                n5g n5gVar5 = tmeVar.i;
                if (kz1Var != ((ome) n5gVar5.getValue()).I) {
                    while (true) {
                        Object value4 = n5gVar5.getValue();
                        kz1 kz1Var2 = kz1Var;
                        if (n5gVar5.i(value4, ome.b((ome) value4, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, kz1Var2, false, false, null, null, null, null, null, null, false, null, false, -1, 16379))) {
                            p4g p4gVar = tmeVar.t;
                            if (p4gVar != null) {
                                p4gVar.l(null);
                            }
                            tmeVar.t = i53.A(e9e.r(tmeVar), null, null, new sbe(tmeVar, ja3Var, (byte) 5), 3);
                        } else {
                            kz1Var = kz1Var2;
                        }
                    }
                }
                return woiVar;
            case 24:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                tme tmeVar2 = (tme) obj2;
                tmeVar2.getClass();
                tmeVar2.l(null, new q21((byte) 16, zBooleanValue2));
                return woiVar;
            case 25:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                tme tmeVar3 = (tme) obj2;
                tmeVar3.getClass();
                tmeVar3.l(null, new q21((byte) 12, zBooleanValue3));
                return woiVar;
            case 26:
                i4 i4Var = (i4) obj;
                i4Var.getClass();
                tme tmeVar4 = (tme) obj2;
                tmeVar4.getClass();
                if (ume.a.contains(i4Var)) {
                    tmeVar4.l(null, new njc(i4Var, (byte) 21));
                    i53.A(e9e.r(tmeVar4), null, null, new sbe((byte) 9, ja3Var, (Object) tmeVar4, (Object) i4Var), 3);
                }
                return woiVar;
            case 27:
                f5h f5hVar = (f5h) obj;
                f5hVar.getClass();
                tme tmeVar5 = (tme) obj2;
                tmeVar5.getClass();
                ome omeVar = (ome) tmeVar5.i.getValue();
                int iOrdinal = f5hVar.ordinal();
                if (iOrdinal == 0) {
                    z = omeVar.l;
                } else if (iOrdinal == 1) {
                    z = omeVar.m;
                } else if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                if (z) {
                    tmeVar5.l(new mje(null, null, null, f5hVar.name(), null, null, null, null, 247), new njc(f5hVar, (byte) 22));
                }
                return woiVar;
            case 28:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                tme tmeVar6 = (tme) obj2;
                tmeVar6.getClass();
                tmeVar6.l(null, new q21((byte) 17, zBooleanValue4));
                return woiVar;
            default:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue5 = bool.booleanValue();
                tme tmeVar7 = (tme) obj2;
                tmeVar7.getClass();
                tmeVar7.l(new mje(null, null, null, null, bool, null, null, null, 239), new q21((byte) 15, zBooleanValue5));
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wfb() {
        super(1, j4e.e, a4e.class, "isUnparkEpoch", "isUnparkEpoch(Ljava/lang/String;)Z", 0);
        this.z = (byte) 20;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wfb(hx4 hx4Var) {
        super(1, hx4Var, wpa.class, "openInTarget", "openInTarget(Lcom/cinopsys/movieshows/ui/screens/progress/EpisodeSheetState;I)Lcom/cinopsys/movieshows/ui/components/OpenInTarget;", 1);
        this.z = (byte) 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wfb(yec yecVar, byte b) {
        super(1, yecVar, yec.class, "applyMovieCacheUpdates", "applyMovieCacheUpdates(Ljava/util/Map;)V", 0);
        this.z = b;
        switch (b) {
            case 4:
                super(1, yecVar, yec.class, "applyShowCacheUpdates", "applyShowCacheUpdates(Ljava/util/Map;)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wfb(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }
}
