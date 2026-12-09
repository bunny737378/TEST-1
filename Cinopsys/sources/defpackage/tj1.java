package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tj1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj1(Object obj, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.y = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((tj1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.y;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new tj1(obj2, z, ja3Var, (byte) 0);
            case 1:
                return new tj1(z, obj2, ja3Var, (byte) 1);
            case 2:
                return new tj1(z, obj2, ja3Var, (byte) 2);
            case 3:
                return new tj1(z, obj2, ja3Var, (byte) 3);
            case 4:
                return new tj1(obj2, z, ja3Var, (byte) 4);
            case 5:
                return new tj1(obj2, z, ja3Var, (byte) 5);
            default:
                return new tj1(obj2, z, ja3Var, (byte) 6);
        }
    }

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
        fi2 fi2Var;
        byte b = this.w;
        boolean z = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object obj2 = this.z;
        b40 b40VarR = null;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    if (((qx3) obj2).f(z ? 1 : 0, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                s7g s7gVar = (s7g) obj2;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    if (z && s7gVar.b) {
                        yz yzVarA = bf3.a(0.0f);
                        Float f = new Float(1.0f);
                        tji tjiVarO0 = ayc.o0(600, 0, null, 6);
                        this.x = true;
                        if (yz.a(yzVarA, f, tjiVarO0, null, null, this, 12) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (!z3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                s7gVar.b = false;
                return woiVar;
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    if (z) {
                        this.x = true;
                        if (bf3.p(5000L, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (!z4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((et5) obj2).b();
                return woiVar;
            case 3:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    if (!z) {
                        this.x = true;
                        if (bf3.p(100L, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (!z5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((e4a) obj2).setValue(Boolean.TRUE);
                return woiVar;
            case 4:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    s24 s24Var = ((u6d) obj2).b;
                    this.x = true;
                    if (s24Var.f(z, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 5:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    l0f l0fVar = ((wzd) obj2).r;
                    boolean z8 = !z;
                    this.x = true;
                    if (l0fVar.b(z8, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                z2h z2hVar = (z2h) obj2;
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    if (!h5h.d(z2hVar.l().b)) {
                        b40VarR = h7e.R(z2hVar.l());
                        if (z) {
                            int iF = h5h.f(z2hVar.l().b);
                            z2hVar.c.j(z2h.b(z2hVar.l().a, ual.c(iF, iF)));
                            z2hVar.r(c76.q);
                        }
                    }
                    if (b40VarR != null && (fi2Var = z2hVar.g) != null) {
                        di2 di2VarH0 = sy1.h0(b40VarR);
                        this.x = true;
                        ((ls) fi2Var).a(di2VarH0);
                        if (woiVar == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj1(boolean z, Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z;
        this.z = obj;
    }
}
