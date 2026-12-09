package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class rfc extends hx1 implements hd7 {
    public final boolean y;

    public rfc(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.y = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof rfc) {
            rfc rfcVar = (rfc) obj;
            return e().equals(rfcVar.e()) && this.v.equals(rfcVar.v) && this.w.equals(rfcVar.w) && e77.i(this.t, rfcVar.t);
        }
        if (obj instanceof hd7) {
            return obj.equals(f());
        }
        return false;
    }

    public final xc7 f() {
        if (this.y) {
            return this;
        }
        xc7 xc7Var = this.q;
        if (xc7Var != null) {
            return xc7Var;
        }
        xc7 xc7VarC = c();
        this.q = xc7VarC;
        return xc7VarC;
    }

    public final hd7 h() {
        if (this.y) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        xc7 xc7VarF = f();
        if (xc7VarF != this) {
            return (hd7) xc7VarF;
        }
        throw new nc3();
    }

    public final int hashCode() {
        return this.w.hashCode() + bjb.e(e().hashCode() * 31, 31, this.v);
    }

    public final String toString() {
        xc7 xc7VarF = f();
        return xc7VarF != this ? xc7VarF.toString() : tb2.q(new StringBuilder("property "), this.v, " (Kotlin reflection is not available)");
    }
}
