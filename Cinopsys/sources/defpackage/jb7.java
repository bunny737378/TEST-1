package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jb7 extends zb7 {
    public final boolean q;
    public final i9e t;
    public final String u;

    public jb7(Object obj, boolean z, i9e i9eVar) {
        obj.getClass();
        this.q = z;
        this.t = i9eVar;
        this.u = obj.toString();
        if (i9eVar == null || i9eVar.h()) {
            return;
        }
        ds.i("Failed requirement.");
        throw null;
    }

    @Override // defpackage.zb7, defpackage.wa7
    public final void b(StringBuilder sb) {
        boolean z = this.q;
        String str = this.u;
        if (z) {
            ncg.a(str, sb);
        } else {
            sb.append(str);
        }
    }

    @Override // defpackage.zb7
    public final String d() {
        return this.u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jb7.class != obj.getClass()) {
            return false;
        }
        jb7 jb7Var = (jb7) obj;
        return this.q == jb7Var.q && e77.i(this.u, jb7Var.u);
    }

    @Override // defpackage.zb7
    public final boolean f() {
        return this.q;
    }

    public final int hashCode() {
        return this.u.hashCode() + (Boolean.hashCode(this.q) * 31);
    }

    @Override // defpackage.zb7
    public final String toString() {
        boolean z = this.q;
        String str = this.u;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() + 2);
        ncg.a(str, sb);
        return sb.toString();
    }
}
