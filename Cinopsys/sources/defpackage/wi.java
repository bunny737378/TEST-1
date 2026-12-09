package defpackage;

import android.util.Log;
import com.cinopsys.movieshows.CinopsysApp;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class wi extends ojg implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wi(ja3 ja3Var, Object obj, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = obj;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.A;
        switch (b) {
            case 0:
                wi wiVar = new wi((ja3) obj3, obj4, (byte) 0);
                wiVar.y = (sg5) obj;
                wiVar.z = obj2;
                return wiVar.x(woiVar);
            case 1:
                wi wiVar2 = new wi((ja3) obj3, obj4, (byte) 1);
                wiVar2.y = (sg5) obj;
                wiVar2.z = obj2;
                return wiVar2.x(woiVar);
            case 2:
                wi wiVar3 = new wi((ja3) obj3, obj4, (byte) 2);
                wiVar3.y = (sg5) obj;
                wiVar3.z = obj2;
                return wiVar3.x(woiVar);
            case 3:
                wi wiVar4 = new wi((ja3) obj3, obj4, (byte) 3);
                wiVar4.y = (sg5) obj;
                wiVar4.z = obj2;
                return wiVar4.x(woiVar);
            case 4:
                wi wiVar5 = new wi((ja3) obj3, obj4, (byte) 4);
                wiVar5.y = (sg5) obj;
                wiVar5.z = obj2;
                return wiVar5.x(woiVar);
            case 5:
                wi wiVar6 = new wi((ja3) obj3, obj4, (byte) 5);
                wiVar6.y = (sg5) obj;
                wiVar6.z = obj2;
                return wiVar6.x(woiVar);
            case 6:
                wi wiVar7 = new wi((ja3) obj3, obj4, (byte) 6);
                wiVar7.y = (sg5) obj;
                wiVar7.z = obj2;
                return wiVar7.x(woiVar);
            case 7:
                wi wiVar8 = new wi((ja3) obj3, obj4, (byte) 7);
                wiVar8.y = (sg5) obj;
                wiVar8.z = obj2;
                return wiVar8.x(woiVar);
            case 8:
                wi wiVar9 = new wi((ja3) obj3, obj4, (byte) 8);
                wiVar9.y = (sg5) obj;
                wiVar9.z = obj2;
                return wiVar9.x(woiVar);
            case 9:
                wi wiVar10 = new wi(obj4, (ja3) obj3, (byte) 9);
                wiVar10.y = (sg5) obj;
                wiVar10.z = (Throwable) obj2;
                return wiVar10.x(woiVar);
            case 10:
                wi wiVar11 = new wi(obj4, (ja3) obj3, (byte) 10);
                wiVar11.y = (sg5) obj;
                wiVar11.z = (Throwable) obj2;
                return wiVar11.x(woiVar);
            case 11:
                wi wiVar12 = new wi((ja3) obj3, obj4, (byte) 11);
                wiVar12.y = (sg5) obj;
                wiVar12.z = obj2;
                return wiVar12.x(woiVar);
            case 12:
                wi wiVar13 = new wi(obj4, (ja3) obj3, (byte) 12);
                wiVar13.y = (sg5) obj;
                wiVar13.z = (Throwable) obj2;
                return wiVar13.x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                wi wiVar14 = new wi(obj4, (ja3) obj3, (byte) 13);
                wiVar14.y = (t8e) obj;
                wiVar14.z = (ip6) obj2;
                return wiVar14.x(woiVar);
            case 14:
                wi wiVar15 = new wi(obj4, (ja3) obj3, (byte) 14);
                wiVar15.y = (t8e) obj;
                wiVar15.z = (ip6) obj2;
                return wiVar15.x(woiVar);
            case 15:
                wi wiVar16 = new wi((ja3) obj3, obj4, (byte) 15);
                wiVar16.y = (sg5) obj;
                wiVar16.z = obj2;
                return wiVar16.x(woiVar);
            case 16:
                wi wiVar17 = new wi((ja3) obj3, obj4, (byte) 16);
                wiVar17.y = (sg5) obj;
                wiVar17.z = obj2;
                return wiVar17.x(woiVar);
            default:
                wi wiVar18 = new wi((ja3) obj3, obj4, (byte) 17);
                wiVar18.y = (sg5) obj;
                wiVar18.z = obj2;
                return wiVar18.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rg5 ba0Var;
        rg5 my0Var;
        rg5 ba0Var2;
        c83 c83VarD;
        c83 c83VarD2;
        rg5 ba0Var3;
        byte b = this.w;
        int i = 2;
        byte b2 = 0;
        byte b3 = 6;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        jc3 jc3Var = jc3.q;
        byte b4 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                sg5 sg5Var = (sg5) this.y;
                Object obj3 = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wv0 wv0Var = (wv0) obj3;
                if (xi.b.contains(wv0Var)) {
                    zsg zsgVar = (zsg) obj2;
                    wv0Var.getClass();
                    ba0Var = new aog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 5);
                } else {
                    ba0Var = new ba0(null, (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = (sg5) this.y;
                Object obj4 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c83 c83VarB = ((m62) obj2).d.b();
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, c83VarB, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var3 = (sg5) this.y;
                Object obj5 = this.z;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l5g l5gVarC = ((CinopsysApp) obj2).c().c((wv0) obj5);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, l5gVarC, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                sg5 sg5Var4 = (sg5) this.y;
                Object obj6 = this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l5g l5gVarC2 = ((fj3) obj2).d.c((wv0) obj6);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var4, l5gVarC2, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                os5 os5Var = (os5) obj2;
                sg5 sg5Var5 = (sg5) this.y;
                Object obj7 = this.z;
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str = (String) obj7;
                if (str == null) {
                    my0Var = new ba0(mp4.q, (byte) 7);
                } else {
                    zr5 zr5Var = os5Var.d;
                    zr5Var.getClass();
                    my0Var = new my0(jn4.D(zr5Var.a, new String[]{"friend_activity_items"}, new pu4(str, ja3Var, b3)), os5Var, (byte) 6);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var5, my0Var, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                sg5 sg5Var6 = (sg5) this.y;
                Object obj8 = this.z;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                jog jogVarF = ((z37) obj2).e.F((wv0) obj8);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var6, jogVarF, this) == jc3Var ? jc3Var : woiVar;
            case 6:
                sg5 sg5Var7 = (sg5) this.y;
                Object obj9 = this.z;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((wv0) obj9) == wv0.w) {
                    i29 i29Var = (i29) obj2;
                    ba0Var2 = new my0(i29Var.a.d, i29Var, (byte) 11);
                } else {
                    ba0Var2 = new ba0(null, (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var7, ba0Var2, this) == jc3Var ? jc3Var : woiVar;
            case 7:
                ff9 ff9Var = (ff9) obj2;
                sg5 sg5Var8 = (sg5) this.y;
                Object obj10 = this.z;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                gu3 gu3Var = gu3.a;
                String strB = gu3.B();
                if (zBooleanValue) {
                    wu4 wu4Var = ff9Var.e;
                    wu4Var.getClass();
                    c83VarD = jn4.D(wu4Var.a, new String[]{"episodes", "hidden_items"}, new n90(strB, ja3Var, (byte) 26));
                    wu4 wu4Var2 = ff9Var.e;
                    wu4Var2.getClass();
                    c83VarD2 = jn4.D(wu4Var2.a, new String[]{"episodes", "hidden_items"}, new n90(strB, ja3Var, (byte) 25));
                } else {
                    wu4 wu4Var3 = ff9Var.e;
                    wu4Var3.getClass();
                    c83VarD = jn4.D(wu4Var3.a, new String[]{"episodes", "hidden_items"}, new lu4(strB, ja3Var, b4));
                    wu4 wu4Var4 = ff9Var.e;
                    wu4Var4.getClass();
                    c83VarD2 = jn4.D(wu4Var4.a, new String[]{"episodes", "hidden_items"}, new lu4(strB, ja3Var, b2));
                }
                ph5 ph5VarP = bv3.p(jn4.D(ff9Var.c.a, new String[]{"shows"}, new tse(2, ja3Var, b3)), c83VarD, c83VarD2, new ie9(4, ja3Var, b2));
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var8, ph5VarP, this) == jc3Var ? jc3Var : woiVar;
            case 8:
                sg5 sg5Var9 = (sg5) this.y;
                Object obj11 = this.z;
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarD = ((Boolean) obj11).booleanValue() ? jn4.D(((wu4) obj2).a, new String[]{"episodes"}, new p90(i, ja3Var, (byte) 8)) : jp4.q;
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var9, rg5VarD, this) == jc3Var ? jc3Var : woiVar;
            case 9:
                sg5 sg5Var10 = (sg5) this.y;
                Throwable th = (Throwable) this.z;
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                leg.X0(((puc) obj2).b.a, th, "preferences read failed; emitting DEFAULT", true);
                ouc oucVar = ouc.c;
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var10.m(oucVar, this) == jc3Var ? jc3Var : woiVar;
            case 10:
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sg5 sg5Var11 = (sg5) this.y;
                Throwable th2 = (Throwable) this.z;
                lae laeVarA = ((vpe) obj2).b.a(null);
                hae haeVar = new hae(laeVarA, null, null);
                Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th2.getMessage() + ". Emit fallback session " + laeVarA.a);
                this.y = null;
                this.x = true;
                return sg5Var11.m(haeVar, this) == jc3Var ? jc3Var : woiVar;
            case 11:
                sg5 sg5Var12 = (sg5) this.y;
                Object obj12 = this.z;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((wv0) obj12) == wv0.v) {
                    mkf mkfVar = (mkf) obj2;
                    ba0Var3 = new my0(mkfVar.a.b, mkfVar, (byte) 23);
                } else {
                    ba0Var3 = new ba0(null, (byte) 7);
                }
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var12, ba0Var3, this) == jc3Var ? jc3Var : woiVar;
            case 12:
                sg5 sg5Var13 = (sg5) this.y;
                Throwable th3 = (Throwable) this.z;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                leg.X0(((y2g) obj2).b.a, th3, "preferences read failed; emitting DEFAULT", true);
                this.y = null;
                this.z = null;
                this.x = true;
                return sg5Var13.m(a3g.f, this) == jc3Var ? jc3Var : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                t8e t8eVar = (t8e) this.y;
                ip6 ip6Var = (ip6) this.z;
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                nli nliVar = ip6Var.a;
                Boolean boolA = ((ui) obj2).a();
                ai2 ai2Var = hlh.a;
                if (boolA != null) {
                    String strE = bf3.E(nliVar);
                    if (xcg.K0(strE, "/search/", false) || xcg.K0(strE, "/discover/", false)) {
                        ((Map) nliVar.i.q).remove("include_adult");
                        nliVar.i.i("include_adult", String.valueOf(boolA.booleanValue()));
                    }
                }
                this.y = null;
                this.z = null;
                this.x = true;
                Object objA = t8eVar.q.a(ip6Var, this);
                return objA == jc3Var ? jc3Var : objA;
            case 14:
                t8e t8eVar2 = (t8e) this.y;
                ip6 ip6Var2 = (ip6) this.z;
                boolean z15 = this.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ip6Var2.c.w("accept", "application/json");
                ip6Var2.c.w("Authorization", "Bearer ".concat((String) obj2));
                this.y = null;
                this.z = null;
                this.x = true;
                Object objA2 = t8eVar2.q.a(ip6Var2, this);
                return objA2 == jc3Var ? jc3Var : objA2;
            case 15:
                sg5 sg5Var14 = (sg5) this.y;
                Object obj13 = this.z;
                boolean z16 = this.x;
                if (z16) {
                    if (z16) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p28 p28Var = new p28(jn4.D(((wuh) obj2).d.a, new String[]{"comment_reactions"}, new xc(ja3Var, (byte) 14)), (byte) 15);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var14, p28Var, this) == jc3Var ? jc3Var : woiVar;
            case 16:
                sg5 sg5Var15 = (sg5) this.y;
                Object obj14 = this.z;
                boolean z17 = this.x;
                if (z17) {
                    if (z17) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                c83 c83VarD3 = ((sci) obj2).c.d();
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var15, c83VarD3, this) == jc3Var ? jc3Var : woiVar;
            default:
                sg5 sg5Var16 = (sg5) this.y;
                Object obj15 = this.z;
                boolean z18 = this.x;
                if (z18) {
                    if (z18) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 f9Var = ((wv0) obj15) == wv0.x ? new f9(((lxj) obj2).a.b, (byte) 6) : new ba0(null, (byte) 7);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var16, f9Var, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wi(Object obj, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = obj;
    }
}
