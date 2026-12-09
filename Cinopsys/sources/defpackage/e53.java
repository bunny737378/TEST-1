package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class e53 implements bjd, t4a {
    public final bjd q;
    public final v4a t;
    public yb3 u;
    public Throwable v;
    public final oj8 w;

    public e53(bjd bjdVar) {
        v4a v4aVar = new v4a();
        this.q = bjdVar;
        this.t = v4aVar;
        this.w = pkb.a != mkb.t ? new oj8(bjdVar) : null;
    }

    @Override // defpackage.bjd
    public final boolean P() {
        return this.q.P();
    }

    @Override // defpackage.t4a
    public final Object c(ja3 ja3Var) {
        return this.t.c(ja3Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        oj8 oj8Var = this.w;
        if (oj8Var != null) {
            ((rd1) oj8Var.u).f(-1);
        }
        this.q.close();
    }

    @Override // defpackage.bjd
    public final jjd f0(String str) {
        str.getClass();
        oj8 oj8Var = this.w;
        if (oj8Var == null) {
            return this.q.f0(str);
        }
        rd1 rd1Var = (rd1) oj8Var.u;
        jjd jjdVarF0 = (jjd) rd1Var.c(str);
        if (jjdVarF0 == null) {
            jjdVarF0 = ((bjd) oj8Var.t).f0(str);
            rd1Var.d(str, jjdVarF0);
        }
        return new qd1(jjdVarF0);
    }

    @Override // defpackage.t4a
    public final void g(Object obj) {
        this.t.g(null);
    }

    public final void i(StringBuilder sb) {
        int i;
        if (this.u == null && this.v == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            yb3 yb3Var = this.u;
            if (yb3Var != null) {
                sb.append("\t\tCoroutine: " + yb3Var);
                sb.append('\n');
            }
            Throwable th = this.v;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                Iterator it = ql2.G0(xcg.c1(gq4.i0(th)), 1).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        oj8 oj8Var = this.w;
        if (oj8Var != null) {
            rd1 rd1Var = (rd1) oj8Var.u;
            synchronized (rd1Var.c) {
                i = rd1Var.d;
            }
            sb.append("\t\tPrepared Statement Cache Size: " + i);
            sb.append('\n');
        }
    }

    public final String toString() {
        return this.q.toString();
    }
}
