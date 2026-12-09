package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class s6c extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ boolean y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6c(qx3 qx3Var, List list, pe6 pe6Var, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = qx3Var;
        this.A = list;
        this.B = pe6Var;
        this.y = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((s6c) v((ja3) obj2, (List) obj)).x(woiVar);
            case 1:
                return ((s6c) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((s6c) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((s6c) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((s6c) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((s6c) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((s6c) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        Object obj3 = this.A;
        switch (b) {
            case 0:
                s6c s6cVar = new s6c((z6c) obj3, (String) obj2, this.y, ja3Var);
                s6cVar.z = obj;
                return s6cVar;
            case 1:
                return new s6c((qx3) this.z, (List) obj3, (pe6) obj2, this.y, ja3Var);
            case 2:
                return new s6c((byte) 2, ja3Var, (yz) this.z, (id5) obj3, (et5) obj2, this.y);
            case 3:
                return new s6c((byte) 3, ja3Var, (eu0) this.z, (kb9) obj3, (e4a) obj2, this.y);
            case 4:
                return new s6c(obj3, this.y, obj2, ja3Var, (byte) 4);
            case 5:
                return new s6c(this.y, (j8i) this.z, (itd) obj3, (String) obj2, ja3Var);
            default:
                return new s6c(obj3, this.y, obj2, ja3Var, (byte) 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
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
    public final Object x(Object obj) {
        Object objJ;
        Object obj2;
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.y;
        Object obj3 = this.B;
        jc3 jc3Var = jc3.q;
        Object obj4 = this.A;
        m9 m9Var = 0;
        m9Var = 0;
        switch (b) {
            case 0:
                List list = (List) this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wu4 wu4Var = ((z6c) obj4).d;
                this.z = null;
                this.x = true;
                wu4Var.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("\n        SELECT show_backend_id, MAX(first_aired) as latest_aired\n        FROM episodes\n        WHERE show_backend_id IN (");
                int size = list.size();
                qgl.h(size, sb);
                sb.append(")");
                sb.append("\n");
                sb.append("        AND first_aired IS NOT NULL");
                tb2.A(sb, "\n", "        AND first_aired <= ", "?", "\n");
                tb2.A(sb, "        AND (", "?", " = 1 OR season_number > 0)", "\n");
                Object objM0 = leg.M0(this, new vf2(bjb.t(sb, "        GROUP BY show_backend_id", "\n", "    "), list, size, (String) obj3, this.y, (ja3) null), wu4Var.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
            case 1:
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
                qx3 qx3Var = (qx3) this.z;
                int iIndexOf = ((List) obj4).indexOf(((pe6) obj3).b(z));
                this.x = true;
                return qx3Var.f(iIndexOf, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    yz yzVar = (yz) this.z;
                    float f = z ? 1.0f : 0.0f;
                    this.x = true;
                    if (yz.a(yzVar, new Float(f), (id5) obj4, null, null, this, 12) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((et5) obj3).b();
                return woiVar;
            case 3:
                eu0 eu0Var = (eu0) this.z;
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    if (!eu0Var.a() || !z) {
                        return woiVar;
                    }
                    ba0 ba0VarW = e77.W(new xhg(eu0Var, (byte) 1));
                    z61 z61Var = new z61(2, m9Var, (byte) 10);
                    this.x = true;
                    if (bf3.w(ba0VarW, z61Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((kb9) obj4).d();
                ((et5) ((e4a) obj3).getValue()).b();
                return woiVar;
            case 4:
                e4a e4aVar = (e4a) obj4;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    oqb oqbVar = (oqb) e4aVar.getValue();
                    if (oqbVar == null) {
                        return woiVar;
                    }
                    c3a c3aVar = (c3a) obj3;
                    s57 pqbVar = z ? new pqb(oqbVar) : new nqb(oqbVar);
                    if (c3aVar != null) {
                        this.z = e4aVar;
                        this.x = true;
                        if (c3aVar.b(pqbVar, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e4aVar = (e4a) this.z;
                    d26.N(obj);
                }
                e4aVar.setValue(null);
                return woiVar;
            case 5:
                boolean z7 = this.x;
                try {
                    if (!z7) {
                        d26.N(obj);
                        if (z) {
                            this.x = true;
                            objJ = x9i.J(((j8i) this.z).a, ((itd) obj4).q, (String) obj3, this);
                            if (objJ == jc3Var) {
                                return jc3Var;
                            }
                        }
                        return mp4.q;
                    }
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objJ = obj;
                    List list2 = (List) ((pbd) objJ).d;
                    if (list2 != null) {
                        return list2;
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return mp4.q;
            default:
                kpi kpiVar = (kpi) obj4;
                f4a f4aVar = kpiVar.b;
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    zk4 zk4Var = jpi.a;
                    m9 m9Var2 = (m9) ((e4a) obj3).getValue();
                    if (m9Var2 != null && m9Var2.i == kpiVar) {
                        m9Var = m9Var2;
                    }
                    if (m9Var == 0) {
                        f4aVar.b0(Boolean.FALSE);
                        return woiVar;
                    }
                    if (m9Var.equals(kpiVar.a())) {
                        f4aVar.b0(Boolean.TRUE);
                        return woiVar;
                    }
                    if (z) {
                        return woiVar;
                    }
                    this.z = m9Var;
                    this.x = true;
                    if (bf3.p(400L, this) == jc3Var) {
                        return jc3Var;
                    }
                    obj2 = m9Var;
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj5 = (m9) this.z;
                    d26.N(obj);
                    obj2 = obj5;
                }
                kpiVar.a.setValue(obj2);
                f4aVar.b0(Boolean.TRUE);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s6c(byte b, ja3 ja3Var, Object obj, Object obj2, Object obj3, boolean z) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.y = z;
        this.A = obj2;
        this.B = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6c(z6c z6cVar, String str, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.A = z6cVar;
        this.B = str;
        this.y = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s6c(Object obj, boolean z, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.y = z;
        this.B = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6c(boolean z, j8i j8iVar, itd itdVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 5;
        this.y = z;
        this.z = j8iVar;
        this.A = itdVar;
        this.B = str;
    }
}
