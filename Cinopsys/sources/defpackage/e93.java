package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class e93 {
    public static final /* synthetic */ int a = 0;

    static {
        ze0.f1(new String[]{"json", "ld+json", "xml", "xhtml+xml", "rss+xml", "atom+xml", "x-www-form-urlencoded", "svg+xml"});
    }

    public static final Charset a(o83 o83Var) {
        String strA = o83Var.a("charset");
        if (strA == null) {
            return null;
        }
        try {
            Charset charset = g52.a;
            Charset charsetForName = Charset.forName(strA);
            charsetForName.getClass();
            return charsetForName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
