package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class r3 {
    public s3[] q;
    public int t;
    public int u;
    public ueg v;

    public final s3 d() {
        s3 s3VarE;
        ueg uegVar;
        synchronized (this) {
            s3[] s3VarArrF = this.q;
            if (s3VarArrF == null) {
                s3VarArrF = f();
                this.q = s3VarArrF;
            } else if (this.t >= s3VarArrF.length) {
                Object[] objArrCopyOf = Arrays.copyOf(s3VarArrF, s3VarArrF.length << 1);
                this.q = (s3[]) objArrCopyOf;
                s3VarArrF = (s3[]) objArrCopyOf;
            }
            int i = this.u;
            do {
                s3VarE = s3VarArrF[i];
                if (s3VarE == null) {
                    s3VarE = e();
                    s3VarArrF[i] = s3VarE;
                }
                i++;
                if (i >= s3VarArrF.length) {
                    i = 0;
                }
            } while (!s3VarE.a(this));
            this.u = i;
            this.t++;
            uegVar = this.v;
        }
        if (uegVar != null) {
            uegVar.y(1);
        }
        return s3VarE;
    }

    public s3 e() {
        toe toeVar = new toe();
        toeVar.a = -1L;
        return toeVar;
    }

    public s3[] f() {
        return new toe[2];
    }

    public final void g(s3 s3Var) {
        ueg uegVar;
        int i;
        ja3[] ja3VarArrB;
        synchronized (this) {
            int i2 = this.t - 1;
            this.t = i2;
            uegVar = this.v;
            if (i2 == 0) {
                this.u = 0;
            }
            s3Var.getClass();
            ja3VarArrB = s3Var.b(this);
        }
        for (ja3 ja3Var : ja3VarArrB) {
            if (ja3Var != null) {
                ja3Var.f(woi.a);
            }
        }
        if (uegVar != null) {
            uegVar.y(-1);
        }
    }

    public final ueg h() {
        ueg uegVar;
        synchronized (this) {
            uegVar = this.v;
            if (uegVar == null) {
                int i = this.t;
                uegVar = new ueg(1, Integer.MAX_VALUE, hp1.t);
                uegVar.l(Integer.valueOf(i));
                this.v = uegVar;
            }
        }
        return uegVar;
    }
}
