package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b76 {
    public static a76 a(pbd pbdVar) {
        Long lI0;
        pbdVar.getClass();
        String strA = pbdVar.c.a("Retry-After");
        long jLongValue = (strA == null || (lI0 = edg.I0(10, strA)) == null) ? 10L : lI0.longValue();
        return new a76(jLongValue, 1000 * jLongValue);
    }
}
