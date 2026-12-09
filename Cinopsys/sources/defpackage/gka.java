package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gka implements id7 {
    public final id7 a;
    public final j9e b;

    public gka(id7 id7Var) {
        id7Var.getClass();
        this.a = id7Var;
        this.b = new j9e(id7Var.e());
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        if (jv3Var.x()) {
            return jv3Var.e(this.a);
        }
        return null;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        if (obj != null) {
            yp4Var.g(this.a, obj);
        } else {
            yp4Var.e();
        }
    }

    @Override // defpackage.id7
    public final i9e e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && gka.class == obj.getClass() && e77.i(this.a, ((gka) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
