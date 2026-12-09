package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class be9 {
    public final zr1 b;
    public final oj8 c;
    public fb7 d;
    public long e;
    public boolean f;
    public hp6 i;
    public InputStream j;
    public long l;
    public Byte m;
    public long n;
    public int o;
    public byte[] p;
    public int a = 1;
    public String g = "POST";
    public fo6 h = new fo6();
    public String k = "*";

    public be9(zr1 zr1Var, yq6 yq6Var, jp6 jp6Var) {
        this.b = zr1Var;
        byte b = 13;
        this.c = jp6Var == null ? new oj8(yq6Var, null, b) : new oj8(yq6Var, jp6Var, b);
    }

    public final wp6 a(hp6 hp6Var) {
        if (!(hp6Var.h instanceof hp4)) {
            hp6Var.r = new er4((byte) 10);
        }
        new er4((byte) 21).k(hp6Var);
        hp6Var.t = false;
        return hp6Var.a();
    }

    public final long b() {
        if (!this.f) {
            this.e = this.b.d;
            this.f = true;
        }
        return this.e;
    }

    public final boolean c() {
        return b() >= 0;
    }

    public final void d() {
        qgl.x("The current request should not be null", this.i);
        hp6 hp6Var = this.i;
        hp6Var.h = new hp4();
        hp6Var.b.p("bytes */" + this.k);
    }
}
