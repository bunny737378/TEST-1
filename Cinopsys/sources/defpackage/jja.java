package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jja implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ jja(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x037c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0381  */
    /* JADX WARN: Code duplicated, block: B:91:0x035c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0367  */
    /* JADX WARN: Code duplicated, block: B:97:0x0372  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [int] */
    /* JADX WARN: Type inference failed for: r11v27 */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean z;
        za7 za7Var;
        float f;
        ?? IntValue;
        boolean z2;
        float f2;
        Map map;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                k2a.j((sja) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                ((yua) obj4).b((cz2) obj3, (uu5) obj, nal.K(7));
                return woiVar;
            case 2:
                eu0 eu0Var = (eu0) obj4;
                pxa pxaVar = (pxa) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h6e.Q(eu0Var, pxaVar.z0, null, uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 3:
                pxa pxaVar2 = (pxa) obj4;
                et5 et5Var = (et5) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ryb.a(pxaVar2.w0, et5Var, null, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 4:
                l1d l1dVar = (l1d) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                l1dVar.q += ((dl7) obj3).b.a(fFloatValue - l1dVar.q);
                return woiVar;
            case 5:
                qhb qhbVar = (qhb) obj4;
                qhb qhbVar2 = (qhb) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    if (qhbVar == qhbVar2) {
                        uu5Var3.i0(1285057727);
                        rs6.a(ul8.A(), null, null, 0L, uu5Var3, 48, 12);
                        z = false;
                    } else {
                        z = false;
                        uu5Var3.i0(1182133847);
                    }
                    uu5Var3.r(z);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 6:
                ((Integer) obj2).getClass();
                vbb.Y((uv4) obj4, (l8a) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 7:
                ((Integer) obj2).getClass();
                n7b.q((rke) obj4, (fz1) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 8:
                ((Integer) obj2).getClass();
                lyb.j((w35) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 9:
                ((Integer) obj2).getClass();
                ryb.b((pyb) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 10:
                ((Integer) obj2).getClass();
                fcb.l((sr9) obj4, (nbg) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 11:
                lcc lccVar = (lcc) obj4;
                et5 et5Var2 = (et5) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    aab.p(ncc.c(lccVar), et5Var2, null, uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 12:
                i1f i1fVar = (i1f) obj4;
                s4c s4cVar = (s4c) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    int iOrdinal = i1fVar.ordinal();
                    if (iOrdinal == 0) {
                        uu5Var5.i0(11425741);
                        p7b.z(s4cVar, null, uu5Var5, 0);
                        uu5Var5.r(false);
                    } else if (iOrdinal == 1) {
                        uu5Var5.i0(11428878);
                        p7b.A(s4cVar, null, uu5Var5, 0);
                        uu5Var5.r(false);
                    } else if (iOrdinal == 2) {
                        uu5Var5.i0(11431980);
                        p7b.y(s4cVar, null, uu5Var5, 0);
                        uu5Var5.r(false);
                    } else if (iOrdinal == 3) {
                        uu5Var5.i0(11435052);
                        p7b.y(s4cVar, null, uu5Var5, 0);
                        uu5Var5.r(false);
                    } else {
                        if (iOrdinal != 4) {
                            throw q8k.g(11423835, uu5Var5, false);
                        }
                        uu5Var5.i0(11438092);
                        p7b.y(s4cVar, null, uu5Var5, 0);
                        uu5Var5.r(false);
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                a1a a1aVar = (a1a) obj4;
                s4c s4cVar2 = (s4c) obj3;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    int iOrdinal2 = a1aVar.ordinal();
                    if (iOrdinal2 == 0) {
                        uu5Var6.i0(-1701554974);
                        p7b.j(s4cVar2, null, uu5Var6, 0);
                        uu5Var6.r(false);
                    } else if (iOrdinal2 == 1) {
                        uu5Var6.i0(-1701558144);
                        p7b.i(s4cVar2, null, uu5Var6, 0);
                        uu5Var6.r(false);
                    } else if (iOrdinal2 == 2) {
                        uu5Var6.i0(-1701551776);
                        p7b.i(s4cVar2, null, uu5Var6, 0);
                        uu5Var6.r(false);
                    } else {
                        if (iOrdinal2 != 3) {
                            throw q8k.g(-1701560139, uu5Var6, false);
                        }
                        uu5Var6.i0(-1701548672);
                        p7b.i(s4cVar2, null, uu5Var6, 0);
                        uu5Var6.r(false);
                    }
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 14:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                p7i p7iVar = (p7i) obj4;
                iyc iycVar = (iyc) obj3;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                List list = hyc.b;
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 12.0f);
                    bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var7, 0);
                    boolean z3 = false;
                    boolean z4 = true;
                    int iHashCode = Long.hashCode(uu5Var7.U);
                    scb scbVarM = uu5Var7.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var7, sr9VarG0);
                    u03.d.getClass();
                    uu5Var7.m0();
                    boolean z5 = uu5Var7.T;
                    za7 za7Var2 = ci7.l0;
                    if (z5) {
                        uu5Var7.l(za7Var2);
                    } else {
                        uu5Var7.w0();
                    }
                    tl8.P(e00Var4, uu5Var7, bo2VarA);
                    tl8.P(e00Var3, uu5Var7, scbVarM);
                    tb2.x(iHashCode, uu5Var7, e00Var2, uu5Var7);
                    tl8.P(e00Var, uu5Var7, sr9VarF0);
                    String strD0 = ual.d0(R.string.reactions_title, uu5Var7);
                    zk4 zk4Var = sl8.a;
                    t5h t5hVar = ((pl8) uu5Var7.k(zk4Var)).b.o;
                    po5 po5Var = po5.A;
                    long j = ((pl8) uu5Var7.k(zk4Var)).a.s;
                    za7 za7Var3 = za7Var2;
                    pr9 pr9Var2 = pr9Var;
                    float f3 = 1.0f;
                    r4h.b(strD0, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var7, 1572864, 0, 131002);
                    uu5Var7.i0(-1013520377);
                    for (List list2 : bn1.O(list, hyc.c)) {
                        sr9 sr9VarF = ttf.f(pr9Var2, f3);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var7, 48);
                        pr9 pr9Var3 = pr9Var2;
                        int iHashCode2 = Long.hashCode(uu5Var7.U);
                        scb scbVarM2 = uu5Var7.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var7, sr9VarF);
                        u03.d.getClass();
                        uu5Var7.m0();
                        if (uu5Var7.T) {
                            za7Var = za7Var3;
                            uu5Var7.l(za7Var);
                        } else {
                            za7Var = za7Var3;
                            uu5Var7.w0();
                        }
                        tl8.P(e00Var4, uu5Var7, xhdVarA);
                        tl8.P(e00Var3, uu5Var7, scbVarM2);
                        tb2.x(iHashCode2, uu5Var7, e00Var2, uu5Var7);
                        Iterator itP = b3.p(uu5Var7, sr9VarF1, e00Var, 489346017, list2);
                        while (itP.hasNext()) {
                            iyc iycVar2 = (iyc) itP.next();
                            if (p7iVar == null || (map = p7iVar.c) == null) {
                                f = Float.MAX_VALUE;
                            } else {
                                f = Float.MAX_VALUE;
                                Integer num = (Integer) map.get(iycVar2.q);
                                if (num != null) {
                                    IntValue = num.intValue();
                                }
                                if (iycVar2 == iycVar) {
                                    z2 = z4;
                                } else {
                                    z2 = z3;
                                }
                                p7i p7iVar2 = p7iVar;
                                e00 e00Var5 = e00Var;
                                e00 e00Var6 = e00Var2;
                                if (1.0f <= 0.0d) {
                                    h17.a("invalid weight; must be greater than zero");
                                }
                                za7 za7Var4 = za7Var;
                                if (1.0f > f) {
                                    f2 = f;
                                } else {
                                    f2 = 1.0f;
                                }
                                hyc.a(iycVar2, IntValue, z2, new xj7(f2, z4), uu5Var7, 0);
                                list2 = list2;
                                p7iVar = p7iVar2;
                                e00Var = e00Var5;
                                e00Var2 = e00Var6;
                                za7Var = za7Var4;
                                z4 = true;
                            }
                            IntValue = z3;
                            if (iycVar2 == iycVar) {
                                z2 = z4;
                            } else {
                                z2 = z3;
                            }
                            p7i p7iVar3 = p7iVar;
                            e00 e00Var7 = e00Var;
                            e00 e00Var8 = e00Var2;
                            if (1.0f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            za7 za7Var5 = za7Var;
                            if (1.0f > f) {
                                f2 = f;
                            } else {
                                f2 = 1.0f;
                            }
                            hyc.a(iycVar2, IntValue, z2, new xj7(f2, z4), uu5Var7, 0);
                            list2 = list2;
                            p7iVar = p7iVar3;
                            e00Var = e00Var7;
                            e00Var2 = e00Var8;
                            za7Var = za7Var5;
                            z4 = true;
                        }
                        p7i p7iVar4 = p7iVar;
                        e00 e00Var9 = e00Var;
                        e00 e00Var10 = e00Var2;
                        za7Var3 = za7Var;
                        uu5Var7.r(z3);
                        uu5Var7.i0(489361028);
                        int size = list.size() - list2.size();
                        for (int i = 0; i < size; i++) {
                            if (1.0f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            ayc.k(uu5Var7, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                        }
                        f3 = 1.0f;
                        uu5Var7.r(false);
                        uu5Var7.r(true);
                        z3 = false;
                        z4 = true;
                        pr9Var2 = pr9Var3;
                        p7iVar = p7iVar4;
                        e00Var = e00Var9;
                        e00Var2 = e00Var10;
                    }
                    uu5Var7.r(z3);
                    uu5Var7.r(z4);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 15:
                ((Integer) obj2).getClass();
                vbb.l((mui) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 16:
                ((Integer) obj2).getClass();
                q7b.p((et5) obj4, (n6d) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 17:
                ((Integer) obj2).getClass();
                aab.H((et5) obj4, (u6d) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 18:
                ((Integer) obj2).getClass();
                dbb.m((et5) obj4, (i7d) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 19:
                ((Integer) obj2).getClass();
                vbb.F((et5) obj4, (b8d) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 20:
                ((Integer) obj2).getClass();
                fcb.r((et5) obj4, (e8d) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 21:
                ((Integer) obj2).getClass();
                hfd.a((gfd) obj4, (cz2) obj3, (uu5) obj, nal.K(385));
                return woiVar;
            case 22:
                xld xldVar = (xld) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    String strD1 = ual.d0(R.string.edit_saved_filter, uu5Var8);
                    String strD2 = ual.d0(R.string.saved_filter_editor_subtitle, uu5Var8);
                    ym4 ym4Var = ((rld) e4aVar.getValue()).g ? null : ((rld) e4aVar.getValue()).i;
                    boolean zI = uu5Var8.i(xldVar);
                    Object objT = uu5Var8.T();
                    if (zI || objT == a13.a) {
                        wfb wfbVar = new wfb(1, xldVar, xld.class, "setMode", "setMode(Lcom/cinopsys/movieshows/ui/components/editor/EditorMode;)V", 0, (byte) 15);
                        uu5Var8.t0(wfbVar);
                        objT = wfbVar;
                    }
                    in4.g(strD1, strD2, ym4Var, (gt5) ((fu5) objT), null, uu5Var8, 0);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 23:
                ((Integer) obj2).getClass();
                aab.m((rld) obj4, (xld) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 24:
                cz2 cz2Var = (cz2) obj4;
                tnd tndVar = (tnd) obj3;
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    cz2Var.g(tndVar, uu5Var9, 6);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 25:
                ((Integer) obj2).getClass();
                ipd.b((mx6) obj4, (sr9) obj3, (uu5) obj, nal.K(49));
                return woiVar;
            case 26:
                ((Integer) obj2).getClass();
                q7b.v((jpd) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 27:
                l1d l1dVar2 = (l1d) obj4;
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                float f4 = l1dVar2.q;
                l1dVar2.q = ((hqd) obj3).a(fFloatValue2 - f4) + f4;
                return woiVar;
            case 28:
                ((Integer) obj2).getClass();
                ((ztd) obj4).v((lsd) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                fge fgeVar = (fge) obj4;
                et5 et5Var3 = (et5) obj3;
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    a7e.e0(ual.d0(fgeVar.u, uu5Var10), et5Var3, uu5Var10, 0);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ jja(Object obj, Object obj2, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
