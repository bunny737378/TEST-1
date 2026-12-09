package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pbd {
    public final int a;
    public final String b;
    public final ubd c;
    public final Object d;
    public final v1 e;

    public pbd(int i, String str, ubd ubdVar, Object obj, v1 v1Var) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = ubdVar;
        this.d = obj;
        this.e = v1Var;
    }

    public final boolean a() {
        int i = this.a;
        return 200 <= i && i < 300;
    }

    public final String toString() {
        return tb2.l("Response{code=", this.a, ", message=", this.b, "}");
    }
}
