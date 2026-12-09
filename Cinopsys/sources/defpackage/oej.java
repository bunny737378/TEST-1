package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class oej implements xq2 {
    public static final Map D = jk8.S(new k3b("likes", "top"), new k3b("newest", "new"), new k3b("oldest", "old"));
    public final oyc A;
    public final rg5 B;
    public final Set C;
    public final vdj q;
    public final rcj t;
    public final b4k u;
    public final CinopsysDatabase v;
    public final ef8 w;
    public final i23 x;
    public final n5g y;
    public final rg5 z;

    public oej(vdj vdjVar, rcj rcjVar, b4k b4kVar, mbj mbjVar, CinopsysDatabase cinopsysDatabase) {
        vdjVar.getClass();
        rcjVar.getClass();
        b4kVar.getClass();
        mbjVar.getClass();
        cinopsysDatabase.getClass();
        this.q = vdjVar;
        this.t = rcjVar;
        this.u = b4kVar;
        this.v = cinopsysDatabase;
        this.w = new ef8("WetrakrCommentSource");
        this.x = new i23();
        n5g n5gVarA = o5g.a(np4.q);
        this.y = n5gVarA;
        this.z = mbjVar.i;
        this.A = rn3.s(n5gVarA);
        this.B = mbjVar.l;
        this.C = D.keySet();
    }

    public static String e(pbd pbdVar, String str) {
        int i = pbdVar.a;
        if (i == 403 && e77.i(wij.b(pbdVar).a(), "COMMENTS_DISABLED")) {
            return "comment_error_comments_closed";
        }
        if (i == 404) {
            return "comment_error_not_found";
        }
        return i == 403 ? "comment_error_unsupported" : str;
    }

    public static naj m(euh euhVar) {
        return new naj(euhVar.c(), euhVar.a(), euhVar.b());
    }

    public static String p(pbd pbdVar, String str) {
        switch (pbdVar.a) {
            case 400:
                return "comment_error_validation";
            case 401:
                return "comment_error_unauthorized";
            case 403:
                if (e77.i(wij.b(pbdVar).a(), "COMMENTS_DISABLED")) {
                    return "comment_error_comments_closed";
                }
            case 402:
            default:
                return str;
            case 404:
                return "comment_error_not_found";
        }
    }

    @Override // defpackage.xq2
    public final Set B() {
        return this.C;
    }

    @Override // defpackage.xq2
    public final boolean E() {
        return false;
    }

    @Override // defpackage.xq2
    public final boolean H() {
        return false;
    }

    @Override // defpackage.xq2
    public final rg5 I() {
        return this.B;
    }

    @Override // defpackage.xq2
    public final Object J(yth ythVar, String str, boolean z, ii iiVar) {
        return f(ythVar, str, z, null, iiVar);
    }

    @Override // defpackage.xq2
    public final Object O(yth ythVar, String str, boolean z, ojg ojgVar) {
        return T(ythVar, str, z, ythVar.c(), ojgVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xq2
    public final Object P(mr2 mr2Var, long j, iyc iycVar, ja3 ja3Var) {
        gej gejVar;
        oej oejVar;
        long j2;
        if (ja3Var instanceof gej) {
            gejVar = (gej) ja3Var;
            int i = gejVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                gejVar.y = i - Integer.MIN_VALUE;
            } else {
                gejVar = new gej(this, (la3) ja3Var);
            }
        } else {
            gejVar = new gej(this, (la3) ja3Var);
        }
        Object objT = gejVar.w;
        int i2 = gejVar.y;
        if (i2 == 0) {
            d26.N(objT);
            oejVar = this;
            hej hejVar = new hej(oejVar, j, null, (byte) 0);
            gejVar.v = j;
            gejVar.y = 1;
            objT = oejVar.t(hejVar, gejVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = gejVar.v;
            d26.N(objT);
            oejVar = this;
        }
        if (((Boolean) objT).booleanValue()) {
            oejVar.h(j2, true);
        }
        return objT;
    }

    @Override // defpackage.xq2
    public final rg5 Q() {
        return this.A;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c5 A[Catch: Exception -> 0x012b, CancellationException -> 0x014d, TryCatch #2 {Exception -> 0x012b, blocks: (B:51:0x010f, B:43:0x00e0, B:45:0x00ea, B:38:0x00bd, B:40:0x00c5, B:53:0x011f), top: B:69:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea A[Catch: Exception -> 0x012b, CancellationException -> 0x014d, TryCatch #2 {Exception -> 0x012b, blocks: (B:51:0x010f, B:43:0x00e0, B:45:0x00ea, B:38:0x00bd, B:40:0x00c5, B:53:0x011f), top: B:69:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f A[Catch: Exception -> 0x012b, CancellationException -> 0x014d, TRY_LEAVE, TryCatch #2 {Exception -> 0x012b, blocks: (B:51:0x010f, B:43:0x00e0, B:45:0x00ea, B:38:0x00bd, B:40:0x00c5, B:53:0x011f), top: B:69:0x00bd }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Object, oej] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [yth] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object, yth] */
    /* JADX WARN: Type inference failed for: r2v15, types: [yth] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [yth] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.xq2
    public final Object T(yth ythVar, String str, boolean z, euh euhVar, ja3 ja3Var) {
        zdj zdjVar;
        ?? r2;
        String str2;
        euh euhVar2;
        Object objB;
        boolean z2;
        boolean z3;
        String str3;
        euh euhVar3;
        ?? r3;
        boolean z4;
        euh euhVar4;
        String str4;
        euh euhVar5;
        boolean z5;
        ?? r4;
        ?? r5;
        hr hrVar;
        pbd pbdVar;
        aej aejVar;
        wa7 wa7VarC0;
        yth ythVar2;
        if (ja3Var instanceof zdj) {
            zdjVar = (zdj) ja3Var;
            int i = zdjVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                zdjVar.B = i - Integer.MIN_VALUE;
            } else {
                zdjVar = new zdj(this, (la3) ja3Var);
            }
        } else {
            zdjVar = new zdj(this, (la3) ja3Var);
        }
        zdj zdjVar2 = zdjVar;
        Object obj = zdjVar2.z;
        ?? r6 = zdjVar2.B;
        ja3 ja3Var2 = null;
        jc3 jc3Var = jc3.q;
        try {
            if (r6 != 0) {
                try {
                    if (r6 == 1) {
                        boolean z6 = zdjVar2.y;
                        euh euhVar6 = zdjVar2.x;
                        str2 = zdjVar2.w;
                        yth ythVar3 = zdjVar2.v;
                        d26.N(obj);
                        euhVar2 = euhVar6;
                        r2 = ythVar3;
                        objB = obj;
                        z2 = z6;
                        try {
                            pbdVar = (pbd) objB;
                            if (pbdVar.a()) {
                                return new mq2(p(pbdVar, "comment_error_update_failed"));
                            }
                            aejVar = new aej((oej) this, (yth) r2, str2, z2, (ja3) null);
                            zdjVar2.v = r2;
                            zdjVar2.w = str2;
                            zdjVar2.x = euhVar2;
                            zdjVar2.y = z2;
                            zdjVar2.B = 2;
                            if (a(aejVar, zdjVar2) != jc3Var) {
                                euh euhVar7 = euhVar2;
                                str3 = str2;
                                euhVar3 = euhVar7;
                                z3 = z2;
                                r3 = r2;
                                if (e77.i(euhVar3, r3.c())) {
                                    z5 = z3;
                                    euhVar5 = euhVar3;
                                    str4 = str3;
                                    r4 = r3;
                                } else {
                                    hrVar = new hr(this, r3, euhVar3, ja3Var2, (byte) 16);
                                    zdjVar2.v = r3;
                                    zdjVar2.w = str3;
                                    zdjVar2.x = euhVar3;
                                    zdjVar2.y = z3;
                                    zdjVar2.B = 3;
                                    if (a(hrVar, zdjVar2) != jc3Var) {
                                        r5 = r3;
                                        euhVar4 = euhVar3;
                                        z4 = z3;
                                        str4 = str3;
                                    }
                                }
                            }
                            return jc3Var;
                        } catch (Exception e) {
                            e = e;
                            leg.g0(this.w.a, tb2.m("Failed to edit WeTrakr comment ", r2.d()), e);
                            return new mq2("error_network");
                        }
                    }
                    if (r6 == 2) {
                        boolean z7 = zdjVar2.y;
                        euh euhVar8 = zdjVar2.x;
                        String str5 = zdjVar2.w;
                        yth ythVar4 = zdjVar2.v;
                        d26.N(obj);
                        z3 = z7;
                        str3 = str5;
                        euhVar3 = euhVar8;
                        r3 = ythVar4;
                        if (e77.i(euhVar3, r3.c())) {
                            hrVar = new hr(this, r3, euhVar3, ja3Var2, (byte) 16);
                            zdjVar2.v = r3;
                            zdjVar2.w = str3;
                            zdjVar2.x = euhVar3;
                            zdjVar2.y = z3;
                            zdjVar2.B = 3;
                            if (a(hrVar, zdjVar2) != jc3Var) {
                                r5 = r3;
                                euhVar4 = euhVar3;
                                z4 = z3;
                                str4 = str3;
                            }
                            return jc3Var;
                        }
                        z5 = z3;
                        euhVar5 = euhVar3;
                        str4 = str3;
                        r4 = r3;
                    } else {
                        if (r6 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z4 = zdjVar2.y;
                        euhVar4 = zdjVar2.x;
                        str4 = zdjVar2.w;
                        yth ythVar5 = zdjVar2.v;
                        d26.N(obj);
                        r5 = ythVar5;
                    }
                    z5 = z4;
                    euhVar5 = euhVar4;
                    r4 = r5;
                } catch (Exception e2) {
                    e = e2;
                    r2 = r6;
                    leg.g0(this.w.a, tb2.m("Failed to edit WeTrakr comment ", r2.d()), e);
                    return new mq2("error_network");
                }
            } else {
                d26.N(obj);
                if (e77.i(euhVar, ythVar.c())) {
                    wa7VarC0 = null;
                } else if (euhVar == null) {
                    wa7VarC0 = mb7.INSTANCE;
                } else {
                    naj najVarM = m(euhVar);
                    ga7 ga7Var = ha7.d;
                    ga7Var.getClass();
                    id7 id7VarSerializer = naj.Companion.serializer();
                    id7VarSerializer.getClass();
                    wa7VarC0 = zsk.c0(ga7Var, najVarM, id7VarSerializer);
                }
                try {
                    vdj vdjVar = this.q;
                    long jD = ythVar.d();
                    uej uejVar = new uej(str, z, wa7VarC0);
                    ythVar2 = ythVar;
                    try {
                        zdjVar2.v = ythVar2;
                        zdjVar2.w = str;
                        zdjVar2.x = euhVar;
                        zdjVar2.y = z;
                        zdjVar2.B = 1;
                        objB = vdjVar.b(jD, uejVar, zdjVar2);
                        if (objB != jc3Var) {
                            z2 = z;
                            r2 = ythVar2;
                            euhVar2 = euhVar;
                            str2 = str;
                            pbdVar = (pbd) objB;
                            if (pbdVar.a()) {
                                return new mq2(p(pbdVar, "comment_error_update_failed"));
                            }
                            aejVar = new aej((oej) this, (yth) r2, str2, z2, (ja3) null);
                            zdjVar2.v = r2;
                            zdjVar2.w = str2;
                            zdjVar2.x = euhVar2;
                            zdjVar2.y = z2;
                            zdjVar2.B = 2;
                            if (a(aejVar, zdjVar2) != jc3Var) {
                                euh euhVar9 = euhVar2;
                                str3 = str2;
                                euhVar3 = euhVar9;
                                z3 = z2;
                                r3 = r2;
                                if (e77.i(euhVar3, r3.c())) {
                                    hrVar = new hr(this, r3, euhVar3, ja3Var2, (byte) 16);
                                    zdjVar2.v = r3;
                                    zdjVar2.w = str3;
                                    zdjVar2.x = euhVar3;
                                    zdjVar2.y = z3;
                                    zdjVar2.B = 3;
                                    if (a(hrVar, zdjVar2) != jc3Var) {
                                        r5 = r3;
                                        euhVar4 = euhVar3;
                                        z4 = z3;
                                        str4 = str3;
                                        z5 = z4;
                                        euhVar5 = euhVar4;
                                        r4 = r5;
                                    }
                                } else {
                                    z5 = z3;
                                    euhVar5 = euhVar3;
                                    str4 = str3;
                                    r4 = r3;
                                }
                            }
                        }
                        return jc3Var;
                    } catch (Exception e3) {
                        e = e3;
                        r2 = ythVar2;
                        leg.g0(this.w.a, tb2.m("Failed to edit WeTrakr comment ", r2.d()), e);
                        return new mq2("error_network");
                    }
                } catch (Exception e4) {
                    e = e4;
                    ythVar2 = ythVar;
                }
            }
            return new nq2(yth.a(r4, str4, z5, 0, 0, null, euhVar5, 57337));
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    @Override // defpackage.xq2
    public final boolean Y() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xq2
    public final Object Z(mr2 mr2Var, long j, ja3 ja3Var) {
        lej lejVar;
        oej oejVar;
        long j2;
        if (ja3Var instanceof lej) {
            lejVar = (lej) ja3Var;
            int i = lejVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                lejVar.y = i - Integer.MIN_VALUE;
            } else {
                lejVar = new lej(this, (la3) ja3Var);
            }
        } else {
            lejVar = new lej(this, (la3) ja3Var);
        }
        Object objT = lejVar.w;
        int i2 = lejVar.y;
        if (i2 == 0) {
            d26.N(objT);
            oejVar = this;
            hej hejVar = new hej(oejVar, j, null, (byte) 1);
            lejVar.v = j;
            lejVar.y = 1;
            objT = oejVar.t(hejVar, lejVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = lejVar.v;
            d26.N(objT);
            oejVar = this;
        }
        if (((Boolean) objT).booleanValue()) {
            oejVar.h(j2, false);
        }
        return objT;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final Object a(gt5 gt5Var, la3 la3Var) {
        wdj wdjVar;
        if (la3Var instanceof wdj) {
            wdjVar = (wdj) la3Var;
            int i = wdjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wdjVar.x = i - Integer.MIN_VALUE;
            } else {
                wdjVar = new wdj(this, la3Var);
            }
        } else {
            wdjVar = new wdj(this, la3Var);
        }
        Object obj = wdjVar.v;
        int i2 = wdjVar.x;
        try {
            if (i2 == 0) {
                d26.N(obj);
                wdjVar.x = 1;
                Object objJ = gt5Var.j(wdjVar);
                jc3 jc3Var = jc3.q;
                this = objJ;
                if (objJ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this = this;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.w.a, null, bjb.p("Own-comment mirror skipped: ", e2.getMessage()), false);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df  */
    /* JADX WARN: Code duplicated, block: B:38:0x0106  */
    /* JADX WARN: Code duplicated, block: B:41:0x0113  */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object b(yth ythVar, mr2 mr2Var, String str, long j, la3 la3Var) {
        dej dejVar;
        dej dejVar2;
        CinopsysDatabase cinopsysDatabase;
        long j2;
        rti rtiVarA;
        Object obj;
        mr2 mr2Var2;
        mr2 mr2Var3;
        n0a n0aVar;
        String str2;
        Integer num;
        Integer num2;
        Object objA;
        String str3;
        Integer num3;
        Integer num4;
        rb9 rb9Var;
        String strN;
        mr2 mr2Var4 = mr2Var;
        if (la3Var instanceof dej) {
            dejVar = (dej) la3Var;
            int i = dejVar.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                dejVar.E = i - Integer.MIN_VALUE;
            } else {
                dejVar = new dej(this, la3Var);
            }
        } else {
            dejVar = new dej(this, la3Var);
        }
        dej dejVar3 = dejVar;
        Object objJ = dejVar3.C;
        int i2 = dejVar3.E;
        CinopsysDatabase cinopsysDatabase2 = this.v;
        Object obj2 = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                long j3 = dejVar3.B;
                rti rtiVar = dejVar3.w;
                mr2 mr2Var5 = dejVar3.v;
                d26.N(objJ);
                cinopsysDatabase = cinopsysDatabase2;
                dejVar2 = dejVar3;
                rtiVarA = rtiVar;
                mr2Var4 = mr2Var5;
                obj = obj2;
                j2 = j3;
                n0aVar = (n0a) objJ;
                if (n0aVar != null) {
                    String str4 = n0aVar.f;
                    num = n0aVar.g;
                    num2 = n0aVar.c;
                    str2 = str4;
                } else {
                    str2 = null;
                    num = null;
                    num2 = null;
                }
                qb9 qb9VarY = cinopsysDatabase.y();
                String strA = ((ir2) mr2Var4).a();
                wh9 wh9Var = wh9.t;
                dejVar2.v = null;
                dejVar2.w = null;
                dejVar2.x = rtiVarA;
                dejVar2.y = str2;
                dejVar2.z = num;
                dejVar2.A = num2;
                dejVar2.B = j2;
                dejVar2.E = 2;
                objA = qb9VarY.a(dejVar2, wh9Var, strA);
                if (objA != obj) {
                    str3 = str2;
                    num3 = num;
                    num4 = num2;
                    objJ = objA;
                }
                return obj;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objJ);
                    return objJ;
                }
                if (i2 == 4) {
                    mr2Var3 = dejVar3.v;
                    d26.N(objJ);
                    return rti.a((rti) objJ, null, 0L, null, null, null, null, null, new Integer(((jr2) mr2Var3).b()), null, null, null, null, null, 133955583);
                }
                if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mr2Var2 = dejVar3.v;
                d26.N(objJ);
                hr2 hr2Var = (hr2) mr2Var2;
                return rti.a((rti) objJ, null, 0L, null, null, null, null, null, new Integer(hr2Var.c()), new Integer(hr2Var.b()), null, null, null, null, 133431295);
            }
            Integer num5 = dejVar3.A;
            Integer num6 = dejVar3.z;
            String str5 = dejVar3.y;
            rtiVarA = dejVar3.x;
            d26.N(objJ);
            num4 = num5;
            num3 = num6;
            str3 = str5;
            rti rtiVar2 = rtiVarA;
            rb9Var = (rb9) objJ;
            if (rb9Var != null) {
                strN = rb9Var.n();
            } else {
                strN = null;
            }
            return rti.a(rtiVar2, null, 0L, str3, num3, num4, null, null, null, null, null, null, null, strN, 125771775);
        }
        d26.N(objJ);
        String strB = ythVar.b();
        if (strB == null) {
            gu3 gu3Var = gu3.a;
            strB = gu3.B();
        }
        dejVar2 = dejVar3;
        cinopsysDatabase = cinopsysDatabase2;
        j2 = j;
        rtiVarA = rti.a(qsh.K(ythVar, strB), str, j2, null, null, null, null, null, null, null, null, null, null, null, 134211583);
        if (mr2Var4 instanceof ir2) {
            mv9 mv9VarA = cinopsysDatabase.A();
            String strA2 = ((ir2) mr2Var4).a();
            dejVar2.v = mr2Var4;
            dejVar2.w = rtiVarA;
            dejVar2.B = j2;
            dejVar2.E = 1;
            objJ = mv9VarA.e(strA2, dejVar2);
            obj = obj2;
            if (objJ != obj) {
                n0aVar = (n0a) objJ;
                if (n0aVar != null) {
                    String str6 = n0aVar.f;
                    num = n0aVar.g;
                    num2 = n0aVar.c;
                    str2 = str6;
                } else {
                    str2 = null;
                    num = null;
                    num2 = null;
                }
                qb9 qb9VarY2 = cinopsysDatabase.y();
                String strA3 = ((ir2) mr2Var4).a();
                wh9 wh9Var2 = wh9.t;
                dejVar2.v = null;
                dejVar2.w = null;
                dejVar2.x = rtiVarA;
                dejVar2.y = str2;
                dejVar2.z = num;
                dejVar2.A = num2;
                dejVar2.B = j2;
                dejVar2.E = 2;
                objA = qb9VarY2.a(dejVar2, wh9Var2, strA3);
                if (objA != obj) {
                    str3 = str2;
                    num3 = num;
                    num4 = num2;
                    objJ = objA;
                    rti rtiVar3 = rtiVarA;
                    rb9Var = (rb9) objJ;
                    if (rb9Var != null) {
                        strN = rb9Var.n();
                    } else {
                        strN = null;
                    }
                    return rti.a(rtiVar3, null, 0L, str3, num3, num4, null, null, null, null, null, null, null, strN, 125771775);
                }
            }
        } else {
            obj = obj2;
            if (mr2Var4 instanceof kr2) {
                String strA4 = ((kr2) mr2Var4).a();
                dejVar2.v = null;
                dejVar2.w = null;
                dejVar2.B = j2;
                dejVar2.E = 3;
                Object objJ2 = j(rtiVarA, strA4, dejVar2);
                if (objJ2 != obj) {
                    return objJ2;
                }
            } else if (mr2Var4 instanceof jr2) {
                String strC = ((jr2) mr2Var4).c();
                dejVar2.v = mr2Var4;
                dejVar2.w = null;
                dejVar2.B = j2;
                dejVar2.E = 4;
                objJ = j(rtiVarA, strC, dejVar2);
                if (objJ != obj) {
                    mr2Var3 = mr2Var4;
                    return rti.a((rti) objJ, null, 0L, null, null, null, null, null, new Integer(((jr2) mr2Var3).b()), null, null, null, null, null, 133955583);
                }
            } else {
                if (!(mr2Var4 instanceof hr2)) {
                    if (mr2Var4 instanceof lr2) {
                        return rtiVarA;
                    }
                    qp3.c();
                    return null;
                }
                String strD = ((hr2) mr2Var4).d();
                dejVar2.v = mr2Var4;
                dejVar2.w = null;
                dejVar2.B = j2;
                dejVar2.E = 5;
                objJ = j(rtiVarA, strD, dejVar2);
                if (objJ != obj) {
                    mr2Var2 = mr2Var4;
                    hr2 hr2Var2 = (hr2) mr2Var2;
                    return rti.a((rti) objJ, null, 0L, null, null, null, null, null, new Integer(hr2Var2.c()), new Integer(hr2Var2.b()), null, null, null, null, 133431295);
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (a(r10, r0) == r5) goto L31;
     */
    @Override // defpackage.xq2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b0(defpackage.yth r9, defpackage.ja3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.ydj
            if (r0 == 0) goto L13
            r0 = r10
            ydj r0 = (defpackage.ydj) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L1a
        L13:
            ydj r0 = new ydj
            la3 r10 = (defpackage.la3) r10
            r0.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            yth r9 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            goto L82
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L35:
            yth r9 = r0.v
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            goto L4e
        L3b:
            defpackage.d26.N(r10)
            vdj r10 = r8.q     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            long r6 = r9.d()     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r0.v = r9     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r0.y = r4     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            java.lang.Object r10 = r10.a(r6, r0)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            if (r10 == r5) goto L81
        L4e:
            pbd r10 = (defpackage.pbd) r10     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            boolean r1 = r10.a()     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            if (r1 != 0) goto L68
            int r1 = r10.a     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r4 = 404(0x194, float:5.66E-43)
            if (r1 == r4) goto L68
            mq2 r0 = new mq2     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            java.lang.String r1 = "comment_error_delete_failed"
            java.lang.String r10 = p(r10, r1)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r0.<init>(r10)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            return r0
        L68:
            long r6 = r9.d()     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r10 = 0
            r8.h(r6, r10)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            c8 r10 = new c8     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r1 = 25
            r10.<init>(r1, r2, r8, r9)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r0.v = r9     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r0.y = r3     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            java.lang.Object r10 = r8.a(r10, r0)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            if (r10 != r5) goto L82
        L81:
            return r5
        L82:
            nq2 r10 = new nq2     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            woi r0 = defpackage.woi.a     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            r10.<init>(r0)     // Catch: java.lang.Exception -> L8a java.util.concurrent.CancellationException -> La4
            return r10
        L8a:
            r10 = move-exception
            long r0 = r9.d()
            java.lang.String r9 = "Failed to delete WeTrakr comment "
            java.lang.String r9 = defpackage.tb2.m(r9, r0)
            ef8 r8 = r8.w
            java.lang.String r8 = r8.a
            defpackage.leg.g0(r8, r9, r10)
            mq2 r8 = new mq2
            java.lang.String r9 = "error_network"
            r8.<init>(r9)
            return r8
        La4:
            r8 = move-exception
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oej.b0(yth, ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ae, code lost:
    
        if (r10 != r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0120, code lost:
    
        if (r10 == r0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0122, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable c(defpackage.mr2 r9, defpackage.la3 r10) {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oej.c(mr2, la3):java.io.Serializable");
    }

    @Override // defpackage.xq2
    public final int c0() {
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // defpackage.xq2
    public final Object d(mr2 mr2Var, String str, boolean z, euh euhVar, ja3 ja3Var) {
        xdj xdjVar;
        euh euhVar2;
        Object objC;
        String str2;
        boolean z2;
        mr2 mr2Var2;
        tdj tdjVar;
        if (ja3Var instanceof xdj) {
            xdjVar = (xdj) ja3Var;
            int i = xdjVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                xdjVar.B = i - Integer.MIN_VALUE;
            } else {
                xdjVar = new xdj(this, (la3) ja3Var);
            }
        } else {
            xdjVar = new xdj(this, (la3) ja3Var);
        }
        xdj xdjVar2 = xdjVar;
        Object obj = xdjVar2.z;
        int i2 = xdjVar2.B;
        ja3 ja3Var2 = null;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            xdjVar2.v = mr2Var;
            xdjVar2.w = str;
            euhVar2 = euhVar;
            xdjVar2.x = euhVar2;
            xdjVar2.y = z;
            xdjVar2.B = 1;
            objC = c(mr2Var, xdjVar2);
            if (objC != obj2) {
                str2 = str;
                z2 = z;
                mr2Var2 = mr2Var;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z3 = xdjVar2.y;
        euhVar2 = xdjVar2.x;
        String str3 = xdjVar2.w;
        mr2 mr2Var3 = xdjVar2.v;
        d26.N(obj);
        z2 = z3;
        str2 = str3;
        objC = obj;
        mr2Var2 = mr2Var3;
        k3b k3bVar = (k3b) objC;
        if (k3bVar == null) {
            return new mq2("comment_error_not_found");
        }
        String str4 = (String) k3bVar.q;
        long jLongValue = ((Number) k3bVar.t).longValue();
        rej rejVar = new rej(jLongValue);
        naj najVarM = euhVar2 != null ? m(euhVar2) : null;
        switch (str4) {
            case "episode":
                tdjVar = new tdj((rej) null, (rej) null, (rej) null, rejVar, (rej) null, str2, z2, najVarM, 23);
                break;
            case "season":
                tdjVar = new tdj((rej) null, (rej) null, rejVar, (rej) null, (rej) null, str2, z2, najVarM, 27);
                break;
            case "show":
                tdjVar = new tdj((rej) null, rejVar, (rej) null, (rej) null, (rej) null, str2, z2, najVarM, 29);
                break;
            case "movie":
                tdjVar = new tdj(rejVar, (rej) null, (rej) null, (rej) null, (rej) null, str2, z2, najVarM, 30);
                break;
            default:
                tdjVar = new tdj((rej) null, (rej) null, (rej) null, (rej) null, rejVar, str2, z2, najVarM, 15);
                break;
        }
        boolean z4 = z2;
        ut5 f73Var = new f73(this, mr2Var2, str4, jLongValue, null, (byte) 1);
        gt5 c8Var = new c8((byte) 24, ja3Var2, this, tdjVar);
        xdjVar2.v = null;
        xdjVar2.w = null;
        xdjVar2.x = null;
        xdjVar2.y = z4;
        xdjVar2.B = 2;
        Object objN = n("comment_error_post_failed", null, f73Var, c8Var, xdjVar2);
        return objN == obj2 ? obj2 : objN;
    }

    @Override // defpackage.xq2
    public final boolean d0() {
        return true;
    }

    @Override // defpackage.xq2
    public final Object f(yth ythVar, String str, boolean z, euh euhVar, ii iiVar) {
        return n("comment_error_reply_failed", new Long(ythVar.d()), null, new en8(this, ythVar, str, z, euhVar, (ja3) null), iiVar);
    }

    public final void g(List list) {
        n5g n5gVar;
        Object value;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long lA = ((ddj) it.next()).a();
            if (lA != null) {
                arrayList.add(lA);
            }
        }
        Set setD1 = ql2.D1(arrayList);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ddj ddjVar = (ddj) it2.next();
            Long lA2 = ddjVar.a();
            if (lA2 != null) {
                this.x.g(Long.valueOf(lA2.longValue()), Boolean.valueOf(qqh.k(ddjVar)));
            }
        }
        do {
            n5gVar = this.y;
            value = n5gVar.getValue();
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) value).entrySet()) {
                if (!setD1.contains(Long.valueOf(((Number) entry.getKey()).longValue()))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (qqh.k((ddj) obj)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                Long lA3 = ((ddj) obj2).a();
                if (lA3 != null) {
                    arrayList3.add(lA3);
                }
            }
            int iQ = kk8.Q(rl2.t0(arrayList3, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            linkedHashMap2 = new LinkedHashMap(iQ);
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                ((Number) obj3).longValue();
                linkedHashMap2.put(obj3, iyc.u);
            }
        } while (!n5gVar.i(value, jk8.W(linkedHashMap, linkedHashMap2)));
    }

    public final void h(long j, boolean z) {
        n5g n5gVar;
        Object value;
        Map mapT;
        this.x.g(Long.valueOf(j), Boolean.valueOf(z));
        do {
            n5gVar = this.y;
            value = n5gVar.getValue();
            Map map = (Map) value;
            Long lValueOf = Long.valueOf(j);
            if (z) {
                map.getClass();
                boolean zIsEmpty = map.isEmpty();
                iyc iycVar = iyc.u;
                if (zIsEmpty) {
                    mapT = Collections.singletonMap(lValueOf, iycVar);
                    mapT.getClass();
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put(lValueOf, iycVar);
                    mapT = linkedHashMap;
                }
            } else {
                mapT = jk8.T(lValueOf, map);
            }
        } while (!n5gVar.i(value, mapT));
    }

    @Override // defpackage.xq2
    public final Object i(mr2 mr2Var, String str, boolean z, ii iiVar) {
        return d(mr2Var, str, z, null, iiVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object j(rti rtiVar, String str, la3 la3Var) {
        iej iejVar;
        rti rtiVar2;
        String strY;
        String strY2;
        Integer numG;
        Integer numZ;
        String str2;
        rti rtiVar3;
        Integer num;
        Integer num2;
        Long l;
        String str3 = str;
        if (la3Var instanceof iej) {
            iejVar = (iej) la3Var;
            int i = iejVar.E;
            if ((i & Integer.MIN_VALUE) != 0) {
                iejVar.E = i - Integer.MIN_VALUE;
            } else {
                iejVar = new iej(this, la3Var);
            }
        } else {
            iejVar = new iej(this, la3Var);
        }
        Object objK = iejVar.C;
        int i2 = iejVar.E;
        CinopsysDatabase cinopsysDatabase = this.v;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objK);
            ate ateVarK = cinopsysDatabase.K();
            rtiVar2 = rtiVar;
            iejVar.v = rtiVar2;
            iejVar.w = str3;
            iejVar.E = 1;
            objK = ateVarK.k(str3, iejVar);
            if (objK != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            str3 = iejVar.w;
            rtiVar2 = iejVar.v;
            d26.N(objK);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Long l2 = iejVar.B;
            String str4 = iejVar.A;
            Integer num3 = iejVar.z;
            Integer num4 = iejVar.y;
            strY2 = iejVar.x;
            rti rtiVar4 = iejVar.v;
            d26.N(objK);
            l = l2;
            str2 = str4;
            rtiVar3 = rtiVar4;
            num2 = num3;
            num = num4;
        }
        rb9 rb9Var = (rb9) objK;
        return rti.a(rtiVar3, null, 0L, strY2, num, num2, l, str2, null, null, null, null, null, rb9Var != null ? rb9Var.n() : null, 125575167);
        cze czeVar = (cze) objK;
        if (czeVar != null) {
            strY2 = czeVar.y();
            numG = czeVar.G();
            numZ = czeVar.z();
            strY = czeVar.y();
        } else {
            strY = null;
            strY2 = null;
            numG = null;
            numZ = null;
        }
        Long lJ0 = edg.J0(str3);
        qb9 qb9VarY = cinopsysDatabase.y();
        wh9 wh9Var = wh9.u;
        iejVar.v = rtiVar2;
        iejVar.w = null;
        iejVar.x = strY2;
        iejVar.y = numG;
        iejVar.z = numZ;
        iejVar.A = strY;
        iejVar.B = lJ0;
        iejVar.E = 2;
        Object objA = qb9VarY.a(iejVar, wh9Var, str3);
        if (objA != jc3Var) {
            str2 = strY;
            rtiVar3 = rtiVar2;
            num = numG;
            num2 = numZ;
            l = lJ0;
            objK = objA;
            rb9 rb9Var2 = (rb9) objK;
            return rti.a(rtiVar3, null, 0L, strY2, num, num2, l, str2, null, null, null, null, null, rb9Var2 != null ? rb9Var2.n() : null, 125575167);
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable l(mr2 mr2Var, la3 la3Var) {
        jej jejVar;
        if (la3Var instanceof jej) {
            jejVar = (jej) la3Var;
            int i = jejVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jejVar.x = i - Integer.MIN_VALUE;
            } else {
                jejVar = new jej(this, la3Var);
            }
        } else {
            jejVar = new jej(this, la3Var);
        }
        Object objC = jejVar.v;
        int i2 = jejVar.x;
        if (i2 == 0) {
            d26.N(objC);
            jejVar.x = 1;
            objC = c(mr2Var, jejVar);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        k3b k3bVar = (k3b) objC;
        if (k3bVar == null) {
            return null;
        }
        String str = (String) k3bVar.q;
        long jLongValue = ((Number) k3bVar.t).longValue();
        int iHashCode = str.hashCode();
        if (iHashCode != -906335517) {
            if (iHashCode != 3529469) {
                if (iHashCode == 104087344 && str.equals("movie")) {
                    return new k3b("movies", new Long(jLongValue));
                }
            } else if (str.equals("show")) {
                return new k3b("shows", new Long(jLongValue));
            }
        } else if (str.equals("season")) {
            return new k3b("seasons", new Long(jLongValue));
        }
        return new k3b("episodes", new Long(jLongValue));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, Long l, ut5 ut5Var, gt5 gt5Var, la3 la3Var) {
        mej mejVar;
        pbd pbdVar;
        String str2;
        pbd pbdVar2;
        yth ythVarT;
        if (la3Var instanceof mej) {
            mejVar = (mej) la3Var;
            int i = mejVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                mejVar.B = i - Integer.MIN_VALUE;
            } else {
                mejVar = new mej(this, la3Var);
            }
        } else {
            mejVar = new mej(this, la3Var);
        }
        Object objJ = mejVar.z;
        int i2 = mejVar.B;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                mejVar.v = str;
                mejVar.w = l;
                mejVar.x = ut5Var;
                mejVar.B = 1;
                objJ = gt5Var.j(mejVar);
                if (objJ != obj) {
                }
                return obj;
            }
            if (i2 == 1) {
                ut5Var = mejVar.x;
                l = mejVar.w;
                str = mejVar.v;
                d26.N(objJ);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pbdVar2 = mejVar.y;
                l = mejVar.w;
                str2 = mejVar.v;
                d26.N(objJ);
            }
            pbdVar = pbdVar2;
            str = str2;
            ddj ddjVar = (ddj) pbdVar.d;
            return (ddjVar != null || (ythVarT = qqh.t(ddjVar, l)) == null) ? new mq2(str) : new nq2(ythVarT);
            pbdVar = (pbd) objJ;
            if (!pbdVar.a()) {
                return new mq2(p(pbdVar, str));
            }
            if (ut5Var != null) {
                Object obj2 = pbdVar.d;
                mejVar.v = str;
                mejVar.w = l;
                mejVar.x = null;
                mejVar.y = pbdVar;
                mejVar.B = 2;
                if (ut5Var.p(obj2, mejVar) != obj) {
                    str2 = str;
                    pbdVar2 = pbdVar;
                    pbdVar = pbdVar2;
                    str = str2;
                }
                return obj;
            }
            ddj ddjVar2 = (ddj) pbdVar.d;
            if (ddjVar2 != null) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.w.a, "WeTrakr comment write failed", e2);
            return new mq2("error_network");
        }
    }

    @Override // defpackage.xq2
    public final Object o(long j, vu2 vu2Var) {
        return null;
    }

    @Override // defpackage.xq2
    public final Set q(mr2 mr2Var) {
        mr2Var.getClass();
        return mr2Var instanceof lr2 ? tp4.q : this.C;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fe, code lost:
    
        if (r3 == r15) goto L39;
     */
    @Override // defpackage.xq2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.mr2 r18, java.lang.String r19, int r20, java.lang.String r21, defpackage.la3 r22) throws defpackage.o71 {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oej.r(mr2, java.lang.String, int, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xq2
    public final Object s(long j, la3 la3Var) {
        cej cejVar;
        if (la3Var instanceof cej) {
            cejVar = (cej) la3Var;
            int i = cejVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                cejVar.y = i - Integer.MIN_VALUE;
            } else {
                cejVar = new cej(this, la3Var);
            }
        } else {
            cejVar = new cej(this, la3Var);
        }
        Object objC = cejVar.w;
        int i2 = cejVar.y;
        try {
            if (i2 == 0) {
                d26.N(objC);
                vdj vdjVar = this.q;
                cejVar.v = j;
                cejVar.y = 1;
                objC = vdjVar.c(j, cejVar);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = cejVar.v;
                d26.N(objC);
            }
            pbd pbdVar = (pbd) objC;
            if (!pbdVar.a()) {
                return new mq2(e(pbdVar, "error_failed_load_replies"));
            }
            List list = (List) pbdVar.d;
            if (list == null) {
                list = mp4.q;
            }
            g(list);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                yth ythVarT = qqh.t((ddj) it.next(), new Long(j));
                if (ythVarT != null) {
                    arrayList.add(ythVarT);
                }
            }
            return new nq2(arrayList);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.w.a, tb2.m("Failed to load WeTrakr replies for ", j), e2);
            return new mq2("error_network");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(gt5 gt5Var, la3 la3Var) {
        nej nejVar;
        boolean zA;
        if (la3Var instanceof nej) {
            nejVar = (nej) la3Var;
            int i = nejVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nejVar.x = i - Integer.MIN_VALUE;
            } else {
                nejVar = new nej(this, la3Var);
            }
        } else {
            nejVar = new nej(this, la3Var);
        }
        Object objJ = nejVar.v;
        int i2 = nejVar.x;
        try {
            if (i2 == 0) {
                d26.N(objJ);
                nejVar.x = 1;
                objJ = gt5Var.j(nejVar);
                Object obj = jc3.q;
                if (objJ == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objJ);
            }
            zA = ((pbd) objJ).a();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(this.w.a, "WeTrakr like failed", e2);
            zA = false;
        }
        return Boolean.valueOf(zA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xq2
    public final Object u(long j, ja3 ja3Var, String str) {
        kej kejVar;
        xej xejVar;
        String strA;
        if (ja3Var instanceof kej) {
            kejVar = (kej) ja3Var;
            int i = kejVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                kejVar.y = i - Integer.MIN_VALUE;
            } else {
                kejVar = new kej(this, (la3) ja3Var);
            }
        } else {
            kejVar = new kej(this, (la3) ja3Var);
        }
        Object objD = kejVar.w;
        int i2 = kejVar.y;
        try {
            if (i2 == 0) {
                d26.N(objD);
                vdj vdjVar = this.q;
                kejVar.v = j;
                kejVar.y = 1;
                objD = vdjVar.d(j, str, kejVar);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = kejVar.v;
                d26.N(objD);
            }
            pbd pbdVar = (pbd) objD;
            if (!pbdVar.a()) {
                pbdVar = null;
            }
            if (pbdVar == null || (xejVar = (xej) pbdVar.d) == null || (strA = xejVar.a()) == null || xcg.X0(strA)) {
                return null;
            }
            return strA;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.w.a, null, b3.l(j, "Translating WeTrakr comment ", " failed: ", e2.getMessage()), false);
            return null;
        }
    }

    @Override // defpackage.xq2
    public final rg5 x() {
        return this.z;
    }
}
