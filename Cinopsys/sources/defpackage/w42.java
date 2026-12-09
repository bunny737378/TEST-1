package defpackage;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w42 {
    public static final lbb a = new lbb("-_.*", true);
    public static final lbb b = new lbb("-_.*", false);
    public static final lbb c = new lbb("-_.!~*'()@:$&,;=", false);
    public static final lbb d = new lbb("-_.!~*'()@:$&,;=+/?#[]", false);
    public static final lbb e = new lbb("-_.!~*'():$&,;=", false);
    public static final lbb f = new lbb("-_.!~*'()@:$,;/?:", false);

    public static String a(String str) {
        try {
            return URLDecoder.decode(str, StandardCharsets.UTF_8.name());
        } catch (UnsupportedEncodingException e2) {
            w46.n(e2);
            return null;
        }
    }
}
