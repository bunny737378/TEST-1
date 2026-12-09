package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class rr9 implements pz3 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ik5 E;
    public boolean F;
    public da3 t;
    public int u;
    public rr9 w;
    public rr9 x;
    public ela y;
    public gca z;
    public rr9 q = this;
    public int v = -1;

    public final hc3 h1() {
        da3 da3Var = this.t;
        if (da3Var != null) {
            return da3Var;
        }
        da3 da3VarA = bv3.a(((gt) rn3.T(this)).getCoroutineContext().O(new w97((u97) ((gt) rn3.T(this)).getCoroutineContext().R(akd.H))));
        this.t = da3VarA;
        return da3VarA;
    }

    public boolean i1() {
        return !(this instanceof f21);
    }

    public void j1() {
        if (this.F) {
            j17.c("node attached multiple times");
        }
        if (this.z == null) {
            j17.c("attach invoked on a node without a coordinator");
        }
        this.F = true;
        this.C = true;
    }

    public void k1() {
        if (!this.F) {
            j17.c("Cannot detach a node that is not attached");
        }
        if (this.C) {
            j17.c("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.D) {
            j17.c("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.F = false;
        da3 da3Var = this.t;
        if (da3Var != null) {
            bv3.j(da3Var, new vr9((byte) 0));
            this.t = null;
        }
    }

    public void o1() {
        if (!this.F) {
            j17.c("reset() called on an unattached node");
        }
        n1();
    }

    public void p1() {
        if (!this.F) {
            j17.c("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.C) {
            j17.c("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.C = false;
        l1();
        this.D = true;
    }

    public void q1() {
        if (!this.F) {
            j17.c("node detached multiple times");
        }
        if (this.z == null) {
            j17.c("detach invoked on a node without a coordinator");
        }
        if (!this.D) {
            j17.c("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.D = false;
        ik5 ik5Var = this.E;
        if (ik5Var != null) {
            ik5Var.b();
        }
        m1();
    }

    public void r1(rr9 rr9Var) {
        this.q = rr9Var;
    }

    public void s1(gca gcaVar) {
        this.z = gcaVar;
    }

    public void l1() {
    }

    public void m1() {
    }

    public void n1() {
    }
}
