package defpackage;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class igb extends pzi {
    public final wv0 b;
    public final Map c;
    public final kfa d;
    public final k65 e;
    public final zsg f;
    public final yia g;
    public final gw0 h;
    public final jbb i;
    public final ef8 j = new ef8("PersonDetailViewModel");
    public String k;
    public final Integer l;
    public final n5g m;
    public final oyc n;
    public p4g o;
    public p4g p;
    public p4g q;

    public igb(wv0 wv0Var, jfb jfbVar, Map map, ff9 ff9Var, kfa kfaVar, k65 k65Var, zsg zsgVar, yia yiaVar, gw0 gw0Var, jbb jbbVar) {
        this.b = wv0Var;
        this.c = map;
        this.d = kfaVar;
        this.e = k65Var;
        this.f = zsgVar;
        this.g = yiaVar;
        this.h = gw0Var;
        this.i = jbbVar;
        this.k = jfbVar.a;
        Integer num = jfbVar.b;
        this.l = num;
        deb debVar = deb.v;
        n5g n5gVarA = o5g.a(new bgb(true, null, null, dvf.t, true, fc5.q, null, debVar, debVar, false, null, false, false, false, false, false, false, false, wv0.u));
        this.m = n5gVarA;
        this.n = rn3.s(n5gVarA);
        wv0 wv0Var2 = ff9Var.a;
        ja3 ja3Var = null;
        byte b = 0;
        byte b2 = 1;
        byte b3 = 3;
        ual.Q(new kh5(new c83(di5.b(new ba0(wv0Var2, (byte) 7), new je9(ja3Var, ff9Var, b)), di5.b(new ba0(wv0Var2, (byte) 7), new je9(ja3Var, ff9Var, b2)), new b9((int) b3, ja3Var, (byte) 4), (byte) 1), new dgb(this, ja3Var, b2), (byte) 2), e9e.r(this));
        ual.Q(new kh5(new ba0(wv0Var, (byte) 7), new dgb(this, ja3Var, b), (byte) 2), e9e.r(this));
        if (this.k != null || num == null) {
            g();
        } else {
            i53.A(e9e.r(this), null, null, new fgb(this, ja3Var, b3), 3);
        }
    }

    public final w73 e() {
        Map map = this.c;
        wv0 wv0Var = this.b;
        w73 w73Var = (w73) map.get(wv0Var);
        if (w73Var != null) {
            return w73Var;
        }
        qp3.i("No ContentSource for backend ", wv0Var);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object f(la3 la3Var) {
        egb egbVar;
        Object value;
        Object value2;
        bgb bgbVar;
        v2 v2Var;
        if (la3Var instanceof egb) {
            egbVar = (egb) la3Var;
            int i = egbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                egbVar.x = i - Integer.MIN_VALUE;
            } else {
                egbVar = new egb(this, la3Var);
            }
        } else {
            egbVar = new egb(this, la3Var);
        }
        Object objI = egbVar.v;
        int i2 = egbVar.x;
        n5g n5gVar = this.m;
        try {
            if (i2 == 0) {
                d26.N(objI);
                String str = this.k;
                if (str != null) {
                    w73 w73VarE = e();
                    egbVar.x = 1;
                    objI = w73VarE.I(str, egbVar);
                    jc3 jc3Var = jc3.q;
                    if (objI == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objI);
            kgb kgbVar = (kgb) objI;
            do {
                value2 = n5gVar.getValue();
                bgbVar = (bgb) value2;
                if (kgbVar == null || (v2Var = kgbVar.a) == null) {
                    v2Var = dvf.t;
                }
            } while (!n5gVar.i(value2, bgb.a(bgbVar, false, null, null, v2Var, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 524263)));
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, bgb.a((bgb) value, false, null, null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 524271)));
        }
        return woi.a;
    }

    public final void g() {
        n5g n5gVar;
        Object value;
        String str = this.k;
        if (str != null) {
            i53.A(e9e.r(this), null, null, new ii((byte) 20, null, this, str), 3);
            return;
        }
        do {
            n5gVar = this.m;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, bgb.a((bgb) value, false, new xd9("Could not load person"), null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 524284)));
    }

    public final void h(gfb gfbVar) {
        Object value;
        Object value2;
        Integer numC;
        String strValueOf;
        Integer numC2;
        String strValueOf2;
        Integer numC3;
        String strValueOf3;
        Object value3;
        Object value4;
        Integer numO;
        Object value5;
        bgb bgbVar;
        Object value6;
        Object value7;
        if (gfbVar.equals(zeb.a)) {
            g();
            return;
        }
        boolean z = gfbVar instanceof bfb;
        n5g n5gVar = this.m;
        if (z) {
            do {
                value7 = n5gVar.getValue();
            } while (!n5gVar.i(value7, bgb.a((bgb) value7, false, null, null, null, ((bfb) gfbVar).a, null, null, null, false, null, false, false, false, false, false, false, false, null, 524255)));
            return;
        }
        if (gfbVar instanceof cfb) {
            do {
                value6 = n5gVar.getValue();
            } while (!n5gVar.i(value6, bgb.a((bgb) value6, false, null, null, null, null, ((cfb) gfbVar).a, null, null, false, null, false, false, false, false, false, false, false, null, 524223)));
            return;
        }
        if (gfbVar.equals(dfb.a)) {
            do {
                value5 = n5gVar.getValue();
                bgbVar = (bgb) value5;
            } while (!n5gVar.i(value5, bgb.a(bgbVar, false, null, null, null, null, null, null, null, !bgbVar.j, null, false, false, false, false, false, false, false, null, 523775)));
            return;
        }
        byte b = 3;
        ja3 ja3Var = null;
        if (gfbVar.equals(ffb.a)) {
            teb tebVar = ((bgb) n5gVar.getValue()).c;
            if (tebVar == null || (numO = dbb.O(tebVar)) == null) {
                return;
            }
            i53.A(e9e.r(this), null, null, new au7(this, numO.intValue(), !((bgb) n5gVar.getValue()).m, ja3Var, (byte) 1), 3);
            return;
        }
        if (gfbVar.equals(yeb.a)) {
            do {
                value4 = n5gVar.getValue();
            } while (!n5gVar.i(value4, bgb.a((bgb) value4, false, null, null, null, null, null, null, null, false, null, true, false, false, false, false, false, false, null, 522239)));
            return;
        }
        if (gfbVar.equals(web.a)) {
            do {
                value3 = n5gVar.getValue();
            } while (!n5gVar.i(value3, bgb.a((bgb) value3, false, null, null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 522239)));
            return;
        }
        if (gfbVar instanceof afb) {
            String str = ((afb) gfbVar).a;
            teb tebVar2 = ((bgb) n5gVar.getValue()).c;
            if (tebVar2 == null || (numC3 = dbb.C(tebVar2)) == null || (strValueOf3 = String.valueOf(numC3.intValue())) == null) {
                return;
            }
            i53.A(e9e.r(this), null, null, new lg0(this, str, strValueOf3, tebVar2, null, (byte) 10), 3);
            return;
        }
        if (gfbVar.equals(veb.a)) {
            teb tebVar3 = ((bgb) n5gVar.getValue()).c;
            if (tebVar3 == null || (numC2 = dbb.C(tebVar3)) == null || (strValueOf2 = String.valueOf(numC2.intValue())) == null) {
                return;
            }
            i53.A(e9e.r(this), null, null, new oza(b, ja3Var, this, strValueOf2), 3);
            return;
        }
        if (gfbVar.equals(efb.a)) {
            bgb bgbVar2 = (bgb) n5gVar.getValue();
            teb tebVar4 = bgbVar2.c;
            if (tebVar4 == null || (numC = dbb.C(tebVar4)) == null || (strValueOf = String.valueOf(numC.intValue())) == null) {
                return;
            }
            i53.A(e9e.r(this), null, null, new ii(bgbVar2, this, strValueOf, tebVar4, null, (byte) 21), 3);
            return;
        }
        if (gfbVar.equals(ueb.a)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, bgb.a((bgb) value2, false, null, null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 393215)));
            k();
        } else if (!gfbVar.equals(xeb.a)) {
            qp3.c();
        } else {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, bgb.a((bgb) value, false, null, null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 393215)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object i(gc5 gc5Var, la3 la3Var) {
        ggb ggbVar;
        k3b k3bVar;
        gc5 gc5VarA;
        wh9 wh9Var;
        gc5 gc5Var2 = gc5Var;
        if (la3Var instanceof ggb) {
            ggbVar = (ggb) la3Var;
            int i = ggbVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ggbVar.y = i - Integer.MIN_VALUE;
            } else {
                ggbVar = new ggb(this, la3Var);
            }
        } else {
            ggbVar = new ggb(this, la3Var);
        }
        Object objB = ggbVar.w;
        int i2 = ggbVar.y;
        try {
            if (i2 == 0) {
                d26.N(objB);
                String str = gc5Var2.a;
                Integer num = gc5Var2.l;
                if (e77.i(str, num != null ? String.valueOf(num.intValue()) : null)) {
                    ggbVar.v = gc5Var2;
                    ggbVar.y = 1;
                    objB = e().B(gc5Var2, ggbVar);
                    jc3 jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    k3bVar = new k3b(gc5Var2.a, Boolean.valueOf(gc5Var2.m));
                }
                gc5VarA = gc5.a(gc5Var2, (String) k3bVar.q, null, null, ((Boolean) k3bVar.t).booleanValue(), false, 1044478);
                String str2 = gc5VarA.a;
                if (gc5VarA.j) {
                    wh9Var = wh9.t;
                } else {
                    wh9Var = wh9.u;
                }
                wh9 wh9Var2 = wh9Var;
                String str3 = gc5VarA.b;
                Integer num2 = gc5VarA.c;
                Double d = gc5VarA.o;
                Integer num3 = gc5VarA.p;
                String str4 = gc5VarA.q;
                List list = gc5VarA.r;
                String str5 = gc5VarA.n;
                String str6 = gc5VarA.d;
                String str7 = gc5VarA.e;
                List list2 = gc5VarA.s;
                return new snc(str2, wh9Var2, str3, null, num2, d, num3, str4, list, str5, str6, str7, list2 != null ? new vth(list2) : null, gc5VarA.h, gc5VarA.i, gc5VarA.m, gc5VarA.l, null, null, null, null, null, null, null, null, jsh.q, null, d3j.q, gc5VarA.k, false, null, false, null, false, false, null, false, false, false, -1610874872, -266, 63);
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gc5Var2 = ggbVar.v;
            d26.N(objB);
            rad radVar = (rad) objB;
            if (radVar == null) {
                return null;
            }
            k3bVar = new k3b(radVar.a, Boolean.valueOf(radVar.b));
            gc5VarA = gc5.a(gc5Var2, (String) k3bVar.q, null, null, ((Boolean) k3bVar.t).booleanValue(), false, 1044478);
            String str8 = gc5VarA.a;
            if (gc5VarA.j) {
                wh9Var = wh9.t;
            } else {
                wh9Var = wh9.u;
            }
            wh9 wh9Var3 = wh9Var;
            String str9 = gc5VarA.b;
            Integer num4 = gc5VarA.c;
            Double d2 = gc5VarA.o;
            Integer num5 = gc5VarA.p;
            String str10 = gc5VarA.q;
            List list3 = gc5VarA.r;
            String str11 = gc5VarA.n;
            String str12 = gc5VarA.d;
            String str13 = gc5VarA.e;
            List list4 = gc5VarA.s;
            return new snc(str8, wh9Var3, str9, null, num4, d2, num5, str10, list3, str11, str12, str13, list4 != null ? new vth(list4) : null, gc5VarA.h, gc5VarA.i, gc5VarA.m, gc5VarA.l, null, null, null, null, null, null, null, null, jsh.q, null, d3j.q, gc5VarA.k, false, null, false, null, false, false, null, false, false, false, -1610874872, -266, 63);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.j.a, null, "resolveAndBuildQuickMenuData failed for tmdbId=" + gc5Var2.l + ": " + e2.getMessage(), false);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, la3 la3Var) {
        hgb hgbVar;
        a3i a3iVar;
        String str2;
        Exception e;
        a3i a3iVar2;
        z2i z2iVar;
        if (la3Var instanceof hgb) {
            hgbVar = (hgb) la3Var;
            int i = hgbVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                hgbVar.z = i - Integer.MIN_VALUE;
            } else {
                hgbVar = new hgb(this, la3Var);
            }
        } else {
            hgbVar = new hgb(this, la3Var);
        }
        Object objL = hgbVar.x;
        int i2 = hgbVar.z;
        try {
            if (i2 == 0) {
                d26.N(objL);
                z1d z1dVar = b3i.a;
                str.getClass();
                ol8 ol8VarD = b3i.a.d(xcg.y1(str).toString());
                z2i z2iVar2 = z2i.u;
                z2i z2iVar3 = z2i.q;
                if (ol8VarD != null) {
                    String str3 = (String) ((ml8) ol8VarD.a()).get(1);
                    String str4 = (String) ((ml8) ol8VarD.a()).get(2);
                    String lowerCase = str3.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (lowerCase.equals("movies")) {
                        z2iVar = z2iVar3;
                    } else {
                        z2iVar = lowerCase.equals("shows") ? z2i.t : z2iVar2;
                    }
                    a3iVar = new a3i(z2iVar, str4);
                } else {
                    a3iVar = null;
                }
                if (a3iVar != null) {
                    z2i z2iVar4 = a3iVar.a;
                    if (z2iVar4 == z2iVar2) {
                        return a3iVar;
                    }
                    try {
                        w73 w73VarE = e();
                        zs6 zs6Var = zs6.z;
                        String str5 = a3iVar.b;
                        boolean z = z2iVar4 == z2iVar3;
                        hgbVar.v = str;
                        hgbVar.w = a3iVar;
                        hgbVar.z = 1;
                        objL = w73VarE.L(zs6Var, str5, z, hgbVar);
                        jc3 jc3Var = jc3.q;
                        if (objL == jc3Var) {
                            return jc3Var;
                        }
                        str2 = str;
                        a3iVar2 = a3iVar;
                    } catch (Exception e2) {
                        str2 = str;
                        e = e2;
                        leg.X0(this.j.a, null, cg5.n("resolveBioLink failed for ", str2, ": ", e.getMessage()), false);
                        return null;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            a3iVar2 = hgbVar.w;
            str2 = hgbVar.v;
            try {
                d26.N(objL);
            } catch (Exception e3) {
                e = e3;
                leg.X0(this.j.a, null, cg5.n("resolveBioLink failed for ", str2, ": ", e.getMessage()), false);
                return null;
            }
            fmh fmhVar = (fmh) objL;
            cmh cmhVar = fmhVar instanceof cmh ? (cmh) fmhVar : null;
            if (cmhVar != null) {
                String str6 = cmhVar.a;
                z2i z2iVar5 = a3iVar2.a;
                str6.getClass();
                return new a3i(z2iVar5, str6);
            }
            return null;
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public final void k() {
        Integer numC;
        String strValueOf;
        teb tebVar = ((bgb) this.m.getValue()).c;
        if (tebVar == null || (numC = dbb.C(tebVar)) == null || (strValueOf = String.valueOf(numC.intValue())) == null) {
            return;
        }
        i53.A(e9e.r(this), null, null, new nq6((byte) 25, (ja3) null, (Object) this, (Object) strValueOf), 3);
    }
}
