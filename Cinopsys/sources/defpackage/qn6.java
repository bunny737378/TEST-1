package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qn6 extends ojg implements vt5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public /* synthetic */ hc3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qn6(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(3, ja3Var);
        this.w = b;
        this.B = obj;
        this.C = obj2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj4 = this.C;
        Object obj5 = this.B;
        switch (b) {
            case 0:
                qn6 qn6Var = new qn6((byte) 0, (ja3) obj3, (jn6) obj5, (lna) obj4);
                qn6Var.z = (dib) obj;
                qn6Var.A = obj2;
                return qn6Var.x(woiVar);
            default:
                qn6 qn6Var2 = new qn6((byte) 1, (ja3) obj3, (String) obj5, (jp7) obj4);
                qn6Var2.z = (t8e) obj;
                qn6Var2.A = (ip6) obj2;
                return qn6Var2.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        eki ekiVarC;
        ty2 ty2Var;
        Object objC;
        eki ekiVarC2;
        ln6 ln6Var;
        Object objB;
        ip6 ip6Var;
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        jc3 jc3Var = jc3.q;
        int i = 2;
        switch (b) {
            case 0:
                lna lnaVar = (lna) obj2;
                jn6 jn6Var = (jn6) obj3;
                ehd ehdVar = jn6Var.A;
                dib dibVar = (dib) this.z;
                Object obj4 = this.A;
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    ip6 ip6Var2 = new ip6();
                    ip6 ip6Var3 = (ip6) dibVar.q;
                    ip6Var2.e = ip6Var3.e;
                    ip6Var2.b(ip6Var3);
                    if (obj4 != null) {
                        if (obj4 instanceof qua) {
                            ip6Var2.d = obj4;
                            ip6Var2.a(null);
                        } else {
                            ip6Var2.d = obj4;
                            kg2 kg2VarA = r1d.a(Object.class);
                            try {
                                ekiVarC = r1d.c(Object.class);
                            } catch (Throwable unused) {
                                ekiVarC = null;
                            }
                            ip6Var2.a(new aki(kg2VarA, false, ekiVarC));
                        }
                        break;
                    } else {
                        ip6Var2.d = vja.a;
                        kg2 kg2VarA2 = r1d.a(Object.class);
                        try {
                            ekiVarC2 = r1d.c(Object.class);
                        } catch (Throwable unused2) {
                            ekiVarC2 = null;
                        }
                        ip6Var2.a(new aki(kg2VarA2, false, ekiVarC2));
                        break;
                    }
                    ehdVar.C(leg.b);
                    psi psiVarB = ip6Var2.a.b();
                    qo6 qo6Var = ip6Var2.b;
                    ua6 ua6Var = new ua6((Map) ip6Var2.c.q, true);
                    Object obj5 = ip6Var2.d;
                    qua quaVar = obj5 instanceof qua ? (qua) obj5 : null;
                    if (quaVar != null) {
                        ufg ufgVar = ip6Var2.e;
                        j23 j23Var = ip6Var2.f;
                        ty2Var = new ty2(psiVarB, qo6Var, ua6Var, quaVar, ufgVar, j23Var);
                        j23Var.e(vn6.b, jn6Var.B);
                        Set setNames = ua6Var.names();
                        String[] strArr = do6.a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj6 : setNames) {
                            String str = (String) obj6;
                            str.getClass();
                            String[] strArr2 = do6.a;
                            int i2 = 0;
                            while (i2 < i) {
                                if (edg.x0(strArr2[i2], str, true)) {
                                    arrayList.add(obj6);
                                    i = 2;
                                }
                                i2++;
                                i = 2;
                                break;
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            throw new pt3(arrayList.toString());
                        }
                        for (tn6 tn6Var : (Set) ty2Var.z) {
                            if (!lnaVar.x.contains(tn6Var)) {
                                vbd.w("Engine doesn't support ", tn6Var);
                            }
                        }
                        this.z = dibVar;
                        this.A = null;
                        this.y = ty2Var;
                        this.x = (byte) 1;
                        objC = lnaVar.c(ty2Var, this);
                        if (objC == jc3Var) {
                            return jc3Var;
                        }
                        yp6 yp6Var = (yp6) objC;
                        ty2Var.getClass();
                        yp6Var.getClass();
                        ln6Var = new ln6(jn6Var);
                        ln6Var.t = new bx3(ln6Var, ty2Var);
                        ln6Var.u = new cx3(ln6Var, yp6Var);
                        j23 attributes = ln6Var.getAttributes();
                        al0 al0Var = ln6.w;
                        attributes.getClass();
                        al0Var.getClass();
                        attributes.c().remove(al0Var);
                        up6 up6VarD = ln6Var.d();
                        ehdVar.C(leg.c);
                        ick.X(up6VarD.i()).W(new pn6(jn6Var, up6VarD, (byte) 0));
                        this.z = null;
                        this.A = null;
                        this.y = null;
                        this.x = (byte) 2;
                        if (dibVar.d(this, ln6Var) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        vbd.n("No request transformation found: ", ip6Var2.d);
                    }
                    return null;
                }
                if (b2 == 1) {
                    ty2 ty2Var2 = (ty2) this.y;
                    d26.N(obj);
                    ty2Var = ty2Var2;
                    objC = obj;
                    yp6 yp6Var2 = (yp6) objC;
                    ty2Var.getClass();
                    yp6Var2.getClass();
                    ln6Var = new ln6(jn6Var);
                    ln6Var.t = new bx3(ln6Var, ty2Var);
                    ln6Var.u = new cx3(ln6Var, yp6Var2);
                    j23 attributes2 = ln6Var.getAttributes();
                    al0 al0Var2 = ln6.w;
                    attributes2.getClass();
                    al0Var2.getClass();
                    attributes2.c().remove(al0Var2);
                    up6 up6VarD2 = ln6Var.d();
                    ehdVar.C(leg.c);
                    ick.X(up6VarD2.i()).W(new pn6(jn6Var, up6VarD2, (byte) 0));
                    this.z = null;
                    this.A = null;
                    this.y = null;
                    this.x = (byte) 2;
                    if (dibVar.d(this, ln6Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (b2 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            default:
                t8e t8eVar = (t8e) this.z;
                ip6 ip6Var4 = (ip6) this.A;
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    ra6 ra6Var = ip6Var4.c;
                    Map map = (Map) ra6Var.q;
                    if (!map.containsKey("Content-Type")) {
                        ra6Var.i("Content-Type", "application/json");
                    }
                    if (!map.containsKey("trakt-api-version")) {
                        ra6Var.i("trakt-api-version", "2");
                    }
                    if (!map.containsKey("trakt-api-key")) {
                        ra6Var.i("trakt-api-key", (String) obj3);
                    }
                    this.z = t8eVar;
                    this.A = ip6Var4;
                    this.y = ip6Var4;
                    this.x = (byte) 1;
                    objB = ((jp7) obj2).b(this);
                    if (objB != jc3Var) {
                        ip6Var = ip6Var4;
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ip6 ip6Var5 = (ip6) this.y;
                d26.N(obj);
                ip6Var = ip6Var5;
                objB = obj;
                sl0.b(ip6Var, (String) objB);
                this.z = null;
                this.A = null;
                this.y = null;
                this.x = (byte) 2;
                Object objA = t8eVar.q.a(ip6Var4, this);
                if (objA != jc3Var) {
                    return objA;
                }
                return jc3Var;
        }
    }
}
