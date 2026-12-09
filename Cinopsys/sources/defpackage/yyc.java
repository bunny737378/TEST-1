package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class yyc {
    public final Context a;
    public final iv6 b;
    public final cvg c;
    public final cvg d;
    public final cvg e;
    public final qy2 f;

    public yyc(Context context, iv6 iv6Var, cvg cvgVar, cvg cvgVar2, cvg cvgVar3, qy2 qy2Var) {
        this.a = context;
        this.b = iv6Var;
        this.c = cvgVar;
        this.d = cvgVar2;
        this.e = cvgVar3;
        this.f = qy2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yyc) {
            yyc yycVar = (yyc) obj;
            if (e77.i(this.a, yycVar.a) && this.b.equals(yycVar.b) && this.c == yycVar.c && e77.i(this.d, yycVar.d) && e77.i(this.e, yycVar.e) && e77.i(this.f, yycVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f.hashCode() + ((cz4.q.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        return "Options(application=" + this.a + ", defaults=" + this.b + ", mainCoroutineContextLazy=" + this.c + ", memoryCacheLazy=" + this.d + ", diskCacheLazy=" + this.e + ", eventListenerFactory=" + cz4.q + ", componentRegistry=" + this.f + ", logger=null)";
    }
}
