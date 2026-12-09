package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class o46 extends p46 {
    public final String a;
    public final String b;
    public final jtb c;
    public final String d;
    public final xbb e;

    public o46(String str, String str2, jtb jtbVar, String str3, xbb xbbVar) {
        str.getClass();
        jtbVar.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = jtbVar;
        this.d = str3;
        this.e = xbbVar;
    }

    @Override // defpackage.blc
    public final String a() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final jtb d() {
        return this.c;
    }

    public final String e() {
        return this.d;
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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o46)) {
            return false;
        }
        o46 o46Var = (o46) obj;
        if (!e77.i(this.a, o46Var.a) || !this.b.equals(o46Var.b) || !e77.i(this.c, o46Var.c) || !e77.i(this.d, o46Var.d) || !e77.i(this.e, o46Var.e)) {
            return false;
        }
        mp4 mp4Var = mp4.q;
        return mp4Var.equals(mp4Var);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c.a), 31, this.d);
        xbb xbbVar = this.e;
        return ((iE + (xbbVar == null ? 0 : xbbVar.hashCode())) * 31) + 1;
    }

    public final String toString() {
        return "Subscription(productId=" + this.a + ", optionId=" + this.b + ", productDetails=" + this.c + ", token=" + this.d + ", billingPeriod=" + this.e + ", addOnProducts=" + mp4.q + ')';
    }
}
