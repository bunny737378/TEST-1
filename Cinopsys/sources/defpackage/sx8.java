package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sx8 extends ojg implements ut5 {
    public final /* synthetic */ vt5 A;
    public final /* synthetic */ ol9 B;
    public final /* synthetic */ z25 C;
    public final /* synthetic */ byte w;
    public Throwable x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sx8(vt5 vt5Var, ol9 ol9Var, z25 z25Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = vt5Var;
        this.B = ol9Var;
        this.C = z25Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = (String) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((sx8) v(ja3Var, str)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                sx8 sx8Var = new sx8(this.A, this.B, this.C, ja3Var, (byte) 0);
                sx8Var.z = obj;
                return sx8Var;
            default:
                sx8 sx8Var2 = new sx8(this.A, this.B, this.C, ja3Var, (byte) 1);
                sx8Var2.z = obj;
                return sx8Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object] */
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
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        woi woiVar = woi.a;
        z25 z25Var = this.C;
        vt5 vt5Var = this.A;
        Object obj2 = jc3.q;
        ol9 ol9Var = this.B;
        switch (b) {
            case 0:
                String str = (String) this.z;
                byte b2 = this.y;
                try {
                    if (b2 == 0) {
                        d26.N(obj);
                        if (vt5Var != null) {
                            vt5Var.g(new Integer(ol9Var.b()), new Integer(ol9Var.c), null);
                        }
                        ut5 ut5Var = z25Var.b;
                        this.z = null;
                        this.y = (byte) 1;
                        if (ut5Var.p(str, this) != obj2) {
                        }
                        return obj2;
                    }
                    if (b2 != 1) {
                        if (b2 == 2) {
                            d26.N(obj);
                            return woiVar;
                        }
                        if (b2 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = this.x;
                        d26.N(obj);
                        throw th;
                    }
                    d26.N(obj);
                    this.z = null;
                    this.y = (byte) 2;
                    this = ol9Var.a(this);
                    if (this != obj2) {
                        return woiVar;
                    }
                } catch (Throwable th2) {
                    this.z = null;
                    this.x = th2;
                    this.y = (byte) 3;
                    if (ol9Var.a(this) != obj2) {
                        throw th2;
                    }
                }
                return obj2;
            default:
                String str2 = (String) this.z;
                byte b3 = this.y;
                try {
                    if (b3 == 0) {
                        d26.N(obj);
                        if (vt5Var != null) {
                            vt5Var.g(new Integer(ol9Var.b()), new Integer(ol9Var.c), null);
                        }
                        ut5 ut5Var2 = z25Var.b;
                        this.z = null;
                        this.y = (byte) 1;
                        if (ut5Var2.p(str2, this) != obj2) {
                        }
                        return obj2;
                    }
                    if (b3 != 1) {
                        if (b3 == 2) {
                            d26.N(obj);
                            return woiVar;
                        }
                        if (b3 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th3 = this.x;
                        d26.N(obj);
                        throw th3;
                    }
                    d26.N(obj);
                    this.z = null;
                    this.y = (byte) 2;
                    this = ol9Var.a(this);
                    if (this != obj2) {
                        return woiVar;
                    }
                } catch (Throwable th4) {
                    this.z = null;
                    this.x = th4;
                    this.y = (byte) 3;
                    if (ol9Var.a(this) != obj2) {
                        throw th4;
                    }
                }
                return obj2;
        }
    }
}
