package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kpe {
    public final sr9 a;
    public final String b;
    public final String c;

    public kpe(sr9 sr9Var, String str, String str2) {
        sr9Var.getClass();
        str2.getClass();
        this.a = sr9Var;
        this.b = str;
        this.c = str2;
    }

    public final void a() {
        String str = this.b;
        if (str != null) {
            mzf mzfVar = lpe.a;
            lpe.a.put(str, this.c);
        }
    }
}
