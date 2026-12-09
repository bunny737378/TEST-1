package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rs7 {
    public ds7 a;
    public ls7 b;

    public final void a(ns7 ns7Var, cs7 cs7Var) {
        ds7 ds7VarA = cs7Var.a();
        ds7 ds7Var = this.a;
        if (ds7VarA.compareTo(ds7Var) < 0) {
            ds7Var = ds7VarA;
        }
        this.a = ds7Var;
        this.b.c(ns7Var, cs7Var);
        this.a = ds7VarA;
    }
}
