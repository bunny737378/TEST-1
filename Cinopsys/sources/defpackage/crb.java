package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class crb implements i9e {
    public final String a;
    public final zqb b;

    public crb(String str, zqb zqbVar) {
        zqbVar.getClass();
        this.a = str;
        this.b = zqbVar;
    }

    @Override // defpackage.i9e
    public final String a() {
        return this.a;
    }

    public final void b() {
        throw new IllegalStateException(tb2.q(new StringBuilder("Primitive descriptor "), this.a, " does not have elements"));
    }

    @Override // defpackage.i9e
    public final int d(String str) {
        str.getClass();
        b();
        throw null;
    }

    @Override // defpackage.i9e
    public final dtk e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof crb)) {
            return false;
        }
        crb crbVar = (crb) obj;
        return this.a.equals(crbVar.a) && e77.i(this.b, crbVar.b);
    }

    @Override // defpackage.i9e
    public final int f() {
        return 0;
    }

    @Override // defpackage.i9e
    public final String g(int i) {
        b();
        throw null;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.i9e
    public final List i(int i) {
        b();
        throw null;
    }

    @Override // defpackage.i9e
    public final i9e j(int i) {
        b();
        throw null;
    }

    @Override // defpackage.i9e
    public final boolean k(int i) {
        b();
        throw null;
    }

    public final String toString() {
        return tb2.p(new StringBuilder("PrimitiveDescriptor("), this.a, ')');
    }
}
