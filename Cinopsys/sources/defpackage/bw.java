package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class bw {
    public static final aw a = new aw();

    public static final boolean a(f2g f2gVar) {
        if ((f2gVar.c & 1095216660480L) != 0 || f2gVar.g != null || f2gVar.d != null || f2gVar.e != null || f2gVar.f != null || f2gVar.h != null) {
            return true;
        }
        ge1 ge1Var = f2gVar.j;
        if (ge1Var != null) {
            float f = ge1Var.a;
            if (Math.abs(f) <= Float.MAX_VALUE && f != 0.0f) {
                return true;
            }
        }
        return ((f2gVar.i & 1095216660480L) == 0 && f2gVar.k == null && f2gVar.l == null) ? false : true;
    }
}
