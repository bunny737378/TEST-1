package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class zy8 {
    public static final ai2 a = d26.o(xy8.z, new mn6((byte) 22), "MdblistRetry");
    public static final ai2 b = d26.o(ty8.z, new mn6((byte) 23), "MdblistAuth");
    public static final ai2 c = d26.o(vy8.z, new mn6((byte) 24), "MdblistRateLimit");

    public static final boolean a(ln6 ln6Var) {
        String strC;
        String string;
        Integer numG0;
        return (ln6Var.d().e().q != 429 || (strC = sq6.c(ln6Var.d().a(), "X-RateLimit-Remaining")) == null || (string = xcg.y1(strC).toString()) == null || (numG0 = edg.G0(10, string)) == null || numG0.intValue() != 0) ? false : true;
    }
}
