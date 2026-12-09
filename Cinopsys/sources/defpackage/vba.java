package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vba extends UnsupportedOperationException {
    public final String q;

    public vba(up6 up6Var, kg2 kg2Var, kg2 kg2Var2) {
        this.q = ycg.m0("\n        Expected response body of the type '" + kg2Var2 + "' but was '" + kg2Var + "'\n        In response from `" + up6Var.N().c().y() + "`\n        Response status `" + up6Var.e() + "`\n        Response header `ContentType: " + up6Var.a().e("Content-Type") + "` \n        Request header `Accept: " + up6Var.N().c().a().e("Accept") + "`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.q;
    }
}
